package com.baidu.location.b;

import android.content.Intent;
import android.location.Location;
import android.os.Build;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.Message;
import android.os.Messenger;
import android.text.TextUtils;
import com.aliyun.alink.linksdk.alcs.coap.resources.LinkFormat;
import com.baidu.location.Address;
import com.baidu.location.BDLocation;
import com.baidu.location.Jni;
import com.baidu.location.LocationClientOption;
import com.baidu.location.Poi;
import com.baidu.location.PoiRegion;
import com.startburst.sdk.req.WsAsrReq;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class b {
    public static long c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static int f16161d = -1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f16162a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    boolean f16163b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f16164e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ArrayList<a> f16165f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f16166g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private BDLocation f16167h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private BDLocation f16168i;
    private Object j;
    private BDLocation k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f16169l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f16170m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private c f16171n;

    public class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f16172a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Messenger f16173b;
        public LocationClientOption c = new LocationClientOption();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f16174d = 0;

        public a(Message message) {
            this.f16172a = null;
            this.f16173b = null;
            this.f16173b = message.replyTo;
            this.f16172a = message.getData().getString("packName");
            this.c.prodName = message.getData().getString("prodName");
            com.baidu.location.e.b.a().a(this.c.prodName, this.f16172a);
            this.c.coorType = message.getData().getString("coorType");
            this.c.addrType = message.getData().getString("addrType");
            this.c.enableSimulateGps = message.getData().getBoolean("enableSimulateGps", false);
            com.baidu.location.e.o.f16899l = com.baidu.location.e.o.f16899l || this.c.enableSimulateGps;
            if (!com.baidu.location.e.o.f16894e.equals("all")) {
                com.baidu.location.e.o.f16894e = this.c.addrType;
            }
            this.c.openGps = message.getData().getBoolean("openGPS");
            this.c.scanSpan = message.getData().getInt("scanSpan");
            this.c.timeOut = message.getData().getInt("timeOut");
            this.c.priority = message.getData().getInt("priority");
            this.c.location_change_notify = message.getData().getBoolean("location_change_notify");
            this.c.mIsNeedDeviceDirect = message.getData().getBoolean("needDirect", false);
            this.c.isNeedAltitude = message.getData().getBoolean("isneedaltitude", false);
            this.c.isNeedNewVersionRgc = message.getData().getBoolean("isneednewrgc", false);
            com.baidu.location.e.o.f16897h = com.baidu.location.e.o.f16897h || this.c.isNeedNewVersionRgc;
            com.baidu.location.e.o.f16896g = com.baidu.location.e.o.f16896g || message.getData().getBoolean("isneedaptag", false);
            com.baidu.location.e.o.f16898i = com.baidu.location.e.o.f16898i || message.getData().getBoolean("isneedaptagd", false);
            com.baidu.location.e.o.f16880R = message.getData().getFloat("autoNotifyLocSensitivity", 0.5f);
            int i3 = message.getData().getInt("wfnum", com.baidu.location.e.o.ay);
            float f10 = message.getData().getFloat("wfsm", com.baidu.location.e.o.az);
            int i10 = message.getData().getInt("gnmcon", com.baidu.location.e.o.aB);
            double d10 = message.getData().getDouble("gnmcrm", com.baidu.location.e.o.aA);
            int i11 = message.getData().getInt("iupl", 1);
            com.baidu.location.e.o.aK = message.getData().getInt(LinkFormat.CONTENT_TYPE, 10);
            com.baidu.location.e.o.aL = message.getData().getInt("suci", 3);
            com.baidu.location.e.o.aN = message.getData().getDoubleArray("cgs");
            com.baidu.location.e.o.aO = message.getData().getInt("ums", 1);
            com.baidu.location.e.o.aM = message.getData().getInt("smn", 40);
            if (i11 <= 0) {
                com.baidu.location.e.o.aJ = 0;
            } else if (com.baidu.location.e.o.aJ == -1) {
                com.baidu.location.e.o.aJ = 1;
            }
            if (message.getData().getInt("opetco", 1) == 0) {
                com.baidu.location.e.o.aP = 0;
            }
            if (message.getData().getInt("lpcs", com.baidu.location.e.o.aQ) == 0) {
                com.baidu.location.e.o.aQ = 0;
            }
            if (i10 == 1) {
                com.baidu.location.e.o.aB = 1;
            }
            if (d10 > com.baidu.location.e.o.aA) {
                com.baidu.location.e.o.aA = d10;
            }
            com.baidu.location.e.o.ax = com.baidu.location.e.o.ax || message.getData().getBoolean("ischeckper", false);
            boolean z10 = message.getData().getBoolean("isEnableBeidouMode", false);
            if (Build.VERSION.SDK_INT >= 28) {
                com.baidu.location.e.o.aR = com.baidu.location.e.o.aR || z10;
            }
            if (i3 > com.baidu.location.e.o.ay) {
                com.baidu.location.e.o.ay = i3;
            }
            if (f10 > com.baidu.location.e.o.az) {
                com.baidu.location.e.o.az = f10;
            }
            int i12 = message.getData().getInt("wifitimeout", Integer.MAX_VALUE);
            if (i12 < com.baidu.location.e.o.af) {
                com.baidu.location.e.o.af = i12;
            }
            int i13 = message.getData().getInt("autoNotifyMaxInterval", 0);
            if (i13 >= com.baidu.location.e.o.f16884W) {
                com.baidu.location.e.o.f16884W = i13;
            }
            int i14 = message.getData().getInt("autoNotifyMinDistance", 0);
            if (i14 >= com.baidu.location.e.o.f16886Y) {
                com.baidu.location.e.o.f16886Y = i14;
            }
            int i15 = message.getData().getInt("autoNotifyMinTimeInterval", 0);
            if (i15 >= com.baidu.location.e.o.f16885X) {
                com.baidu.location.e.o.f16885X = i15;
            }
            LocationClientOption locationClientOption = this.c;
            if (locationClientOption.mIsNeedDeviceDirect || locationClientOption.isNeedAltitude) {
                u.a().a(this.c.mIsNeedDeviceDirect);
                u.a().b();
            }
            b.this.f16163b = b.this.f16163b || this.c.isNeedAltitude;
            if (message.getData().getInt("hpdts", com.baidu.location.e.o.aC) == 1) {
                com.baidu.location.e.o.aC = 1;
            } else {
                com.baidu.location.e.o.aC = 0;
            }
            if (message.getData().getInt("oldts", com.baidu.location.e.o.aD) == 1) {
                com.baidu.location.e.o.aD = 1;
            } else {
                com.baidu.location.e.o.aD = 0;
            }
            int i16 = message.getData().getInt("onic", com.baidu.location.e.o.aE);
            if (i16 == 0) {
                com.baidu.location.e.o.aE = i16;
            }
            int i17 = message.getData().getInt("nlcs", com.baidu.location.e.o.aF);
            if (i17 == 1) {
                com.baidu.location.e.o.aF = i17;
            }
            com.baidu.location.e.o.aG = message.getData().getFloat("ncsr", com.baidu.location.e.o.aG);
            com.baidu.location.e.o.aH = message.getData().getFloat("cscr", com.baidu.location.e.o.aH);
        }

        private double a(boolean z10, BDLocation bDLocation, BDLocation bDLocation2) {
            double d10;
            double latitude;
            double longitude;
            double latitude2;
            double longitude2;
            double dA;
            double[] dArrCoorEncrypt;
            double[] dArrCoorEncrypt2;
            if (z10) {
                if (!TextUtils.equals(bDLocation2.getCoorType(), bDLocation.getCoorType())) {
                    if (TextUtils.equals("wgs84", bDLocation.getCoorType())) {
                        dArrCoorEncrypt = new double[]{bDLocation.getLongitude(), bDLocation.getLatitude()};
                    } else {
                        if (TextUtils.equals("bd09", bDLocation.getCoorType())) {
                            dArrCoorEncrypt2 = Jni.coorEncrypt(bDLocation.getLongitude(), bDLocation.getLatitude(), BDLocation.BDLOCATION_BD09_TO_GCJ02);
                        } else {
                            dArrCoorEncrypt2 = TextUtils.equals("bd09ll", bDLocation.getCoorType()) ? Jni.coorEncrypt(bDLocation.getLongitude(), bDLocation.getLatitude(), BDLocation.BDLOCATION_BD09LL_TO_GCJ02) : new double[]{bDLocation.getLongitude(), bDLocation.getLatitude()};
                        }
                        dArrCoorEncrypt = Jni.coorEncrypt(dArrCoorEncrypt2[0], dArrCoorEncrypt2[1], "gcj2wgs");
                    }
                    bDLocation.setLatitude(dArrCoorEncrypt[1]);
                    d10 = dArrCoorEncrypt[0];
                    bDLocation.setLongitude(d10);
                    bDLocation.setTime(com.baidu.location.e.o.a());
                    bDLocation.setCoorType("wgs84");
                } else if (TextUtils.equals("bd09", bDLocation2.getCoorType())) {
                    double[] dArrCoorEncrypt3 = Jni.coorEncrypt(bDLocation2.getLongitude(), bDLocation2.getLatitude(), BDLocation.BDLOCATION_BD09_TO_GCJ02);
                    double[] dArrCoorEncrypt4 = Jni.coorEncrypt(bDLocation.getLongitude(), bDLocation.getLatitude(), BDLocation.BDLOCATION_BD09_TO_GCJ02);
                    latitude = dArrCoorEncrypt3[1];
                    longitude = dArrCoorEncrypt3[0];
                    latitude2 = dArrCoorEncrypt4[1];
                    longitude2 = dArrCoorEncrypt4[0];
                    dA = com.baidu.location.e.o.a(latitude, longitude, latitude2, longitude2);
                }
                dA = com.baidu.location.e.o.a(bDLocation2.getLatitude(), bDLocation2.getLongitude(), bDLocation.getLatitude(), bDLocation.getLongitude());
            } else if (TextUtils.equals(bDLocation2.getCoorType(), bDLocation.getCoorType())) {
                latitude = bDLocation2.getLatitude();
                longitude = bDLocation2.getLongitude();
                latitude2 = bDLocation.getLatitude();
                longitude2 = bDLocation.getLongitude();
                dA = com.baidu.location.e.o.a(latitude, longitude, latitude2, longitude2);
            } else {
                double[] dArrCoorEncrypt5 = Jni.coorEncrypt(bDLocation.getLongitude(), bDLocation.getLatitude(), "gcj2wgs");
                bDLocation.setLatitude(dArrCoorEncrypt5[1]);
                d10 = dArrCoorEncrypt5[0];
                bDLocation.setLongitude(d10);
                bDLocation.setTime(com.baidu.location.e.o.a());
                bDLocation.setCoorType("wgs84");
                dA = com.baidu.location.e.o.a(bDLocation2.getLatitude(), bDLocation2.getLongitude(), bDLocation.getLatitude(), bDLocation.getLongitude());
            }
            bDLocation2.setDisToRealLocation(dA);
            if (bDLocation != null) {
                bDLocation2.setReallLocation(bDLocation);
            }
            return dA;
        }

        private BDLocation c() {
            BDLocation bDLocationI = com.baidu.location.d.g.a().i();
            if (bDLocationI == null) {
                return null;
            }
            double[] dArrCoorEncrypt = Jni.coorEncrypt(bDLocationI.getLongitude(), bDLocationI.getLatitude(), BDLocation.BDLOCATION_WGS84_TO_GCJ02);
            double[] dArrCoorEncrypt2 = Jni.coorEncrypt(dArrCoorEncrypt[0], dArrCoorEncrypt[1], this.c.coorType);
            BDLocation bDLocation = new BDLocation();
            bDLocation.setLongitude(dArrCoorEncrypt2[0]);
            bDLocation.setLatitude(dArrCoorEncrypt2[1]);
            bDLocation.setTime(com.baidu.location.e.o.a());
            bDLocation.setLocType(61);
            bDLocation.setCoorType(this.c.coorType);
            return bDLocation;
        }

        private BDLocation d() {
            BDLocation bDLocationI = com.baidu.location.d.g.a().i();
            if (bDLocationI == null) {
                return null;
            }
            double[] dArrCoorEncrypt = Jni.coorEncrypt(bDLocationI.getLongitude(), bDLocationI.getLatitude(), BDLocation.BDLOCATION_WGS84_TO_GCJ02);
            BDLocation bDLocation = new BDLocation();
            bDLocation.setLongitude(dArrCoorEncrypt[0]);
            bDLocation.setLatitude(dArrCoorEncrypt[1]);
            bDLocation.setTime(com.baidu.location.e.o.a());
            bDLocation.setLocType(61);
            bDLocation.setCoorType("gcj02");
            return bDLocation;
        }

        public void b() {
            if (this.c.location_change_notify) {
                a(com.baidu.location.e.o.f16892b ? 54 : 55);
            }
        }

        private int a(double d10) {
            if (d10 >= 0.0d && d10 <= 10.0d) {
                return 0;
            }
            if (d10 <= 10.0d || d10 > 100.0d) {
                return (d10 <= 100.0d || d10 > 200.0d) ? 3 : 2;
            }
            return 1;
        }

        public int a(int i3, boolean z10, BDLocation bDLocation) {
            double dA;
            if (i3 == 100) {
                if (z10) {
                    BDLocation bDLocationC = c();
                    if (bDLocationC == null) {
                        return 3;
                    }
                    a(true, bDLocationC, bDLocation);
                    return 3;
                }
                BDLocation bDLocationD = d();
                if (bDLocationD == null) {
                    return 3;
                }
                a(false, bDLocationD, bDLocation);
                return 3;
            }
            if (i3 == 200 || i3 == 300) {
                return 1;
            }
            if (i3 != 400) {
                return i3 == 500 ? 1 : 0;
            }
            if (z10) {
                BDLocation bDLocationC2 = c();
                if (bDLocationC2 == null) {
                    return -1;
                }
                dA = a(true, bDLocationC2, bDLocation);
            } else {
                BDLocation bDLocationD2 = d();
                if (bDLocationD2 == null) {
                    return -1;
                }
                dA = a(false, bDLocationD2, bDLocation);
            }
            return a(dA);
        }

        public void a() {
            a(111);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(int i3) {
            Message messageObtain = Message.obtain((Handler) null, i3);
            try {
                Messenger messenger = this.f16173b;
                if (messenger != null) {
                    messenger.send(messageObtain);
                }
                this.f16174d = 0;
            } catch (Exception e10) {
                if (e10 instanceof DeadObjectException) {
                    this.f16174d++;
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(int i3, Bundle bundle) {
            Message messageObtain = Message.obtain((Handler) null, i3);
            messageObtain.setData(bundle);
            try {
                Messenger messenger = this.f16173b;
                if (messenger != null) {
                    messenger.send(messageObtain);
                }
                this.f16174d = 0;
            } catch (Exception e10) {
                if (e10 instanceof DeadObjectException) {
                    this.f16174d++;
                }
                e10.printStackTrace();
            }
        }

        private void a(int i3, String str, BDLocation bDLocation) {
            Bundle bundle = new Bundle();
            bundle.putParcelable(str, bDLocation);
            bundle.setClassLoader(BDLocation.class.getClassLoader());
            Message messageObtain = Message.obtain((Handler) null, i3);
            messageObtain.setData(bundle);
            try {
                Messenger messenger = this.f16173b;
                if (messenger != null) {
                    messenger.send(messageObtain);
                }
                this.f16174d = 0;
            } catch (Exception e10) {
                if (e10 instanceof DeadObjectException) {
                    this.f16174d++;
                }
            }
        }

        public void a(BDLocation bDLocation) {
            a(bDLocation, 21);
        }

        public void a(BDLocation bDLocation, int i3) {
            int iA;
            String str;
            BDLocation bDLocation2 = new BDLocation(bDLocation);
            if (com.baidu.location.indoor.n.a().e()) {
                bDLocation2.setIndoorLocMode(true);
            }
            if (i3 == 21) {
                a(27, "locStr", bDLocation2);
            }
            String str2 = this.c.coorType;
            if (str2 != null && !str2.equals("gcj02")) {
                double longitude = bDLocation2.getLongitude();
                double latitude = bDLocation2.getLatitude();
                if (longitude != Double.MIN_VALUE && latitude != Double.MIN_VALUE) {
                    if ((bDLocation2.getCoorType() != null && bDLocation2.getCoorType().equals("gcj02")) || bDLocation2.getCoorType() == null) {
                        double[] dArrCoorEncrypt = Jni.coorEncrypt(longitude, latitude, this.c.coorType);
                        bDLocation2.setLongitude(dArrCoorEncrypt[0]);
                        bDLocation2.setLatitude(dArrCoorEncrypt[1]);
                        str = this.c.coorType;
                    } else if (bDLocation2.getCoorType() != null && bDLocation2.getCoorType().equals("wgs84") && !this.c.coorType.equals("bd09ll")) {
                        double[] dArrCoorEncrypt2 = Jni.coorEncrypt(longitude, latitude, "wgs842mc");
                        bDLocation2.setLongitude(dArrCoorEncrypt2[0]);
                        bDLocation2.setLatitude(dArrCoorEncrypt2[1]);
                        str = "wgs84mc";
                    }
                    bDLocation2.setCoorType(str);
                }
                if (!com.baidu.location.e.o.f16899l && bDLocation2.getMockGpsStrategy() > 0) {
                    iA = a(bDLocation2.getMockGpsStrategy(), true, bDLocation2);
                    bDLocation2.setMockGpsProbability(iA);
                }
            } else if (!com.baidu.location.e.o.f16899l && bDLocation2.getMockGpsStrategy() > 0) {
                iA = a(bDLocation2.getMockGpsStrategy(), false, bDLocation2);
                bDLocation2.setMockGpsProbability(iA);
            }
            a(i3, "locStr", bDLocation2);
        }
    }

    /* JADX INFO: renamed from: com.baidu.location.b.b$b, reason: collision with other inner class name */
    public static class C0084b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static b f16176a = new b();
    }

    public class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ b f16177a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f16178b;
        private boolean c;

        @Override // java.lang.Runnable
        public void run() {
            if (this.c) {
                return;
            }
            this.f16178b++;
            this.f16177a.f16170m = false;
        }
    }

    private b() {
        this.f16165f = null;
        this.f16166g = false;
        this.f16162a = false;
        this.f16163b = false;
        this.f16167h = null;
        this.f16168i = null;
        this.j = new Object();
        this.f16164e = 0;
        this.k = null;
        this.f16169l = false;
        this.f16170m = false;
        this.f16171n = null;
        this.f16165f = new ArrayList<>();
    }

    private a a(Messenger messenger) {
        if (this.f16165f == null) {
            return null;
        }
        try {
            synchronized (this.j) {
                try {
                    for (a aVar : this.f16165f) {
                        if (aVar.f16173b.equals(messenger)) {
                            return aVar;
                        }
                    }
                    return null;
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    private void f() throws Throwable {
        g();
        e();
        h();
    }

    private void g() throws Throwable {
        boolean z10 = false;
        try {
            try {
                synchronized (this.j) {
                    try {
                        Iterator<a> it = this.f16165f.iterator();
                        z10 = false;
                        while (it.hasNext()) {
                            LocationClientOption locationClientOption = it.next().c;
                            if (locationClientOption.openGps) {
                                z10 = true;
                            }
                            if (locationClientOption.location_change_notify) {
                                z10 = true;
                            }
                        }
                    } catch (Throwable th) {
                        th = th;
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
            }
            try {
                throw th;
            } catch (Exception e10) {
                e = e10;
                e.printStackTrace();
                com.baidu.location.e.o.f16888a = z10;
                if (this.f16166g != z10) {
                    this.f16166g = z10;
                    com.baidu.location.d.g.a().a(this.f16166g);
                }
            }
        } catch (Exception e11) {
            e = e11;
        }
    }

    private void h() {
        try {
            Iterator<a> it = this.f16165f.iterator();
            while (it.hasNext()) {
                com.baidu.location.e.o.f16895f = Math.min(com.baidu.location.e.o.f16895f, it.next().c.priority);
            }
            if (com.baidu.location.f.isServing) {
                return;
            }
            com.baidu.location.e.o.f16895f = 4;
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public void b() {
        synchronized (this.j) {
            try {
                ArrayList<a> arrayList = this.f16165f;
                if (arrayList != null) {
                    arrayList.clear();
                }
            } catch (Throwable unused) {
            }
        }
        this.f16167h = null;
        f();
    }

    public void c() {
        synchronized (this.j) {
            try {
                Iterator<a> it = this.f16165f.iterator();
                while (it.hasNext()) {
                    it.next().a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public int d(Message message) {
        Messenger messenger;
        a aVarA;
        if (message == null || (messenger = message.replyTo) == null || (aVarA = a(messenger)) == null || aVarA.c == null) {
            return 1;
        }
        return com.baidu.location.e.o.f16895f;
    }

    public int e(Message message) {
        Messenger messenger;
        a aVarA;
        LocationClientOption locationClientOption;
        if (message == null || (messenger = message.replyTo) == null || (aVarA = a(messenger)) == null || (locationClientOption = aVarA.c) == null) {
            return 1000;
        }
        return locationClientOption.scanSpan;
    }

    public static b a() {
        return C0084b.f16176a;
    }

    public void b(Message message) {
        synchronized (this.j) {
            try {
                a aVarA = a(message.replyTo);
                if (aVarA != null) {
                    this.f16165f.remove(aVarA);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        u.a().c();
        f();
        if (this.f16169l) {
            a(WsAsrReq.TYPE_STOP);
            this.f16164e = 0;
        }
    }

    public void c(BDLocation bDLocation) {
        Address addressA = p.c().a(bDLocation);
        String strF = p.c().f();
        List<Poi> listG = p.c().g();
        PoiRegion poiRegionH = p.c().h();
        if (addressA != null) {
            bDLocation.setAddr(addressA);
        }
        if (strF != null) {
            bDLocation.setLocationDescribe(strF);
        }
        if (listG != null) {
            bDLocation.setPoiList(listG);
        }
        if (poiRegionH != null) {
            bDLocation.setPoiRegion(poiRegionH);
        }
        if (com.baidu.location.indoor.n.a().f() && com.baidu.location.indoor.n.a().g() != null) {
            bDLocation.setFloor(com.baidu.location.indoor.n.a().g());
            bDLocation.setIndoorLocMode(true);
            if (com.baidu.location.indoor.n.a().h() != null) {
                bDLocation.setBuildingID(com.baidu.location.indoor.n.a().h());
            }
        }
        a(bDLocation);
        p.c().c(bDLocation);
    }

    public String d() {
        StringBuilder sb2;
        StringBuffer stringBuffer = new StringBuffer(256);
        if (this.f16165f.isEmpty()) {
            sb2 = new StringBuilder("&prod=");
        } else {
            String string = stringBuffer.toString();
            try {
                a aVar = this.f16165f.get(0);
                String str = aVar.c.prodName;
                if (str != null) {
                    stringBuffer.append(str);
                }
                if (aVar.f16172a != null) {
                    stringBuffer.append(":");
                    stringBuffer.append(aVar.f16172a);
                    stringBuffer.append("|");
                }
                if (string != null && !string.equals("")) {
                    return "&prod=".concat(string);
                }
                return "&prod=" + com.baidu.location.e.b.f16806f + ":" + com.baidu.location.e.b.f16805e;
            } catch (Exception unused) {
                sb2 = new StringBuilder("&prod=");
            }
        }
        sb2.append(com.baidu.location.e.b.f16806f);
        sb2.append(":");
        sb2.append(com.baidu.location.e.b.f16805e);
        return sb2.toString();
    }

    public void e() {
        try {
            synchronized (this.j) {
                try {
                    Iterator<a> it = this.f16165f.iterator();
                    while (it.hasNext()) {
                        it.next().b();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public void a(Bundle bundle, int i3) {
        synchronized (this.j) {
            Iterator<a> it = this.f16165f.iterator();
            while (it.hasNext()) {
                try {
                    a next = it.next();
                    next.a(i3, bundle);
                    if (next.f16174d > 4) {
                        it.remove();
                    }
                } catch (Exception unused) {
                }
            }
        }
    }

    public void b(BDLocation bDLocation) {
        BDLocation bDLocation2;
        if (bDLocation == null || bDLocation.getLocType() != 161 || com.baidu.location.a.a.a().b()) {
            if (!bDLocation.hasAltitude() && this.f16163b && (bDLocation.getLocType() == 161 || bDLocation.getLocType() == 66)) {
                double d10 = com.baidu.location.developerextra.a.a().a(bDLocation.getLongitude(), bDLocation.getLatitude())[0];
                com.baidu.location.developerextra.a.a();
                if (d10 < 9999.0d) {
                    bDLocation.setAltitude(d10);
                }
            }
            if (bDLocation.getLocType() == 61) {
                bDLocation.setGpsAccuracyStatus(com.baidu.location.developerextra.a.a().a(bDLocation));
            }
            synchronized (this.j) {
                Iterator<a> it = this.f16165f.iterator();
                while (it.hasNext()) {
                    try {
                        a next = it.next();
                        next.a(bDLocation);
                        if (next.f16174d > 4) {
                            it.remove();
                        }
                    } catch (Exception unused) {
                    }
                }
            }
        } else {
            if (this.f16168i == null) {
                BDLocation bDLocation3 = new BDLocation();
                this.f16168i = bDLocation3;
                bDLocation3.setLocType(505);
            }
            synchronized (this.j) {
                Iterator<a> it2 = this.f16165f.iterator();
                while (it2.hasNext()) {
                    try {
                        a next2 = it2.next();
                        next2.a(this.f16168i);
                        if (next2.f16174d > 4) {
                            it2.remove();
                        }
                    } catch (Exception unused2) {
                    }
                }
            }
        }
        boolean z10 = p.f16327i;
        if (z10) {
            p.f16327i = false;
        }
        if (com.baidu.location.e.o.f16884W >= 10000) {
            if (bDLocation.getLocType() == 61 || bDLocation.getLocType() == 161 || bDLocation.getLocType() == 66) {
                BDLocation bDLocation4 = this.f16167h;
                if (bDLocation4 != null) {
                    float[] fArr = new float[1];
                    Location.distanceBetween(bDLocation4.getLatitude(), this.f16167h.getLongitude(), bDLocation.getLatitude(), bDLocation.getLongitude(), fArr);
                    if (fArr[0] <= com.baidu.location.e.o.f16886Y && !z10) {
                        return;
                    }
                    this.f16167h = null;
                    bDLocation2 = new BDLocation(bDLocation);
                } else {
                    bDLocation2 = new BDLocation(bDLocation);
                }
                this.f16167h = bDLocation2;
            }
        }
    }

    public boolean c(Message message) {
        a aVarA = a(message.replyTo);
        boolean z10 = false;
        if (aVarA == null) {
            return false;
        }
        LocationClientOption locationClientOption = aVarA.c;
        int i3 = locationClientOption.scanSpan;
        locationClientOption.scanSpan = message.getData().getInt("scanSpan", aVarA.c.scanSpan);
        if (aVarA.c.scanSpan < 1000) {
            u.a().c();
            this.f16162a = false;
        } else {
            this.f16162a = true;
        }
        LocationClientOption locationClientOption2 = aVarA.c;
        if (locationClientOption2.scanSpan > 999 && i3 < 1000) {
            if (locationClientOption2.mIsNeedDeviceDirect || locationClientOption2.isNeedAltitude) {
                u.a().a(aVarA.c.mIsNeedDeviceDirect);
                u.a().b();
            }
            this.f16163b = this.f16163b || aVarA.c.isNeedAltitude;
            z10 = true;
        }
        aVarA.c.openGps = message.getData().getBoolean("openGPS", aVarA.c.openGps);
        String string = message.getData().getString("coorType");
        LocationClientOption locationClientOption3 = aVarA.c;
        if (string == null || string.equals("")) {
            string = aVarA.c.coorType;
        }
        locationClientOption3.coorType = string;
        String string2 = message.getData().getString("addrType");
        LocationClientOption locationClientOption4 = aVarA.c;
        if (string2 == null || string2.equals("")) {
            string2 = aVarA.c.addrType;
        }
        locationClientOption4.addrType = string2;
        if (!com.baidu.location.e.o.f16894e.equals(aVarA.c.addrType)) {
            p.c().l();
        }
        aVarA.c.timeOut = message.getData().getInt("timeOut", aVarA.c.timeOut);
        aVarA.c.location_change_notify = message.getData().getBoolean("location_change_notify", aVarA.c.location_change_notify);
        aVarA.c.priority = message.getData().getInt("priority", aVarA.c.priority);
        com.baidu.location.e.o.f16895f = aVarA.c.priority;
        int i10 = message.getData().getInt("wifitimeout", Integer.MAX_VALUE);
        if (i10 < com.baidu.location.e.o.af) {
            com.baidu.location.e.o.af = i10;
        }
        f();
        return z10;
    }

    public void d(BDLocation bDLocation) {
        c(bDLocation);
    }

    public void a(Message message) {
        if (message == null || message.replyTo == null) {
            return;
        }
        c = System.currentTimeMillis();
        this.f16162a = true;
        com.baidu.location.d.m.a().b();
        a(new a(message));
        f();
        if (this.f16169l) {
            a("start");
            this.f16164e = 0;
        }
    }

    public void a(BDLocation bDLocation) {
        b(bDLocation);
    }

    private void a(a aVar) {
        if (aVar == null) {
            return;
        }
        synchronized (this.j) {
            try {
                if (a(aVar.f16173b) != null) {
                    aVar.a(14);
                } else {
                    this.f16165f.add(aVar);
                    aVar.a(13);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void a(String str) {
        Intent intent = new Intent("com.baidu.location.flp.log");
        intent.setPackage("com.baidu.baidulocationdemo");
        intent.putExtra("data", str);
        intent.putExtra("pack", com.baidu.location.e.b.f16805e);
        intent.putExtra("tag", "state");
        com.baidu.location.f.getServiceContext().sendBroadcast(intent);
    }

    public void a(boolean z10) {
        this.f16162a = z10;
        f16161d = z10 ? 1 : 0;
    }
}
