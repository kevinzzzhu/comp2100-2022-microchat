package com.example.android;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.media.Image;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import com.example.android._data.dao.DatabaseHelper;
import com.example.android._data.model.AppleProduct;
import com.example.android._data.model.IPad;
import com.example.android._data.model.IPhone;
import com.example.android._data.model.MacBook;
import com.example.android._data.model.User;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.FirebaseDatabase;

public class ItemActivity extends AppCompatActivity {
    ImageView image;
    Button buy;
    ImageButton like;
    TextView seller, title, price, detail1, detail2, detail3;
    Boolean clicked = false, ordered = false;
    DatabaseHelper db = DatabaseHelper.getInstance();
    FirebaseAuth auth = FirebaseAuth.getInstance();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_item);
        buy = findViewById(R.id.item_buy_button);
        like = findViewById(R.id.item_like);
        seller = findViewById(R.id.item_seller);
        title = findViewById(R.id.item_title);
        price = findViewById(R.id.item_price);
        detail1 = findViewById(R.id.item_detail1);
        detail2 = findViewById(R.id.item_detail2);
        detail3 = findViewById(R.id.item_detail3);
        image = findViewById(R.id.item_image);

        Intent intent = getIntent();
        String productID = intent.getStringExtra("PRODUCTID");
        String purchased = intent.getStringExtra("PURCHASED");
        if (purchased != null){
            if (purchased.equals("true")){
                ordered = true;
                buy.setText("Sold out!");
            }
        }
        if (productID == null){
            return;
        }
        db.getProduct(productID, product -> {
            title.setText(((AppleProduct) product).getModelName());
            price.setText("AU$ " + Double.toString(((AppleProduct) product).getPrice()));
            detail1.setText(getDetail1((AppleProduct) product));
            detail2.setText(getDetail2((AppleProduct) product));
            detail3.setText(getDetail3((AppleProduct) product));
            if (product.getType().equals("ipad")){
                image.setImageResource(R.drawable.ipad2022);
            }
            if (product.getType().equals("iphone")){
                image.setImageResource(R.drawable.iphone13);
            }
        });
        db.getUser(auth.getUid(), user -> {
            for (var items : user.getWishList()){
                if (productID.equals(items)){
                    like.setImageResource(R.drawable.ic_baseline_add_wishlist_clicked_24);
                }
            }
        });
        // Set up buy button
        buy.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (ordered){
                    Toast.makeText(getApplicationContext(), "Item already sold out!",
                            Toast.LENGTH_SHORT).show();
                }
                else {
                    Intent intent = new Intent(getApplicationContext(), CheckoutActivity.class);
                    // put extra details for the item
                    intent.putExtra("PRODUCTID", productID);
                    startActivity(intent);
                }
            }
        });
        // Activate like button
        like.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (!ordered) {
                    if (clicked){
                        like.setImageResource(R.drawable.ic_baseline_add_wishlist_unclicked_24);
                        db.getUser(auth.getUid(), user -> {
                            user.removeFromWishList(productID);
                            db.updateUser(user);
                        });
                        clicked = false;
                    }
                    else{
                        like.setImageResource(R.drawable.ic_baseline_add_wishlist_clicked_24);
                        db.getUser(auth.getUid(), user -> {
                            user.addWishProduct(productID);
                            db.updateUser(user);
                        });
                        clicked = true;
                    }
                }
            }
        });
        // Set up seller
        seller.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                db.getUsers(users -> {
                    for (var us : users){
                        if (us.getEmail().equals("apple@icloud.com")){
                            if (us.getProfileStatus()){
                                Intent in = new Intent(getApplicationContext(), PrivateProfileActivity.class);
                                startActivity(in);
                            }
                            else {
                                Intent in = new Intent(getApplicationContext(), ReadOnlyProfileActivity.class);
                                startActivity(in);
                            }
                        }
                    }
                });
            }
        });
    }

    public String getDetail1(AppleProduct appleProduct){
        return "Condition: " + appleProduct.getCondition()
                + ",   Since: " + appleProduct.getPublishDate();
    }

    public String getDetail2(AppleProduct appleProduct){
        return  "State: " + appleProduct.getState() + ",   Color: " + appleProduct.getColor();
    }

    public String getDetail3(AppleProduct appleProduct){
        String output = "";
        if (appleProduct.getType().equals("ipad")){
            output += "Mem Size: " + ((IPad) appleProduct).getMemoryStorage() + "GB,   Style name: " +
                    ((IPad) appleProduct).getStyleName();
        }
        else if (appleProduct.getType().equals("iphone")){
            output += "Size Name: " + ((IPhone) appleProduct).getSizeName() + "GB";
        }
        else if (appleProduct.getType().equals("macbook")){
            output += "Memory Storage: " + ((MacBook) appleProduct).getMemoryStorage() + "GB,   Ram: " +
                    ((MacBook) appleProduct).getRam() + "GB";
        }
        return output;
    }

}