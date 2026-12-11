package com.ReactNativeBlobUtil;

import android.app.DownloadManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.database.Cursor;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.Handler;
import android.webkit.CookieManager;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableMapKeySetIterator;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import io.netty.handler.codec.http.HttpHeaders;
import java.io.File;
import java.net.MalformedURLException;
import java.net.Proxy;
import java.net.URL;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import okhttp3.Call;
import okhttp3.ConnectionPool;
import okhttp3.Headers;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class t extends BroadcastReceiver implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f14541a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f14542b;
    public final String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f14543d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f14544e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f14545f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f14546g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ReadableArray f14547h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ReadableMap f14548i;
    public final Callback j;
    public long k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public c f14549l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public ReactNativeBlobUtilReq$RequestType f14550m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final ReactNativeBlobUtilReq$ResponseType f14551n;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public WritableMap f14553p;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final OkHttpClient f14556s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f14557t;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public ScheduledFuture f14559v;
    public static final HashMap x = new HashMap();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final HashMap f14539y = new HashMap();

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final HashMap f14540z = new HashMap();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static final HashMap f14537A = new HashMap();

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static final ConnectionPool f14538B = new ConnectionPool();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public ReactNativeBlobUtilReq$ResponseFormat f14552o = ReactNativeBlobUtilReq$ResponseFormat.Auto;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f14554q = false;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final ArrayList f14555r = new ArrayList();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final ScheduledExecutorService f14558u = Executors.newScheduledThreadPool(1);
    public final Handler w = new Handler(new p(this));

    public t(ReadableMap readableMap, String str, String str2, String str3, ReadableMap readableMap2, String str4, ReadableArray readableArray, OkHttpClient okHttpClient, Callback callback) {
        Locale locale = Locale.ROOT;
        this.c = str2.toUpperCase(locale);
        d dVar = new d();
        Boolean bool = Boolean.FALSE;
        dVar.f14497g = bool;
        Boolean bool2 = Boolean.TRUE;
        dVar.j = bool2;
        dVar.k = 60000L;
        dVar.f14500l = bool;
        dVar.f14501m = bool2;
        dVar.f14502n = null;
        if (readableMap != null) {
            dVar.f14492a = Boolean.valueOf(readableMap.hasKey("fileCache") && readableMap.getBoolean("fileCache"));
            dVar.f14493b = Boolean.valueOf(readableMap.hasKey("transformFile") ? readableMap.getBoolean("transformFile") : false);
            String string = readableMap.hasKey("path") ? readableMap.getString("path") : null;
            dVar.c = string;
            dVar.f14494d = readableMap.hasKey("appendExt") ? readableMap.getString("appendExt") : "";
            dVar.f14496f = Boolean.valueOf(readableMap.hasKey("trusty") && readableMap.getBoolean("trusty"));
            dVar.f14497g = Boolean.valueOf(readableMap.hasKey("wifiOnly") && readableMap.getBoolean("wifiOnly"));
            if (readableMap.hasKey("addAndroidDownloads")) {
                dVar.f14495e = readableMap.getMap("addAndroidDownloads");
            }
            if (readableMap.hasKey("binaryContentTypes")) {
                dVar.f14502n = readableMap.getArray("binaryContentTypes");
            }
            if (string != null && string.toLowerCase(locale).contains("?append=true")) {
                dVar.j = bool;
            }
            if (readableMap.hasKey("overwrite")) {
                dVar.j = Boolean.valueOf(readableMap.getBoolean("overwrite"));
            }
            if (readableMap.hasKey("followRedirect")) {
                dVar.f14501m = Boolean.valueOf(readableMap.getBoolean("followRedirect"));
            }
            dVar.f14498h = readableMap.hasKey("key") ? readableMap.getString("key") : null;
            if (readableMap.hasKey("contentType")) {
                readableMap.getString("contentType");
            }
            dVar.f14500l = Boolean.valueOf(readableMap.hasKey("increment") && readableMap.getBoolean("increment"));
            dVar.f14499i = Boolean.valueOf(readableMap.hasKey("auto") && readableMap.getBoolean("auto"));
            if (readableMap.hasKey("timeout")) {
                dVar.k = readableMap.getInt("timeout");
            }
        }
        this.f14541a = dVar;
        this.f14542b = str;
        this.f14543d = str3;
        this.f14548i = readableMap2;
        this.j = callback;
        this.f14544e = str4;
        this.f14547h = readableArray;
        this.f14556s = okHttpClient;
        this.f14557t = false;
        if ((dVar.f14492a.booleanValue() || dVar.c != null) && (!dVar.f14493b.booleanValue() || (!dVar.f14492a.booleanValue() && dVar.c == null))) {
            this.f14551n = ReactNativeBlobUtilReq$ResponseType.FileStorage;
        } else {
            this.f14551n = ReactNativeBlobUtilReq$ResponseType.KeepInMemory;
        }
        if (str4 != null) {
            this.f14550m = ReactNativeBlobUtilReq$RequestType.SingleFile;
        } else if (readableArray != null) {
            this.f14550m = ReactNativeBlobUtilReq$RequestType.Form;
        } else {
            this.f14550m = ReactNativeBlobUtilReq$RequestType.WithoutBody;
        }
    }

    public static void a(String str) {
        HashMap map = x;
        Call call = (Call) map.get(str);
        if (call != null) {
            call.cancel();
            map.remove(str);
        }
        HashMap map2 = f14539y;
        if (map2.containsKey(str)) {
            ((DownloadManager) n.f14523b.getApplicationContext().getSystemService("download")).remove(((Long) map2.get(str)).longValue());
        }
    }

    public static String b(HashMap map, String str) {
        String str2 = (String) map.get(str);
        if (str2 != null) {
            return str2;
        }
        String str3 = (String) map.get(str.toLowerCase(Locale.ROOT));
        return str3 == null ? "" : str3;
    }

    public static String c(Headers headers, String str) {
        String str2 = headers.get(str);
        if (str2 != null) {
            return str2;
        }
        Locale locale = Locale.ROOT;
        return headers.get(str.toLowerCase(locale)) == null ? "" : headers.get(str.toLowerCase(locale));
    }

    public final WritableMap d(Response response, boolean z10) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putInt("status", response.code());
        writableMapCreateMap.putString("state", "2");
        writableMapCreateMap.putString("taskId", this.f14542b);
        writableMapCreateMap.putBoolean("timeout", this.f14554q);
        WritableMap writableMapCreateMap2 = Arguments.createMap();
        for (int i3 = 0; i3 < response.headers().size(); i3++) {
            writableMapCreateMap2.putString(response.headers().name(i3), response.headers().value(i3));
        }
        WritableArray writableArrayCreateArray = Arguments.createArray();
        Iterator it = this.f14555r.iterator();
        while (it.hasNext()) {
            writableArrayCreateArray.pushString((String) it.next());
        }
        writableMapCreateMap.putArray("redirects", writableArrayCreateArray);
        writableMapCreateMap.putMap("headers", writableMapCreateMap2);
        Headers headers = response.headers();
        if (z10) {
            writableMapCreateMap.putString("respType", "blob");
            return writableMapCreateMap;
        }
        if (c(headers, "content-type").equalsIgnoreCase("text/")) {
            writableMapCreateMap.putString("respType", "text");
            return writableMapCreateMap;
        }
        if (c(headers, "content-type").contains(HttpHeaders.Values.APPLICATION_JSON)) {
            writableMapCreateMap.putString("respType", "json");
            return writableMapCreateMap;
        }
        writableMapCreateMap.putString("respType", "");
        return writableMapCreateMap;
    }

    public final void e(Object... objArr) {
        if (this.f14557t) {
            return;
        }
        this.j.invoke(objArr);
        this.f14557t = true;
    }

    public final void f() {
        HashMap map = x;
        String str = this.f14542b;
        if (map.containsKey(str)) {
            map.remove(str);
        }
        HashMap map2 = f14539y;
        if (map2.containsKey(str)) {
            map2.remove(str);
        }
        HashMap map3 = f14537A;
        if (map3.containsKey(str)) {
            map3.remove(str);
        }
        HashMap map4 = f14540z;
        if (map4.containsKey(str)) {
            map4.remove(str);
        }
        c cVar = this.f14549l;
        if (cVar != null) {
            cVar.getClass();
            try {
                File file = cVar.f14490g;
                if (file == null || !file.exists()) {
                    return;
                }
                cVar.f14490g.delete();
            } catch (Exception e10) {
                v.a(e10.getLocalizedMessage());
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x00be  */
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String string;
        Cursor cursorQuery;
        if ("android.intent.action.DOWNLOAD_COMPLETE".equals(intent.getAction())) {
            Context applicationContext = n.f14523b.getApplicationContext();
            if (intent.getExtras().getLong("extra_download_id") == this.k) {
                f();
                DownloadManager.Query query = new DownloadManager.Query();
                query.setFilterById(this.k);
                DownloadManager downloadManager = (DownloadManager) applicationContext.getSystemService("download");
                downloadManager.query(query);
                Cursor cursorQuery2 = downloadManager.query(query);
                String str = this.f14543d;
                if (cursorQuery2 == null) {
                    e(androidx.compose.foundation.text.o.C("Download manager failed to download from  ", str, ". Query was unsuccessful "), null, null);
                    return;
                }
                try {
                    if (cursorQuery2.moveToFirst()) {
                        int i3 = cursorQuery2.getInt(cursorQuery2.getColumnIndex("status"));
                        if (i3 == 16) {
                            e("Download manager failed to download from  " + str + ". Status Code = " + i3, null, null);
                            cursorQuery2.close();
                            return;
                        }
                        String string2 = cursorQuery2.getString(cursorQuery2.getColumnIndex("local_uri"));
                        if (string2 == null || (cursorQuery = applicationContext.getContentResolver().query(Uri.parse(string2), new String[]{"_data"}, null, null, null)) == null) {
                            string = null;
                        } else {
                            cursorQuery.moveToFirst();
                            string = cursorQuery.getString(0);
                            cursorQuery.close();
                        }
                    } else {
                        string = null;
                    }
                    cursorQuery2.close();
                    d dVar = this.f14541a;
                    if (dVar.f14495e.hasKey("path") || dVar.f14495e.hasKey("storeLocal")) {
                        try {
                            String str2 = this.f14546g;
                            if (!new File(str2).exists()) {
                                throw new Exception("Download manager download failed, the file does not downloaded to destination.");
                            }
                            e(null, "path", str2);
                            return;
                        } catch (Exception e10) {
                            e10.printStackTrace();
                            e(e10.getLocalizedMessage(), null);
                            return;
                        }
                    }
                    if (Build.VERSION.SDK_INT < 29 || !dVar.f14495e.hasKey("storeInDownloads") || !dVar.f14495e.getBoolean("storeInDownloads")) {
                        if (string == null) {
                            e("Download manager could not resolve downloaded file path.", "path", null);
                            return;
                        } else {
                            e(null, "path", string);
                            return;
                        }
                    }
                    Uri uriForDownloadedFile = downloadManager.getUriForDownloadedFile(this.k);
                    if (uriForDownloadedFile == null) {
                        e("Download manager could not resolve downloaded file uri.", "path", null);
                    } else {
                        e(null, "path", uriForDownloadedFile.toString());
                    }
                } catch (Throwable th) {
                    cursorQuery2.close();
                    throw th;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:107:0x028a  */
    /* JADX WARN: Code duplicated, block: B:110:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:115:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:116:0x02be  */
    /* JADX WARN: Code duplicated, block: B:118:0x02c6  */
    /* JADX WARN: Code duplicated, block: B:121:0x02e3 A[Catch: Exception -> 0x032f, TryCatch #0 {Exception -> 0x032f, blocks: (B:119:0x02db, B:121:0x02e3, B:123:0x02f1, B:125:0x0303, B:129:0x0314, B:132:0x031b, B:134:0x0322, B:137:0x0332, B:138:0x0337, B:139:0x0346, B:140:0x034b, B:144:0x0358, B:146:0x035f, B:147:0x0363, B:149:0x0369, B:151:0x0379, B:153:0x0381, B:154:0x0386, B:156:0x038e, B:157:0x0393, B:158:0x03a4, B:161:0x03b4, B:163:0x03ba, B:166:0x03c1, B:198:0x044d, B:224:0x053d, B:226:0x0559, B:227:0x0563, B:207:0x046c, B:209:0x0472, B:211:0x0478, B:214:0x0480, B:215:0x0486, B:216:0x0492, B:217:0x04b5, B:218:0x04d7, B:223:0x0521, B:222:0x0509, B:167:0x03cb, B:169:0x03d9, B:179:0x03fb, B:181:0x0403, B:184:0x040c, B:186:0x0416, B:189:0x0423, B:190:0x0428, B:192:0x0438, B:193:0x043b, B:195:0x0441, B:196:0x0444, B:197:0x0449, B:172:0x03e4, B:174:0x03ea, B:176:0x03f0, B:177:0x03f5, B:143:0x0355, B:232:0x059d, B:233:0x05a2, B:229:0x0594, B:230:0x059b, B:219:0x04fb), top: B:237:0x02db, inners: #2, #3, #5 }] */
    /* JADX WARN: Code duplicated, block: B:123:0x02f1 A[Catch: Exception -> 0x032f, TryCatch #0 {Exception -> 0x032f, blocks: (B:119:0x02db, B:121:0x02e3, B:123:0x02f1, B:125:0x0303, B:129:0x0314, B:132:0x031b, B:134:0x0322, B:137:0x0332, B:138:0x0337, B:139:0x0346, B:140:0x034b, B:144:0x0358, B:146:0x035f, B:147:0x0363, B:149:0x0369, B:151:0x0379, B:153:0x0381, B:154:0x0386, B:156:0x038e, B:157:0x0393, B:158:0x03a4, B:161:0x03b4, B:163:0x03ba, B:166:0x03c1, B:198:0x044d, B:224:0x053d, B:226:0x0559, B:227:0x0563, B:207:0x046c, B:209:0x0472, B:211:0x0478, B:214:0x0480, B:215:0x0486, B:216:0x0492, B:217:0x04b5, B:218:0x04d7, B:223:0x0521, B:222:0x0509, B:167:0x03cb, B:169:0x03d9, B:179:0x03fb, B:181:0x0403, B:184:0x040c, B:186:0x0416, B:189:0x0423, B:190:0x0428, B:192:0x0438, B:193:0x043b, B:195:0x0441, B:196:0x0444, B:197:0x0449, B:172:0x03e4, B:174:0x03ea, B:176:0x03f0, B:177:0x03f5, B:143:0x0355, B:232:0x059d, B:233:0x05a2, B:229:0x0594, B:230:0x059b, B:219:0x04fb), top: B:237:0x02db, inners: #2, #3, #5 }] */
    /* JADX WARN: Code duplicated, block: B:125:0x0303 A[Catch: Exception -> 0x032f, TryCatch #0 {Exception -> 0x032f, blocks: (B:119:0x02db, B:121:0x02e3, B:123:0x02f1, B:125:0x0303, B:129:0x0314, B:132:0x031b, B:134:0x0322, B:137:0x0332, B:138:0x0337, B:139:0x0346, B:140:0x034b, B:144:0x0358, B:146:0x035f, B:147:0x0363, B:149:0x0369, B:151:0x0379, B:153:0x0381, B:154:0x0386, B:156:0x038e, B:157:0x0393, B:158:0x03a4, B:161:0x03b4, B:163:0x03ba, B:166:0x03c1, B:198:0x044d, B:224:0x053d, B:226:0x0559, B:227:0x0563, B:207:0x046c, B:209:0x0472, B:211:0x0478, B:214:0x0480, B:215:0x0486, B:216:0x0492, B:217:0x04b5, B:218:0x04d7, B:223:0x0521, B:222:0x0509, B:167:0x03cb, B:169:0x03d9, B:179:0x03fb, B:181:0x0403, B:184:0x040c, B:186:0x0416, B:189:0x0423, B:190:0x0428, B:192:0x0438, B:193:0x043b, B:195:0x0441, B:196:0x0444, B:197:0x0449, B:172:0x03e4, B:174:0x03ea, B:176:0x03f0, B:177:0x03f5, B:143:0x0355, B:232:0x059d, B:233:0x05a2, B:229:0x0594, B:230:0x059b, B:219:0x04fb), top: B:237:0x02db, inners: #2, #3, #5 }] */
    /* JADX WARN: Code duplicated, block: B:146:0x035f A[Catch: Exception -> 0x032f, TryCatch #0 {Exception -> 0x032f, blocks: (B:119:0x02db, B:121:0x02e3, B:123:0x02f1, B:125:0x0303, B:129:0x0314, B:132:0x031b, B:134:0x0322, B:137:0x0332, B:138:0x0337, B:139:0x0346, B:140:0x034b, B:144:0x0358, B:146:0x035f, B:147:0x0363, B:149:0x0369, B:151:0x0379, B:153:0x0381, B:154:0x0386, B:156:0x038e, B:157:0x0393, B:158:0x03a4, B:161:0x03b4, B:163:0x03ba, B:166:0x03c1, B:198:0x044d, B:224:0x053d, B:226:0x0559, B:227:0x0563, B:207:0x046c, B:209:0x0472, B:211:0x0478, B:214:0x0480, B:215:0x0486, B:216:0x0492, B:217:0x04b5, B:218:0x04d7, B:223:0x0521, B:222:0x0509, B:167:0x03cb, B:169:0x03d9, B:179:0x03fb, B:181:0x0403, B:184:0x040c, B:186:0x0416, B:189:0x0423, B:190:0x0428, B:192:0x0438, B:193:0x043b, B:195:0x0441, B:196:0x0444, B:197:0x0449, B:172:0x03e4, B:174:0x03ea, B:176:0x03f0, B:177:0x03f5, B:143:0x0355, B:232:0x059d, B:233:0x05a2, B:229:0x0594, B:230:0x059b, B:219:0x04fb), top: B:237:0x02db, inners: #2, #3, #5 }] */
    /* JADX WARN: Code duplicated, block: B:149:0x0369 A[Catch: Exception -> 0x032f, TryCatch #0 {Exception -> 0x032f, blocks: (B:119:0x02db, B:121:0x02e3, B:123:0x02f1, B:125:0x0303, B:129:0x0314, B:132:0x031b, B:134:0x0322, B:137:0x0332, B:138:0x0337, B:139:0x0346, B:140:0x034b, B:144:0x0358, B:146:0x035f, B:147:0x0363, B:149:0x0369, B:151:0x0379, B:153:0x0381, B:154:0x0386, B:156:0x038e, B:157:0x0393, B:158:0x03a4, B:161:0x03b4, B:163:0x03ba, B:166:0x03c1, B:198:0x044d, B:224:0x053d, B:226:0x0559, B:227:0x0563, B:207:0x046c, B:209:0x0472, B:211:0x0478, B:214:0x0480, B:215:0x0486, B:216:0x0492, B:217:0x04b5, B:218:0x04d7, B:223:0x0521, B:222:0x0509, B:167:0x03cb, B:169:0x03d9, B:179:0x03fb, B:181:0x0403, B:184:0x040c, B:186:0x0416, B:189:0x0423, B:190:0x0428, B:192:0x0438, B:193:0x043b, B:195:0x0441, B:196:0x0444, B:197:0x0449, B:172:0x03e4, B:174:0x03ea, B:176:0x03f0, B:177:0x03f5, B:143:0x0355, B:232:0x059d, B:233:0x05a2, B:229:0x0594, B:230:0x059b, B:219:0x04fb), top: B:237:0x02db, inners: #2, #3, #5 }] */
    /* JADX WARN: Code duplicated, block: B:167:0x03cb A[Catch: Exception -> 0x032f, TryCatch #0 {Exception -> 0x032f, blocks: (B:119:0x02db, B:121:0x02e3, B:123:0x02f1, B:125:0x0303, B:129:0x0314, B:132:0x031b, B:134:0x0322, B:137:0x0332, B:138:0x0337, B:139:0x0346, B:140:0x034b, B:144:0x0358, B:146:0x035f, B:147:0x0363, B:149:0x0369, B:151:0x0379, B:153:0x0381, B:154:0x0386, B:156:0x038e, B:157:0x0393, B:158:0x03a4, B:161:0x03b4, B:163:0x03ba, B:166:0x03c1, B:198:0x044d, B:224:0x053d, B:226:0x0559, B:227:0x0563, B:207:0x046c, B:209:0x0472, B:211:0x0478, B:214:0x0480, B:215:0x0486, B:216:0x0492, B:217:0x04b5, B:218:0x04d7, B:223:0x0521, B:222:0x0509, B:167:0x03cb, B:169:0x03d9, B:179:0x03fb, B:181:0x0403, B:184:0x040c, B:186:0x0416, B:189:0x0423, B:190:0x0428, B:192:0x0438, B:193:0x043b, B:195:0x0441, B:196:0x0444, B:197:0x0449, B:172:0x03e4, B:174:0x03ea, B:176:0x03f0, B:177:0x03f5, B:143:0x0355, B:232:0x059d, B:233:0x05a2, B:229:0x0594, B:230:0x059b, B:219:0x04fb), top: B:237:0x02db, inners: #2, #3, #5 }] */
    /* JADX WARN: Code duplicated, block: B:169:0x03d9 A[Catch: Exception -> 0x032f, TryCatch #0 {Exception -> 0x032f, blocks: (B:119:0x02db, B:121:0x02e3, B:123:0x02f1, B:125:0x0303, B:129:0x0314, B:132:0x031b, B:134:0x0322, B:137:0x0332, B:138:0x0337, B:139:0x0346, B:140:0x034b, B:144:0x0358, B:146:0x035f, B:147:0x0363, B:149:0x0369, B:151:0x0379, B:153:0x0381, B:154:0x0386, B:156:0x038e, B:157:0x0393, B:158:0x03a4, B:161:0x03b4, B:163:0x03ba, B:166:0x03c1, B:198:0x044d, B:224:0x053d, B:226:0x0559, B:227:0x0563, B:207:0x046c, B:209:0x0472, B:211:0x0478, B:214:0x0480, B:215:0x0486, B:216:0x0492, B:217:0x04b5, B:218:0x04d7, B:223:0x0521, B:222:0x0509, B:167:0x03cb, B:169:0x03d9, B:179:0x03fb, B:181:0x0403, B:184:0x040c, B:186:0x0416, B:189:0x0423, B:190:0x0428, B:192:0x0438, B:193:0x043b, B:195:0x0441, B:196:0x0444, B:197:0x0449, B:172:0x03e4, B:174:0x03ea, B:176:0x03f0, B:177:0x03f5, B:143:0x0355, B:232:0x059d, B:233:0x05a2, B:229:0x0594, B:230:0x059b, B:219:0x04fb), top: B:237:0x02db, inners: #2, #3, #5 }] */
    /* JADX WARN: Code duplicated, block: B:170:0x03e0  */
    /* JADX WARN: Code duplicated, block: B:172:0x03e4 A[Catch: Exception -> 0x032f, TryCatch #0 {Exception -> 0x032f, blocks: (B:119:0x02db, B:121:0x02e3, B:123:0x02f1, B:125:0x0303, B:129:0x0314, B:132:0x031b, B:134:0x0322, B:137:0x0332, B:138:0x0337, B:139:0x0346, B:140:0x034b, B:144:0x0358, B:146:0x035f, B:147:0x0363, B:149:0x0369, B:151:0x0379, B:153:0x0381, B:154:0x0386, B:156:0x038e, B:157:0x0393, B:158:0x03a4, B:161:0x03b4, B:163:0x03ba, B:166:0x03c1, B:198:0x044d, B:224:0x053d, B:226:0x0559, B:227:0x0563, B:207:0x046c, B:209:0x0472, B:211:0x0478, B:214:0x0480, B:215:0x0486, B:216:0x0492, B:217:0x04b5, B:218:0x04d7, B:223:0x0521, B:222:0x0509, B:167:0x03cb, B:169:0x03d9, B:179:0x03fb, B:181:0x0403, B:184:0x040c, B:186:0x0416, B:189:0x0423, B:190:0x0428, B:192:0x0438, B:193:0x043b, B:195:0x0441, B:196:0x0444, B:197:0x0449, B:172:0x03e4, B:174:0x03ea, B:176:0x03f0, B:177:0x03f5, B:143:0x0355, B:232:0x059d, B:233:0x05a2, B:229:0x0594, B:230:0x059b, B:219:0x04fb), top: B:237:0x02db, inners: #2, #3, #5 }] */
    /* JADX WARN: Code duplicated, block: B:174:0x03ea A[Catch: Exception -> 0x032f, TryCatch #0 {Exception -> 0x032f, blocks: (B:119:0x02db, B:121:0x02e3, B:123:0x02f1, B:125:0x0303, B:129:0x0314, B:132:0x031b, B:134:0x0322, B:137:0x0332, B:138:0x0337, B:139:0x0346, B:140:0x034b, B:144:0x0358, B:146:0x035f, B:147:0x0363, B:149:0x0369, B:151:0x0379, B:153:0x0381, B:154:0x0386, B:156:0x038e, B:157:0x0393, B:158:0x03a4, B:161:0x03b4, B:163:0x03ba, B:166:0x03c1, B:198:0x044d, B:224:0x053d, B:226:0x0559, B:227:0x0563, B:207:0x046c, B:209:0x0472, B:211:0x0478, B:214:0x0480, B:215:0x0486, B:216:0x0492, B:217:0x04b5, B:218:0x04d7, B:223:0x0521, B:222:0x0509, B:167:0x03cb, B:169:0x03d9, B:179:0x03fb, B:181:0x0403, B:184:0x040c, B:186:0x0416, B:189:0x0423, B:190:0x0428, B:192:0x0438, B:193:0x043b, B:195:0x0441, B:196:0x0444, B:197:0x0449, B:172:0x03e4, B:174:0x03ea, B:176:0x03f0, B:177:0x03f5, B:143:0x0355, B:232:0x059d, B:233:0x05a2, B:229:0x0594, B:230:0x059b, B:219:0x04fb), top: B:237:0x02db, inners: #2, #3, #5 }] */
    /* JADX WARN: Code duplicated, block: B:176:0x03f0 A[Catch: Exception -> 0x032f, TryCatch #0 {Exception -> 0x032f, blocks: (B:119:0x02db, B:121:0x02e3, B:123:0x02f1, B:125:0x0303, B:129:0x0314, B:132:0x031b, B:134:0x0322, B:137:0x0332, B:138:0x0337, B:139:0x0346, B:140:0x034b, B:144:0x0358, B:146:0x035f, B:147:0x0363, B:149:0x0369, B:151:0x0379, B:153:0x0381, B:154:0x0386, B:156:0x038e, B:157:0x0393, B:158:0x03a4, B:161:0x03b4, B:163:0x03ba, B:166:0x03c1, B:198:0x044d, B:224:0x053d, B:226:0x0559, B:227:0x0563, B:207:0x046c, B:209:0x0472, B:211:0x0478, B:214:0x0480, B:215:0x0486, B:216:0x0492, B:217:0x04b5, B:218:0x04d7, B:223:0x0521, B:222:0x0509, B:167:0x03cb, B:169:0x03d9, B:179:0x03fb, B:181:0x0403, B:184:0x040c, B:186:0x0416, B:189:0x0423, B:190:0x0428, B:192:0x0438, B:193:0x043b, B:195:0x0441, B:196:0x0444, B:197:0x0449, B:172:0x03e4, B:174:0x03ea, B:176:0x03f0, B:177:0x03f5, B:143:0x0355, B:232:0x059d, B:233:0x05a2, B:229:0x0594, B:230:0x059b, B:219:0x04fb), top: B:237:0x02db, inners: #2, #3, #5 }] */
    /* JADX WARN: Code duplicated, block: B:179:0x03fb A[Catch: Exception -> 0x032f, TryCatch #0 {Exception -> 0x032f, blocks: (B:119:0x02db, B:121:0x02e3, B:123:0x02f1, B:125:0x0303, B:129:0x0314, B:132:0x031b, B:134:0x0322, B:137:0x0332, B:138:0x0337, B:139:0x0346, B:140:0x034b, B:144:0x0358, B:146:0x035f, B:147:0x0363, B:149:0x0369, B:151:0x0379, B:153:0x0381, B:154:0x0386, B:156:0x038e, B:157:0x0393, B:158:0x03a4, B:161:0x03b4, B:163:0x03ba, B:166:0x03c1, B:198:0x044d, B:224:0x053d, B:226:0x0559, B:227:0x0563, B:207:0x046c, B:209:0x0472, B:211:0x0478, B:214:0x0480, B:215:0x0486, B:216:0x0492, B:217:0x04b5, B:218:0x04d7, B:223:0x0521, B:222:0x0509, B:167:0x03cb, B:169:0x03d9, B:179:0x03fb, B:181:0x0403, B:184:0x040c, B:186:0x0416, B:189:0x0423, B:190:0x0428, B:192:0x0438, B:193:0x043b, B:195:0x0441, B:196:0x0444, B:197:0x0449, B:172:0x03e4, B:174:0x03ea, B:176:0x03f0, B:177:0x03f5, B:143:0x0355, B:232:0x059d, B:233:0x05a2, B:229:0x0594, B:230:0x059b, B:219:0x04fb), top: B:237:0x02db, inners: #2, #3, #5 }] */
    /* JADX WARN: Code duplicated, block: B:181:0x0403 A[Catch: Exception -> 0x032f, TryCatch #0 {Exception -> 0x032f, blocks: (B:119:0x02db, B:121:0x02e3, B:123:0x02f1, B:125:0x0303, B:129:0x0314, B:132:0x031b, B:134:0x0322, B:137:0x0332, B:138:0x0337, B:139:0x0346, B:140:0x034b, B:144:0x0358, B:146:0x035f, B:147:0x0363, B:149:0x0369, B:151:0x0379, B:153:0x0381, B:154:0x0386, B:156:0x038e, B:157:0x0393, B:158:0x03a4, B:161:0x03b4, B:163:0x03ba, B:166:0x03c1, B:198:0x044d, B:224:0x053d, B:226:0x0559, B:227:0x0563, B:207:0x046c, B:209:0x0472, B:211:0x0478, B:214:0x0480, B:215:0x0486, B:216:0x0492, B:217:0x04b5, B:218:0x04d7, B:223:0x0521, B:222:0x0509, B:167:0x03cb, B:169:0x03d9, B:179:0x03fb, B:181:0x0403, B:184:0x040c, B:186:0x0416, B:189:0x0423, B:190:0x0428, B:192:0x0438, B:193:0x043b, B:195:0x0441, B:196:0x0444, B:197:0x0449, B:172:0x03e4, B:174:0x03ea, B:176:0x03f0, B:177:0x03f5, B:143:0x0355, B:232:0x059d, B:233:0x05a2, B:229:0x0594, B:230:0x059b, B:219:0x04fb), top: B:237:0x02db, inners: #2, #3, #5 }] */
    /* JADX WARN: Code duplicated, block: B:197:0x0449 A[Catch: Exception -> 0x032f, TryCatch #0 {Exception -> 0x032f, blocks: (B:119:0x02db, B:121:0x02e3, B:123:0x02f1, B:125:0x0303, B:129:0x0314, B:132:0x031b, B:134:0x0322, B:137:0x0332, B:138:0x0337, B:139:0x0346, B:140:0x034b, B:144:0x0358, B:146:0x035f, B:147:0x0363, B:149:0x0369, B:151:0x0379, B:153:0x0381, B:154:0x0386, B:156:0x038e, B:157:0x0393, B:158:0x03a4, B:161:0x03b4, B:163:0x03ba, B:166:0x03c1, B:198:0x044d, B:224:0x053d, B:226:0x0559, B:227:0x0563, B:207:0x046c, B:209:0x0472, B:211:0x0478, B:214:0x0480, B:215:0x0486, B:216:0x0492, B:217:0x04b5, B:218:0x04d7, B:223:0x0521, B:222:0x0509, B:167:0x03cb, B:169:0x03d9, B:179:0x03fb, B:181:0x0403, B:184:0x040c, B:186:0x0416, B:189:0x0423, B:190:0x0428, B:192:0x0438, B:193:0x043b, B:195:0x0441, B:196:0x0444, B:197:0x0449, B:172:0x03e4, B:174:0x03ea, B:176:0x03f0, B:177:0x03f5, B:143:0x0355, B:232:0x059d, B:233:0x05a2, B:229:0x0594, B:230:0x059b, B:219:0x04fb), top: B:237:0x02db, inners: #2, #3, #5 }] */
    /* JADX WARN: Code duplicated, block: B:200:0x0461  */
    /* JADX WARN: Code duplicated, block: B:202:0x0464  */
    /* JADX WARN: Code duplicated, block: B:204:0x0467  */
    /* JADX WARN: Code duplicated, block: B:206:0x046a  */
    /* JADX WARN: Code duplicated, block: B:207:0x046c A[Catch: Exception -> 0x032f, TryCatch #0 {Exception -> 0x032f, blocks: (B:119:0x02db, B:121:0x02e3, B:123:0x02f1, B:125:0x0303, B:129:0x0314, B:132:0x031b, B:134:0x0322, B:137:0x0332, B:138:0x0337, B:139:0x0346, B:140:0x034b, B:144:0x0358, B:146:0x035f, B:147:0x0363, B:149:0x0369, B:151:0x0379, B:153:0x0381, B:154:0x0386, B:156:0x038e, B:157:0x0393, B:158:0x03a4, B:161:0x03b4, B:163:0x03ba, B:166:0x03c1, B:198:0x044d, B:224:0x053d, B:226:0x0559, B:227:0x0563, B:207:0x046c, B:209:0x0472, B:211:0x0478, B:214:0x0480, B:215:0x0486, B:216:0x0492, B:217:0x04b5, B:218:0x04d7, B:223:0x0521, B:222:0x0509, B:167:0x03cb, B:169:0x03d9, B:179:0x03fb, B:181:0x0403, B:184:0x040c, B:186:0x0416, B:189:0x0423, B:190:0x0428, B:192:0x0438, B:193:0x043b, B:195:0x0441, B:196:0x0444, B:197:0x0449, B:172:0x03e4, B:174:0x03ea, B:176:0x03f0, B:177:0x03f5, B:143:0x0355, B:232:0x059d, B:233:0x05a2, B:229:0x0594, B:230:0x059b, B:219:0x04fb), top: B:237:0x02db, inners: #2, #3, #5 }] */
    /* JADX WARN: Code duplicated, block: B:213:0x047e  */
    /* JADX WARN: Code duplicated, block: B:216:0x0492 A[Catch: Exception -> 0x032f, TryCatch #0 {Exception -> 0x032f, blocks: (B:119:0x02db, B:121:0x02e3, B:123:0x02f1, B:125:0x0303, B:129:0x0314, B:132:0x031b, B:134:0x0322, B:137:0x0332, B:138:0x0337, B:139:0x0346, B:140:0x034b, B:144:0x0358, B:146:0x035f, B:147:0x0363, B:149:0x0369, B:151:0x0379, B:153:0x0381, B:154:0x0386, B:156:0x038e, B:157:0x0393, B:158:0x03a4, B:161:0x03b4, B:163:0x03ba, B:166:0x03c1, B:198:0x044d, B:224:0x053d, B:226:0x0559, B:227:0x0563, B:207:0x046c, B:209:0x0472, B:211:0x0478, B:214:0x0480, B:215:0x0486, B:216:0x0492, B:217:0x04b5, B:218:0x04d7, B:223:0x0521, B:222:0x0509, B:167:0x03cb, B:169:0x03d9, B:179:0x03fb, B:181:0x0403, B:184:0x040c, B:186:0x0416, B:189:0x0423, B:190:0x0428, B:192:0x0438, B:193:0x043b, B:195:0x0441, B:196:0x0444, B:197:0x0449, B:172:0x03e4, B:174:0x03ea, B:176:0x03f0, B:177:0x03f5, B:143:0x0355, B:232:0x059d, B:233:0x05a2, B:229:0x0594, B:230:0x059b, B:219:0x04fb), top: B:237:0x02db, inners: #2, #3, #5 }] */
    /* JADX WARN: Code duplicated, block: B:217:0x04b5 A[Catch: Exception -> 0x032f, TryCatch #0 {Exception -> 0x032f, blocks: (B:119:0x02db, B:121:0x02e3, B:123:0x02f1, B:125:0x0303, B:129:0x0314, B:132:0x031b, B:134:0x0322, B:137:0x0332, B:138:0x0337, B:139:0x0346, B:140:0x034b, B:144:0x0358, B:146:0x035f, B:147:0x0363, B:149:0x0369, B:151:0x0379, B:153:0x0381, B:154:0x0386, B:156:0x038e, B:157:0x0393, B:158:0x03a4, B:161:0x03b4, B:163:0x03ba, B:166:0x03c1, B:198:0x044d, B:224:0x053d, B:226:0x0559, B:227:0x0563, B:207:0x046c, B:209:0x0472, B:211:0x0478, B:214:0x0480, B:215:0x0486, B:216:0x0492, B:217:0x04b5, B:218:0x04d7, B:223:0x0521, B:222:0x0509, B:167:0x03cb, B:169:0x03d9, B:179:0x03fb, B:181:0x0403, B:184:0x040c, B:186:0x0416, B:189:0x0423, B:190:0x0428, B:192:0x0438, B:193:0x043b, B:195:0x0441, B:196:0x0444, B:197:0x0449, B:172:0x03e4, B:174:0x03ea, B:176:0x03f0, B:177:0x03f5, B:143:0x0355, B:232:0x059d, B:233:0x05a2, B:229:0x0594, B:230:0x059b, B:219:0x04fb), top: B:237:0x02db, inners: #2, #3, #5 }] */
    /* JADX WARN: Code duplicated, block: B:218:0x04d7 A[Catch: Exception -> 0x032f, TRY_LEAVE, TryCatch #0 {Exception -> 0x032f, blocks: (B:119:0x02db, B:121:0x02e3, B:123:0x02f1, B:125:0x0303, B:129:0x0314, B:132:0x031b, B:134:0x0322, B:137:0x0332, B:138:0x0337, B:139:0x0346, B:140:0x034b, B:144:0x0358, B:146:0x035f, B:147:0x0363, B:149:0x0369, B:151:0x0379, B:153:0x0381, B:154:0x0386, B:156:0x038e, B:157:0x0393, B:158:0x03a4, B:161:0x03b4, B:163:0x03ba, B:166:0x03c1, B:198:0x044d, B:224:0x053d, B:226:0x0559, B:227:0x0563, B:207:0x046c, B:209:0x0472, B:211:0x0478, B:214:0x0480, B:215:0x0486, B:216:0x0492, B:217:0x04b5, B:218:0x04d7, B:223:0x0521, B:222:0x0509, B:167:0x03cb, B:169:0x03d9, B:179:0x03fb, B:181:0x0403, B:184:0x040c, B:186:0x0416, B:189:0x0423, B:190:0x0428, B:192:0x0438, B:193:0x043b, B:195:0x0441, B:196:0x0444, B:197:0x0449, B:172:0x03e4, B:174:0x03ea, B:176:0x03f0, B:177:0x03f5, B:143:0x0355, B:232:0x059d, B:233:0x05a2, B:229:0x0594, B:230:0x059b, B:219:0x04fb), top: B:237:0x02db, inners: #2, #3, #5 }] */
    /* JADX WARN: Code duplicated, block: B:226:0x0559 A[Catch: Exception -> 0x032f, TryCatch #0 {Exception -> 0x032f, blocks: (B:119:0x02db, B:121:0x02e3, B:123:0x02f1, B:125:0x0303, B:129:0x0314, B:132:0x031b, B:134:0x0322, B:137:0x0332, B:138:0x0337, B:139:0x0346, B:140:0x034b, B:144:0x0358, B:146:0x035f, B:147:0x0363, B:149:0x0369, B:151:0x0379, B:153:0x0381, B:154:0x0386, B:156:0x038e, B:157:0x0393, B:158:0x03a4, B:161:0x03b4, B:163:0x03ba, B:166:0x03c1, B:198:0x044d, B:224:0x053d, B:226:0x0559, B:227:0x0563, B:207:0x046c, B:209:0x0472, B:211:0x0478, B:214:0x0480, B:215:0x0486, B:216:0x0492, B:217:0x04b5, B:218:0x04d7, B:223:0x0521, B:222:0x0509, B:167:0x03cb, B:169:0x03d9, B:179:0x03fb, B:181:0x0403, B:184:0x040c, B:186:0x0416, B:189:0x0423, B:190:0x0428, B:192:0x0438, B:193:0x043b, B:195:0x0441, B:196:0x0444, B:197:0x0449, B:172:0x03e4, B:174:0x03ea, B:176:0x03f0, B:177:0x03f5, B:143:0x0355, B:232:0x059d, B:233:0x05a2, B:229:0x0594, B:230:0x059b, B:219:0x04fb), top: B:237:0x02db, inners: #2, #3, #5 }] */
    /* JADX WARN: Code duplicated, block: B:240:0x0594 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:250:0x0337 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:256:0x0393 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:257:0x0386 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:258:0x0381 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:259:0x038e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:260:0x0379 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:263:0x0363 A[SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:118:0x02c6, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:218:0x04d7, please report this as an issue */
    @Override // java.lang.Runnable
    public final void run() {
        String string;
        File file;
        String str;
        OkHttpClient.Builder builderNewBuilder;
        Request.Builder builder;
        HashMap map;
        boolean zEqualsIgnoreCase;
        ReadableArray readableArray;
        String str2;
        OkHttpClient.Builder builder2;
        String lowerCase;
        ReadableArray readableArray2;
        boolean zEqualsIgnoreCase2;
        int iOrdinal;
        OkHttpClient.Builder builder3;
        ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator;
        String strNextKey;
        String string2;
        ConnectivityManager connectivityManager;
        Network[] allNetworks;
        int length;
        int i3;
        Network network;
        NetworkCapabilities networkCapabilities;
        String str3 = this.c;
        Context applicationContext = n.f14523b.getApplicationContext();
        d dVar = this.f14541a;
        ReadableMap readableMap = dVar.f14495e;
        Boolean bool = dVar.f14501m;
        long j = dVar.k;
        String str4 = dVar.f14494d;
        ReadableMap readableMap2 = dVar.f14495e;
        String str5 = this.f14543d;
        ReadableMap readableMap3 = this.f14548i;
        String str6 = this.f14542b;
        if (readableMap != null && readableMap.hasKey("useDownloadManager") && readableMap2.getBoolean("useDownloadManager")) {
            DownloadManager.Request request = new DownloadManager.Request(Uri.parse(str5));
            if (readableMap2.hasKey("notification") && readableMap2.getBoolean("notification")) {
                request.setNotificationVisibility(1);
            } else {
                request.setNotificationVisibility(2);
            }
            if (readableMap2.hasKey("title")) {
                request.setTitle(readableMap2.getString("title"));
            }
            if (readableMap2.hasKey("description")) {
                request.setDescription(readableMap2.getString("description"));
            }
            if (readableMap2.hasKey("path")) {
                String string3 = readableMap2.getString("path");
                File file2 = new File(string3);
                File parentFile = file2.getParentFile();
                if (!file2.exists() && parentFile != null && !parentFile.exists() && !parentFile.mkdirs() && !parentFile.exists()) {
                    e(androidx.compose.foundation.text.o.C("Failed to create parent directory of '", string3, "'"), null, null);
                    return;
                }
                request.setDestinationUri(Uri.parse("file://" + string3));
                this.f14546g = string3;
            }
            if (readableMap2.hasKey("storeLocal") && readableMap2.getBoolean("storeLocal")) {
                StringBuilder sbW = androidx.compose.foundation.text.o.w((String) g.d(n.f14523b).get("DownloadDir"));
                sbW.append(UUID.randomUUID().toString());
                String string4 = sbW.toString();
                File file3 = new File(string4);
                File parentFile2 = file3.getParentFile();
                if (!file3.exists() && parentFile2 != null && !parentFile2.exists() && !parentFile2.mkdirs() && !parentFile2.exists()) {
                    e(androidx.compose.foundation.text.o.C("Failed to create parent directory of '", string4, "'"), null, null);
                    return;
                }
                request.setDestinationUri(Uri.parse("file://" + string4));
                this.f14546g = string4;
            }
            if (readableMap2.hasKey("mime")) {
                request.setMimeType(readableMap2.getString("mime"));
            }
            if (readableMap2.hasKey("mediaScannable") && readableMap2.getBoolean("mediaScannable")) {
                request.allowScanningByMediaScanner();
            }
            if (Build.VERSION.SDK_INT >= 29 && readableMap2.hasKey("storeInDownloads") && readableMap2.getBoolean("storeInDownloads")) {
                String string5 = readableMap2.getString("title");
                if (string5 == null || string5.isEmpty()) {
                    string5 = UUID.randomUUID().toString();
                }
                if (str4 != null && !str4.isEmpty()) {
                    string5 = androidx.compose.foundation.text.o.o(string5, ".", str4);
                }
                request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, string5);
            }
            ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator2 = readableMap3.keySetIterator();
            while (readableMapKeySetIteratorKeySetIterator2.hasNextKey()) {
                String strNextKey2 = readableMapKeySetIteratorKeySetIterator2.nextKey();
                request.addRequestHeader(strNextKey2, readableMap3.getString(strNextKey2));
            }
            try {
                URL url = new URL(str5);
                request.addRequestHeader(HttpHeaders.Names.COOKIE, CookieManager.getInstance().getCookie(url.getProtocol() + "://" + url.getHost()));
            } catch (MalformedURLException e10) {
                e10.printStackTrace();
            }
            long jEnqueue = ((DownloadManager) applicationContext.getSystemService("download")).enqueue(request);
            this.k = jEnqueue;
            f14539y.put(str6, Long.valueOf(jEnqueue));
            if (Build.VERSION.SDK_INT >= 34) {
                applicationContext.registerReceiver(this, new IntentFilter("android.intent.action.DOWNLOAD_COMPLETE"), 2);
            } else {
                applicationContext.registerReceiver(this, new IntentFilter("android.intent.action.DOWNLOAD_COMPLETE"));
            }
            this.f14559v = this.f14558u.scheduleAtFixedRate(new i(this, 1), 0L, 100L, TimeUnit.MILLISECONDS);
            return;
        }
        String strK = (str4 == null || str4.isEmpty()) ? "" : D0.c.k(".", str4);
        String str7 = dVar.f14498h;
        if (str7 != null) {
            try {
                try {
                    MessageDigest messageDigest = MessageDigest.getInstance(MessageDigestAlgorithms.MD5);
                    messageDigest.update(str7.getBytes());
                    byte[] bArrDigest = messageDigest.digest();
                    StringBuilder sb2 = new StringBuilder();
                    int i10 = 0;
                    for (int length2 = bArrDigest.length; i10 < length2; length2 = length2) {
                        byte[] bArr = bArrDigest;
                        sb2.append(String.format(Locale.ROOT, "%02x", Integer.valueOf(bArr[i10] & 255)));
                        i10++;
                        bArrDigest = bArr;
                    }
                    string = sb2.toString();
                } catch (Exception e11) {
                    e11.printStackTrace();
                    string = null;
                    if (string == null) {
                        string = str6;
                    }
                    file = new File(g.e(string) + strK);
                    if (file.exists()) {
                        e(null, "path", file.getAbsolutePath());
                        return;
                    }
                    str = dVar.c;
                    if (str != null) {
                        this.f14545f = str;
                    } else if (dVar.f14492a.booleanValue()) {
                        this.f14545f = g.e(string) + strK;
                    }
                    if (!dVar.f14496f.booleanValue()) {
                        try {
                            throw new IllegalStateException("Use of own trust manager but none defined");
                        } catch (Exception e12) {
                            throw new RuntimeException(e12);
                        }
                    }
                    builderNewBuilder = this.f14556s.newBuilder();
                    if (dVar.f14497g.booleanValue()) {
                        connectivityManager = (ConnectivityManager) n.f14523b.getSystemService("connectivity");
                        allNetworks = connectivityManager.getAllNetworks();
                        length = allNetworks.length;
                        i3 = 0;
                        while (true) {
                            if (i3 < length) {
                                e("No available WiFi connections.", null, null);
                                f();
                                return;
                            }
                            network = allNetworks[i3];
                            NetworkInfo networkInfo = connectivityManager.getNetworkInfo(network);
                            Network[] networkArr = allNetworks;
                            networkCapabilities = connectivityManager.getNetworkCapabilities(network);
                            if (networkCapabilities != null) {
                                builderNewBuilder.proxy(Proxy.NO_PROXY);
                                builderNewBuilder.socketFactory(network.getSocketFactory());
                                break;
                            }
                            i3++;
                            allNetworks = networkArr;
                        }
                    }
                    builder = new Request.Builder();
                    try {
                        builder.url(new URL(str5));
                    } catch (MalformedURLException e13) {
                        e13.printStackTrace();
                    }
                    map = new HashMap();
                    if (readableMap3 != null) {
                        readableMapKeySetIteratorKeySetIterator = readableMap3.keySetIterator();
                        while (readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
                            strNextKey = readableMapKeySetIteratorKeySetIterator.nextKey();
                            string2 = readableMap3.getString(strNextKey);
                            if (strNextKey.equalsIgnoreCase("RNFB-Response")) {
                                Locale locale = Locale.ROOT;
                                builder.header(strNextKey.toLowerCase(locale), string2);
                                map.put(strNextKey.toLowerCase(locale), string2);
                            } else if (string2.equalsIgnoreCase(HttpHeaders.Values.BASE64)) {
                                this.f14552o = ReactNativeBlobUtilReq$ResponseFormat.BASE64;
                            } else if (string2.equalsIgnoreCase("utf8")) {
                                this.f14552o = ReactNativeBlobUtilReq$ResponseFormat.UTF8;
                            }
                        }
                    }
                    zEqualsIgnoreCase = str3.equalsIgnoreCase("post");
                    readableArray = this.f14547h;
                    str2 = this.f14544e;
                    if (zEqualsIgnoreCase) {
                        String strB = b(map, "Content-Type");
                        builder2 = builderNewBuilder;
                        Locale locale2 = Locale.ROOT;
                        lowerCase = strB.toLowerCase(locale2);
                        if (readableArray != null) {
                            readableArray2 = readableArray;
                            this.f14550m = ReactNativeBlobUtilReq$RequestType.Form;
                        } else {
                            readableArray2 = readableArray;
                            if (lowerCase != null) {
                                if (!lowerCase.equalsIgnoreCase("")) {
                                    builder.header("Content-Type", "application/octet-stream");
                                }
                                this.f14550m = ReactNativeBlobUtilReq$RequestType.SingleFile;
                            } else {
                                if (!lowerCase.equalsIgnoreCase("")) {
                                    builder.header("Content-Type", "application/octet-stream");
                                }
                                this.f14550m = ReactNativeBlobUtilReq$RequestType.SingleFile;
                            }
                        }
                        if (str2 != null) {
                            if (str2.startsWith("ReactNativeBlobUtil-file://")) {
                                this.f14550m = ReactNativeBlobUtilReq$RequestType.SingleFile;
                            } else {
                                this.f14550m = ReactNativeBlobUtilReq$RequestType.SingleFile;
                            }
                        }
                    } else {
                        String strB2 = b(map, "Content-Type");
                        builder2 = builderNewBuilder;
                        Locale locale3 = Locale.ROOT;
                        lowerCase = strB2.toLowerCase(locale3);
                        if (readableArray != null) {
                            readableArray2 = readableArray;
                            this.f14550m = ReactNativeBlobUtilReq$RequestType.Form;
                        } else {
                            readableArray2 = readableArray;
                            if (lowerCase != null) {
                                if (!lowerCase.equalsIgnoreCase("")) {
                                    builder.header("Content-Type", "application/octet-stream");
                                }
                                this.f14550m = ReactNativeBlobUtilReq$RequestType.SingleFile;
                            } else {
                                if (!lowerCase.equalsIgnoreCase("")) {
                                    builder.header("Content-Type", "application/octet-stream");
                                }
                                this.f14550m = ReactNativeBlobUtilReq$RequestType.SingleFile;
                            }
                        }
                        if (str2 != null) {
                            if (str2.startsWith("ReactNativeBlobUtil-file://")) {
                                this.f14550m = ReactNativeBlobUtilReq$RequestType.SingleFile;
                            } else {
                                this.f14550m = ReactNativeBlobUtilReq$RequestType.SingleFile;
                            }
                        }
                    }
                    zEqualsIgnoreCase2 = b(map, HttpHeaders.Names.TRANSFER_ENCODING).equalsIgnoreCase(HttpHeaders.Values.CHUNKED);
                    iOrdinal = this.f14550m.ordinal();
                    if (iOrdinal != 0) {
                        String str8 = "ReactNativeBlobUtil-" + str6;
                        c cVar = new c(str6);
                        cVar.f14491h = Boolean.valueOf(zEqualsIgnoreCase2);
                        cVar.f14488e = this.f14550m;
                        cVar.f14486b = readableArray2;
                        try {
                            File fileA = cVar.a();
                            cVar.f14490g = fileA;
                            cVar.f14485a = fileA.length();
                        } catch (Exception e14) {
                            e14.printStackTrace();
                            v.a("ReactNativeBlobUtil failed to create request multipart body :" + e14.getLocalizedMessage());
                        }
                        cVar.f14489f = MediaType.parse("multipart/form-data; boundary=" + str8);
                        this.f14549l = cVar;
                        builder.method(str3, cVar);
                    } else if (iOrdinal != 1) {
                        c cVar2 = new c(str6);
                        cVar2.f14491h = Boolean.valueOf(zEqualsIgnoreCase2);
                        cVar2.f14488e = this.f14550m;
                        cVar2.f(str2);
                        cVar2.f14489f = MediaType.parse(b(map, "content-type"));
                        this.f14549l = cVar2;
                        builder.method(str3, cVar2);
                    } else if (iOrdinal != 2) {
                        c cVar3 = new c(str6);
                        cVar3.f14491h = Boolean.valueOf(zEqualsIgnoreCase2);
                        cVar3.f14488e = this.f14550m;
                        cVar3.f(str2);
                        cVar3.f14489f = MediaType.parse(b(map, "content-type"));
                        this.f14549l = cVar3;
                        builder.method(str3, cVar3);
                    } else if (iOrdinal == 3) {
                        if (str3.equalsIgnoreCase("post")) {
                            builder.method(str3, RequestBody.create((MediaType) null, new byte[0]));
                        } else {
                            builder.method(str3, RequestBody.create((MediaType) null, new byte[0]));
                        }
                    }
                    Request requestBuild = builder.build();
                    builder3 = builder2;
                    builder3.addNetworkInterceptor(new q(this));
                    builder3.addInterceptor(new r(this, requestBuild));
                    if (j >= 0) {
                        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                        builder3.connectTimeout(j, timeUnit);
                        builder3.readTimeout(j, timeUnit);
                    }
                    builder3.connectionPool(f14538B);
                    builder3.retryOnConnectionFailure(false);
                    builder3.followRedirects(bool.booleanValue());
                    builder3.followSslRedirects(bool.booleanValue());
                    builder3.retryOnConnectionFailure(true);
                    Call callNewCall = builder3.build().newCall(requestBuild);
                    x.put(str6, callNewCall);
                    callNewCall.enqueue(new s(this));
                    return;
                    e.printStackTrace();
                    f();
                    e("ReactNativeBlobUtil request error: " + e.getMessage() + e.getCause());
                }
            } catch (Throwable unused) {
                string = null;
            }
            if (string == null) {
                string = str6;
            }
            file = new File(g.e(string) + strK);
            if (file.exists()) {
                e(null, "path", file.getAbsolutePath());
                return;
            }
        } else {
            string = str6;
        }
        str = dVar.c;
        if (str != null) {
            this.f14545f = str;
        } else if (dVar.f14492a.booleanValue()) {
            this.f14545f = g.e(string) + strK;
        }
        try {
            if (!dVar.f14496f.booleanValue()) {
                throw new IllegalStateException("Use of own trust manager but none defined");
            }
            builderNewBuilder = this.f14556s.newBuilder();
            if (dVar.f14497g.booleanValue()) {
                connectivityManager = (ConnectivityManager) n.f14523b.getSystemService("connectivity");
                allNetworks = connectivityManager.getAllNetworks();
                length = allNetworks.length;
                i3 = 0;
                while (true) {
                    if (i3 < length) {
                        e("No available WiFi connections.", null, null);
                        f();
                        return;
                    }
                    network = allNetworks[i3];
                    NetworkInfo networkInfo2 = connectivityManager.getNetworkInfo(network);
                    Network[] networkArr2 = allNetworks;
                    networkCapabilities = connectivityManager.getNetworkCapabilities(network);
                    if (networkCapabilities != null && networkInfo2 != null && networkInfo2.isConnected() && networkCapabilities.hasTransport(1)) {
                        builderNewBuilder.proxy(Proxy.NO_PROXY);
                        builderNewBuilder.socketFactory(network.getSocketFactory());
                        break;
                    }
                    i3++;
                    allNetworks = networkArr2;
                }
            }
            builder = new Request.Builder();
            builder.url(new URL(str5));
            map = new HashMap();
            if (readableMap3 != null) {
                readableMapKeySetIteratorKeySetIterator = readableMap3.keySetIterator();
                while (readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
                    strNextKey = readableMapKeySetIteratorKeySetIterator.nextKey();
                    string2 = readableMap3.getString(strNextKey);
                    if (strNextKey.equalsIgnoreCase("RNFB-Response")) {
                        Locale locale4 = Locale.ROOT;
                        builder.header(strNextKey.toLowerCase(locale4), string2);
                        map.put(strNextKey.toLowerCase(locale4), string2);
                    } else if (string2.equalsIgnoreCase(HttpHeaders.Values.BASE64)) {
                        this.f14552o = ReactNativeBlobUtilReq$ResponseFormat.BASE64;
                    } else if (string2.equalsIgnoreCase("utf8")) {
                        this.f14552o = ReactNativeBlobUtilReq$ResponseFormat.UTF8;
                    }
                }
            }
            zEqualsIgnoreCase = str3.equalsIgnoreCase("post");
            readableArray = this.f14547h;
            str2 = this.f14544e;
            if (zEqualsIgnoreCase || str3.equalsIgnoreCase("put") || str3.equalsIgnoreCase("patch")) {
                String strB3 = b(map, "Content-Type");
                builder2 = builderNewBuilder;
                Locale locale5 = Locale.ROOT;
                lowerCase = strB3.toLowerCase(locale5);
                if (readableArray != null) {
                    readableArray2 = readableArray;
                    this.f14550m = ReactNativeBlobUtilReq$RequestType.Form;
                } else {
                    readableArray2 = readableArray;
                    if (lowerCase != null || lowerCase.isEmpty()) {
                        if (!lowerCase.equalsIgnoreCase("")) {
                            builder.header("Content-Type", "application/octet-stream");
                        }
                        this.f14550m = ReactNativeBlobUtilReq$RequestType.SingleFile;
                    }
                }
                if (str2 != null) {
                    if (str2.startsWith("ReactNativeBlobUtil-file://") || str2.startsWith("ReactNativeBlobUtil-content://")) {
                        this.f14550m = ReactNativeBlobUtilReq$RequestType.SingleFile;
                    } else if (lowerCase.toLowerCase(locale5).contains(";base64") || lowerCase.toLowerCase(locale5).startsWith("application/octet")) {
                        String strReplace = lowerCase.replace(";base64", "").replace(";BASE64", "");
                        if (map.containsKey("content-type")) {
                            map.put("content-type", strReplace);
                        }
                        if (map.containsKey("Content-Type")) {
                            map.put("Content-Type", strReplace);
                        }
                        this.f14550m = ReactNativeBlobUtilReq$RequestType.SingleFile;
                    } else {
                        this.f14550m = ReactNativeBlobUtilReq$RequestType.AsIs;
                    }
                }
            } else {
                this.f14550m = ReactNativeBlobUtilReq$RequestType.WithoutBody;
                builder2 = builderNewBuilder;
                readableArray2 = readableArray;
            }
            zEqualsIgnoreCase2 = b(map, HttpHeaders.Names.TRANSFER_ENCODING).equalsIgnoreCase(HttpHeaders.Values.CHUNKED);
            iOrdinal = this.f14550m.ordinal();
            if (iOrdinal != 0) {
                String str9 = "ReactNativeBlobUtil-" + str6;
                c cVar4 = new c(str6);
                cVar4.f14491h = Boolean.valueOf(zEqualsIgnoreCase2);
                cVar4.f14488e = this.f14550m;
                cVar4.f14486b = readableArray2;
                File fileA2 = cVar4.a();
                cVar4.f14490g = fileA2;
                cVar4.f14485a = fileA2.length();
                cVar4.f14489f = MediaType.parse("multipart/form-data; boundary=" + str9);
                this.f14549l = cVar4;
                builder.method(str3, cVar4);
            } else if (iOrdinal != 1) {
                c cVar5 = new c(str6);
                cVar5.f14491h = Boolean.valueOf(zEqualsIgnoreCase2);
                cVar5.f14488e = this.f14550m;
                cVar5.f(str2);
                cVar5.f14489f = MediaType.parse(b(map, "content-type"));
                this.f14549l = cVar5;
                builder.method(str3, cVar5);
            } else if (iOrdinal != 2) {
                c cVar6 = new c(str6);
                cVar6.f14491h = Boolean.valueOf(zEqualsIgnoreCase2);
                cVar6.f14488e = this.f14550m;
                cVar6.f(str2);
                cVar6.f14489f = MediaType.parse(b(map, "content-type"));
                this.f14549l = cVar6;
                builder.method(str3, cVar6);
            } else if (iOrdinal == 3) {
                if (str3.equalsIgnoreCase("post") || str3.equalsIgnoreCase("put") || str3.equalsIgnoreCase("patch")) {
                    builder.method(str3, RequestBody.create((MediaType) null, new byte[0]));
                } else {
                    builder.method(str3, null);
                }
            }
            Request requestBuild2 = builder.build();
            builder3 = builder2;
            builder3.addNetworkInterceptor(new q(this));
            builder3.addInterceptor(new r(this, requestBuild2));
            if (j >= 0) {
                TimeUnit timeUnit2 = TimeUnit.MILLISECONDS;
                builder3.connectTimeout(j, timeUnit2);
                builder3.readTimeout(j, timeUnit2);
            }
            builder3.connectionPool(f14538B);
            builder3.retryOnConnectionFailure(false);
            builder3.followRedirects(bool.booleanValue());
            builder3.followSslRedirects(bool.booleanValue());
            builder3.retryOnConnectionFailure(true);
            Call callNewCall2 = builder3.build().newCall(requestBuild2);
            x.put(str6, callNewCall2);
            callNewCall2.enqueue(new s(this));
            return;
        } catch (Exception e15) {
            e15.printStackTrace();
            f();
            e("ReactNativeBlobUtil request error: " + e15.getMessage() + e15.getCause());
        }
        e15.printStackTrace();
        f();
        e("ReactNativeBlobUtil request error: " + e15.getMessage() + e15.getCause());
    }
}
