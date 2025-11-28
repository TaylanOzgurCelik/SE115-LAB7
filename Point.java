public class Point {
    
    private  int x;
    private  int y;

    public int getX(){
        return x;
    
    }
    public int getY(){
        return y;
    } 
    public void setX(int val){
        x=val;
    }
    public void setY(int val){
        y=val;
    }

    public double distanceTo(Point otherPoint){
        
        int xSquared = (int) Math.pow(x-otherPoint.x,2);
        int ySquared = (int) Math.pow(y-otherPoint.y,2);


        return Math.sqrt(xSquared+ySquared);
    }
    public static double distanceBetween(Point a, Point b){

        int xSquared = (int) Math.pow(a.x-b.x,2);
        int ySquared = (int) Math.pow(a.y-b.y,2);


        return Math.sqrt(xSquared+ySquared);
    }
}
