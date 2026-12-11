package com.baidu.geofence;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.baidu.geofence.a.f;
import com.baidu.geofence.a.j;
import com.baidu.geofence.model.DPoint;
import com.baidu.location.BDAbstractLocationListener;
import com.baidu.location.BDLocation;
import com.baidu.location.LocationClient;
import com.baidu.location.LocationClientOption;
import com.baidu.location.e.o;
import com.baidu.location.indoor.u;
import com.yalantis.ucrop.view.CropImageView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class GeoFenceClient extends BDAbstractLocationListener implements j.a {
    public static final String BD09LL = "bd09ll";
    public static final String BD09MC = "bd09mc";
    public static final String GCJ02 = "gcj02";
    public static final int GEOFENCE_IN = 1;
    public static final int GEOFENCE_IN_OUT = 4;
    public static final int GEOFENCE_IN_OUT_STAYED = 7;
    public static final int GEOFENCE_IN_STAYED = 5;
    public static final int GEOFENCE_OUT = 2;
    public static final int GEOFENCE_OUT_STAYED = 6;
    public static final int GEOFENCE_STAYED = 3;
    public static final String WGS84 = "wgs84";

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static Handler f15921y;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f15922a;
    private GeoFenceListener c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private LocationClient f15925e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Intent f15926f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private PendingIntent f15927g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Context f15928h;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private LocationClientOption f15930l;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f15933o;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f15923b = 600;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f15929i = 1;
    private int j = 1;
    private boolean k = true;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f15931m = false;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f15932n = false;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f15939u = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f15940v = Integer.MAX_VALUE;
    private int w = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ArrayList<GeoFence> f15924d = new ArrayList<>();
    private Map<String, Integer> x = new HashMap();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private StringBuilder f15934p = new StringBuilder();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private StringBuilder f15935q = new StringBuilder();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private StringBuilder f15936r = new StringBuilder();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private StringBuilder f15937s = new StringBuilder();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private StringBuilder f15938t = new StringBuilder();

    public GeoFenceClient(Context context) {
        this.f15928h = context;
        f15921y = Looper.myLooper() == null ? new Handler(Looper.getMainLooper()) : new Handler(Looper.myLooper());
        try {
            this.f15925e = new LocationClient(this.f15928h);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        LocationClientOption locationClientOption = new LocationClientOption();
        this.f15930l = locationClientOption;
        locationClientOption.setScanSpan(5000);
        this.f15930l.setIsNeedAddress(true);
        LocationClient locationClient = this.f15925e;
        if (locationClient != null) {
            locationClient.setLocOption(this.f15930l);
            this.f15925e.registerLocationListener(this);
        }
        this.f15933o = System.currentTimeMillis();
    }

    private long a(long j, long j2) {
        return (j2 - j) / 1000;
    }

    private int b(String str) {
        return this.f15928h.getApplicationContext().getSharedPreferences("geofence", 0).getInt(str, 0);
    }

    public static /* synthetic */ int e(GeoFenceClient geoFenceClient) {
        int i3 = geoFenceClient.j;
        geoFenceClient.j = i3 + 1;
        return i3;
    }

    public static Handler getHandlerInstance() {
        if (f15921y == null) {
            f15921y = Looper.myLooper() == null ? new Handler(Looper.getMainLooper()) : new Handler(Looper.myLooper());
        }
        return f15921y;
    }

    public void addGeoFence(DPoint dPoint, String str, float f10, String str2) {
        if (dPoint == null) {
            return;
        }
        StringBuilder sb2 = this.f15934p;
        sb2.append("[");
        sb2.append(dPoint.getLatitude());
        sb2.append(",");
        sb2.append(dPoint.getLongitude());
        sb2.append(",");
        sb2.append(str);
        sb2.append(",");
        sb2.append(f10);
        sb2.append(",");
        sb2.append(str2);
        sb2.append("]");
        a("1", b("1") + 1);
        if (TextUtils.isEmpty(str) || !a(str) || f10 <= CropImageView.DEFAULT_ASPECT_RATIO || TextUtils.isEmpty(str2)) {
            GeoFenceListener geoFenceListener = this.c;
            if (geoFenceListener != null) {
                geoFenceListener.onGeoFenceCreateFinished(null, 8, str2);
                return;
            }
            return;
        }
        BDLocation bDLocationA = a(dPoint, str);
        if (Math.abs(bDLocationA.getLatitude()) > 90.0d || Math.abs(bDLocationA.getLongitude()) > 180.0d) {
            GeoFenceListener geoFenceListener2 = this.c;
            if (geoFenceListener2 != null) {
                geoFenceListener2.onGeoFenceCreateFinished(null, 8, str2);
                return;
            }
            return;
        }
        DPoint dPoint2 = new DPoint(bDLocationA.getLatitude(), bDLocationA.getLongitude());
        for (GeoFence geoFence : this.f15924d) {
            if (geoFence.getType() == 20 && geoFence.getCenter().getLatitude() == dPoint2.getLatitude() && geoFence.getCenter().getLongitude() == dPoint2.getLongitude() && geoFence.getRadius() == f10) {
                this.c.onGeoFenceCreateFinished(this.f15924d, 14, str2);
                return;
            }
        }
        GeoFence geoFence2 = new GeoFence();
        geoFence2.setFenceType(20);
        geoFence2.setActivatesAction(this.f15922a);
        if (!TextUtils.isEmpty(this.f15922a) && this.f15922a.contains("3")) {
            geoFence2.setStayTime(this.f15923b);
        }
        geoFence2.setCustomId(str2);
        int i3 = this.j;
        this.j = i3 + 1;
        geoFence2.setFenceId(String.valueOf(i3));
        geoFence2.setCenter(dPoint2);
        geoFence2.setRadius(f10);
        a(geoFence2);
        this.f15924d.add(geoFence2);
        this.x.put(geoFence2.getFenceId(), 2);
        ArrayList arrayList = new ArrayList();
        arrayList.add(geoFence2);
        GeoFenceListener geoFenceListener3 = this.c;
        if (geoFenceListener3 != null) {
            geoFenceListener3.onGeoFenceCreateFinished(arrayList, 7, str2);
        }
        this.f15932n = false;
        a();
    }

    @Override // com.baidu.geofence.a.j.a
    public void clear() {
        c();
    }

    public void createPendingIntent(String str) {
        this.f15926f = new Intent(str);
    }

    public List<GeoFence> getAllGeoFence() {
        return this.f15924d;
    }

    public void isHighAccuracyLoc(boolean z10) {
        this.f15931m = z10;
    }

    public boolean isPause() {
        LocationClient locationClient = this.f15925e;
        return (locationClient == null || this.k || locationClient.isStarted()) ? false : true;
    }

    @Override // com.baidu.location.BDAbstractLocationListener
    public void onReceiveLocation(BDLocation bDLocation) {
        LocationClientOption locationClientOption;
        LocationClientOption.LocationMode locationMode;
        int i3;
        d();
        if (this.k) {
            if (bDLocation.getLocType() == 161 || bDLocation.getLocType() == 66 || bDLocation.getLocType() == 61) {
                for (GeoFence geoFence : this.f15924d) {
                    if (geoFence.isAble() && !TextUtils.isEmpty(geoFence.getActivatesAction())) {
                        if (geoFence.getType() == 20 || geoFence.getType() == 22) {
                            a(1, bDLocation, geoFence);
                        } else {
                            if (geoFence.getType() == 21) {
                                i3 = 2;
                            } else if (geoFence.getType() == 23) {
                                i3 = 3;
                            }
                            a(i3, bDLocation, geoFence);
                        }
                    }
                }
            } else {
                for (GeoFence geoFence2 : this.f15924d) {
                    if (!geoFence2.isSend() || !TextUtils.isEmpty(geoFence2.getActivatesAction())) {
                        a(18, geoFence2, bDLocation.getLocType());
                    }
                }
            }
        }
        if (this.f15932n) {
            return;
        }
        boolean z10 = false;
        boolean z11 = false;
        boolean z12 = true;
        for (GeoFence geoFence3 : this.f15924d) {
            if (!TextUtils.isEmpty(geoFence3.getActivatesAction())) {
                z12 = false;
            }
            if (geoFence3.getType() == 23 && !TextUtils.isEmpty(geoFence3.getActivatesAction())) {
                z10 = true;
            }
            if (geoFence3.isOneSecond()) {
                z11 = true;
            }
        }
        if (z12) {
            pauseGeoFence();
            return;
        }
        this.k = true;
        this.f15932n = false;
        LocationClientOption locationClientOption2 = this.f15930l;
        if (!z10) {
            locationClientOption2.setIsNeedAddress(false);
        } else if (!TextUtils.equals(locationClientOption2.getAddrType(), "all")) {
            this.f15930l.setIsNeedAddress(true);
        }
        LocationClientOption locationClientOption3 = this.f15930l;
        if (z11) {
            locationClientOption3.setScanSpan(1000);
            if (this.f15931m) {
                LocationClientOption.LocationMode locationMode2 = this.f15930l.getLocationMode();
                locationMode = LocationClientOption.LocationMode.Hight_Accuracy;
                if (locationMode2 != locationMode) {
                    locationClientOption = this.f15930l;
                    locationClientOption.setLocationMode(locationMode);
                }
            }
        } else {
            locationClientOption3.setScanSpan(5000);
            if (this.f15930l.getLocationMode() == LocationClientOption.LocationMode.Hight_Accuracy) {
                locationClientOption = this.f15930l;
                locationMode = LocationClientOption.LocationMode.Battery_Saving;
                locationClientOption.setLocationMode(locationMode);
            }
        }
        LocationClient locationClient = this.f15925e;
        if (locationClient != null) {
            locationClient.setLocOption(this.f15930l);
        }
        a();
    }

    public void pauseGeoFence() {
        this.f15932n = true;
        this.k = false;
        LocationClient locationClient = this.f15925e;
        if (locationClient == null || !locationClient.isStarted()) {
            return;
        }
        this.f15925e.stop();
    }

    public void removeGeoFence() {
        ArrayList<GeoFence> arrayList = this.f15924d;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        this.f15924d.clear();
        this.k = false;
        this.j = 1;
        this.x.clear();
        LocationClient locationClient = this.f15925e;
        if (locationClient == null || !locationClient.isStarted()) {
            return;
        }
        this.f15925e.stop();
    }

    public void resumeGeoFence() {
        ArrayList<GeoFence> arrayList = this.f15924d;
        if (arrayList == null || arrayList.size() == 0 || b() || !isPause()) {
            return;
        }
        this.k = true;
        this.f15932n = false;
        a();
    }

    public void setActivateAction(int i3) {
        String str;
        if (i3 == 1) {
            str = "1";
        } else if (i3 == 2) {
            str = "2";
        } else if (i3 == 3) {
            str = "3";
        } else if (i3 == 4) {
            str = "12";
        } else if (i3 == 5) {
            str = "13";
        } else {
            if (i3 != 6) {
                if (i3 == 7) {
                    str = "123";
                }
                TextUtils.isEmpty(this.f15922a);
            }
            str = "23";
        }
        this.f15922a = str;
        TextUtils.isEmpty(this.f15922a);
    }

    public void setGeoFenceAble(String str, boolean z10) {
        ArrayList<GeoFence> arrayList;
        if (TextUtils.isEmpty(str) || (arrayList = this.f15924d) == null || arrayList.size() == 0) {
            return;
        }
        for (GeoFence geoFence : this.f15924d) {
            if (TextUtils.equals(geoFence.getFenceId(), str)) {
                geoFence.setAble(z10);
            }
        }
    }

    public void setGeoFenceListener(GeoFenceListener geoFenceListener) {
        this.c = geoFenceListener;
    }

    public void setStayTime(int i3) {
        this.f15923b = i3;
    }

    public void setTriggerCount(int i3, int i10, int i11) {
        if (TextUtils.isEmpty(this.f15922a)) {
            return;
        }
        if (this.f15922a.contains("1")) {
            if (i3 < 1) {
                this.f15939u = 1;
            } else {
                this.f15939u = i3;
            }
        }
        if (this.f15922a.contains("2")) {
            if (i10 < 1) {
                this.f15940v = 1;
            } else {
                this.f15940v = i10;
            }
        }
        if (this.f15922a.contains("3")) {
            if (i11 < 1) {
                this.w = 1;
            } else {
                this.w = i11;
            }
        }
    }

    private void c() {
        SharedPreferences.Editor editorEdit = this.f15928h.getApplicationContext().getSharedPreferences("geofence", 0).edit();
        editorEdit.putInt("1", 0);
        editorEdit.putInt("2", 0);
        editorEdit.putInt("3", 0);
        editorEdit.putInt("4", 0);
        editorEdit.putInt("5", 0);
        editorEdit.apply();
    }

    private void d() {
        if (!(b("1") == 0 && b("2") == 0 && b("3") == 0 && b("4") == 0 && b("5") == 0) && a(this.f15933o, System.currentTimeMillis()) > 60) {
            ArrayList<StringBuilder> arrayList = new ArrayList<>();
            arrayList.add(this.f15934p);
            arrayList.add(this.f15935q);
            arrayList.add(this.f15936r);
            arrayList.add(this.f15937s);
            arrayList.add(this.f15938t);
            j jVar = new j();
            jVar.a(arrayList);
            jVar.a(this);
            jVar.a(new String[]{"circleFence:" + b("1"), "polygonFence:" + b("2"), "poiCircleFence:" + b("3"), "poiRegionFence:" + b("4"), "regionFence:" + b("5")});
            this.f15933o = System.currentTimeMillis();
        }
    }

    private void e(GeoFence geoFence, BDLocation bDLocation) {
        if (geoFence.isIn() && !geoFence.isOut()) {
            geoFence.setEndTimeMillis(System.currentTimeMillis());
            geoFence.setOut(true);
        }
        if (!geoFence.isSend()) {
            a(25, geoFence, bDLocation.getLocType());
            if (geoFence.getActivatesAction().contains("2")) {
                b(geoFence, bDLocation);
            }
            geoFence.setStatus(25);
            geoFence.setSend(true);
            return;
        }
        if (this.x.get(geoFence.getFenceId()).intValue() != 1 && geoFence.getActivatesAction().contains("2")) {
            b(geoFence, bDLocation);
        }
        if (geoFence.getActivatesAction().contains("3") && geoFence.isIn() && a(geoFence.getStartTimeMillis(), geoFence.getEndTimeMillis()) > geoFence.getStayTime()) {
            d(geoFence, bDLocation);
        }
    }

    public void addGeoFence(String str, String str2) {
        StringBuilder sb2 = this.f15938t;
        D0.c.C(sb2, "[", str, ",", str2);
        sb2.append("]");
        a("5", b("5") + 1);
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            GeoFenceListener geoFenceListener = this.c;
            if (geoFenceListener != null) {
                geoFenceListener.onGeoFenceCreateFinished(null, 8, str2);
                return;
            }
            return;
        }
        for (GeoFence geoFence : this.f15924d) {
            if (geoFence.getType() == 23 && TextUtils.equals(geoFence.getRegion(), str)) {
                GeoFenceListener geoFenceListener2 = this.c;
                if (geoFenceListener2 != null) {
                    geoFenceListener2.onGeoFenceCreateFinished(null, 14, str2);
                    return;
                }
                return;
            }
        }
        com.baidu.geofence.a.b bVar = new com.baidu.geofence.a.b(str, this.f15928h);
        bVar.a(this.c);
        bVar.a(new d(this, str2, str));
    }

    public boolean removeGeoFence(GeoFence geoFence) {
        ArrayList<GeoFence> arrayList;
        if (geoFence != null && (arrayList = this.f15924d) != null && !arrayList.isEmpty()) {
            Iterator<GeoFence> it = this.f15924d.iterator();
            while (it.hasNext()) {
                if (TextUtils.equals(it.next().getFenceId(), geoFence.getFenceId())) {
                    this.f15924d.remove(geoFence);
                    return true;
                }
            }
        }
        return false;
    }

    private BDLocation a(DPoint dPoint, String str) {
        String str2;
        BDLocation bDLocation = new BDLocation();
        bDLocation.setLatitude(dPoint.getLatitude());
        bDLocation.setLongitude(dPoint.getLongitude());
        if (TextUtils.equals("bd09mc", str)) {
            str2 = BDLocation.BDLOCATION_BD09_TO_GCJ02;
        } else if (TextUtils.equals("bd09ll", str)) {
            str2 = BDLocation.BDLOCATION_BD09LL_TO_GCJ02;
        } else {
            if (!TextUtils.equals("wgs84", str)) {
                if (!TextUtils.equals("gcj02", str)) {
                    return null;
                }
                BDLocation bDLocation2 = new BDLocation();
                bDLocation2.setLatitude(dPoint.getLatitude());
                bDLocation2.setLongitude(dPoint.getLongitude());
                return bDLocation2;
            }
            str2 = BDLocation.BDLOCATION_WGS84_TO_GCJ02;
        }
        return LocationClient.getBDLocationInCoorType(bDLocation, str2);
    }

    private void b(GeoFence geoFence) {
        if (this.f15930l.getScanSpan() != 1000) {
            this.f15930l.setScanSpan(1000);
            if (this.f15931m) {
                LocationClientOption.LocationMode locationMode = this.f15930l.getLocationMode();
                LocationClientOption.LocationMode locationMode2 = LocationClientOption.LocationMode.Hight_Accuracy;
                if (locationMode != locationMode2) {
                    this.f15930l.setLocationMode(locationMode2);
                }
            }
            LocationClient locationClient = this.f15925e;
            if (locationClient != null) {
                locationClient.setLocOption(this.f15930l);
            }
            geoFence.setOneSecond(true);
        }
    }

    private void c(GeoFence geoFence) {
        geoFence.setIn(false);
        geoFence.setOut(false);
        geoFence.setStartTimeMillis(0L);
        geoFence.setEndTimeMillis(0L);
    }

    private void d(GeoFence geoFence, BDLocation bDLocation) {
        geoFence.setCurrentLoc(bDLocation);
        geoFence.setStatus(17);
        if (a(17, geoFence, bDLocation.getLocType())) {
            geoFence.setStayTriggerCount(geoFence.getStayTriggerCount() - 1);
            c(geoFence);
        }
        if (geoFence.getStayTriggerCount() != 0 || TextUtils.isEmpty(geoFence.getActivatesAction())) {
            return;
        }
        geoFence.setActivatesAction(geoFence.getActivatesAction().replace("3", ""));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a() {
        this.k = true;
        LocationClient locationClient = this.f15925e;
        if (locationClient == null || locationClient.isStarted()) {
            return;
        }
        this.f15925e.start();
    }

    private void b(GeoFence geoFence, BDLocation bDLocation) {
        geoFence.setCurrentLoc(bDLocation);
        geoFence.setStatus(16);
        if (a(16, geoFence, bDLocation.getLocType())) {
            geoFence.setOutTriggerCount(geoFence.getOutTriggerCount() - 1);
        }
        if (geoFence.getOutTriggerCount() != 0 || TextUtils.isEmpty(geoFence.getActivatesAction())) {
            return;
        }
        geoFence.setActivatesAction(geoFence.getActivatesAction().replace("2", ""));
    }

    private void c(GeoFence geoFence, BDLocation bDLocation) {
        geoFence.setCurrentLoc(bDLocation);
        geoFence.setStatus(15);
        if (a(15, geoFence, bDLocation.getLocType())) {
            geoFence.setInTriggerCount(geoFence.getInTriggerCount() - 1);
        }
        if (geoFence.getInTriggerCount() != 0 || TextUtils.isEmpty(geoFence.getActivatesAction())) {
            return;
        }
        geoFence.setActivatesAction(geoFence.getActivatesAction().replace("1", ""));
    }

    /* JADX WARN: Code duplicated, block: B:40:0x013e  */
    /* JADX WARN: Code duplicated, block: B:41:0x014b  */
    /* JADX WARN: Code duplicated, block: B:7:0x004c  */
    private void a(int i3, BDLocation bDLocation, GeoFence geoFence) {
        if (geoFence.getActivatesAction().contains("1")) {
            if (i3 == 1) {
            }
        } else if (geoFence.getActivatesAction().contains("2")) {
            if (i3 == 1) {
            }
        } else if (geoFence.getActivatesAction().contains("3") && geoFence.isIn() && !geoFence.isOut()) {
            if (geoFence.getStayTime() - 20 >= 0) {
                long jA = a(geoFence.getStartTimeMillis(), System.currentTimeMillis());
                if (jA >= geoFence.getStayTime() - 20 && jA <= geoFence.getStayTime()) {
                    b(geoFence);
                }
            } else {
                b(geoFence);
            }
        }
        if (i3 == 1) {
            if (u.a(bDLocation.getLatitude(), bDLocation.getLongitude(), geoFence.getCenter().getLatitude(), geoFence.getCenter().getLongitude()) <= geoFence.getRadius()) {
                a(geoFence, bDLocation);
                this.x.put(geoFence.getFenceId(), 0);
            } else {
                e(geoFence, bDLocation);
                this.x.put(geoFence.getFenceId(), 1);
            }
        } else if (i3 == 2) {
            if (com.baidu.geofence.model.c.a(new DPoint(bDLocation.getLatitude(), bDLocation.getLongitude()), geoFence.getPoints())) {
                a(geoFence, bDLocation);
                this.x.put(geoFence.getFenceId(), 0);
            } else {
                e(geoFence, bDLocation);
                this.x.put(geoFence.getFenceId(), 1);
            }
        } else if (i3 == 3) {
            if (TextUtils.isEmpty(bDLocation.getAddrStr())) {
                if (geoFence.isSend() && TextUtils.isEmpty(geoFence.getActivatesAction())) {
                    return;
                } else {
                    a(18, geoFence, bDLocation.getLocType());
                }
            } else if (bDLocation.getAddrStr().contains(geoFence.getRegion())) {
                a(geoFence, bDLocation);
                this.x.put(geoFence.getFenceId(), 0);
            } else {
                e(geoFence, bDLocation);
                this.x.put(geoFence.getFenceId(), 1);
            }
        }
        if (TextUtils.isEmpty(geoFence.getActivatesAction()) && geoFence.isOneSecond()) {
            geoFence.setOneSecond(false);
        }
    }

    private boolean b() {
        ArrayList<GeoFence> arrayList = this.f15924d;
        if (arrayList != null && !arrayList.isEmpty()) {
            Iterator<GeoFence> it = this.f15924d.iterator();
            while (it.hasNext()) {
                if (!TextUtils.isEmpty(it.next().getActivatesAction())) {
                    return false;
                }
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(GeoFence geoFence) {
        String activatesAction = geoFence.getActivatesAction();
        if (TextUtils.isEmpty(activatesAction)) {
            return;
        }
        if (activatesAction.contains("1")) {
            int i3 = this.f15939u;
            if (i3 < 1) {
                geoFence.setInTriggerCount(1);
            } else {
                geoFence.setInTriggerCount(i3);
            }
        }
        if (activatesAction.contains("2")) {
            int i10 = this.f15940v;
            if (i10 < 1) {
                geoFence.setOutTriggerCount(1);
            } else {
                geoFence.setOutTriggerCount(i10);
            }
        }
        if (activatesAction.contains("3")) {
            int i11 = this.w;
            if (i11 < 1) {
                geoFence.setStayTriggerCount(1);
            } else {
                geoFence.setStayTriggerCount(i11);
            }
        }
    }

    private void a(GeoFence geoFence, BDLocation bDLocation) {
        if (geoFence.getActivatesAction().contains("3") && !geoFence.isIn()) {
            geoFence.setStartTimeMillis(System.currentTimeMillis());
            geoFence.setIn(true);
        }
        if (!geoFence.isSend()) {
            a(24, geoFence, bDLocation.getLocType());
            if (geoFence.getActivatesAction().contains("1")) {
                c(geoFence, bDLocation);
            }
            geoFence.setStatus(24);
            geoFence.setSend(true);
            return;
        }
        if (this.x.get(geoFence.getFenceId()).intValue() != 0 && geoFence.getActivatesAction().contains("1")) {
            c(geoFence, bDLocation);
        }
        if (!geoFence.getActivatesAction().contains("3") || !geoFence.isIn() || geoFence.isOut() || a(geoFence.getStartTimeMillis(), System.currentTimeMillis()) <= geoFence.getStayTime()) {
            return;
        }
        d(geoFence, bDLocation);
    }

    public void addGeoFence(String str, String str2, DPoint dPoint, String str3, float f10, int i3, String str4) {
        if (dPoint == null) {
            return;
        }
        StringBuilder sb2 = this.f15936r;
        D0.c.C(sb2, "[", str, ",", str2);
        sb2.append(",");
        sb2.append("(");
        sb2.append(dPoint.getLatitude());
        sb2.append(",");
        sb2.append(dPoint.getLongitude());
        D0.c.C(sb2, ")", ",", str3, ",");
        sb2.append(f10);
        sb2.append(",");
        sb2.append(i3);
        sb2.append(",");
        sb2.append(str4);
        sb2.append("]");
        a("3", b("3") + 1);
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3) || f10 < 1.0f || f10 > 5000.0f || i3 <= 0 || i3 > 25 || TextUtils.isEmpty(str4) || !a(str3)) {
            GeoFenceListener geoFenceListener = this.c;
            if (geoFenceListener != null) {
                geoFenceListener.onGeoFenceCreateFinished(null, 8, str4);
                return;
            }
            return;
        }
        BDLocation bDLocationA = a(dPoint, str3);
        if (Math.abs(bDLocationA.getLatitude()) > 90.0d || Math.abs(bDLocationA.getLongitude()) > 180.0d) {
            GeoFenceListener geoFenceListener2 = this.c;
            if (geoFenceListener2 != null) {
                geoFenceListener2.onGeoFenceCreateFinished(null, 8, str4);
                return;
            }
            return;
        }
        if (!o.a(this.f15928h)) {
            GeoFenceListener geoFenceListener3 = this.c;
            if (geoFenceListener3 != null) {
                geoFenceListener3.onGeoFenceCreateFinished(null, 9, str4);
                return;
            }
            return;
        }
        DPoint dPoint2 = new DPoint(bDLocationA.getLatitude(), bDLocationA.getLongitude());
        f fVar = new f(this.f15928h, true, this.c, this.f15924d);
        fVar.a(i3);
        fVar.b(str);
        fVar.c(str2);
        fVar.a(dPoint2);
        fVar.a(f10);
        fVar.a(str4);
        fVar.a(new b(this, str4, str));
    }

    private void a(String str, int i3) {
        SharedPreferences.Editor editorEdit = this.f15928h.getApplicationContext().getSharedPreferences("geofence", 0).edit();
        editorEdit.putInt(str, i3);
        editorEdit.apply();
    }

    private boolean a(int i3, GeoFence geoFence, int i10) {
        Bundle bundle = new Bundle();
        bundle.putInt("3", i3);
        bundle.putString("2", geoFence.getCustomId());
        bundle.putParcelable("5", geoFence);
        bundle.putInt("4", i10);
        bundle.putString("1", geoFence.getFenceId());
        this.f15926f.setExtrasClassLoader(GeoFence.class.getClassLoader());
        this.f15926f.putExtras(bundle);
        PendingIntent broadcast = PendingIntent.getBroadcast(this.f15928h, this.f15929i, this.f15926f, 201326592);
        this.f15927g = broadcast;
        this.f15929i++;
        try {
            broadcast.send();
            return true;
        } catch (PendingIntent.CanceledException unused) {
            return false;
        }
    }

    private boolean a(String str) {
        return "gcj02".equalsIgnoreCase(str) || "bd09ll".equalsIgnoreCase(str) || "bd09mc".equalsIgnoreCase(str) || "wgs84".equalsIgnoreCase(str);
    }

    public void addGeoFence(String str, String str2, String str3, int i3, String str4) {
        StringBuilder sb2 = this.f15937s;
        D0.c.C(sb2, "[", str, ",", str2);
        sb2.append(",");
        sb2.append(str3);
        sb2.append(",");
        sb2.append(i3);
        androidx.compose.foundation.text.o.B(sb2, ",", str4, "]");
        a("4", b("4") + 1);
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3) || i3 == 0 || TextUtils.isEmpty(str4)) {
            GeoFenceListener geoFenceListener = this.c;
            if (geoFenceListener != null) {
                geoFenceListener.onGeoFenceCreateFinished(null, 8, str4);
                return;
            }
            return;
        }
        if (!o.a(this.f15928h)) {
            GeoFenceListener geoFenceListener2 = this.c;
            if (geoFenceListener2 != null) {
                geoFenceListener2.onGeoFenceCreateFinished(null, 9, str4);
                return;
            }
            return;
        }
        f fVar = new f(this.f15928h, false, this.c, this.f15924d);
        fVar.b(str);
        fVar.d(str3);
        fVar.c(str2);
        fVar.a(i3);
        fVar.a(str4);
        fVar.a(new c(this, str4, str));
    }

    public void addGeoFence(ArrayList<DPoint> arrayList, String str, String str2) {
        D0.c.C(this.f15935q, "[", str, ",", str2);
        if (arrayList != null && !arrayList.isEmpty()) {
            for (DPoint dPoint : arrayList) {
                StringBuilder sb2 = this.f15935q;
                sb2.append(",");
                sb2.append("(");
                sb2.append(dPoint.getLatitude());
                sb2.append(",");
                sb2.append(dPoint.getLongitude());
                sb2.append(")");
            }
        }
        this.f15935q.append("]");
        a("2", b("2") + 1);
        if (arrayList == null || arrayList.size() < 3 || TextUtils.isEmpty(str) || !a(str) || TextUtils.isEmpty(str2)) {
            GeoFenceListener geoFenceListener = this.c;
            if (geoFenceListener != null) {
                geoFenceListener.onGeoFenceCreateFinished(null, 8, str2);
                return;
            }
            return;
        }
        ArrayList<DPoint> arrayList2 = new ArrayList<>();
        Iterator<DPoint> it = arrayList.iterator();
        while (it.hasNext()) {
            BDLocation bDLocationA = a(it.next(), str);
            if (Math.abs(bDLocationA.getLatitude()) > 90.0d || Math.abs(bDLocationA.getLongitude()) > 180.0d) {
                GeoFenceListener geoFenceListener2 = this.c;
                if (geoFenceListener2 != null) {
                    geoFenceListener2.onGeoFenceCreateFinished(null, 8, str2);
                    return;
                }
                return;
            }
            arrayList2.add(new DPoint(bDLocationA.getLatitude(), bDLocationA.getLongitude()));
        }
        Iterator<GeoFence> it2 = this.f15924d.iterator();
        while (true) {
            if (!it2.hasNext()) {
                GeoFence geoFence = new GeoFence();
                geoFence.setPoints(arrayList2);
                geoFence.setFenceType(21);
                geoFence.setActivatesAction(this.f15922a);
                if (!TextUtils.isEmpty(this.f15922a) && this.f15922a.contains("3")) {
                    geoFence.setStayTime(this.f15923b);
                }
                geoFence.setCustomId(str2);
                int i3 = this.j;
                this.j = i3 + 1;
                geoFence.setFenceId(String.valueOf(i3));
                a(geoFence);
                this.f15924d.add(geoFence);
                this.x.put(geoFence.getFenceId(), 2);
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(geoFence);
                GeoFenceListener geoFenceListener3 = this.c;
                if (geoFenceListener3 != null) {
                    geoFenceListener3.onGeoFenceCreateFinished(arrayList3, 7, str2);
                }
                this.f15932n = false;
                a();
                return;
            }
            GeoFence next = it2.next();
            if (next.getType() == 21 && next.getPoints().size() == arrayList2.size()) {
                int i10 = 0;
                for (int i11 = 0; i11 < arrayList2.size() && arrayList2.get(i11).getLatitude() == next.getPoints().get(i11).getLatitude() && arrayList2.get(i11).getLongitude() == next.getPoints().get(i11).getLongitude(); i11++) {
                    i10++;
                }
                if (i10 == arrayList2.size()) {
                    GeoFenceListener geoFenceListener4 = this.c;
                    if (geoFenceListener4 != null) {
                        geoFenceListener4.onGeoFenceCreateFinished(null, 14, str2);
                        return;
                    }
                    return;
                }
            }
        }
    }
}
