package com.sayeed.art.model;

import jakarta.persistence.*;

@Entity
public class ArtworkSale {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String artist;

    // Getters 
    public Long getId(){ return id;}
    public String getArtist() { return artist;}
    // Setters
    public void setArtist(String artist) { 
        this.artist = artist;
    }
}   