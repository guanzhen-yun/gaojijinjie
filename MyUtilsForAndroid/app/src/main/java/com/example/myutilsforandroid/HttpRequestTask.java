package com.example.myutilsforandroid;

import com.facebook.stetho.urlconnection.ByteArrayRequestEntity;
import com.facebook.stetho.urlconnection.SimpleRequestEntity;
import com.facebook.stetho.urlconnection.StethoURLConnectionManager;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;

public class HttpRequestTask implements Runnable {
    private static final int READ_TIMEOUT_MS = 100;
    private static final int CONNECT_TIMEOUT_MS = 100;
    private final HttpRequest request;
    private final Callback callback;
    private final StethoURLConnectionManager stethoManager;

    public HttpRequestTask(HttpRequest request, Callback callback) {
        this.request = request;
        this.callback = callback;
        stethoManager = new StethoURLConnectionManager(request.friendlyName);
    }

    @Override
    public void run() {
        try {
            HttpResponse response = doFetch();
            callback.onResponse(response);
        } catch (IOException e) {
            callback.onFailure(e);
        }
    }

    private HttpResponse doFetch() throws IOException {
        HttpURLConnection conn = configureAndConnectRequest();
        try {
            ByteArrayOutputStream out = new ByteArrayOutputStream();
            InputStream rawStream = conn.getInputStream();
            try {
                rawStream = stethoManager.interpretResponseStream(rawStream);
                InputStream decompressedStream = applyDecompressedIfApplicable(conn, rawStream);
                if (decompressedStream != null) {
                    copy(decompressedStream, out, new byte[1024]);
                }
            } finally {
                if (rawStream != null) {
                    rawStream.close();
                }
            }
            return new HttpResponse(conn.getResponseCode(), out.toByteArray());
        } finally {
            conn.disconnect();
        }
    }

    private InputStream applyDecompressedIfApplicable(HttpURLConnection conn, InputStream rawStream) {
        return null;
    }

    private void copy(InputStream decompressedStream, ByteArrayOutputStream out, byte[] bytes) {

    }

    private HttpURLConnection configureAndConnectRequest() throws IOException {
        URL url = new URL(request.url);
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        try {
            conn.setReadTimeout(READ_TIMEOUT_MS);
            conn.setConnectTimeout(CONNECT_TIMEOUT_MS);
            conn.setRequestMethod(request.method.toString());
            requestDecompression(conn);

            SimpleRequestEntity requestEntity = null;
            if (request.body != null) {
                requestEntity = new ByteArrayRequestEntity(request.body);
            }
            stethoManager.preConnect(conn, requestEntity);
            try {
                if (request.method == HttpMethod.POST) {
                    if (requestEntity == null) {
                        throw new IllegalStateException("POST requires an entity");
                    }
                    conn.setDoOutput(true);
                    requestEntity.writeTo(conn.getOutputStream());
                }
                conn.connect();
                stethoManager.postConnect();
                return conn;
            } catch (IOException inner) {
                stethoManager.httpExchangeFailed(inner);
                throw inner;
            }
        } catch (IOException outer) {
            conn.disconnect();
            throw outer;
        }
    }

    private void requestDecompression(HttpURLConnection conn) {

    }
}
