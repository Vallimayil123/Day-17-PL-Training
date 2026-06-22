package com.example.multiTable;

import org.springframework.stereotype.Service;

@Service
public class MultiService {
    StringBuilder res = new StringBuilder();
    public String getTable(int n){

        for(int i=1; i<=10; i++){
            res.append(i).append(" * ").append(n).append(" = ").append(i*n).append("\n");

        }
        return res.toString();

    }
}
