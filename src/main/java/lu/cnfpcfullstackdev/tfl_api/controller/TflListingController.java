package lu.cnfpcfullstackdev.tfl_api.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import lu.cnfpcfullstackdev.tfl_api.dto.request.CreateListingRequestDTO;
import lu.cnfpcfullstackdev.tfl_api.dto.request.UpdateListingRequestDTO;
import lu.cnfpcfullstackdev.tfl_api.dto.response.ListingResponseDTO;
import lu.cnfpcfullstackdev.tfl_api.service.TflListingService;



@RestController

@RequestMapping("/api/listings")
public class TflListingController {
    
    @Autowired
    private TflListingService listingService;

    //Get All listings
    //Anyone authenticated can see the listings. 

    @GetMapping
    @PreAuthorize("permitAll()")
    public List<ListingResponseDTO> getAllListings() {
        return listingService.getAllListings();
    }

    //Get Listing by ID
    @GetMapping("/{id}")
    @PreAuthorize("permitAll()")
    public ListingResponseDTO getListingById(@PathVariable Long id) {
        return listingService.getListingById(id);
    }

    //POST - Create a new listing
    @PostMapping
    @PreAuthorize("hasRole('BUSINESS')")
    public ResponseEntity<ListingResponseDTO> createListing(@RequestBody CreateListingRequestDTO dto) {
       
        ListingResponseDTO created = listingService.createListing(dto);
        
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }
    
    //Get - search by status
    @GetMapping("/search")
    @PreAuthorize("permitAll()")
    public List<ListingResponseDTO> getListingByStatus(@RequestParam String status) {
        return listingService.searchByStatus(status);
    }

    // PUT - Update listing
    @PutMapping("/{id}")
    @PreAuthorize("hasRole('BUSINESS')")
    public ListingResponseDTO updateListing(@PathVariable Long id, @RequestBody UpdateListingRequestDTO updatedListing) {
        return listingService.updateListing(id, updatedListing);
    }
    
    // DELETE - Remove listing
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('BUSINESS')")
    public ResponseEntity<Void> deleteListing(@PathVariable Long id) {
        listingService.deleteListing(id);
        return ResponseEntity.noContent().build();
    }
    
}
