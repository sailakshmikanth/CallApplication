package com.example.calllogapplication.Data;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

public class StoreMap {

        public static HashMap<String, List<callView>> callLogMap;
        public static List<String> contactKeys;
        public static void setData(HashMap<String, List<callView>> map) {
            callLogMap = map;
        }


        public static void setContactKeys(){ contactKeys = new ArrayList<>(callLogMap.keySet());}
        public static HashMap<String, List<callView>> getData() {
            return callLogMap;
        }


        public static void sortMap(String number){
            Collections.sort(callLogMap.get(number), (a, b) ->
                Long.compare(Long.parseLong(b.getDate()), Long.parseLong(a.getDate()))
            );
        }
    }

