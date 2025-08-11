package com.model;
public class Customer {
    private String name;
    private String email;
    private String contact;
    private Address address; 
    
    public Customer() {
        System.out.println("");
    }
    
	
	// ✅ Dependency
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getContact() {
		return contact;
	}
	public void setContact(String contact) {
		this.contact = contact;
	}
	public Address getAddress() {
		return address;
	}
	public void setAddress(Address address) {
		this.address = address;
	}
	@Override
	public String toString() {
		return "Customer [name=" + name + ", email=" + email + ", contact=" + contact + ", address=" + address + "]";
	}
	public Customer(String name, String email, String contact, Address address) {
		super();
		this.name = name;
		this.email = email;
		this.contact = contact;
		this.address = address;
	}

    // Getters and Setters

    
    
   
}