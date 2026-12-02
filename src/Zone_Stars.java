import java.awt.*;
import java.awt.geom.Area;

public class Zone_Stars {
        private final Area area = new Area();
    private final Area area2 = new Area();

//531 908

        Zone_Stars(int x,int dx, int y){

           x+=dx;
            Locate2 l1 = new Locate2(x,y);
            Polygon p1=l1.location_polygon();
            Locate2 l2 = new Locate2(x+4040,y);
            Polygon p2=l2.location_polygon();
            Locate2 l3 = new Locate2(x,y+2360);
            Polygon p3=l3.location_polygon();
            Locate2 l4 = new Locate2(x+4040,y+2360);
            Polygon p4=l4.location_polygon();
            area.add(new Area( p1));
            area.add(new Area( p2));
            area.add(new Area( p3));
            area.add(new Area( p4));
            Rectangle zone1 = new Rectangle(x-25,y+10,60,110);
            Rectangle zone2 = new Rectangle(x-25+4040,y+10,60,110);
            Rectangle zone3 = new Rectangle(x-25,y+10+2360,60,110);
            Rectangle zone4 = new Rectangle(x-25+4040,y+10+2360,60,110);
            area2.add(new Area( zone1));
            area2.add(new Area( zone2));
            area2.add(new Area( zone3));
            area2.add(new Area( zone4));

        }


        public boolean location1(int a, int b) {
            return area.contains(a, b);
        }
    public boolean zone_rech(int a, int b) {
        return area2.contains(a, b);
    }

}

