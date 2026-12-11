package com.baidu.location.d;

import android.annotation.TargetApi;
import android.content.Context;
import android.location.GnssMeasurementsEvent;
import android.location.GnssNavigationMessage;
import android.location.GnssStatus;
import android.location.GpsSatellite;
import android.location.GpsStatus;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.location.OnNmeaMessageListener;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import androidx.appcompat.widget.d1;
import com.baidu.location.BDLocation;
import com.baidu.location.Jni;
import com.baidu.location.b.aa;
import com.baidu.location.b.p;
import com.baidu.location.b.v;
import com.baidu.location.b.z;
import com.baidu.location.e.o;
import com.startburst.sdk.common.okhttp.OkHttpUtils;
import com.yalantis.ucrop.view.CropImageView;
import io.netty.handler.codec.http.websocketx.WebSocketServerHandshaker;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Random;

/* JADX INFO: loaded from: classes.dex */
public class g {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static int f16624A = 0;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private static int f16625B = 0;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private static long f16626C = 0;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private static String f16627Q = null;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private static double f16628S = 100.0d;
    private static float V = -1.0f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static int f16629a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static String f16630b = "";
    public static String c = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static g f16631e = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static Location f16632i = null;
    private static int j = -1;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static int f16633t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static int f16634u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static int f16635v;
    private static int w;
    private static int x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static int f16636y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static int f16637z;
    private BDLocation an;
    private String ar;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Context f16662f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Location f16664h;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private GpsStatus f16666m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private c f16667n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f16668o;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f16670q;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private LocationManager f16663g = null;
    private f k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private h f16665l = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private d f16669p = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private GpsStatus.NmeaListener f16671r = null;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private OnNmeaMessageListener f16672s = null;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private long f16638D = 0;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private boolean f16639E = false;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private boolean f16640F = false;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private String f16641G = null;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private boolean f16642H = false;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private long f16643I = 0;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private long f16644J = 0;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private double f16645K = -1.0d;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private double f16646L = 0.0d;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private double f16647M = 0.0d;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private long f16648N = 0;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private long f16649O = 0;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private long f16650P = 0;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private e f16651R = null;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private long f16652T = 0;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private long f16653U = 0;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private a f16654W = null;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    private b f16655X = null;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    private ArrayList<ArrayList<Float>> f16656Y = new ArrayList<>();

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    private ArrayList<ArrayList<Float>> f16657Z = new ArrayList<>();
    private ArrayList<ArrayList<Float>> aa = new ArrayList<>();

    /* JADX INFO: renamed from: ab, reason: collision with root package name */
    private ArrayList<ArrayList<Float>> f16658ab = new ArrayList<>();
    private ArrayList<ArrayList<Float>> ac = new ArrayList<>();

    /* JADX INFO: renamed from: ad, reason: collision with root package name */
    private ArrayList<ArrayList<Float>> f16659ad = new ArrayList<>();

    /* JADX INFO: renamed from: ae, reason: collision with root package name */
    private ArrayList<ArrayList<Float>> f16660ae = new ArrayList<>();
    private String af = null;
    private long ag = 0;
    private ArrayList<Integer> ah = new ArrayList<>();
    private String ai = null;
    private String aj = null;
    private long ak = 0;
    private long al = -1;
    private long am = -1;
    private boolean ao = false;
    private boolean ap = false;
    private long aq = 0;
    private long as = 0;
    private boolean at = false;
    private boolean au = false;
    private boolean av = false;
    private StringBuilder aw = new StringBuilder();
    private String ax = "";
    private long ay = -1;
    private long az = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f16661d = 0;

    @TargetApi(24)
    public class b extends GnssNavigationMessage.Callback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f16674a;

        private b() {
            this.f16674a = 0;
        }

        @Override // android.location.GnssNavigationMessage.Callback
        public void onGnssNavigationMessageReceived(GnssNavigationMessage gnssNavigationMessage) {
            aa aaVarA;
            long jCurrentTimeMillis;
            if (g.this.f16650P != 0) {
                aaVarA = aa.a();
                jCurrentTimeMillis = g.this.f16650P;
            } else {
                aaVarA = aa.a();
                jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            }
            aaVarA.a(gnssNavigationMessage, jCurrentTimeMillis);
        }

        @Override // android.location.GnssNavigationMessage.Callback
        public void onStatusChanged(int i3) {
            this.f16674a = i3;
        }

