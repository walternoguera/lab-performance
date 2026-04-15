public class App {
    public static void main(String[] args) throws Exception {
        while(true) {
            for (int i = 0; i < 1000000; i++) {
                Math.sqrt(i);
            }
            System.out.println("Running...");
            Thread.sleep(1000);
        }
    }
}
