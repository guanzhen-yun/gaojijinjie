package com.example.myutilsforandroid;

import com.facebook.stetho.Stetho;
import com.squareup.leakcanary.AndroidExcludedRefs;
import com.squareup.leakcanary.DisplayLeakService;
import com.squareup.leakcanary.ExcludedRefs;
import com.squareup.leakcanary.LeakCanary;
import com.squareup.leakcanary.RefWatcher;

public class MyDebugApplication extends MyApplication {
    @Override
    public void onCreate() {
        super.onCreate();

         Stetho.initializeWithDefaults(this);//和下面的等价
//        Stetho.initialize(Stetho.newInitializerBuilder(this).enableDumpapp(Stetho.defaultDumperPluginsProvider(this))
//                .enableWebKitInspector(Stetho.defaultInspectorModulesProvider(this))
//                .build());

//        Stetho.initialize(Stetho.newInitializerBuilder(this).enableDumpapp(new DumperPluginsProvider() {
//            @Override
//            public Iterable<DumperPlugin> get() {
//                return new Stetho.DefaultDumperPluginsBuilder(MyApplication.this)
//                        .provide(new HelloWorldDumperPlugin())
//                        .finish();
//            }
//        }).build());
    }

    protected RefWatcher installLeakCanary() {
//        RefWatcher refWatcher = LeakCanary.install(this);;//Build a customized RefWatcher
//        return refWatcher;
//        return LeakCanary.install(this, LeakUploadService.class, AndroidExcludedRefs.createAppDefaults().build());
        ExcludedRefs excludedRefs = AndroidExcludedRefs.createAppDefaults()
                .instanceField("com.example.myutilsforandroid.ExampleClass", "exampleField")
                .build();
        return LeakCanary.install(this, DisplayLeakService.class, excludedRefs);
    }
}
