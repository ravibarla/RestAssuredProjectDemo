package testdata;

import pojo.AddPlacePojo;
import pojo.LocationPojo;

import java.util.ArrayList;

public class TestDataBuild {
    public AddPlacePojo addPlacePayload(String name, String address, String language) {
        AddPlacePojo place = new AddPlacePojo();
        place.setName(name);
        place.setAddress(address);
        place.setLanguage(language);

        LocationPojo location = new LocationPojo();
        location.setLat(-38.383494);
        location.setLng(33.427362);
        place.setLocation(location);
        place.setAccuracy(50);
        place.setPhoneNumber("(+91) 983 893 3937");

        ArrayList<String> types = new ArrayList<>();
        types.add("shoe park");
        types.add("shop");
        place.setTypes(types);

        place.setWebsite("www.google.com");
        return place;
    }
}
