package com.example.android.ui.main;

import androidx.lifecycle.ViewModelProvider;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageButton;
import android.widget.ListView;
import android.widget.TextView;

import com.example.android.Adapters.Purchase_RecyclerViewAdapter;
import com.example.android.DataTestActivity;
import com.example.android.R;
import com.example.android._data.model.Product;

import java.util.List;

public class DataTestFragment extends Fragment {

    DataTestViewModel mViewModel;
    ListView listView;
    List<Product> products;

    public static DataTestFragment newInstance() {
        return new DataTestFragment();
    }

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        mViewModel = new ViewModelProvider(this).get(DataTestViewModel.class);
        // TODO: Use the ViewModel
        products = mViewModel.getProducts();
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {


        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_data_test, container, false);
        // data list
        String[] data = products.toArray(new String[products.size()]);

        listView=view.findViewById(R.id.list_view);
        ArrayAdapter<String> adapter = new ArrayAdapter<String>(view.getContext(),R.layout.fragment_data_test,data);


        return inflater.inflate(R.layout.fragment_data_test, container, false);
    }

}