package com.baidu.mapsdkplatform.comapi.commonutils.a;

import android.text.TextUtils;
import com.alibaba.sdk.android.oss.common.utils.HttpHeaders;
import com.baidu.mapapi.http.HttpClient;
import java.io.File;
import java.io.RandomAccessFile;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLDecoder;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSession;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private InterfaceC0098c f18091d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f18090b = 1;
    private List<com.baidu.mapsdkplatform.comapi.commonutils.a.b> c = new LinkedList();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ExecutorService f18089a = Executors.newCachedThreadPool();

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public class a implements b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private File f18093b;

        @Override // com.baidu.mapsdkplatform.comapi.commonutils.a.c.b
        public void a(com.baidu.mapsdkplatform.comapi.commonutils.a.b bVar) {
            if (c.this.c == null || c.this.c.size() == 0 || bVar == null || !bVar.a() || c.this.c == null) {
                return;
            }
            c.this.c.remove(bVar);
            if (c.this.c.size() == 0) {
                c.this.f18091d.a(this.f18093b);
            }
        }

        @Override // com.baidu.mapsdkplatform.comapi.commonutils.a.c.b
        public void b(com.baidu.mapsdkplatform.comapi.commonutils.a.b bVar) {
            if (c.this.c == null || c.this.c.size() == 0 || bVar == null) {
                return;
            }
            c.this.c.clear();
            if (c.this.f18091d != null) {
                c.this.f18091d.a();
            }
        }

        private a(File file) {
            this.f18093b = file;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public interface b {
        void a(com.baidu.mapsdkplatform.comapi.commonutils.a.b bVar);

        void b(com.baidu.mapsdkplatform.comapi.commonutils.a.b bVar);
    }

    /* JADX INFO: renamed from: com.baidu.mapsdkplatform.comapi.commonutils.a.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public interface InterfaceC0098c {
        void a();

        void a(File file);
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class d implements HostnameVerifier {
        @Override // javax.net.ssl.HostnameVerifier
        public boolean verify(String str, SSLSession sSLSession) {
            return HttpsURLConnection.getDefaultHostnameVerifier().verify(str, sSLSession);
        }
    }

    public void a(String str, String str2, String str3, int i3, InterfaceC0098c interfaceC0098c) {
        if (i3 <= 0 || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            return;
        }
        this.f18090b = i3;
        this.f18091d = interfaceC0098c;
        a(str, str2, str3);
    }

    private void a(String str, String str2, String str3) {
        String headerField;
        File file = new File(str2);
        if (file.exists() || file.mkdirs()) {
            HttpURLConnection httpURLConnectionA = a(str);
            if (httpURLConnectionA != null) {
                try {
                    if (httpURLConnectionA.getResponseCode() == 200) {
                        int contentLength = httpURLConnectionA.getContentLength();
                        if (contentLength > 0) {
                            if (str3 != null || ((headerField = httpURLConnectionA.getHeaderField(HttpHeaders.CONTENT_DISPOSITION)) != null && headerField.length() != 0 && (str3 = URLDecoder.decode(headerField.substring(headerField.indexOf("filename=") + 9), "UTF-8")) != null && str3.length() != 0)) {
                                File file2 = new File(file, str3);
                                RandomAccessFile randomAccessFile = new RandomAccessFile(file2, "rw");
                                randomAccessFile.setLength(contentLength);
                                randomAccessFile.close();
                                httpURLConnectionA.disconnect();
                                int i3 = this.f18090b;
                                int i10 = contentLength % i3;
                                int i11 = contentLength / i3;
                                if (i10 != 0) {
                                    i11++;
                                }
                                a(str, file2, i11, contentLength);
                                return;
                            }
                            return;
                        }
                        throw new RuntimeException("unKnow file length");
                    }
                } catch (Exception unused) {
                    return;
                }
            }
            throw new RuntimeException("server no response.");
        }
    }

    private void a(String str, File file, int i3, int i10) {
        if (TextUtils.isEmpty(str) || file == null || i3 <= 0 || i10 <= 0) {
            return;
        }
        int i11 = 0;
        while (i11 < this.f18090b) {
            int i12 = i11 + 1;
            com.baidu.mapsdkplatform.comapi.commonutils.a.a aVar = new com.baidu.mapsdkplatform.comapi.commonutils.a.a(i11, i11 * i3, (i12 * i3) - 1);
            if (i11 == this.f18090b - 1) {
                aVar.a(i10);
            }
            com.baidu.mapsdkplatform.comapi.commonutils.a.b bVar = new com.baidu.mapsdkplatform.comapi.commonutils.a.b(str, file, aVar, new a(file));
            List<com.baidu.mapsdkplatform.comapi.commonutils.a.b> list = this.c;
            if (list != null) {
                list.add(bVar);
            }
            ExecutorService executorService = this.f18089a;
            if (executorService != null && !executorService.isShutdown()) {
                this.f18089a.submit(bVar);
            }
            i11 = i12;
        }
    }

    private HttpURLConnection a(String str) {
        HttpURLConnection httpURLConnection;
        try {
            URL url = new URL(str);
            if (HttpClient.isHttpsEnable) {
                HttpsURLConnection httpsURLConnection = (HttpsURLConnection) url.openConnection();
                httpsURLConnection.setHostnameVerifier(new d());
                httpURLConnection = httpsURLConnection;
            } else {
                httpURLConnection = (HttpURLConnection) url.openConnection();
            }
            httpURLConnection.setConnectTimeout(5000);
            httpURLConnection.setRequestMethod("GET");
            httpURLConnection.connect();
            return httpURLConnection;
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }
}
