package com.example.a64kbsolve;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;

import androidx.annotation.NonNull;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.EOFException;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.nio.ByteBuffer;

public class MyPushTest {
    private static final String TAG = "MyPushTest";
    private static Socket mSocket;
    private static boolean mIsRunning;
    private static boolean mIsKeepAlive;
    private static final long TCP_HEARTBEAT_INTERVAL = 100;
    private static Socket getInstance() {
        return mSocket;
    }

    //长连接的建立
    static class TCPConnectThread extends Thread {

        private static final int SOCKET_CONNECT_TIMEOUT = 100;
        private static final int TCP_PORT = 8080;
        private static final String TCP_URL = "127.0.0.1";

        @Override
        public void run() {
            super.run();
            mSocket = new Socket();
            try {
                mSocket.connect(new InetSocketAddress(TCP_URL, TCP_PORT), SOCKET_CONNECT_TIMEOUT);
                mSocket.setKeepAlive(true);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }

    //数据的发送
    static class TCPSendThread extends Thread {
        byte[] mContent;
        public TCPSendThread(Handler mHandler) {

        }

        @Override
        public void run() {
            super.run();
            Socket socket = MyPushTest.getInstance();
            String content = "";


            DataOutputStream out = null;
            try {
                out = new DataOutputStream(socket.getOutputStream());
                short len = (short) content.length();
                byte b1 = (byte) (0xff & len);
                byte b2 = (byte) (0xff & (len >> 8));
                out.writeByte(b1);
                out.writeByte(b2);
                out.write(mContent);
                out.flush();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }

        public void setContent(byte[] array) {
            mContent = array;
        }
    }

    //数据的接收
    static class TCPReceiveThread extends Thread {


        @Override
        public void run() {
            super.run();
            Socket socket = MyPushTest.getInstance();

            DataInputStream in;
            try {
                in = new DataInputStream(socket.getInputStream());
            } catch (IOException e) {
                Log.e(TAG, "IOException:" + e.getMessage());
                return;
            }

            try {
                byte b1= in.readByte();
                byte b2 = in.readByte();

                short size = 0;
                size = (short) (size | (b2 << 8 & 0xff00));
                size = (short) (size | (b1 & 0xff));

                byte type = in.readByte();

                byte[] buf = new byte[size - 1];
                in.readFully(buf, 0, size - 1);

                if (mHandler != null) {
                    Message msg = mHandler.obtainMessage(10 + type, buf);
                    msg.sendToTarget();
                }
            } catch (EOFException e) {
                mIsRunning = false;
                Log.e(TAG, "EOFException:" + e.getMessage());
            } catch (IOException e) {
                mIsRunning = false;
                Log.e(TAG, "IOException:" + e.getMessage());
            }
        }
    }

    //心跳包的实现
    static class TCPHeartBeatThread extends Thread {




        @Override
        public void run() {
            super.run();
            Socket socket = MyPushTest.getInstance();

            DataInputStream in;
            try {
                in = new DataInputStream(socket.getInputStream());
            } catch (IOException e) {
                Log.e(TAG, "IOException:" + e.getMessage());
                return;
            }

            try {
                byte type = in.readByte();

                while (mIsKeepAlive) {
                    Thread.sleep(TCP_HEARTBEAT_INTERVAL);

                    ByteBuffer buf = ByteBuffer.allocate(1+11);
                    buf.put(type);
//                    buf.put(LBSService.mLocationBytes);
                    buf.flip();

                    TCPSendThread sendTCP = new TCPSendThread(mHandler);
                    sendTCP.setContent(buf.array());
                    sendTCP.start();
                }
            } catch (Exception e) {
                Log.e(TAG, "Exception:" + e.getMessage());
            }

        }
    }


    private static Handler mHandler = new Handler(Looper.getMainLooper()) {
        @Override
        public void handleMessage(@NonNull Message msg) {
            super.handleMessage(msg);
        }
    };
}
