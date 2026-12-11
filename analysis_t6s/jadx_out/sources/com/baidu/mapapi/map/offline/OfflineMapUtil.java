package com.baidu.mapapi.map.offline;

import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapsdkplatform.comapi.map.n;
import com.baidu.mapsdkplatform.comapi.map.q;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class OfflineMapUtil {
    public static MKOLSearchRecord getSearchRecordFromLocalCityInfo(n nVar) {
        if (nVar == null) {
            return null;
        }
        MKOLSearchRecord mKOLSearchRecord = new MKOLSearchRecord();
        mKOLSearchRecord.cityID = nVar.f18239a;
        mKOLSearchRecord.cityName = nVar.f18240b;
        mKOLSearchRecord.cityType = nVar.f18241d;
        long j = 0;
        if (nVar.a() != null) {
            ArrayList<MKOLSearchRecord> arrayList = new ArrayList<>();
            for (n nVar2 : nVar.a()) {
                arrayList.add(getSearchRecordFromLocalCityInfo(nVar2));
                j += (long) nVar2.c;
                mKOLSearchRecord.childCities = arrayList;
            }
        }
        if (mKOLSearchRecord.cityType == 1) {
            mKOLSearchRecord.dataSize = j;
            return mKOLSearchRecord;
        }
        mKOLSearchRecord.dataSize = nVar.c;
        return mKOLSearchRecord;
    }

    public static MKOLUpdateElement getUpdatElementFromLocalMapElement(q qVar) {
        if (qVar == null) {
            return null;
        }
        MKOLUpdateElement mKOLUpdateElement = new MKOLUpdateElement();
        mKOLUpdateElement.cityID = qVar.f18248a;
        mKOLUpdateElement.cityName = qVar.f18249b;
        GeoPoint geoPoint = qVar.f18253g;
        if (geoPoint != null) {
            mKOLUpdateElement.geoPt = CoordUtil.mc2ll(geoPoint);
        }
        mKOLUpdateElement.level = qVar.f18251e;
        int i3 = qVar.f18255i;
        mKOLUpdateElement.ratio = i3;
        int i10 = qVar.f18254h;
        mKOLUpdateElement.serversize = i10;
        if (i3 == 100) {
            mKOLUpdateElement.size = i10;
        } else {
            mKOLUpdateElement.size = (i10 / 100) * i3;
        }
        mKOLUpdateElement.status = qVar.f18256l;
        mKOLUpdateElement.update = qVar.j;
        return mKOLUpdateElement;
    }
}
