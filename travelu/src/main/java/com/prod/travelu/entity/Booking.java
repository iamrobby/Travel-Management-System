package com.prod.travelu.entity;

import java.time.*;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "booking")
public class Booking {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	@ManyToOne
	@JoinColumn(name="user_id",nullable=false)
	private User user;
	@ManyToOne
	@JoinColumn(name="destination_id",nullable=true)
	private Destination destination;
	private LocalDate checkInDate;
	private LocalDate checkOutDate;
	private String bookingType;
	private String status;
	private Double totalPrice;
	private String hotelId;   
	private String hotelName;
	
	public Booking() {
		
	}
	public Booking(Destination destination, User user, LocalDate checkInDate, LocalDate checkOutDate,String bookingType,String status,Double totalPrice,String hotelId, String hotelName)
	{
		this.user=user;
		this.destination=destination;
		this.checkInDate=checkInDate;
		this.checkOutDate=checkOutDate;
		this.bookingType=bookingType;
		this.status=status;
		this.totalPrice=totalPrice;
		this.hotelId=hotelId;
		this.hotelName=hotelName;
	}
	public User getUser()
	{
		return user;
	}
	public void setUser(User user)
	{
		this.user=user;
	}
	public Destination getDestination()
	{
		return destination;
	}
	public void setDestination(Destination destination)
	{
		this.destination=destination;
	}
	public LocalDate getCheckInDate()
	{
		return checkInDate;
	}
	public void setCheckInDate(LocalDate checkInDate)
	{
		this.checkInDate=checkInDate;
	}
	public LocalDate getCheckOutDate()
	{
		return checkOutDate;
	}
	public void setCheckOutDate(LocalDate checkOutDate)
	{
		this.checkOutDate=checkOutDate;
	}
	public String getBookingType()
	{
		return bookingType;
	}
	public void setBookingType(String bookingType)
	{
		this.bookingType=bookingType;
	}
	public String getStatus()
	{
		return status;
	}
	public void setStatus(String status)
	{
		this.status=status;
	}
	public Double getTotalPrice()
	{
		return totalPrice;
	}
	public void setTotalPrice(Double totalPrice)
	{
		this.totalPrice=totalPrice;
	}
	public String gethotelId()
	{
		return hotelId;
	}
	public void sethotelId(String hotelId)
	{
		this.hotelId=hotelId;
	}
	public String gethotelName()
	{
		return hotelName;
	}
	public void sethotelName(String hotelName)
	{
		this.hotelName=hotelName;
	}
	
	
}
