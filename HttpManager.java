package com.example.BocMarioAdrian1085.helpers;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class HttpManager {

    public static String getUrlContent(String urlAddress) throws IOException {

        StringBuilder sb = new StringBuilder();
        HttpURLConnection conn = null;
        BufferedReader reader = null;

        try {
            URL url = new URL(urlAddress);
            conn = (HttpURLConnection) url.openConnection();
            conn.connect();

            reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
            String line;
            while((line = reader.readLine()) != null) {
                sb.append(line);
            }
        } finally {
            if (reader != null) reader.close();
            if (conn != null) conn.disconnect();
        }

        return sb.toString();

    }

}
