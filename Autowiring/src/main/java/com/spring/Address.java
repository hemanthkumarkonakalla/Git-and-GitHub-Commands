package com.spring;

public class Address 
{
	
	int addressId;
	String streetName;
	
	public Address() {
		super();
	}

	public Address(int addressId, String streetName) {
		super();
		this.addressId = addressId;
		this.streetName = streetName;
	}

	public int getAddressId() {
		return addressId;
	}

	public void setAddressId(int addressId) {
		this.addressId = addressId;
	}

	public String getStreetName() {
		return streetName;
	}

	public void setStreetName(String streetName) {
		this.streetName = streetName;
	}

	@Override
	public String toString() {
		return "Address [addressId=" + addressId + ", streetName=" + streetName + "]";
	}

}
