package com.example.idocmapper.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlProperty;
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlElementWrapper;
import java.util.ArrayList;
import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public class E1edk01 {
    
    @JacksonXmlProperty(localName = "CURCY")
    private String currency;
    
    @JacksonXmlProperty(localName = "BSTKD")
    private String purchaseOrderNumber;
    
    @JacksonXmlProperty(localName = "E1EDK03")
    @JacksonXmlElementWrapper(useWrapping = false)
    private List<E1edk03> dates;
    
    @JacksonXmlProperty(localName = "E1EDK04")
    @JacksonXmlElementWrapper(useWrapping = false)
    private List<E1edk04> vendorInfo;
    
    public E1edk01() {
        this.dates = new ArrayList<>();
        this.vendorInfo = new ArrayList<>();
    }
    
    public String getCurrency() { return currency; }
    public void setCurrency(String currency) { this.currency = currency; }
    
    public String getPurchaseOrderNumber() { return purchaseOrderNumber; }
    public void setPurchaseOrderNumber(String purchaseOrderNumber) { this.purchaseOrderNumber = purchaseOrderNumber; }
    
    public List<E1edk03> getDates() { return dates; }
    public void setDates(List<E1edk03> dates) { this.dates = dates; }
    
    public List<E1edk04> getVendorInfo() { return vendorInfo; }
    public void setVendorInfo(List<E1edk04> vendorInfo) { this.vendorInfo = vendorInfo; }
}

