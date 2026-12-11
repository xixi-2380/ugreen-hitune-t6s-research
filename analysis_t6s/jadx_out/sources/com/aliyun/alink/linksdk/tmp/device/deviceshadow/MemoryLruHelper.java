package com.aliyun.alink.linksdk.tmp.device.deviceshadow;

import android.util.LruCache;
import androidx.media3.common.d;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class MemoryLruHelper {
    public static final int MAX_LRU_SIZE = 5242880;
    public static final String TAG = "[Tmp]MemoryLruHelper";
    protected LruCache<String, String> mMemoryLruCahce = new LruCache<>(MAX_LRU_SIZE);

    public void deleteValue(String str) {
        try {
            this.mMemoryLruCahce.remove(str);
        } catch (Exception e10) {
            d.w(e10, new StringBuilder("deleteValue error:"), TAG);
        }
    }

    public String getString(String str) {
        try {
            return this.mMemoryLruCahce.get(str);
        } catch (Exception e10) {
            d.w(e10, new StringBuilder("mDiskLruCache get error:"), TAG);
            return null;
        }
    }

    public boolean saveValue(String str, String str2) {
        try {
            this.mMemoryLruCahce.put(str, str2);
            return true;
        } catch (Exception e10) {
            d.w(e10, new StringBuilder("mDiskLruCache saveValue error: "), TAG);
            return false;
        }
    }
}
