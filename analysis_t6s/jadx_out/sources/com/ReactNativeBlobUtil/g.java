package com.ReactNativeBlobUtil;

import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.Environment;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.WritableMap;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class g {
    public static void a(File file) throws IOException {
        if (file.isDirectory()) {
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles == null) {
                throw new NullPointerException("Received null trying to list files of directory '" + file + "'");
            }
            for (File file2 : fileArrListFiles) {
                a(file2);
            }
        }
        if (file.delete()) {
            return;
        }
        throw new IOException("Failed to delete '" + file + "'");
    }

    public static String b(ReactApplicationContext reactApplicationContext, String str) {
        File externalFilesDir = reactApplicationContext.getExternalFilesDir(str);
        return externalFilesDir != null ? externalFilesDir.getAbsolutePath() : "";
    }

    public static HashMap c() {
        HashMap map = new HashMap();
        map.put("LegacyDCIMDir", Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM).getAbsolutePath());
        map.put("LegacyPictureDir", Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES).getAbsolutePath());
        map.put("LegacyMusicDir", Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_MUSIC).getAbsolutePath());
        map.put("LegacyDownloadDir", Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS).getAbsolutePath());
        map.put("LegacyMovieDir", Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_MOVIES).getAbsolutePath());
        map.put("LegacyRingtoneDir", Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_RINGTONES).getAbsolutePath());
        if (Environment.getExternalStorageState().equals("mounted")) {
            map.put("LegacySDCardDir", Environment.getExternalStorageDirectory().getAbsolutePath());
            return map;
        }
        map.put("LegacySDCardDir", "");
        return map;
    }

    public static HashMap d(ReactApplicationContext reactApplicationContext) {
        HashMap map = new HashMap();
        File filesDir = reactApplicationContext.getFilesDir();
        map.put("DocumentDir", filesDir != null ? filesDir.getAbsolutePath() : "");
        File cacheDir = reactApplicationContext.getCacheDir();
        map.put("CacheDir", cacheDir != null ? cacheDir.getAbsolutePath() : "");
        map.put("DCIMDir", b(reactApplicationContext, Environment.DIRECTORY_DCIM));
        map.put("PictureDir", b(reactApplicationContext, Environment.DIRECTORY_PICTURES));
        map.put("MusicDir", b(reactApplicationContext, Environment.DIRECTORY_MUSIC));
        map.put("DownloadDir", b(reactApplicationContext, Environment.DIRECTORY_DOWNLOADS));
        map.put("MovieDir", b(reactApplicationContext, Environment.DIRECTORY_MOVIES));
        map.put("RingtoneDir", b(reactApplicationContext, Environment.DIRECTORY_RINGTONES));
        if (Environment.getExternalStorageState().equals("mounted")) {
            map.put("SDCardDir", b(reactApplicationContext, null));
            File externalFilesDir = reactApplicationContext.getExternalFilesDir(null);
            if (externalFilesDir == null || externalFilesDir.getParentFile() == null) {
                map.put("SDCardApplicationDir", "");
            } else {
                map.put("SDCardApplicationDir", externalFilesDir.getParentFile().getAbsolutePath());
            }
        } else {
            map.put("SDCardDir", "");
            map.put("SDCardApplicationDir", "");
        }
        map.put("MainBundleDir", reactApplicationContext.getApplicationInfo().dataDir);
        map.put("LibraryDir", "");
        map.put("ApplicationSupportDir", "");
        return map;
    }

    public static String e(String str) {
        return n.f14523b.getFilesDir() + "/ReactNativeBlobUtilTmp_" + str;
    }

    public static InputStream f(String str) {
        if (str.startsWith("bundle-assets://")) {
            return n.f14523b.getAssets().open(str.replace("bundle-assets://", ""));
        }
        return str.startsWith("content://") ? n.f14523b.getContentResolver().openInputStream(Uri.parse(str)) : new FileInputStream(new File(v.b(str)));
    }

    public static WritableMap g(String str) {
        try {
            String strB = v.b(str);
            WritableMap writableMapCreateMap = Arguments.createMap();
            if (strB != null && strB.startsWith("bundle-assets://")) {
                String strReplace = strB.replace("bundle-assets://", "");
                AssetFileDescriptor assetFileDescriptorOpenFd = n.f14523b.getAssets().openFd(strReplace);
                writableMapCreateMap.putString("filename", strReplace);
                writableMapCreateMap.putString("path", strB);
                writableMapCreateMap.putString("type", "asset");
                writableMapCreateMap.putString(MapBundleKey.OfflineMapKey.OFFLINE_TOTAL_SIZE, String.valueOf(assetFileDescriptorOpenFd.getLength()));
                writableMapCreateMap.putInt("lastModified", 0);
                return writableMapCreateMap;
            }
            File file = new File(strB);
            if (!file.exists()) {
                return null;
            }
            writableMapCreateMap.putString("filename", file.getName());
            writableMapCreateMap.putString("path", file.getPath());
            writableMapCreateMap.putString("type", file.isDirectory() ? "directory" : "file");
            writableMapCreateMap.putString(MapBundleKey.OfflineMapKey.OFFLINE_TOTAL_SIZE, String.valueOf(file.length()));
            writableMapCreateMap.putString("lastModified", String.valueOf(file.lastModified()));
            return writableMapCreateMap;
        } catch (Exception unused) {
            return null;
        }
    }
}
