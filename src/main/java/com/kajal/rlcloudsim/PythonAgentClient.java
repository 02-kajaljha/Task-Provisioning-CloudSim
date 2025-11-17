package com.kajal.rlcloudsim;

import java.io.*;
import java.net.*;
import org.json.JSONObject;

public class PythonAgentClient {

    private static final String URL_API = "http://127.0.0.1:8000/get_action";

    public static int getAction(double[] state) {
        try {
            JSONObject json = new JSONObject();
            json.put("state", state);

            URL url = new URL(URL_API);
            HttpURLConnection con = (HttpURLConnection) url.openConnection();
            con.setRequestMethod("POST");
            con.setDoOutput(true);
            con.setRequestProperty("Content-Type", "application/json");

            OutputStream os = con.getOutputStream();
            os.write(json.toString().getBytes());
            os.flush();

            BufferedReader in = new BufferedReader(new InputStreamReader(con.getInputStream()));
            String response = in.readLine();
            JSONObject res = new JSONObject(response);

            return res.getInt("action");

        } catch (Exception e) {
            e.printStackTrace();
            return 0; 
        }
    }
}
