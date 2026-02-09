package com.example.listycity;

import android.os.Bundle;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity
        implements AddCityFragment.AddCityDialogListener {

    ListView cityList;
    CityArrayAdapter cityAdapter;
    ArrayList<City> dataList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        cityList = findViewById(R.id.city_list);
        FloatingActionButton addCityButton = findViewById(R.id.button_add_city);

        // Initial data
        String[] cities = {
                "Karachi", "Lahore", "Islamabad", "Hyderabad",
                "Multan", "Gujranwala", "Faisalabad",
                "Sukkur", "Peshawar", "Quetta"
        };

        String[] provinces = {
                "Sindh", "Punjab", "Federal", "Sindh",
                "Punjab", "Punjab", "Punjab",
                "Sindh", "KPK", "Balochistan"
        };

        dataList = new ArrayList<>();
        for (int i = 0; i < cities.length; i++) {
            dataList.add(new City(cities[i], provinces[i]));
        }

        cityAdapter = new CityArrayAdapter(this, dataList);
        cityList.setAdapter(cityAdapter);

        // Click to edit
        cityList.setOnItemClickListener((parent, view, position, id) -> {
            City selectedCity = dataList.get(position);
            AddCityFragment.newInstance(selectedCity, position).show(getSupportFragmentManager(), "EDIT_CITY");
        });

        // Long click to delete
        cityList.setOnItemLongClickListener((parent, view, position, id) -> {
            dataList.remove(position);
            cityAdapter.notifyDataSetChanged();
            return true;
        });

        // FloatingActionButton click listener to add
        addCityButton.setOnClickListener(v -> {
            AddCityFragment fragment = new AddCityFragment();
            fragment.show(getSupportFragmentManager(), "ADD_CITY");
        });
    }

    @Override
    public void addCity(City city) {
        dataList.add(city);
        cityAdapter.notifyDataSetChanged();
    }

    @Override
    public void updateCity(City city, int position) {
        dataList.set(position, city);
        cityAdapter.notifyDataSetChanged();
    }
}