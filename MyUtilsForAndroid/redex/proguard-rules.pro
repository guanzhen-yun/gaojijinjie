-keep class ** { *; }

-optimizations !code/simplification/arithmetic,!field/*,!class/merging/*

-keep class android.support.v4.graphics.drawable.WrappedDrawable { *; }  
-keepclassmembers class android.support.v4.graphics.drawable.WrappedDrawable {  
    public android.graphics.drawable.Drawable getWrappedDrawable();  
}
