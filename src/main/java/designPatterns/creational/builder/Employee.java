package designPatterns.creational.builder;

public class Employee {
    private String name;
    private int age;
    private String city;
    private String technology;
    private int experience;

    private Employee(Builder builder){
        this.name=builder.name;
        this.age=builder.age;
        this.city=builder.city;
        this.technology=builder.technology;
        this.experience=builder.experience;
    }

    public static class Builder{

        private String name;
        private int age;
        private String city;
        private String technology;
        private int experience;

        public Builder name(String name){
            this.name=name;
            return this;
        }

        public Builder age(int age){
            this.age=age;
            return this;
        }

        public Builder city(String city){
            this.city=city;
            return this;
        }
        public Builder technology(String technology){
            this.technology=technology;
            return this;
        }
        public Builder experience(int experience){
            this.experience=experience;
            return this;
        }

        public Employee build(){
            return new Employee(this);
        }


    }

    @Override
    public String toString() {
        return "Employee{" +
                "name='" + name + '\'' +
                ", age=" + age +
                ", city='" + city + '\'' +
                ", technology='" + technology + '\'' +
                ", experience=" + experience +
                '}';
    }
}
