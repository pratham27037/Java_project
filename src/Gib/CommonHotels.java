package Gib;

import java.util.*;
import java.util.stream.Collectors;

public class CommonHotels {

    public static List<String> getCommonHotel( Map<String, List<String>> HotelList){
        List<String> ans = null;
        if(HotelList == null || HotelList.isEmpty()){
            return ans;
        }
        // Initialize the commonHotels set with the first list of hotels
        // Iterate through the rest of the lists and retain only the common hotels
        Set<String> commonHotels = new HashSet<>(HotelList.values().iterator().next());
        // Iterate through the hotel lists and retain only those that are present in all lists
        // This will ensure that we only keep hotels that are common across all lists
        // Using streams to filter the common hotels
        // Iterate through each list of hotels in the HotelList map
        // and retain only those hotels that are present in the commonHotels set
         return commonHotels.stream()
                .filter(hotel -> HotelList.values().stream()
                        .allMatch(hotels -> hotels.contains(hotel)))
                .collect(Collectors.toList());
    }

    public static void main(String args[]){
        Map<String, List<String>> HotelList = new HashMap<>();
        HotelList.put("c1", Arrays.asList("h1","h2","h3"));
        HotelList.put("c2", Arrays.asList("h2","h3"));
        HotelList.put("c3", Arrays.asList("h4","h2","h3"));
        HotelList.put("c4", Arrays.asList("h1","h2","h3","h4"));
        List<String> ans = getCommonHotel(HotelList);

        for(String hotel : ans) {
            System.out.println(hotel);
        }
    }
}
