package model;


public class reader {
    private int id;
    private String name;
    private String phone;
    private int totalBorrowed;

    public reader(int id, String name, String phone) {
        this.id = id;
        this.name = name;
        this.phone = phone;
        this.totalBorrowed = 0;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public int getTotalBorrowed() {
        return totalBorrowed;
    }

    public void setTotalBorrowed(int totalBorrowed) {
        this.totalBorrowed = totalBorrowed;
    }

    @Override
    public String toString() {
        return "Reader{id=" + id +
                ", name='" + name + '\'' +
                ", phone='" + phone + '\'' +
                '}';
    }
}
