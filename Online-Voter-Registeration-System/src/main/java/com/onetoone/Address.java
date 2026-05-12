package com.onetoone;

import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.OneToMany;

@Entity
public class Address {

	@Id
	private int pincode;

	private String city;

	@OneToMany(mappedBy = "address", cascade = CascadeType.ALL)
	private List<Person> person;

	public Address() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Address(int pincode, String city) {
		super();
		this.pincode = pincode;
		this.city = city;
	}

	public Address(int pincode, String city, List<Person> person) {
		super();
		this.pincode = pincode;
		this.city = city;
		this.person = person;
	}

	public int getPincode() {
		return pincode;
	}

	public void setPincode(int pincode) {
		this.pincode = pincode;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public List<Person> getPerson() {
		return person;
	}

	public void setPerson(List<Person> person) {
		this.person = person;
		for (Person person2 : person) {
			person2.setAddress(this);
		}
	}

	@Override
	public String toString() {
		return "Address [pincode=" + pincode + ", city=" + city + ", person=" + person + "]";
	}

}
