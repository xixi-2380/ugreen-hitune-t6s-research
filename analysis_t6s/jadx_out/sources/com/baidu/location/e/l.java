package com.baidu.location.e;

import android.util.Log;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.URL;
import java.util.Map;
import java.util.zip.GZIPInputStream;
import javax.net.ssl.HttpsURLConnection;

/* JADX INFO: loaded from: classes.dex */
class l extends Thread {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f16857a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ g f16858b;

    public l(g gVar, String str) {
        this.f16858b = gVar;
        this.f16857a = str;
    }

    /* JADX WARN: Code duplicated, block: B:104:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:118:0x01e7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:124:0x01d5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:128:0x01de A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:153:? A[SYNTHETIC] */
    @Override // java.lang.Thread, java.lang.Runnable
    public void run() throws Throwable {
        InputStream inputStream;
        OutputStream outputStream;
        ByteArrayOutputStream byteArrayOutputStream;
        HttpsURLConnection httpsURLConnection;
        ByteArrayOutputStream byteArrayOutputStream2;
        this.f16858b.b();
        this.f16858b.f16842h = this.f16857a;
        HttpsURLConnection httpsURLConnection2 = null;
        InputStream inputStream2 = null;
        try {
            try {
                HttpsURLConnection.setDefaultSSLSocketFactory(o.k());
                StringBuffer stringBuffer = new StringBuffer();
                URL url = new URL(this.f16858b.f16842h);
                httpsURLConnection = (HttpsURLConnection) url.openConnection();
                try {
                    httpsURLConnection.setInstanceFollowRedirects(false);
                    httpsURLConnection.setDoOutput(true);
                    httpsURLConnection.setDoInput(true);
                    httpsURLConnection.setConnectTimeout(a.f16787a);
                    httpsURLConnection.setReadTimeout(a.f16788b);
                    httpsURLConnection.setRequestMethod("POST");
                    httpsURLConnection.setHostnameVerifier(new g.a(url));
                    httpsURLConnection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded; charset=utf-8");
                    httpsURLConnection.setRequestProperty("Accept-Encoding", "gzip");
                    String str = o.aw;
                    if (str != null) {
                        httpsURLConnection.setRequestProperty("bd-loc-android", str);
                    }
                    for (Map.Entry<String, Object> entry : this.f16858b.k.entrySet()) {
                        stringBuffer.append(entry.getKey());
                        stringBuffer.append("=");
                        stringBuffer.append(entry.getValue());
                        stringBuffer.append("&");
                    }
                    if (stringBuffer.length() > 0) {
                        stringBuffer.deleteCharAt(stringBuffer.length() - 1);
                    }
                    outputStream = httpsURLConnection.getOutputStream();
                    try {
                        outputStream.write(stringBuffer.toString().getBytes());
                        outputStream.flush();
                        if (httpsURLConnection.getResponseCode() == 200) {
                            inputStream = httpsURLConnection.getInputStream();
                            try {
                                String contentEncoding = httpsURLConnection.getContentEncoding();
                                if (contentEncoding != null && contentEncoding.contains("gzip")) {
                                    inputStream = new GZIPInputStream(new BufferedInputStream(inputStream));
                                }
                                byteArrayOutputStream2 = new ByteArrayOutputStream();
                                try {
                                    byte[] bArr = new byte[1024];
                                    while (true) {
                                        int i3 = inputStream.read(bArr);
                                        if (i3 == -1) {
                                            break;
                                        } else {
                                            byteArrayOutputStream2.write(bArr, 0, i3);
                                        }
                                    }
                                    this.f16858b.j = new String(byteArrayOutputStream2.toByteArray(), "utf-8");
                                    this.f16858b.a(true);
                                    inputStream2 = inputStream;
                                } catch (Error e10) {
                                    e = e10;
                                    e.printStackTrace();
                                    Log.i("baidu_location_service", "https NetworkCommunicationError!");
                                    g gVar = this.f16858b;
                                    gVar.j = null;
                                    gVar.a(false);
                                    if (httpsURLConnection != null) {
                                        httpsURLConnection.disconnect();
                                    }
                                    if (outputStream != null) {
                                        try {
                                            outputStream.close();
                                        } catch (Exception unused) {
                                            Log.d("baidu_location_service", "close os IOException!");
                                        }
                                    }
                                    if (inputStream != null) {
                                        try {
                                            inputStream.close();
                                        } catch (Exception unused2) {
                                            Log.d("baidu_location_service", "close is IOException!");
                                        }
                                    }
                                    if (byteArrayOutputStream2 == null) {
                                        return;
                                    }
                                } catch (Exception e11) {
                                    e = e11;
                                    e.printStackTrace();
                                    Log.i("baidu_location_service", "https NetworkCommunicationException!");
                                    g gVar2 = this.f16858b;
                                    gVar2.j = null;
                                    gVar2.a(false);
                                    if (httpsURLConnection != null) {
                                        httpsURLConnection.disconnect();
                                    }
                                    if (outputStream != null) {
                                        try {
                                            outputStream.close();
                                        } catch (Exception unused3) {
                                            Log.d("baidu_location_service", "close os IOException!");
                                        }
                                    }
                                    if (inputStream != null) {
                                        try {
                                            inputStream.close();
                                        } catch (Exception unused4) {
                                            Log.d("baidu_location_service", "close is IOException!");
                                        }
                                    }
                                    if (byteArrayOutputStream2 == null) {
                                        return;
                                    }
                                }
                            } catch (Error e12) {
                                e = e12;
                                byteArrayOutputStream2 = null;
                            } catch (Exception e13) {
                                e = e13;
                                byteArrayOutputStream2 = null;
                            } catch (Throwable th) {
                                th = th;
                                byteArrayOutputStream = null;
                                httpsURLConnection2 = httpsURLConnection;
                                if (httpsURLConnection2 != null) {
                                    httpsURLConnection2.disconnect();
                                }
                                if (outputStream != null) {
                                    try {
                                        outputStream.close();
                                    } catch (Exception unused5) {
                                        Log.d("baidu_location_service", "close os IOException!");
                                    }
                                }
                                if (inputStream != null) {
                                    try {
                                        inputStream.close();
                                    } catch (Exception unused6) {
                                        Log.d("baidu_location_service", "close is IOException!");
                                    }
                                }
                                if (byteArrayOutputStream != null) {
                                    throw th;
                                }
                                try {
                                    byteArrayOutputStream.close();
                                    throw th;
                                } catch (Exception unused7) {
                                    Log.d("baidu_location_service", "close baos IOException!");
                                    throw th;
                                }
                            }
                        } else {
                            g gVar3 = this.f16858b;
                            gVar3.j = null;
                            gVar3.a(false);
                            byteArrayOutputStream2 = null;
                        }
                        httpsURLConnection.disconnect();
                        try {
                            outputStream.close();
                        } catch (Exception unused8) {
                            Log.d("baidu_location_service", "close os IOException!");
                        }
                        if (inputStream2 != null) {
                            try {
                                inputStream2.close();
                            } catch (Exception unused9) {
                                Log.d("baidu_location_service", "close is IOException!");
                            }
                        }
                        if (byteArrayOutputStream2 == null) {
                            return;
                        }
                    } catch (Error e14) {
                        e = e14;
                        inputStream = null;
                        byteArrayOutputStream2 = null;
                    } catch (Exception e15) {
                        e = e15;
                        inputStream = null;
                        byteArrayOutputStream2 = null;
                    } catch (Throwable th2) {
                        th = th2;
                        inputStream = null;
                        byteArrayOutputStream = null;
                    }
                } catch (Error e16) {
                    e = e16;
                    inputStream = null;
                    outputStream = null;
                    byteArrayOutputStream2 = null;
                } catch (Exception e17) {
                    e = e17;
                    inputStream = null;
                    outputStream = null;
                    byteArrayOutputStream2 = null;
                } catch (Throwable th3) {
                    th = th3;
                    inputStream = null;
                    outputStream = null;
                    byteArrayOutputStream = null;
                }
            } catch (Throwable th4) {
                th = th4;
            }
        } catch (Error e18) {
            e = e18;
            inputStream = null;
            outputStream = null;
            httpsURLConnection = null;
            byteArrayOutputStream2 = null;
        } catch (Exception e19) {
            e = e19;
            inputStream = null;
            outputStream = null;
            httpsURLConnection = null;
            byteArrayOutputStream2 = null;
        } catch (Throwable th5) {
            th = th5;
            inputStream = null;
            outputStream = null;
            byteArrayOutputStream = null;
            if (httpsURLConnection2 != null) {
                httpsURLConnection2.disconnect();
            }
            if (outputStream != null) {
                outputStream.close();
            }
            if (inputStream != null) {
                inputStream.close();
            }
            if (byteArrayOutputStream != null) {
                throw th;
            }
            byteArrayOutputStream.close();
            throw th;
        }
        try {
            byteArrayOutputStream2.close();
        } catch (Exception unused10) {
            Log.d("baidu_location_service", "close baos IOException!");
        }
    }
}
