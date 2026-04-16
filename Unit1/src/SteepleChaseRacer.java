public class SteepleChaseRacer extends Racer {
    public SteepleChaseRacer(){
    }
    public SteepleChaseRacer(int y) {
        super(y);
    }

@Override
public void jumpRight()
     {
    turnLeft();
    while (!rightIsClear()) {
        move();
    }
    turnright();
    move();
    turnright();
    while (frontIsClear()) {
        move();
     }
    turnLeft();
     
}
}