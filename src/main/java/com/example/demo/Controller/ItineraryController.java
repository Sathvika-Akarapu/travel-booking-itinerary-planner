package com.example.demo.Controller;

import com.example.demo.Entity.Itinerary;
import com.example.demo.Entity.Booking;
import com.example.demo.Service.ItineraryService;
import com.example.demo.Service.BookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/itineraries")
public class ItineraryController {

    @Autowired
    private ItineraryService itineraryService;

    @Autowired
    private BookingService bookingService;

    @GetMapping
    public String listItineraries(Model model) {
        List<Itinerary> itineraries = itineraryService.getAllItineraries();
        model.addAttribute("itineraries", itineraries);
        return "itineraries"; // itineraries.html
    }

    @GetMapping("/booking/{bookingId}")
    public String getItinerariesByBooking(@PathVariable Long bookingId, Model model) {
        List<Itinerary> itineraries = itineraryService.getItinerariesByBookingId(bookingId);
        model.addAttribute("itineraries", itineraries);
        return "itineraries";
    }

    @GetMapping("/create")
    public String showCreateForm(Model model) {
        model.addAttribute("itinerary", new Itinerary());
        model.addAttribute("bookings", bookingService.getAllBookings()); // List of all bookings
        return "itinerary-form"; // form will use bookings to select one
    }

    @PostMapping("/create")
    public String createItinerary(@ModelAttribute("itinerary") Itinerary itinerary) {
        itineraryService.saveItinerary(itinerary);
        return "redirect:/itineraries";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Itinerary itinerary = itineraryService.getItineraryById(id);
        if (itinerary == null) {
            return "redirect:/itineraries";
        }
        model.addAttribute("itinerary", itinerary);
        model.addAttribute("bookings", bookingService.getAllBookings()); // Pass booking list again for dropdown
        return "itinerary-form";
    }

    @PostMapping("/update/{id}")
    public String updateItinerary(@PathVariable Long id, @ModelAttribute("itinerary") Itinerary itinerary) {
        itineraryService.updateItinerary(id, itinerary);
        return "redirect:/itineraries";
    }

    @GetMapping("/delete/{id}")
    public String deleteItinerary(@PathVariable Long id) {
        itineraryService.deleteItinerary(id);
        return "redirect:/itineraries";
    }

    @GetMapping("/{id}")
    public String viewItinerary(@PathVariable Long id, Model model) {
        Itinerary itinerary = itineraryService.getItineraryById(id);
        if (itinerary == null) {
            return "redirect:/itineraries";
        }
        model.addAttribute("itinerary", itinerary);
        return "itinerary-details";
    }
}
