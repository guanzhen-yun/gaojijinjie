package com.test.xuliehuascheme;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.StreamCorruptedException;

public class Utils {

    public static final String TAG = "Utils";
    private static final int TYPE_BANNER = 0;
    private static final int TYPE_RECOMDDOCS = 1;
    private static final int TYPE_CLASSIFICATION = 2;

    //序列化
    private static void writeCache(int type, Object obj) {

        if (!SDCardUtils.isSDCardWritable()) {
            LogUtil.d(TAG, "SDCard not writable");
        }

        File file = null;
        FileOutputStream fos = null;
        ObjectOutputStream oos = null;

        try {
            switch (type) {
                case TYPE_BANNER:
                    if (SDCardUtils.createBannerFolder()) {
                        file = new File(ReaderSettings.DEFAULT_RECOMMEND_BANNER_CACHE_FOLDER + "/banner");
                    }
                    break;
                case TYPE_RECOMDDOCS:
                    break;
                case TYPE_CLASSIFICATION:
                    break;
                default:
                    break;
            }
            
            if (file != null) {
                fos = new FileOutputStream(file);
                oos = new ObjectOutputStream(fos);
                if (oos != null) {
                    oos.writeObject(obj);
                    oos.flush();
                }
            }
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            try {
                if (oos != null) {
                    oos.close();
                }
                if (fos != null) {
                    fos.close();
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    //反序列化
    private static Object readCache(int type) {

        File file = null;
        FileInputStream fis = null;
        ObjectInputStream ois = null;
        Object obj = null;

        try {
            switch (type) {
                case TYPE_BANNER:
                    WenkuBanner banner = new WenkuBanner();
                    if (!SDCardUtils.isSDCardAvailable()) {
                        return banner;
                    }

                    file = new File(ReaderSettings.DEFAULT_RECOMMEND_BANNER_CACHE_FOLDER + "/" + "banner");
                    if (!file.exists()) {
                        return banner;
                    }
                    obj = banner;
                    break;
                case TYPE_RECOMDDOCS:
                    break;
                case TYPE_CLASSIFICATION:
                    break;
                default:
                    break;
            }

            fis = new FileInputStream(file);
            ois = new ObjectInputStream(fis);
            if (ois != null) {
                obj = ois.readObject();
            }
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (StreamCorruptedException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (ois != null) {
                    ois.close();
                }
                if (fis != null) {
                    fis.close();
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        return obj;
    }
}
