package com.baidu.location.b;

import android.location.Location;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.util.Log;
import com.baidu.location.Address;
import com.baidu.location.BDLocation;
import com.baidu.location.Poi;
import com.baidu.location.PoiRegion;
import io.netty.handler.traffic.AbstractTrafficShapingHandler;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class p extends m {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static String f16326g = "0";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static boolean f16327i = false;
    private static p j;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private long f16328A;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private double f16332E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private double f16333F;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public m.b f16352f;
    private boolean k = true;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private String f16354l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private BDLocation f16355m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private BDLocation f16356n = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private Location f16357o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private com.baidu.location.d.l f16358p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private com.baidu.location.d.a f16359q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private HashSet<String> f16360r = null;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private com.baidu.location.d.l f16361s = null;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private com.baidu.location.d.a f16362t = null;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f16363u = true;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private volatile boolean f16364v = false;
    private boolean w = false;
    private long x = 0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private long f16365y = 0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private Address f16366z = null;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private String f16329B = null;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private List<Poi> f16330C = null;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private PoiRegion f16331D = null;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private boolean f16334G = false;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private long f16335H = 0;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private long f16336I = 0;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private a f16337J = null;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private boolean f16338K = false;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private boolean f16339L = false;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private boolean f16340M = true;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Handler f16353h = new m.a();

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private boolean f16341N = false;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private boolean f16342O = false;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private b f16343P = null;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private boolean f16344Q = false;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private int f16345R = 0;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private long f16346S = 0;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private boolean f16347T = false;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private String f16348U = null;
    private boolean V = false;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private boolean f16349W = false;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    private boolean f16350X = false;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    private boolean f16351Y = true;

    public class a implements Runnable {
        private a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (p.this.f16338K) {
                p.this.f16338K = false;
                if (p.this.f16339L || com.baidu.location.d.g.a().k()) {
                    return;
                }
                p.this.a(false, false);
            }
        }

        public /* synthetic */ a(p pVar, q qVar) {
            this();
        }
    }

    public class b implements Runnable {
        private b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (p.this.f16344Q) {
                p.this.f16344Q = false;
            }
            if (p.this.w) {
                p.this.w = false;
                p.this.h(null);
            }
        }

        public /* synthetic */ b(p pVar, q qVar) {
            this();
        }
    }

    private p() {
        this.f16352f = null;
        this.f16352f = new m.b();
    }

    public static synchronized p c() {
        try {
            if (j == null) {
                j = new p();
            }
        } catch (Throwable th) {
            throw th;
        }
        return j;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0089  */
    private boolean m() {
        boolean z10;
        double dRandom = Math.random();
        SystemClock.uptimeMillis();
        com.baidu.location.d.a aVarF = com.baidu.location.d.b.a().f();
        com.baidu.location.d.l lVarP = com.baidu.location.d.m.a().p();
        long jG = (lVarP == null || lVarP.a() <= 0) ? 0L : lVarP.g();
        boolean z11 = aVarF != null && aVarF.e() && (lVarP == null || lVarP.a() == 0);
        BDLocation bDLocation = null;
        if (com.baidu.location.c.h.a().d() && com.baidu.location.c.h.a().f() && jG < 60 && (z11 || (0.0d < dRandom && dRandom < com.baidu.location.c.h.a().o()))) {
            BDLocation bDLocationA = com.baidu.location.c.h.a().a(com.baidu.location.d.b.a().f(), com.baidu.location.d.m.a().p(), null, com.baidu.location.c.h.b.IS_MIX_MODE, com.baidu.location.c.h.a.NEED_TO_LOG);
            if (bDLocationA != null) {
                z10 = (com.baidu.location.e.o.f16894e.equals("all") && bDLocationA.getAddrStr() == null) ? false : true;
                if (com.baidu.location.e.o.f16896g && bDLocationA.getLocationDescribe() == null) {
                    z10 = false;
                }
                if (com.baidu.location.e.o.f16898i && bDLocationA.getPoiList() == null) {
                    z10 = false;
                }
            } else {
                z10 = false;
            }
            if (z10) {
                bDLocation = bDLocationA;
            }
        }
        if (bDLocation != null && bDLocation.getLocType() == 66 && this.f16364v) {
            BDLocation bDLocation2 = new BDLocation(bDLocation);
            bDLocation2.setLocType(161);
            if (this.f16364v) {
                this.f16339L = true;
                com.baidu.location.b.b.a().a(bDLocation2);
                this.f16355m = bDLocation2;
                return true;
            }
        }
        return false;
    }

    private String[] n() {
        boolean z10;
        String[] strArr = {"", "Location failed beacuse we can not get any loc information!"};
        StringBuffer stringBuffer = new StringBuffer("&apl=");
        int iB = com.baidu.location.e.o.b(com.baidu.location.f.getServiceContext());
        if (iB == 1) {
            strArr[1] = "Location failed beacuse we can not get any loc information in airplane mode, you can turn it off and try again!!";
        }
        stringBuffer.append(iB);
        String strE = com.baidu.location.e.o.e(com.baidu.location.f.getServiceContext());
        if (strE.contains("per=0|0|")) {
            strArr[1] = "Location failed beacuse we can not get any loc information without any location permission!";
        }
        stringBuffer.append(strE);
        stringBuffer.append("&loc=");
        int iC = com.baidu.location.e.o.c(com.baidu.location.f.getServiceContext());
        if (iC == 0) {
            strArr[1] = "Location failed beacuse we can not get any loc information with the phone loc mode is off, you can turn it on and try again!";
            z10 = true;
        } else {
            z10 = false;
        }
        stringBuffer.append(iC);
        stringBuffer.append("&lmd=");
        int iC2 = com.baidu.location.e.o.c(com.baidu.location.f.getServiceContext());
        if (iC2 >= 0) {
            stringBuffer.append(iC2);
        }
        String strG = com.baidu.location.d.b.a().g();
        String strI = com.baidu.location.d.m.a().i();
        stringBuffer.append(strI);
        stringBuffer.append(strG);
        stringBuffer.append(com.baidu.location.e.o.f(com.baidu.location.f.getServiceContext()));
        if (iB == 1) {
            d.a().a(62, 7, "Location failed beacuse we can not get any loc information in airplane mode, you can turn it off and try again!!");
        } else if (strE.contains("per=0|0|")) {
            d.a().a(62, 4, "Location failed beacuse we can not get any loc information without any location permission!");
        } else if (z10) {
            d.a().a(62, 5, "Location failed beacuse we can not get any loc information with the phone loc mode is off, you can turn it on and try again!");
        } else if (strG != null && strI != null && strG.equals("&sim=1") && !strI.equals("&wifio=1")) {
            d.a().a(62, 6, "Location failed beacuse we can not get any loc information , you can insert a sim card or open wifi and try again!");
        } else if (!com.baidu.location.e.o.l()) {
            d.a().a(62, 9, "Location failed beacuse we can not get any loc information!");
        }
        strArr[0] = stringBuffer.toString();
        return strArr;
    }

    private void o() {
        this.f16364v = false;
        this.f16339L = false;
        this.f16340M = false;
        this.f16334G = false;
        p();
        if (this.f16351Y) {
            this.f16351Y = false;
        }
    }

    private void p() {
        if (this.f16355m == null || !com.baidu.location.d.m.a().k()) {
            return;
        }
        aa.a().d();
    }

    public Address a(BDLocation bDLocation) {
        if (com.baidu.location.e.o.f16894e.equals("all") || com.baidu.location.e.o.f16896g || com.baidu.location.e.o.f16898i) {
            float[] fArr = new float[2];
            Location.distanceBetween(this.f16333F, this.f16332E, bDLocation.getLatitude(), bDLocation.getLongitude(), fArr);
            if (fArr[0] < 100.0d) {
                Address address = this.f16366z;
                if (address != null) {
                    return address;
                }
            } else {
                this.f16329B = null;
                this.f16330C = null;
                this.f16331D = null;
                this.f16334G = true;
                this.f16353h.post(new q(this));
            }
        }
        return null;
    }

    public void b(Message message) {
        if (this.f16341N) {
            c(message);
        }
    }

    public void d() {
        this.f16363u = true;
        this.f16364v = false;
        this.f16341N = true;
    }

    public void e() {
        this.f16364v = false;
        this.w = false;
        this.f16339L = false;
        this.f16340M = true;
        l();
        this.f16341N = false;
    }

    public String f() {
        return this.f16329B;
    }

    public List<Poi> g() {
        return this.f16330C;
    }

    public PoiRegion h() {
        return this.f16331D;
    }

    public boolean i() {
        return this.k;
    }

    public void j() {
        if (!this.w) {
            com.baidu.location.developerextra.b.a().d();
        } else {
            h(null);
            this.w = false;
        }
    }

    public boolean k() {
        return this.f16350X;
    }

    public void l() {
        this.f16355m = null;
    }

    private void c(Message message) {
        if (com.baidu.location.e.o.ax && !com.baidu.location.e.o.d(com.baidu.location.f.getServiceContext())) {
            BDLocation bDLocation = new BDLocation();
            bDLocation.setLocType(62);
            com.baidu.location.b.b.a().a(bDLocation);
            return;
        }
        if (com.baidu.location.e.o.b()) {
            Log.d("baidu_location_service", "isInforbiddenTime on request location ...");
        }
        if (message.getData().getBoolean("isWaitingLocTag", false)) {
            f16327i = true;
        }
        if (com.baidu.location.indoor.n.a().f()) {
            return;
        }
        com.baidu.location.d.e.a().b();
        int iD = com.baidu.location.b.b.a().d(message);
        if (iD == 1) {
            d(message);
            return;
        }
        if (iD == 2) {
            if (com.baidu.location.d.g.a().k()) {
                e(message);
            }
        } else {
            if (iD != 3 && iD != 4) {
                throw new IllegalArgumentException(String.format("this type %d is illegal", Integer.valueOf(iD)));
            }
            g(message);
        }
    }

    private void d(Message message) {
        if (com.baidu.location.d.g.a().k()) {
            e(message);
            u.a().c();
        } else {
            g(message);
            u.a().b();
        }
    }

    private void e(Message message) {
        BDLocation bDLocation = new BDLocation(com.baidu.location.d.g.a().g());
        Location locationH = com.baidu.location.d.g.a().h();
        if (locationH != null && BDLocation.BDLOCATION_GNSS_PROVIDER_FROM_BAIDU_BEIDOU.equals(locationH.getProvider())) {
            bDLocation.setGnssProvider(BDLocation.BDLOCATION_GNSS_PROVIDER_FROM_BAIDU_BEIDOU);
        }
        if (locationH != null) {
            bDLocation.setExtrainfo(locationH.getExtras());
        }
        if (com.baidu.location.e.o.f16894e.equals("all") || com.baidu.location.e.o.f16896g || com.baidu.location.e.o.f16898i) {
            float[] fArr = new float[2];
            Location.distanceBetween(this.f16333F, this.f16332E, bDLocation.getLatitude(), bDLocation.getLongitude(), fArr);
            if (fArr[0] < 100.0f) {
                Address address = this.f16366z;
                if (address != null) {
                    bDLocation.setAddr(address);
                }
                String str = this.f16329B;
                if (str != null) {
                    bDLocation.setLocationDescribe(str);
                }
                List<Poi> list = this.f16330C;
                if (list != null) {
                    bDLocation.setPoiList(list);
                }
                PoiRegion poiRegion = this.f16331D;
                if (poiRegion != null) {
                    bDLocation.setPoiRegion(poiRegion);
                }
            } else {
                this.f16334G = true;
                g(null);
            }
        }
        this.f16355m = bDLocation;
        this.f16356n = null;
        d(bDLocation);
    }

    private void f(Message message) {
        b bVar;
        if (!com.baidu.location.d.m.a().g()) {
            h(message);
            return;
        }
        this.w = true;
        if (this.f16343P == null) {
            this.f16343P = new b(this, null);
        }
        if (this.f16344Q && (bVar = this.f16343P) != null) {
            this.f16353h.removeCallbacks(bVar);
        }
        this.f16353h.postDelayed(this.f16343P, 3500L);
        this.f16344Q = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g(Message message) {
        this.f16345R = 0;
        if (!this.f16363u) {
            f(message);
            this.f16336I = SystemClock.uptimeMillis();
            return;
        }
        this.f16345R = 1;
        this.f16336I = SystemClock.uptimeMillis();
        if (com.baidu.location.d.m.a().l()) {
            f(message);
        } else {
            h(message);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:42:0x00cf  */
    public void h(Message message) {
        Location locationD;
        boolean zA;
        String string;
        StringBuilder sb2;
        String str;
        long jCurrentTimeMillis;
        long jCurrentTimeMillis2 = System.currentTimeMillis() - this.x;
        if (!this.f16364v || jCurrentTimeMillis2 > 12000) {
            if (System.currentTimeMillis() - this.x > 0 && System.currentTimeMillis() - this.x < 1000) {
                if (this.f16355m != null) {
                    com.baidu.location.b.b.a().a(this.f16355m);
                }
                o();
                return;
            }
            this.f16364v = true;
            this.k = a(this.f16359q, this.f16360r);
            boolean zA2 = a(this.f16358p);
            boolean zL = com.baidu.location.e.o.l();
            q qVar = null;
            if (zL) {
                locationD = com.baidu.location.d.e.a().d();
                zA = com.baidu.location.d.e.a().a(this.f16357o, locationD);
            } else {
                locationD = null;
                zA = false;
            }
            if (!zA2 && !this.k && this.f16355m != null && !this.f16334G && !com.baidu.location.d.m.a().h() && !zA) {
                if (this.f16356n != null && System.currentTimeMillis() - this.f16365y > 30000) {
                    this.f16355m = this.f16356n;
                    this.f16356n = null;
                }
                if (u.a().d()) {
                    this.f16355m.setDirection(u.a().e());
                }
                if (this.f16355m.getLocType() == 62) {
                    jCurrentTimeMillis = System.currentTimeMillis() - this.f16346S;
                    if (jCurrentTimeMillis <= 0) {
                        jCurrentTimeMillis = 0;
                    }
                } else {
                    jCurrentTimeMillis = 0;
                }
                if (this.f16355m.getLocType() == 61 || this.f16355m.getLocType() == 161 || this.f16355m.getLocType() == 160 || (this.f16355m.getLocType() == 62 && jCurrentTimeMillis < AbstractTrafficShapingHandler.DEFAULT_MAX_TIME)) {
                    com.baidu.location.b.b.a().a(this.f16355m);
                    o();
                    return;
                }
            }
            this.x = System.currentTimeMillis();
            String strA = a((String) null);
            this.f16342O = false;
            if (strA == null) {
                this.f16342O = true;
                this.f16346S = System.currentTimeMillis();
                String[] strArrN = new String[2];
                try {
                    strArrN = n();
                } catch (Exception e10) {
                    e10.printStackTrace();
                }
                long jCurrentTimeMillis3 = System.currentTimeMillis();
                if (jCurrentTimeMillis3 - this.f16335H > 60000) {
                    this.f16335H = jCurrentTimeMillis3;
                }
                String strN = com.baidu.location.d.m.a().n();
                if (strN != null) {
                    sb2 = androidx.compose.foundation.text.o.w(strN);
                    sb2.append(b());
                    str = strArrN[0];
                } else {
                    sb2 = new StringBuilder("");
                    sb2.append(b());
                    str = strArrN[0];
                }
                sb2.append(str);
                string = sb2.toString();
                com.baidu.location.d.a aVar = this.f16292b;
                if (aVar != null && aVar.i() != null) {
                    string = this.f16292b.i() + string;
                }
                String strA2 = com.baidu.location.e.b.a().a(true);
                if (strA2 != null) {
                    string = androidx.compose.foundation.text.o.m(string, strA2);
                }
            } else {
                StringBuilder sbW = androidx.compose.foundation.text.o.w(strA);
                sbW.append(com.baidu.location.e.o.e(com.baidu.location.f.getServiceContext()));
                string = sbW.toString();
            }
            if (zL) {
                String strB = com.baidu.location.d.e.a().b(locationD);
                if (strB != null) {
                    string = androidx.compose.foundation.text.o.o(string, strB, "&per_c=1");
                }
                this.f16357o = locationD;
            }
            if (this.f16354l != null) {
                StringBuilder sbW2 = androidx.compose.foundation.text.o.w(string);
                sbW2.append(this.f16354l);
                string = sbW2.toString();
                this.f16354l = null;
            }
            StringBuilder sbW3 = androidx.compose.foundation.text.o.w(string);
            sbW3.append(c.a().c());
            String string2 = sbW3.toString();
            com.baidu.location.d.l lVar = this.f16291a;
            this.f16352f.a(string2, lVar != null ? lVar.f() : 0L);
            this.f16359q = this.f16292b;
            this.f16360r = this.c;
            this.f16358p = this.f16291a;
            if (!com.baidu.location.d.g.a().k()) {
                m();
            }
            if (com.baidu.location.c.h.a().h()) {
                if (this.f16337J == null) {
                    this.f16337J = new a(this, qVar);
                }
                this.f16353h.postDelayed(this.f16337J, com.baidu.location.c.h.a().a(com.baidu.location.d.d.a(com.baidu.location.d.b.a().e())));
                this.f16338K = true;
            }
            if (this.f16363u) {
                this.f16363u = false;
                if (com.baidu.location.d.m.a().k() && message != null && com.baidu.location.b.b.a().e(message) < 1000 && com.baidu.location.c.h.a().d()) {
                    com.baidu.location.c.h.a().i();
                }
                com.baidu.location.developerextra.b.a().b();
            }
            int i3 = this.f16345R;
            if (i3 > 0) {
                if (i3 == 2) {
                    com.baidu.location.d.m.a().g();
                }
                this.f16345R = 0;
            }
        }
    }

    @Override // com.baidu.location.b.m
    public void a() {
        BDLocation bDLocation;
        a aVar = this.f16337J;
        if (aVar != null && this.f16338K) {
            this.f16338K = false;
            this.f16353h.removeCallbacks(aVar);
        }
        if (com.baidu.location.d.g.a().k()) {
            BDLocation bDLocation2 = new BDLocation(com.baidu.location.d.g.a().g());
            Location locationH = com.baidu.location.d.g.a().h();
            if (locationH != null && BDLocation.BDLOCATION_GNSS_PROVIDER_FROM_BAIDU_BEIDOU.equals(locationH.getProvider())) {
                bDLocation2.setGnssProvider(BDLocation.BDLOCATION_GNSS_PROVIDER_FROM_BAIDU_BEIDOU);
            }
            if (locationH != null) {
                bDLocation2.setExtrainfo(locationH.getExtras());
            }
            if (com.baidu.location.e.o.f16894e.equals("all") || com.baidu.location.e.o.f16896g || com.baidu.location.e.o.f16898i) {
                float[] fArr = new float[2];
                Location.distanceBetween(this.f16333F, this.f16332E, bDLocation2.getLatitude(), bDLocation2.getLongitude(), fArr);
                if (fArr[0] < 100.0f) {
                    Address address = this.f16366z;
                    if (address != null) {
                        bDLocation2.setAddr(address);
                    }
                    String str = this.f16329B;
                    if (str != null) {
                        bDLocation2.setLocationDescribe(str);
                    }
                    List<Poi> list = this.f16330C;
                    if (list != null) {
                        bDLocation2.setPoiList(list);
                    }
                    PoiRegion poiRegion = this.f16331D;
                    if (poiRegion != null) {
                        bDLocation2.setPoiRegion(poiRegion);
                    }
                }
            }
            com.baidu.location.b.b.a().a(bDLocation2);
        } else {
            if (this.f16339L) {
                o();
                return;
            }
            if (com.baidu.location.c.h.a().d() && com.baidu.location.c.h.a().e()) {
                bDLocation = com.baidu.location.c.h.a().a(com.baidu.location.d.b.a().f(), com.baidu.location.d.m.a().p(), null, com.baidu.location.c.h.b.IS_NOT_MIX_MODE, com.baidu.location.c.h.a.NEED_TO_LOG);
                if (bDLocation != null && bDLocation.getLocType() == 66) {
                    com.baidu.location.b.b.a().a(bDLocation);
                }
            } else {
                bDLocation = null;
            }
            if (bDLocation == null || bDLocation.getLocType() == 67) {
                if (this.k || this.f16355m == null) {
                    if (com.baidu.location.c.a.a().f16449a) {
                        bDLocation = com.baidu.location.c.a.a().a(false);
                    } else if (bDLocation == null) {
                        bDLocation = new BDLocation();
                        bDLocation.setLocType(67);
                    }
                    if (bDLocation != null) {
                        com.baidu.location.b.b.a().a(bDLocation);
                        if (bDLocation.getLocType() == 67 && !this.f16342O) {
                            d.a().a(67, 3, "Offline location failed, please check the net (wifi/cell)!");
                        }
                        boolean z10 = (com.baidu.location.e.o.f16894e.equals("all") && bDLocation.getAddrStr() == null) ? false : true;
                        if (com.baidu.location.e.o.f16896g && bDLocation.getLocationDescribe() == null) {
                            z10 = false;
                        }
                        if (!((com.baidu.location.e.o.f16898i && bDLocation.getPoiList() == null) ? false : z10)) {
                            bDLocation.setLocType(67);
                        }
                    }
                } else {
                    com.baidu.location.b.b.a().a(this.f16355m);
                }
            }
            this.f16356n = null;
        }
        o();
    }

    public void b(BDLocation bDLocation) {
        d dVarA;
        int i3;
        String str;
        String strI;
        com.baidu.location.d.l lVar;
        BDLocation bDLocation2;
        String str2;
        BDLocation bDLocation3 = new BDLocation(bDLocation);
        if (bDLocation.hasAddr()) {
            Address address = bDLocation.getAddress();
            this.f16366z = address;
            if (address != null && (str2 = address.cityCode) != null) {
                f16326g = str2;
                this.f16328A = System.currentTimeMillis();
            }
            this.f16332E = bDLocation.getLongitude();
            this.f16333F = bDLocation.getLatitude();
        }
        if (bDLocation.getLocationDescribe() != null) {
            this.f16329B = bDLocation.getLocationDescribe();
            this.f16332E = bDLocation.getLongitude();
            this.f16333F = bDLocation.getLatitude();
        }
        if (bDLocation.getPoiList() != null) {
            this.f16330C = bDLocation.getPoiList();
            this.f16332E = bDLocation.getLongitude();
            this.f16333F = bDLocation.getLatitude();
        }
        if (bDLocation.getPoiRegion() != null) {
            this.f16331D = bDLocation.getPoiRegion();
            this.f16332E = bDLocation.getLongitude();
            this.f16333F = bDLocation.getLatitude();
        }
        boolean z10 = false;
        if (com.baidu.location.d.g.a().k()) {
            BDLocation bDLocation4 = new BDLocation(com.baidu.location.d.g.a().g());
            Location locationH = com.baidu.location.d.g.a().h();
            if (locationH != null && BDLocation.BDLOCATION_GNSS_PROVIDER_FROM_BAIDU_BEIDOU.equals(locationH.getProvider())) {
                bDLocation4.setGnssProvider(BDLocation.BDLOCATION_GNSS_PROVIDER_FROM_BAIDU_BEIDOU);
            }
            if (locationH != null) {
                bDLocation4.setExtrainfo(locationH.getExtras());
            }
            if (com.baidu.location.e.o.f16894e.equals("all") || com.baidu.location.e.o.f16896g || com.baidu.location.e.o.f16898i) {
                float[] fArr = new float[2];
                Location.distanceBetween(this.f16333F, this.f16332E, bDLocation4.getLatitude(), bDLocation4.getLongitude(), fArr);
                if (fArr[0] < 100.0f) {
                    Address address2 = this.f16366z;
                    if (address2 != null) {
                        bDLocation4.setAddr(address2);
                    }
                    String str3 = this.f16329B;
                    if (str3 != null) {
                        bDLocation4.setLocationDescribe(str3);
                    }
                    List<Poi> list = this.f16330C;
                    if (list != null) {
                        bDLocation4.setPoiList(list);
                    }
                    PoiRegion poiRegion = this.f16331D;
                    if (poiRegion != null) {
                        bDLocation4.setPoiRegion(poiRegion);
                    }
                }
            }
            d(bDLocation4);
            o();
            return;
        }
        if (this.f16339L) {
            float[] fArr2 = new float[2];
            BDLocation bDLocation5 = this.f16355m;
            if (bDLocation5 != null) {
                Location.distanceBetween(bDLocation5.getLatitude(), this.f16355m.getLongitude(), bDLocation.getLatitude(), bDLocation.getLongitude(), fArr2);
            }
            if (fArr2[0] > 10.0f) {
                this.f16355m = bDLocation;
                if (!this.f16340M) {
                    this.f16340M = false;
                    com.baidu.location.b.b.a().a(bDLocation);
                }
            } else if (bDLocation.getUserIndoorState() > -1) {
                this.f16355m = bDLocation;
                com.baidu.location.b.b.a().a(bDLocation);
            }
            o();
            return;
        }
        if (bDLocation.getLocType() == 167) {
            d.a().a(167, 8, "NetWork location failed because baidu location service can not caculate the location!");
        } else if (bDLocation.getLocType() == 161) {
            int iC = com.baidu.location.e.o.c(com.baidu.location.f.getServiceContext());
            if (iC == 0 || iC == 2) {
                d.a().a(161, 1, "NetWork location successful, open gps will be better!");
            } else if (bDLocation.getRadius() >= 100.0f && bDLocation.getNetworkLocationType() != null && bDLocation.getNetworkLocationType().equals("cl") && (strI = com.baidu.location.d.m.a().i()) != null && !strI.equals("&wifio=1")) {
                d.a().a(161, 2, "NetWork location successful, open wifi will be better!");
            }
        } else {
            int i10 = 160;
            if (bDLocation.getLocType() == 160) {
                dVarA = d.a();
                i3 = 10;
                str = "Coarse location successful, open Accurately locate permission will be better!";
            } else if (com.baidu.location.e.o.l()) {
                i10 = 62;
                if (bDLocation.getLocType() == 62) {
                    dVarA = d.a();
                    i3 = 11;
                    str = "Coarse location failed because we can not get any loc result";
                }
            }
            dVarA.a(i10, i3, str);
        }
        String strC = null;
        this.f16356n = null;
        if (bDLocation.getLocType() == 161 && "cl".equals(bDLocation.getNetworkLocationType()) && (bDLocation2 = this.f16355m) != null && bDLocation2.getLocType() == 161 && "wf".equals(this.f16355m.getNetworkLocationType()) && System.currentTimeMillis() - this.f16365y < 30000) {
            this.f16356n = bDLocation;
            z10 = true;
        }
        com.baidu.location.b.b bVarA = com.baidu.location.b.b.a();
        if (z10) {
            bVarA.a(this.f16355m);
        } else {
            bVarA.a(bDLocation);
            this.f16365y = System.currentTimeMillis();
        }
        if (!com.baidu.location.e.o.a(bDLocation)) {
            this.f16355m = null;
        } else if (!z10) {
            this.f16355m = bDLocation;
        }
        int iA = com.baidu.location.e.o.a(m.f16290d, "ssid\":\"", "\"");
        if (iA != Integer.MIN_VALUE && (lVar = this.f16358p) != null) {
            strC = lVar.c(iA);
        }
        this.f16354l = strC;
        if (com.baidu.location.c.h.a().d() && bDLocation.getLocType() == 161 && "cl".equals(bDLocation.getNetworkLocationType()) && a(this.f16359q)) {
            com.baidu.location.c.h.a().a(this.f16359q, null, bDLocation3, com.baidu.location.c.h.b.IS_NOT_MIX_MODE, com.baidu.location.c.h.a.NO_NEED_TO_LOG);
            this.f16362t = this.f16359q;
        }
        if (com.baidu.location.c.h.a().d() && bDLocation.getLocType() == 161 && "wf".equals(bDLocation.getNetworkLocationType())) {
            com.baidu.location.c.h.a().a(null, this.f16358p, bDLocation3, com.baidu.location.c.h.b.IS_NOT_MIX_MODE, com.baidu.location.c.h.a.NO_NEED_TO_LOG);
            this.f16361s = this.f16358p;
        }
        if (this.f16359q != null) {
            com.baidu.location.c.a.a().a(m.f16290d, this.f16359q, this.f16358p, bDLocation3);
        }
        if (com.baidu.location.d.m.a().k()) {
            com.baidu.location.c.h.a().i();
            com.baidu.location.c.h.a().m();
        }
        o();
    }

    private void d(BDLocation bDLocation) {
        if (com.baidu.location.e.o.f16899l || bDLocation.getMockGpsStrategy() <= 0) {
            com.baidu.location.b.b.a().a(bDLocation);
        } else {
            com.baidu.location.b.b.a().c(bDLocation);
        }
    }

    private void e(BDLocation bDLocation) {
        this.f16350X = bDLocation != null && bDLocation.isInIndoorPark();
    }

    @Override // com.baidu.location.b.m
    public void a(Message message) {
        a aVar = this.f16337J;
        if (aVar != null && this.f16338K) {
            this.f16338K = false;
            this.f16353h.removeCallbacks(aVar);
        }
        BDLocation bDLocation = (BDLocation) message.obj;
        int i3 = message.arg1;
        if (bDLocation != null && bDLocation.getLocType() == 161) {
            b(bDLocation.getTraffic());
            e(bDLocation);
            if (i3 == 1) {
                c.a().a(bDLocation, "gcj02", null);
            }
        }
        if (bDLocation != null && bDLocation.getLocType() == 167 && this.f16342O) {
            bDLocation.setLocType(62);
        }
        b(bDLocation);
    }

    public void c(BDLocation bDLocation) {
        this.f16355m = new BDLocation(bDLocation);
    }

    private void b(String str) {
        this.f16349W = str != null && "subway".equals(str.toLowerCase());
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0046  */
    public void a(boolean z10, boolean z11) {
        BDLocation bDLocationA;
        if (com.baidu.location.c.h.a().d() && com.baidu.location.c.h.a().g()) {
            bDLocationA = com.baidu.location.c.h.a().a(com.baidu.location.d.b.a().f(), com.baidu.location.d.m.a().p(), null, com.baidu.location.c.h.b.IS_NOT_MIX_MODE, com.baidu.location.c.h.a.NEED_TO_LOG);
            if ((bDLocationA == null || bDLocationA.getLocType() == 67) && z10 && com.baidu.location.c.a.a().f16449a) {
                bDLocationA = com.baidu.location.c.a.a().a(false);
            }
        } else if (z10 && com.baidu.location.c.a.a().f16449a) {
            bDLocationA = com.baidu.location.c.a.a().a(false);
        } else {
            bDLocationA = null;
        }
        if (bDLocationA == null || bDLocationA.getLocType() != 66) {
            return;
        }
        boolean z12 = (com.baidu.location.e.o.f16894e.equals("all") && bDLocationA.getAddrStr() == null) ? false : true;
        if (com.baidu.location.e.o.f16896g && bDLocationA.getLocationDescribe() == null) {
            z12 = false;
        }
        if (((com.baidu.location.e.o.f16898i && bDLocationA.getPoiList() == null) ? false : z12) || z11) {
            com.baidu.location.b.b.a().a(bDLocationA);
        }
    }

    private boolean a(com.baidu.location.d.a aVar) {
        if (aVar == null) {
            return false;
        }
        com.baidu.location.d.a aVar2 = this.f16362t;
        if (aVar2 == null) {
            return true;
        }
        return !aVar.a(aVar2);
    }

    private boolean a(com.baidu.location.d.a aVar, com.baidu.location.d.a aVar2) {
        if (aVar2 == aVar) {
            return false;
        }
        if (aVar2 == null || aVar == null) {
            return true;
        }
        return !aVar.a(aVar2);
    }

    private boolean a(com.baidu.location.d.a aVar, HashSet<String> hashSet) {
        com.baidu.location.d.a aVarF = com.baidu.location.d.b.a().f();
        this.f16292b = aVarF;
        boolean zA = a(aVar, aVarF);
        if (com.baidu.location.e.o.aF == 0) {
            return zA;
        }
        boolean z10 = zA || com.baidu.location.d.b.a().a(aVar, this.f16292b);
        HashSet<String> hashSetA = com.baidu.location.d.b.a().a(this.f16292b);
        this.c = hashSetA;
        return z10 || a(hashSet, hashSetA);
    }

    private boolean a(com.baidu.location.d.l lVar) {
        com.baidu.location.d.l lVarQ = com.baidu.location.d.m.a().q();
        this.f16291a = lVarQ;
        if (lVar == lVarQ) {
            return false;
        }
        if (lVarQ == null || lVar == null) {
            return true;
        }
        return !lVar.c(lVarQ);
    }

    private boolean a(HashSet<String> hashSet, HashSet<String> hashSet2) {
        if ((hashSet == null || hashSet.isEmpty()) && (hashSet2 == null || hashSet2.isEmpty())) {
            return false;
        }
        if (hashSet == null || hashSet.isEmpty() || hashSet2 == null || hashSet2.isEmpty()) {
            return true;
        }
        int size = hashSet.size();
        Iterator<String> it = hashSet.iterator();
        int i3 = 0;
        while (it.hasNext()) {
            if (hashSet2.contains(it.next())) {
                i3++;
            }
        }
        return ((float) i3) < ((float) size) * com.baidu.location.e.o.aG;
    }
}
