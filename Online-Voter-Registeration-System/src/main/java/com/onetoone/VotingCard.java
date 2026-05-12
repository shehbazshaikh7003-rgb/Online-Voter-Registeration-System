package com.onetoone;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.OneToOne;

@Entity
public class VotingCard {

	@Id
	private int votingid;

	private String city;

	@OneToOne(mappedBy = "vcdetails")
	private Person person;

	public int getVotingid() {
		return votingid;
	}

	public void setVotingid(int votingid) {
		this.votingid = votingid;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public VotingCard() {
		super();
		// TODO Auto-generated constructor stub
	}

	public VotingCard(int votingid, String city) {
		super();
		this.votingid = votingid;
		this.city = city;
	}

	@Override
	public String toString() {
		return "VotingCard [votingid=" + votingid + ", city=" + city + "]";
	}

}
