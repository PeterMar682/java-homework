public class SquareDancer extends Dancer
{
    public SquareDancer(int x, int y, int dir, int beep)
   {
      super(x, y, dir, beep);
   }
    public SquareDancer(){
   }
   @Override
    public void danceStep()
   {
    for(int k = 0; k <4; k++)
      move();
      turnLeft();
   }

}
