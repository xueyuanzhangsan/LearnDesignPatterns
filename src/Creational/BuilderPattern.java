package Creational;

/**

 * Builder Pattern
 * 建造者模式：一步一步构建复杂对象
 */
public class BuilderPattern {
    public static void main(String[] args) {
        Student student = new Student.Builder().name("John").age(11).build();
        System.out.println(student.name);
        System.out.println(student.age);
    }
}

class Student {
    public String name;
    public int age;

    private Student(Builder builder) {
        this.name = builder.name;
        this.age = builder.age;
    }

    static class Builder {
        private String name;
        private int age;

        public Builder name(String name) {
            this.name = name;
            return this;
        }

        public Builder age(int age) {
            this.age = age;
            return this;
        }

        public Student build() {
            return new Student(this);
        }

    }
}

