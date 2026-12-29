public class Person {
    protected int id;
    private String name;
    private int age;
    private static int idGenerator = 1;

    public Person(){
        id = idGenerator++;
        name = "Unknown";
        age = 0;
    }
    public Person(String name, int age){
        this(); //calling constructor
        setName(name);
        setAge(age);
    }

    public int getId() {
        return id;
    }
    public String getName(){
        return name;
    }
    public int getAge(){
        return age;
    }

    public void setName(String name){
        if (name != null && !name.trim().isEmpty()){
            this.name = name;
        }
    }

    public void setAge(int age){
        if (age >= 0 && age <= 120){
            this.age = age;
        }
    }

    public void displayInfo(){
        System.out.println(this);
    }
    @Override
    public String toString() {
        return "ID: " + id + ", Name: " + name + ", Age: " + age;
    }

}
