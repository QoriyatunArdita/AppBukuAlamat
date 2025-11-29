public class Contact implements java.io.Serializable {
    private String name;
    private String phone;
    private String email;
    private String address; // singkat
    private String note;

    public Contact(String name, String phone, String email, String address, String note) {
        this.name = name; this.phone = phone; this.email = email; this.address = address; this.note = note;
    }

    // getters + setters
    public String getName(){return name;}
    public void setName(String name){this.name = name;}
    public String getPhone(){return phone;}
    public void setPhone(String phone){this.phone = phone;}
    public String getEmail(){return email;}
    public void setEmail(String email){this.email = email;}
    public String getAddress(){return address;}
    public void setAddress(String address){this.address = address;}
    public String getNote(){return note;}
    public void setNote(String note){this.note = note;}

    @Override
    public String toString(){
        // yang tampil di JList — gunakan nama (bisa ditambah no telp)
        return name + (phone != null && !phone.isEmpty() ? " — " + phone : "");
    }
}
