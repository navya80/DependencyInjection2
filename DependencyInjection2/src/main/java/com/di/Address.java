package com.di;

public class Address {
	private String hno;
	private String street;
	private String pincode;
	private String city;
	private String state;
	public Address() {
		// TODO Auto-generated constructor stub
	}
	public Address(String hno, String street, String pincode, String city, String state) {
		super();
		this.hno = hno;
		this.street = street;
		this.pincode = pincode;
		this.city = city;
		this.state = state;
	}
	public String getHno() {
		return hno;
	}
	public void setHno(String hno) {
		this.hno = hno;
	}
	public String getStreet() {
		return street;
	}
	public void setStreet(String street) {
		this.street = street;
	}
	public String getPincode() {
		return pincode;
	}
	public void setPincode(String pincode) {
		this.pincode = pincode;
	}
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	public String getState() {
		return state;
	}
	public void setState(String state) {
		this.state = state;
	}
	@Override
	public String toString() {
		return "Address [hno=" + hno + ", street=" + street + ", pincode=" + pincode + ", city=" + city + ", state="
				+ state + "]";
	}
	

}
