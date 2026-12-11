package com.aliyun.alink.linksdk.tmp.utils;

import android.content.Context;
import com.aliyun.alink.linksdk.tools.ALog;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class ResHelper {
    protected static final String TAG = "[Tmp]ResHelper";

    /* JADX WARN: Code duplicated, block: B:48:0x006e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v8 */
    public static String getDataFileData(Context context, String str) throws Throwable {
        FileInputStream fileInputStream;
        Object obj;
        ?? r3 = 0;
        str = null;
        str = null;
        String str2 = null;
        if (context == null) {
            ALog.d(TAG, "getDataFileData context empty");
            return null;
        }
        File externalCacheDir = context.getExternalCacheDir();
        if (externalCacheDir == null) {
            ALog.d(TAG, "getDataFileData cacheDir empty");
            return null;
        }
        ALog.d(TAG, "getDataFileData cacheDir:" + externalCacheDir.getAbsolutePath());
        ?? absolutePath = externalCacheDir.getAbsolutePath();
        try {
            try {
                fileInputStream = new FileInputStream(new File((String) absolutePath, str));
                try {
                    int iAvailable = fileInputStream.available();
                    byte[] bArr = new byte[iAvailable];
                    fileInputStream.read(bArr, 0, iAvailable);
                    String str3 = new String(bArr, 0, iAvailable, "UTF-8");
                    try {
                        fileInputStream.close();
                        obj = fileInputStream;
                    } catch (Exception e10) {
                        e10.printStackTrace();
                        obj = e10;
                    }
                    str2 = str3;
                    absolutePath = obj;
                } catch (Exception e11) {
                    e = e11;
                    e.printStackTrace();
                    absolutePath = fileInputStream;
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                            absolutePath = fileInputStream;
                        } catch (Exception e12) {
                            e12.printStackTrace();
                            absolutePath = e12;
                        }
                    }
                }
            } catch (Throwable th) {
                th = th;
                r3 = absolutePath;
                if (r3 != 0) {
                    try {
                        r3.close();
                    } catch (Exception e13) {
                        e13.printStackTrace();
                    }
                }
                throw th;
            }
        } catch (Exception e14) {
            e = e14;
            fileInputStream = null;
        } catch (Throwable th2) {
            th = th2;
            if (r3 != 0) {
                r3.close();
            }
            throw th;
        }
        return str2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6, types: [byte[]] */
    /* JADX WARN: Type inference failed for: r0v7 */
    public static byte[] getFileByte(File file) throws Throwable {
        byte[] bArr;
        ?? r3 = 0;
        byte[] bArr2 = null;
        FileInputStream fileInputStream = null;
        try {
            try {
                FileInputStream fileInputStream2 = new FileInputStream(file);
                try {
                    int iAvailable = fileInputStream2.available();
                    bArr2 = new byte[iAvailable];
                    fileInputStream2.read(bArr2, 0, iAvailable);
                    try {
                        fileInputStream2.close();
                        r3 = bArr2;
                    } catch (Exception e10) {
                        e10.printStackTrace();
                        r3 = bArr2;
                    }
                } catch (Exception e11) {
                    e = e11;
                    bArr = bArr2;
                    fileInputStream = fileInputStream2;
                    e.printStackTrace();
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                        } catch (Exception e12) {
                            e12.printStackTrace();
                        }
                    }
                    r3 = bArr;
                } catch (Throwable th) {
                    th = th;
                    r3 = fileInputStream2;
                    if (r3 != 0) {
                        try {
                            r3.close();
                        } catch (Exception e13) {
                            e13.printStackTrace();
                        }
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e14) {
            e = e14;
            bArr = null;
        }
        return r3;
    }

    public static String getFileStr(File file) {
        try {
            return new String(getFileByte(file), "UTF-8");
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }

    public static String getRawDeviceModel(Context context, int i3) {
        String str;
        InputStream inputStreamOpenRawResource = null;
        try {
            try {
                inputStreamOpenRawResource = context.getResources().openRawResource(i3);
                int iAvailable = inputStreamOpenRawResource.available();
                byte[] bArr = new byte[iAvailable];
                inputStreamOpenRawResource.read(bArr);
                str = new String(bArr, 0, iAvailable, "UTF-8");
                try {
                    inputStreamOpenRawResource.close();
                } catch (Exception e10) {
                    e10.printStackTrace();
                }
            } catch (Throwable th) {
                if (inputStreamOpenRawResource != null) {
                    try {
                        inputStreamOpenRawResource.close();
                    } catch (Exception e11) {
                        e11.printStackTrace();
                    }
                }
                throw th;
            }
        } catch (Exception e12) {
            e12.printStackTrace();
            if (inputStreamOpenRawResource != null) {
                try {
                    inputStreamOpenRawResource.close();
                } catch (Exception e13) {
                    e13.printStackTrace();
                }
            }
            str = "";
        }
        return str;
    }
}
