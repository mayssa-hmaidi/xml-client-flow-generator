package com.btkbank.xmlgenerator;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "Client")
@XmlAccessorType(XmlAccessType.FIELD) // هذي مهمة 🔑
public class Client {
    
    @XmlElement
    private int id;

    @XmlElement
    private String name;

    @XmlElement
    private String email;

    // constructeur vide
    public Client() {}

    // constructeur
    public Client(int id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
    }

    // getters & setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
}
