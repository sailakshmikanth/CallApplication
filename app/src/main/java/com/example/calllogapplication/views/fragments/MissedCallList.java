package com.example.calllogapplication.views.fragments;

import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;

import androidx.fragment.app.Fragment;

import com.example.calllogapplication.views.adapter.myAdapter;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import com.example.calllogapplication.Data.StoreMap;
import com.example.calllogapplication.Data.callView;
import com.example.calllogapplication.R;

public class MissedCallList extends Fragment {

    private HashMap<String, List<callView>> missedCalls = new HashMap<>();
    private myAdapter adapter;
    ListView listView;
    View view;




    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        initializeAllViews(container, inflater); // initialising all views
        listView.setAdapter(adapter);  // setting myAdapter to listview
        return view;
    }

    // initialising all views
    private void initializeAllViews(ViewGroup container, LayoutInflater inflater) {
        view = inflater.inflate(R.layout.fragment_call_list, container, false);   // storing fragment view
        listView = view.findViewById(R.id.list_item);  // storing list view
        if(StoreMap.getData()!=null)
            setMissedCallsMap(StoreMap.getData());
        adapter = new myAdapter(getActivity(), missedCalls); // storing myAdapter object
    }

    // finding and storing all missed calls from map
    private void setMissedCallsMap(HashMap<String, List<callView>> originalMap) {

        for(String s:originalMap.keySet()){
            Log.d("asl","map data = "+s);
            List<callView> li = originalMap.get(s);
            Log.d("asl","list size = "+li.size());
            for(int i=0;i<li.size();i++) {
                String type = li.get(i).getType();
                Log.d("TAG_LOOP_TYPE", type);
                if (s!=null && ("3".equals(type) || "5".equals(type) || "6".equals(type))) {
                    Log.d("TAG_LOOP_TYPE","inside if = "+type);
                    if (missedCalls==null || !missedCalls.containsKey(s)) {
                        Log.d("TAG_LOOP_TYPE","inside 2nd if to create map key"+type);
                        missedCalls.put(s,new ArrayList<>());
                    }
                    Log.d("TAG_LOOP_TYPE","creating a list");
                    missedCalls.get(s).add(li.get(i));
                }
            }
        }
    }

}