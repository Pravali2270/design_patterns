package designPatterns.creational.singleton;

public class EagerInitialization {
    //object is created immediately when class loads.

    private static final EagerInitialization instance=new EagerInitialization();
    private EagerInitialization(){
        System.out.println("instance is created");
    }
    public static EagerInitialization getInstance(){
        return instance;
    }

    /*it is simple and thread-safe bcz jvm handles class loading. but drawback is that even if the object is never used,
    it still gets created, which is waste of memory
    */

}
