package app;

//import java.util.ArrayList;
import java.util.Arrays;
//import java.util.Objects;



/*
public class Student <K, E> {
    private K id;
    private String name;
    private String email;
    private E phone;


    public Student(String name, String email) {
        this.name = name;
        this.email = email;

    }
    public Student(K id, String name, String email){
        this.id = id;
        this.name = name;
        this.email = email;
        }

    public String getName(){
        return name;
        }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail(){
        return email;
    }

    @Override
    public String toString(){
        return "Student{" + "id=" + id + ", name=" + name + ", email=" + email + ", phone=" + phone + '}';
    }
}
*/

public class myList<E> {
    private int size = 0;
    private static final int DEFAULT_CAPACITY = 10;
    private Object elements[];

    public myList() {
        elements = new Object[DEFAULT_CAPACITY];
    }

    private void ensureCapa() {
        int newSize = elements.length * 2;
        elements = Arrays.copyOf(elements, newSize);
    }

    public void add(E e){
        if (size == elements.length) {
            ensureCapa();
        }
        elements[size++] = e;

    }

    public E get(int i){
        if (i >= size || i < 0) {
            throw new IndexOutOfBoundsException("Index: " + i + ", Size: " + i);
        }
        return (E) elements[i];
    }
}