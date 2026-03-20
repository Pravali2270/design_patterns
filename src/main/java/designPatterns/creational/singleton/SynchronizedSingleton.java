package designPatterns.creational.singleton;

public class SynchronizedSingleton {

    //to fix thread issue we add synchronized this is thread-safe
    // but performance issue bcz everytime method is called, locking happens even after object is created
    private static SynchronizedSingleton instance;

    private SynchronizedSingleton(){
        System.out.println("object is created");
    }

    public static synchronized SynchronizedSingleton getInstance(){
        if(instance==null){
            instance=new SynchronizedSingleton();
        }
        return instance;
    }
}
