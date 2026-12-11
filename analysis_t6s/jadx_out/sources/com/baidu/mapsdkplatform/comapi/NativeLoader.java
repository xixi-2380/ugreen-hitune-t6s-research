package com.baidu.mapsdkplatform.comapi;

import android.annotation.TargetApi;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.util.Log;
import androidx.appcompat.widget.d1;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashSet;
import java.util.Set;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class NativeLoader {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f18002a = "NativeLoader";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Context f18003b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static NativeLoader f18005e;
    private static final Set<String> c = new HashSet();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Set<String> f18004d = new HashSet();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static a f18006f = a.ARMEABI;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static boolean f18007g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static String f18008h = null;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public enum a {
        ARMEABI("armeabi"),
        ARMV7("armeabi-v7a"),
        ARM64("arm64-v8a"),
        X86("x86"),
        X86_64("x86_64");


        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private String f18014f;

        a(String str) {
            this.f18014f = str;
        }

        public String a() {
            return this.f18014f;
        }
    }

    private NativeLoader() {
    }

    public static void a(boolean z10, String str) {
        f18007g = z10;
        f18008h = str;
    }

    private boolean b(String str, String str2) {
        a aVar = a.ARMEABI;
        if (a(str2, aVar)) {
            return f(str2, str);
        }
        Log.e(f18002a, androidx.media3.common.d.k(new StringBuilder("found lib "), aVar.a(), "/", str, ".so error"));
        return false;
    }

    private boolean c(String str, String str2) {
        return !a(str2, a.ARM64) ? a(str, str2) : f(str2, str);
    }

    private boolean d(String str, String str2) {
        return !a(str2, a.X86) ? a(str, str2) : f(str2, str);
    }

    private boolean e(String str, String str2) {
        return !a(str2, a.X86_64) ? d(str, str2) : f(str2, str);
    }

    private boolean f(String str, String str2) {
        try {
            System.loadLibrary(new File(b(), str).getAbsolutePath());
            Set<String> set = c;
            synchronized (set) {
                set.add(str2);
            }
            g(str, str2);
            return true;
        } catch (Throwable th) {
            Set<String> set2 = f18004d;
            synchronized (set2) {
                set2.add(str2);
                a(th);
                return false;
            }
        }
    }

    private void g(String str, String str2) {
        if (str == null || str.isEmpty() || !str.contains("libBaiduMapSDK_")) {
            return;
        }
        try {
            String[] strArrSplit = str.split("_v");
            if (strArrSplit.length <= 1) {
                return;
            }
            File[] fileArrListFiles = new File(b()).listFiles(new c(this, strArrSplit[1]));
            if (fileArrListFiles == null || fileArrListFiles.length == 0) {
                return;
            }
            for (File file : fileArrListFiles) {
                file.delete();
            }
        } catch (Exception unused) {
        }
    }

    public static synchronized NativeLoader getInstance() {
        try {
            if (f18005e == null) {
                f18005e = new NativeLoader();
                f18006f = c();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f18005e;
    }

    public static void setContext(Context context) {
        f18003b = context;
    }

    public synchronized boolean loadLibrary(String str) {
        if (!f18007g) {
            return a(str);
        }
        String str2 = f18008h;
        if (str2 == null || str2.isEmpty()) {
            Log.e(f18002a, "Given custom so file path is null, please check!");
            return false;
        }
        return b(str);
    }

    private boolean a(String str) {
        try {
            Set<String> set = c;
            synchronized (set) {
                try {
                    if (set.contains(str)) {
                        return true;
                    }
                    System.loadLibrary(str);
                    synchronized (set) {
                        set.add(str);
                    }
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
            return b(str);
        }
    }

    @TargetApi(21)
    private static a c() {
        String str = Build.SUPPORTED_ABIS[0];
        if (str == null) {
            return a.ARMEABI;
        }
        if (str.contains("arm") && str.contains("v7")) {
            f18006f = a.ARMV7;
        }
        if (str.contains("arm") && str.contains("64") && d()) {
            f18006f = a.ARM64;
        }
        if (str.contains("x86")) {
            if (str.contains("64")) {
                f18006f = a.X86_64;
            } else {
                f18006f = a.X86;
            }
        }
        return f18006f;
    }

    private static boolean d() {
        return Process.is64Bit();
    }

    private boolean b(String str) {
        boolean zC;
        String strMapLibraryName = System.mapLibraryName(str);
        Set<String> set = c;
        synchronized (set) {
            try {
                if (set.contains(str)) {
                    return true;
                }
                int i3 = d.f18114a[f18006f.ordinal()];
                if (i3 == 1) {
                    zC = c(str, strMapLibraryName);
                } else if (i3 == 2) {
                    zC = a(str, strMapLibraryName);
                } else if (i3 == 3) {
                    zC = b(str, strMapLibraryName);
                } else if (i3 != 4) {
                    zC = i3 != 5 ? false : d(str, strMapLibraryName);
                } else {
                    zC = e(str, strMapLibraryName);
                }
                synchronized (set) {
                    set.add(str);
                }
                return zC;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private boolean a(String str, String str2) {
        if (!a(str2, a.ARMV7)) {
            return b(str, str2);
        }
        return f(str2, str);
    }

    private boolean a(String str, a aVar) throws Throwable {
        String strA;
        File file = new File(b(), str);
        if (file.exists() && file.length() > 0) {
            return true;
        }
        String strP = d1.p(a(aVar), str, new StringBuilder());
        if (!f18007g) {
            strA = a();
        } else {
            strA = f18008h;
        }
        if (strA == null || strA.isEmpty()) {
            return false;
        }
        ZipFile zipFile = null;
        try {
            try {
                ZipFile zipFile2 = new ZipFile(strA);
                try {
                    ZipEntry entry = zipFile2.getEntry(strP);
                    if (entry == null) {
                        try {
                            zipFile2.close();
                            return false;
                        } catch (IOException e10) {
                            Log.e(f18002a, "Release file failed", e10);
                            return false;
                        }
                    }
                    a(zipFile2.getInputStream(entry), new FileOutputStream(new File(b(), str)));
                    try {
                        zipFile2.close();
                        return true;
                    } catch (IOException e11) {
                        Log.e(f18002a, "Release file failed", e11);
                        return true;
                    }
                } catch (Exception e12) {
                    e = e12;
                    zipFile = zipFile2;
                    Log.e(f18002a, "Copy library file error", e);
                    if (zipFile != null) {
                        try {
                            zipFile.close();
                        } catch (IOException e13) {
                            Log.e(f18002a, "Release file failed", e13);
                        }
                    }
                    return false;
                } catch (Throwable th) {
                    th = th;
                    zipFile = zipFile2;
                    if (zipFile != null) {
                        try {
                            zipFile.close();
                        } catch (IOException e14) {
                            Log.e(f18002a, "Release file failed", e14);
                        }
                    }
                    throw th;
                }
            } catch (Exception e15) {
                e = e15;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private String b() {
        if (f18003b == null) {
            return "";
        }
        File file = new File(f18003b.getFilesDir(), "libs" + File.separator + f18006f.a());
        if (!file.exists()) {
            file.mkdirs();
        }
        return file.getAbsolutePath();
    }

    @TargetApi(8)
    private String a() {
        if (f18003b == null) {
            return "";
        }
        return f18003b.getPackageCodePath();
    }

    private void a(Throwable th) {
        Log.e(f18002a, "loadException", th);
        for (String str : f18004d) {
            Log.e(f18002a, str + " Failed to load.");
        }
    }

    private void a(InputStream inputStream, FileOutputStream fileOutputStream) throws IOException {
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
                } catch (IOException e10) {
                    Log.e(f18002a, "Close InputStream error", e10);
                }
                try {
                    fileOutputStream.close();
                    throw th;
                } catch (IOException e11) {
                    Log.e(f18002a, "Close OutputStream error", e11);
                    throw th;
                }
            }
        }
        fileOutputStream.flush();
        try {
            inputStream.close();
        } catch (IOException e12) {
            Log.e(f18002a, "Close InputStream error", e12);
        }
        try {
            fileOutputStream.close();
        } catch (IOException e13) {
            Log.e(f18002a, "Close OutputStream error", e13);
        }
    }

    private String a(a aVar) {
        return d1.p(aVar.a(), "/", new StringBuilder("lib/"));
    }
}
