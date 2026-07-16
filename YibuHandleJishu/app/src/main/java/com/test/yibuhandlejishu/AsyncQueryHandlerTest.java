package com.test.yibuhandlejishu;

import android.content.AsyncQueryHandler;
import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;

public class AsyncQueryHandlerTest {

    MyAsyncQueryHandler myAsyncQueryHandler;

    public void create(Context context) {
        ContentResolver contentResolver = context.getContentResolver();
        myAsyncQueryHandler = new MyAsyncQueryHandler(contentResolver);
    }

    class MyAsyncQueryHandler extends AsyncQueryHandler {

        public MyAsyncQueryHandler(ContentResolver cr) {
            super(cr);
        }

        @Override
        protected void onDeleteComplete(int token, Object cookie, int result) {
        }

        @Override
        protected void onUpdateComplete(int token, Object cookie, int result) {

        }

        @Override
        protected void onInsertComplete(int token, Object cookie, Uri uri) {

        }

        @Override
        protected void onQueryComplete(int token, Object cookie, Cursor cursor) {

        }
    }
}
