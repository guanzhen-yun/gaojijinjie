package com.example.myutilsforandroid;

import java.io.IOException;

public interface Callback {
    void onResponse(HttpResponse response);

    void onFailure(IOException e);
}
