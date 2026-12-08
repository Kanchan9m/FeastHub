package com.example.project.seeder;

import java.math.BigDecimal;
import java.util.List;

public class RestaurantSeedData {

    public record MenuData(
            String name,
            String description,
            String category,
            BigDecimal price,
            String image,
            boolean veg,
            double rating,
            int ratingCount
    ) {}

    public record RestaurantData(
            String name,
            String address,
            String phone,
            String state,
            String city,
            String country,
            String pincode,
            String image,
            String openingTime,
            String closingTime,
            List<String> openDays,
            List<MenuData> menu
    ) {}

    public static List<RestaurantData> getRestaurants() {

        return List.of(new RestaurantData(
                        "Bukhara",
                        "Main Market, Delhi",
                        "9876543210",
                        "Delhi",
                        "New Delhi",
                        "India",
                        "110001",
                        "https://images.unsplash.com/photo-1517248135467-4c7edcad34c4",
                        "08:00",
                        "23:00",
                        List.of("MONDAY", "TUESDAY", "WEDNESDAY", "THURSDAY", "FRIDAY", "SATURDAY", "SUNDAY"),
                        List.of(new MenuData(
                                        "Dal Bukhara",
                                        "Signature North Indian dish",
                                        "Main Course",
                                        new BigDecimal("403.00"),
                                        "https://images.unsplash.com/photo-1668236543090-82eba5ee5976",
                                        true,
                                        4.8,
                                        125),
                                new MenuData(
                                        "Paneer Tikka",
                                        "Grilled paneer with spices",
                                        "Starters",
                                        new BigDecimal("250.00"),
                                        "https://images.unsplash.com/photo-1666001120694-3ebe8fd207be?w=600&auto=format&fit=crop&q=60&ixlib=rb-4.1.0&ixid=NHwxMjA3fDA%3D",
                                        true,
                                        4.3,
                                        125
                                ),
                                new MenuData(
                                        "Butter Naan",
                                        "Soft Indian bread",
                                        "Breads",
                                        new BigDecimal("60.00"),
                                        "https://images.unsplash.com/photo-1633030318854-b076ff72770f?w=600&auto=format&fit=crop&q=60&ixlib=rb-4.1.0&ixid=NHwxMjA3fDA%3D",
                                        true,
                                        4.5,
                                        125
                                )
                        )
                ),

                new RestaurantData("Pizza Corner",
                        "Sector 18, Noida",
                        "9876543211",
                        "Uttar Pradesh",
                        "Noida",
                        "India",
                        "201301",
                        "https://images.unsplash.com/photo-1513104890138-7c749659a591",
                        "10:00",
                        "23:00",
                        List.of("MONDAY", "TUESDAY", "WEDNESDAY",
                                "THURSDAY", "FRIDAY", "SATURDAY", "SUNDAY"),
                        List.of(
                                new MenuData(
                                        "Margherita Pizza",
                                        "Classic cheese pizza",
                                        "Pizza",
                                        new BigDecimal("299.00"),
                                        "https://images.unsplash.com/photo-1574071318508-1cdbab80d002?w=600&auto=format&fit=crop&q=60&ixlib=rb-4.1.0&ixid=NHwxMjA3fDA%3D",
                                        true,
                                        4.5,
                                        125
                                ),
                                new MenuData(
                                        "Farmhouse Pizza",
                                        "Pizza with fresh vegetables",
                                        "Pizza",
                                        new BigDecimal("399.00"),
                                        "https://images.unsplash.com/photo-1700760934249-93efbb574d23?w=600&auto=format&fit=crop&q=60&ixlib=rb-4.1.0&ixid=NHwxMjA3fDA%3D",
                                        true,
                                        4.6,
                                        125
                                ),
                                new MenuData(
                                        "Chicken Pizza",
                                        "Pizza with fresh chicken",
                                        "Pizza",
                                        new BigDecimal("399.00"),
                                        "https://images.unsplash.com/photo-1597715469889-dd75fe4a1765?w=600&auto=format&fit=crop&q=60&ixlib=rb-4.1.0&ixid=NHwxMjA3fDA%3D",
                                        false,
                                        4.5,
                                        125
                                )
                        )
                ),

                new RestaurantData(
                        "Burger House",
                        "Cyber Hub, Gurgaon",
                        "9876543212",
                        "Haryana",
                        "Gurgaon",
                        "India",
                        "122002",
                        "https://images.unsplash.com/photo-1550547660-d9450f859349",
                        "11:00",
                        "23:30",
                        List.of("MONDAY", "TUESDAY", "WEDNESDAY",
                                "THURSDAY", "FRIDAY", "SATURDAY", "SUNDAY"),
                        List.of(
                                new MenuData(
                                        "Classic Burger",
                                        "Burger with fresh vegetables",
                                        "Burgers",
                                        new BigDecimal("149.00"),
                                        "https://images.unsplash.com/photo-1603064752734-4c48eff53d05?w=600&auto=format&fit=crop&q=60&ixlib=rb-4.1.0&ixid=NHwxMjA3fDA%3D",
                                        true,
                                        4.5,
                                        125
                                ),
                                new MenuData(
                                        "Cheese Burger",
                                        "Burger with extra cheese",
                                        "Burgers",
                                        new BigDecimal("249.00"),
                                        "https://images.unsplash.com/photo-1607013251379-e6eecfffe234?w=600&auto=format&fit=crop&q=60&ixlib=rb-4.1.0&ixid=NHwxMjA3fDA%3D",
                                        true,
                                        4.5,
                                        125
                                )
                        )
                ),
                new RestaurantData(
                        "Spice Villa",
                        "Sector 18, Noida",
                        "9876543210",
                        "Uttar Pradesh",
                        "Noida",
                        "India",
                        "201301",
                        "https://images.unsplash.com/photo-1517248135467-4c7edcad34c4",
                        "10:00",
                        "23:00",
                        List.of("MONDAY", "TUESDAY", "WEDNESDAY",
                                "THURSDAY", "FRIDAY", "SATURDAY", "SUNDAY"),
                        List.of(
                                new MenuData(
                                        "Butter Chicken",
                                        "Creamy chicken curry with Indian spices",
                                        "Main Course",
                                        new BigDecimal("349.00"),
                                        "https://images.unsplash.com/photo-1603894584373-5ac82b2ae398",
                                        false,
                                        4.5,
                                        125
                                ),
                                new MenuData(
                                        "Paneer Tikka",
                                        "Grilled cottage cheese with spices",
                                        "Starters",
                                        new BigDecimal("249.00"),
                                        "https://images.unsplash.com/photo-1567188040759-fb8a883dc6d8",
                                        true,
                                        4.5,
                                        125
                                )
                        )
                ),
                new RestaurantData(
                        "Royal Thali",
                        "MI Road, Jaipur",
                        "9876543211",
                        "Rajasthan",
                        "Jaipur",
                        "India",
                        "302001",
                        "https://images.unsplash.com/photo-1546833999-b9f581a1996d",
                        "09:00",
                        "23:00",
                        List.of("MONDAY", "TUESDAY", "WEDNESDAY",
                                "THURSDAY", "FRIDAY", "SATURDAY", "SUNDAY"),
                        List.of(
                                new MenuData(
                                        "Rajasthani Thali",
                                        "Traditional Rajasthani platter with dal, roti and vegetables",
                                        "Main Course",
                                        new BigDecimal("299.00"),
                                        "https://images.unsplash.com/photo-1547592180-85f173990554",
                                        true,
                                        4.5,
                                        125
                                ),
                                new MenuData(
                                        "Dal Baati Churma",
                                        "Traditional baked wheat balls served with dal and churma",
                                        "Main Course",
                                        new BigDecimal("249.00"),
                                        "https://images.unsplash.com/photo-1601050690597-df0568f70950",
                                        true,
                                        4.5,
                                        125
                                )
                        )
                ),

                new RestaurantData(
                        "The Wok Express",
                        "Indiranagar, Bengaluru",
                        "9876543212",
                        "Karnataka",
                        "Bengaluru",
                        "India",
                        "560038",
                        "https://images.unsplash.com/photo-1552566626-52f8b828add9",
                        "11:00",
                        "23:00",
                        List.of("MONDAY", "TUESDAY", "WEDNESDAY",
                                "THURSDAY", "FRIDAY", "SATURDAY"),
                        List.of(
                                new MenuData(
                                        "Hakka Noodles",
                                        "Stir-fried noodles with vegetables and Chinese sauces",
                                        "Main Course",
                                        new BigDecimal("199.00"),
                                        "https://images.unsplash.com/photo-1585032226651-759b368d7246",
                                        true,
                                        4.5,
                                        125
                                ),
                                new MenuData(
                                        "Veg Manchurian",
                                        "Crispy vegetable balls tossed in spicy Manchurian sauce",
                                        "Starters",
                                        new BigDecimal("179.00"),
                                        "https://images.unsplash.com/photo-1512058564366-18510be2db19",
                                        true,
                                        4.5,
                                        125
                                )
                        )
                ),

                new RestaurantData(
                        "Coastal Bites",
                        "Fort Kochi, Kochi",
                        "9876543213",
                        "Kerala",
                        "Kochi",
                        "India",
                        "682001",
                        "https://images.unsplash.com/photo-1554118811-1e0d58224f24?q=80&w=1500&auto=format&fit=crop",
                        "10:00",
                        "22:30",
                        List.of("MONDAY", "TUESDAY", "WEDNESDAY",
                                "THURSDAY", "FRIDAY", "SATURDAY", "SUNDAY"),
                        List.of(
                                new MenuData(
                                        "Kerala Fish Curry",
                                        "Traditional Kerala-style fish curry with coconut and spices",
                                        "Main Course",
                                        new BigDecimal("299.00"),
                                        "https://images.unsplash.com/photo-1519708227418-c8fd9a32b7a2",
                                        false,
                                        4.5,
                                        125
                                ),
                                new MenuData(
                                        "Prawn Masala",
                                        "Fresh prawns cooked in a spicy coastal masala",
                                        "Main Course",
                                        new BigDecimal("349.00"),
                                        "https://images.unsplash.com/photo-1625944525533-473f1a3d54e7",
                                        false,
                                        4.5,
                                        125
                                )
                        )
                ),

                new RestaurantData("Sweet Cravings",
                        "Koregaon Park, Pune",
                        "9876543214",
                        "Maharashtra",
                        "Pune",
                        "India",
                        "411001",
                        "https://images.unsplash.com/photo-1555396273-367ea4eb4db5",
                        "10:00",
                        "23:00",
                        List.of("MONDAY", "TUESDAY", "WEDNESDAY", "THURSDAY", "FRIDAY", "SATURDAY", "SUNDAY"),
                        List.of(
                                new MenuData(
                                        "Chocolate Cake",
                                        "Rich chocolate cake with creamy chocolate frosting",
                                        "Desserts",
                                        new BigDecimal("199.00"),
                                        "https://images.unsplash.com/photo-1578985545062-69928b1d9587",
                                        true,
                                        4.5,
                                        125
                                ),
                                new MenuData(
                                        "Chocolate Brownie",
                                        "Warm chocolate brownie with a fudgy center",
                                        "Desserts",
                                        new BigDecimal("149.00"),
                                        "https://images.unsplash.com/photo-1606313564200-e75d5e30476c",
                                        true,
                                        4.5,
                                        125
                                )
                        )
                ),
                new RestaurantData("Rajinder Da Dhaba",
                        "Main Market",
                        "9876543214",
                        "Delhi",
                        "New Delhi",
                        "India",
                        "111001",
                        "https://images.unsplash.com/photo-1552566626-52f8b828add9?w=600&auto=format&fit=crop&q=60&ixlib=rb-4.1.0&ixid=NHwxMjA3fDA%3D",
                        "10:00",
                        "23:00",
                        List.of("MONDAY", "TUESDAY", "WEDNESDAY", "THURSDAY", "FRIDAY", "SATURDAY", "SUNDAY"),
                        List.of(
                                new MenuData(
                                        "Chicken curry ",
                                        "Signature North Indian Dish",
                                        "Main Course",
                                        new BigDecimal("399.00"),
                                        "https://images.unsplash.com/photo-1603894584373-5ac82b2ae398?w=600&auto=format&fit=crop&q=60&ixlib=rb-4.1.0&ixid=NHwxMjA3fDA%3D",
                                        false,
                                        4.5,
                                        125
                                ),
                                new MenuData("Chocolate Brownie",
                                        "Warm chocolate brownie with a fudgy center",
                                        "Desserts",
                                        new BigDecimal("149.00"),
                                        "https://images.unsplash.com/photo-1606313564200-e75d5e30476c",
                                        true,
                                        4.5,
                                        125
                                )
                        )
                ),
                new RestaurantData(
                        "Meghana Foods",
                        "Main Market, Bangalore",
                        "9876543215",
                        "Karnataka",
                        "Bangalore",
                        "India",
                        "560001",
                        "https://images.unsplash.com/photo-1565299624946-b28f40a0ae38?q=80&w=1500&auto=format&fit=crop",
                        "10:00",
                        "23:00",
                        List.of("MONDAY", "TUESDAY", "WEDNESDAY", "THURSDAY",
                                "FRIDAY", "SATURDAY", "SUNDAY"),
                        List.of(
                                new MenuData(
                                        "Chicken Boneless Biryani",
                                        "Signature Andhra dish.",
                                        "Main Course",
                                        new BigDecimal("225.00"),
                                        "https://images.unsplash.com/photo-1546833999-b9f581a1996d?q=80&w=800&auto=format&fit=crop",
                                        false,
                                        4.5,
                                        120
                                ),
                                new MenuData(
                                        "Chef Special",
                                        "Highly recommended by the chef.",
                                        "Main Course",
                                        new BigDecimal("395.00"),
                                        "https://images.unsplash.com/photo-1550547660-d9450f859349?q=80&w=800&auto=format&fit=crop",
                                        true,
                                        4.3,
                                        95
                                ),
                                new MenuData(
                                        "Refreshing Beverage",
                                        "Cold drink to go with your meal.",
                                        "Beverages",
                                        new BigDecimal("76.00"),
                                        null,
                                        true,
                                        4.2,
                                        65
                                )
                        )
                ),
                new RestaurantData(
                        "MTR",
                        "Main Market, Bangalore",
                        "9876543216",
                        "Karnataka",
                        "Bangalore",
                        "India",
                        "560001",
                        "https://images.unsplash.com/photo-1565299624946-b28f40a0ae38?q=80&w=1500&auto=format&fit=crop",
                        "08:00",
                        "22:00",
                        List.of("MONDAY", "TUESDAY", "WEDNESDAY", "THURSDAY",
                                "FRIDAY", "SATURDAY", "SUNDAY"),
                        List.of(
                                new MenuData(
                                        "Rava Idli",
                                        "Signature South Indian dish.",
                                        "Breakfast",
                                        new BigDecimal("155.00"),
                                        "https://images.unsplash.com/photo-1546833999-b9f581a1996d?q=80&w=800&auto=format&fit=crop",
                                        true,
                                        4.7,
                                        150
                                ),
                                new MenuData(
                                        "Chef Special",
                                        "Highly recommended by the chef.",
                                        "Main Course",
                                        new BigDecimal("334.00"),
                                        "https://images.unsplash.com/photo-1550547660-d9450f859349?q=80&w=800&auto=format&fit=crop",
                                        true,
                                        4.6,
                                        110
                                ),
                                new MenuData(
                                        "Refreshing Beverage",
                                        "Cold drink to go with your meal.",
                                        "Beverages",
                                        new BigDecimal("94.00"),
                                        null,
                                        true,
                                        4.3,
                                        80
                                )
                        )
                ),
                new RestaurantData(
                        "Karavalli",
                        "Main Market, Bangalore",
                        "9876543217",
                        "Karnataka",
                        "Bangalore",
                        "India",
                        "560001",
                        "https://images.unsplash.com/photo-1559314809-0d155014e29e?q=80&w=1500&auto=format&fit=crop",
                        "12:00",
                        "23:00",
                        List.of("MONDAY", "TUESDAY", "WEDNESDAY", "THURSDAY",
                                "FRIDAY", "SATURDAY", "SUNDAY"),
                        List.of(
                                new MenuData(
                                        "Neer Dosa with Fish Curry",
                                        "Signature Coastal dish.",
                                        "Main Course",
                                        new BigDecimal("180.00"),
                                        "https://images.unsplash.com/photo-1546833999-b9f581a1996d?q=80&w=800&auto=format&fit=crop",
                                        false,
                                        4.5,
                                        130
                                ),
                                new MenuData(
                                        "Chef Special",
                                        "Highly recommended by the chef.",
                                        "Main Course",
                                        new BigDecimal("317.00"),
                                        "https://images.unsplash.com/photo-1550547660-d9450f859349?q=80&w=800&auto=format&fit=crop",
                                        true,
                                        4.4,
                                        100
                                ),
                                new MenuData(
                                        "Refreshing Beverage",
                                        "Cold drink to go with your meal.",
                                        "Beverages",
                                        new BigDecimal("141.00"),
                                        null,
                                        true,
                                        4.2,
                                        70
                                )
                        )
                ),
                new RestaurantData(
                        "German Bakery",
                        "Main Market, Pune",
                        "9876543218",
                        "Maharashtra",
                        "Pune",
                        "India",
                        "411001",
                        "https://images.unsplash.com/photo-1605807646983-377bc5a76493?q=80&w=1500&auto=format&fit=crop",
                        "09:00",
                        "23:00",
                        List.of("MONDAY", "TUESDAY", "WEDNESDAY", "THURSDAY",
                                "FRIDAY", "SATURDAY", "SUNDAY"),
                        List.of(
                                new MenuData(
                                        "Red Velvet Cake",
                                        "Signature Cafe dish.",
                                        "Desserts",
                                        new BigDecimal("398.00"),
                                        "https://images.unsplash.com/photo-1546833999-b9f581a1996d?q=80&w=800&auto=format&fit=crop",
                                        true,
                                        4.8,
                                        145
                                ),
                                new MenuData(
                                        "Chef Special",
                                        "Highly recommended by the chef.",
                                        "Main Course",
                                        new BigDecimal("212.00"),
                                        "https://images.unsplash.com/photo-1550547660-d9450f859349?q=80&w=800&auto=format&fit=crop",
                                        true,
                                        4.5,
                                        95
                                ),
                                new MenuData(
                                        "Refreshing Beverage",
                                        "Cold drink to go with your meal.",
                                        "Beverages",
                                        new BigDecimal("54.00"),
                                        null,
                                        true,
                                        4.3,
                                        80
                                )
                        )
                ),

                new RestaurantData(
                        "Shabree",
                        "Main Market, Pune",
                        "9876543219",
                        "Maharashtra",
                        "Pune",
                        "India",
                        "411001",
                        "https://images.unsplash.com/photo-1544148103-0773bf10d330?q=80&w=1500&auto=format&fit=crop",
                        "11:00",
                        "22:30",
                        List.of("MONDAY", "TUESDAY", "WEDNESDAY", "THURSDAY",
                                "FRIDAY", "SATURDAY", "SUNDAY"),
                        List.of(
                                new MenuData(
                                        "Puran Poli Thali",
                                        "Signature Maharashtrian dish.",
                                        "Main Course",
                                        new BigDecimal("417.00"),
                                        "https://images.unsplash.com/photo-1546833999-b9f581a1996d?q=80&w=800&auto=format&fit=crop",
                                        true,
                                        4.6,
                                        120
                                ),
                                new MenuData(
                                        "Chef Special",
                                        "Highly recommended by the chef.",
                                        "Main Course",
                                        new BigDecimal("379.00"),
                                        "https://images.unsplash.com/photo-1550547660-d9450f859349?q=80&w=800&auto=format&fit=crop",
                                        true,
                                        4.5,
                                        100
                                ),
                                new MenuData(
                                        "Refreshing Beverage",
                                        "Cold drink to go with your meal.",
                                        "Beverages",
                                        new BigDecimal("60.00"),
                                        null,
                                        true,
                                        4.3,
                                        75
                                )
                        )
                ),
                new RestaurantData(
                        "Arsalan",
                        "Main Market, Kolkata",
                        "9876543220",
                        "West Bengal",
                        "Kolkata",
                        "India",
                        "700001",
                        "https://images.unsplash.com/photo-1565299624946-b28f40a0ae38?q=80&w=1500&auto=format&fit=crop",
                        "11:00",
                        "23:00",
                        List.of("MONDAY", "TUESDAY", "WEDNESDAY", "THURSDAY",
                                "FRIDAY", "SATURDAY", "SUNDAY"),
                        List.of(
                                new MenuData(
                                        "Mutton Biryani",
                                        "Signature Mughlai dish.",
                                        "Main Course",
                                        new BigDecimal("419.00"),
                                        "https://images.unsplash.com/photo-1546833999-b9f581a1996d?q=80&w=800&auto=format&fit=crop",
                                        false,
                                        4.8,
                                        150
                                ),
                                new MenuData(
                                        "Chef Special",
                                        "Highly recommended by the chef.",
                                        "Main Course",
                                        new BigDecimal("427.00"),
                                        "https://images.unsplash.com/photo-1550547660-d9450f859349?q=80&w=800&auto=format&fit=crop",
                                        true,
                                        4.6,
                                        110
                                ),
                                new MenuData(
                                        "Refreshing Beverage",
                                        "Cold drink to go with your meal.",
                                        "Beverages",
                                        new BigDecimal("115.00"),
                                        null,
                                        true,
                                        4.3,
                                        80
                                )
                        )
                ),

                new RestaurantData(
                        "Mocambo",
                        "Main Market, Kolkata",
                        "9876543221",
                        "West Bengal",
                        "Kolkata",
                        "India",
                        "700001",
                        "https://images.unsplash.com/photo-1554118811-1e0d58224f24?q=80&w=1500&auto=format&fit=crop",
                        "12:00",
                        "23:00",
                        List.of("MONDAY", "TUESDAY", "WEDNESDAY", "THURSDAY",
                                "FRIDAY", "SATURDAY", "SUNDAY"),
                        List.of(
                                new MenuData(
                                        "Deviled Crab",
                                        "Signature Continental dish.",
                                        "Main Course",
                                        new BigDecimal("307.00"),
                                        "https://images.unsplash.com/photo-1546833999-b9f581a1996d?q=80&w=800&auto=format&fit=crop",
                                        false,
                                        4.5,
                                        120
                                ),
                                new MenuData(
                                        "Chef Special",
                                        "Highly recommended by the chef.",
                                        "Main Course",
                                        new BigDecimal("312.00"),
                                        "https://images.unsplash.com/photo-1550547660-d9450f859349?q=80&w=800&auto=format&fit=crop",
                                        true,
                                        4.4,
                                        95
                                ),
                                new MenuData(
                                        "Refreshing Beverage",
                                        "Cold drink to go with your meal.",
                                        "Beverages",
                                        new BigDecimal("55.00"),
                                        null,
                                        true,
                                        4.2,
                                        70
                                )
                        )
                ),

                new RestaurantData(
                        "Kusum Rolls",
                        "Main Market, Kolkata",
                        "9876543222",
                        "West Bengal",
                        "Kolkata",
                        "India",
                        "700001",
                        "https://images.unsplash.com/photo-1555396273-367ea4eb4db5?q=80&w=1500&auto=format&fit=crop",
                        "11:00",
                        "23:00",
                        List.of("MONDAY", "TUESDAY", "WEDNESDAY", "THURSDAY",
                                "FRIDAY", "SATURDAY", "SUNDAY"),
                        List.of(
                                new MenuData(
                                        "Kathi Roll",
                                        "Signature Street Food dish.",
                                        "Fast Food",
                                        new BigDecimal("328.00"),
                                        "https://images.unsplash.com/photo-1546833999-b9f581a1996d?q=80&w=800&auto=format&fit=crop",
                                        false,
                                        4.9,
                                        160
                                ),
                                new MenuData(
                                        "Chef Special",
                                        "Highly recommended by the chef.",
                                        "Fast Food",
                                        new BigDecimal("437.00"),
                                        "https://images.unsplash.com/photo-1550547660-d9450f859349?q=80&w=800&auto=format&fit=crop",
                                        true,
                                        4.6,
                                        105
                                ),
                                new MenuData(
                                        "Refreshing Beverage",
                                        "Cold drink to go with your meal.",
                                        "Beverages",
                                        new BigDecimal("107.00"),
                                        null,
                                        true,
                                        4.4,
                                        85
                                )
                        )
                ),

                new RestaurantData(
                        "Aminia",
                        "Main Market, Kolkata",
                        "9876543223",
                        "West Bengal",
                        "Kolkata",
                        "India",
                        "700001",
                        "https://images.unsplash.com/photo-1601050690597-df0568f70950?q=80&w=1500&auto=format&fit=crop",
                        "11:00",
                        "23:00",
                        List.of("MONDAY", "TUESDAY", "WEDNESDAY", "THURSDAY",
                                "FRIDAY", "SATURDAY", "SUNDAY"),
                        List.of(
                                new MenuData(
                                        "Mutton Awadhi Biryani",
                                        "Signature Awadhi dish.",
                                        "Main Course",
                                        new BigDecimal("327.00"),
                                        "https://images.unsplash.com/photo-1546833999-b9f581a1996d?q=80&w=800&auto=format&fit=crop",
                                        false,
                                        4.5,
                                        125
                                ),
                                new MenuData(
                                        "Chef Special",
                                        "Highly recommended by the chef.",
                                        "Main Course",
                                        new BigDecimal("399.00"),
                                        "https://images.unsplash.com/photo-1550547660-d9450f859349?q=80&w=800&auto=format&fit=crop",
                                        true,
                                        4.4,
                                        100
                                ),
                                new MenuData(
                                        "Refreshing Beverage",
                                        "Cold drink to go with your meal.",
                                        "Beverages",
                                        new BigDecimal("79.00"),
                                        null,
                                        true,
                                        4.2,
                                        75
                                )
                        )
                )

//

        );
    }
}