package com.baidu.mapsdkplatform.comapi.b.a;

import android.content.Context;
import android.os.Build;
import androidx.appcompat.widget.d1;
import androidx.compose.foundation.text.o;
import com.baidu.location.LocationClientOption;
import com.baidu.mapapi.NetworkUtil;
import com.baidu.mapsdkplatform.comapi.util.SyncSysInfo;
import com.baidu.mapsdkplatform.comapi.util.h;
import com.baidu.mapsdkplatform.comapi.util.i;
import com.baidu.mapsdkplatform.comjni.util.JNIHandler;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLDecoder;
import java.util.zip.GZIPOutputStream;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static String f18072a = "";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static String f18073b = "";
    private static String c = "";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Context f18074d;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final c f18075a = new c();
    }

    private void d() {
        if (h.a().b() == null) {
            return;
        }
        String strB = h.a().b().b();
        if (strB.isEmpty()) {
            return;
        }
        String strP = d1.p(File.separator, "crash", o.w(strB));
        File file = new File(strP);
        if (file.exists()) {
            f18072a = strP;
        } else if (file.mkdir()) {
            f18072a = strP;
        } else {
            f18072a = strB;
        }
    }

    private void e() {
        String str;
        String str2 = f18072a;
        if (str2 == null || str2.isEmpty() || (str = f18073b) == null || str.isEmpty()) {
            return;
        }
        String str3 = f18072a + File.separator + f18073b;
        com.baidu.mapsdkplatform.comapi.b.a.a.a().a(str3);
        JNIHandler.registerNativeHandler(str3);
    }

    private void f() {
        if (NetworkUtil.isNetworkAvailable(this.f18074d)) {
            new Thread(new d(this)).start();
        }
    }

    private HttpURLConnection g() {
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL("https://api.map.baidu.com/lbs_sdkcc/report").openConnection();
            httpURLConnection.setDoOutput(true);
            httpURLConnection.setUseCaches(false);
            httpURLConnection.setRequestMethod("POST");
            httpURLConnection.setRequestProperty("Connection", "keep-alive");
            httpURLConnection.setRequestProperty("Content-Type", "multipart/form-data; boundary=bd_map_sdk_cc");
            httpURLConnection.setRequestProperty("Cache-Control", "no-cache");
            httpURLConnection.setRequestProperty("Content-Encoding", "gzip");
            httpURLConnection.setConnectTimeout(LocationClientOption.MIN_AUTO_NOTIFY_INTERVAL);
            return httpURLConnection;
        } catch (Exception unused) {
            return null;
        }
    }

    private StringBuilder b(File file) {
        String[] strArrSplit = file.getName().substring(0, file.getName().length() - 4).split("_");
        StringBuilder sbW = o.w("--bd_map_sdk_cc\r\nContent-Disposition: form-data; name=\"phoneinfo\"\r\n\r\n");
        sbW.append(URLDecoder.decode(SyncSysInfo.getPhoneInfo() + "&abi=" + c));
        sbW.append("\r\n--bd_map_sdk_cc\r\n");
        String str = strArrSplit[0];
        if (str != null && !str.isEmpty()) {
            sbW.append("Content-Disposition: form-data; name=\"packname\"\r\n\r\n");
            sbW.append(strArrSplit[0]);
            sbW.append("\r\n--bd_map_sdk_cc\r\n");
        }
        String str2 = strArrSplit[1];
        if (str2 != null && !str2.isEmpty()) {
            sbW.append("Content-Disposition: form-data; name=\"version\"\r\n\r\n");
            sbW.append(strArrSplit[1]);
            sbW.append("\r\n--bd_map_sdk_cc\r\n");
        }
        String str3 = strArrSplit[2];
        if (str3 != null && !str3.isEmpty()) {
            sbW.append("Content-Disposition: form-data; name=\"timestamp\"\r\n\r\n");
            sbW.append(strArrSplit[2]);
            sbW.append("\r\n--bd_map_sdk_cc\r\n");
        }
        sbW.append("Content-Disposition: form-data; name=\"os\"\r\n\r\nandroid\r\n--bd_map_sdk_cc\r\n");
        return sbW;
    }

    public static c a() {
        return a.f18075a;
    }

    public void a(Context context) {
        String[] strArr = Build.SUPPORTED_ABIS;
        if (strArr.length > 0) {
            c = strArr[0];
        }
        this.f18074d = context;
        String strP = i.p();
        if (strP.isEmpty()) {
            return;
        }
        if (strP.contains("_")) {
            strP = strP.replaceAll("_", "");
        }
        StringBuilder sbR = D0.c.r(strP, "_");
        sbR.append(i.k());
        sbR.append("_");
        f18073b = sbR.toString();
        d();
        e();
        f();
    }

    public void a(String str, String str2) {
        JNIHandler.addLog(str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(File[] fileArr) {
        int length = fileArr.length;
        for (int i3 = 0; i3 < length - 10; i3++) {
            int i10 = i3 + 10;
            File file = fileArr[i10];
            if (file != null && file.exists()) {
                fileArr[i10].delete();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:112:0x00fc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:128:? A[Catch: all -> 0x000f, SYNTHETIC, TRY_ENTER, TRY_LEAVE, TryCatch #11 {all -> 0x000f, blocks: (B:7:0x000b, B:46:0x00dc, B:49:0x00e3, B:50:0x00e9, B:71:0x0114, B:74:0x011b, B:76:0x0123, B:62:0x00fc, B:65:0x0103, B:67:0x010b, B:68:0x010e), top: B:110:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:94:0x010b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.io.BufferedReader] */
    public synchronized boolean a(File file) {
        HttpURLConnection httpURLConnectionG;
        InputStream inputStream;
        ?? r5;
        ?? r8;
        BufferedReader bufferedReader;
        BufferedReader bufferedReader2;
        OutputStream outputStream = null;
        BufferedReader bufferedReader3 = null;
        OutputStream outputStream2 = null;
        try {
            try {
                httpURLConnectionG = g();
                if (httpURLConnectionG == null) {
                    if (httpURLConnectionG != null) {
                        try {
                            httpURLConnectionG.disconnect();
                        } catch (Exception unused) {
                        }
                    }
                    return false;
                }
                try {
                    httpURLConnectionG.connect();
                    OutputStream outputStream3 = httpURLConnectionG.getOutputStream();
                    try {
                        outputStream3.write(a(b(file).toString().getBytes()));
                        outputStream3.write(a("--bd_map_sdk_cc\r\nContent-Disposition: form-data; name=\"file\"; filename=\"c.txt\"\r\n\r\n".getBytes()));
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream((int) file.length());
                        DataInputStream dataInputStream = new DataInputStream(new FileInputStream(file));
                        byte[] bArr = new byte[1024];
                        while (true) {
                            int i3 = dataInputStream.read(bArr);
                            if (i3 == -1) {
                                break;
                            }
                            byteArrayOutputStream.write(bArr, 0, i3);
                            outputStream2 = outputStream3;
                            r8 = bufferedReader2;
                            if (outputStream2 != null) {
                                try {
                                    outputStream2.close();
                                } catch (Exception unused2) {
                                }
                            }
                            if (inputStream != null && r8 != 0) {
                                try {
                                    inputStream.close();
                                    r8.close();
                                } catch (Exception unused3) {
                                }
                            }
                            if (httpURLConnectionG != null) {
                                try {
                                    httpURLConnectionG.disconnect();
                                } catch (Exception unused4) {
                                }
                            }
                            return false;
                        }
                        outputStream3.write(a(byteArrayOutputStream.toByteArray()));
                        dataInputStream.close();
                        byteArrayOutputStream.close();
                        outputStream3.write(a("\r\n--bd_map_sdk_cc--\r\n".getBytes()));
                        outputStream3.flush();
                        if (httpURLConnectionG.getResponseCode() == 200) {
                            inputStream = httpURLConnectionG.getInputStream();
                            try {
                                bufferedReader2 = new BufferedReader(new InputStreamReader(inputStream));
                                try {
                                    try {
                                        StringBuffer stringBuffer = new StringBuffer();
                                        while (true) {
                                            int i10 = bufferedReader2.read();
                                            if (i10 == -1) {
                                                break;
                                            }
                                            stringBuffer.append((char) i10);
                                        }
                                        try {
                                            JSONObject jSONObject = new JSONObject(stringBuffer.toString());
                                            if (jSONObject.has("status") && jSONObject.getInt("status") == 0 && file.exists()) {
                                                file.delete();
                                            }
                                        } catch (Exception unused5) {
                                        }
                                        bufferedReader3 = bufferedReader2;
                                    } catch (Throwable th) {
                                        th = th;
                                        bufferedReader = bufferedReader2;
                                        outputStream = outputStream3;
                                        r5 = bufferedReader;
                                        if (outputStream != null) {
                                            try {
                                                outputStream.close();
                                            } catch (Exception unused6) {
                                            }
                                        }
                                        if (inputStream != null && r5 != 0) {
                                            try {
                                                inputStream.close();
                                                r5.close();
                                            } catch (Exception unused7) {
                                            }
                                        }
                                        if (httpURLConnectionG != null) {
                                            try {
                                                httpURLConnectionG.disconnect();
                                                throw th;
                                            } catch (Exception unused8) {
                                                throw th;
                                            }
                                        }
                                        throw th;
                                    }
                                } catch (Exception unused9) {
                                }
                            } catch (Exception unused10) {
                                bufferedReader2 = null;
                            } catch (Throwable th2) {
                                th = th2;
                                bufferedReader = null;
                            }
                        } else {
                            inputStream = null;
                        }
                        try {
                            outputStream3.close();
                        } catch (Exception unused11) {
                        }
                        if (inputStream != null && bufferedReader3 != null) {
                            try {
                                inputStream.close();
                                bufferedReader3.close();
                            } catch (Exception unused12) {
                            }
                        }
                        try {
                            httpURLConnectionG.disconnect();
                        } catch (Exception unused13) {
                        }
                        return true;
                    } catch (Exception unused14) {
                        inputStream = null;
                        bufferedReader2 = null;
                    } catch (Throwable th3) {
                        th = th3;
                        inputStream = null;
                        bufferedReader = null;
                    }
                } catch (Exception unused15) {
                    inputStream = null;
                    r8 = inputStream;
                } catch (Throwable th4) {
                    th = th4;
                    inputStream = null;
                    r5 = inputStream;
                    if (outputStream != null) {
                        outputStream.close();
                    }
                    if (inputStream != null) {
                        inputStream.close();
                        r5.close();
                    }
                    if (httpURLConnectionG != null) {
                        httpURLConnectionG.disconnect();
                        throw th;
                    }
                    throw th;
                }
            } catch (Throwable th5) {
                throw th5;
            }
        } catch (Exception unused16) {
            httpURLConnectionG = null;
            inputStream = null;
        } catch (Throwable th6) {
            th = th6;
            httpURLConnectionG = null;
            inputStream = null;
        }
    }

    private byte[] a(byte[] bArr) throws Exception {
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(bArr.length);
        a(byteArrayInputStream, byteArrayOutputStream);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        byteArrayOutputStream.flush();
        byteArrayOutputStream.close();
        byteArrayInputStream.close();
        return byteArray;
    }

    private void a(InputStream inputStream, OutputStream outputStream) throws Exception {
        GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(outputStream);
        byte[] bArr = new byte[1024];
        while (true) {
            int i3 = inputStream.read(bArr, 0, 1024);
            if (i3 != -1) {
                gZIPOutputStream.write(bArr, 0, i3);
            } else {
                gZIPOutputStream.flush();
                gZIPOutputStream.close();
                try {
                    outputStream.close();
                    inputStream.close();
                    return;
                } catch (Exception unused) {
                    return;
                }
            }
        }
    }
}
