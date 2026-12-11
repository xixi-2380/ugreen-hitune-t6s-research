package com.baidu.location.notify;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.location.Location;
import androidx.appcompat.widget.d1;
import com.aliyun.alink.linksdk.alcs.api.utils.AlcsConstUtils;
import com.baidu.location.BDLocation;
import com.baidu.location.BDLocationListener;
import com.baidu.location.BDNotifyListener;
import com.baidu.location.Jni;
import com.baidu.location.LocationClient;
import com.baidu.location.LocationClientOption;
import com.yalantis.ucrop.view.CropImageView;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class NotifyCache {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private LocationClient f17232e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Context f17233f;
    private AlarmManager k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private NotifyBroadCast f17237l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private a f17238m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f17239n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ArrayList<BDNotifyListener> f17229a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f17230b = Float.MAX_VALUE;
    private BDLocation c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f17231d = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f17234g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f17235h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f17236i = false;
    private PendingIntent j = null;

    public class NotifyBroadCast extends BroadcastReceiver {
        public NotifyBroadCast() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (NotifyCache.this.f17229a == null || NotifyCache.this.f17229a.isEmpty()) {
                return;
            }
            NotifyCache.this.f17232e.requestNotifyLocation();
        }
    }

    public class a implements BDLocationListener {
        public a() {
        }

        @Override // com.baidu.location.BDLocationListener
        public void onReceiveLocation(BDLocation bDLocation) {
            if (NotifyCache.this.f17229a == null || NotifyCache.this.f17229a.size() <= 0) {
                return;
            }
            NotifyCache.this.a(bDLocation);
        }
    }

    public NotifyCache(Context context, LocationClient locationClient) {
        this.f17232e = null;
        this.f17233f = null;
        this.k = null;
        this.f17237l = null;
        a aVar = new a();
        this.f17238m = aVar;
        this.f17239n = false;
        this.f17233f = context;
        this.f17232e = locationClient;
        locationClient.registerNotifyLocationListener(aVar);
        this.k = (AlarmManager) this.f17233f.getSystemService("alarm");
        this.f17237l = new NotifyBroadCast();
        this.f17239n = false;
    }

    public int a(BDNotifyListener bDNotifyListener) {
        if (this.f17229a == null) {
            this.f17229a = new ArrayList<>();
        }
        this.f17229a.add(bDNotifyListener);
        bDNotifyListener.isAdded = true;
        bDNotifyListener.mNotifyCache = this;
        if (!this.f17239n) {
            this.f17233f.registerReceiver(this.f17237l, new IntentFilter("android.com.baidu.location.TIMER.NOTIFY"), "android.permission.ACCESS_FINE_LOCATION", null);
            this.f17239n = true;
        }
        String str = bDNotifyListener.mCoorType;
        if (str == null) {
            return 1;
        }
        if (!str.equals("gcj02")) {
            double[] dArrCoorEncrypt = Jni.coorEncrypt(bDNotifyListener.mLongitude, bDNotifyListener.mLatitude, d1.p(bDNotifyListener.mCoorType, "2gcj", new StringBuilder()));
            bDNotifyListener.mLongitudeC = dArrCoorEncrypt[0];
            bDNotifyListener.mLatitudeC = dArrCoorEncrypt[1];
        }
        if (this.c == null || System.currentTimeMillis() - this.f17231d > 30000) {
            this.f17232e.requestNotifyLocation();
        } else {
            float[] fArr = new float[1];
            Location.distanceBetween(this.c.getLatitude(), this.c.getLongitude(), bDNotifyListener.mLatitudeC, bDNotifyListener.mLongitudeC, fArr);
            float radius = (fArr[0] - bDNotifyListener.mRadius) - this.c.getRadius();
            if (radius <= CropImageView.DEFAULT_ASPECT_RATIO) {
                int i3 = bDNotifyListener.Notified;
                if (i3 < 3) {
                    bDNotifyListener.Notified = i3 + 1;
                    bDNotifyListener.onNotify(this.c, fArr[0]);
                    if (bDNotifyListener.Notified < 3) {
                        this.f17236i = true;
                    }
                }
            } else if (radius < this.f17230b) {
                this.f17230b = radius;
            }
        }
        c();
        return 1;
    }

    public int c(BDNotifyListener bDNotifyListener) {
        PendingIntent pendingIntent;
        ArrayList<BDNotifyListener> arrayList = this.f17229a;
        if (arrayList == null) {
            return 0;
        }
        if (arrayList.contains(bDNotifyListener)) {
            this.f17229a.remove(bDNotifyListener);
        }
        if (this.f17229a.size() != 0 || (pendingIntent = this.j) == null) {
            return 1;
        }
        this.k.cancel(pendingIntent);
        return 1;
    }

    private void c() {
        int i3;
        if (b()) {
            float f10 = this.f17230b;
            int i10 = LocationClientOption.MIN_AUTO_NOTIFY_INTERVAL;
            if (f10 > 5000.0f) {
                i3 = 600000;
            } else if (f10 > 1000.0f) {
                i3 = 120000;
            } else {
                i3 = f10 > 500.0f ? AlcsConstUtils.HEARTBEAT_DEFAULT_TIME : 10000;
            }
            if (this.f17236i) {
                this.f17236i = false;
            } else {
                i10 = i3;
            }
            int i11 = this.f17234g;
            if (i11 != 0) {
                if (i10 > (this.f17235h + ((long) i11)) - System.currentTimeMillis()) {
                    return;
                }
            }
            this.f17234g = i10;
            this.f17235h = System.currentTimeMillis();
            a(this.f17234g);
        }
    }

    public void b(BDNotifyListener bDNotifyListener) {
        String str = bDNotifyListener.mCoorType;
        if (str == null) {
            return;
        }
        if (!str.equals("gcj02")) {
            double[] dArrCoorEncrypt = Jni.coorEncrypt(bDNotifyListener.mLongitude, bDNotifyListener.mLatitude, d1.p(bDNotifyListener.mCoorType, "2gcj", new StringBuilder()));
            bDNotifyListener.mLongitudeC = dArrCoorEncrypt[0];
            bDNotifyListener.mLatitudeC = dArrCoorEncrypt[1];
        }
        if (this.c == null || System.currentTimeMillis() - this.f17231d > 300000) {
            this.f17232e.requestNotifyLocation();
        } else {
            float[] fArr = new float[1];
            Location.distanceBetween(this.c.getLatitude(), this.c.getLongitude(), bDNotifyListener.mLatitudeC, bDNotifyListener.mLongitudeC, fArr);
            float radius = (fArr[0] - bDNotifyListener.mRadius) - this.c.getRadius();
            if (radius <= CropImageView.DEFAULT_ASPECT_RATIO) {
                int i3 = bDNotifyListener.Notified;
                if (i3 < 3) {
                    bDNotifyListener.Notified = i3 + 1;
                    bDNotifyListener.onNotify(this.c, fArr[0]);
                    if (bDNotifyListener.Notified < 3) {
                        this.f17236i = true;
                    }
                }
            } else if (radius < this.f17230b) {
                this.f17230b = radius;
            }
        }
        c();
    }

    private boolean b() {
        ArrayList<BDNotifyListener> arrayList = this.f17229a;
        boolean z10 = false;
        if (arrayList != null && !arrayList.isEmpty()) {
            Iterator<BDNotifyListener> it = this.f17229a.iterator();
            while (it.hasNext()) {
                if (it.next().Notified < 3) {
                    z10 = true;
                }
            }
        }
        return z10;
    }

    public void a() {
        PendingIntent pendingIntent = this.j;
        if (pendingIntent != null) {
            this.k.cancel(pendingIntent);
        }
        this.c = null;
        this.f17231d = 0L;
        if (this.f17239n) {
            this.f17233f.unregisterReceiver(this.f17237l);
        }
        this.f17239n = false;
    }

    private void a(long j) {
        try {
            PendingIntent pendingIntent = this.j;
            if (pendingIntent != null) {
                this.k.cancel(pendingIntent);
            }
            PendingIntent broadcast = PendingIntent.getBroadcast(this.f17233f, 0, new Intent("android.com.baidu.location.TIMER.NOTIFY"), 201326592);
            this.j = broadcast;
            if (broadcast == null) {
                return;
            }
            this.k.set(0, System.currentTimeMillis() + j, this.j);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(BDLocation bDLocation) {
        float f10;
        if (bDLocation.getLocType() != 61 && bDLocation.getLocType() != 161 && bDLocation.getLocType() != 65) {
            a(120000L);
            return;
        }
        if (System.currentTimeMillis() - this.f17231d < 5000 || this.f17229a == null) {
            return;
        }
        this.c = bDLocation;
        this.f17231d = System.currentTimeMillis();
        float[] fArr = new float[1];
        Iterator<BDNotifyListener> it = this.f17229a.iterator();
        float radius = Float.MAX_VALUE;
        loop0: while (true) {
            f10 = radius;
            while (true) {
                if (!it.hasNext()) {
                    break loop0;
                }
                BDNotifyListener next = it.next();
                Location.distanceBetween(bDLocation.getLatitude(), bDLocation.getLongitude(), next.mLatitudeC, next.mLongitudeC, fArr);
                radius = (fArr[0] - next.mRadius) - bDLocation.getRadius();
                if (radius <= CropImageView.DEFAULT_ASPECT_RATIO) {
                    int i3 = next.Notified;
                    if (i3 < 3) {
                        next.Notified = i3 + 1;
                        next.onNotify(bDLocation, fArr[0]);
                        if (next.Notified < 3) {
                            this.f17236i = true;
                        }
                    }
                } else if (radius < f10) {
                    break;
                }
            }
        }
        if (f10 < this.f17230b) {
            this.f17230b = f10;
        }
        this.f17234g = 0;
        c();
    }
}
