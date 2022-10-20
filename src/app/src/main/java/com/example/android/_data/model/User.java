package com.example.android._data.model;

import com.google.firebase.database.Exclude;
import com.google.firebase.database.IgnoreExtraProperties;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@IgnoreExtraProperties
public class User {
    private String id;
    private String email;
    private Boolean profileStatus;
    private String username;
    private String description;
    private String phoneNumber;
    private String contact1;
    private String contact2;
    private String detail1;
    private String detail2;
    private List<String> wishList;
    private List<String> orderList;
    private int balance;

    public User() {
    }
    public User(String id, String email, String username) {
        this.id = id;
        this.email = email;
        this.username = username;
        this.profileStatus = false;
        this.description = "Fill in something about you!";
        this.phoneNumber = "Not created yet";
        this.contact1 = "Not set yet";
        this.contact2 = email;
        this.detail1 = "Love Apple";
        this.detail2 = "Not set yet";
        this.wishList = new ArrayList<>(0);
        this.orderList = new ArrayList<>(0);
        this.balance = 10000;
    }

    public User(String id, String email, List<String> wishList, List<String> orderList) {
        this.id = id;
        this.email = email;
        this.wishList = wishList;
        this.orderList = orderList;
    }
    public String getPhoneNumber() {
        return phoneNumber;
    }

    public int getBalance() {
        return balance;
    }

    public void setBalance(int balance) {
        this.balance = balance;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public Boolean getProfileStatus() {
        return profileStatus;
    }

    public void setDetail1(String detail1) {
        this.detail1 = detail1;
    }

    public void setDetail2(String detail2) {
        this.detail2 = detail2;
    }

    public String getDetail1() {
        return detail1;
    }

    public String getDetail2() {
        return detail2;
    }

    public String getContact1() {
        return contact1;
    }

    public String getContact2() {
        return contact2;
    }

    public void setContact1(String contact1) {
        this.contact1 = contact1;
    }

    public void setContact2(String contact2) {
        this.contact2 = contact2;
    }

    public String getUsername() {
        return username;
    }

    public String getDescription() {
        return description;
    }

    public void setProfileStatus(Boolean profileStatus) {
        this.profileStatus = profileStatus;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public List<String> getWishList() {
        return wishList;
    }

    public void setWishList(List<String> wishList) {
        this.wishList = wishList;
    }

    public List<String> getOrderList() {
        return orderList;
    }

    public void setOrderList(List<String> orderList) {
        this.orderList = orderList;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void addWishProduct(Product product) {
        this.wishList.add(product.getId());
    }

    public void addOrder(Order order) {
        order.setUserId(this.id);
        this.orderList.add(order.getId());
    }

    @Exclude
    public Map<String, Object> toMap() {
        HashMap<String, Object> result = new HashMap<>();
        result.put("id", id);
        result.put("email", email);
        result.put("wishList", wishList);
        result.put("orderList", orderList);
        result.put("profileStatus", profileStatus);
        result.put("username", username);
        result.put("description", description);
        result.put("contact1", contact1);
        result.put("contact2", contact2);
        result.put("detail1", detail1);
        result.put("detail2", detail2);
        result.put("phoneNumber", phoneNumber);
        result.put("balance", balance);
        return result;
    }

    @Override
    public String toString() {
        return "User{" +
                "id='" + id + '\'' +
                ", email='" + email + '\'' +
                ", profileStatus=" + profileStatus +
                ", username='" + username + '\'' +
                ", description='" + description + '\'' +
                ", phoneNumber='" + phoneNumber + '\'' +
                ", contact1='" + contact1 + '\'' +
                ", contact2='" + contact2 + '\'' +
                ", detail1='" + detail1 + '\'' +
                ", detail2='" + detail2 + '\'' +
                ", wishList=" + wishList +
                ", orderList=" + orderList +
                ", balance=" + balance +
                '}';
    }
}
