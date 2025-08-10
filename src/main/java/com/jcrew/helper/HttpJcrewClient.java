package com.jcrew.helper;

import java.io.*;
import java.net.URL;

import com.cucumber.listener.Reporter;
import com.jcrew.cucumber.util.E2EPropertyReader;
import com.jcrew.cucumber.util.e2e.E2ECommon;

import org.apache.commons.io.FileUtils;
import org.apache.http.Header;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpDelete;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.client.methods.HttpPut;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
@SuppressWarnings("unused")
public class HttpJcrewClient {
    private static Header[] headers;
    private CloseableHttpClient httpClient;
    private static CloseableHttpResponse response;
    private int statusCode;
    private String statusMessage;
    protected static E2EPropertyReader e2ePropertyReader = E2EPropertyReader.getPropertyReader();
    public void executeRequest(String uri, String verb, String requestData) throws IOException {
        if (verb.equalsIgnoreCase("GET")) {
            doGetOnPath(uri, "");
        } else if (verb.equalsIgnoreCase("POST")) {
            doPostOnPath(uri, requestData);
        } else if (verb.equalsIgnoreCase("PUT")) {
            doPutOnPath(uri, requestData);
        } else if (verb.equalsIgnoreCase("DELETE")) {
            doDeleteOnPath(uri, "");
        } else {
            throw new UnsupportedOperationException(verb);
        }
    }

    
	public void doGetOnPath(String uri, String authToken) throws IOException {
        try {
            httpClient = HttpClients.createDefault();
            String inputUrl = uri;
            HttpGet httpGet = new HttpGet(inputUrl);
            httpGet.addHeader("Authorization", authToken);
            response = httpClient.execute(httpGet);
            statusCode = response.getStatusLine().getStatusCode();
            statusMessage = response.getStatusLine().getReasonPhrase();
            headers = response.getAllHeaders();
            String jsonData = getJsonDataFromInputStream(response.getEntity().getContent());
        } finally {
            //response.close();
        }
    }

    public void doDeleteOnPath(String uri, String authToken) throws IOException {
        try {
            httpClient = HttpClients.createDefault();
            String inputUrl = uri;
            HttpDelete httpDelete = new HttpDelete(inputUrl);
            httpDelete.addHeader("Authorization", authToken);
            response = httpClient.execute(httpDelete);
            statusCode = response.getStatusLine().getStatusCode();
            statusMessage = response.getStatusLine().getReasonPhrase();
            headers = response.getAllHeaders();
            String jsonData = getJsonDataFromInputStream(response.getEntity().getContent());
        } finally {
            response.close();
        }
    }

    public void doPostOnPath(String uri, String body) throws IOException {
    	
        try {
            httpClient = HttpClients.createDefault();
            HttpPost httpPost = new HttpPost(uri);
            StringEntity input = new StringEntity(body);
            input.setContentType("application/json");
            httpPost.setHeader("Authorization", "Bearer eyJhbGciOiJSUzI1NiIsInR5cCI6IkpXVCJ9.eyJ1c2VyT3JncyI6WyJKQ1JFVy1VUyJdLCJ1c2VyX25hbWUiOiJhZG1pbi11c0BqY3Jldy5jb20iLCJ1c2VyTG9jYXRpb25zIjpbXSwibG9jYWxlIjoiZW4iLCJhdXRob3JpdGllcyI6WyJST0xFX1N5c3RlbUFkbWluIiwiUk9MRV9VU0VSIl0sImNsaWVudF9pZCI6Im9tbmljb21wb25lbnQuMS4wLjAiLCJ1c2VyVGltZVpvbmUiOiJBbWVyaWNhL05ld19Zb3JrIiwiZWRnZSI6MCwibGFyZ2VTdG9yZUFjY2VzcyI6InRydWUiLCJzY29wZSI6WyJvbW5pIiwiY29tcG9uZW50Il0sIm9yZ2FuaXphdGlvbiI6IkpDUkVXLVVTIiwiZXhwIjoxNTY1ODMwMjY0LCJqdGkiOiJlYWZhOTBhOC1kM2VjLTQ4MGUtOTc5Ny1hYmI3OWNkMDU5YTcifQ.E_-xN1XgB8sJQ2NO-jQNJ4aEQk7aywVCewTC5tTeaX56zSqqB5EeKvH1Jp3NI7EkvNPiy6PE2fbZ2uM_2-UZBWzKtAzlrG2Gd8RqlXKnxM6pY3gBZo7WM_uoi7j3PuDMt15mFsIIOZbRILKyl5aOH7R-4aIiX2vYGAWiAM5XolbjYL_bQul2dYvRbY83VZ0sUrcxU7xU5xGnU-LoVXq089Q3ufbdYkzqyC4T1gHLYGgwMr-rM9hGInRqmgQYlKbQrpLqTq9nfAIIDv0GY4uGL1UC5jX___WRDqQPH6hDDnIUSQ3d5eASBcg2PAAcoaIZv-bi7LxEx73lqsuLUIr6vQ");
            httpPost.setHeader("Content-Type", "application/json");
            httpPost.setEntity(input);
            response = httpClient.execute(httpPost);
            statusCode = response.getStatusLine().getStatusCode();
            statusMessage = response.getStatusLine().getReasonPhrase();
            headers = response.getAllHeaders();
            String jsonData = getJsonDataFromInputStream(response.getEntity().getContent());
        } finally {
            response.close();
        }
    }
public void doPostOnPathMAO(String uri, String body) throws IOException {
	String authorisation = e2ePropertyReader.getProperty("Token");
        try {
            httpClient = HttpClients.createDefault();
            HttpPost httpPost = new HttpPost(uri);
            StringEntity input = new StringEntity(body);
            input.setContentType("application/json");
            httpPost.setHeader("Authorization",authorisation);
            httpPost.setHeader("Content-Type", "application/json");
            httpPost.setEntity(input);
            response = httpClient.execute(httpPost);
            statusCode = response.getStatusLine().getStatusCode();
            statusMessage = response.getStatusLine().getReasonPhrase();
            headers = response.getAllHeaders();
            String jsonData = getJsonDataFromInputStream(response.getEntity().getContent());
        } finally {
            response.close();
        }
    }

