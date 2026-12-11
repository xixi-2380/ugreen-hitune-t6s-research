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
class m implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f16859a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ g f16860b;

    public m(g gVar, String str) {
        this.f16860b = gVar;
        this.f16859a = str;
    }

    /* JADX WARN: Code duplicated, block: B:106:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:120:0x01ab A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:122:0x01b4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:124:0x01d8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:126:0x018b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:130:0x01c6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:135:0x01cf A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:137:0x0182 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:152:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:153:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:155:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:80:0x017d  */
    /* JADX WARN: Code duplicated, block: B:93:0x01a6  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v12 */
    /* JADX WARN: Type inference failed for: r12v13 */
    /* JADX WARN: Type inference failed for: r12v15 */
    /* JADX WARN: Type inference failed for: r12v16 */
    /* JADX WARN: Type inference failed for: r12v18 */
    /* JADX WARN: Type inference failed for: r12v19 */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v26 */
    /* JADX WARN: Type inference failed for: r12v27 */
    /* JADX WARN: Type inference failed for: r12v28 */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r12v7, types: [java.io.ByteArrayOutputStream] */
    @Override // java.lang.Runnable
    public void run() throws Throwable {
        InputStream inputStream;
        OutputStream outputStream;
        ByteArrayOutputStream byteArrayOutputStream;
        HttpsURLConnection httpsURLConnection;
        ?? r12;
        this.f16860b.b();
        this.f16860b.f16842h = this.f16859a;
        HttpsURLConnection httpsURLConnection2 = null;
        InputStream inputStream2 = null;
        try {
            try {
                try {
                    StringBuffer stringBuffer = new StringBuffer();
                    httpsURLConnection = (HttpsURLConnection) new URL(this.f16860b.f16842h).openConnection();
                    try {
                        httpsURLConnection.setInstanceFollowRedirects(false);
                        httpsURLConnection.setDoOutput(true);
                        httpsURLConnection.setDoInput(true);
                        httpsURLConnection.setConnectTimeout(a.f16787a);
                        httpsURLConnection.setReadTimeout(a.f16788b);
                        httpsURLConnection.setRequestMethod("POST");
                        httpsURLConnection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded; charset=utf-8");
                        httpsURLConnection.setRequestProperty("Accept-Encoding", "gzip");
                        String str = o.aw;
                        if (str != null) {
                            httpsURLConnection.setRequestProperty("bd-loc-android", str);
                        }
                        for (Map.Entry<String, Object> entry : this.f16860b.k.entrySet()) {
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
                                    ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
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
                                        this.f16860b.j = new String(byteArrayOutputStream2.toByteArray(), "utf-8");
                                        this.f16860b.a(true);
                                        inputStream2 = inputStream;
                                        r12 = byteArrayOutputStream2;
                                    } catch (Error e10) {
                                        e = e10;
                                        r12 = byteArrayOutputStream2;
                                        e.printStackTrace();
                                        Log.i("baidu_location_service", "https NetworkCommunicationError!");
                                        g gVar = this.f16860b;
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
                                        if (r12 == 0) {
                                            return;
                                        }
                                    } catch (Exception e11) {
                                        e = e11;
                                        r12 = byteArrayOutputStream2;
                                        e.printStackTrace();
                                        Log.i("baidu_location_service", "https NetworkCommunicationException!");
                                        g gVar2 = this.f16860b;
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
                                        if (r12 == 0) {
                                            return;
                                        }
                                    }
                                } catch (Error e12) {
                                    e = e12;
                                    r12 = 0;
                                } catch (Exception e13) {
                                    e = e13;
                                    r12 = 0;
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
                                g gVar3 = this.f16860b;
                                gVar3.j = null;
                                gVar3.a(false);
                                r12 = 0;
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
                            if (r12 == 0) {
                                return;
                            }
                        } catch (Error e14) {
                            e = e14;
                            inputStream = null;
                            r12 = 0;
                        } catch (Exception e15) {
                            e = e15;
                            inputStream = null;
                            r12 = 0;
                        } catch (Throwable th2) {
                            th = th2;
                            inputStream = null;
                            byteArrayOutputStream = null;
                        }
                    } catch (Error e16) {
                        e = e16;
                        inputStream = null;
                        outputStream = null;
                        r12 = outputStream;
                        e.printStackTrace();
                        Log.i("baidu_location_service", "https NetworkCommunicationError!");
                        g gVar4 = this.f16860b;
                        gVar4.j = null;
                        gVar4.a(false);
                        if (httpsURLConnection != null) {
                            httpsURLConnection.disconnect();
                        }
                        if (outputStream != null) {
                            outputStream.close();
                        }
                        if (inputStream != null) {
                            inputStream.close();
                        }
                        if (r12 == 0) {
                            return;
                        }
                        r12.close();
                    } catch (Exception e17) {
                        e = e17;
                        inputStream = null;
                        outputStream = null;
                        r12 = outputStream;
                        e.printStackTrace();
                        Log.i("baidu_location_service", "https NetworkCommunicationException!");
                        g gVar5 = this.f16860b;
                        gVar5.j = null;
                        gVar5.a(false);
                        if (httpsURLConnection != null) {
                            httpsURLConnection.disconnect();
                        }
                        if (outputStream != null) {
                            outputStream.close();
                        }
                        if (inputStream != null) {
                            inputStream.close();
                        }
                        if (r12 == 0) {
                            return;
                        }
                        r12.close();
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
                httpsURLConnection = null;
                outputStream = null;
            } catch (Exception e19) {
                e = e19;
                inputStream = null;
                httpsURLConnection = null;
                outputStream = null;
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
            r12.close();
        } catch (Exception unused10) {
            Log.d("baidu_location_service", "close baos IOException!");
        }
    }
}
