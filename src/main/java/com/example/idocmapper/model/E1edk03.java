package com.example.idocmapper.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public class E1edk03 {
    
    @JacksonXmlProperty(localName = "IDDAT")
    private String dateType;
    
    @JacksonXmlProperty(localName = "DATUM")
    private String date;
    
    @JacksonXmlProperty(localName = "UZEIT")
    private String time;
    
    public String getDateType() { return dateType; }
    public void setDateType(String dateType) { this.dateType = dateType; }
    
    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }
    
    public String getTime() { return time; }
    public void setTime(String time) { this.time = time; }
}

