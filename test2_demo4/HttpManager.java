package com.example.dam_test2_training4;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;

public class HttpManager {

    public static String getUrlContent(String urlAddress) {

        HttpURLConnection conn = null;
        StringBuilder sb = null;
        BufferedReader reader = null;

        try {
            URL url = new URL(urlAddress);
            conn =(HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");
            conn.connect();

            sb = new StringBuilder();

            reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
            String linie;
            while((linie = reader.readLine()) != null ){
                sb.append(linie);
            }

        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        return sb.toString();

    }

    public static String getUrlContentForCSV(String urlAddress) {

        HttpURLConnection conn = null;
        StringBuilder sb = null;
        BufferedReader reader = null;

        try {
            URL url = new URL(urlAddress);
            conn =(HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");
            conn.connect();

            sb = new StringBuilder();

            reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
            String linie;
            while((linie = reader.readLine()) != null ){
                sb.append(linie).append("\n");
            }

        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        return sb.toString();

    }

}
