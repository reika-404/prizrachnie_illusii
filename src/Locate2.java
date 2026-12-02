import java.awt.*;

public class Locate2 {


    Polygon polygon = new Polygon();

    Locate2(int x, int y){

        //  вершины некто для бокового линьки
        y+=5;
        //x+=1;
        //  вершины некто для прямого линьки
        polygon.addPoint(x-36, y-42);
        polygon.addPoint(x-57, y-67);
        polygon.addPoint(x-46, y-89);
        polygon.addPoint(x-42, y-98);
        polygon.addPoint(x-36, y-112);
        polygon.addPoint(x-31, y-125);
        polygon.addPoint(x-29, y-137);
        polygon.addPoint(x-14, y-147);
        polygon.addPoint(x-12, y-150);
        polygon.addPoint(x+16, y-152);//поворотик
        polygon.addPoint(x+34, y-150);
        polygon.addPoint(x+48, y-147);
        polygon.addPoint(x+59, y-134);
        polygon.addPoint(x+64, y-122);
        polygon.addPoint(x+64, y-105);
        polygon.addPoint(x+72, y-98);
        polygon.addPoint(x+92, y-78);
        polygon.addPoint(x+73, y-46);
        polygon.addPoint(x+60, y-37);
        polygon.addPoint(x+28, y-30);
        polygon.addPoint(x-12, y-35);
        //polygon.addPoint(x-16, y-44);
        polygon.addPoint(x-15, y-28);

    }


    public boolean location2(int a, int b) {
        return polygon.contains(a, b);
    }
    public Polygon location_polygon() {

        return polygon;
    }
}



