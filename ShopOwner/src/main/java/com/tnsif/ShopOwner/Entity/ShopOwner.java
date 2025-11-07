package com.tnsif.ShopOwner.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.*;

@Entity
@Table(name = "shop_owners")
public class ShopOwner {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "O_id", nullable = false)
    private String name;

    @Column(name = "O_email", unique = true, nullable = false)
    private String email;

    private String phone;
    private String shopName;
    private String address;
    private String gstNumber;


    public ShopOwner() {
    }

    public ShopOwner(String name, String email, String phone, String shopName, String address, String gstNumber) {
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.shopName = shopName;
        this.address = address;
        this.gstNumber = gstNumber;
    }

    // getters/setters for id, name, email, phone, shopName, address, gstNumber, version

    public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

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

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	public String getShopName() {
		return shopName;
	}

	public void setShopName(String shopName) {
		this.shopName = shopName;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getGstNumber() {
		return gstNumber;
	}

	public void setGstNumber(String gstNumber) {
		this.gstNumber = gstNumber;
	}


	@Override
    public String toString() {
        return "ShopOwner [id=" + id + ", name=" + name + ", email=" + email
                + ", phone=" + phone + ", shopName=" + shopName + ", address=" + address
                + ", gstNumber=" + gstNumber + "]";
    }
}

