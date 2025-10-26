package com.example.idocmapper.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlProperty;
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlRootElement;

import java.util.ArrayList;
import java.util.List;

@JacksonXmlRootElement(localName = "IDOC")
@JsonIgnoreProperties(ignoreUnknown = true)
public class IdocDocument {
    
    @JacksonXmlProperty(localName = "EDI_DC40")
    private EdiDC40 header;
    
    @JacksonXmlProperty(localName = "E1EDK01")
    private E1edk01 documentHeader;
    
    @JacksonXmlProperty(localName = "E1EDKA1")
    private E1edka1 customer;
    
    @JacksonXmlProperty(localName = "E1EDP01")
    private List<E1edp01> items;
    
    public IdocDocument() {
        this.items = new ArrayList<>();
    }
    
    // Getters and setters
    public EdiDC40 getHeader() {
        return header;
    }
    
    public void setHeader(EdiDC40 header) {
        this.header = header;
    }
    
    public E1edk01 getDocumentHeader() {
        return documentHeader;
    }
    
    public void setDocumentHeader(E1edk01 documentHeader) {
        this.documentHeader = documentHeader;
    }
    
    public E1edka1 getCustomer() {
        return customer;
    }
    
    public void setCustomer(E1edka1 customer) {
        this.customer = customer;
    }
    
    public List<E1edp01> getItems() {
        return items;
    }
    
    public void setItems(List<E1edp01> items) {
        this.items = items;
    }
}

