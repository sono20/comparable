//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Person[] p = new Person[]{
                new Person("Mati", 14),
                new Person("Klaudia", 19),
                new Person("Piotr", 22),
                new Person("Marysia", 17),
                new Person("Baga", 27)
        };
        Person.sort(p);
        for (Person o : p){
            System.out.println(o);
        }


    }
}