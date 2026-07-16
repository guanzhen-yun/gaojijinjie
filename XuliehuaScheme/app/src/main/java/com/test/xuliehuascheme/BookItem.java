package com.test.xuliehuascheme;

import android.os.Parcel;
import android.os.Parcelable;

public class BookItem implements Parcelable {
    public String mName;
    public long mLastTime;
    public String mTitle;
    public String mPath;

    //接口内容的描述
    @Override
    public int describeContents() {
        return 0;
    }

    //序列化
    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.mName);
        dest.writeLong(this.mLastTime);
        dest.writeString(this.mTitle);
        dest.writeString(this.mPath);
    }

    public BookItem() {
    }

    protected BookItem(Parcel in) {
        this.mName = in.readString();
        this.mLastTime = in.readLong();
        this.mTitle = in.readString();
        this.mPath = in.readString();
    }

    public static final Parcelable.Creator<BookItem> CREATOR = new Parcelable.Creator<BookItem>() {
        //反序列化
        @Override
        public BookItem createFromParcel(Parcel source) {
            return new BookItem(source);
        }

        //提供给外部类反序列化这个数组使用
        @Override
        public BookItem[] newArray(int size) {
            return new BookItem[size];
        }
    };
}
