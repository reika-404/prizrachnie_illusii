//реакция на завершение локации
public interface NektoLocationFinishListener {//функциональный интерфейс
    void onLocationFinished(String locationId, int visitedCount);// имя и кол-во посещения Некто. то, че передается по завершению
}
