package com.baidu.location.developerextra;

import android.os.Environment;
import android.os.Process;
import android.text.TextUtils;
import com.baidu.location.Jni;
import com.baidu.location.d.m;
import com.baidu.location.e.o;
import com.baidu.location.service.LocationService;
import com.startburst.sdk.common.okhttp.OkHttpUtils;
import io.netty.handler.codec.http.HttpHeaders;
import java.io.File;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.io.RandomAccessFile;
import java.io.StringWriter;
import java.net.URL;
import javax.net.ssl.HttpsURLConnection;

/* JADX INFO: loaded from: classes.dex */
public class f implements Thread.UncaughtExceptionHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static f f16772a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f16773b = 0;

    private f() {
    }

    public static f a() {
        if (f16772a == null) {
            f16772a = new f();
        }
        return f16772a;
    }

    public void b() {
        String str;
        try {
            File file = new File((Environment.getExternalStorageDirectory().getPath() + "/traces") + "/error_fs2.dat");
            if (file.exists()) {
                RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
                randomAccessFile.seek(280L);
                if (1326 == randomAccessFile.readInt()) {
                    randomAccessFile.seek(308L);
                    int i3 = randomAccessFile.readInt();
                    String str2 = null;
                    if (i3 <= 0 || i3 >= 2048) {
                        str = null;
                    } else {
                        byte[] bArr = new byte[i3];
                        randomAccessFile.read(bArr, 0, i3);
                        str = new String(bArr, 0, i3);
                    }
                    randomAccessFile.seek(600L);
                    int i10 = randomAccessFile.readInt();
                    if (i10 > 0 && i10 < 2048) {
                        byte[] bArr2 = new byte[i10];
                        randomAccessFile.read(bArr2, 0, i10);
                        str2 = new String(bArr2, 0, i10);
                    }
                    if (a(str, str2)) {
                        randomAccessFile.seek(280L);
                        randomAccessFile.writeInt(12346);
                    }
                }
                randomAccessFile.close();
            }
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0086  */
    /* JADX WARN: Code duplicated, block: B:25:0x00a8 A[Catch: Exception -> 0x00b4, TRY_LEAVE, TryCatch #1 {Exception -> 0x00b4, blocks: (B:19:0x007d, B:23:0x0087, B:25:0x00a8), top: B:50:0x007d }] */
    /* JADX WARN: Code duplicated, block: B:27:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:34:0x00ed A[Catch: Exception -> 0x0009, TryCatch #0 {Exception -> 0x0009, blocks: (B:32:0x00b8, B:34:0x00ed, B:36:0x00f8, B:37:0x00fb, B:41:0x0103, B:42:0x0108, B:44:0x0124, B:45:0x0127), top: B:49:0x00b8 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x00f8 A[Catch: Exception -> 0x0009, TryCatch #0 {Exception -> 0x0009, blocks: (B:32:0x00b8, B:34:0x00ed, B:36:0x00f8, B:37:0x00fb, B:41:0x0103, B:42:0x0108, B:44:0x0124, B:45:0x0127), top: B:49:0x00b8 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x0101  */
    /* JADX WARN: Code duplicated, block: B:40:0x0102  */
    /* JADX WARN: Code duplicated, block: B:42:0x0108 A[Catch: Exception -> 0x0009, TryCatch #0 {Exception -> 0x0009, blocks: (B:32:0x00b8, B:34:0x00ed, B:36:0x00f8, B:37:0x00fb, B:41:0x0103, B:42:0x0108, B:44:0x0124, B:45:0x0127), top: B:49:0x00b8 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x0124 A[Catch: Exception -> 0x0009, TryCatch #0 {Exception -> 0x0009, blocks: (B:32:0x00b8, B:34:0x00ed, B:36:0x00f8, B:37:0x00fb, B:41:0x0103, B:42:0x0108, B:44:0x0124, B:45:0x0127), top: B:49:0x00b8 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x00b8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        String strA;
        String str;
        String str2;
        String str3;
        File file;
        RandomAccessFile randomAccessFile;
        File file2;
        String str4;
        String strEncode;
        boolean z10 = true;
        int i3 = this.f16773b + 1;
        this.f16773b = i3;
        if (i3 <= 2) {
            if (System.currentTimeMillis() - LocationService.b() < OkHttpUtils.DEFAULT_MILLISECONDS && 9.401f > com.baidu.location.f.getFrameVersion()) {
                if (System.currentTimeMillis() - com.baidu.location.e.e.a().b() < 40000) {
                    File file3 = new File(o.g() + File.separator + com.baidu.location.f.getJarFileName());
                    if (file3.exists()) {
                        file3.delete();
                    }
                } else {
                    com.baidu.location.e.e.a().a(System.currentTimeMillis());
                }
            }
            boolean z11 = false;
            File file4 = null;
            try {
                strA = a(th);
                if (strA != null) {
                    try {
                        if (!strA.contains("com.baidu.location")) {
                            z10 = false;
                        }
                        str4 = com.baidu.location.e.b.a().a(false) + com.baidu.location.b.b.a().d();
                        if (str4 != null) {
                            strEncode = Jni.encode(str4);
                        } else {
                            strEncode = null;
                        }
                        str2 = strEncode;
                        z11 = z10;
                        str = strA;
                    } catch (Exception unused) {
                        str = strA;
                        str2 = null;
                    }
                    if (z11) {
                        try {
                            str3 = Environment.getExternalStorageDirectory().getPath() + "/traces";
                            file = new File(str3 + "/error_fs2.dat");
                            if (file.exists()) {
                                randomAccessFile = new RandomAccessFile(file, "rw");
                                randomAccessFile.seek(300L);
                                if (System.currentTimeMillis() - randomAccessFile.readLong() > 86400000) {
                                    a(file, str2, str);
                                }
                                randomAccessFile.close();
                            } else {
                                file2 = new File(str3);
                                if (!file2.exists()) {
                                    file2.mkdirs();
                                }
                                if (!file.createNewFile()) {
                                    file4 = file;
                                }
                                a(file4, str2, str);
                            }
                        } catch (Exception unused2) {
                        }
                    }
                } else {
                    z10 = false;
                    str4 = com.baidu.location.e.b.a().a(false) + com.baidu.location.b.b.a().d();
                    if (str4 != null) {
                        strEncode = Jni.encode(str4);
                    } else {
                        strEncode = null;
                    }
                    str2 = strEncode;
                    z11 = z10;
                    str = strA;
                    if (z11) {
                        str3 = Environment.getExternalStorageDirectory().getPath() + "/traces";
                        file = new File(str3 + "/error_fs2.dat");
                        if (file.exists()) {
                            file2 = new File(str3);
                            if (!file2.exists()) {
                                file2.mkdirs();
                            }
                            if (!file.createNewFile()) {
                                file4 = file;
                            }
                            a(file4, str2, str);
                        } else {
                            randomAccessFile = new RandomAccessFile(file, "rw");
                            randomAccessFile.seek(300L);
                            if (System.currentTimeMillis() - randomAccessFile.readLong() > 86400000) {
                                a(file, str2, str);
                            }
                            randomAccessFile.close();
                        }
                    }
                }
            } catch (Exception unused3) {
                strA = null;
            }
        }
        Process.killProcess(Process.myPid());
    }

    private String a(Throwable th) {
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        th.printStackTrace(printWriter);
        printWriter.close();
        return stringWriter.toString();
    }

    private void a(File file, String str, String str2) {
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
            randomAccessFile.seek(280L);
            randomAccessFile.writeInt(12346);
            randomAccessFile.seek(300L);
            randomAccessFile.writeLong(System.currentTimeMillis());
            byte[] bytes = str.getBytes();
            randomAccessFile.writeInt(bytes.length);
            randomAccessFile.write(bytes, 0, bytes.length);
            randomAccessFile.seek(600L);
            byte[] bytes2 = str2.getBytes();
            randomAccessFile.writeInt(bytes2.length);
            randomAccessFile.write(bytes2, 0, bytes2.length);
            if (!a(str, str2)) {
                randomAccessFile.seek(280L);
                randomAccessFile.writeInt(1326);
            }
            randomAccessFile.close();
        } catch (Exception unused) {
        }
    }

    private boolean a(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || !m.a().k()) {
            return false;
        }
        try {
            URL url = new URL(com.baidu.location.e.d.f16816a);
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("e0=");
            stringBuffer.append(str);
            stringBuffer.append("&e1=");
            stringBuffer.append(str2);
            stringBuffer.append("&");
            if (stringBuffer.length() > 0) {
                stringBuffer.deleteCharAt(stringBuffer.length() - 1);
            }
            HttpsURLConnection httpsURLConnection = (HttpsURLConnection) url.openConnection();
            httpsURLConnection.setRequestMethod("POST");
            httpsURLConnection.setDoInput(true);
            httpsURLConnection.setDoOutput(true);
            httpsURLConnection.setUseCaches(false);
            httpsURLConnection.setConnectTimeout(com.baidu.location.e.a.f16787a);
            httpsURLConnection.setReadTimeout(com.baidu.location.e.a.f16787a);
            httpsURLConnection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded; charset=utf-8");
            httpsURLConnection.setRequestProperty(HttpHeaders.Names.ACCEPT_CHARSET, "UTF-8");
            OutputStream outputStream = httpsURLConnection.getOutputStream();
            outputStream.write(stringBuffer.toString().getBytes());
            outputStream.flush();
            outputStream.close();
            return httpsURLConnection.getResponseCode() == 200;
        } catch (Exception unused) {
        }
    }
}
