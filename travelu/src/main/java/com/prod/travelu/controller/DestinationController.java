package com.prod.travelu.controller;

import com.prod.travelu.entity.Destination;
import com.prod.travelu.service.DestinationService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController                          // tells Spring: this returns JSON, not HTML views
@RequestMapping("/api/destinations")     // base URL for every endpoint below
public class DestinationController {

    private final DestinationService destinationService;

    // constructor injection again - Spring hands us the Service automatically
    public DestinationController(DestinationService destinationService) {
        this.destinationService = destinationService;
    }

    // GET /api/destinations  -> list everything
    @GetMapping
    public ResponseEntity<List<Destination>> getAllDestinations() {
        return ResponseEntity.ok(destinationService.getAllDestinations());
    }

    // GET /api/destinations/5  -> get one by id
    @GetMapping("/{id}")
    public ResponseEntity<Destination> getDestinationById(@PathVariable Long id) {
        return ResponseEntity.ok(destinationService.getDestinationById(id));
    }

    // POST /api/destinations  -> create a new one (data comes in the request body as JSON)
    @PostMapping
    public ResponseEntity<Destination> createDestination(@RequestBody Destination destination) {
        Destination saved = destinationService.createDestination(destination);
        return ResponseEntity.ok(saved);
    }

    // DELETE /api/destinations/5  -> delete one by id
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDestination(@PathVariable Long id) {
        destinationService.deleteDestination(id);
        return ResponseEntity.noContent().build();
    }
}
