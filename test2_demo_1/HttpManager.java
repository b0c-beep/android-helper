package com.example.dam_test2_training;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;

public class HttpManager {

    public static String getUrlContent(String urlAddress) throws IOException {
        StringBuilder sb = null;
        BufferedReader reader = null;
        HttpURLConnection conn = null;

        try {
            URL url = new URL(urlAddress);
            conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");
            conn.connect();

            sb = new StringBuilder();

            reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
            String linie;

            while((linie = reader.readLine()) != null) {
                sb.append(linie);
            }
        } finally {
            if (conn != null) conn.disconnect();
            if (reader != null) reader.close();
        }
        return sb.toString();
    }

}
