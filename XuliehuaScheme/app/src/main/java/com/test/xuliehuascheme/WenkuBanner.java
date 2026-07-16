package com.test.xuliehuascheme;

import java.io.Serializable;
import java.util.ArrayList;

public class WenkuBanner implements Serializable {
    private static final long serialVersionUID = 7941380834456774694L;

    public int mAccessTime;//本次访问时间

    public ArrayList<Image> mContentList;//轮播图片数据

    public class Image implements Serializable {
        private static final long serialVersionUID = 3589969395582968126L;

        public int mType;//类型标识: 1-文档列表  2-文档

        public String mIconUrl;//图标URL

        public String mValue;//id

    }

    public WenkuBanner() {
        mAccessTime = 0;
        mContentList = new ArrayList<>();
    }

}
