public class Main {
    public static void main(String[] args) {
        Thread t1 = new Thread(new Tilt());
        //Tilt t1 = new Tilt(); se avesse esteso direttamente thread
        t1.start();
        t1.interrupt();

        for(int i = 1; i <= 50; i++){
            System.out.println("i = " + i);
        }
    }
}
