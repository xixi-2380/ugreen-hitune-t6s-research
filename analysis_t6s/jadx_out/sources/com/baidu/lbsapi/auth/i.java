package com.baidu.lbsapi.auth;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.Build;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.UnsupportedEncodingException;
import java.net.InetSocketAddress;
import java.net.MalformedURLException;
import java.net.Proxy;
import java.net.URL;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;
import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f16009a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f16010b = null;
    private HashMap<String, String> c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f16011d = null;

    public i(Context context) {
        this.f16009a = context;
    }

    private HttpsURLConnection b() {
        HttpsURLConnection httpsURLConnection;
        try {
            URL url = new URL(this.f16010b);
            b.a("https URL: " + this.f16010b);
            String strA = a(this.f16009a);
            if (strA != null && !strA.equals("")) {
                b.a("checkNetwork = ".concat(strA));
                if (strA.equals("cmwap")) {
                    httpsURLConnection = (HttpsURLConnection) url.openConnection(new Proxy(Proxy.Type.HTTP, new InetSocketAddress("10.0.0.172", 80)));
                } else {
                    httpsURLConnection = strA.equals("ctwap") ? (HttpsURLConnection) url.openConnection(new Proxy(Proxy.Type.HTTP, new InetSocketAddress("10.0.0.200", 80))) : (HttpsURLConnection) url.openConnection();
                }
                httpsURLConnection.setHostnameVerifier(new j(this));
                httpsURLConnection.setDoInput(true);
                httpsURLConnection.setDoOutput(true);
                httpsURLConnection.setRequestMethod("POST");
                httpsURLConnection.setConnectTimeout(50000);
                httpsURLConnection.setReadTimeout(50000);
                return httpsURLConnection;
            }
            b.c("Current network is not available.");
            this.f16011d = ErrorMessage.a(-10, "Current network is not available.");
            return null;
        } catch (MalformedURLException e10) {
            if (b.f16000a) {
                e10.printStackTrace();
                b.a(e10.getMessage());
            }
            this.f16011d = ErrorMessage.a(-11, "Auth server could not be parsed as a URL.");
            return null;
        } catch (Exception e11) {
            if (b.f16000a) {
                e11.printStackTrace();
                b.a(e11.getMessage());
            }
            this.f16011d = ErrorMessage.a(-11, "Init httpsurlconnection failed.");
            return null;
        }
    }

    private HashMap<String, String> c(HashMap<String, String> map) {
        HashMap<String, String> map2 = new HashMap<>();
        Iterator<String> it = map.keySet().iterator();
        while (it.hasNext()) {
            String string = it.next().toString();
            map2.put(string, map.get(string));
        }
        return map2;
    }

    public String a(HashMap<String, String> map) throws Throwable {
        HashMap<String, String> mapC = c(map);
        this.c = mapC;
        this.f16010b = mapC.get("url");
        HttpsURLConnection httpsURLConnectionB = b();
        if (httpsURLConnectionB == null) {
            b.c("syncConnect failed,httpsURLConnection is null");
            return this.f16011d;
        }
        a(httpsURLConnectionB);
        return this.f16011d;
    }

    public boolean a() {
        b.a("checkNetwork start");
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) this.f16009a.getSystemService("connectivity");
            if (connectivityManager == null) {
                return false;
            }
            if (Build.VERSION.SDK_INT >= 29) {
                NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
                return networkCapabilities != null && networkCapabilities.hasCapability(12) && networkCapabilities.hasCapability(16);
            }
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            if (activeNetworkInfo == null || !activeNetworkInfo.isAvailable()) {
                return false;
            }
            b.a("checkNetwork end");
            return true;
        } catch (Exception e10) {
            if (b.f16000a) {
                e10.printStackTrace();
            }
            return false;
        }
    }

    private String a(Context context) {
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager == null) {
                return null;
            }
            if (Build.VERSION.SDK_INT >= 29) {
                NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
                if (networkCapabilities != null) {
                    boolean zHasTransport = networkCapabilities.hasTransport(1);
                    boolean zHasTransport2 = networkCapabilities.hasTransport(0);
                    boolean zHasTransport3 = networkCapabilities.hasTransport(3);
                    boolean zHasTransport4 = networkCapabilities.hasTransport(6);
                    boolean zHasTransport5 = networkCapabilities.hasTransport(4);
                    boolean zHasTransport6 = networkCapabilities.hasTransport(5);
                    if (zHasTransport) {
                        return "WIFI";
                    }
                    if (zHasTransport2) {
                        return "CELLULAR";
                    }
                    if (zHasTransport3) {
                        return "ETHERNET";
                    }
                    if (zHasTransport4) {
                        return "LoWPAN";
                    }
                    if (zHasTransport5) {
                        return "VPN";
                    }
                    if (zHasTransport6) {
                        return "WifiAware";
                    }
                    return TmpConstant.TMP_MODEL_TYPE_ALI_WIFI;
                }
                return TmpConstant.TMP_MODEL_TYPE_ALI_WIFI;
            }
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            if (activeNetworkInfo != null && activeNetworkInfo.isAvailable()) {
                String extraInfo = activeNetworkInfo.getExtraInfo();
                if (extraInfo != null) {
                    if (extraInfo.trim().toLowerCase().equals("cmwap") || extraInfo.trim().toLowerCase().equals("uniwap") || extraInfo.trim().toLowerCase().equals("3gwap") || extraInfo.trim().toLowerCase().equals("ctwap")) {
                        return extraInfo.trim().toLowerCase().equals("ctwap") ? "ctwap" : "cmwap";
                    }
                    return TmpConstant.TMP_MODEL_TYPE_ALI_WIFI;
                }
                return TmpConstant.TMP_MODEL_TYPE_ALI_WIFI;
            }
            return null;
        } catch (Exception e10) {
            if (b.f16000a) {
                e10.printStackTrace();
            }
            return null;
        }
    }

    private static String b(HashMap<String, String> map) throws UnsupportedEncodingException {
        StringBuilder sb2 = new StringBuilder();
        boolean z10 = true;
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if (z10) {
                z10 = false;
            } else {
                sb2.append("&");
            }
            sb2.append(URLEncoder.encode(entry.getKey(), "UTF-8"));
            sb2.append("=");
            sb2.append(URLEncoder.encode(entry.getValue(), "UTF-8"));
        }
        return sb2.toString();
    }

    /* JADX WARN: Code duplicated, block: B:108:0x0194 A[Catch: all -> 0x012d, TryCatch #9 {all -> 0x012d, blocks: (B:7:0x002b, B:80:0x0132, B:82:0x0136, B:83:0x0139, B:93:0x0162, B:95:0x0166, B:96:0x0169, B:106:0x0190, B:108:0x0194, B:109:0x0197), top: B:139:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:123:0x01db  */
    /* JADX WARN: Code duplicated, block: B:125:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:135:0x0156 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:137:0x01b4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:140:0x0104 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:142:0x0184 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:0x00be A[Catch: all -> 0x00da, TryCatch #19 {all -> 0x00da, blocks: (B:48:0x00ba, B:50:0x00be, B:53:0x00dc), top: B:147:0x00ba }] */
    /* JADX WARN: Code duplicated, block: B:64:0x010e A[PHI: r5 r9 r13
  0x010e: PHI (r5v1 boolean) = (r5v0 boolean), (r5v0 boolean), (r5v0 boolean), (r5v3 boolean) binds: [B:89:0x015d, B:102:0x018b, B:115:0x01bb, B:63:0x010c] A[DONT_GENERATE, DONT_INLINE]
  0x010e: PHI (r9v6 int) = (r3v2 int), (r3v2 int), (r3v2 int), (r9v22 int) binds: [B:89:0x015d, B:102:0x018b, B:115:0x01bb, B:63:0x010c] A[DONT_GENERATE, DONT_INLINE]
  0x010e: PHI (r13v21 'e' java.io.IOException) = 
  (r13v9 'e' java.io.IOException)
  (r13v14 'e' java.io.IOException)
  (r13v19 'e' java.io.IOException)
  (r13v41 'e' java.io.IOException)
 binds: [B:89:0x015d, B:102:0x018b, B:115:0x01bb, B:63:0x010c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:66:0x0115 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:82:0x0136 A[Catch: all -> 0x012d, TryCatch #9 {all -> 0x012d, blocks: (B:7:0x002b, B:80:0x0132, B:82:0x0136, B:83:0x0139, B:93:0x0162, B:95:0x0166, B:96:0x0169, B:106:0x0190, B:108:0x0194, B:109:0x0197), top: B:139:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:95:0x0166 A[Catch: all -> 0x012d, TryCatch #9 {all -> 0x012d, blocks: (B:7:0x002b, B:80:0x0132, B:82:0x0136, B:83:0x0139, B:93:0x0162, B:95:0x0166, B:96:0x0169, B:106:0x0190, B:108:0x0194, B:109:0x0197), top: B:139:0x002b }] */
    /* JADX WARN: Instruction removed from duplicated block: B:125:0x01e9, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:50:0x00be, please report this as an issue */
    private void a(HttpsURLConnection httpsURLConnection) throws Throwable {
        BufferedReader bufferedReader;
        b.a("https Post start,url:" + this.f16010b);
        if (this.c == null) {
            this.f16011d = ErrorMessage.a("httpsPost request paramters is null.");
            return;
        }
        int responseCode = -1;
        OutputStream outputStream = null;
        BufferedReader bufferedReader2 = null;
        inputStream = null;
        InputStream inputStream = null;
        OutputStream outputStream2 = null;
        OutputStream outputStream3 = null;
        OutputStream outputStream4 = null;
        boolean z10 = false;
        try {
            try {
                OutputStream outputStream5 = httpsURLConnection.getOutputStream();
                try {
                    try {
                        try {
                            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(outputStream5, "UTF-8"));
                            bufferedWriter.write(b(this.c));
                            b.a(b(this.c));
                            bufferedWriter.flush();
                            bufferedWriter.close();
                            httpsURLConnection.connect();
                            try {
                                InputStream inputStream2 = httpsURLConnection.getInputStream();
                                try {
                                    responseCode = httpsURLConnection.getResponseCode();
                                    if (200 == responseCode) {
                                        try {
                                            bufferedReader = new BufferedReader(new InputStreamReader(inputStream2, "UTF-8"));
                                            try {
                                                StringBuffer stringBuffer = new StringBuffer();
                                                while (true) {
                                                    int i3 = bufferedReader.read();
                                                    if (i3 == -1) {
                                                        break;
                                                    } else {
                                                        stringBuffer.append((char) i3);
                                                    }
                                                }
                                                this.f16011d = stringBuffer.toString();
                                                bufferedReader2 = bufferedReader;
                                            } catch (IOException e10) {
                                                e = e10;
                                                inputStream = inputStream2;
                                                try {
                                                    if (b.f16000a) {
                                                        e.printStackTrace();
                                                        b.a("httpsPost parse failed;" + e.getMessage());
                                                    }
                                                    this.f16011d = ErrorMessage.a(-11, "httpsPost failed,IOException:" + e.getMessage());
                                                    if (inputStream != null) {
                                                        bufferedReader.close();
                                                        inputStream.close();
                                                    }
                                                    httpsURLConnection.disconnect();
                                                } catch (Throwable th) {
                                                    th = th;
                                                    if (inputStream != null && bufferedReader != null) {
                                                        bufferedReader.close();
                                                        inputStream.close();
                                                    }
                                                    httpsURLConnection.disconnect();
                                                    throw th;
                                                }
                                            } catch (Throwable th2) {
                                                th = th2;
                                                inputStream = inputStream2;
                                                if (inputStream != null) {
                                                    bufferedReader.close();
                                                    inputStream.close();
                                                }
                                                httpsURLConnection.disconnect();
                                                throw th;
                                            }
                                        } catch (IOException e11) {
                                            e = e11;
                                            bufferedReader = null;
                                            inputStream = inputStream2;
                                            if (b.f16000a) {
                                                e.printStackTrace();
                                                b.a("httpsPost parse failed;" + e.getMessage());
                                            }
                                            this.f16011d = ErrorMessage.a(-11, "httpsPost failed,IOException:" + e.getMessage());
                                            if (inputStream != null && bufferedReader != null) {
                                                bufferedReader.close();
                                                inputStream.close();
                                            }
                                            httpsURLConnection.disconnect();
                                            if (outputStream5 != null) {
                                                try {
                                                    outputStream5.close();
                                                } catch (IOException e12) {
                                                    e = e12;
                                                    if (b.f16000a) {
                                                        e.printStackTrace();
                                                    }
                                                }
                                            }
                                            if (!z10) {
                                            }
                                            if (this.f16011d == null) {
                                                b.a("httpsPost failed,mResult is null");
                                                this.f16011d = ErrorMessage.a(-1, "httpsPost failed,internal error");
                                            } else {
                                                b.a("httpsPost success end,parse result = " + this.f16011d);
                                            }
                                        } catch (Throwable th3) {
                                            th = th3;
                                            bufferedReader = null;
                                            inputStream = inputStream2;
                                            if (inputStream != null) {
                                                bufferedReader.close();
                                                inputStream.close();
                                            }
                                            httpsURLConnection.disconnect();
                                            throw th;
                                        }
                                    }
                                    if (inputStream2 != null && bufferedReader2 != null) {
                                        bufferedReader2.close();
                                        inputStream2.close();
                                    }
                                    httpsURLConnection.disconnect();
                                    z10 = true;
                                } catch (IOException e13) {
                                    e = e13;
                                    responseCode = -1;
                                } catch (Throwable th4) {
                                    th = th4;
                                }
                            } catch (IOException e14) {
                                e = e14;
                                responseCode = -1;
                                bufferedReader = null;
                            } catch (Throwable th5) {
                                th = th5;
                                bufferedReader = null;
                            }
                            if (outputStream5 != null) {
                                outputStream5.close();
                            }
                        } catch (Throwable th6) {
                            th = th6;
                            outputStream2 = outputStream5;
                            if (outputStream2 != null) {
                                try {
                                    outputStream2.close();
                                } catch (IOException e15) {
                                    if (b.f16000a) {
                                        e15.printStackTrace();
                                    }
                                }
                            }
                            throw th;
                        }
                    } catch (MalformedURLException e16) {
                        e = e16;
                        outputStream3 = outputStream5;
                        if (b.f16000a) {
                            e.printStackTrace();
                        }
                        this.f16011d = ErrorMessage.a(-11, "httpsPost failed,MalformedURLException:" + e.getMessage());
                        if (outputStream3 != null) {
                            try {
                                outputStream3.close();
                            } catch (IOException e17) {
                                e = e17;
                                if (b.f16000a) {
                                    e.printStackTrace();
                                }
                            }
                        }
                    } catch (IOException e18) {
                        e = e18;
                        outputStream4 = outputStream5;
                        if (b.f16000a) {
                            e.printStackTrace();
                        }
                        this.f16011d = ErrorMessage.a(-11, "httpsPost failed,IOException:" + e.getMessage());
                        if (outputStream4 != null) {
                            try {
                                outputStream4.close();
                            } catch (IOException e19) {
                                e = e19;
                                if (b.f16000a) {
                                    e.printStackTrace();
                                }
                            }
                        }
                    } catch (Exception e20) {
                        e = e20;
                        outputStream = outputStream5;
                        if (b.f16000a) {
                            e.printStackTrace();
                        }
                        this.f16011d = ErrorMessage.a(-11, "httpsPost failed,Exception:" + e.getMessage());
                        if (outputStream != null) {
                            try {
                                outputStream.close();
                            } catch (IOException e21) {
                                e = e21;
                                if (b.f16000a) {
                                    e.printStackTrace();
                                }
                            }
                        }
                    }
                } catch (MalformedURLException e22) {
                    e = e22;
                    outputStream3 = outputStream5;
                    if (b.f16000a) {
                        e.printStackTrace();
                    }
                    this.f16011d = ErrorMessage.a(-11, "httpsPost failed,MalformedURLException:" + e.getMessage());
                    if (outputStream3 != null) {
                        outputStream3.close();
                    }
                } catch (IOException e23) {
                    e = e23;
                    outputStream4 = outputStream5;
                    if (b.f16000a) {
                        e.printStackTrace();
                    }
                    this.f16011d = ErrorMessage.a(-11, "httpsPost failed,IOException:" + e.getMessage());
                    if (outputStream4 != null) {
                        outputStream4.close();
                    }
                } catch (Exception e24) {
                    e = e24;
                    outputStream = outputStream5;
                    if (b.f16000a) {
                        e.printStackTrace();
                    }
                    this.f16011d = ErrorMessage.a(-11, "httpsPost failed,Exception:" + e.getMessage());
                    if (outputStream != null) {
                        outputStream.close();
                    }
                }
            } catch (Throwable th7) {
                th = th7;
            }
        } catch (MalformedURLException e25) {
            e = e25;
        } catch (IOException e26) {
            e = e26;
        } catch (Exception e27) {
            e = e27;
        }
        if (!z10 && 200 != responseCode) {
            b.a(B.b(responseCode, "httpsPost failed,statusCode:"));
            this.f16011d = ErrorMessage.a(-11, B.b(responseCode, "httpsPost failed,statusCode:"));
        } else if (this.f16011d == null) {
            b.a("httpsPost failed,mResult is null");
            this.f16011d = ErrorMessage.a(-1, "httpsPost failed,internal error");
        } else {
            b.a("httpsPost success end,parse result = " + this.f16011d);
        }
    }
}
