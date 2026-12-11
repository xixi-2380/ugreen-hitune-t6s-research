package A9;

import android.content.Context;
import com.baidu.location.LocationClient;
import com.baidu.location.LocationClientOption;
import com.baidu.mapapi.CoordType;
import com.baidu.mapapi.SDKInitializer;
import com.baidu.mapapi.common.BaiduMapSDKException;
import com.tencent.mars.xlog.Log;
import com.ugreen.common.l;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements l9.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public LocationClient f141a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f142b = new Object();
    public volatile l9.e c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile boolean f143d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile Exception f144e;

    public static LocationClientOption a() {
        LocationClientOption locationClientOption = new LocationClientOption();
        locationClientOption.setCoorType("bd09ll");
        locationClientOption.setScanSpan(0);
        locationClientOption.setIsNeedAddress(false);
        locationClientOption.setIsNeedLocationDescribe(false);
        locationClientOption.setNeedDeviceDirect(false);
        locationClientOption.setLocationNotify(false);
        locationClientOption.setIgnoreKillProcess(true);
        locationClientOption.setIsNeedLocationPoiList(false);
        locationClientOption.SetIgnoreCacheException(false);
        locationClientOption.setLocationMode(LocationClientOption.LocationMode.Hight_Accuracy);
        locationClientOption.setIsNeedAltitude(false);
        locationClientOption.setFirstLocType(LocationClientOption.FirstLocType.SPEED_IN_FIRST_LOC);
        return locationClientOption;
    }

    public final void b() {
        LocationClient locationClient;
        synchronized (this.f142b) {
            try {
                LocationClient locationClient2 = this.f141a;
                if (locationClient2 != null && locationClient2.isStarted() && (locationClient = this.f141a) != null) {
                    locationClient.stop();
                }
            } catch (Exception e10) {
                boolean z10 = l.f27667a;
                Log.e("BaiduLocationService", "clear Baidu LocationClient failed, e=" + e10.getMessage());
            }
            this.f141a = null;
        }
    }

    public final LocationClient c(Context context) {
        int i3 = 0;
        while (i3 < 2) {
            try {
                LocationClient.setAgreePrivacy(true);
                LocationClient locationClient = new LocationClient(context);
                this.f144e = null;
                if (i3 > 0) {
                    boolean z10 = l.f27667a;
                    Log.i("BaiduLocationService", "Baidu LocationClient init succeeded after retry");
                }
                return locationClient;
            } catch (Exception e10) {
                this.f144e = e10;
                boolean z11 = l.f27667a;
                i3++;
                Log.e("BaiduLocationService", "Baidu LocationClient init failed, attempt=" + i3 + ", e=" + e10.getMessage());
            }
        }
        return null;
    }

    public final void d(Context context) {
        LocationClient locationClient;
        h.g(context, "context");
        Context applicationContext = context.getApplicationContext();
        synchronized (this.f142b) {
            if (this.f143d && (locationClient = this.f141a) != null) {
                locationClient.setLocOption(a());
                this.f144e = null;
                return;
            }
            this.f143d = false;
            this.f144e = null;
            h.d(applicationContext);
            int i3 = 0;
            while (true) {
                if (i3 >= 2) {
                    b();
                    return;
                }
                try {
                    SDKInitializer.setAgreePrivacy(applicationContext, true);
                    SDKInitializer.initialize(applicationContext);
                    SDKInitializer.setCoordType(CoordType.BD09LL);
                    this.f144e = null;
                    if (i3 <= 0) {
                        break;
                    }
                    boolean z10 = l.f27667a;
                    Log.i("BaiduLocationService", "Baidu map SDK init succeeded after retry");
                    break;
                } catch (BaiduMapSDKException e10) {
                    this.f144e = e10;
                    boolean z11 = l.f27667a;
                    Log.e("BaiduLocationService", "Baidu map SDK init failed, attempt=" + (i3 + 1) + ", e=" + e10.getMessage());
                } catch (Exception e11) {
                    this.f144e = e11;
                    boolean z12 = l.f27667a;
                    Log.e("BaiduLocationService", "Baidu map SDK init exception, attempt=" + (i3 + 1) + ", e=" + e11.getMessage());
                }
                i3++;
            }
            synchronized (this.f142b) {
                try {
                    if (this.f141a == null) {
                        this.f141a = c(applicationContext);
                    }
                    LocationClient locationClient2 = this.f141a;
                    if (locationClient2 != null) {
                        locationClient2.setLocOption(a());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            this.f143d = this.f141a != null;
            if (!this.f143d && this.f144e == null) {
                this.f144e = new IllegalStateException("Baidu LocationClient initialize failed");
            }
            if (this.f143d) {
                return;
            }
            b();
        }
    }

    public final void e(Function1 function1) {
        LocationClient locationClient;
        if (this.f141a == null) {
            function1.invoke(null);
            return;
        }
        LocationClientOption locationClientOptionA = a();
        locationClientOptionA.setScanSpan(0);
        LocationClient locationClient2 = this.f141a;
        if (locationClient2 != null) {
            locationClient2.setLocOption(locationClientOptionA);
        }
        a aVar = new a(function1, this);
        LocationClient locationClient3 = this.f141a;
        if (locationClient3 != null) {
            locationClient3.registerLocationListener(aVar);
        }
        synchronized (this.f142b) {
            LocationClient locationClient4 = this.f141a;
            if (locationClient4 != null && !locationClient4.isStarted() && (locationClient = this.f141a) != null) {
                locationClient.start();
            }
        }
        LocationClient locationClient5 = this.f141a;
        if (locationClient5 != null) {
            locationClient5.requestLocation();
        }
    }

    public final void f() {
        LocationClient locationClient;
        synchronized (this.f142b) {
            LocationClient locationClient2 = this.f141a;
            if (locationClient2 != null && locationClient2.isStarted() && (locationClient = this.f141a) != null) {
                locationClient.stop();
            }
        }
    }
}
