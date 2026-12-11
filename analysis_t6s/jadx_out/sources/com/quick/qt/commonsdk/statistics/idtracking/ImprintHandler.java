package com.quick.qt.commonsdk.statistics.idtracking;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import com.quick.qt.analytics.AnalyticsConfig;
import com.quick.qt.analytics.autotrack.AutoTrackManager;
import com.quick.qt.analytics.pro.ak;
import com.quick.qt.analytics.pro.az;
import com.quick.qt.analytics.pro.be;
import com.quick.qt.analytics.pro.bn;
import com.quick.qt.analytics.pro.bt;
import com.quick.qt.commonsdk.UMConfigure;
import com.quick.qt.commonsdk.debug.UMRTLog;
import com.quick.qt.commonsdk.internal.crash.UMCrashManager;
import com.quick.qt.commonsdk.statistics.AnalyticsConstants;
import com.quick.qt.commonsdk.statistics.common.DataHelper;
import com.quick.qt.commonsdk.statistics.common.HelperUtils;
import com.quick.qt.commonsdk.statistics.common.ULog;
import com.quick.qt.commonsdk.statistics.internal.UMImprintChangeCallback;
import com.quick.qt.commonsdk.statistics.internal.UMImprintPreProcessCallback;
import com.quick.qt.commonsdk.utils.FileLockCallback;
import com.quick.qt.commonsdk.utils.FileLockUtil;
import com.quick.qt.commonsdk.utils.UMUtils;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class ImprintHandler implements FileLockCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f24877a = "eventSamplingRateVersion";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f24878b = "eventSamplingRateVersion2";
    private static final String c = "ImprintHandler";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static Context f24885m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static FileLockUtil f24886n = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final int f24887o = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final int f24888p = 1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private com.quick.qt.commonsdk.statistics.internal.d f24891g;
    private a j = new a();
    private com.quick.qt.commonsdk.statistics.proto.d k = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static Object f24879d = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f24880e = ak.b().b(ak.c);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final byte[] f24881f = "pbl0".getBytes();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static Map<String, ArrayList<UMImprintChangeCallback>> f24882h = new HashMap();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static Object f24883i = new Object();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static ImprintHandler f24884l = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static Map<String, UMImprintPreProcessCallback> f24889q = new HashMap();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static Object f24890r = new Object();

    private ImprintHandler(Context context) {
        f24885m = context.getApplicationContext();
    }

    private static void a(String str, UMImprintChangeCallback uMImprintChangeCallback) {
        synchronized (f24883i) {
            try {
                int i3 = 0;
                if (f24882h.containsKey(str)) {
                    ArrayList<UMImprintChangeCallback> arrayList = f24882h.get(str);
                    int size = arrayList.size();
                    ULog.i("--->>> addCallback: before add: callbacks size is: " + size);
                    while (i3 < size) {
                        if (uMImprintChangeCallback == arrayList.get(i3)) {
                            ULog.i("--->>> addCallback: callback has exist, just exit");
                            return;
                        }
                        i3++;
                    }
                    arrayList.add(uMImprintChangeCallback);
                    ULog.i("--->>> addCallback: after add: callbacks size is: " + arrayList.size());
                } else {
                    ArrayList<UMImprintChangeCallback> arrayList2 = new ArrayList<>();
                    int size2 = arrayList2.size();
                    ULog.i("--->>> addCallback: before add: callbacks size is: " + size2);
                    while (i3 < size2) {
                        if (uMImprintChangeCallback == arrayList2.get(i3)) {
                            ULog.i("--->>> addCallback: callback has exist, just exit");
                            return;
                        }
                        i3++;
                    }
                    arrayList2.add(uMImprintChangeCallback);
                    ULog.i("--->>> addCallback: after add: callbacks size is: " + arrayList2.size());
                    f24882h.put(str, arrayList2);
                }
            } catch (Throwable th) {
                UMCrashManager.reportCrash(f24885m, th);
            }
        }
    }

    private static void b(String str, UMImprintChangeCallback uMImprintChangeCallback) {
        if (TextUtils.isEmpty(str) || uMImprintChangeCallback == null) {
            return;
        }
        synchronized (f24883i) {
            try {
                if (f24882h.containsKey(str)) {
                    ArrayList<UMImprintChangeCallback> arrayList = f24882h.get(str);
                    if (arrayList.size() > 0) {
                        int size = arrayList.size();
                        ULog.i("--->>> removeCallback: before remove: callbacks size is: " + size);
                        for (int i3 = 0; i3 < size; i3++) {
                            if (uMImprintChangeCallback == arrayList.get(i3)) {
                                ULog.i("--->>> removeCallback: remove index " + i3);
                                arrayList.remove(i3);
                                break;
                            }
                        }
                        ULog.i("--->>> removeCallback: after remove: callbacks size is: " + arrayList.size());
                        if (arrayList.size() == 0) {
                            ULog.i("--->>> removeCallback: remove key from map: key = " + str);
                            f24882h.remove(str);
                        }
                    }
                }
            } catch (Throwable th) {
                UMCrashManager.reportCrash(f24885m, th);
            }
        }
    }

    private boolean c(com.quick.qt.commonsdk.statistics.proto.d dVar) {
        if (!dVar.i().equals(a(dVar))) {
            return false;
        }
        for (com.quick.qt.commonsdk.statistics.proto.e eVar : dVar.c().values()) {
            byte[] bArrReverseHexString = DataHelper.reverseHexString(eVar.h());
            byte[] bArrA = a(eVar);
            for (int i3 = 0; i3 < 4; i3++) {
                if (bArrReverseHexString[i3] != bArrA[i3]) {
                    return false;
                }
            }
        }
        return true;
    }

    private com.quick.qt.commonsdk.statistics.proto.d d(com.quick.qt.commonsdk.statistics.proto.d dVar) {
        Map<String, com.quick.qt.commonsdk.statistics.proto.e> mapC = dVar.c();
        if (mapC.containsKey(az.f24056f)) {
            mapC.remove(az.f24056f);
            this.j.a(az.f24056f);
            dVar.a(dVar.f());
            dVar.a(a(dVar));
        }
        return dVar;
    }

    private void f() {
        FileInputStream fileInputStreamOpenFileInput;
        Throwable th;
        File filesDir = f24885m.getFilesDir();
        String str = f24880e;
        File file = new File(filesDir, str);
        synchronized (f24879d) {
            if (file.exists()) {
                byte[] streamToByteArray = null;
                try {
                    fileInputStreamOpenFileInput = f24885m.openFileInput(str);
                    try {
                        try {
                            streamToByteArray = HelperUtils.readStreamToByteArray(fileInputStreamOpenFileInput);
                        } catch (Exception e10) {
                            e = e10;
                            e.printStackTrace();
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        HelperUtils.safeClose(fileInputStreamOpenFileInput);
                        throw th;
                    }
                } catch (Exception e11) {
                    e = e11;
                    fileInputStreamOpenFileInput = null;
                } catch (Throwable th3) {
                    fileInputStreamOpenFileInput = null;
                    th = th3;
                    HelperUtils.safeClose(fileInputStreamOpenFileInput);
                    throw th;
                }
                HelperUtils.safeClose(fileInputStreamOpenFileInput);
                if (streamToByteArray != null) {
                    try {
                        com.quick.qt.commonsdk.statistics.proto.d dVar = new com.quick.qt.commonsdk.statistics.proto.d();
                        new bn().a(dVar, streamToByteArray);
                        this.k = dVar;
                        this.j.a(dVar);
                        this.k = d(this.k);
                    } catch (Exception e12) {
                        e12.printStackTrace();
                    }
                }
            }
        }
    }

    public static synchronized ImprintHandler getImprintService(Context context) {
        try {
            if (f24884l == null) {
                f24884l = new ImprintHandler(context);
                f24886n = new FileLockUtil();
                f24886n.doFileOperateion(new File(f24885m.getFilesDir(), f24880e), f24884l, 0);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f24884l;
    }

    @Override // com.quick.qt.commonsdk.utils.FileLockCallback
    public boolean onFileLock(String str) {
        return false;
    }

    public void registImprintCallback(String str, UMImprintChangeCallback uMImprintChangeCallback) {
        if (TextUtils.isEmpty(str) || uMImprintChangeCallback == null) {
            return;
        }
        a(str, uMImprintChangeCallback);
    }

    public void registPreProcessCallback(String str, UMImprintPreProcessCallback uMImprintPreProcessCallback) {
        if (TextUtils.isEmpty(str) || uMImprintPreProcessCallback == null) {
            return;
        }
        synchronized (f24890r) {
            try {
                if (f24889q.containsKey(str)) {
                    UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> key : " + str + " PreProcesser has registed!");
                } else {
                    f24889q.put(str, uMImprintPreProcessCallback);
                    UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> registPreProcessCallback: key : " + str + " regist success.");
                }
            } catch (Throwable th) {
                UMCrashManager.reportCrash(f24885m, th);
            }
        }
    }

    public void unregistImprintCallback(String str, UMImprintChangeCallback uMImprintChangeCallback) {
        if (TextUtils.isEmpty(str) || uMImprintChangeCallback == null) {
            return;
        }
        b(str, uMImprintChangeCallback);
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Map<String, String> f24892a = new HashMap();

        public a() {
        }

        private synchronized void b(com.quick.qt.commonsdk.statistics.proto.d dVar) {
            com.quick.qt.commonsdk.statistics.proto.e eVar;
            if (dVar != null) {
                try {
                    if (dVar.e()) {
                        Map<String, com.quick.qt.commonsdk.statistics.proto.e> mapC = dVar.c();
                        for (String str : mapC.keySet()) {
                            if (!TextUtils.isEmpty(str) && (eVar = mapC.get(str)) != null) {
                                String strB = eVar.b();
                                if (TextUtils.isEmpty(strB)) {
                                    continue;
                                } else {
                                    this.f24892a.put(str, strB);
                                    if (AnalyticsConstants.UM_DEBUG) {
                                        Log.i(ImprintHandler.c, "imKey is " + str + ", imValue is " + strB);
                                    } else {
                                        continue;
                                    }
                                }
                            }
                        }
                    }
                } catch (Throwable unused) {
                }
            }
        }

        private boolean c(String str) {
            if (TextUtils.isEmpty(str)) {
                return AnalyticsConfig.autoPageTrack;
            }
            String str2 = new String(Base64.decode(str.getBytes(), 0));
            if ("2".equalsIgnoreCase(str2)) {
                return false;
            }
            if ("0".equalsIgnoreCase(str2)) {
                return AnalyticsConfig.autoPageTrack;
            }
            return true;
        }

        private boolean d(String str) {
            if (TextUtils.isEmpty(str)) {
                return true;
            }
            String str2 = new String(Base64.decode(str.getBytes(), 0));
            return "1".equalsIgnoreCase(str2) || "0".equalsIgnoreCase(str2);
        }

        public synchronized void a(String str) {
            Map<String, String> map = this.f24892a;
            if (map != null && map.size() > 0 && !TextUtils.isEmpty(str) && this.f24892a.containsKey(str)) {
                this.f24892a.remove(str);
            }
        }

        public a(com.quick.qt.commonsdk.statistics.proto.d dVar) {
            a(dVar);
        }

        public void a(com.quick.qt.commonsdk.statistics.proto.d dVar) {
            if (dVar == null) {
                return;
            }
            b(dVar);
            try {
                if (UMConfigure.isDevLogClzExist()) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("appKey", UMUtils.getAppkey(ImprintHandler.f24885m));
                    jSONObject.put("activityAutoTrack", c(a(AutoTrackManager.ACTIVITY_SWITCH, "")));
                    jSONObject.put("fragmentAutoTrack", b(a(AutoTrackManager.FRAGMENT_SWITCH, "")));
                    jSONObject.put("clickAutoTrack", d(a(AutoTrackManager.CLICK_SWITCH, "")));
                    Map<String, Integer> samplingRateTable = AutoTrackManager.getSamplingRateTable();
                    StringBuilder sb2 = new StringBuilder();
                    if (samplingRateTable != null && samplingRateTable.size() > 0) {
                        for (String str : samplingRateTable.keySet()) {
                            Float fValueOf = Float.valueOf(samplingRateTable.get(str).intValue() / 1000000.0f);
                            sb2.append(str);
                            sb2.append(" : ");
                            sb2.append(fValueOf);
                            sb2.append(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
                        }
                    }
                    jSONObject.put(AutoTrackManager.SAMPLING_RATE, sb2.toString());
                    String ignoreTypeTables = AutoTrackManager.readIgnoreTypeTables();
                    if (!TextUtils.isEmpty(ignoreTypeTables)) {
                        jSONObject.put("ignoreTypes", ignoreTypeTables);
                    }
                    be.a(UMUtils.getAppkey(ImprintHandler.f24885m), "applog_info_remote_settings", jSONObject);
                }
            } catch (Exception unused) {
            }
        }

        private boolean b(String str) {
            if (TextUtils.isEmpty(str)) {
                return AutoTrackManager.getInstance().isFragmentPageCollectionEnabled();
            }
            String str2 = new String(Base64.decode(str.getBytes(), 0));
            if ("1".equalsIgnoreCase(str2)) {
                return true;
            }
            if ("0".equalsIgnoreCase(str2)) {
                return AutoTrackManager.getInstance().isFragmentPageCollectionEnabled();
            }
            return false;
        }

        public synchronized String a(String str, String str2) {
            if (!TextUtils.isEmpty(str) && this.f24892a.size() > 0) {
                String str3 = this.f24892a.get(str);
                return !TextUtils.isEmpty(str3) ? str3 : str2;
            }
            return str2;
        }
    }

    private com.quick.qt.commonsdk.statistics.proto.d e(com.quick.qt.commonsdk.statistics.proto.d dVar) {
        ArrayList<UMImprintChangeCallback> arrayList;
        boolean z10;
        ArrayList<UMImprintChangeCallback> arrayList2;
        UMImprintPreProcessCallback uMImprintPreProcessCallback;
        Map<String, com.quick.qt.commonsdk.statistics.proto.e> mapC = dVar.c();
        ArrayList<String> arrayList3 = new ArrayList(mapC.size() / 2);
        Iterator<Map.Entry<String, com.quick.qt.commonsdk.statistics.proto.e>> it = mapC.entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Map.Entry<String, com.quick.qt.commonsdk.statistics.proto.e> next = it.next();
            if (next.getValue().d()) {
                String key = next.getKey();
                String str = next.getValue().f25018a;
                synchronized (f24890r) {
                    try {
                        z10 = !TextUtils.isEmpty(key) && f24889q.containsKey(key) && (uMImprintPreProcessCallback = f24889q.get(key)) != null && uMImprintPreProcessCallback.onPreProcessImprintKey(key, str);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (z10) {
                    arrayList3.add(key);
                }
                synchronized (f24883i) {
                    try {
                        if (!TextUtils.isEmpty(key) && f24882h.containsKey(key) && (arrayList2 = f24882h.get(key)) != null) {
                            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                                arrayList2.get(i3).onImprintValueChanged(key, str);
                            }
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            } else {
                arrayList3.add(next.getKey());
            }
        }
        for (String str2 : arrayList3) {
            synchronized (f24883i) {
                try {
                    if (!TextUtils.isEmpty(str2) && f24882h.containsKey(str2) && (arrayList = f24882h.get(str2)) != null) {
                        for (int i10 = 0; i10 < arrayList.size(); i10++) {
                            arrayList.get(i10).onImprintValueChanged(str2, null);
                        }
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
            mapC.remove(str2);
        }
        return dVar;
    }

    @Override // com.quick.qt.commonsdk.utils.FileLockCallback
    public boolean onFileLock(String str, Object obj) {
        return false;
    }

    @Override // com.quick.qt.commonsdk.utils.FileLockCallback
    public boolean onFileLock(File file, int i3) {
        if (i3 == 0) {
            f24884l.f();
        } else if (i3 == 1) {
            f24884l.a(file);
        }
        return true;
    }

    public a c() {
        return this.j;
    }

    public void d() {
        if (this.k == null || f24886n == null) {
            return;
        }
        File file = new File(f24885m.getFilesDir(), f24880e);
        if (!file.exists()) {
            try {
                try {
                    file.createNewFile();
                } catch (IOException e10) {
                    UMCrashManager.reportCrash(f24885m, e10);
                }
            } catch (IOException unused) {
                file.createNewFile();
            }
        }
        f24886n.doFileOperateion(file, f24884l, 1);
    }

    public void b(com.quick.qt.commonsdk.statistics.proto.d dVar) {
        com.quick.qt.commonsdk.statistics.proto.d dVarA;
        boolean zA;
        boolean z10;
        if (dVar == null) {
            if (AnalyticsConstants.UM_DEBUG) {
                UMRTLog.d(UMRTLog.RTLOG_TAG, "Imprint is null");
                return;
            }
            return;
        }
        if (!c(dVar)) {
            if (AnalyticsConstants.UM_DEBUG) {
                UMRTLog.e(UMRTLog.RTLOG_TAG, "Imprint is not valid");
                return;
            }
            return;
        }
        String str = AnalyticsConstants.OS;
        HashMap map = new HashMap();
        synchronized (this) {
            try {
                com.quick.qt.commonsdk.statistics.proto.d dVar2 = this.k;
                com.quick.qt.commonsdk.statistics.proto.d dVarD = d(dVar);
                String strI = null;
                String strI2 = dVar2 == null ? null : dVar2.i();
                if (dVar2 == null) {
                    dVarA = e(dVarD);
                } else {
                    dVarA = a(dVar2, dVarD, map);
                }
                this.k = dVarA;
                if (dVarA != null) {
                    strI = dVarA.i();
                }
                zA = a(strI2, strI);
            } catch (Throwable th) {
                throw th;
            }
        }
        com.quick.qt.commonsdk.statistics.proto.d dVar3 = this.k;
        if (dVar3 != null && !zA) {
            this.j.a(dVar3);
            com.quick.qt.commonsdk.statistics.internal.d dVar4 = this.f24891g;
            if (dVar4 != null) {
                dVar4.onImprintChanged(this.j);
            }
        }
        if (map.size() > 0) {
            synchronized (f24883i) {
                try {
                    if (map.containsKey("eventSamplingRateVersion") && map.containsKey("eventSamplingRateVersion2")) {
                        UMRTLog.d(UMRTLog.RTLOG_TAG, "--->>> EventSamplingRateVersion is New Protocol ");
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    for (Map.Entry entry : map.entrySet()) {
                        String str2 = (String) entry.getKey();
                        String str3 = (String) entry.getValue();
                        if (!TextUtils.isEmpty(str2) && f24882h.containsKey(str2)) {
                            ULog.i("--->>> target imprint key is: " + str2 + "; value is: " + str3);
                            if (z10 && TextUtils.equals(str2, "eventSamplingRateVersion")) {
                                UMRTLog.d(UMRTLog.RTLOG_TAG, "--->>> EventSamplingRateVersion not perform callback");
                            } else {
                                ArrayList<UMImprintChangeCallback> arrayList = f24882h.get(str2);
                                if (arrayList != null) {
                                    for (int i3 = 0; i3 < arrayList.size(); i3++) {
                                        arrayList.get(i3).onImprintValueChanged(str2, str3);
                                    }
                                }
                            }
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public void a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        synchronized (f24890r) {
            try {
                if (!f24889q.containsKey(str)) {
                    UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> unregistPreProcessCallback: can't find [" + str + "], pls regist first.");
                } else {
                    UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> unregistPreProcessCallback: unregist [" + str + "] success.");
                    f24882h.remove(str);
                }
            } catch (Throwable th) {
                UMCrashManager.reportCrash(f24885m, th);
            }
        }
    }

    public void a(com.quick.qt.commonsdk.statistics.internal.d dVar) {
        this.f24891g = dVar;
    }

    public String a(com.quick.qt.commonsdk.statistics.proto.d dVar) {
        StringBuilder sb2 = new StringBuilder();
        for (Map.Entry entry : new TreeMap(dVar.c()).entrySet()) {
            sb2.append((String) entry.getKey());
            if (((com.quick.qt.commonsdk.statistics.proto.e) entry.getValue()).d()) {
                sb2.append(((com.quick.qt.commonsdk.statistics.proto.e) entry.getValue()).b());
            }
            sb2.append(((com.quick.qt.commonsdk.statistics.proto.e) entry.getValue()).e());
            sb2.append(((com.quick.qt.commonsdk.statistics.proto.e) entry.getValue()).h());
        }
        sb2.append(dVar.f25004b);
        return HelperUtils.MD5(sb2.toString()).toLowerCase(Locale.US);
    }

    public byte[] a(com.quick.qt.commonsdk.statistics.proto.e eVar) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        byteBufferAllocate.order(null);
        byteBufferAllocate.putLong(eVar.e());
        byte[] bArrArray = byteBufferAllocate.array();
        byte[] bArr = f24881f;
        byte[] bArr2 = new byte[4];
        for (int i3 = 0; i3 < 4; i3++) {
            bArr2[i3] = (byte) (bArrArray[i3] ^ bArr[i3]);
        }
        return bArr2;
    }

    public byte[] a() {
        try {
            synchronized (this) {
                try {
                    com.quick.qt.commonsdk.statistics.proto.d dVar = this.k;
                    if (dVar == null) {
                        return null;
                    }
                    if (dVar.b() <= 0) {
                        return null;
                    }
                    return new bt().a(this.k);
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            UMCrashManager.reportCrash(f24885m, th2);
            return null;
        }
    }

    public synchronized com.quick.qt.commonsdk.statistics.proto.d b() {
        return this.k;
    }

    private boolean a(String str, String str2) {
        if (str == null) {
            return str2 == null;
        }
        return str.equals(str2);
    }

    private com.quick.qt.commonsdk.statistics.proto.d a(com.quick.qt.commonsdk.statistics.proto.d dVar, com.quick.qt.commonsdk.statistics.proto.d dVar2, Map<String, String> map) {
        UMImprintPreProcessCallback uMImprintPreProcessCallback;
        ArrayList<UMImprintChangeCallback> arrayList;
        if (dVar2 == null) {
            return dVar;
        }
        Map<String, com.quick.qt.commonsdk.statistics.proto.e> mapC = dVar.c();
        for (Map.Entry<String, com.quick.qt.commonsdk.statistics.proto.e> entry : dVar2.c().entrySet()) {
            int i3 = 0;
            if (entry.getValue().d()) {
                String key = entry.getKey();
                String str = entry.getValue().f25018a;
                synchronized (f24890r) {
                    try {
                        if (!TextUtils.isEmpty(key) && f24889q.containsKey(key) && (uMImprintPreProcessCallback = f24889q.get(key)) != null && uMImprintPreProcessCallback.onPreProcessImprintKey(key, str)) {
                            i3 = 1;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (i3 == 0) {
                    mapC.put(entry.getKey(), entry.getValue());
                    synchronized (f24883i) {
                        try {
                            if (!TextUtils.isEmpty(key) && f24882h.containsKey(key) && f24882h.get(key) != null) {
                                map.put(key, str);
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                } else {
                    UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> merge: [" + key + "] should be ignored.");
                }
            } else {
                String key2 = entry.getKey();
                synchronized (f24883i) {
                    try {
                        if (!TextUtils.isEmpty(key2) && f24882h.containsKey(key2) && (arrayList = f24882h.get(key2)) != null) {
                            while (i3 < arrayList.size()) {
                                arrayList.get(i3).onImprintValueChanged(key2, null);
                                i3++;
                            }
                        }
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
                mapC.remove(key2);
                this.j.a(key2);
            }
        }
        dVar.a(dVar2.f());
        dVar.a(a(dVar));
        return dVar;
    }

    private void a(File file) {
        if (this.k == null) {
            return;
        }
        try {
            synchronized (f24879d) {
                try {
                    byte[] bArrA = new bt().a(this.k);
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    try {
                        fileOutputStream.write(bArrA);
                        fileOutputStream.flush();
                        HelperUtils.safeClose(fileOutputStream);
                    } catch (Throwable th) {
                        HelperUtils.safeClose(fileOutputStream);
                        throw th;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }
}
