public class Patient extends Person implements Billable {
    private String diagnosis;
    private double outstandingBalance;

    public Patient() {
        super();
        diagnosis = "Not assigned";
        outstandingBalance = 0;
    }

    public Patient(String name, int age, String diagnosis, double outstandingBalance) {
        super(name, age);
        this.diagnosis = "Unknown";
        setDiagnosis(diagnosis);
        setOutstandingBalance(outstandingBalance);
    }

    public String getDiagnosis() {
        return diagnosis;
    }
    public double getOutstandingBalance(){
        return outstandingBalance;
    }

    public void setDiagnosis(String diagnosis) {
        if (diagnosis != null && !diagnosis.trim().isEmpty()) {
            this.diagnosis = diagnosis;
        }
    }

    public void setOutstandingBalance(double outstandingBalance) {
        if (outstandingBalance >= 0) {
            this.outstandingBalance = outstandingBalance;
        }
    }
    private boolean isValidAmount(double amount) {
        return Double.isFinite(amount) && amount > 0;
    }

    public boolean addCharge(double amount) {
        if (!isValidAmount(amount) || !Double.isFinite(outstandingBalance + amount)) {
            return false;
        }
        outstandingBalance += amount;
        return true;
    }

    public boolean payBill(double amount) {
        if (!isValidAmount(amount) || amount > outstandingBalance) {
            return false;
        }
        outstandingBalance -= amount;
        return true;
    }

    @Override
    public String toString() {
        return super.toString() + ", Diagnosis: " + diagnosis
                + ", Balance: " + outstandingBalance;
    }
}

