package com.example.demo.model;

import ch.hsr.geohash.GeoHash;

public class GeoHashUtil {

    public static String encode(double lat, double lng) {
        return GeoHash.geoHashStringWithCharacterPrecision(
                lat,
                lng,
                6 // precision 1.2km x 0.6km
        );
    }
}