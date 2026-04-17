package com.yt.graphql.yt_graphql.helper;

public class Exceptionhelper {

    public static RuntimeException throwResourceNotFoundException(){
        return new RuntimeException("Resource Not Found!!");
        
    } 

}
