package designPatterns.creational.singleton;

public class SynchronizedWithVolatile {

    /*
    volatile prevents instruction reordering,
     ensuring the object is fully constructed before other threads see its reference.
     */
    private static volatile SynchronizedWithVolatile instance;

    private SynchronizedWithVolatile(){
        System.out.println("instance created");
    }

    public static SynchronizedWithVolatile getInstance(){
        if(instance==null){ //First check (no locking)
            synchronized (SynchronizedWithVolatile.class){ // Only first time lock
                if(instance==null){ // Second check (inside lock)
                    instance=new SynchronizedWithVolatile();//Safe instance creation
                }
            }
        }
        return instance;
    }

}
