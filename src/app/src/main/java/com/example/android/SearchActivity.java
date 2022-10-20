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
import com.example.android._data.model.AppleProduct;
import com.example.android._data.model.IPad;
import com.example.android._data.model.IPhone;
import com.example.android._data.model.MacBook;
import com.example.android._data.model.Product;
import com.example.android._data.structure.AVLTree;
import com.example.android._data.structure.DatePair;
import com.example.android._data.structure.Pair;
import com.example.android._data.structure.PricePair;
import com.example.android._data.util.Search;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class SearchActivity extends AppCompatActivity {
    ArrayList<HomeSearchModel> homeSearchModels = new ArrayList<>();
    int[] searchModelsImages = {R.drawable.iphone, R.drawable.macbook, R.drawable.ipad, R.drawable.ipad,
            R.drawable.iphone, R.drawable.ipad, R.drawable.iphone_old};
    String type,filter;
    int min, max;
    String minStr;
    String maxStr;

    TextView search;
    ImageView findFilter;
    ListPopupWindow listPopupWindow;

    static List<Product> productList = null;
    static AVLTree<Pair> dateTree = null;
    static AVLTree<Pair> priceTree = null;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_search);

        Intent intent = getIntent();
        type = intent.getStringExtra("type");
        filter = intent.getStringExtra("filter");
        minStr = intent.getStringExtra("min");
        maxStr = intent.getStringExtra("max");
        if (filter!=null&&type!=null&&minStr!=null&&maxStr!=null) {
            if (filter.equals("price")) {
                min = Integer.parseInt(minStr);
                max = Integer.parseInt(maxStr);
                if (priceTree==null) {
                    productList.forEach(p->{
                        if (priceTree==null) {
                            priceTree=new AVLTree<>(new PricePair(p));
                        }else{
                            priceTree=priceTree.insert(new PricePair(p));
                        }
                    });
                }
                homeSearchModels = new ArrayList<>();
                priceTree
                        .inOrderWithRange(new PricePair((double)min),new PricePair((double)max))
                        .forEach(ps->homeSearchModels.addAll(
                                PricePair
                                        .getProducts(ps)
                                        .stream()
                                        .filter(pp->pp.getType().equals(type))
                                        .map(pp->new HomeSearchModel((AppleProduct) pp))
                                        .collect(Collectors.toList())));
            } else if (filter.equals("date")) {
                if (dateTree==null) {
                    productList.forEach(p->{
                        if (dateTree==null) {
                            dateTree=new AVLTree<>(new DatePair(p));
                        }else{
                            dateTree=dateTree.insert(new DatePair(p));
                        }
                    });
                }
                homeSearchModels = new ArrayList<>();
                dateTree
                        .inOrderWithRange(new DatePair(minStr),new DatePair(maxStr))
                        .forEach(ps->homeSearchModels.addAll(
                                PricePair
                                        .getProducts(ps)
                                        .stream()
                                        .filter(pp->pp.getType().equals(type))
                                        .map(pp->new HomeSearchModel((AppleProduct) pp))
                                        .collect(Collectors.toList())));
            }
            // Part for recycler view
            RecyclerView recyclerView = findViewById(R.id.recycler_view);
            Search_RecyclerViewAdapter adapter = new Search_RecyclerViewAdapter(this,
                    homeSearchModels);
            recyclerView.setAdapter(adapter);
            recyclerView.setLayoutManager(new LinearLayoutManager(this));
        }else{
            // Part for recycler view
            RecyclerView recyclerView = findViewById(R.id.recycler_view);
            setUpSearchModels();
            Search_RecyclerViewAdapter adapter = new Search_RecyclerViewAdapter(this,
                    homeSearchModels);
            recyclerView.setAdapter(adapter);
            recyclerView.setLayoutManager(new LinearLayoutManager(this));
        }

        listPopupWindow = null;
        search = findViewById(R.id.search_bar);
        productList = new ArrayList<>();

        // Update search text
        String search_content = intent.getStringExtra("SEARCH");
        if (search_content!=null) {
            search.setText(search_content);
        }
        search.setImeOptions(EditorInfo.IME_ACTION_SEARCH);
        search.setInputType(EditorInfo.TYPE_CLASS_TEXT);


        DatabaseHelper.getInstance().getProducts(ps->{
            productList = ps;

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

            findFilter = findViewById(R.id.filter_image);
            findFilter.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    Intent intent = new Intent(getApplicationContext(), ChooseActivity.class);
                    startActivity(intent);
                }
            });


            if (dateTree==null) {
                productList.forEach(p->{
                    if (priceTree==null) {
                        priceTree=new AVLTree<>(new PricePair(p));
                    }else{
                        priceTree=priceTree.insert(new PricePair(p));
                    }
                });
            }

            if (priceTree==null) {
                productList.forEach(p->{
                    if (priceTree==null) {
                        priceTree=new AVLTree<>(new PricePair(p));
                    }else{
                        priceTree=priceTree.insert(new PricePair(p));
                    }
                });
            }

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

        List<String> suggestions = Search.getSearchSuggestions(keyword, productList);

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