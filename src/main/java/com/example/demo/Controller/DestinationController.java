package com.example.demo.Controller;

import com.example.demo.Entity.Destination;
import com.example.demo.Service.DestinationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/destinations")
public class DestinationController {

    @Autowired
    private DestinationService destinationService;

    @GetMapping
    public String listDestinations(Model model) {
        List<Destination> destinations = destinationService.getAllDestinations();
        model.addAttribute("destinations", destinations);
        return "destinations"; // destinations.html view
    }

    @GetMapping("/{id}")
    public String getDestinationDetails(@PathVariable Long id, Model model) {
        Destination destination = destinationService.getDestinationById(id);
        if (destination == null) {
            return "redirect:/destinations";
        }
        model.addAttribute("destination", destination);
        return "destination-details"; // detailed view
    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("destination", new Destination());
        return "destination-form"; // create/update form
    }

    @PostMapping
    public String saveDestination(@ModelAttribute("destination") Destination destination) {
        destinationService.saveDestination(destination);
        return "redirect:/destinations";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Destination destination = destinationService.getDestinationById(id);
        if (destination == null) {
            return "redirect:/destinations";
        }
        model.addAttribute("destination", destination);
        return "destination-form";
    }

    @PostMapping("/update/{id}")
    public String updateDestination(@PathVariable Long id, @ModelAttribute("destination") Destination destination) {
        destinationService.updateDestination(id, destination);
        return "redirect:/destinations";
    }

    @GetMapping("/delete/{id}")
    public String deleteDestination(@PathVariable Long id) {
        destinationService.deleteDestination(id);
        return "redirect:/destinations";
    }
}
