package com.example.idocmapper.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public class E1edp19 {
    
    @JacksonXmlProperty(localName = "QUALF")
    private String qualifier;
    
    @JacksonXmlProperty(localName = "IDTNR")
    private String identifier;
    
    @JacksonXmlProperty(localName = "IDTNR_EXTERNAL")
    private String externalIdentifier;
    
    @JacksonXmlProperty(localName = "KTEXT")
    private String description;
    
    public String getQualifier() { return qualifier; }
    public void setQualifier(String qualifier) { this.qualifier = qualifier; }
    
    public String getIdentifier() { return identifier; }
    public void setIdentifier(String identifier) { this.identifier = identifier; }
    
    public String getExternalIdentifier() { return externalIdentifier; }
    public void setExternalIdentifier(String externalIdentifier) { this.externalIdentifier = externalIdentifier; }
    
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}

