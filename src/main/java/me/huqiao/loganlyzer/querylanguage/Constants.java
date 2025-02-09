package me.huqiao.loganlyzer.querylanguage;

import java.util.ArrayList;
import java.util.List;

public class Constants {

    public static final List<String> keyWords = new ArrayList<String>();

    static{
        String keys = "select,from,where,order,group,split,limit,by";
        for(String key : keys.split(",")){
            keyWords.add(key);
        }
    }
}
