public class Doctor extends Person{
    private String specialization;
    private double salary;

    public Doctor() {
        super();
        specialization = "Not assigned";
        salary = 0;
    }

    public Doctor(String name, int age, String specialization, double salary) {
        super(name, age);
        this.specialization = "Not assigned";
        setSpecialization(specialization);
        setSalary(salary);
    }

    public String getSpecialization() {
        return specialization;
    }
    public double getSalary(){
        return salary;
    }

    public void setSpecialization(String specialization) {
        if (specialization != null && !specialization.trim().isEmpty()) {
            this.specialization = specialization;
        }
    }

    public void setSalary(double salary) {
        if (Double.isFinite(salary) && salary >= 0) {
            this.salary = salary;
        }
    }
    @Override
    public String toString() {
        return super.toString() + ",specialization  : " + specialization
                + ", salary: " + salary;
    }
}
