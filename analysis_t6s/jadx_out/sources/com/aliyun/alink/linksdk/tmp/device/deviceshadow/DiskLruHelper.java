package com.aliyun.alink.linksdk.tmp.device.deviceshadow;

import D0.c;
import android.text.TextUtils;
import androidx.media3.common.d;
import com.aliyun.alink.linksdk.tmp.TmpSdk;
import com.aliyun.alink.linksdk.tmp.disklrucache.DiskLruCache;
import com.aliyun.alink.linksdk.tmp.utils.DiskUtil;
import com.aliyun.alink.linksdk.tools.ALog;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class DiskLruHelper {
    public static final int DEFAULT_MAXSIZE = 33554432;
    public static final int DEFAULT_VALUECOUNT = 1;
    private static final String TAG = "[Tmp]DiskLruHelper";
    private String mCacheFile;
    private int mCacheSize;
    private DiskLruCache mDiskLruCache;
    private int mVersion;

    public DiskLruHelper(String str, int i3) {
        this(str, i3, 33554432);
    }

    public void clearCache() {
        ALog.d(TAG, "clearCache mDiskLruCache:" + this.mDiskLruCache);
        DiskLruCache diskLruCache = this.mDiskLruCache;
        if (diskLruCache == null) {
            return;
        }
        try {
            diskLruCache.delete();
        } catch (Exception e10) {
            d.w(e10, new StringBuilder("clearCache error:"), TAG);
        }
        createDiskLruCache();
    }

    public void createDiskLruCache() {
        try {
            if (TmpSdk.getContext() != null) {
                this.mDiskLruCache = DiskLruCache.open(DiskUtil.getDiskCacheDirWithAppend(TmpSdk.getContext(), this.mCacheFile), this.mVersion, 1, this.mCacheSize);
            }
        } catch (Exception e10) {
            d.w(e10, new StringBuilder("DiskLruCache.open error:"), TAG);
        }
    }

    public void deleteValue(String str) {
        DiskLruCache diskLruCache;
        StringBuilder sbS = c.s("deleteValue key:", str, " mDiskLruCache:");
        sbS.append(this.mDiskLruCache);
        ALog.d(TAG, sbS.toString());
        if (TextUtils.isEmpty(str) || (diskLruCache = this.mDiskLruCache) == null) {
            return;
        }
        try {
            diskLruCache.remove(str);
        } catch (Exception e10) {
            d.w(e10, new StringBuilder("deleteValue error:"), TAG);
        }
    }

    public String getString(String str) {
        String fully = null;
        if (TextUtils.isEmpty(str)) {
            StringBuilder sbS = c.s("getString key:", str, " mDiskLruCache:");
            sbS.append(this.mDiskLruCache);
            sbS.append(" result:null");
            ALog.d(TAG, sbS.toString());
            return null;
        }
        DiskLruCache diskLruCache = this.mDiskLruCache;
        if (diskLruCache == null) {
            StringBuilder sbS2 = c.s("getString key:", str, " mDiskLruCache:");
            sbS2.append(this.mDiskLruCache);
            sbS2.append(" result:null");
            ALog.d(TAG, sbS2.toString());
            return null;
        }
        try {
            DiskLruCache.Snapshot snapshot = diskLruCache.get(str);
            if (snapshot != null && snapshot.getInputStream(0) != null) {
                fully = DiskUtil.readFully(snapshot.getInputStream(0));
            }
        } catch (Exception e10) {
            d.w(e10, new StringBuilder("mDiskLruCache get error:"), TAG);
        }
        StringBuilder sbS3 = c.s("getString key:", str, " mDiskLruCache:");
        sbS3.append(this.mDiskLruCache);
        sbS3.append(" result:");
        sbS3.append(fully);
        ALog.d(TAG, sbS3.toString());
        return fully;
    }

    public boolean saveValue(String str, String str2) {
        DiskLruCache diskLruCache;
        StringBuilder sbO = d.o("saveValue key:", str, " data:", str2, " mDiskLruCache:");
        sbO.append(this.mDiskLruCache);
        ALog.d(TAG, sbO.toString());
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && (diskLruCache = this.mDiskLruCache) != null) {
            try {
                DiskLruCache.Editor editorEdit = diskLruCache.edit(str);
                editorEdit.set(0, str2);
                editorEdit.commit();
                return true;
            } catch (Exception e10) {
                d.w(e10, new StringBuilder("mDiskLruCache saveValue error: "), TAG);
            }
        }
        return false;
    }

    public DiskLruHelper(String str, int i3, int i10) {
        this.mCacheFile = str;
        this.mVersion = i3;
        this.mCacheSize = i10;
        createDiskLruCache();
    }
}
