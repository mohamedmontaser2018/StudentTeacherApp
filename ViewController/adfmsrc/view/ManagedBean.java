package view;

public class ManagedBean {
    public ManagedBean() {
        super();
    }
    
    private String firstName;
    private String LastName;
    private String rollNo;
    private String Subject;
    private String email;
    private String gender;
    private boolean dispForm;

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getGender() {
        return gender;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setLastName(String LastName) {
        this.LastName = LastName;
    }

    public String getLastName() {
        return LastName;
    }

    public void setRollNo(String rollNo) {
        this.rollNo = rollNo;
    }

    public String getRollNo() {
        return rollNo;
    }

    public void setSubject(String Subject) {
        this.Subject = Subject;
    }

    public String getSubject() {
        return Subject;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getEmail() {
        return email;
    }

    public void setDispForm(boolean dispForm) {
        this.dispForm = dispForm;
    }

    public boolean isDispForm() {
        return dispForm;
    }
}
