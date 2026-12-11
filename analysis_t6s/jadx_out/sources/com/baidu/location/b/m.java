package com.baidu.location.b;

import android.location.Location;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import androidx.appcompat.widget.d1;
import com.baidu.location.Jni;
import com.baidu.platform.comapi.map.MapBundleKey;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes.dex */
public abstract class m {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static String f16290d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.baidu.location.d.l f16291a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.baidu.location.d.a f16292b = null;
    public HashSet<String> c = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f16294f = true;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f16295g = true;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f16296h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f16297i = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final Handler f16293e = new a();
    private String j = null;
    private String k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f16298l = false;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f16299m = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f16300n = 0;

    public class a extends Handler {
        public a() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (com.baidu.location.f.isServing) {
                int i3 = message.what;
                if (i3 == 21) {
                    m.this.a(message);
                } else if (i3 == 62 || i3 == 63) {
                    m.this.a();
                }
            }
        }
    }

    public class b extends com.baidu.location.e.g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        String f16302a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        String f16303b = null;
        long c = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        long f16304d = 0;

        public b() {
            this.k = new HashMap();
        }

        public void a(String str, long j) {
            this.f16303b = str;
            this.f16304d = System.currentTimeMillis();
            this.c = j;
            ExecutorService executorServiceB = x.a().b();
            if (com.baidu.location.e.o.b()) {
                a(executorServiceB, false, null);
            } else if (executorServiceB != null) {
                a(executorServiceB, com.baidu.location.e.d.c);
            } else {
                e(com.baidu.location.e.d.c);
            }
        }

        @Override // com.baidu.location.e.g
        public void b() {
            if ((com.baidu.location.e.o.f16896g || com.baidu.location.e.o.f16898i) && m.this.j != null && m.this.k != null) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(this.f16303b);
                Locale locale = Locale.CHINA;
                sb2.append("&ki=" + m.this.j + "&sn=" + m.this.k);
                this.f16303b = sb2.toString();
            }
            if (n.a().b()) {
                this.f16303b = d1.p(this.f16303b, "&enc=2", new StringBuilder());
            }
            String strEncodeTp4 = Jni.encodeTp4(this.f16303b);
            this.f16303b = null;
            if (this.f16302a == null) {
                this.f16302a = z.b();
            }
            this.k.put("bloc", strEncodeTp4);
            String str = this.f16302a;
            if (str != null) {
                this.k.put(MapBundleKey.OfflineMapKey.OFFLINE_UPDATE, str);
            }
            this.k.put("trtm", String.format(Locale.CHINA, "%d", Long.valueOf(System.currentTimeMillis())));
        }

        /* JADX WARN: Code restructure failed: missing block: B:4:0x000c, code lost:
        
            r12 = r11.j;
         */
        @Override // com.baidu.location.e.g
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void a(boolean r12) {
            /*
                Method dump skipped, instruction units count: 296
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.baidu.location.b.m.b.a(boolean):void");
        }
    }

    public abstract void a();

    public abstract void a(Message message);

    public String b() {
        String strD = com.baidu.location.b.b.a().d();
        String strM = com.baidu.location.d.m.a().k() ? "&cn=32" : String.format(Locale.CHINA, "&cn=%d", Integer.valueOf(com.baidu.location.d.b.a().e()));
        if (System.currentTimeMillis() - this.f16299m > 60000) {
            this.f16299m = System.currentTimeMillis();
            String strC = com.baidu.location.e.o.c();
            if (!TextUtils.isEmpty(strC)) {
                strM = androidx.compose.foundation.text.o.o(strM, "&qcip6c=", strC);
            }
        }
        if (this.f16294f) {
            this.f16294f = false;
        } else if (!this.f16296h) {
            String strE = z.e();
            if (strE != null) {
                strM = androidx.compose.foundation.text.o.m(strM, strE);
            }
            this.f16296h = true;
        }
        return androidx.compose.foundation.text.o.m(strM, strD);
    }

    public String a(String str) {
        com.baidu.location.d.l lVar;
        String strN;
        if (this.j == null) {
            this.j = com.baidu.location.a.a.b(com.baidu.location.f.getServiceContext());
        }
        if (this.k == null) {
            this.k = com.baidu.location.a.a.c(com.baidu.location.f.getServiceContext());
        }
        com.baidu.location.d.a aVar = this.f16292b;
        if (aVar == null || !aVar.a()) {
            this.f16292b = com.baidu.location.d.b.a().f();
        }
        com.baidu.location.d.l lVar2 = this.f16291a;
        if (lVar2 == null || !lVar2.k()) {
            this.f16291a = com.baidu.location.d.m.a().q();
        }
        Location locationH = com.baidu.location.d.g.a().k() ? com.baidu.location.d.g.a().h() : null;
        com.baidu.location.d.a aVar2 = this.f16292b;
        if ((aVar2 == null || aVar2.d() || this.f16292b.c()) && (((lVar = this.f16291a) == null || lVar.a() == 0) && locationH == null)) {
            return null;
        }
        String strB = b();
        if (l.a().d() == -2) {
            strB = androidx.compose.foundation.text.o.m(strB, "&imo=1");
        }
        int iC = com.baidu.location.e.o.c(com.baidu.location.f.getServiceContext());
        if (iC >= 0) {
            strB = D0.c.j(iC, strB, "&lmd=");
            if (Build.VERSION.SDK_INT >= 28 && !this.f16298l) {
                this.f16298l = true;
                try {
                    if (com.baidu.location.f.getServiceContext().getPackageManager().hasSystemFeature("android.hardware.wifi.rtt")) {
                        strB = strB + "&rtt=1";
                    }
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        }
        com.baidu.location.d.l lVar3 = this.f16291a;
        if ((lVar3 == null || lVar3.a() == 0) && (strN = com.baidu.location.d.m.a().n()) != null) {
            strB = androidx.compose.foundation.text.o.m(strN, strB);
        }
        if (com.baidu.location.d.m.a().h()) {
            strB = androidx.compose.foundation.text.o.m(strB, "&wf_freq=1");
        }
        String str2 = strB;
        if (!this.f16295g) {
            return com.baidu.location.e.o.a(this.f16292b, this.f16291a, locationH, str2, 0);
        }
        this.f16295g = false;
        return com.baidu.location.e.o.a(this.f16292b, this.f16291a, locationH, str2, 0, true);
    }
}
