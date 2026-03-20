package designPatterns.creational.singleton;

public class BillPughSingleton {
    /*
    Bill Pugh Singleton uses a static inner helper class. JVM loads the inner class only when getInstance() is called,
     which provides thread‑safe lazy initialization without using synchronized or volatile.
     */

    private BillPughSingleton(){}

        private static class Helper{
            private static final BillPughSingleton INSTANCE=new BillPughSingleton();
        }

        public static BillPughSingleton getInstance(){
            return Helper.INSTANCE;
        }

}
