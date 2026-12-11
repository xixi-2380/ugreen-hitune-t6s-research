package com.baidu.location;

import android.app.Notification;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.location.Location;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.text.TextUtils;
import android.util.Log;
import android.webkit.WebView;
import androidx.appcompat.widget.d1;
import com.baidu.lbsapi.auth.LBSAuthManager;
import com.baidu.location.e.o;
import com.baidu.location.notify.NotifyCache;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import okhttp3.internal.http.HttpStatusCodesKt;

/* JADX INFO: loaded from: classes.dex */
public final class LocationClient implements com.baidu.location.b.e.b {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static String f16083A = null;
    public static final int CONNECT_HOT_SPOT_FALSE = 0;
    public static final int CONNECT_HOT_SPOT_TRUE = 1;
    public static final int CONNECT_HOT_SPOT_UNKNOWN = -1;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private static boolean f16084L = false;
    public static final int LOC_DIAGNOSTIC_TYPE_BETTER_OPEN_FINE_PERMISSION = 10;
    public static final int LOC_DIAGNOSTIC_TYPE_BETTER_OPEN_GPS = 1;
    public static final int LOC_DIAGNOSTIC_TYPE_BETTER_OPEN_WIFI = 2;
    public static final int LOC_DIAGNOSTIC_TYPE_COARSE_FAIL = 11;
    public static final int LOC_DIAGNOSTIC_TYPE_FAIL_UNKNOWN = 9;
    public static final int LOC_DIAGNOSTIC_TYPE_NEED_CHECK_LOC_PERMISSION = 4;
    public static final int LOC_DIAGNOSTIC_TYPE_NEED_CHECK_NET = 3;
    public static final int LOC_DIAGNOSTIC_TYPE_NEED_CLOSE_FLYMODE = 7;
    public static final int LOC_DIAGNOSTIC_TYPE_NEED_INSERT_SIMCARD_OR_OPEN_WIFI = 6;
    public static final int LOC_DIAGNOSTIC_TYPE_NEED_OPEN_PHONE_LOC_SWITCH = 5;
    public static final int LOC_DIAGNOSTIC_TYPE_SERVER_FAIL = 8;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private boolean f16085B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private boolean f16086C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private Boolean f16087D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private Boolean f16088E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private Boolean f16089F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private boolean f16090G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private com.baidu.location.b.e f16091H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private boolean f16092I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private boolean f16093J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private boolean f16094K;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private ServiceConnection f16095M;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f16096a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f16097b;
    private LocationClientOption c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private LocationClientOption f16098d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f16099e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Context f16100f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Messenger f16101g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private a f16102h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Messenger f16103i;
    private ArrayList<BDLocationListener> j;
    private ArrayList<BDAbstractLocationListener> k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private BDLocation f16104l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f16105m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f16106n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f16107o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f16108p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private b f16109q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f16110r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final Object f16111s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private long f16112t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private long f16113u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long f16114v;
    private NotifyCache w;
    private BDLocationListener x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private String f16115y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private String f16116z;

    public static class a extends Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final WeakReference<LocationClient> f16117a;

