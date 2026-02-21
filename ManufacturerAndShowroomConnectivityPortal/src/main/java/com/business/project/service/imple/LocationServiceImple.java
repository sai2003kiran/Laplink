package com.business.project.service.imple;

import com.business.project.service.LocationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class LocationServiceImple implements LocationService {

    @Autowired
    private RestTemplate restTemplate;


    /** ✅ Get all states for a given country */
    @Override
    public List<String> getStatesForCountry(String country) {
        try {
            String url = "https://countriesnow.space/api/v0.1/countries/states";

            // Java 8 compatible Map creation
            Map<String, String> requestBody = new HashMap<>();
            requestBody.put("country", country);

            Map<?, ?> response = restTemplate.postForObject(url, requestBody, Map.class);
            if (response == null || !response.containsKey("data")) return new ArrayList<>();

            Map<?, ?> data = (Map<?, ?>) response.get("data");
            Object statesObj = data.get("states");
            if (!(statesObj instanceof List)) return new ArrayList<>();

            List<Map<String, Object>> statesList = (List<Map<String, Object>>) statesObj;
            List<String> stateNames = new ArrayList<>();

            for (Map<String, Object> s : statesList) {
                if (s.containsKey("name")) {
                    stateNames.add((String) s.get("name"));
                }
            }
            return stateNames;
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    /** ✅ Get all cities for a given state */
    @Override
    public List<String> getCitiesForState(String country, String state) {
        try {
            String url = "https://countriesnow.space/api/v0.1/countries/state/cities";

            Map<String, String> requestBody = new HashMap<>();
            requestBody.put("country", country);
            requestBody.put("state", state);

            Map<?, ?> response = restTemplate.postForObject(url, requestBody, Map.class);
            if (response == null || !response.containsKey("data")) return new ArrayList<>();

            Object data = response.get("data");
            if (!(data instanceof List)) return new ArrayList<>();

            return (List<String>) data;
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }
}

