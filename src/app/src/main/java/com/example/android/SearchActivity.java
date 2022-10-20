package com.example.android;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.ListPopupWindow;
import android.widget.TextView;

import com.example.android.Adapters.Search_RecyclerViewAdapter;
import com.example.android.Models.HomeSearchModel;
import com.example.android._data.dao.DatabaseHelper;
import com.example.android._data.model.Product;
import com.example.android._data.util.Search;

import java.util.ArrayList;
import java.util.List;

public class SearchActivity extends AppCompatActivity {
    ArrayList<HomeSearchModel> homeSearchModels = new ArrayList<>();
    int[] searchModelsImages = {R.drawable.iphone, R.drawable.macbook, R.drawable.ipad, R.drawable.ipad,
            R.drawable.iphone, R.drawable.ipad, R.drawable.iphone_old};

    TextView search;
    ImageView findFilter;
    ListPopupWindow listPopupWindow;

    List<Product> products;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_search);

        listPopupWindow = null;
        products = new ArrayList<>();

        // Update search text
        Intent intent = getIntent();
        String search_content = intent.getStringExtra("SEARCH");
        search = findViewById(R.id.search_bar);
        search.setText(search_content);
        search.setImeOptions(EditorInfo.IME_ACTION_SEARCH);
        search.setInputType(EditorInfo.TYPE_CLASS_TEXT);


        DatabaseHelper.getInstance().getProducts(ps->{
            products = ps;

            search.setOnEditorActionListener(new TextView.OnEditorActionListener() {
                @Override
                public boolean onEditorAction(TextView textView, int actionId, KeyEvent keyEvent) {
                    if (actionId==EditorInfo.IME_ACTION_SEND ||(keyEvent!=null&&keyEvent.getKeyCode()== KeyEvent.KEYCODE_ENTER))
                    {
                        if (listPopupWindow!=null) {
                            listPopupWindow.dismiss();
                        }
                        return true;
                    }
                    return false;
                }
            });
            search.addTextChangedListener(new TextWatcher() {
                @Override
                public void beforeTextChanged(CharSequence s, int start, int count, int after) {
                }

                @Override
                public void onTextChanged(CharSequence s, int start, int before, int count) {

                }

                @Override
                public void afterTextChanged(Editable s) {
                    String keyword = search.getText().toString();
                    showListPopupWindow(keyword);
                }
            });
//            search.setOnKeyListener(new View.OnKeyListener() {
//                public boolean onKey(View v, int keyCode, KeyEvent event) {
//                    // If the event is a key-down event on the "enter" button
//                    if ((event.getAction() == KeyEvent.ACTION_DOWN) &&
//                            (keyCode == KeyEvent.KEYCODE_ENTER)) {
//                        Intent intent = new Intent(getApplicationContext(), SearchActivity.class);
//                        // put extra details for the item
//                        intent.putExtra("SEARCH", search.getText().toString());
//                        startActivity(intent);
//                    }
//
//                    if (event.getAction() == KeyEvent.ACTION_DOWN) {
//                        return true;
//                    }
//
//                    return false;
//                }
//            });

            findFilter = findViewById(R.id.filter_image);
            findFilter.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    Intent intent = new Intent(getApplicationContext(), ChooseActivity.class);
                    startActivity(intent);
                }
            });
            // Part for recycler view
            RecyclerView recyclerView = findViewById(R.id.recycler_view);
            setUpSearchModels();
            Search_RecyclerViewAdapter adapter = new Search_RecyclerViewAdapter(this,
                    homeSearchModels);
            recyclerView.setAdapter(adapter);
            recyclerView.setLayoutManager(new LinearLayoutManager(this));
        });
    }

    private void setUpSearchModels(){
        String[] searchTitles = getResources().getStringArray(R.array.sample_search_titles);
        String[] searchDetails = getResources().getStringArray(R.array.sample_search_details);
        String[] searchPrice = getResources().getStringArray(R.array.sample_wishlist_price);

        for (int i = 0; i < searchTitles.length; i++){
            homeSearchModels.add(new HomeSearchModel(searchTitles[i],
                    searchDetails[i], searchPrice[i], searchModelsImages[i]));
        }
    }

    private void showListPopupWindow(String keyword) {
        if (keyword.isEmpty()) {
            return;
        }
        System.out.println("show****************");

        List<String> suggestions = Search.getSearchSuggestions(keyword,products);

        suggestions.forEach(System.out::println);

        if (listPopupWindow == null) {
            listPopupWindow = new ListPopupWindow(SearchActivity.this);
            listPopupWindow.setAdapter(new ArrayAdapter<String>(this, android.R.layout.simple_list_item_1, suggestions));
            listPopupWindow.setAnchorView(search);
            listPopupWindow.setModal(true);
        }

        listPopupWindow.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                search.setText(suggestions.get(position));
                listPopupWindow.dismiss();
            }
        });
        listPopupWindow.show();
    }
}