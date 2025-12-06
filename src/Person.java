public class Person implements Comparable<Person>{
    private String name;
    private int age;

    public Person(String name, int age){
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public int compareTo(Person p){
        if(this.age>p.age){
            return this.age - p.age;
        }else if(this.age==p.age){
            return 0;
        }else if(this.age<p.age){
            return p.age - this.age;
        }
        return 0;
    }
    public static void sort(Person[] person) {
        for (int i = 0; i < person.length; i++) {
            for (int j = 0; j < person.length - i - 1;j++) {
                if (person[j].compareTo(person[j + 1]) > 0) {
                    Person temp = person[j];
                    person[j] = person[j + 1];
                    person[j + 1] = temp;
                }
            }
        }
    }


    @Override
    public String toString() {
        return "Imie: " + name + " Wiek: " + age;
    }

}

