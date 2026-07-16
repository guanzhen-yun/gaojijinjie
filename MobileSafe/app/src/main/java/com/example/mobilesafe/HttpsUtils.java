package com.example.mobilesafe;


import android.content.Context;
import android.util.Log;

import org.apache.http.conn.ssl.SSLSocketFactory;

import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSession;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;

import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.InvalidKeyException;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.SignatureException;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;

public class HttpsUtils {
    private static final String TAG = "HttpsUtils";

//    private static class MyTrustManager implements X509TrustManager {
//        @Override
//        public void checkClientTrusted(X509Certificate[] chain, String authType) throws CertificateException {
//            //默认接受任意的客户端证书
//        }
//
//        @Override
//        public void checkServerTrusted(X509Certificate[] chain, String authType) throws CertificateException {
//            //默认接受任意的服务端证书
//        }
//
//        @Override
//        public X509Certificate[] getAcceptedIssuers() {
//            return null;
//        }
//    }

    public void init(Context context) throws CertificateException, IOException, NoSuchProviderException, NoSuchAlgorithmException, KeyManagementException {
        CertificateFactory cf = CertificateFactory.getInstance("X.509");
        InputStream caInput = new BufferedInputStream(context.getAssets().open("asce1885.crt"));//证书位于assets目录中
        final Certificate ca;
        try {
            ca = cf.generateCertificate(caInput);
        } finally {
            caInput.close();
        }
        MyTrustManager trustManager = new MyTrustManager(ca);
        SSLContext sslContext = SSLContext.getInstance("TLSv1", "AndroidOpenSSL");
        sslContext.init(null, new TrustManager[]{trustManager}, null);


        HttpsURLConnection.setDefaultHostnameVerifier(hv);


//        boolean trustStore = true;
//        SSLSocketFactory sf = new SSLSocketFactory(trustStore);
////        sf.setHostnameVerifier(SSLSocketFactory.ALLOW_ALL_HOSTNAME_VERIFIER);  //信任所有证书
//        sf.setHostnameVerifier(SSLSocketFactory.STRICT_HOSTNAME_VERIFIER);
    }

    private static class MyTrustManager implements X509TrustManager {
        private Certificate mCa;

        public MyTrustManager(Certificate ca) {
            mCa = ca;
        }

        @Override
        public void checkClientTrusted(X509Certificate[] chain, String authType) throws CertificateException {
            //默认接受任意的客户端证书
        }

        @Override
        public void checkServerTrusted(X509Certificate[] chain, String authType) throws CertificateException {
            if (null == chain || 0 == chain.length) {
                Log.e(TAG, "Certificate chain is invalid.");
            } else if (null == authType || 0 == authType.length()) {
                Log.e(TAG, "Authentication type is invalid.");
            } else {
                for (X509Certificate cert : chain) {
                    //校验证书的有效期
                    cert.checkValidity();
                    try {
                        cert.verify(mCa.getPublicKey());
                    } catch (NoSuchAlgorithmException e) {
                        e.printStackTrace();
                    } catch (InvalidKeyException e) {
                        e.printStackTrace();
                    } catch (NoSuchProviderException e) {
                        e.printStackTrace();
                    } catch (SignatureException e) {
                        e.printStackTrace();
                    }
                }
            }
        }

        @Override
        public X509Certificate[] getAcceptedIssuers() {
            return new X509Certificate[0];
        }
    }

    //漏洞代码
//    HostnameVerifier hv = new HostnameVerifier() {
//        @Override
//        public boolean verify(String hostname, SSLSession session) {
//            //返回true表示接受任意域名服务器
//            return true;
//        }
//    };

    HostnameVerifier hv = new HostnameVerifier() {
        @Override
        public boolean verify(String hostname, SSLSession session) {
            //根据具体的业务需求实现域名匹配规则，只保留符合规则的域名访问，过滤掉可能存在风险的域名
            if (isSecureHost()) { //实现自定义规则
                return true;
            } else {
                HostnameVerifier hv = HttpsURLConnection.getDefaultHostnameVerifier();
                return hv.verify(hostname, session);
            }
        }
    };

    private boolean isSecureHost() {
        return false;
    }

}
