package com.baidu.location.indoor;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.location.Location;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import androidx.appcompat.widget.d1;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.baidu.location.BDLocation;
import com.baidu.location.Jni;
import com.baidu.location.PoiRegion;
import com.startburst.sdk.common.okhttp.OkHttpUtils;
import com.yalantis.ucrop.view.CropImageView;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.ConcurrentModificationException;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes.dex */
public class n implements SensorEventListener {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private int f17075A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private int f17076B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private k<String> f17077C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private int f17078D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private k<String> f17079E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private double f17080F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private double f17081G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private double f17082H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private boolean f17083I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private boolean f17084J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private List<i> f17085K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private int f17086L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private int f17087M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private int f17088N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private com.baidu.location.indoor.a f17089O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private String f17090P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private l f17091Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private boolean f17092R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private boolean f17093S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private y f17094T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private y.a f17095U;
    private int V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private BDLocation f17096W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    private boolean f17097X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    private boolean f17098Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    private boolean f17099Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public d f17100a;
    private boolean aa;

    /* JADX INFO: renamed from: ab, reason: collision with root package name */
    private boolean f17101ab;
    private Sensor ac;

    /* JADX INFO: renamed from: ad, reason: collision with root package name */
    private boolean f17102ad;

    /* JADX INFO: renamed from: ae, reason: collision with root package name */
    private c f17103ae;
    private e af;
    private g ag;
    private b ah;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public SimpleDateFormat f17104b;
    private int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f17105d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f17106e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f17107f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f17108g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private volatile boolean f17109h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private h f17110i;
    private j j;
    private long k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f17111l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f17112m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f17113n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f17114o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f17115p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private String f17116q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private v.b f17117r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f17118s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f17119t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private String f17120u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private String f17121v;
    private t w;
    private String x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private String f17122y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private String f17123z;

    public class a {
    }

    public class b {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private ArrayList<Double> f17127e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private ArrayList<String> f17128f;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private Map<String, Integer> f17131i;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f17124a = null;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private Map<String, Double> f17129g = null;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f17130h = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f17125b = 0;
        public String c = null;

        public b() {
            this.f17127e = null;
            this.f17128f = null;
            this.f17131i = null;
            this.f17127e = new ArrayList<>();
            this.f17128f = new ArrayList<>();
            this.f17131i = new HashMap();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public int a(BDLocation bDLocation) {
            double dDoubleValue = 0.0d;
            Double dValueOf = Double.valueOf(0.0d);
            if (!bDLocation.getBuildingID().equals(this.c)) {
                this.c = bDLocation.getBuildingID();
                a();
            }
            if (b(bDLocation.getRetFields("p_floor")) != 0) {
                this.f17125b = 0;
                return 1;
            }
            try {
                if (this.f17128f.size() == 0) {
                    for (Map.Entry<String, Double> entry : this.f17129g.entrySet()) {
                        this.f17128f.add(entry.getKey());
                        this.f17127e.add(entry.getValue());
                    }
                } else {
                    ArrayList<String> arrayList = new ArrayList<>();
                    ArrayList arrayList2 = new ArrayList();
                    Iterator<String> it = this.f17128f.iterator();
                    while (it.hasNext()) {
                        arrayList.add(it.next());
                        arrayList2.add(dValueOf);
                    }
                    HashMap map = new HashMap();
                    for (Map.Entry<String, Double> entry2 : this.f17129g.entrySet()) {
                        String key = entry2.getKey();
                        Double value = entry2.getValue();
                        map.put(key, value);
                        if (!this.f17128f.contains(key)) {
                            arrayList.add(key);
                            arrayList2.add(value);
                        }
                    }
                    Iterator<Double> it2 = this.f17129g.values().iterator();
                    double dDoubleValue2 = 0.0d;
                    while (it2.hasNext()) {
                        dDoubleValue2 += it2.next().doubleValue();
                    }
                    for (int i3 = 0; i3 < arrayList.size(); i3++) {
                        arrayList2.set(i3, map.containsKey(arrayList.get(i3)) ? map.get(arrayList.get(i3)) : Double.valueOf((1.0d - dDoubleValue2) / ((double) (this.f17130h - map.size()))));
                    }
                    ArrayList<Double> arrayList3 = new ArrayList<>();
                    for (int i10 = 0; i10 < arrayList.size(); i10++) {
                        arrayList3.add(dValueOf);
                    }
                    for (int i11 = 0; i11 < this.f17128f.size(); i11++) {
                        Double d10 = this.f17127e.get(i11);
                        ArrayList<Double> arrayListA = a(arrayList, this.f17128f.get(i11));
                        for (int i12 = 0; i12 < arrayList.size(); i12++) {
                            arrayList3.set(i12, Double.valueOf((d10.doubleValue() * arrayListA.get(i12).doubleValue() * ((Double) arrayList2.get(i12)).doubleValue()) + arrayList3.get(i12).doubleValue()));
                        }
                    }
                    this.f17128f = arrayList;
                    this.f17127e = a(arrayList3);
                }
                String str = null;
                for (int i13 = 0; i13 < this.f17128f.size(); i13++) {
                    if (this.f17127e.get(i13).doubleValue() > dDoubleValue) {
                        dDoubleValue = this.f17127e.get(i13).doubleValue();
                        str = this.f17128f.get(i13);
                    }
                }
                this.f17124a = str;
            } catch (Exception unused) {
                this.f17125b = 0;
            }
            this.f17125b = 1;
            return 0;
        }

        private int b(String str) {
            try {
                String[] strArrSplit = str.split(";");
                if (strArrSplit.length <= 1) {
                    return 1;
                }
                this.f17130h = Integer.parseInt(strArrSplit[0]);
                this.f17129g = new HashMap();
                for (int i3 = 1; i3 < strArrSplit.length; i3++) {
                    String[] strArrSplit2 = strArrSplit[i3].split(":");
                    this.f17129g.put(strArrSplit2[0], Double.valueOf(Double.parseDouble(strArrSplit2[1])));
                }
                return 0;
            } catch (Exception unused) {
                return 1;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public String b() {
            return this.f17124a;
        }

        private int a(String str) {
            if (this.f17131i.containsKey(str)) {
                return this.f17131i.get(str).intValue();
            }
            int i3 = 1000;
            try {
                if (str.startsWith("F") || str.startsWith("f")) {
                    i3 = Integer.parseInt(str.substring(1)) - 1;
                } else if (str.startsWith("B") || str.startsWith("b")) {
                    i3 = -Integer.parseInt(str.substring(1));
                }
            } catch (Exception unused) {
            }
            this.f17131i.put(str, Integer.valueOf(i3));
            return i3;
        }

        private ArrayList<Double> a(ArrayList<Double> arrayList) {
            ArrayList<Double> arrayList2 = new ArrayList<>();
            Double dValueOf = Double.valueOf(0.0d);
            for (Double d10 : arrayList) {
                dValueOf = Double.valueOf(d10.doubleValue() + dValueOf.doubleValue());
            }
            Iterator<Double> it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(Double.valueOf(it.next().doubleValue() / dValueOf.doubleValue()));
            }
            return arrayList2;
        }

        private ArrayList<Double> a(ArrayList<String> arrayList, String str) {
            int i3;
            ArrayList<Double> arrayList2 = new ArrayList<>();
            double[] dArr = {180.0d, 10.0d, 1.0d};
            int iA = a(str);
            Iterator<String> it = arrayList.iterator();
            if (iA == 1000) {
                while (it.hasNext()) {
                    arrayList2.add(Double.valueOf(it.next().equals(str) ? dArr[0] : dArr[2]));
                }
            } else {
                while (it.hasNext()) {
                    int iA2 = a(it.next());
                    if (iA2 == 1000) {
                        i3 = 2;
                    } else {
                        i3 = iA > iA2 ? iA - iA2 : iA2 - iA;
                    }
                    if (i3 > 2) {
                        i3 = 2;
                    }
                    arrayList2.add(Double.valueOf(dArr[i3]));
                }
            }
            return arrayList2;
        }

        private void a() {
            this.f17127e.clear();
            this.f17128f.clear();
            this.f17131i.clear();
        }
    }

    public class c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private float f17134d = -0.18181887f;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private float f17135e = -0.90904963f;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private float f17136f = -0.55321634f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private float f17137g = -0.05259979f;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private float f17138h = 24.0f;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private float f17139i = 8.61f;
        private float j = 4.25f;
        private float k = 60.39f;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private float f17140l = 15.6f;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private float f17141m = 68.07f;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private float f17142n = 11.61f;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public ArrayList<ArrayList<Float>> f17132a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public double[] f17133b = null;

        public c() {
        }

        public double a(double d10, double d11, double d12, double d13) {
            double[] dArrA = a(d11, d12);
            double dAbs = Math.abs(d13 - dArrA[0]);
            return dAbs > dArrA[1] * 2.0d ? d10 + dAbs : d10;
        }

        public double[] a(double d10, double d11) {
            return com.baidu.location.developerextra.a.a().a(d10, d11);
        }
    }