        public /* synthetic */ b(g gVar, com.baidu.location.d.h hVar) {
            this();
        }
    }

    @TargetApi(24)
    public class c extends GnssStatus.Callback {
        private c() {
        }

        @Override // android.location.GnssStatus.Callback
        public void onSatelliteStatusChanged(GnssStatus gnssStatus) {
            ArrayList arrayList;
            Float fValueOf = Float.valueOf(1.0f);
            if (g.this.f16663g == null || gnssStatus == null) {
                return;
            }
            g.this.f16653U = System.currentTimeMillis();
            int satelliteCount = gnssStatus.getSatelliteCount();
            g.this.f16658ab.clear();
            g.this.ac.clear();
            g.this.f16659ad.clear();
            g.this.f16660ae.clear();
            int i3 = 0;
            int i10 = 0;
            int i11 = 0;
            for (int i12 = 0; i12 < satelliteCount; i12++) {
                i11++;
                ArrayList arrayList2 = new ArrayList();
                int constellationType = gnssStatus.getConstellationType(i12);
                arrayList2.add(Float.valueOf(gnssStatus.getAzimuthDegrees(i12)));
                arrayList2.add(Float.valueOf(gnssStatus.getElevationDegrees(i12)));
                arrayList2.add(Float.valueOf(gnssStatus.getCn0DbHz(i12)));
                if (gnssStatus.usedInFix(i12)) {
                    i3++;
                    arrayList2.add(fValueOf);
                    if (constellationType == 1) {
                        i10++;
                    }
                } else {
                    arrayList2.add(Float.valueOf(CropImageView.DEFAULT_ASPECT_RATIO));
                }
                arrayList2.add(Float.valueOf(gnssStatus.getSvid(i12)));
                if (constellationType == 1) {
                    arrayList2.add(fValueOf);
                    arrayList = g.this.f16658ab;
                } else {
                    if (constellationType == 5) {
                        arrayList2.add(Float.valueOf(2.0f));
                        g.this.ac.add(arrayList2);
                        g.this.az = System.currentTimeMillis();
                    } else if (constellationType == 3) {
                        arrayList2.add(Float.valueOf(3.0f));
                        arrayList = g.this.f16659ad;
                    } else if (constellationType == 6) {
                        arrayList2.add(Float.valueOf(4.0f));
                        arrayList = g.this.f16660ae;
                    }
                }
                arrayList.add(arrayList2);
            }
            ArrayList arrayList3 = new ArrayList();
            arrayList3.addAll(g.this.f16658ab);
            arrayList3.addAll(g.this.ac);
            arrayList3.addAll(g.this.f16659ad);
            arrayList3.addAll(g.this.f16660ae);
            g.this.b((ArrayList<ArrayList<Float>>) arrayList3);
            g gVar = g.this;
            gVar.f16656Y = gVar.a(true, false, false, false, true, -1.0f);
            g gVar2 = g.this;
            g.f16630b = gVar2.a((ArrayList<ArrayList<Float>>) gVar2.f16656Y);
            g gVar3 = g.this;
            gVar3.f16657Z = gVar3.a(true, true, true, true, true, -1.0f);
            g gVar4 = g.this;
            gVar4.aa = gVar4.a(true, true, true, true, false, -1.0f);
            g gVar5 = g.this;
            g.c = gVar5.a((ArrayList<ArrayList<Float>>) gVar5.aa);
            g.f16629a = i3;
            int unused = g.f16633t = i10;
            int unused2 = g.f16625B = i11;
            long unused3 = g.f16626C = System.currentTimeMillis();
            g gVar6 = g.this;
            int unused4 = g.f16634u = gVar6.a((ArrayList<ArrayList<Float>>) gVar6.f16659ad, true, -1.0f).size();
            g gVar7 = g.this;
            int unused5 = g.f16635v = gVar7.a((ArrayList<ArrayList<Float>>) gVar7.f16660ae, true, -1.0f).size();
            g gVar8 = g.this;
            int unused6 = g.w = gVar8.a((ArrayList<ArrayList<Float>>) gVar8.ac, true, -1.0f).size();
            g gVar9 = g.this;
            int unused7 = g.x = gVar9.a((ArrayList<ArrayList<Float>>) gVar9.f16658ab, false, -1.0f).size();
            g gVar10 = g.this;
            int unused8 = g.f16636y = gVar10.a((ArrayList<ArrayList<Float>>) gVar10.f16659ad, false, -1.0f).size();
            g gVar11 = g.this;
            int unused9 = g.f16637z = gVar11.a((ArrayList<ArrayList<Float>>) gVar11.f16660ae, false, -1.0f).size();
            g gVar12 = g.this;
            int unused10 = g.f16624A = gVar12.a((ArrayList<ArrayList<Float>>) gVar12.ac, false, -1.0f).size();
        }

        @Override // android.location.GnssStatus.Callback
        public void onStopped() {
            g.this.e((Location) null);
            g.this.b(false);
            g.f16629a = 0;
            int unused = g.f16633t = 0;
            int unused2 = g.f16634u = 0;
            int unused3 = g.f16635v = 0;
            int unused4 = g.w = 0;
            int unused5 = g.x = 0;
            int unused6 = g.f16636y = 0;
            int unused7 = g.f16637z = 0;
            int unused8 = g.f16624A = 0;
            int unused9 = g.f16625B = 0;
            int unused10 = g.j = -1;
            Location unused11 = g.f16632i = null;
        }

        public /* synthetic */ c(g gVar, com.baidu.location.d.h hVar) {
            this();
        }

        @Override // android.location.GnssStatus.Callback
        public void onStarted() {
        }

        @Override // android.location.GnssStatus.Callback
        public void onFirstFix(int i3) {
        }
    }

    public class d implements GpsStatus.Listener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f16678b;

        private d() {
            this.f16678b = 0L;
        }

        @Override // android.location.GpsStatus.Listener
        public void onGpsStatusChanged(int i3) {
            ArrayList arrayList;
            Float fValueOf = Float.valueOf(1.0f);
            if (g.this.f16663g == null) {
                return;
            }
            int i10 = 0;
            if (i3 == 2) {
                g.this.e((Location) null);
                g.this.b(false);
                g.f16629a = 0;
                int unused = g.f16633t = 0;
                int unused2 = g.f16634u = 0;
                int unused3 = g.f16635v = 0;
                int unused4 = g.w = 0;
                return;
            }
            if (i3 == 4 && g.this.f16640F) {
                try {
                    if (g.this.f16666m == null) {
                        g gVar = g.this;
                        gVar.f16666m = gVar.f16663g.getGpsStatus(null);
                    } else {
                        g.this.f16663g.getGpsStatus(g.this.f16666m);
                    }
                    g.this.f16653U = System.currentTimeMillis();
                    g.this.f16658ab.clear();
                    g.this.ac.clear();
                    g.this.f16659ad.clear();
                    g.this.f16660ae.clear();
                    int i11 = 0;
                    for (GpsSatellite gpsSatellite : g.this.f16666m.getSatellites()) {
                        ArrayList arrayList2 = new ArrayList();
                        int prn = gpsSatellite.getPrn();
                        arrayList2.add(Float.valueOf(gpsSatellite.getAzimuth()));
                        arrayList2.add(Float.valueOf(gpsSatellite.getElevation()));
                        arrayList2.add(Float.valueOf(gpsSatellite.getSnr()));
                        if (gpsSatellite.usedInFix()) {
                            i10++;
                            arrayList2.add(fValueOf);
                            if (prn >= 1 && prn <= 32) {
                                i11++;
                            }
                        } else {
                            arrayList2.add(Float.valueOf(CropImageView.DEFAULT_ASPECT_RATIO));
                        }
                        arrayList2.add(Float.valueOf(prn));
                        if (prn >= 1 && prn <= 32) {
                            arrayList2.add(fValueOf);
                            arrayList = g.this.f16658ab;
                        } else if (prn >= 201 && prn <= 261) {
                            arrayList2.add(Float.valueOf(2.0f));
                            arrayList = g.this.ac;
                        } else if (prn >= 65 && prn <= 96) {
                            arrayList2.add(Float.valueOf(3.0f));
                            arrayList = g.this.f16659ad;
                        } else if (prn >= 301 && prn <= 336) {
                            arrayList2.add(Float.valueOf(4.0f));
                            arrayList = g.this.f16660ae;
                        }
                        arrayList.add(arrayList2);
                    }
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.addAll(g.this.f16658ab);
                    arrayList3.addAll(g.this.ac);
                    arrayList3.addAll(g.this.f16659ad);
                    arrayList3.addAll(g.this.f16660ae);
                    g.this.b((ArrayList<ArrayList<Float>>) arrayList3);
                    g gVar2 = g.this;
                    gVar2.f16656Y = gVar2.a(true, false, false, false, true, -1.0f);
                    g gVar3 = g.this;
                    g.f16630b = gVar3.a((ArrayList<ArrayList<Float>>) gVar3.f16656Y);
                    g gVar4 = g.this;
                    gVar4.f16657Z = gVar4.a(true, true, true, true, true, -1.0f);
                    g gVar5 = g.this;
                    gVar5.aa = gVar5.a(true, true, true, true, false, -1.0f);
                    g gVar6 = g.this;
                    g.c = gVar6.a((ArrayList<ArrayList<Float>>) gVar6.aa);
                    if (i11 > 0) {
                        int unused5 = g.f16633t = i11;
                    }
                    if (i10 > 0 || System.currentTimeMillis() - this.f16678b > 100) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        this.f16678b = jCurrentTimeMillis;
                        g.f16629a = i10;
                    }
                    long unused6 = g.f16626C = System.currentTimeMillis();
                } catch (Exception unused7) {
                }
            }
        }

        public /* synthetic */ d(g gVar, com.baidu.location.d.h hVar) {
            this();
        }
    }

    public static class e extends Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        WeakReference<g> f16679a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        g f16680b;

        public e(g gVar) {
            this.f16679a = new WeakReference<>(gVar);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (com.baidu.location.f.isServing) {
                g gVar = this.f16679a.get();
                this.f16680b = gVar;
                if (gVar == null) {
                    return;
                }
                int i3 = message.what;
                if (i3 == 1) {
                    gVar.g((Location) message.obj);
                    return;
                }
                if (i3 == 3) {
                    gVar.a("&og=1", (Location) message.obj);
                } else if (i3 == 4) {
                    gVar.a("&og=2", (Location) message.obj);
                } else {
                    if (i3 != 5) {
                        return;
                    }
                    gVar.a((String) message.obj);
                }
            }
        }
    }

    public class f implements LocationListener {
        private f() {
        }

        @Override // android.location.LocationListener
        public void onLocationChanged(Location location) {
            if (location == null && o.f16895f == 4) {
                return;
            }
            if (o.l()) {
                com.baidu.location.d.e.a().a(location);
                return;
            }
            if (!o.a(location) && Math.abs(location.getLatitude()) <= 360.0d && Math.abs(location.getLongitude()) <= 360.0d) {
                g.this.f16650P = location.getTime() / 1000;
                g.this.al = System.currentTimeMillis();
                if (g.this.f16649O != 0) {
                    g.this.f16648N = System.currentTimeMillis() - g.this.f16649O;
                }
                g.this.f16649O = System.currentTimeMillis();
                int i3 = g.f16629a;
                if (i3 == 0) {
                    try {
                        i3 = location.getExtras().getInt("satellites");
                    } catch (Exception unused) {
                    }
                }
                if (i3 == 0 || p.c().k()) {
                    System.currentTimeMillis();
                    long unused2 = g.this.f16653U;
                }
                g.this.b(true);
                g.this.e(location);
                g.this.f16639E = false;
            }
        }

        @Override // android.location.LocationListener
        public void onProviderDisabled(String str) {
            g.this.e((Location) null);
            g.this.b(false);
        }

        @Override // android.location.LocationListener
        public void onStatusChanged(String str, int i3, Bundle bundle) {
            if (i3 == 0) {
                g.this.e((Location) null);
                g.this.b(false);
            } else if (i3 != 1) {
                if (i3 != 2) {
                    return;
                }
                g.this.f16639E = false;
            } else {
                g.this.f16638D = System.currentTimeMillis();
                g.this.f16639E = true;
                g.this.b(false);
            }
        }

        public /* synthetic */ f(g gVar, com.baidu.location.d.h hVar) {
            this();
        }

        @Override // android.location.LocationListener
        public void onProviderEnabled(String str) {
        }
    }

    /* JADX INFO: renamed from: com.baidu.location.d.g$g, reason: collision with other inner class name */
    public class C0089g implements GpsStatus.NmeaListener {
        private C0089g() {
        }

        @Override // android.location.GpsStatus.NmeaListener
        public void onNmeaReceived(long j, String str) {
            if (g.this.f16651R != null) {
                g.this.f16651R.sendMessage(g.this.f16651R.obtainMessage(5, str));
            }
        }

        public /* synthetic */ C0089g(g gVar, com.baidu.location.d.h hVar) {
            this();
        }
    }

    public class h implements LocationListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f16684b;

        private h() {
            this.f16684b = 0L;
        }

        @Override // android.location.LocationListener
        public void onLocationChanged(Location location) {
            if (!(g.this.f16640F && o.f16895f == 4) && location != null && TextUtils.equals(location.getProvider(), "gps") && System.currentTimeMillis() - this.f16684b >= OkHttpUtils.DEFAULT_MILLISECONDS && Math.abs(location.getLatitude()) <= 360.0d && Math.abs(location.getLongitude()) <= 360.0d && z.a(location, false)) {
                this.f16684b = System.currentTimeMillis();
                if (g.this.f16651R != null) {
                    g.this.f16661d = System.currentTimeMillis();
                    g.this.f16651R.sendMessage(g.this.f16651R.obtainMessage(4, location));
                }
            }
        }

        public /* synthetic */ h(g gVar, com.baidu.location.d.h hVar) {
            this();
        }

        @Override // android.location.LocationListener
        public void onProviderDisabled(String str) {
        }

        @Override // android.location.LocationListener
        public void onProviderEnabled(String str) {
        }

        @Override // android.location.LocationListener
        public void onStatusChanged(String str, int i3, Bundle bundle) {
        }
    }

    private g() {
        this.f16668o = false;
        this.f16670q = false;
        this.ar = null;
        try {
            Class.forName("android.location.GnssStatus");
            this.f16668o = true;
        } catch (ClassNotFoundException unused) {
            this.f16668o = false;
        }
        if (Build.VERSION.SDK_INT >= 28) {
            try {
                this.ar = Build.MANUFACTURER;
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        this.f16670q = false;
    }

    public static String l() {
        long jCurrentTimeMillis = System.currentTimeMillis() - f16626C;
        if (jCurrentTimeMillis < 0 || jCurrentTimeMillis >= 3000) {
            return null;
        }
        Locale locale = Locale.US;
        return d1.k(f16625B, f16629a, "&gsvn=", "&gsfn=");
    }

    private int f(Location location) {
        if (location == null) {
            return 0;
        }
        try {
            if (location.isFromMockProvider()) {
                return 100;
            }
            if (Math.abs(this.al - this.am) >= 3000) {
                this.am = -1L;
                this.ap = false;
                this.ao = false;
                this.an = null;
            } else if (this.an == null) {
                if (!this.ao) {
                    return 200;
                }
                if (this.ap) {
                    return 300;
                }
            } else if (!this.ap && this.ao) {
                return 400;
            }
            if (this.al > 0 && this.am == -1) {
                return 500;
            }
        } catch (Error | Exception unused) {
        }
        return 0;
    }

    public Location h() {
        if (this.f16664h != null && Math.abs(System.currentTimeMillis() - this.f16664h.getTime()) <= 60000) {
            return this.f16664h;
        }
        return null;
    }

    public BDLocation i() {
        if (this.an != null && Math.abs(System.currentTimeMillis() - this.am) <= 3000) {
            return this.an;
        }
        return null;
    }

    public synchronized String m() {
        String str;
        str = "-2";
        try {
            if (Math.abs(System.currentTimeMillis() - this.ag) < 3000) {
                String str2 = this.af;
                str = str2 == null ? "0" : str2;
            } else {
                str = "-1";
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return "&gnsf=" + str;
    }

    public static String b(Location location) {
        String strA = a(location);
        return strA != null ? strA.concat("&g_tp=0") : strA;
    }

    public String g() {
        boolean z10;
        if (this.f16664h == null) {
            return null;
        }
        String str = "{\"result\":{\"time\":\"" + o.a() + "\",\"error\":\"61\"},\"content\":{\"point\":{\"x\":\"%f\",\"y\":\"%f\"},\"radius\":\"%d\",\"d\":\"%f\",\"s\":\"%f\",\"n\":\"%d\"";
        int accuracy = (int) (this.f16664h.hasAccuracy() ? this.f16664h.getAccuracy() : 10.0f);
        float speed = (float) (((double) this.f16664h.getSpeed()) * 3.6d);
        if (!this.f16664h.hasSpeed()) {
            speed = -1.0f;
        }
        double[] dArrCoorEncrypt = new double[2];
        if (com.baidu.location.e.f.a().a(this.f16664h.getLongitude(), this.f16664h.getLatitude())) {
            dArrCoorEncrypt = Jni.coorEncrypt(this.f16664h.getLongitude(), this.f16664h.getLatitude(), BDLocation.BDLOCATION_WGS84_TO_GCJ02);
            if (dArrCoorEncrypt[0] <= 0.0d && dArrCoorEncrypt[1] <= 0.0d) {
                dArrCoorEncrypt[0] = this.f16664h.getLongitude();
                dArrCoorEncrypt[1] = this.f16664h.getLatitude();
            }
            z10 = true;
        } else {
            dArrCoorEncrypt[0] = this.f16664h.getLongitude();
            double latitude = this.f16664h.getLatitude();
            dArrCoorEncrypt[1] = latitude;
            if (dArrCoorEncrypt[0] <= 0.0d && latitude <= 0.0d) {
                dArrCoorEncrypt[0] = this.f16664h.getLongitude();
                dArrCoorEncrypt[1] = this.f16664h.getLatitude();
            }
            z10 = false;
        }
        Locale locale = Locale.CHINA;
        String string = String.format(locale, str, Double.valueOf(dArrCoorEncrypt[0]), Double.valueOf(dArrCoorEncrypt[1]), Integer.valueOf(accuracy), Float.valueOf(this.f16664h.getBearing()), Float.valueOf(speed), Integer.valueOf(f16629a));
        if (!z10) {
            string = string.concat(",\"in_cn\":\"0\"");
        }
        if (!o.f16899l) {
            StringBuilder sbW = androidx.compose.foundation.text.o.w(string);
            sbW.append(String.format(locale, ",\"is_mock\":%d", Integer.valueOf(f(this.f16664h))));
            string = sbW.toString();
        }
        if (this.f16664h.hasAltitude()) {
            StringBuilder sbW2 = androidx.compose.foundation.text.o.w(string);
            sbW2.append(String.format(locale, ",\"h\":%.2f}}", Double.valueOf(this.f16664h.getAltitude())));
            return sbW2.toString();
        }
        return androidx.compose.foundation.text.o.m(string, "}}");
    }

    public boolean j() {
        try {
            System.currentTimeMillis();
            if (f16629a == 0) {
                try {
                    this.f16664h.getExtras().getInt("satellites");
                } catch (Exception unused) {
                }
            }
            Location location = this.f16664h;
            return (location == null || location.getLatitude() == 0.0d || this.f16664h.getLongitude() == 0.0d) ? false : true;
        } catch (Exception unused2) {
            Location location2 = this.f16664h;
            return (location2 == null || location2.getLatitude() == 0.0d || this.f16664h.getLongitude() == 0.0d) ? false : true;
        }
    }

    public boolean k() {
        if (!j() || o.l() || System.currentTimeMillis() - this.f16643I > OkHttpUtils.DEFAULT_MILLISECONDS) {
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!this.f16639E || jCurrentTimeMillis - this.f16638D >= 3000) {
            return this.f16642H;
        }
        return true;
    }

    public static String c(Location location) {
        String strA = a(location);
        if (strA == null) {
            return strA;
        }
        StringBuilder sbW = androidx.compose.foundation.text.o.w(strA);
        sbW.append(f16627Q);
        return sbW.toString();
    }

    public static synchronized g a() {
        try {
            if (f16631e == null) {
                f16631e = new g();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f16631e;
    }

    public synchronized void b() {
        if (com.baidu.location.f.isServing) {
            Context serviceContext = com.baidu.location.f.getServiceContext();
            this.f16662f = serviceContext;
            try {
                this.f16663g = (LocationManager) serviceContext.getSystemService("location");
            } catch (Exception unused) {
            }
            this.f16651R = new e(this);
        }
    }

    public synchronized void e() {
        d();
        if (this.f16663g == null) {
            return;
        }
        try {
            e eVar = this.f16651R;
            if (eVar != null) {
                eVar.removeCallbacksAndMessages(null);
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        this.f16663g = null;
    }

    public String f() {
        Location location;
        if (!k() || (location = this.f16664h) == null) {
            return null;
        }
        return androidx.compose.foundation.text.o.o(a(location).replaceAll("ll", "idll").replaceAll("&d=", "&idd=").replaceAll("&s", "&ids="), "&idgps_tp=", this.f16664h.getProvider());
    }

    public static String a(Location location) {
        if (location == null) {
            return null;
        }
        float speed = (float) (((double) location.getSpeed()) * 3.6d);
        if (!location.hasSpeed()) {
            speed = -1.0f;
        }
        int accuracy = (int) (location.hasAccuracy() ? location.getAccuracy() : -1.0f);
        double altitude = location.hasAltitude() ? location.getAltitude() : 555.0d;
        float bearing = location.hasBearing() ? location.getBearing() : -1.0f;
        String str = V < -0.01f ? String.format(Locale.CHINA, "&ll=%.5f|%.5f&s=%.1f&d=%.1f&ll_r=%d&ll_n=%d&ll_h=%.2f&ll_t=%d&ll_sn=%d|%d|%d|%d|%d&ll_asn=%d|%d|%d|%d|%d&ll_snr=%.1f", Double.valueOf(location.getLongitude()), Double.valueOf(location.getLatitude()), Float.valueOf(speed), Float.valueOf(bearing), Integer.valueOf(accuracy), Integer.valueOf(f16629a), Double.valueOf(altitude), Long.valueOf(location.getTime() / 1000), Integer.valueOf(f16629a), Integer.valueOf(f16633t), Integer.valueOf(f16634u), Integer.valueOf(f16635v), Integer.valueOf(w), Integer.valueOf(f16625B), Integer.valueOf(x), Integer.valueOf(f16636y), Integer.valueOf(f16637z), Integer.valueOf(f16624A), Double.valueOf(f16628S)) : String.format(Locale.CHINA, "&ll=%.5f|%.5f&s=%.1f&d=%.1f&ll_r=%d&ll_n=%d&ll_h=%.2f&ll_t=%d&ll_sn=%d|%d|%d|%d|%d&ll_asn=%d|%d|%d|%d|%d&ll_snr=%.1f&ll_bp=%.2f", Double.valueOf(location.getLongitude()), Double.valueOf(location.getLatitude()), Float.valueOf(speed), Float.valueOf(bearing), Integer.valueOf(accuracy), Integer.valueOf(f16629a), Double.valueOf(altitude), Long.valueOf(location.getTime() / 1000), Integer.valueOf(f16629a), Integer.valueOf(f16633t), Integer.valueOf(f16634u), Integer.valueOf(f16635v), Integer.valueOf(w), Integer.valueOf(f16625B), Integer.valueOf(x), Integer.valueOf(f16636y), Integer.valueOf(f16637z), Integer.valueOf(f16624A), Double.valueOf(f16628S), Float.valueOf(V));
        try {
            if (j == 2 && f16632i != null) {
                return str.concat(String.format(Locale.CHINA, "&ll_fake=%d|%.5f|%.5f|%d", Integer.valueOf(j), Double.valueOf(f16632i.getLongitude()), Double.valueOf(f16632i.getLatitude()), Long.valueOf(f16632i.getTime() / 1000)));
            }
            return str + "&ll_fake=" + j;
        } catch (Exception e10) {
            e10.printStackTrace();
            return str;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e(Location location) {
        if (this.f16651R == null || System.currentTimeMillis() - this.as <= 3000) {
            return;
        }
        this.f16651R.sendMessage(this.f16651R.obtainMessage(1, location));
    }

    public void d() {
        c cVar;
        if (this.f16640F) {
            LocationManager locationManager = this.f16663g;
            if (locationManager != null) {
                try {
                    d dVar = this.f16669p;
                    if (dVar != null) {
                        locationManager.removeGpsStatusListener(dVar);
                        this.f16669p = null;
                    }
                    if (this.f16668o && (cVar = this.f16667n) != null) {
                        this.f16663g.unregisterGnssStatusCallback(cVar);
                        this.f16667n = null;
                    }
                    h hVar = this.f16665l;
                    if (hVar != null) {
                        this.f16663g.removeUpdates(hVar);
                        this.f16665l = null;
                    }
                } catch (Exception unused) {
                }
                try {
                    f fVar = this.k;
                    if (fVar != null) {
                        this.f16663g.removeUpdates(fVar);
                    }
                    OnNmeaMessageListener onNmeaMessageListener = this.f16672s;
                    if (onNmeaMessageListener != null) {
                        this.f16663g.removeNmeaListener(onNmeaMessageListener);
                    }
                    if (this.f16671r != null) {
                        Class.forName("android.location.LocationManager").getMethod("removeNmeaListener", GpsStatus.NmeaListener.class).invoke(this.f16663g, this.f16671r);
                    }
                    b bVar = this.f16655X;
                    if (bVar != null) {
                        this.f16663g.unregisterGnssNavigationMessageCallback(bVar);
                    }
                    a(0);
                } catch (Exception unused2) {
                }
            }
            o.f16893d = 0;
            o.f16908u = 0;
            this.k = null;
            this.f16640F = false;
            b(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String a(ArrayList<ArrayList<Float>> arrayList) {
        StringBuilder sb2 = new StringBuilder();
        if (arrayList.size() == 0) {
            return sb2.toString();
        }
        boolean z10 = true;
        for (ArrayList<Float> arrayList2 : arrayList) {
            if (arrayList2.size() == 6) {
                if (z10) {
                    z10 = false;
                } else {
                    sb2.append("|");
                }
                sb2.append(String.format("%.1f;", arrayList2.get(0)));
                sb2.append(String.format("%.1f;", arrayList2.get(1)));
                sb2.append(String.format("%.1f;", arrayList2.get(2)));
                sb2.append(String.format("%.0f;", arrayList2.get(3)));
                sb2.append(String.format("%.0f;", arrayList2.get(4)));
                sb2.append(String.format("%.0f", arrayList2.get(5)));
            }
        }
        return sb2.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(ArrayList<ArrayList<Float>> arrayList) {
        String string;
        if (arrayList == null || arrayList.size() <= 0) {
            string = null;
        } else {
            StringBuilder sb2 = new StringBuilder(100);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.addAll(this.f16658ab);
            sb2.append(com.baidu.location.e.c.g(arrayList2));
            sb2.append("|");
            sb2.append(com.baidu.location.e.c.f(arrayList2));
            sb2.append("|");
            sb2.append(com.baidu.location.e.c.a(arrayList2));
            sb2.append("|");
            sb2.append(com.baidu.location.e.c.h(arrayList2));
            sb2.append("|");
            sb2.append(com.baidu.location.e.c.b(arrayList2));
            sb2.append("|");
            sb2.append(com.baidu.location.e.c.c(arrayList2));
            sb2.append("|");
            sb2.append(com.baidu.location.e.c.e(arrayList2));
            sb2.append("|");
            sb2.append(com.baidu.location.e.c.d(arrayList2));
            string = sb2.toString();
        }
        this.af = string;
        this.ag = System.currentTimeMillis();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(boolean z10) {
        this.f16642H = z10;
        V = -1.0f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ArrayList<ArrayList<Float>> a(ArrayList<ArrayList<Float>> arrayList, boolean z10, float f10) {
        ArrayList<ArrayList<Float>> arrayList2 = new ArrayList<>();
        if (arrayList.size() <= 40 && arrayList.size() != 0) {
            for (ArrayList<Float> arrayList3 : arrayList) {
                if (arrayList3.size() == 6) {
                    float fFloatValue = arrayList3.get(3).floatValue();
                    float fFloatValue2 = arrayList3.get(2).floatValue();
                    if (!z10 || fFloatValue >= 1.0f) {
                        if (f10 <= CropImageView.DEFAULT_ASPECT_RATIO || fFloatValue2 >= f10) {
                            arrayList2.add(arrayList3);
                        }
                    }
                }
            }
        }
        return arrayList2;
    }

    public void c() {
        if (this.f16640F) {
            return;
        }
        com.baidu.location.d.h hVar = null;
        try {
            if (!this.f16668o) {
                d dVar = new d(this, hVar);
                this.f16669p = dVar;
                this.f16663g.addGpsStatusListener(dVar);
            } else if (o.a(this.f16662f, "android.permission.ACCESS_FINE_LOCATION") == 1) {
                c cVar = new c(this, hVar);
                this.f16667n = cVar;
                this.f16663g.registerGnssStatusCallback(cVar);
            }
            h hVar2 = new h(this, hVar);
            this.f16665l = hVar2;
            this.f16663g.requestLocationUpdates("passive", 9000L, CropImageView.DEFAULT_ASPECT_RATIO, hVar2);
        } catch (Exception unused) {
        }
        try {
            this.k = new f(this, hVar);
            try {
                this.f16663g.sendExtraCommand("gps", "force_xtra_injection", new Bundle());
            } catch (Exception unused2) {
            }
            this.f16663g.requestLocationUpdates("gps", 1000L, CropImageView.DEFAULT_ASPECT_RATIO, this.k);
            if (this.f16668o && this.f16655X == null && o.aB == 1 && new Random().nextDouble() < o.aA) {
                this.f16655X = new b(this, hVar);
            }
            b bVar = this.f16655X;
            if (bVar != null) {
                this.f16663g.registerGnssNavigationMessageCallback(bVar);
            }
            this.f16652T = System.currentTimeMillis();
            if (!o.f16899l && o.aQ == 1) {
                com.baidu.location.d.h hVar3 = new com.baidu.location.d.h(this);
                this.f16672s = hVar3;
                this.f16663g.addNmeaListener(hVar3);
            }
            this.f16640F = true;
        } catch (Exception unused3) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ArrayList<ArrayList<Float>> a(boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, float f10) {
        ArrayList<ArrayList<Float>> arrayList = new ArrayList<>();
        if (z10) {
            arrayList.addAll(a(this.f16658ab, z14, f10));
        }
        if (z11) {
            arrayList.addAll(a(this.ac, z14, f10));
        }
        if (z12) {
            arrayList.addAll(a(this.f16659ad, z14, f10));
        }
        if (z13) {
            arrayList.addAll(a(this.f16660ae, z14, f10));
        }
        return arrayList;
    }

    private boolean b(String str) {
        int i3;
        if (str.indexOf(WebSocketServerHandshaker.SUB_PROTOCOL_WILDCARD) != -1 && str.indexOf("$") != -1 && str.indexOf("$") <= str.indexOf(WebSocketServerHandshaker.SUB_PROTOCOL_WILDCARD) && str.length() >= str.indexOf(WebSocketServerHandshaker.SUB_PROTOCOL_WILDCARD)) {
            byte[] bytes = str.substring(0, str.indexOf(WebSocketServerHandshaker.SUB_PROTOCOL_WILDCARD)).getBytes();
            int i10 = bytes[1];
            for (int i11 = 2; i11 < bytes.length; i11++) {
                i10 ^= bytes[i11];
            }
            String str2 = String.format("%02x", Integer.valueOf(i10));
            int iIndexOf = str.indexOf(WebSocketServerHandshaker.SUB_PROTOCOL_WILDCARD);
            if (iIndexOf != -1 && str.length() >= (i3 = iIndexOf + 3) && str2.equalsIgnoreCase(str.substring(iIndexOf + 1, i3))) {
                return true;
            }
        }
        return false;
    }

    public void a(int i3) {
        a aVar;
        LocationManager locationManager;
        if (i3 != 0) {
            if (i3 == 2) {
                this.av = false;
            } else if (i3 == 1) {
            }
            if (!this.au || this.av || !this.f16668o || (aVar = this.f16654W) == null || (locationManager = this.f16663g) == null) {
                return;
            }
            try {
                locationManager.unregisterGnssMeasurementsCallback(aVar);
            } catch (Exception e10) {
                e10.printStackTrace();
            }
            this.f16654W = null;
            this.at = false;
            return;
        }
        this.av = false;
        this.au = false;
        if (this.au) {
        }
    }

    public void a(BDLocation bDLocation) {
        if (o.f16899l || f(this.f16664h) <= 0) {
            com.baidu.location.b.b.a().d(bDLocation);
        } else {
            com.baidu.location.b.b.a().c(bDLocation);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0136, code lost:
    
        r1.setGnssProvider(com.baidu.location.BDLocation.BDLOCATION_GNSS_PROVIDER_FROM_BAIDU_BEIDOU);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void g(android.location.Location r15) {
        /*
            Method dump skipped, instruction units count: 453
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.location.d.g.g(android.location.Location):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str) {
        if (TextUtils.isEmpty(str) || !b(str)) {
            return;
        }
        if (str.startsWith("$GPGGA,")) {
            a(str, 2, 4, 6);
        } else if (str.startsWith("$GPRMC,")) {
            a(str, 3, 5, 2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:46:0x00ed  */
    private void a(String str, int i3, int i10, int i11) {
        if (TextUtils.isEmpty(str) || !b(str)) {
            return;
        }
        String[] strArrSplit = str.split(",");
        if (str.startsWith("$GPGGA,")) {
            if (strArrSplit.length < 7) {
                return;
            }
        } else if (str.startsWith("$GPRMC,") && strArrSplit.length < 6) {
            return;
        }
        if (TextUtils.isEmpty(strArrSplit[i3].trim()) || strArrSplit[i3].trim().length() <= 2) {
            this.an = null;
        } else {
            try {
                double dDoubleValue = (Double.valueOf(strArrSplit[i3].substring(2)).doubleValue() / 60.0d) + Double.valueOf(strArrSplit[i3].substring(0, 2)).doubleValue();
                if (this.an == null) {
                    this.an = new BDLocation();
                }
                this.an.setLatitude(dDoubleValue);
            } catch (NumberFormatException unused) {
                this.ap = true;
            }
        }
        if (this.an == null || TextUtils.isEmpty(strArrSplit[i10].trim()) || strArrSplit[i10].trim().length() <= 3) {
            this.an = null;
        } else {
            try {
                this.an.setLongitude((Double.valueOf(strArrSplit[i10].substring(3)).doubleValue() / 60.0d) + Double.valueOf(strArrSplit[i10].substring(0, 3)).doubleValue());
            } catch (NumberFormatException unused2) {
                this.ap = true;
            }
        }
        if (!TextUtils.isEmpty(strArrSplit[i11].trim())) {
            if (i11 == 2) {
                if (TextUtils.equals(strArrSplit[i11], "V")) {
                    this.ao = false;
                } else if (TextUtils.equals(strArrSplit[i11], "A")) {
                    this.ao = true;
                }
            } else if (i11 == 6) {
                if (TextUtils.equals(strArrSplit[i11], "0")) {
                    this.ao = false;
                } else {
                    this.ao = true;
                }
            }
        }
        if (this.an != null) {
            this.ap = false;
        }
        this.am = System.currentTimeMillis();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, Location location) {
        if (location == null) {
            return;
        }
        StringBuilder sbW = androidx.compose.foundation.text.o.w(str);
        sbW.append(com.baidu.location.b.b.a().d());
        String string = sbW.toString();
        boolean zF = m.a().f();
        v.a(new com.baidu.location.d.a(com.baidu.location.d.b.a().f()));
        v.a(System.currentTimeMillis());
        v.a(new Location(location));
        v.a(string);
        v.b(com.baidu.location.b.c.a().c());
        if (zF) {
            return;
        }
        z.a(v.c(), (l) null, v.d(), string, v.e());
    }

    @TargetApi(24)
    public class a extends GnssMeasurementsEvent.Callback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f16673a;

        @Override // android.location.GnssMeasurementsEvent.Callback
        public void onStatusChanged(int i3) {
            this.f16673a = i3;
        }

        @Override // android.location.GnssMeasurementsEvent.Callback
        public void onGnssMeasurementsReceived(GnssMeasurementsEvent gnssMeasurementsEvent) {
        }
    }

    public void a(boolean z10) {
        if (z10) {
            c();
        } else {
            d();
        }
    }

    public static boolean a(Location location, Location location2, boolean z10) {
        if (location == location2) {
            return false;
        }
        if (location == null || location2 == null) {
            return true;
        }
        float speed = location2.getSpeed();
        if (z10 && ((o.f16908u == 3 || !com.baidu.location.e.f.a().a(location2.getLongitude(), location2.getLatitude())) && speed < 5.0f)) {
            return true;
        }
        float fDistanceTo = location2.distanceTo(location);
        if (speed > o.f16873K) {
            return fDistanceTo > o.f16875M;
        }
        if (speed > o.f16872J) {
            return fDistanceTo > o.f16874L;
        }
        return fDistanceTo > 5.0f;
    }
}
