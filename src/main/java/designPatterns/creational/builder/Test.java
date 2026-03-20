package designPatterns.creational.builder;

public class Test {
    public static void main(String[] args) {
        Employee emp=new Employee.Builder()
                .name("Pravallika")
                .age(25)
                .city("Bangalore")
                .technology("Java")
                .experience(4)
                .build();
        System.out.println(emp);
    }
}
