package com.test.buildermodel;

import android.app.AlertDialog;
import android.content.Context;

public class AlertDialogTest {

    public void showDialog(Context context) {
        AlertDialog alertDialog = new AlertDialog.Builder(context).
                setTitle("对话框的标题").
                setMessage("对话框的内容").
                setIcon(R.drawable.ic_launcher_background).
                create();
        alertDialog.show();
    }
}
