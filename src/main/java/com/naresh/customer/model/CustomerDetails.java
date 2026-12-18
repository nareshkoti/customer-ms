package com.naresh.customer.model;

import jakarta.persistence.AttributeOverride;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Entity
@Table(name = "CUSTOMER_DETAILS")
@AttributeOverride(name = "id", column = @Column(name = "CUST_ID"))
@Data
@EqualsAndHashCode(callSuper = true)
public class CustomerDetails extends History {

    private String name;

    private String mobileNumber;

    private String emailId;

    private int age;
}
