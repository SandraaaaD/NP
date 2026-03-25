package z43;

import java.util.ArrayList;
import java.util.List;

public class PhoneBook {
    private List<Contact> lista_contacts;

    public PhoneBook() {
        this.lista_contacts=new ArrayList<>();
    }

    public void addContact(String name, String number) throws DuplicateNumberException{
        Contact nov_contact=new Contact(name,number);

        if (lista_contacts.contains(nov_contact)){
            throw new DuplicateNumberException("Duplicate number: "+number+"\n");
        }

        else
            lista_contacts.add(nov_contact);
    }

    public void contactsByNumber(String number){
        lista_contacts.stream().filter(contact -> contact.getNumber().contains(number)).sorted().forEach(contact -> System.out.println(contact));
        if (lista_contacts.stream().filter(contact -> contact.getNumber().contains(number)).count()==0)
            System.out.println("NOT FOUND");
    }

    public void contactsByName(String name){
        lista_contacts.stream().filter(contact -> contact.getName().equals(name)).sorted().forEach(contact -> System.out.println(contact));
        if (lista_contacts.stream().filter(contact -> contact.getName().equals(name)).count()==0)
            System.out.println("NOT FOUND");
    }
}
