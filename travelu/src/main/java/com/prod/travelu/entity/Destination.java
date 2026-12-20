package com.prod.travelu.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;


@Entity
public class Destination {
	@Id   // primary key column
    @GeneratedValue(strategy = GenerationType.IDENTITY)   
private Long id;
private String name;
private String country;
private String description;
private String bestTimeToVisit;
private String imageUrl;
private Integer popularity;

public Destination() {
   
}

public Destination(String name, String country, String description,
        String bestTimeToVisit, String imageUrl,Integer popularity ) {
this.name = name;
this.country = country;
this.description = description;
this.bestTimeToVisit = bestTimeToVisit;
this.imageUrl = imageUrl;
this.popularity=popularity;
}

public String getName()
{
	return name;
}
public void setName(String name)
{
	this.name=name;
}
public String getCountry()
{
	return country;
}
public void setCountry(String country)
{
	this.country=country;
}
public String getDescription()
{
	return description;
}
public void setDescription(String description)
{
	this.description=description;
}
public String getBestTimeToVisit() {
    return bestTimeToVisit;
}

public void setBestTimeToVisit(String bestTimeToVisit) {
    this.bestTimeToVisit = bestTimeToVisit;
}

public String getImageUrl() {
    return imageUrl;
}

public void setImageUrl(String imageUrl) {
    this.imageUrl = imageUrl;
}
public Integer getPoularity()
{
	return popularity;
}
public void setPopularity(Integer popularity)
{
	this.popularity=popularity;
}

}
