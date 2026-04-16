public class Stepclimber extends Climber {
    public Stepclimber() {
    }
    public Stepclimber(int x) {
        super(x);
    }

    @Override
    public void climbDownLeft() {
        move();
        turnLeft();
        move();
        turnright();
    }

    @Override
    public void climbDownRight() {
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
    }

    @Override
    public void climbUpRight() {
        turnLeft();
        move();
        turnright();
        move();
    }

}
