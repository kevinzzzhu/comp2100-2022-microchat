package com.example.android;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.TextView;

import com.example.android._data.dao.ProductCSVFileDAO;
import com.example.android._data.dao.DatabaseHelper;
import com.example.android._data.dao.UserAuth;
import com.example.android._data.model.Product;

import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.List;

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

        UserAuth userAuth = UserAuth.getInstance();

//        userAuth.login("newUser@gmail.com","123456",user->{
//            User newUser = new User(user.getUid(),user.getEmail());
//
//            Order newOrder = new Order(newUser.getId());
//            Product iphone = ProductFactory.createProduct("iphone",",iPhone X,Used,Black,15/08/22,Battery Health 99%,700,512,,,",",");
//            Product ipad = ProductFactory.createProduct("ipad",",2022 iPad Pro,Used,Black,19/08/22,Battery Health 99%,550,,WiFi+Cellular,128,",",");
//            Product macbook = ProductFactory.createProduct("macbook",",2019 MacBook Pro,New: Never Used,Black,15/08/22,Battery Health 100%,1450,,,512,8",",");
//
//            databaseHelper.AddProduct(iphone).addOnCompleteListener(t1->{
//                databaseHelper.AddProduct(ipad).addOnCompleteListener(t2->{
//                    databaseHelper.AddProduct(macbook).addOnCompleteListener(t3->{
//                        newOrder.addProduct(ipad);
//                        newOrder.addProduct(macbook);
//                        databaseHelper.AddOrder(newOrder).addOnCompleteListener(t4->{
//                            newUser.addWishProduct(iphone);
//                            newUser.addOrder(newOrder);
//                            databaseHelper.AddUser(newUser).addOnCompleteListener(t6->{
//                                dataTestView.setText("Finished");
//                            });
//                        });
//                    });
//                });
//            });
//        });

        userAuth.login("newUser@gmail.com","123456",user->{
            databaseHelper.getUser(user.getUid(),userData->{
                res+="\n\n"+userData.toString();
                databaseHelper.getOrders(userData.getId(),orders->{
                    orders.forEach(o1->{
                        res+="\n\n"+o1.toString();
                        databaseHelper.getOrder(userData.getId(),o1.getId(),o2->{
                            res+="\n\n"+o2.toString();
                            dataTestView.setText(res);
                        });
                    });
                });
                databaseHelper.getProducts(products -> {
                    products.forEach(p1->{
                        res+="\n\n"+p1.toString();
                        databaseHelper.getProduct(p1.getId(),p2->{
                            res+="\n\n"+p2.toString();
                            dataTestView.setText(res);
                        });
                    });
                });
            });
        });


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