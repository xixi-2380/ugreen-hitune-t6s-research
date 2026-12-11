package com.baidu.lbsapi.auth;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import com.baidu.mshield.x6.EngineImpl;
import com.facebook.react.animated.InterpolationAnimatedNode;
import com.quick.qt.analytics.autotrack.r;
import com.quick.qt.analytics.pro.az;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Map;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class LBSAuthManager {
    public static final int CODE_AUTHENTICATE_SUCC = 0;
    public static final int CODE_AUTHENTICATING = 602;
    public static final int CODE_INNER_ERROR = -1;
    public static final int CODE_KEY_NOT_EXIST = 101;
    public static final int CODE_NETWORK_FAILED = -11;
    public static final int CODE_NETWORK_INVALID = -10;
    public static final int CODE_UNAUTHENTICATE = 601;
    public static final String VERSION = "1.0.26";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Context f15989a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static o f15990d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static int f15991e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static LBSAuthManager f15993g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private byte[] f15998i;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static Hashtable<String, LBSAuthManagerListener> f15992f = new Hashtable<>();
    private static String j = "";
    private static String k = "";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static boolean f15994l = false;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static String f15995m = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private e f15996b = null;
    private g c = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f15997h = false;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Handler f15999n = new k(this, Looper.getMainLooper());

    private LBSAuthManager(Context context) {
        f15989a = context;
        o oVar = f15990d;
        if (oVar != null && !oVar.isAlive()) {
            f15990d = null;
        }
        b.b("BaiduApiAuth SDK Version:1.0.26");
        d();
    }

    private void d() {
        synchronized (LBSAuthManager.class) {
            if (f15990d == null) {
                o oVar = new o("auth");
                f15990d = oVar;
                oVar.start();
                while (f15990d.f16023a == null) {
                    try {
                        b.a("wait for create auth thread.");
                        Thread.sleep(3L);
                    } catch (InterruptedException e10) {
                        e10.printStackTrace();
                    }
                }
            }
        }
    }

    private String e() {
        try {
            JSONObject jSONObject = new JSONObject(f());
            return !jSONObject.has(InterpolationAnimatedNode.EXTRAPOLATE_TYPE_EXTEND) ? "" : jSONObject.getString(InterpolationAnimatedNode.EXTRAPOLATE_TYPE_EXTEND);
        } catch (JSONException unused) {
            return "";
        }
    }

    private String f() {
        return f15989a.getSharedPreferences("authStatus_" + a(f15989a), 0).getString("status", "{\"status\":601}");
    }

    public static LBSAuthManager getInstance(Context context) {
        if (f15993g == null) {
            synchronized (LBSAuthManager.class) {
                try {
                    if (f15993g == null) {
                        f15993g = new LBSAuthManager(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } else if (context != null) {
            f15989a = context;
        } else if (b.f16000a) {
            b.c("input context is null");
            new RuntimeException("here").printStackTrace();
        }
        return f15993g;
    }

    public int authenticate(boolean z10, String str, Hashtable<String, String> hashtable, LBSAuthManagerListener lBSAuthManagerListener) {
        String str2;
        synchronized (LBSAuthManager.class) {
            try {
                if (hashtable == null || (str2 = hashtable.get("zero_auth")) == null) {
                    this.f15997h = false;
                } else {
                    this.f15997h = Integer.valueOf(str2).intValue() == 1;
                }
                String str3 = System.currentTimeMillis() + "";
                if (lBSAuthManagerListener != null) {
                    f15992f.put(str3, lBSAuthManagerListener);
                }
                String strA = a(f15989a, str3);
                if (strA != null && !strA.equals("")) {
                    f15991e++;
                    b.a(" mAuthCounter  ++ = " + f15991e);
                    String strF = f();
                    b.a("getAuthMessage from cache:" + strF);
                    int iA = a(strF);
                    if (iA == 601) {
                        try {
                            c(new JSONObject().put("status", 602).toString());
                        } catch (JSONException e10) {
                            e10.printStackTrace();
                        }
                    }
                    d();
                    o oVar = f15990d;
                    if (oVar != null && oVar.f16023a != null) {
                        b.a("mThreadLooper.mHandler = " + f15990d.f16023a);
                        f15990d.f16023a.post(new l(this, iA, z10, str3, str, hashtable));
                        return iA;
                    }
                    return -1;
                }
                return 101;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public String decodeAESMessage(String str) {
        byte[] bArr;
        if (str != null && str.length() > 0 && (bArr = this.f15998i) != null && bArr.length > 0) {
            try {
                Charset charset = StandardCharsets.UTF_8;
                byte[] bArrA = c.a(str.getBytes(charset));
                byte[] bArr2 = this.f15998i;
                return new String(a.a(bArr2, bArr2, bArrA), charset);
            } catch (Exception e10) {
                Log.e("LBSAuthManager", "decodeAESMessage", e10);
            }
        }
        return null;
    }

    public String getCUID() {
        if (!TextUtils.isEmpty(f15995m)) {
            return f15995m;
        }
        if (f15989a == null) {
            return "";
        }
        try {
            b.a("mIsPrivacyMode " + f15994l);
            if (f15994l) {
                String strA = com.baidu.a.a.a.a.a.a(f15989a);
                f15995m = strA;
                b.a("getCUID: " + strA);
                return strA;
            }
            SharedPreferences sharedPreferences = f15989a.getSharedPreferences("Map_Privacy", 0);
            if (sharedPreferences.contains(EngineImpl.KEY_CUID)) {
                return sharedPreferences.getString(EngineImpl.KEY_CUID, "");
            }
            String str = p.a(UUID.randomUUID().toString().getBytes(), true) + "|MAPSDK001";
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            editorEdit.putString(EngineImpl.KEY_CUID, str);
            editorEdit.apply();
            return str;
        } catch (Exception e10) {
            e10.printStackTrace();
            return "";
        }
    }

    public String getKey() {
        Context context = f15989a;
        if (context == null) {
            return "";
        }
        try {
            return getPublicKey(context);
        } catch (PackageManager.NameNotFoundException e10) {
            e10.printStackTrace();
            return "";
        }
    }

    public String getMCode() {
        Context context = f15989a;
        return context == null ? "" : d.a(context);
    }

    public boolean getPrivacyMode() {
        return f15994l;
    }

    public String getPublicKey(Context context) throws PackageManager.NameNotFoundException {
        if (!TextUtils.isEmpty(j)) {
            return j;
        }
        return context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData.getString("com.baidu.lbsapi.API_KEY");
    }

    public void setKey(String str) {
        if (f15989a == null || TextUtils.isEmpty(str)) {
            return;
        }
        j = str;
    }

    public void setPackageName(String str) {
        k = str;
    }

    public void setPrivacyMode(boolean z10) {
        Context context = f15989a;
        if (context == null) {
            return;
        }
        SharedPreferences sharedPreferences = context.getSharedPreferences("Map_Privacy", 0);
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        if (!z10) {
            f15994l = sharedPreferences.getBoolean("privacyMode", false);
            return;
        }
        editorEdit.putBoolean("privacyMode", z10);
        editorEdit.apply();
        f15994l = z10;
    }

    private void b(JSONObject jSONObject) {
        if (jSONObject == null || jSONObject.length() <= 0) {
            return;
        }
        if (jSONObject.has("ck")) {
            jSONObject.remove("ck");
        }
        if (jSONObject.has("en")) {
            jSONObject.remove("en");
        }
    }

    private void c(String str) {
        f15989a.getSharedPreferences("authStatus_" + a(f15989a), 0).edit().putString("status", str).commit();
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0052 A[Catch: NameNotFoundException -> 0x0046, TRY_LEAVE, TryCatch #1 {NameNotFoundException -> 0x0046, blocks: (B:15:0x003f, B:19:0x0048, B:21:0x0052), top: B:29:0x003f }] */
    private String a(Context context, String str) {
        LBSAuthManagerListener lBSAuthManagerListener;
        String str2 = "";
        if (!TextUtils.isEmpty(j)) {
            return j;
        }
        try {
            Bundle bundle = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
            if (bundle == null) {
                LBSAuthManagerListener lBSAuthManagerListener2 = f15992f.get(str);
                if (lBSAuthManagerListener2 != null) {
                    lBSAuthManagerListener2.onAuthResult(101, ErrorMessage.a(101, "AndroidManifest.xml的application中没有meta-data标签"));
                }
                return "";
            }
            String string = bundle.getString("com.baidu.lbsapi.API_KEY");
            if (string != null) {
                try {
                    if (string.equals("")) {
                        lBSAuthManagerListener = f15992f.get(str);
                        if (lBSAuthManagerListener != null) {
                            lBSAuthManagerListener.onAuthResult(101, ErrorMessage.a(101, "无法在AndroidManifest.xml中获取com.baidu.android.lbs.API_KEY的值"));
                        }
                    }
                } catch (PackageManager.NameNotFoundException unused) {
                    str2 = string;
                    LBSAuthManagerListener lBSAuthManagerListener3 = f15992f.get(str);
                    if (lBSAuthManagerListener3 != null) {
                        lBSAuthManagerListener3.onAuthResult(101, ErrorMessage.a(101, "无法在AndroidManifest.xml中获取com.baidu.android.lbs.API_KEY的值"));
                    }
                    return str2;
                }
            } else {
                lBSAuthManagerListener = f15992f.get(str);
                if (lBSAuthManagerListener != null) {
                    lBSAuthManagerListener.onAuthResult(101, ErrorMessage.a(101, "无法在AndroidManifest.xml中获取com.baidu.android.lbs.API_KEY的值"));
                }
            }
            return string;
        } catch (PackageManager.NameNotFoundException unused2) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean b(String str) {
        String string;
        String strA = a(f15989a, str);
        try {
            JSONObject jSONObject = new JSONObject(f());
            if (!jSONObject.has("ak")) {
                return true;
            }
            string = jSONObject.getString("ak");
        } catch (JSONException e10) {
            e10.printStackTrace();
            string = "";
        }
        return (strA == null || string == null || strA.equals(string)) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(JSONObject jSONObject) {
        if (jSONObject == null || jSONObject.length() <= 0 || !jSONObject.has("en")) {
            return;
        }
        if (jSONObject.optInt("en", 0) == 0) {
            if (jSONObject.optString("ck").length() > 0) {
                this.f15998i = c.a(jSONObject.optString("ck").getBytes(StandardCharsets.UTF_8));
            }
        } else {
            a(jSONObject, "ak");
            a(jSONObject, "ck");
            a(jSONObject, "sk");
            a(jSONObject, "uid");
            b(jSONObject);
        }
    }

    private void a(JSONObject jSONObject, String str) {
        if (jSONObject == null || jSONObject.length() <= 0 || str == null || str.length() <= 0 || !jSONObject.has(str)) {
            return;
        }
        try {
            byte[] bArrB = q.b(jSONObject.optString(str));
            if (bArrB != null && bArrB.length > 0) {
                jSONObject.put(str, new String(bArrB, StandardCharsets.UTF_8));
                if ("ck".equals(str)) {
                    this.f15998i = bArrB;
                    return;
                }
                return;
            }
            jSONObject.put(str, "");
            jSONObject.put("decode_status", -1);
        } catch (Exception e10) {
            Log.e("LBSAuthManager", " decodeAuthResult ", e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void a(String str, String str2) {
        o oVar;
        if (str == null) {
            try {
                str = f();
            } catch (Throwable th) {
                throw th;
            }
        }
        Message messageObtainMessage = this.f15999n.obtainMessage();
        int i3 = -1;
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (!jSONObject.has("status")) {
                jSONObject.put("status", -1);
            }
            if (!jSONObject.has("current")) {
                jSONObject.put("current", System.currentTimeMillis());
            }
            c(jSONObject.toString());
            if (jSONObject.has("current")) {
                jSONObject.remove("current");
            }
            i3 = jSONObject.getInt("status");
            messageObtainMessage.what = i3;
            messageObtainMessage.obj = jSONObject;
            Bundle bundle = new Bundle();
            bundle.putString("listenerKey", str2);
            messageObtainMessage.setData(bundle);
            this.f15999n.sendMessage(messageObtainMessage);
        } catch (JSONException e10) {
            e10.printStackTrace();
            messageObtainMessage.what = i3;
            messageObtainMessage.obj = new JSONObject();
            Bundle bundle2 = new Bundle();
            bundle2.putString("listenerKey", str2);
            messageObtainMessage.setData(bundle2);
            this.f15999n.sendMessage(messageObtainMessage);
        }
        o oVar2 = f15990d;
        if (oVar2 != null) {
            oVar2.c();
        }
        f15991e--;
        b.a("httpRequest called mAuthCounter-- = " + f15991e);
        if (f15991e == 0 && (oVar = f15990d) != null) {
            oVar.a();
            f15990d = null;
        }
    }

    private int a(String str) {
        int i3 = -1;
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (!jSONObject.has("status")) {
                jSONObject.put("status", -1);
            }
            i3 = jSONObject.getInt("status");
            if (jSONObject.has("current") && i3 == 0) {
                long j2 = jSONObject.getLong("current");
                long jCurrentTimeMillis = System.currentTimeMillis();
                if ((jCurrentTimeMillis - j2) / 3600000.0d >= 24.0d) {
                    i3 = 601;
                } else if (this.f15997h) {
                    SimpleDateFormat simpleDateFormat = new SimpleDateFormat(r.f23798a);
                    if (!simpleDateFormat.format(Long.valueOf(jCurrentTimeMillis)).equals(simpleDateFormat.format(Long.valueOf(j2)))) {
                        i3 = 601;
                    }
                }
            }
            if (jSONObject.has("current") && i3 == 602) {
                if ((System.currentTimeMillis() - jSONObject.getLong("current")) / 1000 > 180.0d) {
                    return 601;
                }
            }
            return i3;
        } catch (JSONException e10) {
            e10.printStackTrace();
            return i3;
        }
    }

    private void a(HashMap<String, String> map, String str, String str2) {
        if (map == null || map.size() <= 0 || str == null || str.length() <= 0 || str2 == null || str2.length() <= 0) {
            return;
        }
        try {
            String strA = q.a(str2);
            if (strA != null && strA.length() > 0) {
                map.put(str, strA);
            } else {
                map.put(str, str2);
            }
        } catch (Exception e10) {
            map.put(str, str2);
            Log.e("LBSAuthManager", "encodeAuthParam", e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(boolean z10, String str, Hashtable<String, String> hashtable, String str2) {
        String strA;
        String strA2 = a(f15989a, str2);
        if (strA2 == null || strA2.equals("")) {
            return;
        }
        HashMap<String, String> map = new HashMap<>();
        q.a();
        map.put("pk", q.b() != null ? q.b() : "");
        map.put("url", "https://api.map.baidu.com/sdkcs/verify");
        b.a("url:https://api.map.baidu.com/sdkcs/verify");
        map.put("output", "json");
        a(map, "ak", strA2);
        b.a("ak:" + map.get("ak"));
        a(map, "mcode", d.a(f15989a));
        map.put("from", "lbs_yunsdk");
        if (hashtable != null && hashtable.size() > 0) {
            for (Map.Entry<String, String> entry : hashtable.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                if (!TextUtils.isEmpty(key) && !TextUtils.isEmpty(value)) {
                    map.put(key, value);
                }
            }
        }
        String cuid = getCUID();
        b.a(D0.c.k("cuid:", cuid));
        if (!TextUtils.isEmpty(cuid)) {
            map.put(EngineImpl.KEY_CUID, cuid);
        } else {
            map.put(EngineImpl.KEY_CUID, "");
        }
        map.put("pcn", f15989a.getPackageName());
        map.put("version", VERSION);
        map.put("macaddr", "");
        try {
            strA = d.a();
        } catch (Exception unused) {
            strA = "";
        }
        if (!TextUtils.isEmpty(strA)) {
            map.put(az.f24034N, strA);
        } else {
            map.put(az.f24034N, "");
        }
        if (z10) {
            map.put("force", z10 ? "1" : "0");
        }
        if (str == null) {
            map.put("from_service", "");
        } else {
            map.put("from_service", str);
        }
        String strE = e();
        if (!TextUtils.isEmpty(strE)) {
            map.put(InterpolationAnimatedNode.EXTRAPOLATE_TYPE_EXTEND, strE);
        }
        e eVar = new e(f15989a);
        this.f15996b = eVar;
        eVar.a(map, new m(this, str2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(boolean z10, String str, Hashtable<String, String> hashtable, String[] strArr, String str2) {
        String strA;
        String strA2 = a(f15989a, str2);
        if (strA2 == null || strA2.equals("")) {
            return;
        }
        HashMap<String, String> map = new HashMap<>();
        q.a();
        map.put("pk", q.b() != null ? q.b() : "");
        map.put("url", "https://api.map.baidu.com/sdkcs/verify");
        map.put("output", "json");
        a(map, "ak", strA2);
        map.put("from", "lbs_yunsdk");
        if (hashtable != null && hashtable.size() > 0) {
            for (Map.Entry<String, String> entry : hashtable.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                if (!TextUtils.isEmpty(key) && !TextUtils.isEmpty(value)) {
                    map.put(key, value);
                }
            }
        }
        String cuid = getCUID();
        b.a(D0.c.k("sendAuthRequests : cuid: ", cuid));
        if (!TextUtils.isEmpty(cuid)) {
            map.put(EngineImpl.KEY_CUID, cuid);
        } else {
            map.put(EngineImpl.KEY_CUID, "");
        }
        map.put("pcn", f15989a.getPackageName());
        map.put("version", VERSION);
        map.put("macaddr", "");
        try {
            strA = d.a();
        } catch (Exception unused) {
            strA = "";
        }
        if (!TextUtils.isEmpty(strA)) {
            map.put(az.f24034N, strA);
        } else {
            map.put(az.f24034N, "");
        }
        if (z10) {
            map.put("force", z10 ? "1" : "0");
        }
        if (str == null) {
            map.put("from_service", "");
        } else {
            map.put("from_service", str);
        }
        String strE = e();
        if (!TextUtils.isEmpty(strE)) {
            map.put(InterpolationAnimatedNode.EXTRAPOLATE_TYPE_EXTEND, strE);
        }
        g gVar = new g(f15989a);
        this.c = gVar;
        gVar.a(map, strArr, new n(this, str2));
    }

    private String a(Context context) throws Throwable {
        String strA;
        try {
            strA = a(Process.myPid());
        } catch (IOException unused) {
            strA = null;
        }
        return strA != null ? strA : f15989a.getPackageName();
    }

    /* JADX WARN: Code duplicated, block: B:33:0x006a  */
    /* JADX WARN: Code duplicated, block: B:35:0x006f  */
    /* JADX WARN: Code duplicated, block: B:37:0x0074 A[PHI: r6
  0x0074: PHI (r6v9 java.io.FileInputStream) = (r6v8 java.io.FileInputStream), (r6v10 java.io.FileInputStream) binds: [B:36:0x0072, B:42:0x0082] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:39:0x007a  */
    /* JADX WARN: Code duplicated, block: B:41:0x007f  */
    /* JADX WARN: Multi-variable type inference failed */
    private String a(int i3) throws Throwable {
        InputStreamReader inputStreamReader;
        BufferedReader bufferedReader;
        Throwable th;
        FileInputStream fileInputStream;
        try {
            fileInputStream = new FileInputStream(new File("/proc/" + i3 + "/cmdline"));
            try {
                inputStreamReader = new InputStreamReader(fileInputStream);
                try {
                    bufferedReader = new BufferedReader(inputStreamReader);
                    try {
                        String line = bufferedReader.readLine();
                        bufferedReader.close();
                        inputStreamReader.close();
                        fileInputStream.close();
                        return line;
                    } catch (FileNotFoundException unused) {
                        if (bufferedReader != 0) {
                            bufferedReader.close();
                        }
                        if (inputStreamReader != null) {
                            inputStreamReader.close();
                        }
                        if (fileInputStream != null) {
                            fileInputStream.close();
                        }
                        return null;
                    } catch (IOException unused2) {
                        if (bufferedReader != 0) {
                            bufferedReader.close();
                        }
                        if (inputStreamReader != null) {
                            inputStreamReader.close();
                        }
                        if (fileInputStream != null) {
                            fileInputStream.close();
                        }
                        return null;
                    } catch (Throwable th2) {
                        th = th2;
                        if (bufferedReader != 0) {
                            bufferedReader.close();
                        }
                        if (inputStreamReader != null) {
                            inputStreamReader.close();
                        }
                        if (fileInputStream != null) {
                            fileInputStream.close();
                        }
                        throw th;
                    }
                } catch (FileNotFoundException unused3) {
                    bufferedReader = 0;
                } catch (IOException unused4) {
                    bufferedReader = 0;
                } catch (Throwable th3) {
                    bufferedReader = 0;
                    th = th3;
                }
            } catch (FileNotFoundException unused5) {
                inputStreamReader = null;
                bufferedReader = inputStreamReader;
                if (bufferedReader != 0) {
                    bufferedReader.close();
                }
                if (inputStreamReader != null) {
                    inputStreamReader.close();
                }
                if (fileInputStream != null) {
                    fileInputStream.close();
                }
                return null;
            } catch (IOException unused6) {
                inputStreamReader = null;
                bufferedReader = inputStreamReader;
                if (bufferedReader != 0) {
                    bufferedReader.close();
                }
                if (inputStreamReader != null) {
                    inputStreamReader.close();
                }
                if (fileInputStream != null) {
                    fileInputStream.close();
                }
                return null;
            } catch (Throwable th4) {
                bufferedReader = 0;
                th = th4;
                inputStreamReader = null;
            }
        } catch (FileNotFoundException unused7) {
            fileInputStream = null;
            inputStreamReader = null;
        } catch (IOException unused8) {
            fileInputStream = null;
            inputStreamReader = null;
        } catch (Throwable th5) {
            inputStreamReader = null;
            bufferedReader = 0;
            th = th5;
            fileInputStream = null;
        }
    }
}
