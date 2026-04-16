public class BoxTopRacer extends Racer{
    public BoxTopRacer()   {
    }
    public BoxTopRacer(int y) {
        super(y);
    }
    @Override
    public void jumpRight() {
        turnLeft();
        while (!rightIsClear()) {
            move();
        }
        turnright();
        move();
        while (!rightIsClear()) {
            move();
        }
        turnright();
        move();
        while (frontIsClear()) {
            move();
         }
        turnLeft();
     }
    }
    

