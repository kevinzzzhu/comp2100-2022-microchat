package com.example.android;

import androidx.appcompat.app.AppCompatActivity;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;

import com.example.android._data.dao.DatabaseHelper;
import com.example.android._data.model.User;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.firebase.auth.FirebaseAuth;

import java.io.FileNotFoundException;
import java.io.InputStream;
import java.util.Objects;

public class ProfileActivity extends AppCompatActivity {

    EditText aboutMe, contact1, contact2, details1, details2;
    TextView aboutMeEdit, contactEdit, detailsEdit, username;
    Boolean aboutMeState = false, contactState = false, detailsState = false, pop = false;
    ImageView avatar;
    Switch privateOrpublic;
    Button message;
    DatabaseHelper db = DatabaseHelper.getInstance();
    FirebaseAuth auth = FirebaseAuth.getInstance();


    private static int RESULT_LOAD_IMAGE = 1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);
        privateOrpublic = findViewById(R.id.popSwitch);
        message = findViewById(R.id.my_profile_message);
        avatar = findViewById(R.id.profile_image);
        username = findViewById(R.id.profile_username);
        contact1 = findViewById(R.id.contact_method1);
        aboutMe = findViewById(R.id.about_me);
        contact2 = findViewById(R.id.contact_method2);
        details1 = findViewById(R.id.details1);
        contactEdit = findViewById(R.id.contact_method_edit);
        aboutMeEdit = findViewById(R.id.about_me_edit);
        details2 = findViewById(R.id.details2);
        detailsEdit = findViewById(R.id.details_edit);

        db.getUser(auth.getUid(), user -> {
            username.setText(user.getUsername());
            aboutMe.setText(user.getDescription());
            contact1.setText(user.getPhoneNumber());
            contact2.setText(user.getEmail());
            details1.setText(user.getDetail1());
            details2.setText(user.getDetail2());
            if (user.getProfileStatus())
                privateOrpublic.setChecked(false);
            else privateOrpublic.setChecked(true);
            pop = user.getProfileStatus();
            if (!pop){
                privateOrpublic.setText(" Public");
                privateOrpublic.setChecked(true);
            }
            else {
                privateOrpublic.setText("Private");
                privateOrpublic.setChecked(false);
            }
        });
        // Set up message
        message.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Toast.makeText(ProfileActivity.this, "You cannot message yourself!", Toast.LENGTH_LONG).show();
            }
        });
        // Set up switch
        privateOrpublic.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (pop){
                    pop = false;
                    privateOrpublic.setText(" Public");
                }
                else {
                    pop = true;
                    privateOrpublic.setText("Private");
                }
                db.getUser(auth.getUid(), user -> {
                    user.setProfileStatus(pop);
                    db.updateUser(user);
                });
            }
        });
        // Set up about me
        aboutMe.setFocusable(false);
        aboutMe.setEnabled(false);
        aboutMe.setClickable(false);
        aboutMe.setFocusableInTouchMode(false);
        aboutMeEdit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (aboutMeState){
                    aboutMeEdit.setText("Edit");
                    aboutMeState = false;
                    aboutMe.setFocusable(false);
                    aboutMe.setEnabled(false);
                    aboutMe.setClickable(false);
                    aboutMe.setFocusableInTouchMode(false);
                    aboutMe.setBackgroundResource(android.R.color.transparent);
                    db.getUser(auth.getUid(), user -> {
                        user.setDescription(aboutMe.getText().toString());
                        db.updateUser(user);
                    });
                }
                else {
                    aboutMeEdit.setText("Save");
                    aboutMeState = true;
                    aboutMe.setFocusable(true);
                    aboutMe.setEnabled(true);
                    aboutMe.setClickable(true);
                    aboutMe.setFocusableInTouchMode(true);
                    aboutMe.setBackgroundResource(android.R.color.darker_gray);
                }
            }
        });
        // Set up contact method
        contact1.setFocusable(false);
        contact1.setEnabled(false);
        contact1.setClickable(false);
        contact1.setFocusableInTouchMode(false);
        contact2.setFocusable(false);
        contact2.setEnabled(false);
        contact2.setClickable(false);
        contact2.setFocusableInTouchMode(false);
        contactEdit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (contactState){
                    contactEdit.setText("Edit");
                    contactState = false;
                    contact1.setFocusable(false);
                    contact1.setEnabled(false);
                    contact1.setClickable(false);
                    contact1.setFocusableInTouchMode(false);
                    contact2.setFocusable(false);
                    contact2.setEnabled(false);
                    contact2.setClickable(false);
                    contact2.setFocusableInTouchMode(false);
                    contact1.setBackgroundResource(android.R.color.transparent);
                    contact2.setBackgroundResource(android.R.color.transparent);
                    db.getUser(auth.getUid(), user -> {
                        user.setContact1(contact1.getText().toString());
                        user.setContact2(contact2.getText().toString());
                        db.updateUser(user);
                    });
                }
                else {
                    contactEdit.setText("Save");
                    contactState = true;
                    contact1.setFocusable(true);
                    contact1.setEnabled(true);
                    contact1.setClickable(true);
                    contact1.setFocusableInTouchMode(true);
                    contact2.setFocusable(true);
                    contact2.setEnabled(true);
                    contact2.setClickable(true);
                    contact2.setFocusableInTouchMode(true);
                    contact1.setBackgroundResource(android.R.color.darker_gray);
                    contact2.setBackgroundResource(android.R.color.darker_gray);
                }
            }
        });
        // Set up Details
        details1.setFocusable(false);
        details1.setEnabled(false);
        details1.setClickable(false);
        details1.setFocusableInTouchMode(false);
        details2.setFocusable(false);
        details2.setEnabled(false);
        details2.setClickable(false);
        details1.setFocusableInTouchMode(false);
        detailsEdit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (detailsState){
                    detailsEdit.setText("Edit");
                    detailsState = false;
                    details1.setFocusable(false);
                    details1.setEnabled(false);
                    details1.setClickable(false);
                    details1.setFocusableInTouchMode(false);
                    details2.setFocusable(false);
                    details2.setEnabled(false);
                    details2.setClickable(false);
                    details2.setFocusableInTouchMode(false);
                    details1.setBackgroundResource(android.R.color.transparent);
                    details2.setBackgroundResource(android.R.color.transparent);
                    db.getUser(auth.getUid(), user -> {
                        user.setDetail1(details1.getText().toString());
                        user.setDetail2(details2.getText().toString());
                        db.updateUser(user);
                    });
                }
                else {
                    detailsEdit.setText("Save");
                    detailsState = true;
                    details1.setFocusable(true);
                    details1.setEnabled(true);
                    details1.setClickable(true);
                    details1.setFocusableInTouchMode(true);
                    details2.setFocusable(true);
                    details2.setEnabled(true);
                    details2.setClickable(true);
                    details2.setFocusableInTouchMode(true);
                    details1.setBackgroundResource(android.R.color.darker_gray);
                    details2.setBackgroundResource(android.R.color.darker_gray);
                }
            }
        });
        // Change avatar
        avatar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent photoPickerIntent = new Intent(Intent.ACTION_PICK);
                photoPickerIntent.setType("image/*");
                startActivityForResult(photoPickerIntent, RESULT_LOAD_IMAGE);
            }
        });
    }
    @Override
    protected void onActivityResult(int reqCode, int resultCode, Intent data) {
        super.onActivityResult(reqCode, resultCode, data);
        if (resultCode == RESULT_OK) {
            try {
                final Uri imageUri = data.getData();
                final InputStream imageStream = getContentResolver().openInputStream(imageUri);
                final Bitmap selectedImage = BitmapFactory.decodeStream(imageStream);
                avatar.setImageBitmap(selectedImage);
            } catch (FileNotFoundException e) {
                e.printStackTrace();
                Toast.makeText(ProfileActivity.this, "Something went wrong", Toast.LENGTH_LONG).show();
            }

        }else {
            Toast.makeText(ProfileActivity.this, "You haven't picked Image",Toast.LENGTH_LONG).show();
        }
    }
}