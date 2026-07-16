package com.test.yibuhandlejishu;

import android.os.AsyncTask;

//过期了
public class AsyncTaskTest {

    class MyAsyncTask extends AsyncTask<String, String, String> {

        @Override
        protected String doInBackground(String... strings) {
            return "";
        }

        @Override
        protected void onPreExecute() {
            super.onPreExecute();
        }
    }
}
