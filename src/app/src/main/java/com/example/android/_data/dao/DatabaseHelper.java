package com.example.android._data.dao;

import android.content.Context;
import android.net.Uri;
import android.util.Log;
import android.widget.ImageView;

import androidx.annotation.NonNull;

import com.bumptech.glide.Glide;
import com.example.android._data.model.Order;
import com.example.android._data.model.Product;
import com.example.android._data.model.User;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import com.google.firebase.storage.FirebaseStorage;
import com.google.firebase.storage.StorageReference;
import com.google.firebase.storage.UploadTask;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Consumer;

public class DatabaseHelper {
    private static DatabaseHelper instance = null;
    private final DatabaseReference db;
    private final FirebaseStorage storage;
    public static final String TAG = "DatabaseHelper";
    public static final String COLLECTION_USERS_PATH = "users";
    public static final String COLLECTION_PRODUCTS_PATH = "products";
    public static final String COLLECTION_ORDERS_PATH = "orders";
    public static final String COLLECTION_AVATARS_PATH = "avatars";
    private boolean isEmpty;

    private DatabaseHelper() {
        db = FirebaseDatabase.getInstance().getReference();
        storage = FirebaseStorage.getInstance();
    }

    public static DatabaseHelper getInstance() {
        if (instance == null) {
            instance = new DatabaseHelper();
        }
        return instance;
    }


    // Add methods
    public Task<Void> AddUser(User user) {
        return db.child(COLLECTION_USERS_PATH).child(user.getId()).setValue(user);
    }

    public Task<Void> AddProduct(Product product) {
        String key = db.child(COLLECTION_PRODUCTS_PATH).push().getKey();
        product.setId(key);
        Map<String, Object> childUpdates = new HashMap<>();
        String path = "/"+COLLECTION_PRODUCTS_PATH+"/"+key;
        childUpdates.put(path, product.toMap());
        return db.updateChildren(childUpdates);
    }

    public Task<Void> AddOrder(Order order) {
        String userId = order.getUserId();
        String key = db.child(COLLECTION_ORDERS_PATH).child(userId).push().getKey();
        order.setId(key);
        Map<String, Object> childUpdates = new HashMap<>();
        String path = "/"+COLLECTION_ORDERS_PATH+"/"+order.getUserId()+"/"+key;
        childUpdates.put(path, order.toMap());
        return db.updateChildren(childUpdates);
    }

    // Add avatar
    public void AddAvatar(String userId, Uri file, Consumer<Exception> onFailure, Consumer<UploadTask.TaskSnapshot> onSuccess){
        StorageReference riversRef = storage.getReference().child(COLLECTION_AVATARS_PATH).child(userId);
        UploadTask uploadTask = riversRef.putFile(file);

        // Register observers to listen for when the download is done or if it fails
        uploadTask.addOnFailureListener(new OnFailureListener() {
            @Override
            public void onFailure(@NonNull Exception exception) {
                // Handle unsuccessful uploads
                onFailure.accept(exception);
            }
        }).addOnSuccessListener(new OnSuccessListener<UploadTask.TaskSnapshot>() {
            @Override
            public void onSuccess(UploadTask.TaskSnapshot taskSnapshot) {
                // taskSnapshot.getMetadata() contains file metadata such as size, content-type, etc.
                onSuccess.accept(taskSnapshot);
            }
        });
    }



    // Get methods
    // get user by id
    public void getUser(String id, final Consumer<User> consumer) {
        db.child(COLLECTION_USERS_PATH).child(id).get().addOnCompleteListener(task->{
            if (!task.isSuccessful()) {
                Log.e(TAG, "Error getting user", task.getException());
            } else {
                User user = task.getResult().getValue(User.class);
                consumer.accept(user);
            }
        });
    }

    // get all users
    public void getUsers(final Consumer<List<User>> consumer) {
        db.child(COLLECTION_USERS_PATH).get().addOnCompleteListener(task->{
            if (!task.isSuccessful()) {
                Log.e(TAG, "Error getting users", task.getException());
            } else {
                ArrayList<User> users = new ArrayList<>();
                for (DataSnapshot snapshot:Objects.requireNonNull(task.getResult()).getChildren()) {
                    users.add(snapshot.getValue(User.class));
                }
                consumer.accept(users);
            }
        });
    }

