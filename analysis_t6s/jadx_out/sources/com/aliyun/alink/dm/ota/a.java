package com.aliyun.alink.dm.ota;

import androidx.appcompat.widget.d1;
import com.aliyun.alink.linksdk.channel.core.persistent.PersistentNet;
import com.aliyun.alink.linksdk.tools.ALog;
import com.quick.qt.analytics.pro.j;
import io.netty.handler.codec.http.multipart.DiskFileUpload;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.URL;
import java.security.MessageDigest;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSocketFactory;
import org.apache.commons.codec.binary.Hex;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final char[] f14905a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    private static boolean c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private C0055a f14907d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private b f14908e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f14906b = 1024;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private DownloadStatus f14910g = DownloadStatus.BLANK;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f14911h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f14912i = 0;
    private Boolean j = Boolean.FALSE;
    private int k = 1440;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f14913l = 60;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private AtomicBoolean f14914m = new AtomicBoolean(false);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private AtomicBoolean f14909f = new AtomicBoolean(false);

    /* JADX INFO: renamed from: com.aliyun.alink.dm.ota.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class C0055a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f14916a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f14917b;
        public String c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public String f14918d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f14919e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public String f14920f;

        public String toString() {
            return "sign:" + this.f14917b + " url:" + this.f14918d + " size:" + this.f14919e + " filepath:" + this.f14920f;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public interface b {
        void a(int i3, int i10);

        void a(int i3, String str);
    }

    public a(C0055a c0055a, b bVar) {
        this.f14907d = c0055a;
        this.f14908e = bVar;
    }

    public void b() {
        new Thread() { // from class: com.aliyun.alink.dm.ota.a.1
            private void a(String str) throws Throwable {
                int i3;
                if (!a.this.j.booleanValue()) {
                    ALog.d("Downloader", "start download:" + a.this.f14910g);
                    b(str);
                    a.this.f14910g = DownloadStatus.CANCELLED;
                    ALog.d("Downloader", "done download:" + a.this.f14910g);
                    return;
                }
                try {
                    File file = new File(a.this.f14907d.f14920f + DiskFileUpload.postfix);
                    file.getParentFile().mkdirs();
                    if (file.exists()) {
                        ALog.d("Downloader", "target file exists");
                    }
                    ALog.d("Downloader", "delete file in path" + a.this.f14907d.f14920f);
                    file.delete();
                    while (true) {
                        b(str);
                        ALog.d("Downloader", "mStatus:" + a.this.f14910g);
                        if (a.this.f14910g.equals(DownloadStatus.DOWNLOAD_FAIL)) {
                            for (int i10 = 0; i10 < a.this.f14913l; i10++) {
                                try {
                                    Thread.sleep(1000L);
                                } catch (Exception unused) {
                                }
                                if (a.this.f14914m.compareAndSet(true, false)) {
                                    ALog.d("Downloader", "active retry");
                                    break;
                                } else {
                                    if (a.this.f14909f.get()) {
                                        ALog.d("Downloader", "try to cancel");
                                        break;
                                    }
                                }
                            }
                        }
                        int i11 = i3 + 1;
                        if (i3 >= a.this.k || a.this.f14909f.get() || !a.this.f14910g.equals(DownloadStatus.DOWNLOAD_FAIL)) {
                            break;
                        } else {
                            i3 = i11;
                        }
                    }
                } catch (Exception e10) {
                    ALog.e("Downloader", "delete file failed:" + e10);
                }
                i3 = 0;
                ALog.d("Downloader", "exit retry");
                if (a.this.f14908e != null && !a.this.f14910g.equals(DownloadStatus.SUCCESS)) {
                    a.this.f14908e.a(-1, j.ai);
                    ALog.e("Downloader", "post processing of downloaded file");
                    new File(d1.p(a.this.f14907d.f14920f, DiskFileUpload.postfix, new StringBuilder())).delete();
                }
                a.this.f14910g = DownloadStatus.CANCELLED;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.String] */
            /* JADX WARN: Type inference failed for: r4v1 */
            /* JADX WARN: Type inference failed for: r4v12, types: [java.io.InputStream] */
            /* JADX WARN: Type inference failed for: r4v13 */
            /* JADX WARN: Type inference failed for: r4v14 */
            /* JADX WARN: Type inference failed for: r4v15 */
            /* JADX WARN: Type inference failed for: r4v16 */
            /* JADX WARN: Type inference failed for: r4v17 */
            /* JADX WARN: Type inference failed for: r4v18 */
            /* JADX WARN: Type inference failed for: r4v2 */
            /* JADX WARN: Type inference failed for: r4v3 */
            /* JADX WARN: Type inference failed for: r4v4, types: [java.io.InputStream] */
            /* JADX WARN: Type inference failed for: r4v5 */
            /* JADX WARN: Type inference failed for: r4v6, types: [java.io.InputStream] */
            /* JADX WARN: Type inference failed for: r4v7 */
            private void b(String str) throws Throwable {
                int i3;
                ?? inputStream = "property_value:";
                ALog.d("Downloader", "download url:" + str);
                File file = new File(a.this.f14907d.f14920f);
                file.getParentFile().mkdirs();
                file.delete();
                FileOutputStream fileOutputStream = null;
                try {
                    try {
                        HttpsURLConnection httpsURLConnection = (HttpsURLConnection) new URL(str).openConnection();
                        SSLSocketFactory sSLFactory = PersistentNet.getInstance().getSSLFactory();
                        if (sSLFactory != null) {
                            httpsURLConnection.setSSLSocketFactory(sSLFactory);
                        } else {
                            ALog.e("Downloader", "null ssl facotry");
                        }
                        if (a.this.f14912i > 0) {
                            ALog.d("Downloader", "download timeout:" + a.this.f14912i);
                            ALog.d("Downloader", "mContinuousDownloadEnabled:" + a.this.j);
                            httpsURLConnection.setReadTimeout(a.this.f14912i);
                        } else {
                            ALog.d("Downloader", "download timeout:" + a.this.f14912i);
                            ALog.d("Downloader", "mContinuousDownloadEnabled:" + a.this.j);
                        }
                        if (!a.this.j.booleanValue() || a.this.f14911h <= 0) {
                            ALog.d("Downloader", "mAlreadyTotalCount:" + a.this.f14911h);
                            ALog.d("Downloader", "mContinuousDownloadEnabled:" + a.this.j);
                        } else {
                            String str2 = "bytes=" + new Integer(a.this.f14911h).toString() + "-";
                            httpsURLConnection.setRequestProperty("Range", str2);
                            ALog.d("Downloader", "mAlreadyTotalCount:" + a.this.f14911h);
                            ALog.d("Downloader", "property_value:" + str2);
                            ALog.d("Downloader", "trigger redownload:");
                        }
                        httpsURLConnection.connect();
                        inputStream = httpsURLConnection.getInputStream();
                        try {
                            File file2 = new File(a.this.f14907d.f14920f + DiskFileUpload.postfix);
                            FileOutputStream fileOutputStream2 = new FileOutputStream(file2, a.this.j.booleanValue());
                            try {
                                byte[] bArr = new byte[1024];
                                while (!a.this.f14909f.get() && (i3 = inputStream.read(bArr)) != -1) {
                                    fileOutputStream2.write(bArr, 0, i3);
                                    a.this.f14911h += i3;
                                    if (a.this.f14911h <= ((double) a.this.f14907d.f14919e) * 0.9d) {
                                        a.this.f14908e.a(a.this.f14911h, a.this.f14907d.f14919e);
                                    }
                                    ALog.d("Downloader", "download: " + a.this.f14911h + "/" + a.this.f14907d.f14919e);
                                    a.this.f14910g = DownloadStatus.DOWNLOADING;
                                }
                                inputStream.close();
                                try {
                                    fileOutputStream2.flush();
                                    fileOutputStream2.close();
                                    if (a.this.f14909f.get()) {
                                        a.this.f14910g = DownloadStatus.CANCELLING;
                                        a.this.f14908e.a(-1, "download is cancelling.");
                                        file2.delete();
                                        ALog.d("Downloader", "status set cancelling");
                                        return;
                                    }
                                    file2.renameTo(file);
                                    ALog.d("Downloader", "rename file:" + file + " exist?" + file.exists());
                                    StringBuilder sb2 = new StringBuilder();
                                    sb2.append("ota file is ready. file:");
                                    sb2.append(file);
                                    ALog.d("Downloader", sb2.toString());
                                    String strA = "Md5".equals(a.this.f14907d.c) ? a.a(file) : a.b(file);
                                    if (a.this.f14907d.f14917b != null && a.this.f14907d.f14917b.equalsIgnoreCase(strA)) {
                                        ALog.d("Downloader", "sign check match.");
                                        if (a.this.f14911h == a.this.f14907d.f14919e) {
                                            a.this.f14908e.a(a.this.f14911h, a.this.f14907d.f14919e);
                                        }
                                        a.this.f14910g = DownloadStatus.SUCCESS;
                                        a.this.f14908e.a(0, "");
                                        return;
                                    }
                                    ALog.w("Downloader", "sign check unmatch. expected:" + a.this.f14907d.f14917b + " but actual:" + strA);
                                    a.this.f14910g = DownloadStatus.CHECKSUM_MISMATCH;
                                    a.this.f14908e.a(-1, "ota sign don't match.");
                                } catch (IOException e10) {
                                    e = e10;
                                    inputStream = 0;
                                    fileOutputStream = fileOutputStream2;
                                    ALog.d("Downloader", "io exception");
                                    e.printStackTrace();
                                    if (a.this.j.booleanValue()) {
                                        a.this.f14910g = DownloadStatus.DOWNLOAD_FAIL;
                                        ALog.d("Downloader", "set status to be:" + a.this.f14910g);
                                    } else {
                                        a.this.f14910g = DownloadStatus.CANCELLED;
                                        a.this.f14908e.a(-1, e.getMessage());
                                        ALog.d("Downloader", "set status to be:" + a.this.f14910g);
                                    }
                                    if (fileOutputStream != null) {
                                        try {
                                            fileOutputStream.close();
                                        } catch (Exception unused) {
                                            ALog.e("Downloader", "close fout socket failed");
                                        }
                                    }
                                    if (inputStream == 0) {
                                        return;
                                    }
                                    try {
                                        inputStream.close();
                                    } catch (Exception unused2) {
                                        ALog.e("Downloader", "close in socket failed");
                                    }
                                } catch (Error e11) {
                                    e = e11;
                                    inputStream = 0;
                                    fileOutputStream = fileOutputStream2;
                                    ALog.d("Downloader", "other exception");
                                    e.printStackTrace();
                                    if (a.this.j.booleanValue()) {
                                        a.this.f14910g = DownloadStatus.DOWNLOAD_FAIL;
                                        ALog.d("Downloader", "set status to be DOWNLOAD_FAIL");
                                    } else {
                                        ALog.d("Downloader", "set status to be CANCELLED");
                                        a.this.f14910g = DownloadStatus.CANCELLED;
                                        a.this.f14908e.a(-1, e.getMessage());
                                    }
                                    if (fileOutputStream != null) {
                                        try {
                                            fileOutputStream.close();
                                        } catch (Exception unused3) {
                                            ALog.e("Downloader", "close fout socket failed");
                                        }
                                    }
                                    if (inputStream == 0) {
                                        return;
                                    }
                                    inputStream.close();
                                } catch (Throwable th) {
                                    th = th;
                                    inputStream = 0;
                                    fileOutputStream = fileOutputStream2;
                                    if (fileOutputStream != null) {
                                        try {
                                            fileOutputStream.close();
                                        } catch (Exception unused4) {
                                            ALog.e("Downloader", "close fout socket failed");
                                        }
                                    }
                                    if (inputStream == 0) {
                                        throw th;
                                    }
                                    try {
                                        inputStream.close();
                                        throw th;
                                    } catch (Exception unused5) {
                                        ALog.e("Downloader", "close in socket failed");
                                        throw th;
                                    }
                                }
                            } catch (IOException e12) {
                                e = e12;
                            } catch (Error e13) {
                                e = e13;
                            } catch (Throwable th2) {
                                th = th2;
                            }
                        } catch (IOException e14) {
                            e = e14;
                        } catch (Error e15) {
                            e = e15;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                    }
                } catch (IOException e16) {
                    e = e16;
                    inputStream = 0;
                } catch (Error e17) {
                    e = e17;
                    inputStream = 0;
                } catch (Throwable th4) {
                    th = th4;
                    inputStream = 0;
                }
            }

            @Override // java.lang.Thread, java.lang.Runnable
            public void run() throws Throwable {
                super.run();
                if (a.this.f14907d == null) {
                    ALog.e("Downloader", "null download info.");
                    return;
                }
                ALog.d("Downloader", "try to download info:" + a.this.f14907d);
                if (!"Md5".equals(a.this.f14907d.c) && !"SHA256".equals(a.this.f14907d.c)) {
                    ALog.e("Downloader", "unknown sign method");
                    return;
                }
                a.this.f14910g = DownloadStatus.INITED;
                File file = new File(a.this.f14907d.f14920f);
                try {
                    if (!file.exists()) {
                        a(a.this.f14907d.f14918d);
                        return;
                    }
                    String strA = "Md5".equals(a.this.f14907d.c) ? a.a(file) : a.b(file);
                    ALog.d("Downloader", "server sign:" + a.this.f14907d.f14917b);
                    ALog.d("Downloader", "local Sign:" + strA);
                    if (strA == null || !strA.toUpperCase().equals(a.this.f14907d.f14917b.toUpperCase())) {
                        ALog.w("Downloader", "file content md5 unmatch, delete it. file:" + file);
                        file.delete();
                        a(a.this.f14907d.f14918d);
                        return;
                    }
                    ALog.d("Downloader", "file has already downloaded successfully, file:" + file);
                    a.this.f14908e.a(0, (int) file.length());
                    a.this.f14908e.a((int) file.length(), (int) file.length());
                    a.this.f14908e.a(0, "");
                } catch (Exception e10) {
                    ALog.e("Downloader", "download file with exception " + e10);
                }
            }
        }.start();
    }

    public DownloadStatus c() {
        return this.f14910g;
    }

    public void d() {
        this.f14909f.set(true);
        ALog.d("Downloader", "try to cancel");
    }

    public static String b(File file) throws Throwable {
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2 = null;
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(MessageDigestAlgorithms.SHA_256);
            fileInputStream = new FileInputStream(file);
            try {
                try {
                    byte[] bArr = new byte[8192];
                    while (true) {
                        int i3 = fileInputStream.read(bArr);
                        if (i3 != -1) {
                            messageDigest.update(bArr, 0, i3);
                        } else {
                            String str = new String(Hex.encodeHex(messageDigest.digest()));
                            try {
                                fileInputStream.close();
                                return str;
                            } catch (IOException e10) {
                                e10.printStackTrace();
                                return str;
                            }
                        }
                        th = th;
                        fileInputStream2 = fileInputStream;
                        if (fileInputStream2 != null) {
                            try {
                                fileInputStream2.close();
                            } catch (IOException e11) {
                                e11.printStackTrace();
                            }
                        }
                        throw th;
                    }
                } catch (Exception e12) {
                    e = e12;
                    e.printStackTrace();
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                        } catch (IOException e13) {
                            e13.printStackTrace();
                        }
                    }
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                fileInputStream2 = fileInputStream;
            }
        } catch (Exception e14) {
            e = e14;
            fileInputStream = null;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public void a(int i3) {
        this.f14912i = i3;
    }

    public void a(int i3, int i10) {
        this.k = i3;
        this.f14913l = i10;
    }

    public void a() {
        this.f14914m.set(true);
    }

    public void a(Boolean bool) {
        this.j = bool;
    }

    public static String a(File file) throws Throwable {
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2 = null;
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(MessageDigestAlgorithms.MD5);
            fileInputStream = new FileInputStream(file);
            try {
                try {
                    byte[] bArr = new byte[8192];
                    while (true) {
                        int i3 = fileInputStream.read(bArr);
                        if (i3 != -1) {
                            messageDigest.update(bArr, 0, i3);
                        } else {
                            String str = new String(Hex.encodeHex(messageDigest.digest()));
                            try {
                                fileInputStream.close();
                                return str;
                            } catch (IOException e10) {
                                e10.printStackTrace();
                                return str;
                            }
                        }
                        th = th;
                        fileInputStream2 = fileInputStream;
                        if (fileInputStream2 != null) {
                            try {
                                fileInputStream2.close();
                            } catch (IOException e11) {
                                e11.printStackTrace();
                            }
                        }
                        throw th;
                    }
                } catch (Exception e12) {
                    e = e12;
                    e.printStackTrace();
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                        } catch (IOException e13) {
                            e13.printStackTrace();
                        }
                    }
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                fileInputStream2 = fileInputStream;
            }
        } catch (Exception e14) {
            e = e14;
            fileInputStream = null;
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
