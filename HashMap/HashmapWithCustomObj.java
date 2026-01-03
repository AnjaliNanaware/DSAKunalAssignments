import java.util.HashMap;
import java.util.Objects;

public class HashmapWithCustomObj {
    public static void main(String[] args) {

        HashMap<Person, String> map=new HashMap<>();
        Person p1=new Person("Alice",1);
        Person p2=new Person("Samar",2);
        Person p3=new Person("Alice",1);


        map.put(p1,"Engineer");
        map.put(p2,"Tester");

        map.put(p3,"Manager");//It will update Alice's entry
        System.out.println("Updated Designation of Alice: "+map.get(new Person("Alice",1)));


        Person sp=new Person("Samar",2);
        System.out.println("Designation of Samar: "+map.get(sp));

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

    @Override
    public int hashCode(){
        return Objects.hash(name,id);
    }

    @Override
    public boolean equals(Object obj){

        if(this == obj){
            return true;
        }

        if(obj == null){
            return false;
        }

        if(getClass() != obj.getClass()){
            return false;
        }

        Person other=(Person) obj;

        return id==other.getId() && Objects.equals(name,other.getName());
    }
}
