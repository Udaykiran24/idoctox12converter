package com.example.idocmapper.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public class E1edka1 {
    
    @JacksonXmlProperty(localName = "PARVW")
    private String partnerFunction;
    
    @JacksonXmlProperty(localName = "PARTN")
    private String partnerNumber;
    
    @JacksonXmlProperty(localName = "NAME1")
    private String name;
    
    @JacksonXmlProperty(localName = "STRAS")
    private String street;
    
    @JacksonXmlProperty(localName = "ORT01")
    private String city;
    
    @JacksonXmlProperty(localName = "PSTLZ")
    private String postalCode;
    
    @JacksonXmlProperty(localName = "LAND1")
    private String country;
    
    @JacksonXmlProperty(localName = "TELF1")
    private String telephone;
    
    @JacksonXmlProperty(localName = "KNUMA")
    private String customerNumber;
    
    public String getPartnerFunction() { return partnerFunction; }
    public void setPartnerFunction(String partnerFunction) { this.partnerFunction = partnerFunction; }
    
    public String getPartnerNumber() { return partnerNumber; }
    public void setPartnerNumber(String partnerNumber) { this.partnerNumber = partnerNumber; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public String getStreet() { return street; }
    public void setStreet(String street) { this.street = street; }
    
    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }
    
    public String getPostalCode() { return postalCode; }
    public void setPostalCode(String postalCode) { this.postalCode = postalCode; }
    
    public String getCountry() { return country; }
    public void setCountry(String country) { this.country = country; }
    
    public String getTelephone() { return telephone; }
    public void setTelephone(String telephone) { this.telephone = telephone; }
    
    public String getCustomerNumber() { return customerNumber; }
    public void setCustomerNumber(String customerNumber) { this.customerNumber = customerNumber; }
}

