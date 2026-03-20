package designPatterns.creational.singleton;

public class Test {
    public static void main(String[] args) {
        Singleton s1=Singleton.getInstance();
        Singleton s2=Singleton.getInstance();

        System.out.println(s1==s2);

        System.out.println("====================================");

        EagerInitialization s3=EagerInitialization.getInstance();
        EagerInitialization s4=EagerInitialization.getInstance();

        System.out.println(s3==s4);

        System.out.println("====================================");

        LazyInitialization s5=LazyInitialization.getInstance();
        LazyInitialization s6=LazyInitialization.getInstance();
        System.out.println(s5==s6);
        System.out.println("====================================");

        //synchronized singleton
        Runnable task=()->{
            SynchronizedSingleton instance=SynchronizedSingleton.getInstance();
            System.out.println(instance);
        };

        Thread t1=new Thread(task);
        Thread t2=new Thread(task);
        t1.start();
        t2.start();
        //here both threads will print the same object reference
        System.out.println("====================================");

        //synchronized singleton with volatile
        Runnable task1=()->{
            SynchronizedWithVolatile instance=SynchronizedWithVolatile.getInstance();
            System.out.println(instance);
        };

        Thread t3=new Thread(task1);
        Thread t4=new Thread(task1);
        t3.start();
        t4.start();

        System.out.println("====================================");

        //bill pugh singleton
        BillPughSingleton s7=BillPughSingleton.getInstance();
        BillPughSingleton s8=BillPughSingleton.getInstance();
        System.out.println("Bill pugh singleton: ");
        System.out.println(s7==s8);

        System.out.println(s7.hashCode());
        System.out.println(s8.hashCode());


        System.out.println("====================================");

        //Enum singleton

        EnumSingleton obj=EnumSingleton.INSTANCE;
        EnumSingleton obj1=EnumSingleton.INSTANCE;
        obj.show();

        System.out.println(obj==obj1);


    }
}
