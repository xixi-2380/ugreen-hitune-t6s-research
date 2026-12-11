package com.quick.qt.commonsdk.statistics.idtracking;

import android.content.Context;
import android.text.TextUtils;
import com.quick.qt.analytics.pro.ak;
import com.quick.qt.analytics.pro.bn;
import com.quick.qt.analytics.pro.bt;
import com.quick.qt.commonsdk.config.FieldManager;
import com.quick.qt.commonsdk.statistics.AnalyticsConstants;
import com.quick.qt.commonsdk.statistics.common.DataHelper;
import com.quick.qt.commonsdk.statistics.common.HelperUtils;
import com.quick.qt.commonsdk.statistics.common.MLog;
import com.quick.qt.commonsdk.statistics.internal.PreferenceWrapper;
import com.realsil.sdk.bbpro.params.Mmi;
import io.netty.util.internal.StringUtil;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long f24908a = 86400000;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static g f24909b;
    private static final String c = ak.b().b("id");
    private static final byte[] j = {Mmi.AU_MMI_DEV_POWER_ON_BUTTON_RELEASE, Mmi.AU_MMI_DEV_POWER_ON_BUTTON_RELEASE, Mmi.AU_MMI_DEV_POWER_ON_BUTTON_RELEASE, Mmi.AU_MMI_DEV_POWER_ON_BUTTON_RELEASE};
    private static Object k = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private File f24910d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f24912f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private a f24915i;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.quick.qt.commonsdk.statistics.proto.c f24911e = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Set<com.quick.qt.commonsdk.statistics.idtracking.a> f24914h = new HashSet();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f24913g = 86400000;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Context f24916a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Set<String> f24917b = new HashSet();

        public a(Context context) {
            this.f24916a = context;
        }

        public synchronized boolean a(String str) {
            return !this.f24917b.contains(str);
        }

        public synchronized void b(String str) {
            this.f24917b.add(str);
        }

        public void c(String str) {
            this.f24917b.remove(str);
        }

        public synchronized void a() {
            try {
                if (!this.f24917b.isEmpty()) {
                    StringBuilder sb2 = new StringBuilder();
                    Iterator<String> it = this.f24917b.iterator();
                    while (it.hasNext()) {
                        sb2.append(it.next());
                        sb2.append(StringUtil.COMMA);
                    }
                    sb2.deleteCharAt(sb2.length() - 1);
                    PreferenceWrapper.getDefault(this.f24916a).edit().putString("invld_id", sb2.toString()).commit();
                }
            } catch (Throwable th) {
                throw th;
            }
        }

        public synchronized void b() {
            String[] strArrSplit;
            String string = PreferenceWrapper.getDefault(this.f24916a).getString("invld_id", null);
            if (!TextUtils.isEmpty(string) && (strArrSplit = string.split(",")) != null) {
                for (String str : strArrSplit) {
                    if (!TextUtils.isEmpty(str)) {
                        this.f24917b.add(str);
                    }
                }
            }
        }
    }

    public g(Context context) {
        this.f24915i = null;
        this.f24910d = new File(context.getFilesDir(), c);
        a aVar = new a(context);
        this.f24915i = aVar;
        aVar.b();
    }

    public static synchronized void a() {
        g gVar = f24909b;
        if (gVar != null) {
            gVar.e();
            f24909b = null;
        }
    }

    private synchronized void h() {
        try {
            com.quick.qt.commonsdk.statistics.proto.c cVar = new com.quick.qt.commonsdk.statistics.proto.c();
            HashMap map = new HashMap();
            ArrayList arrayList = new ArrayList();
            for (com.quick.qt.commonsdk.statistics.idtracking.a aVar : this.f24914h) {
                if (aVar.c()) {
                    if (aVar.d() != null) {
                        map.put(aVar.b(), aVar.d());
                    }
                    if (aVar.e() != null && !aVar.e().isEmpty()) {
                        arrayList.addAll(aVar.e());
                    }
                }
            }
            cVar.a(arrayList);
            cVar.a(map);
            synchronized (this) {
                this.f24911e = cVar;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r1v5 */
    private com.quick.qt.commonsdk.statistics.proto.c i() {
        ?? r3;
        FileInputStream fileInputStream;
        byte[] bArrD;
        synchronized (k) {
            boolean zExists = this.f24910d.exists();
            try {
                if (!zExists) {
                    return null;
                }
                try {
                    fileInputStream = new FileInputStream(this.f24910d);
                    try {
                        byte[] streamToByteArray = HelperUtils.readStreamToByteArray(fileInputStream);
                        if (a(streamToByteArray)) {
                            bArrD = d(streamToByteArray);
                        } else {
                            HelperUtils.safeClose(fileInputStream);
                            b(streamToByteArray);
                            fileInputStream = new FileInputStream(this.f24910d);
                            bArrD = d(HelperUtils.readStreamToByteArray(fileInputStream));
                        }
                        com.quick.qt.commonsdk.statistics.proto.c cVar = new com.quick.qt.commonsdk.statistics.proto.c();
                        new bn().a(cVar, bArrD);
                        HelperUtils.safeClose(fileInputStream);
                        return cVar;
                    } catch (Exception e10) {
                        e = e10;
                        e.printStackTrace();
                        HelperUtils.safeClose(fileInputStream);
                        return null;
                    }
                } catch (Exception e11) {
                    e = e11;
                    fileInputStream = null;
                } catch (Throwable th) {
                    th = th;
                    r3 = 0;
                    HelperUtils.safeClose((InputStream) r3);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                r3 = zExists;
            }
        }
    }

    public synchronized void b() {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - this.f24912f >= this.f24913g) {
                boolean z10 = false;
                for (com.quick.qt.commonsdk.statistics.idtracking.a aVar : this.f24914h) {
                    if (aVar.c() && aVar.a()) {
                        if (!aVar.c()) {
                            this.f24915i.b(aVar.b());
                        }
                        z10 = true;
                    }
                }
                if (z10) {
                    h();
                    this.f24915i.a();
                    g();
                }
                this.f24912f = jCurrentTimeMillis;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized com.quick.qt.commonsdk.statistics.proto.c c() {
        return this.f24911e;
    }

    public String d() {
        return null;
    }

    public synchronized void e() {
        try {
            if (f24909b == null) {
                return;
            }
            boolean z10 = false;
            for (com.quick.qt.commonsdk.statistics.idtracking.a aVar : this.f24914h) {
                if (aVar.c() && aVar.e() != null && !aVar.e().isEmpty()) {
                    aVar.a((List<com.quick.qt.commonsdk.statistics.proto.a>) null);
                    z10 = true;
                }
            }
            if (z10) {
                this.f24911e.b(false);
                g();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void f() {
        com.quick.qt.commonsdk.statistics.proto.c cVarI = i();
        if (cVarI == null) {
            return;
        }
        a(cVarI);
        ArrayList arrayList = new ArrayList(this.f24914h.size());
        synchronized (this) {
            try {
                this.f24911e = cVarI;
                for (com.quick.qt.commonsdk.statistics.idtracking.a aVar : this.f24914h) {
                    aVar.a(this.f24911e);
                    if (!aVar.c()) {
                        arrayList.add(aVar);
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    this.f24914h.remove((com.quick.qt.commonsdk.statistics.idtracking.a) it.next());
                }
                h();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public synchronized void g() {
        com.quick.qt.commonsdk.statistics.proto.c cVar = this.f24911e;
        if (cVar != null) {
            b(cVar);
        }
    }

    private byte[] c(byte[] bArr) {
        try {
            byte[] bArrEncryptRawByteArray = DataHelper.encryptRawByteArray(bArr);
            byte[] bArr2 = new byte[bArrEncryptRawByteArray.length + 4];
            System.arraycopy(j, 0, bArr2, 0, 4);
            System.arraycopy(bArrEncryptRawByteArray, 0, bArr2, 4, bArrEncryptRawByteArray.length);
            return bArr2;
        } catch (Throwable unused) {
            return null;
        }
    }

    private byte[] d(byte[] bArr) {
        if (bArr != null) {
            try {
                if (bArr.length > 4) {
                    byte[] bArr2 = new byte[bArr.length - 4];
                    System.arraycopy(bArr, 4, bArr2, 0, bArr.length - 4);
                    return DataHelper.decryptRawByteArray(bArr2);
                }
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    public static synchronized g a(Context context) {
        try {
            if (f24909b == null) {
                g gVar = new g(context);
                f24909b = gVar;
                gVar.a(new h(context));
                f24909b.a(new b(context));
                f24909b.a(new f(context));
                f24909b.a(new e(context));
                f24909b.a(new i(context));
                f24909b.a(new k());
                if (FieldManager.allow(com.quick.qt.commonsdk.utils.b.f25037G)) {
                    f24909b.a(new j(context));
                }
                f24909b.a(new c(context));
                f24909b.f();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f24909b;
    }

    private void b(byte[] bArr) {
        if (bArr == null) {
            return;
        }
        try {
            byte[] bArrC = c(bArr);
            if (bArrC != null) {
                HelperUtils.writeFile(this.f24910d, bArrC);
            }
        } catch (Throwable unused) {
        }
    }

    private void b(com.quick.qt.commonsdk.statistics.proto.c cVar) {
        byte[] bArrA;
        byte[] bArrC;
        synchronized (k) {
            if (cVar != null) {
                try {
                    try {
                        synchronized (this) {
                            a(cVar);
                            bArrA = new bt().a(cVar);
                        }
                        if (bArrA != null && (bArrC = c(bArrA)) != null) {
                            HelperUtils.writeFile(this.f24910d, bArrC);
                        }
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    private boolean a(com.quick.qt.commonsdk.statistics.idtracking.a aVar) {
        if (this.f24915i.a(aVar.b())) {
            return this.f24914h.add(aVar);
        }
        if (!AnalyticsConstants.UM_DEBUG) {
            return false;
        }
        MLog.w("invalid domain: " + aVar.b());
        return false;
    }

    public void a(long j2) {
        this.f24913g = j2;
    }

    private void a(com.quick.qt.commonsdk.statistics.proto.c cVar) {
        Map<String, com.quick.qt.commonsdk.statistics.proto.b> map;
        if (cVar == null || (map = cVar.f24989a) == null) {
            return;
        }
        if (map.containsKey("mac") && !FieldManager.allow(com.quick.qt.commonsdk.utils.b.f25065h)) {
            cVar.f24989a.remove("mac");
        }
        if (cVar.f24989a.containsKey("imei") && !FieldManager.allow(com.quick.qt.commonsdk.utils.b.f25064g)) {
            cVar.f24989a.remove("imei");
        }
        if (cVar.f24989a.containsKey("android_id") && !FieldManager.allow(com.quick.qt.commonsdk.utils.b.f25066i)) {
            cVar.f24989a.remove("android_id");
        }
        if (cVar.f24989a.containsKey("serial") && !FieldManager.allow(com.quick.qt.commonsdk.utils.b.j)) {
            cVar.f24989a.remove("serial");
        }
        if (cVar.f24989a.containsKey("idfa") && !FieldManager.allow(com.quick.qt.commonsdk.utils.b.w)) {
            cVar.f24989a.remove("idfa");
        }
        if (!cVar.f24989a.containsKey("oaid") || FieldManager.allow(com.quick.qt.commonsdk.utils.b.f25037G)) {
            return;
        }
        cVar.f24989a.remove("oaid");
    }

    private boolean a(byte[] bArr) {
        if (bArr != null && bArr.length > 4) {
            for (int i3 = 0; i3 < 4; i3++) {
                if (bArr[i3] == 85) {
                }
            }
            return true;
        }
        return false;
    }
}
