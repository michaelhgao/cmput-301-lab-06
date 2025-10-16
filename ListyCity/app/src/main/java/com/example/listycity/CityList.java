package com.example.listycity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * This is a class that keeps a list of city objects
 */
public class CityList {
    private List<City> cities = new ArrayList<>();

    /**
     * This adds a city to the list if the city does not exist
     * @param city adds this city to the list
     * This is a candidate city to add
     */
    public void add(City city) {
        if (cities.contains(city)) {
            throw new IllegalArgumentException();
        }
        cities.add(city);
    }

    /**
     * This returns a sorted list of cities
     * @return
     * Return the sorted list
     */
    public List<City> getCities() {
        List<City> list = cities;
        Collections.sort(list);
        return list;
    }

    /**
     * Checks if the city exists in the city list. If it does, delete it.
     * @param city checks if this city is in the list
     * @return
     * Number of cities in the list
     */
    public int hasCity(City city) {
        if (!this.cities.contains(city)) {
            throw new IllegalArgumentException();
        }
        cities.remove(city);
        return cities.size();
    }
}
