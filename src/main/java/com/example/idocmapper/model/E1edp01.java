package com.example.idocmapper.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlProperty;
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlElementWrapper;

import java.util.ArrayList;
import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public class E1edp01 {
    
    @JacksonXmlProperty(localName = "POSEX")
    private String lineNumber;
    
    @JacksonXmlProperty(localName = "MENGE")
    private String quantity;
    
    @JacksonXmlProperty(localName = "MENEE")
    private String unitOfMeasure;
    
    @JacksonXmlProperty(localName = "NETWR")
    private String netValue;
    
    @JacksonXmlProperty(localName = "KDMAT")
    private String customerMaterial;
    
    @JacksonXmlProperty(localName = "MATNR")
    private String materialNumber;
    
    @JacksonXmlProperty(localName = "E1EDP19")
    @JacksonXmlElementWrapper(useWrapping = false)
    private List<E1edp19> identifiers;
    
    @JacksonXmlProperty(localName = "E1EDPT1")
    private E1edpt1 text;
    
    public E1edp01() {
        this.identifiers = new ArrayList<>();
    }
    
    public String getLineNumber() { return lineNumber; }
    public void setLineNumber(String lineNumber) { this.lineNumber = lineNumber; }
    
    public String getQuantity() { return quantity; }
    public void setQuantity(String quantity) { this.quantity = quantity; }
    
    public String getUnitOfMeasure() { return unitOfMeasure; }
    public void setUnitOfMeasure(String unitOfMeasure) { this.unitOfMeasure = unitOfMeasure; }
    
    public String getNetValue() { return netValue; }
    public void setNetValue(String netValue) { this.netValue = netValue; }
    
    public String getCustomerMaterial() { return customerMaterial; }
    public void setCustomerMaterial(String customerMaterial) { this.customerMaterial = customerMaterial; }
    
    public String getMaterialNumber() { return materialNumber; }
    public void setMaterialNumber(String materialNumber) { this.materialNumber = materialNumber; }
    
    public List<E1edp19> getIdentifiers() { return identifiers; }
    public void setIdentifiers(List<E1edp19> identifiers) { this.identifiers = identifiers; }
    
    public E1edpt1 getText() { return text; }
    public void setText(E1edpt1 text) { this.text = text; }
}

