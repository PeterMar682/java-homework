public class BackandforthDancer extends Dancer
{
    public BackandforthDancer(int x, int y, int dir, int beep)
   {
      super(x, y, dir, beep);
   }
    public BackandforthDancer(){
   }
   @Override
    public void danceStep()
   {
      move();
      turnAround();
      move();
      turnAround();
   }

}
