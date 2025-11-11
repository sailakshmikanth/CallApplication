package com.example.calllogapplication.views.fragments;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ListView;

import androidx.fragment.app.Fragment;

import com.example.calllogapplication.views.activities.allHistoryAboutContact;
import com.example.calllogapplication.views.adapter.myAdapter;
import com.example.calllogapplication.Data.StoreMap;
import com.example.calllogapplication.Data.callView;
import com.example.calllogapplication.R;

import java.util.HashMap;
import java.util.List;


public class CallListFragment extends Fragment {


    private HashMap<String, List<callView>> mycalls;
    private myAdapter adapter;
    private Button deleteBtn;
    boolean sortFlag;

    ListView listView;
    View view;


    public CallListFragment() {
        // empty constructor
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {

        initializeAllViews(container, inflater); // initialising all views

        Log.d("asl","my adapter class is set before calling");
        listView.setAdapter(adapter);
        Log.d("asl","my adapter class is set after calling");// setting myAdapter to listview

        listView.setOnItemClickListener((parent, view2, position, id) -> {
            history_of_particular_user(position); //  to get all history about a particular user at position key
        });

        // Handle item long click
        listView.setOnItemLongClickListener((parent, view1, position, id) -> {
            adapter.toggleSelection(position);
            toggleDeleteButton();
            return true;
        });

        // deleting data from user view and updating in storeMap class
        deleteBtn.setOnClickListener(v -> {
            adapter.deleteSelected();
            toggleDeleteButton();
        });

        toggleDeleteButton(); // to initially hidden delete button
        return view;
    }

    //  to get all history about a particular user at position key
    private void history_of_particular_user(int position) {

        HashMap<String, List<callView>> temp = StoreMap.callLogMap; // getting map data from storeMap class

        String selectedKey = adapter.getKey(position); // fetching the number in position key

        CallIntentHistoryAbout(selectedKey);    // invoking allHistory activity to see detailed history of a particular number
    }

    // invoking allHistory activity to see detailed history of a particular number
    private void CallIntentHistoryAbout(String selectedKey) {
        Intent it = new Intent(getActivity(), allHistoryAboutContact.class);
        it.putExtra("SelectedKey", selectedKey); // passing the key value to activity class
        startActivity(it);
    }

    // initialising all views
    private void initializeAllViews(ViewGroup container, LayoutInflater inflater) {
        view = inflater.inflate(R.layout.fragment_call_list, container, false);   // storing fragment view
        listView = view.findViewById(R.id.list_item);  // storing list view
        deleteBtn = view.findViewById(R.id.delete_button);
        mycalls = StoreMap.getData();
        adapter = new myAdapter(getActivity(), mycalls); // storing myAdapter object
    }

    // to make delete button visible or invisible
    private void toggleDeleteButton() {
        if (adapter.isInSelectionMode()) {
            deleteBtn.setVisibility(View.VISIBLE);
        } else {
            deleteBtn.setVisibility(View.GONE);
        }
    }

}