package com.baidu.location.e;

import io.netty.handler.codec.http.HttpHeaders;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.net.URL;
import java.util.List;
import java.util.Map;
import java.util.zip.GZIPInputStream;
import javax.net.ssl.HttpsURLConnection;

/* JADX INFO: loaded from: classes.dex */
class h extends Thread {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ boolean f16850a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ g f16851b;

    public h(g gVar, boolean z10) {
        this.f16851b = gVar;
        this.f16850a = z10;
    }

    /* JADX WARN: Code duplicated, block: B:104:0x0136 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:106:0x0140 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:117:0x0150 A[EDGE_INSN: B:117:0x0150->B:92:0x0150 BREAK  A[LOOP:0: B:3:0x000f->B:91:0x014c], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:77:0x0131  */
    /* JADX WARN: Code duplicated, block: B:91:0x014c A[LOOP:0: B:3:0x000f->B:91:0x014c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:93:0x0152  */
    /* JADX WARN: Code duplicated, block: B:94:0x015f  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.io.ByteArrayOutputStream] */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7 */
    @Override // java.lang.Thread, java.lang.Runnable
    public void run() throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream;
        ?? r8;
        boolean z10;
        InputStream inputStream;
        g gVar = this.f16851b;
        gVar.f16842h = d.c;
        gVar.b();
        InputStream inputStream2 = null;
        HttpsURLConnection httpsURLConnection = null;
        for (int i3 = this.f16851b.f16843i; i3 > 0; i3--) {
            try {
                HttpsURLConnection.setDefaultSSLSocketFactory(o.k());
                URL url = new URL(this.f16851b.f16842h);
                HttpsURLConnection httpsURLConnection2 = (HttpsURLConnection) url.openConnection();
                try {
                    httpsURLConnection2.setRequestMethod("GET");
                    httpsURLConnection2.setDoInput(true);
                    httpsURLConnection2.setDoOutput(true);
                    httpsURLConnection2.setUseCaches(false);
                    httpsURLConnection2.setConnectTimeout(a.f16787a);
                    httpsURLConnection2.setReadTimeout(a.f16787a);
                    httpsURLConnection2.setHostnameVerifier(new g.a(url));
                    httpsURLConnection2.setRequestProperty("Content-Type", "application/x-www-form-urlencoded; charset=utf-8");
                    httpsURLConnection2.setRequestProperty(HttpHeaders.Names.ACCEPT_CHARSET, "UTF-8");
                    if (this.f16850a) {
                        httpsURLConnection2.setRequestProperty("en", "1");
                    }
                    String str = o.aw;
                    if (str != null) {
                        httpsURLConnection2.setRequestProperty("bd-loc-android", str);
                    }
                    if (httpsURLConnection2.getResponseCode() == 200) {
                        inputStream = httpsURLConnection2.getInputStream();
                        try {
                            String contentEncoding = httpsURLConnection2.getContentEncoding();
                            if (contentEncoding != null && contentEncoding.contains("gzip")) {
                                inputStream = new GZIPInputStream(new BufferedInputStream(inputStream));
                            }
                            Map<String, List<String>> headerFields = httpsURLConnection2.getHeaderFields();
                            if (headerFields != null && headerFields.containsKey("en")) {
                                this.f16851b.f16848p = true;
                            }
                            byteArrayOutputStream = new ByteArrayOutputStream();
                            try {
                                byte[] bArr = new byte[1024];
                                while (true) {
                                    int i10 = inputStream.read(bArr);
                                    if (i10 == -1) {
                                        break;
                                    } else {
                                        byteArrayOutputStream.write(bArr, 0, i10);
                                    }
                                }
                                inputStream.close();
                                byteArrayOutputStream.close();
                                this.f16851b.j = new String(byteArrayOutputStream.toByteArray(), "utf-8");
                                this.f16851b.a(true);
                                httpsURLConnection2.disconnect();
                                z10 = true;
                            } catch (Exception unused) {
                                inputStream2 = inputStream;
                                httpsURLConnection = httpsURLConnection2;
                                r8 = byteArrayOutputStream;
                                if (httpsURLConnection != null) {
                                    httpsURLConnection.disconnect();
                                }
                                if (inputStream2 != null) {
                                    try {
                                        inputStream2.close();
                                    } catch (Exception e10) {
                                        e10.printStackTrace();
                                    }
                                }
                                if (r8 != 0) {
                                    try {
                                        r8.close();
                                    } catch (Exception e11) {
                                        e11.printStackTrace();
                                    }
                                }
                                z10 = false;
                            } catch (Throwable th) {
                                th = th;
                                inputStream2 = inputStream;
                                httpsURLConnection = httpsURLConnection2;
                                if (httpsURLConnection != null) {
                                    httpsURLConnection.disconnect();
                                }
                                if (inputStream2 != null) {
                                    try {
                                        inputStream2.close();
                                    } catch (Exception e12) {
                                        e12.printStackTrace();
                                    }
                                }
                                if (byteArrayOutputStream == null) {
                                    throw th;
                                }
                                try {
                                    byteArrayOutputStream.close();
                                    throw th;
                                } catch (Exception e13) {
                                    e13.printStackTrace();
                                    throw th;
                                }
                            }
                        } catch (Exception unused2) {
                            inputStream2 = inputStream;
                            httpsURLConnection = httpsURLConnection2;
                            r8 = 0;
                        } catch (Throwable th2) {
                            th = th2;
                            byteArrayOutputStream = null;
                        }
                    } else {
                        httpsURLConnection2.disconnect();
                        inputStream = null;
                        byteArrayOutputStream = null;
                        z10 = false;
                    }
                    httpsURLConnection2.disconnect();
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (Exception e14) {
                            e14.printStackTrace();
                        }
                    }
                    if (byteArrayOutputStream != null) {
                        try {
                            byteArrayOutputStream.close();
                        } catch (Exception e15) {
                            e15.printStackTrace();
                        }
                    }
                    httpsURLConnection = httpsURLConnection2;
                } catch (Exception unused3) {
                    httpsURLConnection = httpsURLConnection2;
                    r8 = inputStream2;
                    if (httpsURLConnection != null) {
                        httpsURLConnection.disconnect();
                    }
                    if (inputStream2 != null) {
                        inputStream2.close();
                    }
                    if (r8 != 0) {
                        r8.close();
                    }
                    z10 = false;
                    if (z10) {
                        break;
                        if (i3 <= 0) {
                            g.f16841q = 0;
                            return;
                        }
                        g.f16841q++;
                        g gVar2 = this.f16851b;
                        gVar2.j = null;
                        gVar2.a(false);
                    }
                } catch (Throwable th3) {
                    th = th3;
                    byteArrayOutputStream = null;
                }
            } catch (Exception unused4) {
            } catch (Throwable th4) {
                th = th4;
                byteArrayOutputStream = null;
            }
            if (z10) {
                break;
            }
        }
        if (i3 <= 0) {
            g.f16841q = 0;
            return;
        }
        g.f16841q++;
        g gVar3 = this.f16851b;
        gVar3.j = null;
        gVar3.a(false);
    }
}
