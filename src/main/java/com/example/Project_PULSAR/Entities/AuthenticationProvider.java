package com.example.Project_PULSAR.Entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="authentication_provider")
public class AuthenticationProvider {
    
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    @Column(name="auth_id")
    private Long authId;

    @ManyToOne
    @JoinColumn(name="user_id", referencedColumnName="user_id", nullable=false)
    private Users user;

    @Column(name="provider", nullable=false, length=40)
    private String provider;

    @Column(name="provider_subject", length=300)
    private String providerSubject;


    public AuthenticationProvider(){}

    public AuthenticationProvider(Users user, String provider, String providerSubject){
        this.user = user;
        this.provider = provider;
        this.providerSubject = providerSubject;
    }

    public Long getAuthId(){ return authId; }

    public Users getUser(){ return user;}

    public String getProvider(){ return provider; }

    public String getProviderSubject(){ return providerSubject; }

    public void setProvider(String provider){
        this.provider = provider;
    }
    public void setProviderSubject(String providerSubject){
        this.providerSubject = providerSubject;
    }
    public void setUser(Users user){
        this.user = user;
    }

}
