package com.baidu.location.e;

import android.util.Log;
import io.netty.handler.codec.http.HttpHeaders;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.net.URL;
import java.util.zip.GZIPInputStream;
import javax.net.ssl.HttpsURLConnection;

/* JADX INFO: loaded from: classes.dex */
class i implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ g f16852a;

    public i(g gVar) {
        this.f16852a = gVar;
    }

    /* JADX WARN: Code duplicated, block: B:114:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:0x0115  */
    /* JADX WARN: Code duplicated, block: B:93:0x011a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:99:0x0124 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // java.lang.Runnable
    public void run() throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream;
        InputStream inputStream;
        boolean z10;
        InputStream inputStream2;
        g gVar = this.f16852a;
        gVar.f16842h = d.c;
        gVar.b();
        int i3 = this.f16852a.f16843i;
        InputStream inputStream3 = null;
        HttpsURLConnection httpsURLConnection = null;
        while (i3 > 0) {
            try {
                HttpsURLConnection httpsURLConnection2 = (HttpsURLConnection) new URL(this.f16852a.f16842h).openConnection();
                try {
                    httpsURLConnection2.setRequestMethod("GET");
                    httpsURLConnection2.setDoInput(true);
                    httpsURLConnection2.setDoOutput(true);
                    httpsURLConnection2.setUseCaches(false);
                    httpsURLConnection2.setConnectTimeout(a.f16787a);
                    httpsURLConnection2.setReadTimeout(a.f16787a);
                    httpsURLConnection2.setRequestProperty("Content-Type", "application/x-www-form-urlencoded; charset=utf-8");
                    httpsURLConnection2.setRequestProperty(HttpHeaders.Names.ACCEPT_CHARSET, "UTF-8");
                    String str = o.aw;
                    if (str != null) {
                        httpsURLConnection2.setRequestProperty("bd-loc-android", str);
                    }
                    if (httpsURLConnection2.getResponseCode() == 200) {
                        inputStream2 = httpsURLConnection2.getInputStream();
                        try {
                            String contentEncoding = httpsURLConnection2.getContentEncoding();
                            if (contentEncoding != null && contentEncoding.contains("gzip")) {
                                inputStream2 = new GZIPInputStream(new BufferedInputStream(inputStream2));
                            }
                            byteArrayOutputStream = new ByteArrayOutputStream();
                            try {
                                byte[] bArr = new byte[1024];
                                while (true) {
                                    int i10 = inputStream2.read(bArr);
                                    if (i10 == -1) {
                                        break;
                                    } else {
                                        byteArrayOutputStream.write(bArr, 0, i10);
                                    }
                                }
                                inputStream2.close();
                                byteArrayOutputStream.close();
                                this.f16852a.j = new String(byteArrayOutputStream.toByteArray(), "utf-8");
                                this.f16852a.a(true);
                                httpsURLConnection2.disconnect();
                                z10 = true;
                            } catch (Exception unused) {
                                inputStream = inputStream2;
                                httpsURLConnection = httpsURLConnection2;
                                try {
                                    Log.d("baidu_location_service", "NetworkCommunicationException!");
                                    if (httpsURLConnection != null) {
                                        httpsURLConnection.disconnect();
                                    }
                                    if (inputStream != null) {
                                        try {
                                            inputStream.close();
                                        } catch (Exception e10) {
                                            e10.printStackTrace();
                                        }
                                    }
                                    if (byteArrayOutputStream != null) {
                                        try {
                                            byteArrayOutputStream.close();
                                        } catch (Exception e11) {
                                            e11.printStackTrace();
                                        }
                                    }
                                    z10 = false;
                                } catch (Throwable th) {
                                    th = th;
                                    inputStream3 = inputStream;
                                    if (httpsURLConnection != null) {
                                        httpsURLConnection.disconnect();
                                    }
                                    if (inputStream3 != null) {
                                        try {
                                            inputStream3.close();
                                        } catch (Exception e12) {
                                            e12.printStackTrace();
                                        }
                                    }
                                    if (byteArrayOutputStream != null) {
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
                            } catch (Throwable th2) {
                                th = th2;
                                inputStream3 = inputStream2;
                                httpsURLConnection = httpsURLConnection2;
                                if (httpsURLConnection != null) {
                                    httpsURLConnection.disconnect();
                                }
                                if (inputStream3 != null) {
                                    inputStream3.close();
                                }
                                if (byteArrayOutputStream != null) {
                                    throw th;
                                }
                                byteArrayOutputStream.close();
                                throw th;
                            }
                        } catch (Exception unused2) {
                            inputStream = inputStream2;
                            httpsURLConnection = httpsURLConnection2;
                            byteArrayOutputStream = null;
                        } catch (Throwable th3) {
                            th = th3;
                            byteArrayOutputStream = null;
                        }
                    } else {
                        httpsURLConnection2.disconnect();
                        inputStream2 = null;
                        byteArrayOutputStream = null;
                        z10 = false;
                    }
                    httpsURLConnection2.disconnect();
                    if (inputStream2 != null) {
                        try {
                            inputStream2.close();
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
                    byteArrayOutputStream = null;
                    httpsURLConnection = httpsURLConnection2;
                    inputStream = null;
                } catch (Throwable th4) {
                    th = th4;
                    byteArrayOutputStream = null;
                }
            } catch (Exception unused4) {
                inputStream = null;
                byteArrayOutputStream = null;
            } catch (Throwable th5) {
                th = th5;
                byteArrayOutputStream = null;
            }
            if (z10) {
                break;
            } else {
                i3--;
            }
        }
        if (i3 > 0) {
            g.f16841q = 0;
            return;
        }
        g.f16841q++;
        g gVar2 = this.f16852a;
        gVar2.j = null;
        gVar2.a(false);
    }
}
