package com.example.android;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.TextView;

import com.example.android._data.dao.ProductCSVFileDAO;
import com.example.android._data.dao.DatabaseHelper;
import com.example.android._data.dao.UserAuth;
import com.example.android._data.model.IPad;
import com.example.android._data.model.IPhone;
import com.example.android._data.model.MacBook;
import com.example.android._data.model.Product;
import com.example.android._data.structure.AVLTree;
import com.example.android._data.structure.DatePair;
import com.example.android._data.structure.Pair;
import com.example.android._data.structure.PricePair;

import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

public class DataTestActivity extends AppCompatActivity {
    private List<Product> products;
    private String res = "";
    private TextView dataTestView;
    private DatabaseHelper databaseHelper;
    private int checkSum = 0;
    private AVLTree<Pair> dateTree = null;
    private AVLTree<Pair> priceTree = null;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_data_test);

        dataTestView = findViewById(R.id.dataTextView);
        databaseHelper = DatabaseHelper.getInstance();

//        initFireBase();

        databaseHelper.getProducts(products->{
            products.forEach(p->{
                if (dateTree==null) {
                    dateTree=new AVLTree<>(new DatePair(p));
                }else{
                    dateTree=dateTree.insert(new DatePair(p));
                }

                if (priceTree==null) {
                    priceTree=new AVLTree<>(new PricePair(p));
                }else{
                    priceTree=priceTree.insert(new PricePair(p));
                }
            });
            priceTree.inOrderWithRange(new PricePair(550.0),new PricePair(600.0)).forEach(pair->{
                    res+="\n\n"+pair.toString()+": ";
                    PricePair.getProducts(pair).forEach(product->{
                        if (product instanceof IPhone) {
                            res+="\n"+((IPhone)product).toString();
                        } else if (product instanceof IPad) {
                            res+="\n"+((IPad)product).toString();
                        } else if (product instanceof MacBook) {
                            res+="\n"+((MacBook)product).toString();
                        }
                    });
                }
            );

            try {
                DatePair min = new DatePair(new SimpleDateFormat("dd/MM/yyyy").parse("10/08/2022"));
                DatePair max = new DatePair(new SimpleDateFormat("dd/MM/yyyy").parse("09/08/2022"));

                dateTree.inOrderWithRange(min,max).forEach(pair->{
                            res+="\n"+pair.toString()+": \n";
                            DatePair.getProducts(pair).forEach(product->{
                                if (product instanceof IPhone) {
                                    res+="\n"+((IPhone)product).toString();
                                } else if (product instanceof IPad) {
                                    res+="\n"+((IPad)product).toString();
                                } else if (product instanceof MacBook) {
                                    res+="\n"+((MacBook)product).toString();
                                }
                            });
                        }
                );
            } catch (ParseException e) {
                e.printStackTrace();
            }


            dataTestView.setText(res);
        });

//        UserAuth userAuth = UserAuth.getInstance();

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

//        userAuth.login("newUser@gmail.com","123456",user->{
//            databaseHelper.getUser(user.getUid(),userData->{
//                res+="\n\n"+userData.toString();
//                databaseHelper.getOrders(userData.getId(),orders->{
//                    orders.forEach(o1->{
//                        res+="\n\n"+o1.toString();
//                        databaseHelper.getOrder(userData.getId(),o1.getId(),o2->{
//                            res+="\n\n"+o2.toString();
//                            dataTestView.setText(res);
//                        });
//                    });
//                });
//                databaseHelper.getProducts(products -> {
//                    products.forEach(p1->{
//                        res+="\n\n"+p1.toString();
//                        databaseHelper.getProduct(p1.getId(),p2->{
//                            res+="\n\n"+p2.toString();
//                            dataTestView.setText(res);
//                        });
//                    });
//                });
//            });
//        });


//        readFromFile();
//        deleteAllProductsFireBase();
//        saveAllProductsFireBase();
//        addAllProductsFireBase();
//        bindAllProductsFireBase();
//        findAllProductsFireBase();

//        dataTestView.setText(res); // for test
    }

    private void initFireBase() {
        databaseHelper.DeleteUsers();
        databaseHelper.DeleteOrders();
        databaseHelper.DeleteProducts().addOnCompleteListener(task->{
            readFromFile();
            addToFireBase();
        });
    }

    private void readFromFile() {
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

    private void addToFireBase(){
        for (Product p: products) {
            databaseHelper.AddProduct(p).addOnCompleteListener(t1->{
                checkSum++;
                dataTestView.setText(checkSum+" products added");
            });
        }
    }

}