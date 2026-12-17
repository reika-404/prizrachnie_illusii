import javax.swing.Timer;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class DialogBox {
    private int height, width,boxY,boxX;
    private String speakerName = "";
    private String fullText = "";
    private int visibleChars = 0;
    private Timer typeTimer;
    private Runnable onUpdate; // Вызывает repaint() в Forest

    public DialogBox(int speedMs, Runnable onUpdate) {
        this.onUpdate = onUpdate;
        // Таймер, который каждые speedMs миллисекунд открывает по одной новой букве
        typeTimer = new Timer(speedMs, e -> {
            if (visibleChars < fullText.length()) {//если буковок видим меньше
                visibleChars++;//добавляем новую буковку
                if (onUpdate != null) onUpdate.run();//если есть, реагируем и перерисовываем
            } else {
                typeTimer.stop();//таймер усе
            }
        });
    }

    // Запуск новой реплики
    public void start(String speakerName, String text) {
        this.speakerName = speakerName;
        fullText = text;
        visibleChars = 0;
        typeTimer.restart();//запуск таймера
    }

    // Проверка: допечатался ли текст до конца
    public boolean isFinished() {
        return visibleChars >= fullText.length();
    }

    public int getHeight() {
        return height;
    }
    public int getWidth() {
        return width;
    }
    public int getBoxY() {//высота без имени персонажа для правильной у координаты выбора
        return boxY;
    }



    // Мгновенно показать весь текст по Enter
    public void skipAnimation() {
        visibleChars = fullText.length();//весь текст виден
        typeTimer.stop();//таймер усе
        if (onUpdate != null) onUpdate.run();//если есть перерисовываем
    }

    public void stop() {
        typeTimer.stop();
    }

    public void specialeasydraw(Graphics g,String text, Font textFont,
                         Color fonColor, Color borderColor, Color textColor) {
        easydraw( g, text, boxX+width+10, boxY, textFont,
                 fonColor,  borderColor,  textColor);
    }

    public void easydraw(Graphics g,String text, int x, int y, Font textFont,
                     Color fonColor, Color borderColor, Color textColor) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        g2.setFont(textFont);

        FontMetrics fm = g2.getFontMetrics();
        int padding = 20;

        String[] lines = text.split("\n", -1);

        int maxLineWidth = 0;
        for (String line : lines) {
            maxLineWidth = Math.max(maxLineWidth, fm.stringWidth(line));
        }

        int boxWidth = maxLineWidth + padding * 2;
        int boxHeight = (lines.length * fm.getHeight()) + padding * 2;

        //
        g2.setColor(fonColor);
        g2.fillRect(x, y, boxWidth, boxHeight);

        g2.setColor(borderColor);
        g2.setStroke(new BasicStroke(4f));
        g2.drawRect(x, y, boxWidth, boxHeight);

        //
        g2.setColor(textColor);
        int curY = y + padding + fm.getAscent();
        for (String line : lines) {
            g2.drawString(line, x + padding, curY);
            curY += fm.getHeight();
        }

        g2.dispose();
    }

    // Отрисовка плашки с именем + основного окна с печатным текстом
    public void draw(Graphics g, int x, int y, int maxWidth, Font textFont, Font nameFont,
                          Color fonColor, Color borderColor, Color textColor) {
        Graphics2D g2 = (Graphics2D) g.create();//копия кисти
        g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);// сглаживание шрифта

        //рамка с именем
        int mainBoxY = y;
        if (speakerName != null && !speakerName.isEmpty()) {//если имя есть
            g2.setFont(nameFont);//шрифт для персонажа
            FontMetrics nameFm = g2.getFontMetrics();//параметры шрифта
            //отступы
            int namePadX = 16;
            int namePadY = 8;

            //длинна и ширина
            int nameW = nameFm.stringWidth(speakerName) + namePadX * 2;
            int nameH = nameFm.getHeight() + namePadY * 2;

            g2.setColor(fonColor);
            g2.fillRect(x, y, nameW, nameH);//залитый прямоугольник

            g2.setColor(borderColor);
            g2.setStroke(new BasicStroke(4f));//рамка
            g2.drawRect(x, y, nameW, nameH);//прямоугольник

            g2.setColor(textColor);
            g2.drawString(speakerName, x + namePadX, y + namePadY + nameFm.getAscent());//рисовка строки nameFm.getAscent()- расстояние от того, где стоят буквы, до верха


            mainBoxY = y + nameH + 10;// у для основного текста
        }

        g2.setFont(textFont);//шрифт текста
        FontMetrics fm = g2.getFontMetrics();//его параметры
        int padding = 20;//отступ
        int maxTextWidth = maxWidth - padding * 2;

        List<String> fullLines = wrapText(fullText, fm, maxTextWidth);//лист из строк
        int actualMaxLineWidth = 0;
        for (String line : fullLines) {
            actualMaxLineWidth = Math.max(actualMaxLineWidth, fm.stringWidth(line));//ищем максимум из ширины всех строчек
        }

        //размеры бокса
        int boxWidth = actualMaxLineWidth + padding * 2;
        int boxHeight = (fullLines.size() * fm.getHeight()) + padding * 2;

        g2.setColor(fonColor);
        g2.fillRect(x, mainBoxY, boxWidth, boxHeight);//прямоугольник заливка

        g2.setColor(borderColor);
        g2.setStroke(new BasicStroke(4f));//толщинаа
        g2.drawRect(x, mainBoxY, boxWidth, boxHeight);//прямоугольник не заливка

        g2.setColor(textColor);
        int curY = mainBoxY + padding + fm.getAscent();//нижняя точка первой строки
        int charsLeftToDraw = visibleChars;//че рисовать

        for (String line : fullLines) {
            if (charsLeftToDraw <= 0) break;//ести не видно, не рисуем

            if (charsLeftToDraw >= line.length()) {//если можно нарисовать всю строчку,рисуем
                g2.drawString(line, x + padding, curY);//рисуем строчку
                charsLeftToDraw -= (line.length() + 1); // +1 учитывает пробел или \n
            } else {
                g2.drawString(line.substring(0, charsLeftToDraw), x + padding, curY);// отрисовываем с начала строки сколько адо
                charsLeftToDraw = 0;//обнуление
            }
            curY += fm.getHeight();//следующая строка
        }

        g2.dispose();//грохаем копию кисти, чтоб проблем не было
        height=(mainBoxY - y) + boxHeight;
        width=boxWidth;
        boxY=mainBoxY;
        boxX=x;

    }

    //разбивка текста на строки
    private List<String> wrapText(String text, FontMetrics fm, int maxTextWidth) {
        List<String> lines = new ArrayList<>();//список строк
        StringBuilder currentLine = new StringBuilder();
        int spaceWidth = fm.charWidth(' '); // ширина пробела
        for (String paragraph : text.split("\n", -1)) {// разбиение по \n не включая  \n. text.split("\n", -1) - массив из строк, получившихся при разбиении. limit <0, значит нет ограничения по количеству элементов в массиве
            if (paragraph.isEmpty()) {//строка пустая
                lines.add("");//добавили пустую
                continue;//давай еще раз
            }

            currentLine.setLength(0); // опустошение
            int currentWidth = 0;//длинна текущей строчки

            for (String word : paragraph.split(" ", -1)) {//разбиение на слова
                int wordWidth = fm.stringWidth(word);// получение ширины слова

                if (currentLine.isEmpty()) {//первое слово?
                    currentLine.append(word);//добавление в конец(по факту просто добавили)
                    currentWidth = wordWidth;
                } else if (currentWidth + spaceWidth + wordWidth <= maxTextWidth) {// если ширина строки с пробелом и новым словом ок
                    currentLine.append(' ').append(word);//добавление пробел и слово
                    currentWidth += spaceWidth + wordWidth;
                } else {//не влезло
                    lines.add(currentLine.toString());//текущую строчку в список слов
                    currentLine.setLength(0);//очистка
                    currentLine.append(word);//добавили невлезающее слово
                    currentWidth = wordWidth;
                }
            }
            lines.add(currentLine.toString());// добавление последней строчки
        }
        return lines;
    }
}