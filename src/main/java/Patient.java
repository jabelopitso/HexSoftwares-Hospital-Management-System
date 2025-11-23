public class Patient {
    private int id;
    private String name;
    private int age;
    private String gender;
    private String phone;
    
    public Patient(String name, int age, String gender, String phone) {
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.phone = phone;
    }
    
    public Patient(int id, String name, int age, String gender, String phone) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.phone = phone;
    }
    
    public int getId() { return id; }
    public String getName() { return name; }
    public int getAge() { return age; }
    public String getGender() { return gender; }
    public String getPhone() { return phone; }
    
    @Override
    public String toString() {
        return "Patient{id=" + id + ", name='" + name + "', age=" + age + ", gender='" + gender + "', phone='" + phone + "'}";
    }
}