package designPatterns.creational.singleton;

enum EnumSingleton {

    /*
    this is thread-safe,prevents reflection attack and also handles serialization automatically.

     */
    INSTANCE;

    public void show(){
        System.out.println("Enum singleton");
    }
}
