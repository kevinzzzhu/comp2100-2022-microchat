package com.example.android;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.TextView;

import com.example.android._data.dao.ProductCSVFileDAO;
import com.example.android._data.dao.ProductFactory;
import com.example.android._data.dao.DatabaseHelper;
import com.example.android._data.dao.RunListener;
import com.example.android._data.model.IPhone;
import com.example.android._data.model.Order;
import com.example.android._data.model.Product;
import com.example.android._data.model.User;
import com.example.android._data.structure.AVLTree;
import com.example.android._data.structure.DatePair;
import com.example.android._data.structure.Pair;
import com.example.android._data.structure.PricePair;
import com.google.android.gms.tasks.Task;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.ValueEventListener;

import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DataTestActivity extends AppCompatActivity {
    private List<Product> products;
    private String res = "";
    private TextView dataTestView;
    private DatabaseHelper databaseHelper;
//    private AVLTree<Pair> dateTree = null;
//    private AVLTree<Pair> priceTree = null;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_data_test);

        dataTestView = findViewById(R.id.dataTextView);
        databaseHelper = DatabaseHelper.getInstance();

        readFromFile();

//        databaseHelper.DeleteUsers();
//        databaseHelper.DeleteProducts();
//        databaseHelper.DeleteOrders();

        User newUser = new User("newUser@gmail.com");
        Order newOrder = new Order(newUser.getId());
        Product iphone = ProductFactory.createProduct("iphone",",iPhone X,Used,Black,15/08/22,Battery Health 99%,700,512,,,",",");
        Product ipad = ProductFactory.createProduct("ipad",",2022 iPad Pro,Used,Black,19/08/22,Battery Health 99%,550,,WiFi+Cellular,128,",",");
        Product macbook = ProductFactory.createProduct("macbook",",2019 MacBook Pro,New: Never Used,Black,15/08/22,Battery Health 100%,1450,,,512,8",",");

        newUser.addWishProduct(iphone);
        newOrder.addProduct(ipad);
        newOrder.addProduct(macbook);
        newUser.addOrder(newOrder);

        System.out.println(newUser);
        System.out.println(newOrder);
        System.out.println(iphone);
        System.out.println(ipad);
        System.out.println(macbook);

        databaseHelper.AddUser(newUser);
//        databaseHelper.AddOrder(newOrder);
//        databaseHelper.AddProduct(iphone);
//        databaseHelper.AddProduct(ipad);
//        databaseHelper.AddProduct(macbook);


//        readFromFile();
//        deleteAllProductsFireBase();
//        saveAllProductsFireBase();
//        addAllProductsFireBase();
//        bindAllProductsFireBase();
//        findAllProductsFireBase();

//        dataTestView.setText(res); // for test
    }



    public void readFromFile() {
        try {
            String fileName = "comp2100data.csv";
            InputStreamReader inputStream = new InputStreamReader(getAssets().open(fileName), StandardCharsets.UTF_8);
            ProductCSVFileDAO fileDAO = new ProductCSVFileDAO(inputStream);
            products = fileDAO.findAllProducts();
            res = "read " + products.size() + " products from "+fileName;
            dataTestView.setText(res);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

//    public void deleteAllProductsFireBase() {
//        fireBaseDAO.deleteAllProducts();
//        res+="\n\ndeleted all products from firebase completed.";
//    }
//
//    public void saveAllProductsFireBase() {
//        fireBaseDAO.saveProducts(products);
//        res+="\n\nsave all products from firebase completed.";
//    }
//
//    public void findAllProductsFireBase() {
//        RunListener listener = new RunListener() {
//            @Override
//            public void run(Task<DataSnapshot> task) {
//                if (!task.isSuccessful()) {
//                } else {
//                    Map<String, Object> map = (Map<String, Object>)(task.getResult().getValue());
//
//                    for (Map.Entry<String,Object> entry:map.entrySet()) {
//                        String type = entry.getKey();
//                        Map<String, Object> m = (HashMap<String, Object>)(entry.getValue());
//                        for (Map.Entry<String,Object> e:m.entrySet()) {
//                            Product p = ProductFactory.createProduct(type,(Map<String, Object>)(e.getValue()));
//                            products.add(p);
//                            if (dateTree == null) {
//                                dateTree = new AVLTree<>(new DatePair(p));
//                            }else{
//                                dateTree = dateTree.insert(new DatePair(p));
//                            }
//
//                            if (priceTree == null) {
//                                priceTree = new AVLTree<>(new PricePair(p));
//                            }else{
//                                priceTree = priceTree.insert(new PricePair(p));
//                            }
//
//                        }
//                    }
//                }
//
//                res+="\n\nfind all products from firebase completed. "+products.size();
////                dateTree.inOrder().forEach(p->{
////                    res+="\n"+p+": \n";
////                    DatePair.getProducts(p).forEach(product -> res+=product.getId()+"  ");
////                });
////
////                priceTree.inOrder().forEach(p->{
////                    res+="\n"+p+": \n";
////                    PricePair.getProducts(p).forEach(product -> res+=product.getId()+"  ");
////                });
//
//                dateTree.inOrderWithRange(new DatePair("15/08/22"),new DatePair("19/08/22")).forEach(p->{
//                    res+="\n"+p+": \n";
//                    DatePair.getProducts(p).forEach(product -> res+=product.getId()+"  ");
//                });
//
//                priceTree.inOrderWithRange(new PricePair(750.0),new PricePair(759.0)).forEach(p->{
//                    res+="\n"+p+": \n";
//                    PricePair.getProducts(p).forEach(product -> res+=product.getId()+"  ");
//                });
//
////                res+="\n\n"+dateTree.display();
//                System.out.println(res);
//                dataTestView.setText(res);
//            }
//        };
//
//        products = fireBaseDAO.findAllProducts(listener);
//        res+="\n\nfind all products from firebase completed. "+products.size();
//        dataTestView.setText(res);
//
//    }
//
//    public void addAllProductsFireBase() {
//        for (Product p:products) {
//            fireBaseDAO.addProduct(p);
//        }
//        res+="\n\nadd all products from firebase completed.";
//    }
//
//    public void bindAllProductsFireBase() {
//        // bind product data
//        ValueEventListener productsListener = new ValueEventListener() {
//            @Override
//            public void onDataChange(DataSnapshot dataSnapshot) {
//                Map<String, Object> map = (Map<String, Object>)(dataSnapshot.getValue());
//                res="product updated.";
//                for (Map.Entry<String,Object> entry:map.entrySet()) {
//                    String type = entry.getKey();
//                    System.out.println(entry.getValue());
//                    Map<String, Object> m = (HashMap<String, Object>)(entry.getValue());
//                    for (Map.Entry<String,Object> e:m.entrySet()) {
//                        Product p = ProductFactory.createProduct(type,(Map<String, Object>)(e.getValue()));
//                        res+=("\n\n"+p.toString()); // for test
//                    }
//                }
//            }
//
//            @Override
//            public void onCancelled(DatabaseError databaseError) {}
//        };
//
//        fireBaseDAO.addValueEventListener(productsListener);
//    }

}