package com.baidu.location.e;

import android.text.TextUtils;
import android.util.Log;
import io.netty.handler.codec.http.HttpHeaders;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.URL;
import java.util.Map;
import java.util.zip.GZIPInputStream;
import javax.net.ssl.HttpsURLConnection;

/* JADX INFO: loaded from: classes.dex */
class j implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f16853a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ boolean f16854b;
    final /* synthetic */ g c;

    public j(g gVar, String str, boolean z10) {
        this.c = gVar;
        this.f16853a = str;
        this.f16854b = z10;
    }

    /* JADX WARN: Code duplicated, block: B:109:0x01cf A[Catch: Exception -> 0x01a9, TRY_ENTER, TRY_LEAVE, TryCatch #4 {Exception -> 0x01a9, blocks: (B:91:0x01a5, B:109:0x01cf), top: B:139:0x01a5 }] */
    /* JADX WARN: Code duplicated, block: B:113:0x01d6 A[LOOP:0: B:3:0x001a->B:113:0x01d6, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:115:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:130:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:131:0x020c  */
    /* JADX WARN: Code duplicated, block: B:137:0x01ea A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:139:0x01a5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:141:0x01f3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:145:0x019c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:147:0x01e1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:149:0x01c6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:151:0x0193 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:157:0x01bd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:170:0x01fb A[EDGE_INSN: B:170:0x01fb->B:129:0x01fb BREAK  A[LOOP:0: B:3:0x001a->B:113:0x01d6], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:173:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:81:0x018e  */
    /* JADX WARN: Code duplicated, block: B:99:0x01b8  */
    @Override // java.lang.Runnable
    public void run() throws Throwable {
        OutputStream outputStream;
        OutputStream outputStream2;
        ByteArrayOutputStream byteArrayOutputStream;
        InputStream inputStream;
        InputStream inputStream2;
        boolean z10;
        g gVar = this.c;
        gVar.f16842h = d.c;
        gVar.b();
        HttpsURLConnection httpsURLConnection = null;
        for (int i3 = this.c.f16843i; i3 > 0; i3--) {
            try {
                URL url = new URL(this.c.f16842h);
                StringBuffer stringBuffer = new StringBuffer();
                for (Map.Entry<String, Object> entry : this.c.k.entrySet()) {
                    stringBuffer.append(entry.getKey());
                    stringBuffer.append("=");
                    stringBuffer.append(entry.getValue());
                    stringBuffer.append("&");
                }
                if (stringBuffer.length() > 0) {
                    stringBuffer.deleteCharAt(stringBuffer.length() - 1);
                }
                HttpsURLConnection httpsURLConnection2 = (HttpsURLConnection) url.openConnection();
                try {
                    httpsURLConnection2.setRequestMethod("POST");
                    httpsURLConnection2.setDoInput(true);
                    httpsURLConnection2.setDoOutput(true);
                    httpsURLConnection2.setUseCaches(false);
                    httpsURLConnection2.setConnectTimeout(a.f16787a);
                    httpsURLConnection2.setReadTimeout(a.f16787a);
                    httpsURLConnection2.setRequestProperty("Content-Type", "application/x-www-form-urlencoded; charset=utf-8");
                    httpsURLConnection2.setRequestProperty(HttpHeaders.Names.ACCEPT_CHARSET, "UTF-8");
                    httpsURLConnection2.setRequestProperty("Accept-Encoding", "gzip");
                    String str = o.aw;
                    if (str != null) {
                        httpsURLConnection2.setRequestProperty("bd-loc-android", str);
                    }
                    if (!TextUtils.isEmpty(this.f16853a)) {
                        httpsURLConnection2.setRequestProperty("Host", this.f16853a);
                    }
                    OutputStream outputStream3 = httpsURLConnection2.getOutputStream();
                    try {
                        outputStream3.write(stringBuffer.toString().getBytes());
                        outputStream3.flush();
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
                                    this.c.j = new String(byteArrayOutputStream.toByteArray(), "utf-8");
                                    if (this.f16854b) {
                                        this.c.f16845m = byteArrayOutputStream.toByteArray();
                                    }
                                    this.c.a(true);
                                    z10 = true;
                                } catch (Error unused) {
                                    outputStream = outputStream3;
                                    httpsURLConnection = httpsURLConnection2;
                                    try {
                                        Log.d("baidu_location_service", "NetworkCommunicationError!");
                                        if (httpsURLConnection != null) {
                                            httpsURLConnection.disconnect();
                                        }
                                        if (outputStream != null) {
                                            try {
                                                outputStream.close();
                                            } catch (Exception unused2) {
                                                Log.d("baidu_location_service", "close os IOException!");
                                            }
                                        }
                                        if (inputStream2 != null) {
                                            try {
                                                inputStream2.close();
                                            } catch (Exception unused3) {
                                                Log.d("baidu_location_service", "close is IOException!");
                                            }
                                        }
                                        if (byteArrayOutputStream != null) {
                                            try {
                                                byteArrayOutputStream.close();
                                            } catch (Exception unused4) {
                                                Log.d("baidu_location_service", "close baos IOException!");
                                            }
                                        }
                                        z10 = false;
                                    } catch (Throwable th) {
                                        th = th;
                                        inputStream = inputStream2;
                                        if (httpsURLConnection != null) {
                                            httpsURLConnection.disconnect();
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
                                        if (byteArrayOutputStream == null) {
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
                                } catch (Exception unused8) {
                                    outputStream2 = outputStream3;
                                    httpsURLConnection = httpsURLConnection2;
                                    Log.d("baidu_location_service", "NetworkCommunicationException!");
                                    if (httpsURLConnection != null) {
                                        httpsURLConnection.disconnect();
                                    }
                                    if (outputStream2 != null) {
                                        try {
                                            outputStream2.close();
                                        } catch (Exception unused9) {
                                            Log.d("baidu_location_service", "close os IOException!");
                                        }
                                    }
                                    if (inputStream2 != null) {
                                        try {
                                            inputStream2.close();
                                        } catch (Exception unused10) {
                                            Log.d("baidu_location_service", "close is IOException!");
                                        }
                                    }
                                    if (byteArrayOutputStream != null) {
                                        byteArrayOutputStream.close();
                                    }
                                    z10 = false;
                                } catch (Throwable th2) {
                                    th = th2;
                                    outputStream = outputStream3;
                                    httpsURLConnection = httpsURLConnection2;
                                    inputStream = inputStream2;
                                    if (httpsURLConnection != null) {
                                        httpsURLConnection.disconnect();
                                    }
                                    if (outputStream != null) {
                                        outputStream.close();
                                    }
                                    if (inputStream != null) {
                                        inputStream.close();
                                    }
                                    if (byteArrayOutputStream == null) {
                                        throw th;
                                    }
                                    byteArrayOutputStream.close();
                                    throw th;
                                }
                            } catch (Error unused11) {
                                outputStream = outputStream3;
                                httpsURLConnection = httpsURLConnection2;
                                byteArrayOutputStream = null;
                                Log.d("baidu_location_service", "NetworkCommunicationError!");
                                if (httpsURLConnection != null) {
                                    httpsURLConnection.disconnect();
                                }
                                if (outputStream != null) {
                                    outputStream.close();
                                }
                                if (inputStream2 != null) {
                                    inputStream2.close();
                                }
                                if (byteArrayOutputStream != null) {
                                    byteArrayOutputStream.close();
                                }
                                z10 = false;
                                if (z10) {
                                    break;
                                    if (i3 > 0) {
                                        g.f16841q = 0;
                                        return;
                                    }
                                    g.f16841q++;
                                    g gVar2 = this.c;
                                    gVar2.j = null;
                                    gVar2.a(false);
                                }
                            } catch (Exception unused12) {
                                outputStream2 = outputStream3;
                                httpsURLConnection = httpsURLConnection2;
                                byteArrayOutputStream = null;
                                Log.d("baidu_location_service", "NetworkCommunicationException!");
                                if (httpsURLConnection != null) {
                                    httpsURLConnection.disconnect();
                                }
                                if (outputStream2 != null) {
                                    outputStream2.close();
                                }
                                if (inputStream2 != null) {
                                    inputStream2.close();
                                }
                                if (byteArrayOutputStream != null) {
                                    byteArrayOutputStream.close();
                                }
                                z10 = false;
                                if (z10) {
                                    break;
                                    if (i3 > 0) {
                                        g.f16841q = 0;
                                        return;
                                    }
                                    g.f16841q++;
                                    g gVar3 = this.c;
                                    gVar3.j = null;
                                    gVar3.a(false);
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                outputStream = outputStream3;
                                httpsURLConnection = httpsURLConnection2;
                                inputStream = inputStream2;
                                byteArrayOutputStream = null;
                                if (httpsURLConnection != null) {
                                    httpsURLConnection.disconnect();
                                }
                                if (outputStream != null) {
                                    outputStream.close();
                                }
                                if (inputStream != null) {
                                    inputStream.close();
                                }
                                if (byteArrayOutputStream == null) {
                                    throw th;
                                }
                                byteArrayOutputStream.close();
                                throw th;
                            }
                        } else {
                            z10 = false;
                            inputStream2 = null;
                            byteArrayOutputStream = null;
                        }
                        httpsURLConnection2.disconnect();
                        try {
                            outputStream3.close();
                        } catch (Exception unused13) {
                            Log.d("baidu_location_service", "close os IOException!");
                        }
                        if (inputStream2 != null) {
                            try {
                                inputStream2.close();
                            } catch (Exception unused14) {
                                Log.d("baidu_location_service", "close is IOException!");
                            }
                        }
                        if (byteArrayOutputStream != null) {
                            try {
                                byteArrayOutputStream.close();
                            } catch (Exception unused15) {
                                Log.d("baidu_location_service", "close baos IOException!");
                            }
                        }
                        httpsURLConnection = httpsURLConnection2;
                    } catch (Error unused16) {
                        outputStream = outputStream3;
                        httpsURLConnection = httpsURLConnection2;
                        inputStream2 = null;
                        byteArrayOutputStream = null;
                        Log.d("baidu_location_service", "NetworkCommunicationError!");
                        if (httpsURLConnection != null) {
                            httpsURLConnection.disconnect();
                        }
                        if (outputStream != null) {
                            outputStream.close();
                        }
                        if (inputStream2 != null) {
                            inputStream2.close();
                        }
                        if (byteArrayOutputStream != null) {
                            byteArrayOutputStream.close();
                        }
                        z10 = false;
                        if (z10) {
                            break;
                            if (i3 > 0) {
                                g.f16841q = 0;
                                return;
                            }
                            g.f16841q++;
                            g gVar4 = this.c;
                            gVar4.j = null;
                            gVar4.a(false);
                        }
                    } catch (Exception unused17) {
                        outputStream2 = outputStream3;
                        httpsURLConnection = httpsURLConnection2;
                        inputStream2 = null;
                        byteArrayOutputStream = null;
                        Log.d("baidu_location_service", "NetworkCommunicationException!");
                        if (httpsURLConnection != null) {
                            httpsURLConnection.disconnect();
                        }
                        if (outputStream2 != null) {
                            outputStream2.close();
                        }
                        if (inputStream2 != null) {
                            inputStream2.close();
                        }
                        if (byteArrayOutputStream != null) {
                            byteArrayOutputStream.close();
                        }
                        z10 = false;
                        if (z10) {
                            break;
                            if (i3 > 0) {
                                g.f16841q = 0;
                                return;
                            }
                            g.f16841q++;
                            g gVar5 = this.c;
                            gVar5.j = null;
                            gVar5.a(false);
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        outputStream = outputStream3;
                        httpsURLConnection = httpsURLConnection2;
                        byteArrayOutputStream = null;
                        inputStream = null;
                        if (httpsURLConnection != null) {
                            httpsURLConnection.disconnect();
                        }
                        if (outputStream != null) {
                            outputStream.close();
                        }
                        if (inputStream != null) {
                            inputStream.close();
                        }
                        if (byteArrayOutputStream == null) {
                            throw th;
                        }
                        byteArrayOutputStream.close();
                        throw th;
                    }
                } catch (Error unused18) {
                    httpsURLConnection = httpsURLConnection2;
                    outputStream = null;
                    inputStream2 = null;
                    byteArrayOutputStream = null;
                    Log.d("baidu_location_service", "NetworkCommunicationError!");
                    if (httpsURLConnection != null) {
                        httpsURLConnection.disconnect();
                    }
                    if (outputStream != null) {
                        outputStream.close();
                    }
                    if (inputStream2 != null) {
                        inputStream2.close();
                    }
                    if (byteArrayOutputStream != null) {
                        byteArrayOutputStream.close();
                    }
                    z10 = false;
                    if (z10) {
                        break;
                        if (i3 > 0) {
                            g.f16841q = 0;
                            return;
                        }
                        g.f16841q++;
                        g gVar6 = this.c;
                        gVar6.j = null;
                        gVar6.a(false);
                    }
                } catch (Exception unused19) {
                    httpsURLConnection = httpsURLConnection2;
                    outputStream2 = null;
                    inputStream2 = null;
                    byteArrayOutputStream = null;
                    Log.d("baidu_location_service", "NetworkCommunicationException!");
                    if (httpsURLConnection != null) {
                        httpsURLConnection.disconnect();
                    }
                    if (outputStream2 != null) {
                        outputStream2.close();
                    }
                    if (inputStream2 != null) {
                        inputStream2.close();
                    }
                    if (byteArrayOutputStream != null) {
                        byteArrayOutputStream.close();
                    }
                    z10 = false;
                    if (z10) {
                        break;
                        if (i3 > 0) {
                            g.f16841q = 0;
                            return;
                        }
                        g.f16841q++;
                        g gVar7 = this.c;
                        gVar7.j = null;
                        gVar7.a(false);
                    }
                } catch (Throwable th5) {
                    th = th5;
                    httpsURLConnection = httpsURLConnection2;
                    outputStream = null;
                    byteArrayOutputStream = null;
                    inputStream = null;
                    if (httpsURLConnection != null) {
                        httpsURLConnection.disconnect();
                    }
                    if (outputStream != null) {
                        outputStream.close();
                    }
                    if (inputStream != null) {
                        inputStream.close();
                    }
                    if (byteArrayOutputStream == null) {
                        throw th;
                    }
                    byteArrayOutputStream.close();
                    throw th;
                }
            } catch (Error unused20) {
            } catch (Exception unused21) {
            } catch (Throwable th6) {
                th = th6;
            }
            if (z10) {
                break;
            }
        }
        if (i3 > 0) {
            g.f16841q = 0;
            return;
        }
        g.f16841q++;
        g gVar8 = this.c;
        gVar8.j = null;
        gVar8.a(false);
    }
}
