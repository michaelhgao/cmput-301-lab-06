package com.example.listycity;

/**
 * This is a class that defines a city.
 */
public class City implements Comparable<City> {
    /**
     * City name
     */
    private String city;
    /**
     * Province name
     */
    private String province;

    /**
     * Creates a City instance
     * @param city city name
     * @param province province name
     */
    City(String city, String province){
        this.city = city;
        this.province = province;
    }

    /**
     * Returns the city name
     * @return city name
     */
    String getCityName(){
        return this.city;
    }

    /**
     * Returns the province name
     * @return province name
     */
    String getProvinceName(){
        return this.province;
    }

    @Override
    public int compareTo(City o) {
        City city = (City) o;
        return this.city.compareTo(city.getCityName()); // this.city refers to the city name
    }
}