package com.baidu.mapapi.favorite;

import android.util.Log;
import com.baidu.mapapi.BMapManager;
import com.baidu.mapsdkplatform.comapi.favrite.FavSyncPoi;
import com.baidu.mapsdkplatform.comapi.map.j;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class FavoriteManager {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static FavoriteManager f17277a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static com.baidu.mapsdkplatform.comapi.favrite.a f17278b;

    private FavoriteManager() {
    }

    public static FavoriteManager getInstance() {
        if (f17277a == null) {
            f17277a = new FavoriteManager();
        }
        return f17277a;
    }

    public int add(FavoritePoiInfo favoritePoiInfo) {
        if (f17278b == null) {
            Log.e("baidumapsdk", "you may have not call init method!");
            return 0;
        }
        if (favoritePoiInfo == null || favoritePoiInfo.c == null) {
            Log.e("baidumapsdk", "object or pt can not be null!");
            return 0;
        }
        String str = favoritePoiInfo.f17280b;
        if (str == null || str.equals("")) {
            Log.e("baidumapsdk", "poiName can not be null or empty!");
            return -1;
        }
        FavSyncPoi favSyncPoiA = a.a(favoritePoiInfo);
        int iA = f17278b.a(favSyncPoiA.f18116b, favSyncPoiA);
        if (iA == 1) {
            favoritePoiInfo.f17279a = favSyncPoiA.f18115a;
            favoritePoiInfo.f17284g = Long.parseLong(favSyncPoiA.f18121h);
        }
        return iA;
    }

    public boolean clearAllFavPois() {
        com.baidu.mapsdkplatform.comapi.favrite.a aVar = f17278b;
        if (aVar != null) {
            return aVar.c();
        }
        Log.e("baidumapsdk", "you may have not call init method!");
        return false;
    }

    public boolean deleteFavPoi(String str) {
        if (f17278b == null) {
            Log.e("baidumapsdk", "you may have not call init method!");
            return false;
        }
        if (str == null || str.equals("")) {
            return false;
        }
        return f17278b.a(str);
    }

    public void destroy() {
        com.baidu.mapsdkplatform.comapi.favrite.a aVar = f17278b;
        if (aVar != null) {
            aVar.b();
            f17278b = null;
            BMapManager.destroy();
            j.b();
        }
    }

    public List<FavoritePoiInfo> getAllFavPois() {
        JSONArray jSONArrayOptJSONArray;
        com.baidu.mapsdkplatform.comapi.favrite.a aVar = f17278b;
        if (aVar == null) {
            Log.e("baidumapsdk", "you may have not call init method!");
            return null;
        }
        String strF = aVar.f();
        if (strF != null && !strF.equals("")) {
            try {
                JSONObject jSONObject = new JSONObject(strF);
                if (jSONObject.optInt("favpoinum") != 0 && (jSONArrayOptJSONArray = jSONObject.optJSONArray("favcontents")) != null && jSONArrayOptJSONArray.length() > 0) {
                    ArrayList arrayList = new ArrayList();
                    for (int i3 = 0; i3 < jSONArrayOptJSONArray.length(); i3++) {
                        JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i3);
                        if (jSONObject2 != null) {
                            arrayList.add(a.a(jSONObject2));
                        }
                    }
                    return arrayList;
                }
            } catch (JSONException e10) {
                e10.printStackTrace();
            }
        }
        return null;
    }

    public FavoritePoiInfo getFavPoi(String str) {
        FavSyncPoi favSyncPoiB;
        if (f17278b == null) {
            Log.e("baidumapsdk", "you may have not call init method!");
            return null;
        }
        if (str == null || str.equals("") || (favSyncPoiB = f17278b.b(str)) == null) {
            return null;
        }
        return a.a(favSyncPoiB);
    }

    public void init() {
        if (f17278b == null) {
            j.a();
            BMapManager.init();
            f17278b = com.baidu.mapsdkplatform.comapi.favrite.a.a();
        }
    }

    public boolean updateFavPoi(String str, FavoritePoiInfo favoritePoiInfo) {
        if (f17278b == null) {
            Log.e("baidumapsdk", "you may have not call init method!");
            return false;
        }
        if (str != null && !str.equals("") && favoritePoiInfo != null) {
            if (favoritePoiInfo.c == null) {
                Log.e("baidumapsdk", "object or pt can not be null!");
                return false;
            }
            String str2 = favoritePoiInfo.f17280b;
            if (str2 != null && !str2.equals("")) {
                favoritePoiInfo.f17279a = str;
                return f17278b.b(str, a.a(favoritePoiInfo));
            }
            Log.e("baidumapsdk", "poiName can not be null or empty!");
        }
        return false;
    }
}
