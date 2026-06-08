package org.example;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.swing.RowFilter;

public class FirstUniqElement {

    public static int firstElement (int[] mas){
        Map <Integer,Integer> mapa = new LinkedHashMap<>();
        for(int a: mas){
            mapa.put(a, mapa.getOrDefault(a,0)+1);
        }
        for (Map.Entry<Integer,Integer> entry: mapa.entrySet()) {
            if(entry.getValue()==1){
                return entry.getKey();
            }

        }
        return -1;
    }

    public static void main(String[] args) {
        int [] input = {1,1,2,3,4,5,1,2,3,4,5,6,7};
        System.out.println(firstElement(input));
    }
}
