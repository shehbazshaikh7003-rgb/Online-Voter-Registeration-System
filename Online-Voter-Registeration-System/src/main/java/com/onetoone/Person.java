package com.onetoone;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToOne;

@Entity
public class Person {

	@Id
	private int id;
	private String name;
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "votingid", unique = true)
	private VotingCard vcdetails;
	
	@ManyToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "pincode")
	private Address address;

	public Person() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Person(int id, String name, VotingCard vcdetails, Address address) {
		super();
		this.id = id;
		this.name = name;
		this.vcdetails = vcdetails;
		this.address = address;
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

	public VotingCard getVcdetails() {
		return vcdetails;
	}

	public void setVcdetails(VotingCard vcdetails) {
		this.vcdetails = vcdetails;
	}

	public Address getAddress() {
		return address;
	}

	public void setAddress(Address address) {
		this.address = address;
	}

	@Override
	public String toString() {
		return "Person [id=" + id + ", name=" + name + ", vcdetails=" + vcdetails + ", address=" + address + "]";
	}
	
	
	
	
}
