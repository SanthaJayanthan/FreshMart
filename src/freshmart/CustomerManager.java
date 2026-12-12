package freshmart;

import java.util.ArrayList;

public class CustomerManager {

    // list to keep all customers
    private ArrayList<Customer> customers = new ArrayList<>();

    // register customer, false if a field is empty or the NIC is already used
    public boolean registerCustomer(Customer customer) {
        if (isEmpty(customer.getNic()) || isEmpty(customer.getFullName())
                || isEmpty(customer.getContactNumber())
                || isEmpty(customer.getDeliveryAddress())
                || isEmpty(customer.getEmail())) {
            return false;
        }
        if (findByNic(customer.getNic()) != null) {
            return false;
        }
        customers.add(customer);
        return true;
    }

    // find a customer by NIC, null if not found
    public Customer findByNic(String nic) {
        for (Customer c : customers) {
            if (c.getNic().equalsIgnoreCase(nic)) {
                return c;
            }
        }
        return null;
    }

    // update customer details, false if not found or a field is empty
    public boolean updateCustomer(String nic, String fullName, String contactNumber,
                                  String deliveryAddress, String email) {
        Customer c = findByNic(nic);
        if (c == null) {
            return false;
        }
        if (isEmpty(fullName) || isEmpty(contactNumber)
                || isEmpty(deliveryAddress) || isEmpty(email)) {
            return false;
        }
        c.setFullName(fullName);
        c.setContactNumber(contactNumber);
        c.setDeliveryAddress(deliveryAddress);
        c.setEmail(email);
        return true;
    }

    // check if a text is empty
    private boolean isEmpty(String text) {
        return text == null || text.trim().isEmpty();
    }
}