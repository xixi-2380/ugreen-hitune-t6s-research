package com.baidu.mapsdkplatform.comapi.commonutils.a;

import com.baidu.location.LocationClientOption;
import com.baidu.mapapi.http.HttpClient;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.net.HttpURLConnection;
import java.net.URL;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSession;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f18085a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private File f18086b;
    private com.baidu.mapsdkplatform.comapi.commonutils.a.a c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private c.b f18087d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private volatile boolean f18088e = false;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class a implements HostnameVerifier {
        @Override // javax.net.ssl.HostnameVerifier
        public boolean verify(String str, SSLSession sSLSession) {
            return HttpsURLConnection.getDefaultHostnameVerifier().verify(str, sSLSession);
        }
    }

    public b(String str, File file, com.baidu.mapsdkplatform.comapi.commonutils.a.a aVar, c.b bVar) {
        this.f18085a = str;
        this.f18086b = file;
        this.c = aVar;
        this.f18087d = bVar;
    }

    public boolean a() {
        return this.f18088e;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00cb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x00cd A[Catch: IOException -> 0x00c9, TRY_LEAVE, TryCatch #0 {IOException -> 0x00c9, blocks: (B:37:0x00c5, B:41:0x00cd), top: B:46:0x00c5 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x00c5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // java.lang.Runnable
    public void run() throws Throwable {
        RandomAccessFile randomAccessFile;
        RandomAccessFile randomAccessFile2;
        HttpURLConnection httpURLConnection;
        InputStream inputStream = null;
        try {
            try {
                URL url = new URL(this.f18085a);
                if (HttpClient.isHttpsEnable) {
                    HttpsURLConnection httpsURLConnection = (HttpsURLConnection) url.openConnection();
                    httpsURLConnection.setHostnameVerifier(new a());
                    httpURLConnection = httpsURLConnection;
                } else {
                    httpURLConnection = (HttpURLConnection) url.openConnection();
                }
                httpURLConnection.setRequestMethod("GET");
                httpURLConnection.setConnectTimeout(LocationClientOption.MIN_AUTO_NOTIFY_INTERVAL);
                httpURLConnection.setReadTimeout(LocationClientOption.MIN_AUTO_NOTIFY_INTERVAL);
                httpURLConnection.setRequestProperty("Range", "bytes=" + this.c.a() + "-" + this.c.b());
                httpURLConnection.setRequestProperty("Connection", "Keep-Alive");
                randomAccessFile2 = new RandomAccessFile(this.f18086b, "rw");
                try {
                    try {
                        randomAccessFile2.seek(this.c.a());
                        int responseCode = httpURLConnection.getResponseCode();
                        if (responseCode == 200 || responseCode == 206) {
                            byte[] bArr = new byte[1048576];
                            inputStream = httpURLConnection.getInputStream();
                            while (true) {
                                int i3 = inputStream.read(bArr);
                                if (i3 == -1) {
                                    break;
                                } else {
                                    randomAccessFile2.write(bArr, 0, i3);
                                }
                            }
                        }
                        this.f18088e = true;
                        if (inputStream != null) {
                            inputStream.close();
                        }
                    } catch (Exception unused) {
                        this.f18088e = false;
                        this.f18087d.b(this);
                        if (inputStream != null) {
                            inputStream.close();
                        }
                        if (randomAccessFile2 != null) {
                        }
                        this.f18087d.a(this);
                    }
                } catch (Throwable th) {
                    randomAccessFile = randomAccessFile2;
                    th = th;
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                            if (randomAccessFile != null) {
                                randomAccessFile.close();
                            }
                        } catch (IOException e10) {
                            e10.printStackTrace();
                            throw th;
                        }
                    } else if (randomAccessFile != null) {
                        randomAccessFile.close();
                    }
                    throw th;
                }
            } catch (IOException e11) {
                e11.printStackTrace();
            }
        } catch (Exception unused2) {
            randomAccessFile2 = null;
        } catch (Throwable th2) {
            th = th2;
            randomAccessFile = null;
            if (inputStream != null) {
                inputStream.close();
                if (randomAccessFile != null) {
                    randomAccessFile.close();
                }
            } else if (randomAccessFile != null) {
                randomAccessFile.close();
            }
            throw th;
        }
        randomAccessFile2.close();
        this.f18087d.a(this);
    }
}
