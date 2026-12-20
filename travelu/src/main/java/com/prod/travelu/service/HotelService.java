package com.prod.travelu.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

@Service
public class HotelService {
	@Value("${rapidapi.key}")
	private String rapidApiKey;
	@Value("${rapidapi.host}")
    private String rapidApiHost;
	public final WebClient webClient;
	@Bean
	public WebClient.Builder webClientBuilder() {
	    return WebClient.builder();
	}
	
	public HotelService()
	{
		this.webClient = WebClient.builder()
                .baseUrl("https://booking-com18.p.rapidapi.com")
                .build();
	}
	public String searchLocation(String cityName) {
	    return webClient.get()
	            .uri(uriBuilder -> uriBuilder
	                    .path("/web/stays/auto-complete")
	                    .queryParam("query", cityName)
	                    .build())
	            .header("x-rapidapi-key", rapidApiKey)
	            .header("x-rapidapi-host", rapidApiHost)
	            .retrieve()
	            .bodyToMono(String.class)
	            .block();
	}

	// Step 2: search hotels using destId from step 1
	public String searchHotels(String destId, String destType, String checkIn, String checkOut) {
	    return webClient.get()
	            .uri(uriBuilder -> uriBuilder
	                    .path("/web/stays/search")
	                    .queryParam("destId", destId)
	                    .queryParam("destType", destType)
	                    .queryParam("checkIn", checkIn)
	                    .queryParam("checkOut", checkOut)
	                    .build())
	            .header("x-rapidapi-key", rapidApiKey)
	            .header("x-rapidapi-host", rapidApiHost)
	            .retrieve()
	            .bodyToMono(String.class)
	            .block();
	}

	// Step 3: get hotel details using id from step 2
	public String getHotelDetails(String id, String checkIn,
	                               String checkOut, int adults, int rooms) {
	    return webClient.get()
	            .uri(uriBuilder -> uriBuilder
	                    .path("/web/stays/details")
	                    .queryParam("id", id)
	                    .queryParam("checkIn", checkIn)
	                    .queryParam("checkOut", checkOut)
	                    .queryParam("adults", adults)
	                    .queryParam("rooms", rooms)
	                    .queryParam("currency", "INR")
	                    .build())
	            .header("x-rapidapi-key", rapidApiKey)
	            .header("x-rapidapi-host", rapidApiHost)
	            .retrieve()
	            .bodyToMono(String.class)
	            .block();
	}
}
