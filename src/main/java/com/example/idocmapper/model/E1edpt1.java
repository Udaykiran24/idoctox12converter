package com.example.idocmapper.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public class E1edpt1 {
    
    @JacksonXmlProperty(localName = "TDID")
    private String textId;
    
    @JacksonXmlProperty(localName = "TEXT")
    private String text;
    
    public String getTextId() { return textId; }
    public void setTextId(String textId) { this.textId = textId; }
    
    public String getText() { return text; }
    public void setText(String text) { this.text = text; }
}

