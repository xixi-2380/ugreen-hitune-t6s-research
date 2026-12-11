package com.baidu.mapsdkplatform.comapi.map;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.baidu.mapapi.NetworkUtil;
import com.baidu.mapapi.http.AsyncHttpClient;
import com.baidu.mapapi.http.HttpClient;
import com.baidu.mapsdkplatform.comapi.util.SyncSysInfo;
import com.baidu.mapsdkplatform.comjni.util.AppMD5;
import com.baidu.platform.comapi.map.MapBundleKey;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.zip.ZipEntry;
import java.util.zip.ZipException;
import java.util.zip.ZipFile;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f18214a = "f";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private AsyncHttpClient f18215b;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public interface a {
        void a(int i3, String str, String str2);

        void a(String str);

        void a(boolean z10, String str);
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final f f18216a = new f(null);
    }

    public /* synthetic */ f(g gVar) {
        this();
    }

    private String b(String str) {
        return HttpClient.isHttpsEnable ? D0.c.k("https://", str) : D0.c.k("http://", str);
    }

    private f() {
        this.f18215b = new AsyncHttpClient();
    }

    public static f a() {
        return b.f18216a;
    }

    public void a(Context context, String str, a aVar) {
        a(context, str, true, aVar);
    }

    private void a(Context context, String str, boolean z10, a aVar) {
        String strA = a(context, str);
        if (!a(strA)) {
            strA = null;
        }
        if (aVar != null) {
            aVar.a(strA);
        }
        if (!NetworkUtil.isNetworkAvailable(context)) {
            if (aVar != null) {
                HttpClient.HttpStateError httpStateError = HttpClient.HttpStateError.NETWORK_ERROR;
                aVar.a(httpStateError.ordinal(), httpStateError.name(), strA);
                return;
            }
            return;
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String strA2 = a(context, str, z10);
        if (TextUtils.isEmpty(strA2)) {
            Log.e(f18214a, "build request url failed");
        } else {
            a(context, strA2, str, aVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(Context context, String str, String str2, a aVar) {
        String strA = a(context, str2);
        String str3 = a(strA) ? strA : null;
        if (TextUtils.isEmpty(str)) {
            if (aVar != null) {
                HttpClient.HttpStateError httpStateError = HttpClient.HttpStateError.SERVER_ERROR;
                aVar.a(httpStateError.ordinal(), httpStateError.name(), str3);
                return;
            }
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            int iOptInt = jSONObject.optInt("status");
            String strOptString = jSONObject.optString("message");
            if (!a(iOptInt, strA)) {
                if (aVar != null) {
                    aVar.a(false, str3);
                }
            } else {
                if (iOptInt != 0) {
                    if (aVar != null) {
                        aVar.a(iOptInt, strOptString, str3);
                        return;
                    }
                    return;
                }
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
                if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.length() != 0) {
                    a(context, jSONObjectOptJSONObject.optString("pb_url", ""), str2, jSONObjectOptJSONObject.optString("md5", ""), aVar);
                } else if (aVar != null) {
                    aVar.a(HttpClient.HttpStateError.SERVER_ERROR.ordinal(), "custom style data is null", str3);
                }
            }
        } catch (JSONException unused) {
            if (aVar != null) {
                aVar.a(HttpClient.HttpStateError.INNER_ERROR.ordinal(), "parse response result failed", str3);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return new File(str).exists();
    }

    private String a(Context context, String str, boolean z10) {
        if (context == null) {
            return "";
        }
        String strB = b(context, str);
        LinkedHashMap linkedHashMapS = androidx.media3.common.d.s(MapBundleKey.MapObjKey.OBJ_STYLE_ID, str);
        if (z10) {
            linkedHashMapS.put("type", "publish");
        } else {
            linkedHashMapS.put("type", "edit");
        }
        linkedHashMapS.put("md5", strB);
        linkedHashMapS.put("token", SyncSysInfo.getAuthToken());
        StringBuilder sbW = androidx.compose.foundation.text.o.w(a(linkedHashMapS));
        sbW.append(SyncSysInfo.getPhoneInfo());
        String string = sbW.toString();
        StringBuilder sbR = D0.c.r(string, "&sign=");
        sbR.append(AppMD5.getSignMD5String(string));
        return androidx.compose.foundation.text.o.u(new StringBuilder(), b("api.map.baidu.com/sdkproxy/v2/lbs_androidsdk/custom/v2/getjsonstyle"), "?", sbR.toString());
    }

    private String b(Context context, String str) {
        try {
            JSONArray jSONArray = new JSONArray(a(context));
            int length = jSONArray.length();
            for (int i3 = 0; i3 < length; i3++) {
                String strOptString = ((JSONObject) jSONArray.opt(i3)).optString(str);
                if (!TextUtils.isEmpty(strOptString)) {
                    return strOptString;
                }
            }
        } catch (JSONException unused) {
        }
        return "";
    }

    private String a(Map<String, String> map) {
        if (map.isEmpty()) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        int i3 = 0;
        for (String str : map.keySet()) {
            String strEncodeUrlParamsValue = AppMD5.encodeUrlParamsValue(map.get(str));
            if (i3 == 0) {
                androidx.compose.foundation.text.o.B(sb2, str, "=", strEncodeUrlParamsValue);
            } else {
                D0.c.C(sb2, "&", str, "=", strEncodeUrlParamsValue);
            }
            i3++;
        }
        return sb2.toString();
    }

    private void a(Context context, String str, String str2, a aVar) {
        this.f18215b.get(str, new g(this, context, str2, aVar));
    }

    private boolean a(int i3, String str) {
        return (103 == i3 && a(str)) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String a(Context context, String str) {
        if (context == null) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(context.getFilesDir().getAbsolutePath());
        return androidx.media3.common.d.k(sb2, File.separator, "sc_sty_", str, ".sty");
    }

    private void a(Context context, String str, String str2, String str3, a aVar) {
        if (TextUtils.isEmpty(str) || context == null) {
            return;
        }
        String strB = b(str);
        String strA = a(context, str2);
        new com.baidu.mapsdkplatform.comapi.commonutils.a.c().a(strB, context.getFilesDir().getAbsolutePath(), androidx.compose.foundation.text.o.m(str2, ".zip"), 2, new h(this, context, str2, aVar, str3, strA));
    }

    private String a(Context context) throws Throwable {
        BufferedReader bufferedReader = null;
        if (context == null) {
            return null;
        }
        File file = new File(context.getFilesDir().getAbsolutePath(), "ver.cfg");
        if (!file.exists()) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        try {
            try {
                BufferedReader bufferedReader2 = new BufferedReader(new FileReader(file));
                while (true) {
                    try {
                        String line = bufferedReader2.readLine();
                        if (line != null) {
                            sb2.append(line);
                        } else {
                            try {
                                break;
                            } catch (IOException e10) {
                                e10.printStackTrace();
                            }
                        }
                    } catch (IOException e11) {
                        e = e11;
                        bufferedReader = bufferedReader2;
                        e.printStackTrace();
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (IOException e12) {
                                e12.printStackTrace();
                            }
                        }
                        return "";
                    } catch (Throwable th) {
                        th = th;
                        bufferedReader = bufferedReader2;
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (IOException e13) {
                                e13.printStackTrace();
                            }
                        }
                        throw th;
                    }
                }
                bufferedReader2.close();
                return sb2.toString();
            } catch (IOException e14) {
                e = e14;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Context context, String str, String str2) throws Throwable {
        JSONArray jSONArray;
        if (context == null) {
            return;
        }
        File file = new File(context.getFilesDir().getAbsolutePath(), "ver.cfg");
        String strA = a(context);
        PrintWriter printWriter = null;
        try {
            try {
                if (TextUtils.isEmpty(strA)) {
                    jSONArray = new JSONArray();
                } else {
                    jSONArray = new JSONArray(strA);
                }
                int length = jSONArray.length();
                if (length == 0) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(str, str2);
                    jSONArray.put(jSONObject);
                } else {
                    int i3 = 0;
                    JSONObject jSONObject2 = null;
                    while (true) {
                        if (i3 >= length) {
                            i3 = -1;
                            break;
                        }
                        jSONObject2 = (JSONObject) jSONArray.opt(i3);
                        if (jSONObject2 != null && jSONObject2.has(str)) {
                            break;
                        } else {
                            i3++;
                        }
                    }
                    if (i3 != -1 && jSONObject2 != null) {
                        jSONObject2.put(str, str2);
                        jSONArray.put(i3, jSONObject2);
                    } else {
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put(str, str2);
                        jSONArray.put(jSONObject3);
                    }
                }
                PrintWriter printWriter2 = new PrintWriter(new FileWriter(file.getAbsoluteFile()));
                try {
                    printWriter2.write(jSONArray.toString());
                    printWriter2.close();
                } catch (Exception e10) {
                    e = e10;
                    printWriter = printWriter2;
                    e.printStackTrace();
                    if (printWriter != null) {
                        printWriter.close();
                    }
                } catch (Throwable th) {
                    th = th;
                    printWriter = printWriter2;
                    if (printWriter != null) {
                        printWriter.close();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e11) {
            e = e11;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:89:0x0081 A[EXC_TOP_SPLITTER, PHI: r2
  0x0081: PHI (r2v8 java.util.zip.ZipFile) = 
  (r2v2 java.util.zip.ZipFile)
  (r2v3 java.util.zip.ZipFile)
  (r2v4 java.util.zip.ZipFile)
  (r2v5 java.util.zip.ZipFile)
  (r2v6 java.util.zip.ZipFile)
  (r2v7 java.util.zip.ZipFile)
  (r2v9 java.util.zip.ZipFile)
 binds: [B:50:0x007f, B:69:0x00bd, B:57:0x0095, B:63:0x00a9, B:60:0x009f, B:66:0x00b3, B:71:0x00c5] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    public boolean a(Context context, File file, String str) throws Throwable {
        if (file == null || context == null) {
            return false;
        }
        ZipFile zipFile = null;
        try {
            try {
                ZipFile zipFile2 = new ZipFile(file.getAbsoluteFile());
                try {
                    ZipEntry entry = zipFile2.getEntry(str + ".sty");
                    if (entry == null) {
                        try {
                            zipFile2.close();
                            return false;
                        } catch (IOException e10) {
                            Log.e(f18214a, "Close zipFile failed", e10);
                            return false;
                        }
                    }
                    boolean zA = a(zipFile2.getInputStream(entry), new FileOutputStream(new File(a(context, str))));
                    file.delete();
                    try {
                        zipFile2.close();
                        return zA;
                    } catch (IOException e11) {
                        Log.e(f18214a, "Close zipFile failed", e11);
                        return zA;
                    }
                } catch (FileNotFoundException e12) {
                    e = e12;
                    zipFile = zipFile2;
                    Log.e(f18214a, "unzip style file FileNotFoundException", e);
                    if (zipFile != null) {
                        try {
                            zipFile.close();
                        } catch (IOException e13) {
                            Log.e(f18214a, "Close zipFile failed", e13);
                        }
                    }
                    return false;
                } catch (IOException e14) {
                    e = e14;
                    zipFile = zipFile2;
                    Log.e(f18214a, "unzip style file IOException", e);
                    if (zipFile != null) {
                        zipFile.close();
                    }
                    return false;
                } catch (IllegalStateException e15) {
                    e = e15;
                    zipFile = zipFile2;
                    Log.e(f18214a, "unzip style file IllegalStateException", e);
                    if (zipFile != null) {
                        zipFile.close();
                    }
                    return false;
                } catch (NullPointerException e16) {
                    e = e16;
                    zipFile = zipFile2;
                    Log.e(f18214a, "unzip style file NullPointerException", e);
                    if (zipFile != null) {
                        zipFile.close();
                    }
                    return false;
                } catch (SecurityException e17) {
                    e = e17;
                    zipFile = zipFile2;
                    Log.e(f18214a, "unzip style file SecurityException", e);
                    if (zipFile != null) {
                        zipFile.close();
                    }
                    return false;
                } catch (ZipException e18) {
                    e = e18;
                    zipFile = zipFile2;
                    Log.e(f18214a, "unzip style file ZipException", e);
                    if (zipFile != null) {
                        zipFile.close();
                    }
                    return false;
                } catch (Exception unused) {
                    zipFile = zipFile2;
                    if (zipFile != null) {
                        zipFile.close();
                    }
                    return false;
                } catch (Throwable th) {
                    th = th;
                    zipFile = zipFile2;
                    if (zipFile != null) {
                        try {
                            zipFile.close();
                        } catch (IOException e19) {
                            Log.e(f18214a, "Close zipFile failed", e19);
                        }
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (FileNotFoundException e20) {
            e = e20;
        } catch (IOException e21) {
            e = e21;
        } catch (IllegalStateException e22) {
            e = e22;
        } catch (NullPointerException e23) {
            e = e23;
        } catch (SecurityException e24) {
            e = e24;
        } catch (ZipException e25) {
            e = e25;
        } catch (Exception unused2) {
        }
    }

    private boolean a(InputStream inputStream, FileOutputStream fileOutputStream) throws IOException, NullPointerException {
        if (inputStream == null || fileOutputStream == null) {
            return false;
        }
        byte[] bArr = new byte[4096];
        while (true) {
            try {
                int i3 = inputStream.read(bArr);
                if (i3 == -1) {
                    break;
                }
                fileOutputStream.write(bArr, 0, i3);
            } catch (Throwable th) {
                try {
                    inputStream.close();
                } catch (IOException e10) {
                    Log.e(f18214a, "Close InputStream error", e10);
                }
                try {
                    fileOutputStream.close();
                    throw th;
                } catch (IOException e11) {
                    Log.e(f18214a, "Close OutputStream error", e11);
                    throw th;
                }
            }
        }
        fileOutputStream.flush();
        try {
            inputStream.close();
        } catch (IOException e12) {
            Log.e(f18214a, "Close InputStream error", e12);
        }
        try {
            fileOutputStream.close();
            return true;
        } catch (IOException e13) {
            Log.e(f18214a, "Close OutputStream error", e13);
            return true;
        }
    }
}
