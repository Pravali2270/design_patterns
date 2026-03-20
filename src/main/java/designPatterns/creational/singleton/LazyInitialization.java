package designPatterns.creational.singleton;

public class LazyInitialization {
    //object is created only when needed and it is not thread-safe.
    // if two threads come at the same time, both may create separate  objects.

    private static LazyInitialization instance;

    private LazyInitialization(){
        System.out.println("object created");
    }

    public static LazyInitialization getInstance(){
        if(instance==null){
            instance=new LazyInitialization();
        }
        return instance;
    }
}
