package com.ReactNativeBlobUtil;

import android.content.ContentUris;
import android.database.Cursor;
import android.net.Uri;
import android.provider.DocumentsContract;
import android.provider.MediaStore;
import android.util.Base64;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import com.luck.picture.lib.config.PictureMimeType;
import io.netty.handler.codec.http.HttpHeaders;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.Locale;
import org.apache.commons.codec.CharEncoding;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class v {
    public static void a(String str) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putString("event", "warn");
        writableMapCreateMap.putString("detail", str);
        ((DeviceEventManagerModule.RCTDeviceEventEmitter) n.f14523b.getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class)).emit("ReactNativeBlobUtilMessage", writableMapCreateMap);
    }

    public static String b(String str) {
        String string;
        Uri uri = null;
        if (str != null) {
            if (str.matches("\\w+\\:.*")) {
                if (str.startsWith("file://")) {
                    return str.replace("file://", "");
                }
                Uri uri2 = Uri.parse(str);
                if (!str.startsWith("bundle-assets://")) {
                    ReactApplicationContext reactApplicationContext = n.f14523b;
                    if (DocumentsContract.isDocumentUri(reactApplicationContext, uri2)) {
                        if ("com.android.externalstorage.documents".equals(uri2.getAuthority())) {
                            String[] strArrSplit = DocumentsContract.getDocumentId(uri2).split(":");
                            if ("primary".equalsIgnoreCase(strArrSplit[0])) {
                                File externalFilesDir = reactApplicationContext.getExternalFilesDir(null);
                                if (externalFilesDir == null) {
                                    return "";
                                }
                                return externalFilesDir + "/" + strArrSplit[1];
                            }
                        } else if ("com.android.providers.downloads.documents".equals(uri2.getAuthority())) {
                            try {
                                String documentId = DocumentsContract.getDocumentId(uri2);
                                if (documentId == null || !documentId.startsWith("raw:/")) {
                                    return com.bumptech.glide.c.s(reactApplicationContext, ContentUris.withAppendedId(Uri.parse("content://downloads/public_downloads"), ((documentId == null || !documentId.startsWith("msf:")) ? Long.valueOf(documentId) : Long.valueOf(documentId.split(":")[1])).longValue()), null, null);
                                }
                                return Uri.parse(documentId).getPath();
                            } catch (Exception unused) {
                            }
                        } else {
                            if ("com.android.providers.media.documents".equals(uri2.getAuthority())) {
                                String[] strArrSplit2 = DocumentsContract.getDocumentId(uri2).split(":");
                                String str2 = strArrSplit2[0];
                                if (PictureMimeType.MIME_TYPE_PREFIX_IMAGE.equals(str2)) {
                                    uri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
                                } else if (PictureMimeType.MIME_TYPE_PREFIX_VIDEO.equals(str2)) {
                                    uri = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
                                } else if ("audio".equals(str2)) {
                                    uri = MediaStore.Audio.Media.EXTERNAL_CONTENT_URI;
                                }
                                return com.bumptech.glide.c.s(reactApplicationContext, uri, "_id=?", new String[]{strArrSplit2[1]});
                            }
                            if ("content".equalsIgnoreCase(uri2.getScheme())) {
                                return "com.google.android.apps.photos.content".equals(uri2.getAuthority()) ? uri2.getLastPathSegment() : com.bumptech.glide.c.s(reactApplicationContext, uri2, null, null);
                            }
                            try {
                                InputStream inputStreamOpenInputStream = reactApplicationContext.getContentResolver().openInputStream(uri2);
                                if (inputStreamOpenInputStream != null) {
                                    Cursor cursorQuery = reactApplicationContext.getContentResolver().query(uri2, null, null, null, null);
                                    cursorQuery.moveToFirst();
                                    int columnIndex = cursorQuery.getColumnIndex("_display_name");
                                    if (columnIndex >= 0) {
                                        string = cursorQuery.getString(columnIndex);
                                        cursorQuery.close();
                                    } else {
                                        string = null;
                                    }
                                    if (string != null) {
                                        File file = new File(reactApplicationContext.getCacheDir(), string);
                                        FileOutputStream fileOutputStream = new FileOutputStream(file);
                                        byte[] bArr = new byte[1024];
                                        while (inputStreamOpenInputStream.read(bArr) > 0) {
                                            fileOutputStream.write(bArr);
                                        }
                                        fileOutputStream.close();
                                        inputStreamOpenInputStream.close();
                                        return file.getAbsolutePath();
                                    }
                                }
                            } catch (Exception e10) {
                                a(e10.toString());
                            }
                        }
                    } else {
                        if ("content".equalsIgnoreCase(uri2.getScheme())) {
                            return "com.google.android.apps.photos.content".equals(uri2.getAuthority()) ? uri2.getLastPathSegment() : com.bumptech.glide.c.s(reactApplicationContext, uri2, null, null);
                        }
                        if ("file".equalsIgnoreCase(uri2.getScheme())) {
                            return uri2.getPath();
                        }
                    }
                }
            }
            return str;
        }
        return null;
    }

    public static byte[] c(String str, String str2) {
        if (str2.equalsIgnoreCase("ascii")) {
            return str.getBytes(Charset.forName(CharEncoding.US_ASCII));
        }
        if (str2.toLowerCase(Locale.ROOT).contains(HttpHeaders.Values.BASE64)) {
            return Base64.decode(str, 2);
        }
        return str2.equalsIgnoreCase("utf8") ? str.getBytes(Charset.forName("UTF-8")) : str.getBytes(Charset.forName(CharEncoding.US_ASCII));
    }
}
