public class Tilt implements Runnable{
    @Override
    public void run() {

        for(int i=0; i<50 && Thread.currentThread().isInterrupted() ; i++){

            try {
                Thread.currentThread().sleep(100);
            } catch (InterruptedException e) {
                System.out.println("GENERATA ECCEZIONE");
            }

            System.out.println("Tilt: " + i);
        }
    }
}