    public class d extends Handler {
        public d() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) throws Throwable {
            if (com.baidu.location.f.isServing) {
                int i3 = message.what;
                if (i3 == 21) {
                    n.this.a(message);
                    return;
                }
                if (i3 == 41) {
                    n.this.k();
                } else if (i3 != 801) {
                    super.dispatchMessage(message);
                } else {
                    n.this.a((BDLocation) message.obj);
                }
            }
        }
    }

    public class e {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private double f17145b = -1.0d;
        private long c = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f17146d = 0;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f17147e = 0;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private long f17148f = 0;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private long f17149g = 0;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private long f17150h = 0;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private long f17151i = 0;
        private long j = 0;
        private long k = 0;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private double f17152l = 0.0d;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private double f17153m = 0.0d;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private double f17154n = 0.0d;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private double f17155o = 0.0d;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private int f17156p = 0;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private int f17157q = 0;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private com.baidu.location.d.l f17158r = null;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private long f17159s = 0;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private int f17160t = 0;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private int f17161u = 0;

        public e() {
        }

        private boolean c() {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - this.f17150h < OkHttpUtils.DEFAULT_MILLISECONDS && jCurrentTimeMillis - this.c > 30000) {
                return false;
            }
            if (jCurrentTimeMillis - this.k >= OkHttpUtils.DEFAULT_MILLISECONDS) {
                return true;
            }
            long j = this.j;
            return j == 0 || jCurrentTimeMillis - j <= 16000 || jCurrentTimeMillis - this.c <= 30000;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void d() {
            long jCurrentTimeMillis = System.currentTimeMillis();
            com.baidu.location.d.l lVarR = com.baidu.location.d.m.a().r();
            if (lVarR.f16709a == null) {
                return;
            }
            com.baidu.location.d.l lVar = this.f17158r;
            if (lVar == null || !lVarR.b(lVar)) {
                if (jCurrentTimeMillis - this.f17159s < OkHttpUtils.DEFAULT_MILLISECONDS) {
                    this.f17146d = jCurrentTimeMillis;
                }
                this.f17159s = jCurrentTimeMillis;
                this.f17158r = lVarR;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean e() {
            if (this.f17161u == 1 || !c() || this.f17145b > 25.0d || System.currentTimeMillis() - this.f17151i > 30000) {
                return false;
            }
            this.f17148f = System.currentTimeMillis();
            return true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a() {
            this.f17145b = -1.0d;
            this.c = 0L;
            this.f17146d = 0L;
            this.f17148f = 0L;
            this.f17149g = 0L;
            this.f17150h = 0L;
            this.f17151i = 0L;
            this.j = 0L;
            this.k = 0L;
            this.f17152l = 0.0d;
            this.f17153m = 0.0d;
            this.f17156p = 0;
            this.f17157q = 0;
            this.f17158r = null;
            this.f17159s = 0L;
            this.f17160t = 0;
            this.f17161u = 0;
            this.f17147e = 0L;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean b() {
            System.currentTimeMillis();
            if (n.this.f17111l || this.f17156p < 3) {
                return false;
            }
            if (!com.baidu.location.d.m.a().i().contains("&wifio") && n.this.c != 1) {
                return false;
            }
            this.f17161u = 1;
            return true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(double d10, double d11, double d12, long j) {
            this.j = j;
            this.f17161u = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(Location location, boolean z10) {
            this.k = System.currentTimeMillis();
            double longitude = location.getLongitude();
            double latitude = location.getLatitude();
            double d10 = this.f17152l;
            if (d10 != 0.0d) {
                float[] fArr = new float[2];
                Location.distanceBetween(this.f17153m, d10, latitude, longitude, fArr);
                float f10 = fArr[0];
                if (f10 < 20.0f) {
                    this.f17156p++;
                } else {
                    this.f17156p = 0;
                }
                if (f10 < 5.0f) {
                    this.f17157q++;
                } else {
                    this.f17157q = 0;
                }
            }
            this.f17152l = longitude;
            this.f17153m = latitude;
            if (location.hasSpeed() && location.getSpeed() > 3.0f) {
                this.f17150h = System.currentTimeMillis();
            }
            if (location.getAccuracy() >= 50.0f || z10) {
                this.f17160t = 0;
            } else {
                this.f17160t++;
            }
            if (this.f17160t <= 10 || System.currentTimeMillis() - this.c <= 30000) {
                return;
            }
            n.this.d();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean a(double d10, double d11, double d12) {
            if (!n.this.af.c()) {
                return true;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j = this.f17148f;
            if (j != 0 && jCurrentTimeMillis - j > OkHttpUtils.DEFAULT_MILLISECONDS) {
                return true;
            }
            if (this.f17157q >= 5 && d12 < 15.0d && jCurrentTimeMillis - this.c > 20000) {
                float[] fArr = new float[2];
                Location.distanceBetween(this.f17155o, this.f17154n, d11, d10, fArr);
                if (fArr[0] > 30.0f) {
                    return true;
                }
            }
            return false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean a(BDLocation bDLocation, double d10, String str) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.f17151i = jCurrentTimeMillis;
            this.f17145b = d10;
            this.f17154n = bDLocation.getLongitude();
            this.f17155o = bDLocation.getLatitude();
            if (str.equals(TmpConstant.TMP_MODEL_TYPE_ALI_WIFI)) {
                this.c = jCurrentTimeMillis;
            }
            if (str.equals("gps")) {
                this.f17147e = jCurrentTimeMillis;
            }
            if (e()) {
                this.f17148f = jCurrentTimeMillis;
            }
            n nVar = n.this;
            nVar.f17105d = nVar.a(bDLocation.getLongitude(), bDLocation.getLatitude());
            if (n.this.f17105d || n.this.c == 1) {
                this.f17149g = jCurrentTimeMillis;
            }
            long j = this.f17159s;
            if (j != 0 && jCurrentTimeMillis - j > 30000 && jCurrentTimeMillis - this.j < OkHttpUtils.DEFAULT_MILLISECONDS && jCurrentTimeMillis - this.k < OkHttpUtils.DEFAULT_MILLISECONDS) {
                return false;
            }
            if (this.f17160t > 10 && jCurrentTimeMillis - this.c > 30000) {
                return false;
            }
            if (jCurrentTimeMillis - this.f17149g > OkHttpUtils.DEFAULT_MILLISECONDS && jCurrentTimeMillis - this.c > 30000) {
                return false;
            }
            long j2 = this.f17148f;
            return j2 == 0 || jCurrentTimeMillis - j2 <= 60000;
        }
    }

    public static class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static n f17162a = new n(null);
    }

    public class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f17163a = 10;
        private List<a> c = Collections.synchronizedList(new ArrayList());

        public class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public double f17165a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public double f17166b;
            public double c;

            public a(double d10, double d11, double d12) {
                this.f17165a = d10;
                this.f17166b = d11;
                this.c = d12;
            }
        }

        public g() {
        }

        public String toString() {
            if (this.c.size() == 0) {
                return "";
            }
            try {
                StringBuffer stringBuffer = new StringBuffer();
                double d10 = this.c.get(0).f17165a;
                double d11 = this.c.get(0).f17166b;
                stringBuffer.append(String.format("%.6f:%.6f:%.1f", Double.valueOf(d10), Double.valueOf(d11), Double.valueOf(this.c.get(0).c)));
                int size = this.c.size() > this.f17163a ? this.c.size() - this.f17163a : 0;
                while (true) {
                    size++;
                    if (size >= this.c.size()) {
                        return stringBuffer.toString();
                    }
                    stringBuffer.append(String.format(";%.0f:%.0f:%.1f", Double.valueOf((this.c.get(size).f17165a - d10) * 1000000.0d), Double.valueOf((this.c.get(size).f17166b - d11) * 1000000.0d), Double.valueOf(this.c.get(size).c)));
                }
            } catch (Exception e10) {
                e10.printStackTrace();
                return "";
            }
        }

        public void a(BDLocation bDLocation) {
            this.c.add(new a(bDLocation.getLongitude(), bDLocation.getLatitude(), n.this.af.f17145b));
        }
    }

    public class h extends Thread {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private volatile boolean f17169b = true;
        private long c = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f17170d = 0;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f17171e = 0;

        public h() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            n nVar;
            long j;
            while (this.f17169b) {
                if (n.this.c != 1 || n.this.f17105d) {
                    nVar = n.this;
                    j = 3000;
                } else {
                    nVar = n.this;
                    j = 5000;
                }
                nVar.f17108g = j;
                if (System.currentTimeMillis() - this.c > n.this.f17108g) {
                    com.baidu.location.d.m.a().j();
                    this.c = System.currentTimeMillis();
                    n.this.f17109h = false;
                }
                if (com.baidu.location.d.m.a().s()) {
                    this.f17171e = 0L;
                } else {
                    long j2 = this.f17171e + 1;
                    this.f17171e = j2;
                    if (j2 >= 10) {
                        this.f17169b = false;
                        n.this.d();
                        return;
                    }
                }
                if (n.this.f17111l && n.this.af != null && System.currentTimeMillis() - n.this.f17114o > 30000 && System.currentTimeMillis() - n.this.af.f17148f > 30000) {
                    n.a().d();
                }
                try {
                    Thread.sleep(1000L);
                } catch (InterruptedException unused) {
                    this.f17169b = false;
                    return;
                }
            }
        }
    }

    public class i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f17172a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public double f17173b;
        public double c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f17174d = 1;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public double f17175e;

        public i(int i3, double d10, double d11, double d12) {
            this.f17172a = i3;
            this.f17173b = d10;
            this.c = d11;
            this.f17175e = d12;
        }

        public String toString() {
            return this.c == this.f17175e ? String.format("%d:%.1f:%.2f", Integer.valueOf(this.f17174d), Double.valueOf(this.c), Double.valueOf(this.f17173b)) : String.format("%d:%.1f:%.2f:%.1f", Integer.valueOf(this.f17174d), Double.valueOf(this.c), Double.valueOf(this.f17173b), Double.valueOf(this.f17175e));
        }
    }

    public class j extends com.baidu.location.e.g {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f17178b = false;
        private boolean c = false;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f17179d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f17180e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private long f17181f = 0;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private a f17182r = null;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private long f17183s = 0;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private long f17184t = 0;

        public j() {
            this.k = new HashMap();
        }

        public void a() {
            boolean z10;
            if (this.f17178b) {
                this.c = true;
                return;
            }
            if (n.this.c != 1 || n.this.f17105d || System.currentTimeMillis() - this.f17181f >= 30000 || System.currentTimeMillis() - n.this.af.c <= 30000) {
                long jCurrentTimeMillis = System.currentTimeMillis() - this.f17183s;
                if (jCurrentTimeMillis >= 1000 || jCurrentTimeMillis <= 0) {
                    StringBuffer stringBuffer = new StringBuffer(1024);
                    String strI = com.baidu.location.d.b.a().f().i();
                    String strF = com.baidu.location.d.g.a().f();
                    stringBuffer.append(com.baidu.location.d.g.a().m());
                    n.this.f17082H = 0.5d;
                    if (n.this.f17091Q == null || n.this.f17091Q.d() == null || !n.this.f17091Q.f()) {
                        z10 = false;
                    } else {
                        stringBuffer.append("&bleand=");
                        stringBuffer.append(n.this.f17091Q.d());
                        stringBuffer.append("&bleand_et=");
                        stringBuffer.append(n.this.f17091Q.e());
                        z10 = true;
                    }
                    com.baidu.location.d.l lVarR = com.baidu.location.d.m.a().r();
                    String strA = n.this.a(lVarR);
                    if (strA == null) {
                        strA = lVarR.a(n.this.f17106e, true, false);
                    }
                    if (!z10) {
                        if (strA == null || strA.length() < 10) {
                            return;
                        }
                        String str = this.f17180e;
                        if (str != null && str.equals(strA)) {
                            return;
                        }
                    }
                    this.f17180e = strA;
                    this.f17178b = true;
                    stringBuffer.append(strI);
                    if (strF != null) {
                        stringBuffer.append(strF);
                    }
                    stringBuffer.append("&coor=gcj02&lt=1");
                    if (strA != null && !TmpConstant.GROUP_ROLE_UNKNOWN.equals(strA) && !"".equals(strA)) {
                        stringBuffer.append(strA);
                    }
                    String strD = v.a().d();
                    if (n.this.f17087M <= 2 && strD != null) {
                        stringBuffer.append("&idsl=".concat(strD));
                    }
                    int size = n.this.f17085K.size();
                    stringBuffer.append(n.this.a(size));
                    n.this.f17086L = size;
                    n.y(n.this);
                    stringBuffer.append("&drsi=" + n.this.f17087M);
                    stringBuffer.append("&drc=" + n.this.f17118s);
                    if (n.this.f17080F != 0.0d && n.this.f17081G != 0.0d) {
                        stringBuffer.append("&lst_idl=".concat(String.format(Locale.CHINA, "%.5f:%.5f", Double.valueOf(n.this.f17080F), Double.valueOf(n.this.f17081G))));
                    }
                    n.this.f17118s = 0;
                    stringBuffer.append("&idpfv=1");
                    stringBuffer.append("&iflxy=" + n.this.ag.toString());
                    n.this.ag.c.clear();
                    n.C(n.this);
                    if (n.this.f17090P != null) {
                        stringBuffer.append(n.this.f17090P);
                        n.this.f17090P = null;
                    }
                    String strD2 = com.baidu.location.b.b.a().d();
                    if (strD2 != null) {
                        stringBuffer.append(strD2);
                    }
                    stringBuffer.append(com.baidu.location.e.b.a().a(true));
                    stringBuffer.append(com.baidu.location.b.c.a().c());
                    stringBuffer.append(com.baidu.location.e.o.e(com.baidu.location.f.getServiceContext()));
                    int iC = com.baidu.location.e.o.c(com.baidu.location.f.getServiceContext());
                    if (iC >= 0) {
                        stringBuffer.append("&lmd=");
                        stringBuffer.append(iC);
                    }
                    this.f17179d = stringBuffer.toString();
                    ExecutorService executorServiceB = com.baidu.location.b.x.a().b();
                    if (executorServiceB != null) {
                        a(executorServiceB, com.baidu.location.e.d.c);
                    } else {
                        e(com.baidu.location.e.d.c);
                    }
                    this.f17181f = System.currentTimeMillis();
                }
            }
        }

        @Override // com.baidu.location.e.g
        public void b() {
            if (n.this.f17121v == null || n.this.w == null || !n.this.f17121v.equals(n.this.w.a())) {
                this.f17179d = "&nd_idf=1&indoor_polygon=1" + this.f17179d;
            }
            this.f16843i = 1;
            if (com.baidu.location.b.n.a().b()) {
                this.f17179d = d1.p(this.f17179d, "&enc=2", new StringBuilder());
            }
            String strEncodeTp4 = Jni.encodeTp4(this.f17179d);
            this.f17179d = null;
            this.k.put("bloc", strEncodeTp4);
            this.f17183s = System.currentTimeMillis();
        }

        public synchronized void c() {
            if (this.f17178b) {
                return;
            }
            if (this.c) {
                this.c = false;
                a();
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:4:0x0005, code lost:
        
            r8 = r7.j;
         */
        @Override // com.baidu.location.e.g
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void a(boolean r8) {
            /*
                Method dump skipped, instruction units count: 322
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.baidu.location.indoor.n.j.a(boolean):void");
        }
    }

    private n() {
        this.c = 0;
        this.f17105d = false;
        this.f17106e = 32;
        this.f17108g = 3000L;
        this.f17109h = true;
        this.f17100a = null;
        this.f17110i = null;
        this.j = null;
        this.k = 0L;
        this.f17111l = false;
        this.f17112m = false;
        this.f17113n = 0L;
        this.f17114o = 0L;
        this.f17115p = 0;
        this.f17116q = null;
        this.f17118s = 0;
        this.f17119t = 0;
        this.f17120u = null;
        this.f17121v = null;
        this.w = null;
        this.x = null;
        this.f17122y = null;
        this.f17123z = null;
        this.f17075A = 0;
        this.f17076B = 5;
        this.f17077C = null;
        this.f17078D = 20;
        this.f17079E = null;
        this.f17080F = 0.0d;
        this.f17081G = 0.0d;
        this.f17082H = 0.4d;
        this.f17083I = false;
        this.f17084J = true;
        this.f17085K = Collections.synchronizedList(new ArrayList());
        this.f17086L = -1;
        this.f17087M = 0;
        this.f17088N = 0;
        this.f17090P = null;
        this.f17091Q = null;
        this.f17092R = false;
        this.f17093S = false;
        this.f17104b = new SimpleDateFormat(com.quick.qt.analytics.autotrack.r.c);
        this.V = 2;
        this.f17096W = null;
        this.f17097X = false;
        this.f17098Y = false;
        this.f17099Z = false;
        this.aa = false;
        this.f17101ab = false;
        this.ac = null;
        this.f17102ad = false;
        this.f17103ae = null;
        this.af = null;
        this.ag = null;
        this.ah = null;
        this.f17107f = false;
        this.f17100a = new d();
        try {
            com.baidu.location.indoor.mapversion.b.a.a(com.baidu.location.f.getServiceContext());
        } catch (Exception unused) {
        }
        try {
            com.baidu.location.indoor.mapversion.b.c.a(com.baidu.location.f.getServiceContext());
        } catch (Exception unused2) {
        }
        y yVar = new y();
        this.f17094T = yVar;
        yVar.a(1000L);
        this.f17095U = new o(this);
        this.f17117r = new p(this);
        this.j = new j();
        this.f17077C = new k<>(this.f17076B);
        this.f17079E = new k<>(this.f17078D);
        this.f17089O = new com.baidu.location.indoor.a(com.baidu.location.f.getServiceContext());
        this.f17103ae = new c();
        this.af = new e();
        this.ag = new g();
        this.ah = new b();
    }

    public static /* synthetic */ int C(n nVar) {
        int i3 = nVar.f17088N;
        nVar.f17088N = i3 + 1;
        return i3;
    }

    public static /* synthetic */ int f(n nVar) {
        int i3 = nVar.f17118s;
        nVar.f17118s = i3 + 1;
        return i3;
    }

    private void j() {
        this.f17077C.clear();
        this.f17079E.clear();
        this.f17113n = 0L;
        this.f17115p = 0;
        this.f17075A = 0;
        this.f17119t = 0;
        this.f17120u = null;
        this.f17121v = null;
        this.x = null;
        this.f17122y = null;
        this.f17123z = null;
        this.f17084J = true;
        this.f17082H = 0.4d;
        this.f17092R = false;
        this.f17093S = false;
        this.f17080F = 0.0d;
        this.f17081G = 0.0d;
        this.f17083I = false;
        this.f17087M = 0;
        this.f17118s = 0;
        this.f17116q = null;
        this.f17114o = 0L;
        this.af.a();
        com.baidu.location.indoor.mapversion.a.a.c();
        if (this.f17099Z) {
            com.baidu.location.indoor.mapversion.b.a.a().b();
        }
        this.aa = false;
        this.f17099Z = false;
        com.baidu.location.b.u.a().b(false);
        l lVar = this.f17091Q;
        if (lVar != null) {
            lVar.b();
        }
    }

    private String l() {
        String str;
        k<String> kVar;
        b bVar = this.ah;
        if (bVar.f17125b == 1 && bVar.f17124a != null) {
            return bVar.b();
        }
        HashMap map = new HashMap();
        int size = this.f17077C.size();
        String str2 = "";
        for (int i3 = 0; i3 < size; i3++) {
            try {
                String str3 = this.f17077C.get(i3);
                str2 = str2 + str3 + "|";
                map.put(str3, map.containsKey(str3) ? Integer.valueOf(((Integer) map.get(str3)).intValue() + 1) : 1);
            } catch (Exception unused) {
                return this.f17120u;
            }
        }
        String str4 = null;
        int iIntValue = -1;
        for (String str5 : map.keySet()) {
            if (((Integer) map.get(str5)).intValue() > iIntValue) {
                iIntValue = ((Integer) map.get(str5)).intValue();
                str4 = str5;
            }
        }
        return (str4 == null || (str = this.f17120u) == null || str4.equals(str) || (kVar = this.f17077C) == null || kVar.size() != this.f17076B || (this.f17077C.get(size + (-3)).equals(str4) && this.f17077C.get(size + (-2)).equals(str4) && this.f17077C.get(size - 1).equals(str4))) ? str4 : this.f17120u;
    }

    public static /* synthetic */ int u(n nVar) {
        int i3 = nVar.f17115p;
        nVar.f17115p = i3 + 1;
        return i3;
    }

    public static /* synthetic */ int y(n nVar) {
        int i3 = nVar.f17087M;
        nVar.f17087M = i3 + 1;
        return i3;
    }

    public String g() {
        return this.f17120u;
    }

    public String h() {
        return this.f17121v;
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        if (sensorEvent.sensor.getType() != 6) {
            return;
        }
        float[] fArr = (float[]) sensorEvent.values.clone();
        if (i()) {
            try {
                this.f17100a.post(new r(this, fArr));
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    public /* synthetic */ n(o oVar) {
        this();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k() {
        if (this.f17111l) {
            this.f17109h = true;
            this.af.d();
            this.j.a();
            this.k = System.currentTimeMillis();
        }
    }

    private void m() {
        for (int i3 = this.f17086L; i3 >= 0 && this.f17085K.size() > 0; i3--) {
            this.f17085K.remove(0);
        }
        this.f17086L = -1;
    }

    public boolean e() {
        return this.f17111l;
    }

    public boolean f() {
        return this.f17111l && this.af.e();
    }

    public boolean i() {
        return this.f17101ab;
    }

    public synchronized void c() {
        try {
            if (this.f17111l) {
                return;
            }
            com.baidu.location.indoor.mapversion.a.a.b();
            this.f17113n = System.currentTimeMillis();
            this.f17114o = System.currentTimeMillis();
            v.a().a(this.f17117r);
            h hVar = new h();
            this.f17110i = hVar;
            hVar.start();
            this.f17112m = false;
            this.f17111l = true;
            if (this.f17091Q == null) {
                this.f17091Q = new l(com.baidu.location.f.getServiceContext());
            }
            this.f17087M = 0;
            this.f17118s = 0;
            com.baidu.location.b.u.a().b(true);
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void d() {
        try {
            if (this.f17111l) {
                this.f17111l = false;
                v.a().b(this.f17117r);
                y yVar = this.f17094T;
                if (yVar != null && yVar.c()) {
                    this.f17094T.a();
                }
                com.baidu.location.indoor.a aVar = this.f17089O;
                if (aVar != null) {
                    aVar.c();
                }
                l lVar = this.f17091Q;
                if (lVar != null) {
                    lVar.c();
                }
                h hVar = this.f17110i;
                if (hVar != null) {
                    hVar.f17169b = false;
                    this.f17110i.interrupt();
                    this.f17110i = null;
                }
                j();
                this.f17112m = false;
                com.baidu.location.b.b.a().c();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public static n a() {
        return f.f17162a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String a(int i3) {
        if (this.f17085K.size() == 0) {
            return "&dr=0:0";
        }
        try {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("&dr=");
            this.f17085K.get(0).f17174d = 1;
            sb2.append(this.f17085K.get(0).toString());
            int i10 = this.f17085K.get(0).f17172a;
            for (int i11 = 1; i11 < this.f17085K.size() && i11 <= i3; i11++) {
                this.f17085K.get(i11).f17174d = this.f17085K.get(i11).f17172a - i10;
                sb2.append(";");
                sb2.append(this.f17085K.get(i11).toString());
                i10 = this.f17085K.get(i11).f17172a;
            }
            return sb2.toString();
        } catch (Exception e10) {
            e10.printStackTrace();
            return "&dr=0:0";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String a(com.baidu.location.d.l lVar) {
        int iA = lVar.a();
        int i3 = this.f17106e;
        if (iA <= i3) {
            String strA = lVar.a(i3, true, true);
            return (strA == null || TmpConstant.GROUP_ROLE_UNKNOWN.equals(strA)) ? "&aprk=0" : androidx.compose.foundation.text.o.m(strA, "&aprk=0");
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i10 = 0; i10 < iA; i10++) {
            String lowerCase = lVar.f16709a.get(i10).BSSID.replaceAll(":", "").toLowerCase();
            com.baidu.location.indoor.a aVar = this.f17089O;
            if (aVar == null || !aVar.b(lowerCase)) {
                arrayList2.add(lVar.f16709a.get(i10));
            } else {
                arrayList.add(lVar.f16709a.get(i10));
            }
        }
        String str = arrayList.size() > 0 ? "&aprk=3" : "";
        if ("".equals(str)) {
            com.baidu.location.indoor.a aVar2 = this.f17089O;
            str = (aVar2 == null || !aVar2.a()) ? "&aprk=1" : "&aprk=2";
        }
        arrayList.addAll(arrayList2);
        lVar.f16709a = arrayList;
        return androidx.compose.foundation.text.o.m(lVar.a(this.f17106e, true, true), str);
    }

    public synchronized void b() {
        if (this.f17111l) {
            this.f17077C.clear();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Message message) throws Throwable {
        boolean z10;
        t tVar;
        if (this.f17111l) {
            this.f17112m = false;
            BDLocation bDLocation = (BDLocation) message.obj;
            if (bDLocation.getLocType() == 161) {
                m();
                if (bDLocation.getIndoorSurpportPolygon() != null && bDLocation.getIndoorLocationSurpportBuidlingID() != null && ((tVar = this.w) == null || !tVar.a().equals(bDLocation.getBuildingID()))) {
                    String[] strArrSplit = bDLocation.getIndoorSurpportPolygon().split("\\|");
                    Location[] locationArr = new Location[strArrSplit.length];
                    for (int i3 = 0; i3 < strArrSplit.length; i3++) {
                        String[] strArrSplit2 = strArrSplit[i3].split(",");
                        Location location = new Location("gps");
                        location.setLatitude(Double.valueOf(strArrSplit2[1]).doubleValue());
                        location.setLongitude(Double.valueOf(strArrSplit2[0]).doubleValue());
                        locationArr[i3] = location;
                    }
                    this.w = new t(bDLocation.getIndoorLocationSurpportBuidlingID(), locationArr);
                }
                if (i() && bDLocation.getLocType() == 161) {
                    if ("ble".equals(bDLocation.getNetworkLocationType())) {
                        m.a(bDLocation.getLongitude(), bDLocation.getLatitude(), bDLocation.getFloor(), bDLocation.getInOutStatus(), System.currentTimeMillis(), com.baidu.location.indoor.f.a().d());
                        this.f17093S = true;
                    } else {
                        m.a(0.0d, 0.0d, bDLocation.getFloor(), bDLocation.getInOutStatus(), System.currentTimeMillis(), com.baidu.location.indoor.f.a().d());
                        this.f17093S = false;
                    }
                }
                this.f17115p = 0;
                if (bDLocation.getBuildingID() != null) {
                    this.f17112m = true;
                    bDLocation.setIndoorLocMode(true);
                    if (bDLocation.getRetFields("tp") == null || !bDLocation.getRetFields("tp").equalsIgnoreCase("ble")) {
                        this.f17092R = false;
                    } else {
                        bDLocation.setRadius(8.0f);
                        bDLocation.setNetworkLocationType("ble");
                        this.f17092R = true;
                    }
                    this.f17121v = bDLocation.getBuildingID();
                    this.x = bDLocation.getBuildingName();
                    this.f17123z = bDLocation.getNetworkLocationType();
                    this.f17075A = bDLocation.isParkAvailable();
                    this.ah.a(bDLocation);
                    String floor = bDLocation.getFloor();
                    String strL = l();
                    if (floor != null && strL != null && !floor.equals(strL)) {
                        return;
                    }
                    if (this.f17120u == null) {
                        this.f17120u = bDLocation.getFloor();
                    }
                    com.baidu.location.indoor.mapversion.b.a.a().a(bDLocation.getLongitude(), bDLocation.getLatitude());
                    a(bDLocation.getBuildingName(), bDLocation.getFloor());
                    if (floor != null && strL != null && !floor.equals(strL)) {
                        return;
                    }
                    if (!floor.equalsIgnoreCase(this.f17120u) && this.f17099Z) {
                        this.af.a();
                        com.baidu.location.indoor.mapversion.a.a.c();
                        this.aa = com.baidu.location.indoor.mapversion.a.a.a(bDLocation.getFloor());
                    }
                    this.f17120u = bDLocation.getFloor();
                    double dC = v.a().c();
                    if (dC >= 0.0d && bDLocation.getDirection() <= CropImageView.DEFAULT_ASPECT_RATIO) {
                        bDLocation.setDirection((float) dC);
                    }
                    double[] dArrA = com.baidu.location.indoor.mapversion.a.a.a(this.f17093S, bDLocation);
                    if (dArrA != null) {
                        double d10 = dArrA[0];
                        if (d10 != -1.0d && d10 == 0.0d) {
                            bDLocation.setLongitude(dArrA[1]);
                            bDLocation.setLatitude(dArrA[2]);
                            bDLocation.setFusionLocInfo(TmpConstant.KEY_IOT_PERFORMANCE_EVENT_RES, dArrA);
                            bDLocation.setRadius((float) dArrA[5]);
                            bDLocation.setDirection((float) dArrA[6]);
                            bDLocation.setSpeed((float) dArrA[8]);
                            if (!this.af.a(bDLocation, dArrA[5], TmpConstant.TMP_MODEL_TYPE_ALI_WIFI)) {
                                d();
                                return;
                            }
                        }
                    }
                } else if (i() && (z10 = this.f17093S)) {
                    double[] dArrA2 = com.baidu.location.indoor.mapversion.a.a.a(z10, bDLocation);
                    if (dArrA2 != null) {
                        double d11 = dArrA2[0];
                        if (d11 != -1.0d && d11 == 0.0d) {
                            bDLocation.setLongitude(dArrA2[1]);
                            bDLocation.setLatitude(dArrA2[2]);
                            bDLocation.setFusionLocInfo(TmpConstant.KEY_IOT_PERFORMANCE_EVENT_RES, dArrA2);
                            bDLocation.setRadius((float) dArrA2[5]);
                            bDLocation.setDirection((float) dArrA2[6]);
                            bDLocation.setSpeed((float) dArrA2[8]);
                            if (!this.af.a(bDLocation, dArrA2[5], TmpConstant.TMP_MODEL_TYPE_ALI_WIFI)) {
                                d();
                                return;
                            }
                        }
                    }
                }
                this.f17081G = bDLocation.getLatitude();
                this.f17080F = bDLocation.getLongitude();
            } else if (bDLocation.getLocType() == 63) {
                int i10 = this.f17115p + 1;
                this.f17115p = i10;
                if (i10 <= 10) {
                    return;
                } else {
                    d();
                }
            } else {
                this.f17115p = 0;
            }
            if (this.f17112m) {
                if (bDLocation.getTime() == null) {
                    bDLocation.setTime(this.f17104b.format(new Date()));
                }
                BDLocation bDLocation2 = new BDLocation(bDLocation);
                bDLocation2.setNetworkLocationType(bDLocation2.getNetworkLocationType() + "2");
                y yVar = this.f17094T;
                if (yVar == null || !yVar.c()) {
                    a(bDLocation2, 21);
                } else {
                    this.f17094T.a(bDLocation2);
                }
            }
            this.j.c();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(BDLocation bDLocation) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(BDLocation bDLocation, int i3) {
        String strB;
        Location locationH;
        if (bDLocation == null) {
            return;
        }
        if (i()) {
            int iA = m.a(2);
            if (iA == 1 || iA == 2) {
                String str = m.b(2).split("_")[0];
                if (str != null && !"".equals(str)) {
                    bDLocation.setFloor(str.toUpperCase());
                }
                com.baidu.location.indoor.c cVarB = com.baidu.location.indoor.d.a().b();
                if (cVarB != null && cVarB.c() == 1) {
                    strB = m.b();
                    if (!"".equals(strB) && !"unknow".equals(strB)) {
                        bDLocation.setBuildingID(strB);
                    }
                }
            } else if (iA == 0) {
                strB = null;
                bDLocation.setFloor(null);
                bDLocation.setBuildingID(strB);
            }
            if (iA == 2 && com.baidu.location.d.g.a().k() && (locationH = com.baidu.location.d.g.a().h()) != null) {
                double[] dArrCoorEncrypt = Jni.coorEncrypt(locationH.getLongitude(), locationH.getLatitude(), BDLocation.BDLOCATION_WGS84_TO_GCJ02);
                bDLocation.setLongitude(dArrCoorEncrypt[0]);
                bDLocation.setLatitude(dArrCoorEncrypt[1]);
            }
        }
        if (bDLocation.getNetworkLocationType().startsWith("vps")) {
            if (bDLocation.getLongitude() == -1.0d && bDLocation.getLatitude() == -1.0d) {
                bDLocation.setUserIndoorState(-1);
            } else {
                bDLocation.setUserIndoorState(1);
            }
            bDLocation.setIndoorNetworkState(this.V);
            com.baidu.location.b.b.a().a(bDLocation);
            return;
        }
        if (this.f17096W != null) {
            if (bDLocation.getAddrStr() == null && this.f17096W.getAddrStr() != null) {
                bDLocation.setAddr(this.f17096W.getAddress());
                bDLocation.setAddrStr(this.f17096W.getAddrStr());
            }
            if (bDLocation.getPoiList() == null && this.f17096W.getPoiList() != null) {
                bDLocation.setPoiList(this.f17096W.getPoiList());
            }
            if (bDLocation.getPoiRegion() == null && this.f17096W.getPoiRegion() != null) {
                bDLocation.setPoiRegion(new PoiRegion(this.f17096W.getPoiRegion()));
            }
            if (bDLocation.getLocationDescribe() == null && this.f17096W.getLocationDescribe() != null) {
                bDLocation.setLocationDescribe(this.f17096W.getLocationDescribe());
            }
            bDLocation.setNrlData(this.f17096W.getNrlResult());
            bDLocation.setIsInIndoorPark(this.f17096W.isInIndoorPark());
        }
        bDLocation.setTime(new SimpleDateFormat(com.quick.qt.analytics.autotrack.r.c, Locale.US).format(new Date(System.currentTimeMillis())));
        if (bDLocation.getNetworkLocationType().contains("2")) {
            String networkLocationType = bDLocation.getNetworkLocationType();
            bDLocation.setNetworkLocationType(networkLocationType.substring(0, networkLocationType.length() - 1));
            bDLocation.setUserIndoorState(1);
            bDLocation.setIndoorNetworkState(this.V);
            com.baidu.location.b.b.a().a(bDLocation);
            BDLocation bDLocation2 = new BDLocation(bDLocation);
            bDLocation2.setRadius(this.f17092R ? 8.0f : 15.0f);
            Message messageObtainMessage = this.f17100a.obtainMessage(801);
            messageObtainMessage.obj = bDLocation2;
            messageObtainMessage.sendToTarget();
        }
    }

    private void a(String str, String str2) {
        String str3 = this.x;
        if (str3 != null && str3.equals(str) && this.f17099Z) {
            return;
        }
        com.baidu.location.indoor.mapversion.b.a aVarA = com.baidu.location.indoor.mapversion.b.a.a();
        aVarA.a("gcj02");
        aVarA.a(str, new q(this, str, str2));
    }

    public boolean a(double d10, double d11) {
        Map<String, com.baidu.location.indoor.mapversion.b.c.b> mapD;
        if (!com.baidu.location.indoor.mapversion.b.c.a().c() || !com.baidu.location.indoor.mapversion.b.c.a().b() || (mapD = com.baidu.location.indoor.mapversion.b.c.a().d()) == null) {
            return false;
        }
        String str = null;
        try {
            Iterator<String> it = mapD.keySet().iterator();
            while (it.hasNext()) {
                com.baidu.location.indoor.mapversion.b.c.b bVar = mapD.get(it.next());
                if (d10 > bVar.f17072e && d10 < bVar.c && d11 > bVar.f17073f && d11 < bVar.f17071d) {
                    str = bVar.f17069a;
                    break;
                }
            }
        } catch (ConcurrentModificationException | Exception e10) {
            e10.printStackTrace();
        }
        return str != null;
    }

    public boolean a(Location location, ArrayList<ArrayList<Float>> arrayList) {
        int size = arrayList.size();
        if (i()) {
            double[] dArrCoorEncrypt = Jni.coorEncrypt(location.getLongitude(), location.getLatitude(), BDLocation.BDLOCATION_WGS84_TO_GCJ02);
            m.a(dArrCoorEncrypt[0], dArrCoorEncrypt[1], location.getAccuracy(), location.getSpeed(), location.getBearing(), location.getAltitude(), size, System.currentTimeMillis());
        }
        if (size == 0 || !com.baidu.location.d.g.a().k() || (!this.f17111l && location.getSpeed() > 3.0f)) {
            return false;
        }
        double[] dArrCoorEncrypt2 = Jni.coorEncrypt(location.getLongitude(), location.getLatitude(), BDLocation.BDLOCATION_WGS84_TO_GCJ02);
        double d10 = dArrCoorEncrypt2[0];
        double d11 = dArrCoorEncrypt2[1];
        double accuracy = location.getAccuracy();
        location.getBearing();
        double altitude = location.getAltitude();
        location.getSpeed();
        boolean z10 = a(d10, d11) || this.c == 1;
        if (!this.f17111l && !z10) {
            return false;
        }
        try {
            this.af.a(location, z10);
            if (this.af.b()) {
                c();
                return true;
            }
            if (!e()) {
                return false;
            }
            if (this.af.a(d10, d11, accuracy)) {
                com.baidu.location.indoor.mapversion.a.a.c();
            }
            this.f17103ae.a(accuracy, d10, d11, altitude);
            return false;
        } catch (Exception unused) {
        }
    }

    public boolean a(Bundle bundle) {
        if (bundle == null) {
            return false;
        }
        this.c = bundle.getInt(RtspHeaders.Values.MODE);
        return true;
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i3) {
    }
}
