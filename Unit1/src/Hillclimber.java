public class Hillclimber extends Climber {
    public Hillclimber() {
    }
    public Hillclimber(int x) {
        super(x);
    }

    @Override
    public void climbUpRight() {
        turnLeft();
        move();
        turnright();
        move();
        move();
    }

     @Override
    public void climbDownRight() {
        move();
        move();
        turnright();
        move();
        turnLeft();
    }

     @Override
    public void climbUpLeft() {
        turnright();
        move();
        turnLeft();
        move();
        move();
    }

    @Override
    public void climbDownLeft() {
       move();
       move();
       turnLeft();
       move();
       turnright();
    }
}
