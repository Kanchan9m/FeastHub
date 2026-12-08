package com.example.project.service;

import com.example.project.dto.request.MenuItemRequest;
import com.example.project.dto.response.MenuItemResponse;
import com.example.project.exception.ResourceNotFoundException;
import com.example.project.model.MenuItem;
import com.example.project.model.Restaurants;
import com.example.project.repositories.MenuItemRepository;
import com.example.project.repositories.RestaurantRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Service
public class MenuItemServiceImpl implements MenuItemService {

    @Autowired
    private MenuItemRepository menuItemRepository;

    @Autowired
    private RestaurantRepository restaurantRepository;

    @Autowired
    private ImageStorageService imageStorageService;

    @Autowired
    private ModelMapper modelMapper;

    // CREATE MENU ITEM
    @Override
    public MenuItemResponse createMenuItem(
            Long restaurantId,
            MenuItemRequest request,
            MultipartFile image) {

        Restaurants restaurant = restaurantRepository.findById(restaurantId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Restaurant not found"));

        MenuItem menuItem = new MenuItem();

        menuItem.setMenuName(request.getMenuName());
        menuItem.setDescription(request.getDescription());
        menuItem.setCategory(request.getCategory());
        menuItem.setPrice(request.getPrice());

        // Veg / Non-veg
        menuItem.setVeg(Boolean.TRUE.equals(request.getIsVeg()));

        // Initialize ratings
        menuItem.setRating(0.0);
        menuItem.setRatingCount(0);

        // Image handling
        String imagePath = null;

        if (image != null && !image.isEmpty()) {
            imagePath = imageStorageService.saveMenuImage(image);
        } else {
            imagePath = request.getImage();
        }

        menuItem.setImage(imagePath);

        // Default availability is true
        menuItem.setAvailable(
                request.getAvailable() == null || request.getAvailable()
        );

        menuItem.setRestaurant(restaurant);

        MenuItem savedMenu = menuItemRepository.save(menuItem);

        return convertToResponse(savedMenu);
    }


    // GET ALL MENU ITEMS BY RESTAURANT
    @Override
    public List<MenuItemResponse> getMenuItemByRestaurant(Long restaurantId) {

        List<MenuItem> menuItems =
                menuItemRepository.findByRestaurantId(restaurantId);

        return menuItems.stream()
                .map(this::convertToResponse)
                .toList();
    }


    // GET MENU ITEM BY ID
    @Override
    public MenuItemResponse getMenuItemById(Long menuItemId) {

        MenuItem menuItem = menuItemRepository.findById(menuItemId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Menu item not found"));

        return convertToResponse(menuItem);
    }


    // UPDATE MENU ITEM
    @Override
    public MenuItemResponse updateMenuItem(
            Long menuItemId,
            MenuItemRequest request,
            MultipartFile image) {

        MenuItem menuItem = menuItemRepository.findById(menuItemId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Menu item not found"));

        menuItem.setMenuName(request.getMenuName());
        menuItem.setDescription(request.getDescription());
        menuItem.setCategory(request.getCategory());
        menuItem.setPrice(request.getPrice());

        // Update veg status only if supplied
        if (request.getIsVeg() != null) {
            menuItem.setVeg(request.getIsVeg());
        }

        // Update availability only if supplied
        if (request.getAvailable() != null) {
            menuItem.setAvailable(request.getAvailable());
        }

        // Update image only when a new file is uploaded
        if (image != null && !image.isEmpty()) {
            String imagePath = imageStorageService.saveMenuImage(image);
            menuItem.setImage(imagePath);
        }

        // Do not reset rating or ratingCount during updates

        MenuItem updated = menuItemRepository.save(menuItem);

        return convertToResponse(updated);
    }


    // GET AVAILABLE MENU ITEMS
    @Override
    public List<MenuItemResponse> getAvailableMenuItems(Long restaurantId) {

        Restaurants restaurant = restaurantRepository
                .findByIdAndApprovedTrue(restaurantId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Approved restaurant not found"));

        return menuItemRepository
                .findByRestaurantIdAndAvailableTrue(restaurant.getId())
                .stream()
                .map(this::convertToResponse)
                .toList();
    }


    // DELETE MENU ITEM
    @Override
    public void deleteMenuItem(Long menuItemId) {

        MenuItem existingItem = menuItemRepository.findById(menuItemId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Menu item not found"));

        menuItemRepository.delete(existingItem);
    }


    // CONVERT ENTITY TO RESPONSE DTO
    private MenuItemResponse convertToResponse(MenuItem menuItem) {

        MenuItemResponse response =
                modelMapper.map(menuItem, MenuItemResponse.class);

        // Explicitly map fields ModelMapper may not handle correctly
        response.setIsVeg(menuItem.isVeg());
        response.setRating(menuItem.getRating());
        response.setRatingCount(menuItem.getRatingCount());
        response.setRestaurantId(menuItem.getRestaurant().getId());

        return response;
    }
}