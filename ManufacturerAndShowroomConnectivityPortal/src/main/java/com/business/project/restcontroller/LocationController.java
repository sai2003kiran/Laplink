package com.business.project.restcontroller;

import com.business.project.service.CustomerService;
import com.business.project.service.LocationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/api")
public class LocationController {

    @Autowired
    private LocationService locationService;

    /** ✅ Get all states for a given country */
    @GetMapping("/states")
    public List<String> getStates(@RequestParam String country) {
        return locationService.getStatesForCountry(country);
    }

    /** ✅ Get all cities for a given country & state */
    @GetMapping("/cities")
    public List<String> getCities(@RequestParam String country, @RequestParam String state) {
        return locationService.getCitiesForState(country, state);
    }
}