    public void doPutOnPath(String uri, String body) throws IOException {
        httpClient = HttpClients.createDefault();
        HttpPut httpPut = new HttpPut(uri);
        StringEntity input = new StringEntity(body);

        try {
            input.setContentType("application/json");
            httpPut.setEntity(input);
            httpPut.setHeader("Authorization", "");
            response = httpClient.execute(httpPut);
            statusCode = response.getStatusLine().getStatusCode();
            statusMessage = response.getStatusLine().getReasonPhrase();
            headers = response.getAllHeaders();
            String jsonData = getJsonDataFromInputStream(response.getEntity().getContent());
        } finally {
            response.close();
        }
    }

    public int getStatusCode() {
        return this.statusCode;
    }

    public String getStatusMessage() {
        return this.statusMessage;
    }

   
	public Header[] getAllResponseHeaders() {
        return HttpJcrewClient.headers;
    }

    private String getJsonDataFromInputStream(InputStream inputStream) {
        BufferedReader br = null;
        StringBuilder sb = new StringBuilder();

        String line = "";
        try {
            br = new BufferedReader(new InputStreamReader(inputStream));
            while ((line = br.readLine()) != null) {
                sb.append(line);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return sb.toString();
    }

    public void downloadFile(String srcUrl, String destLocFilePath) {
        if (srcUrl.contains("http")) {
            try {
                File file = new File(destLocFilePath);
                URL myUrl = new URL(srcUrl);
                FileUtils.copyURLToFile(myUrl, file);
            } catch (Exception e) {
                Reporter.addStepLog("Unable download file from url: " + srcUrl + " so skipping this file comparision");
            }
        }
    }

    public static boolean isLinkStatusIsOk(String url) {
        boolean isLinkStatusIsOk = false;
        try {
            HttpJcrewClient http = new HttpJcrewClient();
            http.doGetOnPath(url, "");
            System.out.println(http.statusCode);
            if (http.statusCode == 200) {
                isLinkStatusIsOk = true;
            }
            /*else if (http.statusCode == 404){
                isLinkStatusIsOk=true;
                Reporter.addStepLog("Hmm.. page is displayed for foww ");
            }*/
        } catch (Exception e) {
            Reporter.addStepLog("");
        }
        return isLinkStatusIsOk;
    }
    public static boolean isPostStatusIsOk(String url,String body) {
        boolean isPostStatusIsOk = false;
        try {
            HttpJcrewClient http = new HttpJcrewClient();
            http.doPostOnPathMAO(url,body);
            System.out.println(http.statusCode);
            if (http.statusCode == 200) {
                isPostStatusIsOk = true;
            }
        } catch (Exception e) {
            Reporter.addStepLog("");
        }
        return isPostStatusIsOk;
    }
}