        public a(Looper looper, LocationClient locationClient) {
            super(looper);
            this.f16117a = new WeakReference<>(locationClient);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            LocationClient locationClient = this.f16117a.get();
            if (locationClient == null) {
                return;
            }
            int i3 = message.what;
            if (i3 == 21) {
                Bundle data = message.getData();
                data.setClassLoader(BDLocation.class.getClassLoader());
                BDLocation bDLocation = (BDLocation) data.getParcelable("locStr");
                if (!locationClient.f16093J && locationClient.f16092I && bDLocation.getLocType() == 66) {
                    return;
                }
                if (!locationClient.f16093J && locationClient.f16092I) {
                    locationClient.f16093J = true;
                    return;
                }
                if (!locationClient.f16093J) {
                    locationClient.f16093J = true;
                }
                locationClient.a(message, 21);
                return;
            }
            try {
                if (i3 == 303) {
                    Bundle data2 = message.getData();
                    int i10 = data2.getInt("loctype");
                    int i11 = data2.getInt("diagtype");
                    byte[] byteArray = data2.getByteArray("diagmessage");
                    if (i10 <= 0 || i11 <= 0 || byteArray == null || locationClient.k == null) {
                        return;
                    }
                    Iterator it = locationClient.k.iterator();
                    while (it.hasNext()) {
                        ((BDAbstractLocationListener) it.next()).onLocDiagnosticMessage(i10, i11, new String(byteArray, "UTF-8"));
                    }
                    return;
                }
                if (i3 == 406) {
                    Bundle data3 = message.getData();
                    byte[] byteArray2 = data3.getByteArray("mac");
                    String str = byteArray2 != null ? new String(byteArray2, "UTF-8") : null;
                    int i12 = data3.getInt("hotspot", -1);
                    if (locationClient.k != null) {
                        Iterator it2 = locationClient.k.iterator();
                        while (it2.hasNext()) {
                            ((BDAbstractLocationListener) it2.next()).onConnectHotSpotMessage(str, i12);
                        }
                        return;
                    }
                    return;
                }
                if (i3 == 701) {
                    locationClient.b((BDLocation) message.obj);
                    return;
                }
                if (i3 == 708) {
                    locationClient.a((String) message.obj);
                    return;
                }
                if (i3 == 804) {
                    Bundle data4 = message.getData();
                    data4.setClassLoader(BDLocation.class.getClassLoader());
                    BDLocation bDLocation2 = (BDLocation) data4.getParcelable("vdr_location");
                    if (locationClient.k != null) {
                        Iterator it3 = locationClient.k.iterator();
                        while (it3.hasNext()) {
                            ((BDAbstractLocationListener) it3.next()).onReceiveVdrLocation(bDLocation2);
                        }
                        return;
                    }
                    return;
                }
                if (i3 == 1300) {
                    locationClient.f(message);
                    return;
                }
                if (i3 == 1400) {
                    locationClient.g(message);
                    return;
                }
                if (i3 == 26) {
                    locationClient.a(message, 26);
                    return;
                }
                if (i3 == 27) {
                    locationClient.i(message);
                    return;
                }
                if (i3 == 54) {
                    if (locationClient.c.location_change_notify) {
                        locationClient.f16110r = true;
                        return;
                    }
                    return;
                }
                if (i3 == 55) {
                    if (locationClient.c.location_change_notify) {
                        locationClient.f16110r = false;
                        return;
                    }
                    return;
                }
                if (i3 == 703) {
                    Bundle data5 = message.getData();
                    int i13 = data5.getInt("id", 0);
                    if (i13 > 0) {
                        locationClient.a(i13, (Notification) data5.getParcelable("notification"));
                        return;
                    }
                    return;
                }
                if (i3 == 704) {
                    locationClient.a(message.getData().getBoolean("removenotify"));
                    return;
                }
                switch (i3) {
                    case 1:
                        locationClient.b();
                        break;
                    case 2:
                        locationClient.c();
                        break;
                    case 3:
                        locationClient.c(message);
                        break;
                    case 4:
                        locationClient.g();
                        break;
                    case 5:
                        locationClient.e(message);
                        break;
                    case 6:
                        locationClient.h(message);
                        break;
                    case 7:
                        break;
                    case 8:
                        locationClient.d(message);
                        break;
                    case 9:
                        locationClient.a(message);
                        break;
                    case 10:
                        locationClient.b(message);
                        break;
                    case 11:
                        locationClient.f();
                        break;
                    case 12:
                        locationClient.a();
                        break;
                    default:
                        super.handleMessage(message);
                        break;
                }
            } catch (Exception unused) {
            }
        }
    }

    public class b implements Runnable {
        private b() {
        }

        /* JADX WARN: Code duplicated, block: B:21:0x004b A[Catch: all -> 0x0034, TryCatch #0 {all -> 0x0034, blocks: (B:4:0x0007, B:6:0x0015, B:9:0x001e, B:11:0x0027, B:21:0x004b, B:23:0x0053, B:25:0x005b, B:26:0x0065, B:29:0x007f, B:16:0x0036, B:18:0x003e, B:27:0x007d), top: B:32:0x0007 }] */
        /* JADX WARN: Code duplicated, block: B:23:0x0053 A[Catch: all -> 0x0034, TryCatch #0 {all -> 0x0034, blocks: (B:4:0x0007, B:6:0x0015, B:9:0x001e, B:11:0x0027, B:21:0x004b, B:23:0x0053, B:25:0x005b, B:26:0x0065, B:29:0x007f, B:16:0x0036, B:18:0x003e, B:27:0x007d), top: B:32:0x0007 }] */
        /* JADX WARN: Code duplicated, block: B:25:0x005b A[Catch: all -> 0x0034, TryCatch #0 {all -> 0x0034, blocks: (B:4:0x0007, B:6:0x0015, B:9:0x001e, B:11:0x0027, B:21:0x004b, B:23:0x0053, B:25:0x005b, B:26:0x0065, B:29:0x007f, B:16:0x0036, B:18:0x003e, B:27:0x007d), top: B:32:0x0007 }] */
        /* JADX WARN: Code duplicated, block: B:29:0x007f A[Catch: all -> 0x0034, TryCatch #0 {all -> 0x0034, blocks: (B:4:0x0007, B:6:0x0015, B:9:0x001e, B:11:0x0027, B:21:0x004b, B:23:0x0053, B:25:0x005b, B:26:0x0065, B:29:0x007f, B:16:0x0036, B:18:0x003e, B:27:0x007d), top: B:32:0x0007 }] */
        @Override // java.lang.Runnable
        public void run() {
            synchronized (LocationClient.this.f16111s) {
                try {
                    LocationClient.this.f16108p = false;
                    if (LocationClient.this.f16101g != null && LocationClient.this.f16103i != null) {
                        if (LocationClient.this.j == null || LocationClient.this.j.size() < 1) {
                            if (LocationClient.this.k != null && LocationClient.this.k.size() >= 1) {
                                if (LocationClient.this.f16106n) {
                                    if (LocationClient.this.f16109q == null) {
                                        LocationClient locationClient = LocationClient.this;
                                        locationClient.f16109q = locationClient.new b();
                                    }
                                    LocationClient.this.f16102h.postDelayed(LocationClient.this.f16109q, LocationClient.this.c.scanSpan);
                                } else {
                                    LocationClient.this.f16102h.obtainMessage(4).sendToTarget();
                                }
                            }
                        } else if (LocationClient.this.f16106n) {
                            if (LocationClient.this.f16109q == null) {
                                LocationClient locationClient2 = LocationClient.this;
                                locationClient2.f16109q = locationClient2.new b();
                            }
                            LocationClient.this.f16102h.postDelayed(LocationClient.this.f16109q, LocationClient.this.c.scanSpan);
                        } else {
                            LocationClient.this.f16102h.obtainMessage(4).sendToTarget();
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public /* synthetic */ b(LocationClient locationClient, com.baidu.location.b bVar) {
            this();
        }
    }

    public class c extends Thread {
        private c() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                if (LocationClient.this.f16089F.booleanValue()) {
                    if (LocationClient.this.f16091H == null) {
                        LocationClient.this.f16091H = new com.baidu.location.b.e(LocationClient.this.f16100f, LocationClient.this.f16098d, LocationClient.this, null);
                    }
                    if (LocationClient.this.f16098d.firstLocType == LocationClientOption.FirstLocType.ACCURACY_IN_FIRST_LOC) {
                        LocationClient.this.f16091H.d();
                        LocationClient.this.f16091H.e();
                    }
                }
                LocationClient.this.f16102h.obtainMessage(1).sendToTarget();
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }

        public /* synthetic */ c(LocationClient locationClient, com.baidu.location.b bVar) {
            this();
        }
    }

    public LocationClient(Context context) throws Exception {
        this.f16096a = 0L;
        this.f16097b = null;
        this.c = new LocationClientOption();
        this.f16098d = new LocationClientOption();
        this.f16099e = false;
        this.f16100f = null;
        this.f16101g = null;
        this.j = null;
        this.k = null;
        this.f16104l = null;
        this.f16105m = false;
        this.f16106n = false;
        this.f16107o = false;
        this.f16108p = false;
        this.f16109q = null;
        this.f16110r = false;
        this.f16111s = new Object();
        this.f16112t = 0L;
        this.f16113u = 0L;
        this.f16114v = -1L;
        this.w = null;
        this.x = null;
        this.f16115y = null;
        this.f16085B = false;
        this.f16086C = true;
        Boolean bool = Boolean.FALSE;
        this.f16087D = bool;
        this.f16088E = bool;
        this.f16089F = Boolean.TRUE;
        this.f16091H = null;
        this.f16092I = false;
        this.f16093J = false;
        this.f16094K = false;
        this.f16095M = new com.baidu.location.b(this);
        d();
        this.f16100f = context;
        this.c = new LocationClientOption();
        this.f16102h = new a(Looper.getMainLooper(), this);
        this.f16103i = new Messenger(this.f16102h);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        if (this.f16099e) {
            return;
        }
        if (this.f16089F.booleanValue()) {
            boolean zD = o.d(this.f16100f);
            if (this.f16098d.isOnceLocation()) {
                zD = true;
            }
            if (zD) {
                try {
                    new com.baidu.location.c(this).start();
                } catch (Throwable unused) {
                }
            }
        }
        if (this.f16098d.isOnceLocation()) {
            return;
        }
        this.f16089F = Boolean.FALSE;
        this.f16097b = this.f16100f.getPackageName();
        this.f16115y = d1.p(this.f16097b, "_bdls_v2.9", new StringBuilder());
        Intent intent = new Intent(this.f16100f, (Class<?>) f.class);
        try {
            intent.putExtra("debug_dev", this.f16090G);
        } catch (Exception unused2) {
        }
        if (this.c == null) {
            this.c = new LocationClientOption();
        }
        intent.putExtra("cache_exception", this.c.isIgnoreCacheException);
        intent.putExtra("kill_process", this.c.isIgnoreKillProcess);
        intent.putExtra("auth_key", f16083A);
        try {
            this.f16100f.bindService(intent, this.f16095M, 1);
        } catch (Exception e10) {
            e10.printStackTrace();
            this.f16099e = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Bundle e() {
        if (this.c == null) {
            return null;
        }
        Bundle bundle = new Bundle();
        bundle.putString("packName", this.f16097b);
        bundle.putString("prodName", this.c.prodName);
        bundle.putString("coorType", this.c.coorType);
        bundle.putString("addrType", this.c.addrType);
        bundle.putBoolean("openGPS", this.c.openGps);
        bundle.putBoolean("location_change_notify", this.c.location_change_notify);
        bundle.putInt("scanSpan", this.c.scanSpan);
        bundle.putBoolean("enableSimulateGps", this.c.enableSimulateGps);
        bundle.putInt("timeOut", this.c.timeOut);
        bundle.putInt("priority", this.c.priority);
        bundle.putBoolean("map", this.f16087D.booleanValue());
        bundle.putBoolean("import", this.f16088E.booleanValue());
        bundle.putBoolean("needDirect", this.c.mIsNeedDeviceDirect);
        bundle.putBoolean("isneedaptag", this.c.isNeedAptag);
        bundle.putBoolean("isneedpoiregion", this.c.isNeedPoiRegion);
        bundle.putBoolean("isneedregular", this.c.isNeedRegular);
        bundle.putBoolean("isneedaptagd", this.c.isNeedAptagd);
        bundle.putBoolean("isneedaltitude", this.c.isNeedAltitude);
        bundle.putBoolean("isneednewrgc", this.c.isNeedNewVersionRgc);
        bundle.putInt("autoNotifyMaxInterval", this.c.a());
        bundle.putInt("autoNotifyMinTimeInterval", this.c.getAutoNotifyMinTimeInterval());
        bundle.putInt("autoNotifyMinDistance", this.c.getAutoNotifyMinDistance());
        bundle.putFloat("autoNotifyLocSensitivity", this.c.b());
        bundle.putInt("wifitimeout", this.c.wifiCacheTimeOut);
        bundle.putInt("wfnum", com.baidu.location.b.a.a().f16134b);
        bundle.putBoolean("ischeckper", com.baidu.location.b.a.a().f16133a);
        bundle.putFloat("wfsm", (float) com.baidu.location.b.a.a().c);
        bundle.putDouble("gnmcrm", com.baidu.location.b.a.a().f16137f);
        bundle.putInt("gnmcon", com.baidu.location.b.a.a().f16138g);
        bundle.putInt("iupl", com.baidu.location.b.a.a().f16139h);
        bundle.putInt("lpcs", com.baidu.location.b.a.a().f16136e);
        bundle.putInt("hpdts", com.baidu.location.b.a.a().f16144o);
        bundle.putInt("oldts", com.baidu.location.b.a.a().f16145p);
        bundle.putBoolean("isEnableBeidouMode", this.c.isEnableBeidouMode);
        bundle.putInt("onic", com.baidu.location.b.a.a().f16146q);
        bundle.putInt("nlcs", com.baidu.location.b.a.a().f16147r);
        bundle.putFloat("ncsr", com.baidu.location.b.a.a().f16148s);
        bundle.putFloat("cscr", com.baidu.location.b.a.a().f16149t);
        return bundle;
    }

    public static BDLocation getBDLocationInCoorType(BDLocation bDLocation, String str) {
        BDLocation bDLocation2 = new BDLocation(bDLocation);
        double[] dArrCoorEncrypt = Jni.coorEncrypt(bDLocation.getLongitude(), bDLocation.getLatitude(), str);
        bDLocation2.setLatitude(dArrCoorEncrypt[1]);
        bDLocation2.setLongitude(dArrCoorEncrypt[0]);
        return bDLocation2;
    }

    public static void setAgreePrivacy(boolean z10) {
        f16084L = z10;
    }

    public static void setKey(String str) {
        f16083A = str;
    }

    public void disableAssistantLocation() {
        com.baidu.location.b.o.a().b();
    }

    public void disableLocInForeground(boolean z10) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("removenotify", z10);
        Message messageObtainMessage = this.f16102h.obtainMessage(704);
        messageObtainMessage.setData(bundle);
        messageObtainMessage.sendToTarget();
    }

    public void enableAssistantLocation(WebView webView) {
        com.baidu.location.b.o.a().a(this.f16100f, webView, this);
    }

    public void enableLocInForeground(int i3, Notification notification) {
        if (i3 <= 0 || notification == null) {
            Log.e("baidu_location_Client", "can not startLocInForeground if the param is unlegal");
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putInt("id", i3);
        bundle.putParcelable("notification", notification);
        Message messageObtainMessage = this.f16102h.obtainMessage(703);
        messageObtainMessage.setData(bundle);
        messageObtainMessage.sendToTarget();
    }

    public String getAccessKey() {
        try {
            String strB = com.baidu.location.a.a.b(this.f16100f);
            this.f16116z = strB;
            if (TextUtils.isEmpty(strB)) {
                throw new IllegalStateException("please setting key from Manifest.xml");
            }
            return "KEY=" + this.f16116z;
        } catch (Exception unused) {
            return null;
        }
    }

    public BDLocation getLastKnownLocation() {
        return this.f16104l;
    }

    public LocationClientOption getLocOption() {
        return this.c;
    }

    public String getVersion() {
        return "9.4.0.1";
    }

    public boolean isStarted() {
        return this.f16099e;
    }

    public void onReceiveLightLocString(String str) {
        Message messageObtainMessage = this.f16102h.obtainMessage(708);
        messageObtainMessage.obj = str;
        messageObtainMessage.sendToTarget();
    }

    @Override // com.baidu.location.b.e.b
    public void onReceiveLocation(BDLocation bDLocation) {
        if ((!this.f16093J || this.f16092I) && bDLocation != null) {
            Message messageObtainMessage = this.f16102h.obtainMessage(701);
            messageObtainMessage.obj = bDLocation;
            messageObtainMessage.sendToTarget();
        }
    }

    public void registerLocationListener(BDAbstractLocationListener bDAbstractLocationListener) {
        if (bDAbstractLocationListener == null) {
            throw new IllegalStateException("please set a non-null listener");
        }
        Message messageObtainMessage = this.f16102h.obtainMessage(1300);
        messageObtainMessage.obj = bDAbstractLocationListener;
        messageObtainMessage.sendToTarget();
    }

    public void registerNotify(BDNotifyListener bDNotifyListener) {
        Message messageObtainMessage = this.f16102h.obtainMessage(9);
        messageObtainMessage.obj = bDNotifyListener;
        messageObtainMessage.sendToTarget();
    }

    public void registerNotifyLocationListener(BDLocationListener bDLocationListener) {
        Message messageObtainMessage = this.f16102h.obtainMessage(8);
        messageObtainMessage.obj = bDLocationListener;
        messageObtainMessage.sendToTarget();
    }

    public void removeNotifyEvent(BDNotifyListener bDNotifyListener) {
        Message messageObtainMessage = this.f16102h.obtainMessage(10);
        messageObtainMessage.obj = bDNotifyListener;
        messageObtainMessage.sendToTarget();
    }

    public boolean requestHotSpotState() {
        if (this.f16101g != null && this.f16099e) {
            try {
                this.f16101g.send(Message.obtain((Handler) null, HttpStatusCodesKt.HTTP_NOT_ACCEPTABLE));
                return true;
            } catch (Exception unused) {
            }
        }
        return false;
    }

    public int requestLocation() {
        ArrayList<BDAbstractLocationListener> arrayList;
        if (this.f16101g == null || this.f16103i == null) {
            return 1;
        }
        ArrayList<BDLocationListener> arrayList2 = this.j;
        if ((arrayList2 == null || arrayList2.size() < 1) && ((arrayList = this.k) == null || arrayList.size() < 1)) {
            return 2;
        }
        if (System.currentTimeMillis() - this.f16096a < 1000) {
            return 6;
        }
        this.f16106n = true;
        this.f16107o = true;
        Message messageObtainMessage = this.f16102h.obtainMessage(4);
        messageObtainMessage.arg1 = 0;
        messageObtainMessage.sendToTarget();
        return 0;
    }

    public void requestNotifyLocation() {
        this.f16102h.obtainMessage(11).sendToTarget();
    }

    public int requestOfflineLocation() {
        ArrayList<BDAbstractLocationListener> arrayList;
        if (this.f16101g == null || this.f16103i == null) {
            return 1;
        }
        ArrayList<BDLocationListener> arrayList2 = this.j;
        if ((arrayList2 == null || arrayList2.size() < 1) && ((arrayList = this.k) == null || arrayList.size() < 1)) {
            return 2;
        }
        this.f16102h.obtainMessage(12).sendToTarget();
        return 0;
    }

    public void restart() {
        stop();
        this.f16086C = false;
        this.f16102h.sendEmptyMessageDelayed(1, 1000L);
    }

    public void setLocOption(LocationClientOption locationClientOption) {
        if (locationClientOption == null) {
            locationClientOption = new LocationClientOption();
        }
        if (locationClientOption.a() > 0) {
            locationClientOption.setScanSpan(0);
            locationClientOption.setLocationNotify(true);
        }
        this.f16098d = new LocationClientOption(locationClientOption);
        Message messageObtainMessage = this.f16102h.obtainMessage(3);
        messageObtainMessage.obj = locationClientOption;
        messageObtainMessage.sendToTarget();
    }

    public void start() {
        this.f16086C = false;
        if (o.b()) {
            return;
        }
        LBSAuthManager.getInstance(this.f16100f.getApplicationContext()).setPrivacyMode(f16084L);
        com.baidu.location.b.a.a().a(this.f16100f, this.f16098d, (String) null);
        new c(this, null).start();
    }

    public boolean startIndoorMode() {
        boolean zA = a(110);
        if (zA) {
            this.f16085B = true;
        }
        return zA;
    }

    public boolean startVdr(ArrayList<String> arrayList) {
        if (this.f16101g != null && this.f16099e && arrayList != null) {
            try {
                if (arrayList.size() == 1) {
                    String str = arrayList.get(0);
                    Message messageObtain = Message.obtain((Handler) null, 802);
                    Bundle bundle = new Bundle();
                    bundle.putByteArray("naviLinkList_gz", o.a(str.getBytes("UTF-8")));
                    messageObtain.setData(bundle);
                    this.f16101g.send(messageObtain);
                }
                return true;
            } catch (Exception unused) {
            }
        }
        return false;
    }

    public void stop() {
        this.f16086C = true;
        this.f16102h.obtainMessage(2).sendToTarget();
        this.f16091H = null;
    }

    public boolean stopIndoorMode() {
        boolean zA = a(111);
        if (zA) {
            this.f16085B = false;
        }
        return zA;
    }

    public void unRegisterLocationListener(BDAbstractLocationListener bDAbstractLocationListener) {
        if (bDAbstractLocationListener == null) {
            throw new IllegalStateException("please set a non-null listener");
        }
        Message messageObtainMessage = this.f16102h.obtainMessage(1400);
        messageObtainMessage.obj = bDAbstractLocationListener;
        messageObtainMessage.sendToTarget();
    }

    public boolean updateLocation(Location location) {
        if (this.f16101g == null || this.f16103i == null || location == null) {
            return false;
        }
        try {
            Message messageObtain = Message.obtain((Handler) null, 57);
            messageObtain.obj = location;
            this.f16101g.send(messageObtain);
            return true;
        } catch (Exception e10) {
            e10.printStackTrace();
            return true;
        }
    }

    public LocationClient(Context context, LocationClientOption locationClientOption) throws Exception {
        this.f16096a = 0L;
        this.f16097b = null;
        this.c = new LocationClientOption();
        this.f16098d = new LocationClientOption();
        this.f16099e = false;
        this.f16100f = null;
        this.f16101g = null;
        this.j = null;
        this.k = null;
        this.f16104l = null;
        this.f16105m = false;
        this.f16106n = false;
        this.f16107o = false;
        this.f16108p = false;
        this.f16109q = null;
        this.f16110r = false;
        this.f16111s = new Object();
        this.f16112t = 0L;
        this.f16113u = 0L;
        this.f16114v = -1L;
        this.w = null;
        this.x = null;
        this.f16115y = null;
        this.f16085B = false;
        this.f16086C = true;
        Boolean bool = Boolean.FALSE;
        this.f16087D = bool;
        this.f16088E = bool;
        this.f16089F = Boolean.TRUE;
        this.f16091H = null;
        this.f16092I = false;
        this.f16093J = false;
        this.f16094K = false;
        this.f16095M = new com.baidu.location.b(this);
        d();
        this.f16100f = context;
        this.c = locationClientOption;
        this.f16098d = new LocationClientOption(locationClientOption);
        this.f16102h = new a(Looper.getMainLooper(), this);
        this.f16103i = new Messenger(this.f16102h);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        if (!this.f16099e || this.f16101g == null) {
            return;
        }
        Message messageObtain = Message.obtain((Handler) null, 12);
        messageObtain.replyTo = this.f16103i;
        try {
            this.f16101g.send(messageObtain);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        try {
            this.f16100f.unbindService(this.f16095M);
            if (this.f16094K) {
                try {
                    this.f16100f.stopService(new Intent(this.f16100f, (Class<?>) f.class));
                } catch (Exception unused) {
                }
                this.f16094K = false;
            }
        } catch (Exception unused2) {
        }
        synchronized (this.f16111s) {
            try {
                if (this.f16108p) {
                    this.f16102h.removeCallbacks(this.f16109q);
                    this.f16108p = false;
                }
            } catch (Exception unused3) {
            }
        }
        NotifyCache notifyCache = this.w;
        if (notifyCache != null) {
            notifyCache.a();
        }
        this.f16101g = null;
        this.f16106n = false;
        this.f16085B = false;
        this.f16099e = false;
        this.f16092I = false;
        this.f16093J = false;
        this.f16114v = -1L;
        this.f16107o = false;
        this.f16089F = Boolean.TRUE;
    }

    private void d() throws Exception {
        if (f16084L) {
            return;
        }
        Log.e("baidu_location_Client", "The location function has been stopped because you do not agree with the privacy compliance policy. Please recheck the setAgreePrivacy interface");
        throw new Exception("The location function has been stopped because you do not agree with the privacy compliance policy. Please recheck the setAgreePrivacy interface");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
        if (this.f16101g == null) {
            return;
        }
        Message messageObtain = Message.obtain((Handler) null, 22);
        try {
            messageObtain.replyTo = this.f16103i;
            this.f16101g.send(messageObtain);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        int i3;
        LocationClientOption locationClientOption;
        if (this.f16101g == null) {
            return;
        }
        int iH = o.h(this.f16100f);
        com.baidu.location.b bVar = null;
        if ((System.currentTimeMillis() - this.f16112t > 3000 || (!((locationClientOption = this.c) == null || locationClientOption.location_change_notify) || this.f16106n)) && iH == 1) {
            if (!this.f16085B || System.currentTimeMillis() - this.f16113u > 20000 || this.f16106n) {
                Message messageObtain = Message.obtain((Handler) null, 22);
                if (this.f16106n) {
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("isWaitingLocTag", this.f16106n);
                    this.f16106n = false;
                    messageObtain.setData(bundle);
                }
                try {
                    messageObtain.replyTo = this.f16103i;
                    this.f16101g.send(messageObtain);
                    this.f16096a = System.currentTimeMillis();
                    this.f16105m = true;
                } catch (Exception e10) {
                    e10.printStackTrace();
                }
            }
        } else if (iH < 1) {
            BDLocation bDLocation = new BDLocation();
            if (iH == -1) {
                i3 = 69;
            } else if (iH == -2) {
                i3 = 70;
            } else {
                if (iH == 0) {
                    i3 = 71;
                }
                a(bDLocation);
            }
            bDLocation.setLocType(i3);
            a(bDLocation);
        }
        synchronized (this.f16111s) {
            try {
                LocationClientOption locationClientOption2 = this.c;
                if (locationClientOption2 != null && locationClientOption2.scanSpan >= 1000 && !this.f16108p) {
                    if (this.f16109q == null) {
                        this.f16109q = new b(this, bVar);
                    }
                    this.f16102h.postDelayed(this.f16109q, this.c.scanSpan);
                    this.f16108p = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h(Message message) {
        Object obj;
        if (message == null || (obj = message.obj) == null) {
            return;
        }
        BDLocationListener bDLocationListener = (BDLocationListener) obj;
        ArrayList<BDLocationListener> arrayList = this.j;
        if (arrayList == null || !arrayList.contains(bDLocationListener)) {
            return;
        }
        this.j.remove(bDLocationListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i(Message message) {
        try {
            Bundle data = message.getData();
            data.setClassLoader(BDLocation.class.getClassLoader());
            BDLocation bDLocation = (BDLocation) data.getParcelable("locStr");
            if (this.x != null) {
                LocationClientOption locationClientOption = this.c;
                if (locationClientOption != null && locationClientOption.isDisableCache() && bDLocation.getLocType() == 65) {
                    return;
                }
                this.x.onReceiveLocation(bDLocation);
            }
        } catch (Exception unused) {
        }
    }

    public void registerLocationListener(BDLocationListener bDLocationListener) {
        if (bDLocationListener == null) {
            throw new IllegalStateException("please set a non-null listener");
        }
        Message messageObtainMessage = this.f16102h.obtainMessage(5);
        messageObtainMessage.obj = bDLocationListener;
        messageObtainMessage.sendToTarget();
    }

    public void unRegisterLocationListener(BDLocationListener bDLocationListener) {
        if (bDLocationListener == null) {
            throw new IllegalStateException("please set a non-null listener");
        }
        Message messageObtainMessage = this.f16102h.obtainMessage(6);
        messageObtainMessage.obj = bDLocationListener;
        messageObtainMessage.sendToTarget();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(Message message) {
        Object obj;
        this.f16106n = false;
        if (message == null || (obj = message.obj) == null) {
            return;
        }
        LocationClientOption locationClientOption = (LocationClientOption) obj;
        if (this.c.optionEquals(locationClientOption)) {
            return;
        }
        com.baidu.location.b bVar = null;
        if (this.c.scanSpan != locationClientOption.scanSpan) {
            try {
                synchronized (this.f16111s) {
                    try {
                        if (this.f16108p) {
                            this.f16102h.removeCallbacks(this.f16109q);
                            this.f16108p = false;
                        }
                        if (locationClientOption.scanSpan >= 1000 && !this.f16108p) {
                            if (this.f16109q == null) {
                                this.f16109q = new b(this, bVar);
                            }
                            this.f16102h.postDelayed(this.f16109q, locationClientOption.scanSpan);
                            this.f16108p = true;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (Exception unused) {
            }
        }
        this.c = new LocationClientOption(locationClientOption);
        if (this.f16101g != null && o.h(this.f16100f) >= 1) {
            try {
                Message messageObtain = Message.obtain((Handler) null, 15);
                messageObtain.replyTo = this.f16103i;
                messageObtain.setData(e());
                this.f16101g.send(messageObtain);
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(Message message) {
        Object obj;
        if (message == null || (obj = message.obj) == null) {
            return;
        }
        this.x = (BDLocationListener) obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e(Message message) {
        Object obj;
        if (message == null || (obj = message.obj) == null) {
            return;
        }
        BDLocationListener bDLocationListener = (BDLocationListener) obj;
        if (this.j == null) {
            this.j = new ArrayList<>();
        }
        if (this.j.contains(bDLocationListener)) {
            return;
        }
        this.j.add(bDLocationListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f(Message message) {
        Object obj;
        if (message == null || (obj = message.obj) == null) {
            return;
        }
        BDAbstractLocationListener bDAbstractLocationListener = (BDAbstractLocationListener) obj;
        if (this.k == null) {
            this.k = new ArrayList<>();
        }
        if (this.k.contains(bDAbstractLocationListener)) {
            return;
        }
        this.k.add(bDAbstractLocationListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g(Message message) {
        Object obj;
        if (message == null || (obj = message.obj) == null) {
            return;
        }
        BDAbstractLocationListener bDAbstractLocationListener = (BDAbstractLocationListener) obj;
        ArrayList<BDAbstractLocationListener> arrayList = this.k;
        if (arrayList == null || !arrayList.contains(bDAbstractLocationListener)) {
            return;
        }
        this.k.remove(bDAbstractLocationListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a() {
        Message messageObtain = Message.obtain((Handler) null, 28);
        try {
            messageObtain.replyTo = this.f16103i;
            this.f16101g.send(messageObtain);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i3, Notification notification) {
        try {
            Intent intent = new Intent(this.f16100f, (Class<?>) f.class);
            intent.putExtra("notification", notification);
            intent.putExtra("id", i3);
            intent.putExtra("command", 1);
            if (Build.VERSION.SDK_INT >= 26) {
                this.f16100f.startForegroundService(intent);
            } else {
                this.f16100f.startService(intent);
            }
            this.f16094K = true;
        } catch (Exception unused) {
        }
    }

    private void b(int i3) {
        if (this.f16104l.getCoorType() == null) {
            this.f16104l.setCoorType(this.c.coorType);
        }
        if (this.f16105m || ((this.c.location_change_notify && this.f16104l.getLocType() == 61) || this.f16104l.getLocType() == 66 || this.f16104l.getLocType() == 67 || this.f16085B || this.f16104l.getLocType() == 161)) {
            if (this.f16107o || this.f16114v == -1 || System.currentTimeMillis() - this.f16114v >= getLocOption().getScanSpan() - 300) {
                ArrayList<BDLocationListener> arrayList = this.j;
                if (arrayList != null) {
                    Iterator<BDLocationListener> it = arrayList.iterator();
                    while (it.hasNext()) {
                        it.next().onReceiveLocation(this.f16104l);
                    }
                }
                ArrayList<BDAbstractLocationListener> arrayList2 = this.k;
                if (arrayList2 != null) {
                    Iterator<BDAbstractLocationListener> it2 = arrayList2.iterator();
                    while (it2.hasNext()) {
                        it2.next().onReceiveLocation(this.f16104l);
                    }
                }
                this.f16114v = System.currentTimeMillis();
                if (this.f16107o) {
                    this.f16107o = false;
                }
            }
            if (this.f16104l.getLocType() == 66 || this.f16104l.getLocType() == 67) {
                return;
            }
            this.f16105m = false;
            this.f16113u = System.currentTimeMillis();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Message message) {
        Object obj;
        if (message == null || (obj = message.obj) == null) {
            return;
        }
        BDNotifyListener bDNotifyListener = (BDNotifyListener) obj;
        if (this.w == null) {
            this.w = new NotifyCache(this.f16100f, this);
        }
        this.w.a(bDNotifyListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(Message message) {
        Object obj;
        if (message == null || (obj = message.obj) == null) {
            return;
        }
        BDNotifyListener bDNotifyListener = (BDNotifyListener) obj;
        NotifyCache notifyCache = this.w;
        if (notifyCache != null) {
            notifyCache.c(bDNotifyListener);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Message message, int i3) {
        if (this.f16099e) {
            try {
                Bundle data = message.getData();
                data.setClassLoader(BDLocation.class.getClassLoader());
                BDLocation bDLocation = (BDLocation) data.getParcelable("locStr");
                this.f16104l = bDLocation;
                if (bDLocation.getLocType() == 61) {
                    this.f16112t = System.currentTimeMillis();
                }
                if (this.f16104l.getLocType() == 61 || this.f16104l.getLocType() == 161) {
                    com.baidu.location.b.a.a().a(this.f16104l.getLatitude(), this.f16104l.getLongitude(), this.f16104l.getCoorType());
                }
                b(i3);
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(BDLocation bDLocation) {
        if (this.f16086C) {
            return;
        }
        this.f16104l = bDLocation;
        if (!this.f16093J && bDLocation.getLocType() == 161) {
            this.f16092I = true;
            com.baidu.location.b.a.a().a(bDLocation.getLatitude(), bDLocation.getLongitude(), bDLocation.getCoorType());
        }
        ArrayList<BDLocationListener> arrayList = this.j;
        if (arrayList != null) {
            Iterator<BDLocationListener> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().onReceiveLocation(bDLocation);
            }
        }
        ArrayList<BDAbstractLocationListener> arrayList2 = this.k;
        if (arrayList2 != null) {
            Iterator<BDAbstractLocationListener> it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                it2.next().onReceiveLocation(bDLocation);
            }
        }
    }

    private void a(BDLocation bDLocation) {
        ArrayList<BDLocationListener> arrayList = this.j;
        if (arrayList != null) {
            Iterator<BDLocationListener> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().onReceiveLocation(bDLocation);
            }
        }
        ArrayList<BDAbstractLocationListener> arrayList2 = this.k;
        if (arrayList2 != null) {
            Iterator<BDAbstractLocationListener> it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                it2.next().onReceiveLocation(bDLocation);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str) {
        ArrayList<BDAbstractLocationListener> arrayList = this.k;
        if (arrayList != null) {
            Iterator<BDAbstractLocationListener> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().onReceiveLocString(str);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(boolean z10) {
        try {
            Intent intent = new Intent(this.f16100f, (Class<?>) f.class);
            intent.putExtra("removenotify", z10);
            intent.putExtra("command", 2);
            this.f16100f.startService(intent);
            this.f16094K = true;
        } catch (Exception unused) {
        }
    }

    private boolean a(int i3) {
        if (this.f16101g != null && this.f16099e) {
            try {
                this.f16101g.send(Message.obtain((Handler) null, i3));
                return true;
            } catch (Exception unused) {
            }
        }
        return false;
    }
}
