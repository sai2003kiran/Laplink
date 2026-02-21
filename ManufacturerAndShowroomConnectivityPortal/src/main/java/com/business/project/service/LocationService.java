package com.business.project.service;

import java.util.List;

public interface LocationService {
    List<String> getStatesForCountry(String country);
    List<String> getCitiesForState(String country, String state);
}
