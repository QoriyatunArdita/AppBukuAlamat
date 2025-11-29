import java.util.ArrayList;
import java.util.List;

public class AddressBookManager {
    private final List<Contact> contacts = new ArrayList<>();

    public List<Contact> getAll(){ return contacts; }
    public void add(Contact c){ contacts.add(c); }
    public void update(int idx, Contact c){ contacts.set(idx, c); }
    public void delete(int idx){ contacts.remove(idx); }
    public void clear(){ contacts.clear(); }
    public int size(){ return contacts.size(); }
    public Contact get(int idx){ return contacts.get(idx); }
}
