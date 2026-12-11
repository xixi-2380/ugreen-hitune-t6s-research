package com.baidu.mapsdkplatform.comapi.map;

import android.os.Handler;
import com.baidu.mapapi.BMapManager;
import com.baidu.mapapi.common.EnvironmentUtilities;
import com.baidu.mapapi.common.SysOSUtil;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.baidu.platform.comjni.map.basemap.AppBaseMap;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f18243a = "o";
    private static o c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private AppBaseMap f18244b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private t f18245d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Handler f18246e;

    private o() {
    }

    private void g() {
        h();
        this.f18245d = new t();
        p pVar = new p(this);
        this.f18246e = pVar;
        MessageCenter.registMessage(65289, pVar);
    }

    private void h() {
        EnvironmentUtilities.initAppDirectory(BMapManager.getContext());
        AppBaseMap appBaseMap = new AppBaseMap();
        this.f18244b = appBaseMap;
        appBaseMap.Create();
        String moduleFileName = SysOSUtil.getModuleFileName();
        String appSDCardPath = EnvironmentUtilities.getAppSDCardPath();
        String appCachePath = EnvironmentUtilities.getAppCachePath();
        String appSecondCachePath = EnvironmentUtilities.getAppSecondCachePath();
        int mapTmpStgMax = EnvironmentUtilities.getMapTmpStgMax();
        int domTmpStgMax = EnvironmentUtilities.getDomTmpStgMax();
        int itsTmpStgMax = EnvironmentUtilities.getItsTmpStgMax();
        int ssgTmpStgMax = EnvironmentUtilities.getSsgTmpStgMax();
        String str = com.baidu.platform.comapi.util.SysOSUtil.getInstance().getDensityDPI() >= 180 ? "/h/" : "/l/";
        String strM = androidx.compose.foundation.text.o.m(moduleFileName, "/cfg");
        String strM2 = androidx.compose.foundation.text.o.m(appSDCardPath, "/vmp");
        String strM3 = androidx.compose.foundation.text.o.m(strM, "/a/");
        String strM4 = androidx.compose.foundation.text.o.m(strM, "/a/");
        this.f18244b.Init(strM3, androidx.compose.foundation.text.o.m(strM, "/idrres/"), androidx.compose.foundation.text.o.m(strM2, str), androidx.compose.foundation.text.o.m(appCachePath, "/tmp/"), androidx.compose.foundation.text.o.m(appSecondCachePath, "/tmp/"), androidx.compose.foundation.text.o.m(strM2, str), strM4, com.baidu.platform.comapi.util.SysOSUtil.getInstance().getScreenWidth(), com.baidu.platform.comapi.util.SysOSUtil.getInstance().getScreenHeight(), com.baidu.platform.comapi.util.SysOSUtil.getInstance().getDensityDPI(), mapTmpStgMax, domTmpStgMax, itsTmpStgMax, ssgTmpStgMax, false, false);
        this.f18244b.OnResume();
    }

    public void b() {
        MessageCenter.unregistMessage(65289, this.f18246e);
        this.f18244b.releaseFromOfflineMap();
        c = null;
    }

    public boolean c(int i3) {
        AppBaseMap appBaseMap = this.f18244b;
        if (appBaseMap == null || i3 < 0) {
            return false;
        }
        return appBaseMap.OnRecordSuspend(i3, false, 0);
    }

    public boolean d(int i3) {
        AppBaseMap appBaseMap = this.f18244b;
        if (appBaseMap == null) {
            return false;
        }
        return appBaseMap.OnRecordSuspend(0, true, i3);
    }

    public boolean e(int i3) {
        AppBaseMap appBaseMap = this.f18244b;
        if (appBaseMap == null || i3 < 0) {
            return false;
        }
        return appBaseMap.OnRecordRemove(i3, false);
    }

    public static o a() {
        if (c == null) {
            o oVar = new o();
            c = oVar;
            oVar.g();
        }
        return c;
    }

    public boolean f(int i3) {
        AppBaseMap appBaseMap = this.f18244b;
        if (appBaseMap == null || i3 < 0) {
            return false;
        }
        if (i3 <= 2000 || i3 == 2912 || i3 == 2911 || i3 == 9000) {
            return appBaseMap.OnRecordReload(i3, false);
        }
        return false;
    }

    public ArrayList<n> c() {
        ArrayList<n> arrayList;
        ArrayList<n> arrayList2;
        AppBaseMap appBaseMap = this.f18244b;
        ArrayList<n> arrayList3 = null;
        if (appBaseMap == null) {
            return null;
        }
        String strOnHotcityGet = appBaseMap.OnHotcityGet();
        ArrayList<n> arrayList4 = new ArrayList<>();
        try {
            JSONArray jSONArrayOptJSONArray = new JSONObject(strOnHotcityGet).optJSONArray("dataset");
            if (jSONArrayOptJSONArray == null) {
                return null;
            }
            int i3 = 0;
            while (i3 < jSONArrayOptJSONArray.length()) {
                n nVar = new n();
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i3);
                nVar.f18239a = jSONObjectOptJSONObject.optInt("id");
                nVar.f18240b = jSONObjectOptJSONObject.optString("name");
                nVar.c = jSONObjectOptJSONObject.optInt("mapsize");
                nVar.f18241d = jSONObjectOptJSONObject.optInt(MapBundleKey.OfflineMapKey.OFFLINE_CITY_TYPE);
                if (jSONObjectOptJSONObject.has(MapBundleKey.OfflineMapKey.OFFLINE_CHILD)) {
                    JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray(MapBundleKey.OfflineMapKey.OFFLINE_CHILD);
                    ArrayList<n> arrayList5 = new ArrayList<>();
                    int i10 = 0;
                    while (i10 < jSONArrayOptJSONArray2.length()) {
                        n nVar2 = new n();
                        arrayList = arrayList3;
                        try {
                            JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray2.optJSONObject(i10);
                            nVar2.f18239a = jSONObjectOptJSONObject2.optInt("id");
                            nVar2.f18240b = jSONObjectOptJSONObject2.optString("name");
                            nVar2.c = jSONObjectOptJSONObject2.optInt("mapsize");
                            nVar2.f18241d = jSONObjectOptJSONObject2.optInt(MapBundleKey.OfflineMapKey.OFFLINE_CITY_TYPE);
                            arrayList5.add(nVar2);
                            i10++;
                            arrayList3 = arrayList;
                        } catch (JSONException e10) {
                            e = e10;
                        }
                    }
                    arrayList2 = arrayList3;
                    nVar.a(arrayList5);
                } else {
                    arrayList2 = arrayList3;
                }
                arrayList4.add(nVar);
                i3++;
                arrayList3 = arrayList2;
            }
            return arrayList4;
        } catch (JSONException e11) {
            e = e11;
            arrayList = arrayList3;
        }
        e.printStackTrace();
        return arrayList;
    }

    public ArrayList<n> d() {
        ArrayList<n> arrayList;
        AppBaseMap appBaseMap = this.f18244b;
        ArrayList<n> arrayList2 = null;
        if (appBaseMap == null) {
            return null;
        }
        String strOnSchcityGet = appBaseMap.OnSchcityGet("");
        ArrayList<n> arrayList3 = new ArrayList<>();
        try {
            JSONArray jSONArrayOptJSONArray = new JSONObject(strOnSchcityGet).optJSONArray("dataset");
            if (jSONArrayOptJSONArray == null) {
                return null;
            }
            int i3 = 0;
            while (i3 < jSONArrayOptJSONArray.length()) {
                n nVar = new n();
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i3);
                int iOptInt = jSONObjectOptJSONObject.optInt("id");
                if (iOptInt <= 2000 || iOptInt == 2912 || iOptInt == 2911 || iOptInt == 9000) {
                    nVar.f18239a = iOptInt;
                    nVar.f18240b = jSONObjectOptJSONObject.optString("name");
                    nVar.c = jSONObjectOptJSONObject.optInt("mapsize");
                    nVar.f18241d = jSONObjectOptJSONObject.optInt(MapBundleKey.OfflineMapKey.OFFLINE_CITY_TYPE);
                    if (jSONObjectOptJSONObject.has(MapBundleKey.OfflineMapKey.OFFLINE_CHILD)) {
                        JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray(MapBundleKey.OfflineMapKey.OFFLINE_CHILD);
                        ArrayList<n> arrayList4 = new ArrayList<>();
                        int i10 = 0;
                        while (i10 < jSONArrayOptJSONArray2.length()) {
                            n nVar2 = new n();
                            ArrayList<n> arrayList5 = arrayList2;
                            try {
                                JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray2.optJSONObject(i10);
                                nVar2.f18239a = jSONObjectOptJSONObject2.optInt("id");
                                nVar2.f18240b = jSONObjectOptJSONObject2.optString("name");
                                nVar2.c = jSONObjectOptJSONObject2.optInt("mapsize");
                                nVar2.f18241d = jSONObjectOptJSONObject2.optInt(MapBundleKey.OfflineMapKey.OFFLINE_CITY_TYPE);
                                arrayList4.add(nVar2);
                                i10++;
                                arrayList2 = arrayList5;
                            } catch (JSONException | Exception unused) {
                                return arrayList5;
                            }
                        }
                        arrayList = arrayList2;
                        nVar.a(arrayList4);
                    } else {
                        arrayList = arrayList2;
                    }
                    arrayList3.add(nVar);
                } else {
                    arrayList = arrayList2;
                }
                i3++;
                arrayList2 = arrayList;
            }
            return arrayList3;
        } catch (JSONException unused2) {
            return arrayList2;
        } catch (Exception unused3) {
            return arrayList2;
        }
    }

    public ArrayList<r> e() {
        String strOnRecordGetAll;
        AppBaseMap appBaseMap = this.f18244b;
        if (appBaseMap != null && (strOnRecordGetAll = appBaseMap.OnRecordGetAll()) != null && !strOnRecordGetAll.equals("")) {
            ArrayList<r> arrayList = new ArrayList<>();
            try {
                JSONObject jSONObject = new JSONObject(strOnRecordGetAll);
                if (jSONObject.length() == 0) {
                    return null;
                }
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("dataset");
                for (int i3 = 0; i3 < jSONArrayOptJSONArray.length(); i3++) {
                    r rVar = new r();
                    q qVar = new q();
                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i3);
                    qVar.f18248a = jSONObjectOptJSONObject.optInt("id");
                    qVar.f18249b = jSONObjectOptJSONObject.optString("name");
                    qVar.c = jSONObjectOptJSONObject.optString("pinyin");
                    qVar.f18254h = jSONObjectOptJSONObject.optInt("mapoldsize");
                    qVar.f18255i = jSONObjectOptJSONObject.optInt(MapBundleKey.OfflineMapKey.OFFLINE_RATION);
                    qVar.f18256l = jSONObjectOptJSONObject.optInt("status");
                    qVar.f18253g = new GeoPoint(jSONObjectOptJSONObject.optInt("y"), jSONObjectOptJSONObject.optInt("x"));
                    boolean z10 = true;
                    if (jSONObjectOptJSONObject.optInt(MapBundleKey.OfflineMapKey.OFFLINE_UPDATE) != 1) {
                        z10 = false;
                    }
                    qVar.j = z10;
                    qVar.f18251e = jSONObjectOptJSONObject.optInt(MapBundleKey.OfflineMapKey.OFFLINE_LEVEL);
                    if (qVar.j) {
                        qVar.k = jSONObjectOptJSONObject.optInt("mapsize");
                    } else {
                        qVar.k = 0;
                    }
                    rVar.a(qVar);
                    arrayList.add(rVar);
                }
                return arrayList;
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
        return null;
    }

    public void b(s sVar) {
        t tVar = this.f18245d;
        if (tVar != null) {
            tVar.b(sVar);
        }
    }

    public r g(int i3) {
        String strOnRecordGetAt;
        AppBaseMap appBaseMap = this.f18244b;
        if (appBaseMap != null && i3 >= 0 && (strOnRecordGetAt = appBaseMap.OnRecordGetAt(i3)) != null && !strOnRecordGetAt.equals("")) {
            r rVar = new r();
            q qVar = new q();
            try {
                JSONObject jSONObject = new JSONObject(strOnRecordGetAt);
                if (jSONObject.length() == 0) {
                    return null;
                }
                int iOptInt = jSONObject.optInt("id");
                if (iOptInt > 2000 && iOptInt != 2912 && iOptInt != 2911 && iOptInt != 9000) {
                    return null;
                }
                qVar.f18248a = iOptInt;
                qVar.f18249b = jSONObject.optString("name");
                qVar.c = jSONObject.optString("pinyin");
                qVar.f18250d = jSONObject.optString("headchar");
                qVar.f18254h = jSONObject.optInt("mapoldsize");
                qVar.f18255i = jSONObject.optInt(MapBundleKey.OfflineMapKey.OFFLINE_RATION);
                qVar.f18256l = jSONObject.optInt("status");
                qVar.f18253g = new GeoPoint(jSONObject.optInt("y"), jSONObject.optInt("x"));
                boolean z10 = true;
                if (jSONObject.optInt(MapBundleKey.OfflineMapKey.OFFLINE_UPDATE) != 1) {
                    z10 = false;
                }
                qVar.j = z10;
                qVar.f18251e = jSONObject.optInt(MapBundleKey.OfflineMapKey.OFFLINE_LEVEL);
                if (qVar.j) {
                    qVar.k = jSONObject.optInt("mapsize");
                } else {
                    qVar.k = 0;
                }
                qVar.f18252f = jSONObject.optInt("ver");
                rVar.a(qVar);
                return rVar;
            } catch (JSONException e10) {
                e10.printStackTrace();
            }
        }
        return null;
    }

    public void a(s sVar) {
        t tVar = this.f18245d;
        if (tVar != null) {
            tVar.a(sVar);
        }
    }

    public boolean b(int i3) {
        AppBaseMap appBaseMap = this.f18244b;
        if (appBaseMap == null || i3 < 0) {
            return false;
        }
        if (i3 <= 2000 || i3 == 2912 || i3 == 2911 || i3 == 9000) {
            return appBaseMap.OnRecordStart(i3, false, 0);
        }
        return false;
    }

    public boolean a(int i3) {
        AppBaseMap appBaseMap = this.f18244b;
        if (appBaseMap == null || i3 < 0) {
            return false;
        }
        if (i3 <= 2000 || i3 == 2912 || i3 == 2911 || i3 == 9000) {
            return appBaseMap.OnRecordAdd(i3);
        }
        return false;
    }

    public boolean a(boolean z10, boolean z11) {
        AppBaseMap appBaseMap = this.f18244b;
        if (appBaseMap == null) {
            return false;
        }
        return appBaseMap.OnRecordImport(z10, z11);
    }

    public ArrayList<n> a(String str) {
        AppBaseMap appBaseMap;
        ArrayList<n> arrayList;
        JSONArray jSONArrayOptJSONArray;
        ArrayList<n> arrayList2;
        ArrayList<n> arrayList3 = null;
        if (!str.equals("") && (appBaseMap = this.f18244b) != null) {
            String strOnSchcityGet = appBaseMap.OnSchcityGet(str);
            if (strOnSchcityGet == null || strOnSchcityGet.equals("")) {
                return null;
            }
            ArrayList<n> arrayList4 = new ArrayList<>();
            try {
                JSONObject jSONObject = new JSONObject(strOnSchcityGet);
                if (jSONObject.length() == 0 || (jSONArrayOptJSONArray = jSONObject.optJSONArray("dataset")) == null) {
                    return null;
                }
                int i3 = 0;
                while (i3 < jSONArrayOptJSONArray.length()) {
                    n nVar = new n();
                    JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i3);
                    int iOptInt = jSONObject2.optInt("id");
                    if (iOptInt <= 2000 || iOptInt == 2912 || iOptInt == 2911 || iOptInt == 9000) {
                        nVar.f18239a = iOptInt;
                        nVar.f18240b = jSONObject2.optString("name");
                        nVar.c = jSONObject2.optInt("mapsize");
                        nVar.f18241d = jSONObject2.optInt(MapBundleKey.OfflineMapKey.OFFLINE_CITY_TYPE);
                        if (jSONObject2.has(MapBundleKey.OfflineMapKey.OFFLINE_CHILD)) {
                            JSONArray jSONArrayOptJSONArray2 = jSONObject2.optJSONArray(MapBundleKey.OfflineMapKey.OFFLINE_CHILD);
                            ArrayList<n> arrayList5 = new ArrayList<>();
                            int i10 = 0;
                            while (i10 < jSONArrayOptJSONArray2.length()) {
                                n nVar2 = new n();
                                arrayList = arrayList3;
                                try {
                                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray2.optJSONObject(i10);
                                    nVar2.f18239a = jSONObjectOptJSONObject.optInt("id");
                                    nVar2.f18240b = jSONObjectOptJSONObject.optString("name");
                                    nVar2.c = jSONObjectOptJSONObject.optInt("mapsize");
                                    nVar2.f18241d = jSONObjectOptJSONObject.optInt(MapBundleKey.OfflineMapKey.OFFLINE_CITY_TYPE);
                                    arrayList5.add(nVar2);
                                    i10++;
                                    arrayList3 = arrayList;
                                } catch (JSONException e10) {
                                    e = e10;
                                }
                            }
                            arrayList2 = arrayList3;
                            nVar.a(arrayList5);
                        } else {
                            arrayList2 = arrayList3;
                        }
                        arrayList4.add(nVar);
                    } else {
                        arrayList2 = arrayList3;
                    }
                    i3++;
                    arrayList3 = arrayList2;
                }
                return arrayList4;
            } catch (JSONException e11) {
                e = e11;
                arrayList = arrayList3;
            }
            e.printStackTrace();
            return arrayList;
        }
        return null;
    }
}
