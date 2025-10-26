package com.example.idocmapper.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public class EdiDC40 {
    
    @JacksonXmlProperty(localName = "SNDPRN")
    private String senderPartnerNumber;
    
    @JacksonXmlProperty(localName = "RCVPRN")
    private String receiverPartnerNumber;
    
    @JacksonXmlProperty(localName = "IDOCNUMBER")
    private String idocNumber;
    
    @JacksonXmlProperty(localName = "IDOCTYP")
    private String idocType;
    
    @JacksonXmlProperty(localName = "MESTYP")
    private String messageType;
    
    public String getSenderPartnerNumber() { return senderPartnerNumber; }
    public void setSenderPartnerNumber(String senderPartnerNumber) { this.senderPartnerNumber = senderPartnerNumber; }
    
    public String getReceiverPartnerNumber() { return receiverPartnerNumber; }
    public void setReceiverPartnerNumber(String receiverPartnerNumber) { this.receiverPartnerNumber = receiverPartnerNumber; }
    
    public String getIdocNumber() { return idocNumber; }
    public void setIdocNumber(String idocNumber) { this.idocNumber = idocNumber; }
    
    public String getIdocType() { return idocType; }
    public void setIdocType(String idocType) { this.idocType = idocType; }
    
    public String getMessageType() { return messageType; }
    public void setMessageType(String messageType) { this.messageType = messageType; }
}