    // get product by key
    public void getProduct(String productId, final Consumer<Product> consumer) {
        db.child(COLLECTION_PRODUCTS_PATH).child(productId).get().addOnCompleteListener(task->{
            if (!task.isSuccessful()) {
                Log.e(TAG, "Error getting product", task.getException());
            } else {
                DataSnapshot snapshot = task.getResult();
                String type = snapshot.child("type").getValue().toString();
                Product product = ProductFactory.createProduct(type,snapshot);
                consumer.accept(product);
            }
        });
    }

    // get all products
    public void getProducts(final Consumer<List<Product>> consumer) {
        db.child(COLLECTION_PRODUCTS_PATH).get().addOnCompleteListener(task->{
            if (!task.isSuccessful()) {
                Log.e(TAG, "Error getting products", task.getException());
            } else {
                ArrayList<Product> products = new ArrayList<>();
                for (DataSnapshot snapshot:Objects.requireNonNull(task.getResult()).getChildren()) {
                    String type = snapshot.child("type").getValue().toString();
                    products.add(ProductFactory.createProduct(type,snapshot));
                }
                consumer.accept(products);
            }
        });
    }

    // get order by user id and key
    public void getOrder(String userId, String orderId, final Consumer<Order> consumer) {
        db.child(COLLECTION_ORDERS_PATH).child(userId).child(orderId).get().addOnCompleteListener(task->{
            if (!task.isSuccessful()) {
                Log.e(TAG, "Error getting order", task.getException());
            } else {
                Order order = task.getResult().getValue(Order.class);
                consumer.accept(order);
            }
        });
    }

    // get orders by user id
    public void getOrders(String userId, final Consumer<List<Order>> consumer) {
        db.child(COLLECTION_ORDERS_PATH).child(userId).get().addOnCompleteListener(task->{
            if (!task.isSuccessful()) {
                Log.e(TAG, "Error getting orders", task.getException());
            } else {
                ArrayList<Order> orders = new ArrayList<>();
                for (DataSnapshot snapshot:Objects.requireNonNull(task.getResult()).getChildren()) {
                    orders.add(snapshot.getValue(Order.class));
                }
                consumer.accept(orders);
            }
        });
    }

    // get avatar
    public void getAvatar(String userId, Context context, ImageView avatarView, Consumer<Exception> onFailure, Consumer<UploadTask.TaskSnapshot> onSuccess){
        StorageReference riversRef = storage.getReference().child(COLLECTION_AVATARS_PATH).child(userId);
        Glide.with(context)
                .load(riversRef)
                .into(avatarView);
    }

    // Update methods
    // update user
    public Task<Void> updateUser(User user) {
        Map<String, Object> childUpdates = new HashMap<>();
        String path = "/"+COLLECTION_USERS_PATH+"/"+user.getId();
        childUpdates.put(path, user.toMap());
        return db.updateChildren(childUpdates);
    }

    // update product
    public Task<Void> updateProduct(Product product) {
        Map<String, Object> childUpdates = new HashMap<>();
        String path = "/"+COLLECTION_PRODUCTS_PATH+"/"+product.getId();
        childUpdates.put(path, product.toMap());
        return db.updateChildren(childUpdates);
    }

    // update order
    public Task<Void> updateOrder(Order order) {
        Map<String, Object> childUpdates = new HashMap<>();
        String path = "/"+COLLECTION_ORDERS_PATH+"/"+order.getUserId()+"/"+order.getId();
        childUpdates.put(path, order.toMap());
        return db.updateChildren(childUpdates);
    }

    // Delete methods
    // delete all users
    public Task<Void> DeleteUsers(){
        Map<String, Object> childUpdates = new HashMap<>();
        String path = "/"+COLLECTION_USERS_PATH;
        childUpdates.put(path, null);
        return db.updateChildren(childUpdates);
    }

    // delete all products
    public Task<Void> DeleteProducts(){
        Map<String, Object> childUpdates = new HashMap<>();
        String path = "/"+COLLECTION_PRODUCTS_PATH;
        childUpdates.put(path, null);
        return db.updateChildren(childUpdates);
    }

    // delete all orders
    public Task<Void> DeleteOrders(){
        Map<String, Object> childUpdates = new HashMap<>();
        String path = "/"+COLLECTION_ORDERS_PATH;
        childUpdates.put(path, null);
        return db.updateChildren(childUpdates);
    }

    // listener
    public void onUserDataChange(String userId, Consumer<User> consumer){
        db.child(COLLECTION_USERS_PATH).child(userId).addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                consumer.accept(snapshot.getValue(User.class));
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {

            }
        });
    }
}
