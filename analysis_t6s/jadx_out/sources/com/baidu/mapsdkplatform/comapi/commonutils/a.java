package com.baidu.mapsdkplatform.comapi.commonutils;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.util.Log;
import com.quick.qt.analytics.pro.az;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final boolean f18082a = true;

    public static Bitmap a(String str, Context context) {
        try {
            InputStream inputStreamOpen = context.getAssets().open(str);
            if (inputStreamOpen != null) {
                return BitmapFactory.decodeStream(inputStreamOpen);
            }
            return null;
        } catch (Exception unused) {
            return BitmapFactory.decodeFile(a(D0.c.k("assets/", str), str, context));
        }
    }

    private static String a(String str, String str2, Context context) throws Throwable {
        String packageCodePath;
        File file;
        File file2;
        StringBuilder sb2 = new StringBuilder(context.getFilesDir().getAbsolutePath());
        if (f18082a) {
            packageCodePath = context.getPackageCodePath();
        } else {
            packageCodePath = "";
        }
        ZipFile zipFile = null;
        try {
            try {
                try {
                    ZipFile zipFile2 = new ZipFile(packageCodePath);
                    try {
                        int iLastIndexOf = str2.lastIndexOf("/");
                        if (iLastIndexOf > 0) {
                            file = new File(context.getFilesDir().getAbsolutePath());
                            String strSubstring = str2.substring(0, iLastIndexOf);
                            file2 = new File(file.getAbsolutePath() + "/" + strSubstring, str2.substring(iLastIndexOf + 1, str2.length()));
                        } else {
                            file = new File(context.getFilesDir(), "assets");
                            file2 = new File(file.getAbsolutePath(), str2);
                        }
                        file.mkdirs();
                        ZipEntry entry = zipFile2.getEntry(str);
                        if (entry == null) {
                            try {
                                zipFile2.close();
                            } catch (IOException unused) {
                            }
                            return null;
                        }
                        a(zipFile2.getInputStream(entry), new FileOutputStream(file2));
                        sb2.append("/");
                        sb2.append(str);
                        zipFile2.close();
                    } catch (Exception e10) {
                        e = e10;
                        zipFile = zipFile2;
                        Log.e(az.av, "copyAssetsError", e);
                        if (zipFile != null) {
                            zipFile.close();
                        }
                        return sb2.toString();
                    } catch (Throwable th) {
                        th = th;
                        zipFile = zipFile2;
                        if (zipFile != null) {
                            try {
                                zipFile.close();
                            } catch (IOException unused2) {
                            }
                        }
                        throw th;
                    }
                } catch (IOException unused3) {
                }
            } catch (Exception e11) {
                e = e11;
            }
            return sb2.toString();
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private static void a(InputStream inputStream, FileOutputStream fileOutputStream) throws IOException {
        byte[] bArr = new byte[4096];
        while (true) {
            try {
                int i3 = inputStream.read(bArr);
                if (i3 == -1) {
                    break;
                } else {
                    fileOutputStream.write(bArr, 0, i3);
                }
            } catch (Throwable th) {
                try {
                    inputStream.close();
                } catch (IOException unused) {
                }
                try {
                    fileOutputStream.close();
                    throw th;
                } catch (IOException unused2) {
                    throw th;
                }
            }
        }
        fileOutputStream.flush();
        try {
            inputStream.close();
        } catch (IOException unused3) {
        }
        try {
            fileOutputStream.close();
        } catch (IOException unused4) {
        }
    }
}
