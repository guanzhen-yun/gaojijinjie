package com.example.facebookbuck;

import android.app.Application;

//public class PodcastApp extends Application {
//}

public class PodcastApp extends DefaultApplicationLike {
    private final Application appContext;

    public PodcastApp(Application appContext) {
        this.appContext = appContext;
    }
}
