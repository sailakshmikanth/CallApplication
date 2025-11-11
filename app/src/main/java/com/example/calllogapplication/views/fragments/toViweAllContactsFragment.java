package com.example.calllogapplication.views.fragments;


import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;

import androidx.fragment.app.Fragment;

import com.example.calllogapplication.R;
import com.example.calllogapplication.views.adapter.FullDetailAdapter;
import com.example.calllogapplication.Data.callView;

import java.util.HashMap;
import java.util.List;


public class toViweAllContactsFragment extends Fragment {
    private final int limit;
    HashMap<String, List<callView>> mp;
    private FullDetailAdapter adapter;
    String key;
    View view;
    ListView listView;
    public toViweAllContactsFragment(HashMap<String, List<callView>> callMap, String key, int limit) {
        this.mp = callMap;
        this.key = key;
        this.limit = limit;
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        initializeAllViews(inflater,container);  // initialising all views
        listView.setAdapter(adapter);
        return view;
    }

    // initialising all views
    private void initializeAllViews(LayoutInflater inflater, ViewGroup container) {
        view = inflater.inflate(R.layout.fragment_to_viwe_all_contacts, container, false);// storing fragment view
        listView = view.findViewById(R.id.allList); // storing list view
        adapter = new FullDetailAdapter(getActivity(),mp,key,limit);  // storing myAdapter object
    }
}



