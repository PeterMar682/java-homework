	//Name______________________________ Date_____________
   import edu.fcps.karel2.Display;
   import edu.fcps.karel2.Robot;
   public class Shifter extends Robot implements Runnable, Workable
   {
      private int[] myBeepers = new int[10];
      public Shifter(int y)
      {
         super(1, y, Display.EAST, 0);
      
      }
   	/*********************************
   	 *                               *
   	 * What methods must you define? *
   	 *                               *
   	 *********************************/
      @Override
      public void workCorner() {
         // TODO Auto-generated method stub
         throw new UnsupportedOperationException("Unimplemented method 'workCorner'");
      }
      @Override
      public void moveOneBlock() {
         // TODO Auto-generated method stub
         throw new UnsupportedOperationException("Unimplemented method 'moveOneBlock'");
      }
      @Override
      public void turnToTheRight() {
         // TODO Auto-generated method stub
         throw new UnsupportedOperationException("Unimplemented method 'turnToTheRight'");
      }
      @Override
      public void turnToTheNorth() {
         // TODO Auto-generated method stub
         throw new UnsupportedOperationException("Unimplemented method 'turnToTheNorth'");
      }
      @Override
      public void run() {
            for(int i=0;i<myBeepers.length;i++){
               while (nextToABeeper()) {
                     pickBeeper();
                     myBeepers[i]++;
                     }
                     if(i>0){
                        for(int j=0;j<myBeepers[i-1];j++){
                        putBeeper();
                        }
                     }
                     move();
               }
            }
      
   }