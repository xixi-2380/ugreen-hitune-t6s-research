package com.baidu.mapapi.map.offline;

import com.baidu.mapsdkplatform.comapi.map.s;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
class a implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ MKOfflineMap f17871a;

    public a(MKOfflineMap mKOfflineMap) {
        this.f17871a = mKOfflineMap;
    }

    @Override // com.baidu.mapsdkplatform.comapi.map.s
    public void a(int i3, int i10) {
        if (i3 == 4) {
            ArrayList<MKOLUpdateElement> allUpdateInfo = this.f17871a.getAllUpdateInfo();
            if (allUpdateInfo != null) {
                for (MKOLUpdateElement mKOLUpdateElement : allUpdateInfo) {
                    if (mKOLUpdateElement.update) {
                        this.f17871a.c.onGetOfflineMapState(4, mKOLUpdateElement.cityID);
                    }
                }
                return;
            }
            return;
        }
        if (i3 == 6) {
            this.f17871a.c.onGetOfflineMapState(6, i10);
            return;
        }
        if (i3 == 8) {
            this.f17871a.c.onGetOfflineMapState(0, i10 >> 8);
        } else if (i3 == 10) {
            this.f17871a.c.onGetOfflineMapState(2, i10);
        } else {
            if (i3 != 12) {
                return;
            }
            this.f17871a.f17870b.a(true, false);
        }
    }
}
