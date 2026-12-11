package com.baidu.platform.comapi.b;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.AssetManager;
import android.os.Build;
import android.text.TextUtils;
import com.baidu.mapapi.OpenLogUtil;
import com.baidu.platform.comapi.util.SysOSUtil;
import com.baidu.platform.comapi.util.i;
import com.iflytek.sparkchain.utils.DataUtil;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f18608a = new c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SharedPreferences f18609b = com.baidu.platform.comapi.b.d().getSharedPreferences("engine_resource_sp", 0);

    private c() {
    }

    private boolean b(File file, byte[] bArr) throws Throwable {
        if (file != null && bArr != null) {
            FileOutputStream fileOutputStream = null;
            try {
                if (file.exists()) {
                    file.delete();
                }
                file.createNewFile();
                FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                try {
                    fileOutputStream2.write(bArr);
                    a.a(fileOutputStream2);
                    return true;
                } catch (Exception unused) {
                    fileOutputStream = fileOutputStream2;
                    a.a(fileOutputStream);
                    return false;
                } catch (Throwable th) {
                    th = th;
                    fileOutputStream = fileOutputStream2;
                    a.a(fileOutputStream);
                    throw th;
                }
            } catch (Exception unused2) {
            } catch (Throwable th2) {
                th = th2;
            }
        }
        return false;
    }

    public synchronized void a(b bVar) {
        File file;
        boolean zA;
        try {
            Context contextD = com.baidu.platform.comapi.b.d();
            byte[] bArrA = null;
            boolean zB = false;
            boolean zA2 = true;
            try {
                String strA = a();
                file = new File(strA, "/ver.dat");
                try {
                    bArrA = bVar.a();
                    zA = a(file, bArrA);
                    if (zA) {
                        try {
                            AssetManager assets = contextD.getAssets();
                            String[] strArrB = bVar.b();
                            byte[] bArr = new byte[DataUtil.SIZE_64K];
                            for (String str : strArrB) {
                                zA2 = a(assets, bArr, str, strA + "/" + str);
                            }
                        } catch (RuntimeException | Exception unused) {
                            zA2 = zA;
                            zA = zA2;
                        }
                    }
                    a(strA);
                    zB = zA2;
                } catch (RuntimeException | Exception unused2) {
                }
            } catch (RuntimeException | Exception unused3) {
                file = null;
            }
            if (zA && zB) {
                zB = b(file, bArrA);
            }
            if (OpenLogUtil.isMapLogEnable()) {
                com.baidu.mapsdkplatform.comapi.commonutils.b.a().a("initEngineRes firstInit = " + zA + "; isInitSucceed = " + zB);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private String a() {
        String outputDirPath = SysOSUtil.getInstance().getOutputDirPath();
        File file = new File(outputDirPath);
        if (!file.exists()) {
            file.mkdirs();
        }
        return outputDirPath;
    }

    private boolean a(File file, byte[] bArr) throws Throwable {
        if (file != null && file.exists() && bArr != null) {
            FileInputStream fileInputStream = null;
            try {
                FileInputStream fileInputStream2 = new FileInputStream(file);
                try {
                    byte[] bArr2 = new byte[fileInputStream2.available()];
                    fileInputStream2.read(bArr2);
                    if (Arrays.equals(bArr2, bArr)) {
                        a.a(fileInputStream2);
                        return false;
                    }
                    a.a(fileInputStream2);
                } catch (IOException unused) {
                    fileInputStream = fileInputStream2;
                    a.a(fileInputStream);
                } catch (Throwable th) {
                    th = th;
                    fileInputStream = fileInputStream2;
                    a.a(fileInputStream);
                    throw th;
                }
            } catch (IOException unused2) {
            } catch (Throwable th2) {
                th = th2;
            }
        }
        return true;
    }

    private boolean a(AssetManager assetManager, byte[] bArr, String str, String str2) {
        InputStream inputStreamOpen = null;
        try {
            if (!TextUtils.isEmpty(str) && str.endsWith(".dir")) {
                String strSubstring = str.substring(0, str.indexOf(".dir"));
                String strSubstring2 = str2.substring(0, str2.indexOf(".dir"));
                String[] list = assetManager.list(strSubstring);
                if (list != null && list.length > 0) {
                    File file = new File(strSubstring2);
                    if (file.exists()) {
                        file.delete();
                    }
                    file.mkdirs();
                    for (String str3 : list) {
                        if (!TextUtils.isEmpty(str3)) {
                            a(assetManager, bArr, strSubstring + "/" + str3, strSubstring2 + "/" + str3);
                        }
                    }
                }
            } else {
                inputStreamOpen = assetManager.open(str);
                File file2 = new File(str2);
                File parentFile = file2.getParentFile();
                if (parentFile != null && !parentFile.isDirectory()) {
                    parentFile.mkdirs();
                }
                if (file2.exists()) {
                    file2.delete();
                }
                file2.createNewFile();
                a.a(inputStreamOpen, new FileOutputStream(file2), bArr);
            }
            return true;
        } catch (Exception unused) {
            return false;
        } finally {
            a.a(null);
        }
    }

    private void a(String str) {
        if (this.f18609b == null) {
            return;
        }
        File file = new File(str, "shader/");
        String strA = i.a(Build.FINGERPRINT);
        if (!file.exists()) {
            this.f18609b.edit().putString("fingerprint", strA).commit();
            return;
        }
        String string = this.f18609b.getString("fingerprint", "");
        if (TextUtils.isEmpty(string) || !(string.equals(strA) || i.a(string).equals(strA))) {
            a(file);
            if (file.exists()) {
                return;
            }
            this.f18609b.edit().putString("fingerprint", strA).commit();
        }
    }

    private static void a(File file) {
        if (file == null) {
            return;
        }
        if (!file.isFile() && (!file.exists() || file.list() == null || file.list().length != 0)) {
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles != null) {
                for (int i3 = 0; i3 < fileArrListFiles.length; i3++) {
                    a(fileArrListFiles[i3]);
                    fileArrListFiles[i3].delete();
                }
            }
            if (file.exists()) {
                file.delete();
                return;
            }
            return;
        }
        file.delete();
    }
}
