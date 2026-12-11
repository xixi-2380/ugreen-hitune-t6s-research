package com.baidu.mapapi.utils;

import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.alibaba.sdk.android.oss.common.OSSHeaders;
import com.baidu.mapapi.CoordType;
import com.baidu.mapapi.SDKInitializer;
import com.baidu.mapapi.common.AppTools;
import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.navi.NaviParaOption;
import com.baidu.mapapi.navi.TruckNaviOption;
import com.baidu.mapapi.utils.poi.DispathcPoiData;
import com.baidu.mapapi.utils.poi.PoiParaOption;
import com.baidu.mapapi.utils.route.RouteParaOption;
import com.baidu.mapframework.open.aidl.IComOpenClient;
import com.baidu.mapsdkplatform.comapi.util.CoordTrans;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.jieli.component.utils.Constants;
import com.quick.qt.analytics.pro.ad;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.eclipse.paho.client.mqttv3.internal.ClientDefaults;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static double f17945A = 0.0d;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private static double f17946B = 0.0d;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private static double f17947C = 0.0d;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private static double f17948D = 0.0d;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private static int f17949E = 0;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private static boolean f17950F = false;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private static String f17951G = null;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private static int f17952H = 0;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private static int f17953I = 0;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private static int f17954J = 0;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private static int f17955K = 0;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private static int f17956L = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static int f17957a = -1;
    private static final String c = "com.baidu.mapapi.utils.b";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static com.baidu.mapframework.open.aidl.a f17959d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static IComOpenClient f17960e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static int f17961f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static String f17962g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static String f17963h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static String f17964i;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static String f17969p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static RouteParaOption.EBusStrategyType f17970q;
    private static Thread x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static int f17976y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static double f17977z;
    private static List<DispathcPoiData> j = new ArrayList();
    private static LatLng k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static LatLng f17965l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static String f17966m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static String f17967n = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static String f17968o = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static String f17971r = null;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static String f17972s = null;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static LatLng f17973t = null;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static int f17974u = 0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static boolean f17975v = false;
    private static boolean w = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static ServiceConnection f17958b = new d();

    private static void g(Context context) {
        Thread thread = x;
        if (thread != null) {
            thread.interrupt();
        }
        StringBuilder sb2 = new StringBuilder("baidumap://map/truck/navigation?location=");
        if (SDKInitializer.getCoordType() == CoordType.GCJ02) {
            f17965l = CoordTrans.gcjToBaidu(f17965l);
        }
        sb2.append(f17965l.latitude);
        sb2.append(",");
        sb2.append(f17965l.longitude);
        sb2.append("&src=");
        sb2.append("sdk_[" + f17962g + "]");
        if (!TextUtils.isEmpty(f17968o)) {
            sb2.append("&viaPoints=");
            sb2.append(f17968o);
        }
        sb2.append("&type=");
        sb2.append(f17969p);
        int i3 = f17976y;
        if (i3 <= 0 || i3 > 4) {
            throw new IllegalArgumentException("BDMapSDKException: truckType Must be between 1 and 4");
        }
        sb2.append("&truck_type=");
        sb2.append(f17976y);
        double d10 = f17977z;
        if (d10 <= 0.0d || d10 > 10.0d) {
            throw new IllegalArgumentException("BDMapSDKException: height Must be between 1 and 10");
        }
        sb2.append("&height=");
        sb2.append(f17977z);
        double d11 = f17945A;
        if (d11 <= 0.0d || d11 > 5.0d) {
            throw new IllegalArgumentException("BDMapSDKException: width Must be between 1 and 5");
        }
        sb2.append("&width=");
        sb2.append(f17945A);
        double d12 = f17946B;
        if (d12 <= 0.0d || d12 > 100.0d) {
            throw new IllegalArgumentException("BDMapSDKException: weight Must be between 1 and 100");
        }
        sb2.append("&weight=");
        sb2.append(f17946B);
        double d13 = f17947C;
        if (d13 <= 0.0d || d13 > 25.0d) {
            throw new IllegalArgumentException("BDMapSDKException: length Must be between 1 and 25");
        }
        sb2.append("&length=");
        sb2.append(f17947C);
        double d14 = f17948D;
        if (d14 >= 0.0d && d14 <= 100.0d) {
            sb2.append("&axle_weight=");
            sb2.append(f17948D);
        }
        int i10 = f17949E;
        if (i10 <= 1 || i10 > 8) {
            throw new IllegalArgumentException("BDMapSDKException: axleCount Must be between 2 and 8");
        }
        sb2.append("&axle_count=");
        sb2.append(f17949E);
        if (f17950F) {
            sb2.append("&is_trailer=1");
        } else {
            sb2.append("&is_trailer=0");
        }
        if (TextUtils.isEmpty(f17951G)) {
            throw new IllegalArgumentException("BDMapSDKException: plateNumber Can not be null");
        }
        if (f17951G.length() != 7 && f17951G.length() != 8) {
            throw new IllegalArgumentException("BDMapSDKException: plateNumber error Please fill in the correct license plate");
        }
        sb2.append("&plate_number=");
        sb2.append(f17951G);
        int i11 = f17952H;
        if (i11 >= 0 && i11 <= 4) {
            sb2.append("&plate_color=");
            sb2.append(f17952H);
        }
        if (f17953I > 0) {
            sb2.append("&displacement=");
            sb2.append(f17953I);
        }
        int i12 = f17954J;
        if (i12 <= 0 || i12 > 4) {
            throw new IllegalArgumentException("BDMapSDKException: powerType Must be between 1 and 4");
        }
        sb2.append("&power_type=");
        sb2.append(f17954J);
        int i13 = f17955K;
        if (i13 < 0 || i13 > 6) {
            throw new IllegalArgumentException("BDMapSDKException: emissionLimit Must be between 0 and 6");
        }
        sb2.append("&emission_limit=");
        sb2.append(f17955K);
        int i14 = f17956L;
        if (i14 <= 0 || i14 > 100) {
            throw new IllegalArgumentException("BDMapSDKException: loadWeight Must be between 1 and 100");
        }
        sb2.append("&load_weight=");
        sb2.append(f17956L);
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(sb2.toString()));
        intent.setFlags(ClientDefaults.MAX_MSG_SIZE);
        context.startActivity(intent);
    }

    private static void h(Context context) {
        Thread thread = x;
        if (thread != null) {
            thread.interrupt();
        }
        StringBuilder sb2 = new StringBuilder("baidumap://map/walknavi?origin=");
        if (SDKInitializer.getCoordType() == CoordType.GCJ02) {
            k = CoordTrans.gcjToBaidu(k);
            f17965l = CoordTrans.gcjToBaidu(f17965l);
        }
        LatLng latLng = k;
        if (latLng == null || f17965l == null) {
            return;
        }
        sb2.append(latLng.latitude);
        sb2.append(",");
        sb2.append(k.longitude);
        sb2.append("&destination=");
        sb2.append(f17965l.latitude);
        sb2.append(",");
        sb2.append(f17965l.longitude);
        sb2.append("&src=");
        sb2.append("sdk_[" + f17962g + "]");
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(sb2.toString()));
        intent.setFlags(ClientDefaults.MAX_MSG_SIZE);
        context.startActivity(intent);
    }

    private static void i(Context context) {
        Thread thread = x;
        if (thread != null) {
            thread.interrupt();
        }
        StringBuilder sb2 = new StringBuilder("baidumap://map/bikenavi?origin=");
        if (SDKInitializer.getCoordType() == CoordType.GCJ02) {
            k = CoordTrans.gcjToBaidu(k);
            f17965l = CoordTrans.gcjToBaidu(f17965l);
        }
        LatLng latLng = k;
        if (latLng == null || f17965l == null) {
            return;
        }
        sb2.append(latLng.latitude);
        sb2.append(",");
        sb2.append(k.longitude);
        sb2.append("&destination=");
        sb2.append(f17965l.latitude);
        sb2.append(",");
        sb2.append(f17965l.longitude);
        sb2.append("&src=");
        sb2.append("sdk_[" + f17962g + "]");
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(sb2.toString()));
        intent.setFlags(ClientDefaults.MAX_MSG_SIZE);
        context.startActivity(intent);
    }

    private static void j(Context context) {
        Thread thread = x;
        if (thread != null) {
            thread.interrupt();
        }
        StringBuilder sb2 = new StringBuilder("baidumap://map/walknavi?origin=");
        if (SDKInitializer.getCoordType() == CoordType.GCJ02) {
            k = CoordTrans.gcjToBaidu(k);
            f17965l = CoordTrans.gcjToBaidu(f17965l);
        }
        LatLng latLng = k;
        if (latLng == null || f17965l == null) {
            return;
        }
        sb2.append(latLng.latitude);
        sb2.append(",");
        sb2.append(k.longitude);
        sb2.append("&destination=");
        sb2.append(f17965l.latitude);
        sb2.append(",");
        sb2.append(f17965l.longitude);
        sb2.append("&mode=walking_ar&src=");
        sb2.append("sdk_[" + f17962g + "]");
        Log.e("test", sb2.toString());
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(sb2.toString()));
        intent.setFlags(ClientDefaults.MAX_MSG_SIZE);
        context.startActivity(intent);
    }

    private static boolean k() {
        try {
            String str = c;
            Log.d(str, "callDispatchTakeOutRouteNavi");
            String strA = f17960e.a("map.android.baidu.mainmap");
            if (strA == null) {
                Log.d(str, "callDispatchTakeOut com not found");
                return false;
            }
            Bundle bundle = new Bundle();
            bundle.putString("target", "walknavi_page");
            Bundle bundle2 = new Bundle();
            bundle2.putString("coord_type", "bd09ll");
            StringBuffer stringBuffer = new StringBuffer();
            if (f17966m != null) {
                stringBuffer.append("name:" + f17966m + "|");
            }
            CoordType coordType = SDKInitializer.getCoordType();
            CoordType coordType2 = CoordType.GCJ02;
            if (coordType == coordType2) {
                k = CoordTrans.gcjToBaidu(k);
            }
            stringBuffer.append(String.format("latlng:%f,%f", Double.valueOf(k.latitude), Double.valueOf(k.longitude)));
            StringBuffer stringBuffer2 = new StringBuffer();
            if (f17967n != null) {
                stringBuffer2.append("name:" + f17967n + "|");
            }
            if (SDKInitializer.getCoordType() == coordType2) {
                f17965l = CoordTrans.gcjToBaidu(f17965l);
            }
            stringBuffer2.append(String.format("latlng:%f,%f", Double.valueOf(f17965l.latitude), Double.valueOf(f17965l.longitude)));
            bundle2.putString(OSSHeaders.ORIGIN, stringBuffer.toString());
            bundle2.putString(RtspHeaders.Values.DESTINATION, stringBuffer2.toString());
            bundle.putBundle("base_params", bundle2);
            Bundle bundle3 = new Bundle();
            bundle3.putString("launch_from", "sdk_[" + f17962g + "]");
            bundle.putBundle("ext_params", bundle3);
            return f17960e.a("map.android.baidu.mainmap", strA, bundle);
        } catch (Exception e10) {
            Log.d(c, "callDispatchTakeOut exception", e10);
            return false;
        }
    }

    private static boolean l() {
        try {
            String str = c;
            Log.d(str, "callDispatchTakeOutRouteRidingNavi");
            String strA = f17960e.a("map.android.baidu.mainmap");
            if (strA == null) {
                Log.d(str, "callDispatchTakeOut com not found");
                return false;
            }
            Bundle bundle = new Bundle();
            bundle.putString("target", "bikenavi_page");
            Bundle bundle2 = new Bundle();
            bundle2.putString("coord_type", "bd09ll");
            StringBuffer stringBuffer = new StringBuffer();
            if (f17966m != null) {
                stringBuffer.append("name:" + f17966m + "|");
            }
            CoordType coordType = SDKInitializer.getCoordType();
            CoordType coordType2 = CoordType.GCJ02;
            if (coordType == coordType2) {
                k = CoordTrans.gcjToBaidu(k);
            }
            stringBuffer.append(String.format("latlng:%f,%f", Double.valueOf(k.latitude), Double.valueOf(k.longitude)));
            StringBuffer stringBuffer2 = new StringBuffer();
            if (f17967n != null) {
                stringBuffer2.append("name:" + f17967n + "|");
            }
            if (SDKInitializer.getCoordType() == coordType2) {
                f17965l = CoordTrans.gcjToBaidu(f17965l);
            }
            stringBuffer2.append(String.format("latlng:%f,%f", Double.valueOf(f17965l.latitude), Double.valueOf(f17965l.longitude)));
            bundle2.putString(OSSHeaders.ORIGIN, stringBuffer.toString());
            bundle2.putString(RtspHeaders.Values.DESTINATION, stringBuffer2.toString());
            bundle.putBundle("base_params", bundle2);
            Bundle bundle3 = new Bundle();
            bundle3.putString("launch_from", "sdk_[" + f17962g + "]");
            bundle.putBundle("ext_params", bundle3);
            return f17960e.a("map.android.baidu.mainmap", strA, bundle);
        } catch (RemoteException e10) {
            Log.d(c, "callDispatchTakeOut exception", e10);
            return false;
        }
    }

    private static boolean m() {
        try {
            String str = c;
            Log.d(str, "callDispatchTakeOutPoiNearbySearch");
            String strA = f17960e.a("map.android.baidu.mainmap");
            if (strA == null) {
                Log.d(str, "callDispatchTakeOut com not found");
                return false;
            }
            Bundle bundle = new Bundle();
            bundle.putString("target", "poi_search_page");
            Bundle bundle2 = new Bundle();
            String str2 = f17972s;
            if (str2 != null) {
                bundle2.putString("search_key", str2);
            } else {
                bundle2.putString("search_key", "");
            }
            LatLng latLng = f17973t;
            if (latLng != null) {
                bundle2.putInt("center_pt_x", (int) CoordUtil.ll2mc(latLng).getLongitudeE6());
                bundle2.putInt("center_pt_y", (int) CoordUtil.ll2mc(f17973t).getLatitudeE6());
            } else {
                bundle2.putString("search_key", "");
            }
            int i3 = f17974u;
            if (i3 != 0) {
                bundle2.putInt("search_radius", i3);
            } else {
                bundle2.putInt("search_radius", 1000);
            }
            bundle2.putBoolean("is_direct_search", true);
            bundle2.putBoolean("is_direct_area_search", true);
            bundle.putBundle("base_params", bundle2);
            Bundle bundle3 = new Bundle();
            bundle3.putString("launch_from", "sdk_[" + f17962g + "]");
            bundle.putBundle("ext_params", bundle3);
            return f17960e.a("map.android.baidu.mainmap", strA, bundle);
        } catch (RemoteException e10) {
            Log.d(c, "callDispatchTakeOut exception", e10);
            return false;
        }
    }

    private static void c(Context context, int i3) {
        Thread thread = x;
        if (thread != null) {
            thread.interrupt();
        }
        if (i3 == 101) {
            i3 = 3;
        }
        if (i3 == 102) {
            i3 = 4;
        }
        String[] strArr = {"driving", "transit", "walking", "neweng", "truck"};
        StringBuilder sb2 = new StringBuilder("baidumap://map/direction?origin=");
        if (k != null && SDKInitializer.getCoordType() == CoordType.GCJ02) {
            k = CoordTrans.gcjToBaidu(k);
        }
        if (!TextUtils.isEmpty(f17966m) && k != null) {
            sb2.append("name:");
            sb2.append(f17966m);
            sb2.append("|latlng:");
            sb2.append(k.latitude);
            sb2.append(",");
            sb2.append(k.longitude);
        } else if (TextUtils.isEmpty(f17966m)) {
            LatLng latLng = k;
            if (latLng != null) {
                sb2.append(latLng.latitude);
                sb2.append(",");
                sb2.append(k.longitude);
            }
        } else {
            sb2.append(f17966m);
        }
        sb2.append("&destination=");
        if (f17965l != null && SDKInitializer.getCoordType() == CoordType.GCJ02) {
            f17965l = CoordTrans.gcjToBaidu(f17965l);
        }
        if (!TextUtils.isEmpty(f17967n) && f17965l != null) {
            sb2.append("name:");
            sb2.append(f17967n);
            sb2.append("|latlng:");
            sb2.append(f17965l.latitude);
            sb2.append(",");
            sb2.append(f17965l.longitude);
        } else if (TextUtils.isEmpty(f17967n)) {
            LatLng latLng2 = f17965l;
            if (latLng2 != null) {
                sb2.append(latLng2.latitude);
                sb2.append(",");
                sb2.append(f17965l.longitude);
            }
        } else {
            sb2.append(f17967n);
        }
        sb2.append("&mode=");
        sb2.append(strArr[i3]);
        sb2.append("&target=1&src=");
        sb2.append("sdk_[" + f17962g + "]");
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(sb2.toString()));
        intent.setFlags(ClientDefaults.MAX_MSG_SIZE);
        context.startActivity(intent);
    }

    private static void d(Context context) {
        Thread thread = x;
        if (thread != null) {
            thread.interrupt();
        }
        StringBuilder sb2 = new StringBuilder("baidumap://map/nearbysearch?center=");
        if (SDKInitializer.getCoordType() == CoordType.GCJ02) {
            f17973t = CoordTrans.gcjToBaidu(f17973t);
        }
        sb2.append(f17973t.latitude);
        sb2.append(",");
        sb2.append(f17973t.longitude);
        sb2.append("&query=");
        sb2.append(f17972s);
        sb2.append("&radius=");
        sb2.append(f17974u);
        sb2.append("&src=");
        sb2.append("sdk_[" + f17962g + "]");
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(sb2.toString()));
        intent.setFlags(ClientDefaults.MAX_MSG_SIZE);
        context.startActivity(intent);
    }

    private static void e(Context context) {
        Thread thread = x;
        if (thread != null) {
            thread.interrupt();
        }
        StringBuilder sb2 = new StringBuilder("baidumap://map/navi?origin=");
        if (SDKInitializer.getCoordType() == CoordType.GCJ02) {
            k = CoordTrans.gcjToBaidu(k);
            f17965l = CoordTrans.gcjToBaidu(f17965l);
        }
        sb2.append(k.latitude);
        sb2.append(",");
        sb2.append(k.longitude);
        sb2.append("&location=");
        sb2.append(f17965l.latitude);
        sb2.append(",");
        sb2.append(f17965l.longitude);
        sb2.append("&src=");
        sb2.append("sdk_[" + f17962g + "]");
        if (!TextUtils.isEmpty(f17968o)) {
            sb2.append("&viaPoints=");
            sb2.append(f17968o);
        }
        sb2.append("&type=");
        sb2.append(f17969p);
        sb2.append("&mode=driving");
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(sb2.toString()));
        intent.setFlags(ClientDefaults.MAX_MSG_SIZE);
        context.startActivity(intent);
    }

    private static void f(Context context) {
        Thread thread = x;
        if (thread != null) {
            thread.interrupt();
        }
        StringBuilder sb2 = new StringBuilder("baidumap://map/navi?origin=");
        if (SDKInitializer.getCoordType() == CoordType.GCJ02) {
            k = CoordTrans.gcjToBaidu(k);
            f17965l = CoordTrans.gcjToBaidu(f17965l);
        }
        sb2.append(k.latitude);
        sb2.append(",");
        sb2.append(k.longitude);
        sb2.append("&location=");
        sb2.append(f17965l.latitude);
        sb2.append(",");
        sb2.append(f17965l.longitude);
        sb2.append("&src=");
        sb2.append("sdk_[" + f17962g + "]");
        if (!TextUtils.isEmpty(f17968o)) {
            sb2.append("&viaPoints=");
            sb2.append(f17968o);
        }
        sb2.append("&type=");
        sb2.append(f17969p);
        sb2.append("&mode=neweng");
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(sb2.toString()));
        intent.setFlags(ClientDefaults.MAX_MSG_SIZE);
        context.startActivity(intent);
    }

    private static void b(Context context, int i3) {
        Intent intent = new Intent();
        String strA = a();
        if (strA == null) {
            return;
        }
        intent.putExtra("api_token", strA);
        intent.setAction("com.baidu.map.action.OPEN_SERVICE");
        intent.setPackage(Constants.PACKAGE_NAME_MAP_BAIDU);
        if (i3 != 9) {
            w = context.bindService(intent, f17958b, 1);
        }
        if (w) {
            Thread thread = new Thread(new f(context, i3));
            x = thread;
            thread.setDaemon(true);
            x.start();
            return;
        }
        Log.e("baidumapsdk", "bind service failed，call openapi");
        a(i3, context);
    }

    public static String a() {
        return AppTools.getBaiduMapToken();
    }

    public static void a(Context context) {
        if (w) {
            context.unbindService(f17958b);
            w = false;
        }
    }

    public static boolean a(RouteParaOption routeParaOption, Context context, int i3) {
        b(routeParaOption, context, i3);
        return a(context, i3);
    }

    public static boolean a(PoiParaOption poiParaOption, Context context, int i3) {
        b(poiParaOption, context, i3);
        return a(context, i3);
    }

    public static boolean a(NaviParaOption naviParaOption, Context context, int i3) {
        b(naviParaOption, context, i3);
        return a(context, i3);
    }

    public static boolean a(List<DispathcPoiData> list, Context context, int i3) {
        a(list, context);
        return a(context, i3);
    }

    private static void b(RouteParaOption routeParaOption, Context context, int i3) {
        f17966m = null;
        k = null;
        f17967n = null;
        f17965l = null;
        f17962g = context.getPackageName();
        if (routeParaOption.getStartPoint() != null) {
            k = routeParaOption.getStartPoint();
        }
        if (routeParaOption.getEndPoint() != null) {
            f17965l = routeParaOption.getEndPoint();
        }
        if (routeParaOption.getStartName() != null) {
            f17966m = routeParaOption.getStartName();
        }
        if (routeParaOption.getEndName() != null) {
            f17967n = routeParaOption.getEndName();
        }
        if (routeParaOption.getBusStrategyType() != null) {
            f17970q = routeParaOption.getBusStrategyType();
        }
        if (i3 == 0) {
            f17961f = 0;
            return;
        }
        if (i3 == 1) {
            f17961f = 1;
            return;
        }
        if (i3 == 2) {
            f17961f = 2;
        } else if (i3 == 101) {
            f17961f = 101;
        } else {
            if (i3 != 102) {
                return;
            }
            f17961f = 102;
        }
    }

    public static boolean a(Context context, int i3) {
        try {
            if (!com.baidu.platform.comapi.d.a.a(context)) {
                Log.d(c, "package sign verify failed");
                return false;
            }
            f17975v = false;
            switch (i3) {
                case 0:
                    f17957a = 0;
                    break;
                case 1:
                    f17957a = 1;
                    break;
                case 2:
                    f17957a = 2;
                    break;
                case 3:
                    f17957a = 3;
                    break;
                case 4:
                    f17957a = 4;
                    break;
                case 5:
                    f17957a = 5;
                    break;
                case 6:
                    f17957a = 6;
                    break;
                case 7:
                    f17957a = 7;
                    break;
                case 8:
                    f17957a = 8;
                    break;
                case 9:
                    f17957a = 9;
                    break;
                default:
                    switch (i3) {
                        case 101:
                            f17957a = 101;
                            break;
                        case 102:
                            f17957a = 102;
                            break;
                        case 103:
                            f17957a = 103;
                            break;
                        case 104:
                            f17957a = 104;
                            break;
                    }
                    break;
            }
            if (i3 == 9) {
                w = false;
            }
            com.baidu.mapframework.open.aidl.a aVar = f17959d;
            if (aVar != null && w) {
                if (f17960e != null) {
                    f17975v = true;
                    return a(i3);
                }
                aVar.a(new c(i3));
            } else {
                b(context, i3);
            }
            return true;
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    private static boolean h() {
        try {
            String str = c;
            Log.d(str, "callDispatchTakeOutPoiDetials");
            String strA = f17960e.a("map.android.baidu.mainmap");
            if (strA != null) {
                Bundle bundle = new Bundle();
                bundle.putString("target", "request_poi_detail_page");
                Bundle bundle2 = new Bundle();
                String str2 = f17971r;
                if (str2 != null) {
                    bundle2.putString("uid", str2);
                } else {
                    bundle2.putString("uid", "");
                }
                bundle.putBundle("base_params", bundle2);
                Bundle bundle3 = new Bundle();
                bundle3.putString("launch_from", "sdk_[" + f17962g + "]");
                bundle.putBundle("ext_params", bundle3);
                return f17960e.a("map.android.baidu.mainmap", strA, bundle);
            }
            Log.d(str, "callDispatchTakeOut com not found");
            return false;
        } catch (RemoteException e10) {
            Log.d(c, "callDispatchTakeOut exception", e10);
            return false;
        }
    }

    private static boolean i() {
        List<DispathcPoiData> list = j;
        if (list != null && list.size() > 0) {
            try {
                String str = c;
                Log.d(str, "callDispatchPoiToBaiduMap");
                String strA = f17960e.a("map.android.baidu.mainmap");
                if (strA != null) {
                    Bundle bundle = new Bundle();
                    bundle.putString("target", "favorite_page");
                    Bundle bundle2 = new Bundle();
                    JSONArray jSONArray = new JSONArray();
                    int i3 = 0;
                    for (int i10 = 0; i10 < j.size(); i10++) {
                        if (j.get(i10).name != null && !j.get(i10).name.equals("") && j.get(i10).pt != null) {
                            JSONObject jSONObject = new JSONObject();
                            try {
                                jSONObject.put("name", j.get(i10).name);
                                GeoPoint geoPointLl2mc = CoordUtil.ll2mc(j.get(i10).pt);
                                jSONObject.put(MapBundleKey.MapObjKey.OBJ_SL_PTX, geoPointLl2mc.getLongitudeE6());
                                jSONObject.put(MapBundleKey.MapObjKey.OBJ_SL_PTY, geoPointLl2mc.getLatitudeE6());
                                jSONObject.put("addr", j.get(i10).addr);
                                jSONObject.put("uid", j.get(i10).uid);
                                i3++;
                                jSONArray.put(jSONObject);
                            } catch (JSONException e10) {
                                e10.printStackTrace();
                            }
                        }
                    }
                    if (i3 == 0) {
                        return false;
                    }
                    bundle2.putString("data", jSONArray.toString());
                    bundle2.putString("from", f17963h);
                    bundle2.putString("pkg", f17962g);
                    bundle2.putString("cls", f17964i);
                    bundle2.putInt("count", i3);
                    bundle.putBundle("base_params", bundle2);
                    Bundle bundle3 = new Bundle();
                    bundle3.putString("launch_from", "sdk_[" + f17962g + "]");
                    bundle.putBundle("ext_params", bundle3);
                    return f17960e.a("map.android.baidu.mainmap", strA, bundle);
                }
                Log.d(str, "callDispatchPoiToBaiduMap com not found");
            } catch (RemoteException e11) {
                Log.d(c, "callDispatchPoiToBaiduMap exception", e11);
            }
        }
        return false;
    }

    private static boolean j() {
        try {
            String str = c;
            Log.d(str, "callDispatchTakeOutRouteNavi");
            String strA = f17960e.a("map.android.baidu.mainmap");
            if (strA != null) {
                Bundle bundle = new Bundle();
                bundle.putString("target", "navigation_page");
                Bundle bundle2 = new Bundle();
                bundle2.putString("coord_type", "bd09ll");
                StringBuffer stringBuffer = new StringBuffer();
                if (f17966m != null) {
                    stringBuffer.append("name:" + f17966m + "|");
                }
                CoordType coordType = SDKInitializer.getCoordType();
                CoordType coordType2 = CoordType.GCJ02;
                if (coordType == coordType2) {
                    k = CoordTrans.gcjToBaidu(k);
                }
                stringBuffer.append(String.format("latlng:%f,%f", Double.valueOf(k.latitude), Double.valueOf(k.longitude)));
                StringBuffer stringBuffer2 = new StringBuffer();
                if (f17967n != null) {
                    stringBuffer2.append("name:" + f17967n + "|");
                }
                if (SDKInitializer.getCoordType() == coordType2) {
                    f17965l = CoordTrans.gcjToBaidu(f17965l);
                }
                stringBuffer2.append(String.format("latlng:%f,%f", Double.valueOf(f17965l.latitude), Double.valueOf(f17965l.longitude)));
                bundle2.putString(OSSHeaders.ORIGIN, stringBuffer.toString());
                bundle2.putString(RtspHeaders.Values.DESTINATION, stringBuffer2.toString());
                if (!TextUtils.isEmpty(f17968o)) {
                    bundle2.putString("viaPoints", f17968o);
                }
                if (!TextUtils.isEmpty(f17969p)) {
                    bundle2.putString("type", f17969p);
                }
                bundle.putBundle("base_params", bundle2);
                Bundle bundle3 = new Bundle();
                bundle3.putString("launch_from", "sdk_[" + f17962g + "]");
                bundle.putBundle("ext_params", bundle3);
                return f17960e.a("map.android.baidu.mainmap", strA, bundle);
            }
            Log.d(str, "callDispatchTakeOut com not found");
            return false;
        } catch (RemoteException e10) {
            Log.d(c, "callDispatchTakeOut exception", e10);
            return false;
        }
    }

    private static void b(PoiParaOption poiParaOption, Context context, int i3) {
        f17971r = null;
        f17972s = null;
        f17973t = null;
        f17974u = 0;
        f17962g = context.getPackageName();
        if (poiParaOption.getUid() != null) {
            f17971r = poiParaOption.getUid();
        }
        if (poiParaOption.getKey() != null) {
            f17972s = poiParaOption.getKey();
        }
        if (poiParaOption.getCenter() != null) {
            f17973t = poiParaOption.getCenter();
        }
        if (poiParaOption.getRadius() != 0) {
            f17974u = poiParaOption.getRadius();
        }
    }

    private static void c(Context context) {
        Thread thread = x;
        if (thread != null) {
            thread.interrupt();
        }
        StringBuilder sb2 = new StringBuilder("baidumap://map/place/detail?uid=");
        sb2.append(f17971r);
        sb2.append("&show_type=detail_page&src=");
        sb2.append("sdk_[" + f17962g + "]");
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(sb2.toString()));
        intent.setFlags(ClientDefaults.MAX_MSG_SIZE);
        context.startActivity(intent);
    }

    public static boolean a(int i3) {
        if (i3 != 101 && i3 != 102) {
            switch (i3) {
                case 0:
                case 1:
                case 2:
                    break;
                case 3:
                    return h();
                case 4:
                    return m();
                case 5:
                    return j();
                case 6:
                    return i();
                case 7:
                    return k();
                case 8:
                    return l();
                default:
                    return false;
            }
        }
        return g();
    }

    public static void a(int i3, Context context) {
        if (i3 != 0 && i3 != 1 && i3 != 2) {
            if (i3 == 3) {
                c(context);
                return;
            }
            if (i3 == 4) {
                d(context);
                return;
            }
            if (i3 == 5) {
                e(context);
                return;
            }
            if (i3 == 7) {
                h(context);
                return;
            }
            if (i3 == 8) {
                i(context);
                return;
            }
            if (i3 != 9) {
                switch (i3) {
                    case 103:
                        f(context);
                        break;
                    case 104:
                        g(context);
                        break;
                }
                return;
            }
            j(context);
            return;
        }
        c(context, i3);
    }

    private static void b(NaviParaOption naviParaOption, Context context, int i3) {
        f17962g = context.getPackageName();
        f17966m = null;
        k = null;
        f17967n = null;
        f17965l = null;
        f17968o = null;
        if (naviParaOption.getStartPoint() != null) {
            k = naviParaOption.getStartPoint();
        }
        if (naviParaOption.getEndPoint() != null) {
            f17965l = naviParaOption.getEndPoint();
        }
        if (naviParaOption.getStartName() != null) {
            f17966m = naviParaOption.getStartName();
        }
        if (naviParaOption.getEndName() != null) {
            f17967n = naviParaOption.getEndName();
        }
        if (naviParaOption.getNaviRoutePolicy() != null) {
            f17969p = naviParaOption.getNaviRoutePolicy();
        }
        JSONArray wayPoint = naviParaOption.getWayPoint();
        if (wayPoint != null) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("viaPoints", wayPoint);
                try {
                    f17968o = URLEncoder.encode(jSONObject.toString(), "utf-8");
                } catch (UnsupportedEncodingException e10) {
                    e10.printStackTrace();
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        if (naviParaOption instanceof TruckNaviOption) {
            a((TruckNaviOption) naviParaOption);
        }
    }

    private static void a(TruckNaviOption truckNaviOption) {
        f17976y = 0;
        f17977z = 0.0d;
        f17945A = 0.0d;
        f17946B = 0.0d;
        f17947C = 0.0d;
        f17948D = 0.0d;
        f17949E = 0;
        f17950F = false;
        f17951G = null;
        f17952H = 0;
        f17953I = 0;
        f17954J = 0;
        f17955K = 0;
        f17956L = 0;
        if (truckNaviOption.getNaviRoutePolicy() != null) {
            f17969p = truckNaviOption.getNaviRoutePolicy();
        }
        JSONArray wayPoint = truckNaviOption.getWayPoint();
        if (wayPoint != null) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("viaPoints", wayPoint);
                try {
                    f17968o = URLEncoder.encode(jSONObject.toString(), "utf-8");
                } catch (UnsupportedEncodingException e10) {
                    e10.printStackTrace();
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        f17976y = truckNaviOption.getTruckType();
        f17977z = truckNaviOption.getHeight();
        f17945A = truckNaviOption.getWidth();
        f17946B = truckNaviOption.getWeight();
        f17947C = truckNaviOption.getLength();
        f17948D = truckNaviOption.getAxleWeight();
        f17949E = truckNaviOption.getAxleCount();
        f17950F = truckNaviOption.getIsTrailer();
        f17951G = truckNaviOption.getPlateNumber();
        f17952H = truckNaviOption.getPlateColor();
        f17953I = truckNaviOption.getDisplacement();
        f17954J = truckNaviOption.getPowerType();
        f17955K = truckNaviOption.getEmissionLimit();
        f17956L = truckNaviOption.getLoadWeight();
    }

    private static boolean g() {
        try {
            String str = c;
            Log.d(str, "callDispatchTakeOutRoute");
            String strA = f17960e.a("map.android.baidu.mainmap");
            if (strA != null) {
                Bundle bundle = new Bundle();
                bundle.putString("target", "route_search_page");
                Bundle bundle2 = new Bundle();
                if (f17961f == 102) {
                    f17961f = 7;
                }
                bundle2.putInt("route_type", f17961f);
                bundle2.putInt("bus_strategy", f17970q.ordinal());
                bundle2.putInt("cross_city_bus_strategy", 5);
                if (k != null) {
                    bundle2.putInt(ad.f23941a, 1);
                    bundle2.putInt("start_longitude", (int) CoordUtil.ll2mc(k).getLongitudeE6());
                    bundle2.putInt("start_latitude", (int) CoordUtil.ll2mc(k).getLatitudeE6());
                } else {
                    bundle2.putInt(ad.f23941a, 2);
                    bundle2.putInt("start_longitude", 0);
                    bundle2.putInt("start_latitude", 0);
                }
                String str2 = f17966m;
                if (str2 != null) {
                    bundle2.putString("start_keyword", str2);
                } else {
                    bundle2.putString("start_keyword", "地图上的点");
                }
                bundle2.putString("start_uid", "");
                if (f17965l != null) {
                    bundle2.putInt("end_type", 1);
                    bundle2.putInt("end_longitude", (int) CoordUtil.ll2mc(f17965l).getLongitudeE6());
                    bundle2.putInt("end_latitude", (int) CoordUtil.ll2mc(f17965l).getLatitudeE6());
                } else {
                    bundle2.putInt("end_type", 2);
                    bundle2.putInt("end_longitude", 0);
                    bundle2.putInt("end_latitude", 0);
                }
                String str3 = f17967n;
                if (str3 != null) {
                    bundle2.putString("end_keyword", str3);
                } else {
                    bundle2.putString("end_keyword", "地图上的点");
                }
                bundle2.putString("end_uid", "");
                bundle.putBundle("base_params", bundle2);
                Bundle bundle3 = new Bundle();
                bundle3.putString("launch_from", "sdk_[" + f17962g + "]");
                bundle.putBundle("ext_params", bundle3);
                return f17960e.a("map.android.baidu.mainmap", strA, bundle);
            }
            Log.d(str, "callDispatchTakeOut com not found");
            return false;
        } catch (RemoteException e10) {
            Log.d(c, "callDispatchTakeOut exception", e10);
        }
    }

    public static String b(Context context) {
        PackageManager packageManager;
        ApplicationInfo applicationInfo = null;
        try {
            packageManager = context.getPackageManager();
            try {
                applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), 0);
            } catch (PackageManager.NameNotFoundException unused) {
            }
        } catch (PackageManager.NameNotFoundException unused2) {
            packageManager = null;
        }
        return (String) packageManager.getApplicationLabel(applicationInfo);
    }

    private static void a(List<DispathcPoiData> list, Context context) {
        f17962g = context.getPackageName();
        f17963h = b(context);
        f17964i = "";
        List<DispathcPoiData> list2 = j;
        if (list2 != null) {
            list2.clear();
        }
        Iterator<DispathcPoiData> it = list.iterator();
        while (it.hasNext()) {
            j.add(it.next());
        }
    }
}
