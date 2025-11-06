
import app.myList;
/*
public class Main {
    public static void main(String[] args) {
        Student<String, String> s1 = new Student<>("s001","Alice","a@gmail.com");
        Student<Integer, String> s2 = new Student<>(1001, "Bob", "b@gmail");

        List<Student<?, String>> listStudent = new LinkedList<>();
        listStudent.add(s1);
        listStudent.add(s2);

        for(Student<?, String> s: listStudent) {
            System.out.println(s);
        }

    }

}


 */

public class Main {
    public static void main(String[] args) {
        myList<Integer> listInteger = new myList<Integer>();
        listInteger.add(1);
        listInteger.add(2);
        listInteger.add(3);
        listInteger.add(4);
        listInteger.add(5);
        listInteger.add(6);

        System.out.println("element 4: "+listInteger.get(4));
        System.out.println("element 1: "+listInteger.get(1));
        System.out.println("element 2: "+listInteger.get(2));


    }
}