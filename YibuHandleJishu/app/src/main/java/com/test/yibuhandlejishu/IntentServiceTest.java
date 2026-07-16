package com.test.yibuhandlejishu;

import android.app.IntentService;
import android.content.Intent;

import androidx.annotation.Nullable;

public class IntentServiceTest {

    class SimpleIntentService extends IntentService {

        public SimpleIntentService(String name) {
            super(SimpleIntentService.class.getName());
            setIntentRedelivery(true);
        }

        @Override
        protected void onHandleIntent(@Nullable Intent intent) {
            //这个方法是在后台线程中调用的
        }
    }
}
