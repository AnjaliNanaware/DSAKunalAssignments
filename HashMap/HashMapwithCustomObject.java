package HashMap;

import java.util.HashMap;

public class HashmapWithCustomObj {
    public static void main(String[] args) {

        HashMap<Person, String> map=new HashMap<>();
        Person p1=new Person("Alice",1);
        Person p2=new Person("Samar",2);
        Person p3=new Person("Alice",1);


        map.put(p1,"Engineer");
        map.put(p2,"Tester");
        map.put(p3,"Manager");//It will not update Alice's entry instead it will create new entry

        //Now we want to retrieve data of samar
        Person sp=new Person("Samar",2);
        System.out.println(map.get(sp)); //get() may fail to find the value.
    }
}

class Person{

    String name;
    int id;

    public Person(String name, int id) {
        this.name = name;
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }


}

