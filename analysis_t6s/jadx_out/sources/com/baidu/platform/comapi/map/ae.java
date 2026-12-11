package com.baidu.platform.comapi.map;

import android.os.Bundle;
import com.baidu.platform.comjni.map.basemap.AppBaseMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class ae implements com.baidu.platform.comjni.map.basemap.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final String f18779a = "com.baidu.platform.comapi.map.ae";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Map<Long, InnerOverlay> f18780b = new ConcurrentHashMap();
    AppBaseMap c;

    public ae(AppBaseMap appBaseMap) {
        this.c = appBaseMap;
    }

    @Override // com.baidu.platform.comjni.map.basemap.a
    public int a(Bundle bundle, long j, int i3) {
        long jCurrentTimeMillis = y.f19021a ? System.currentTimeMillis() : 0L;
        InnerOverlay innerOverlay = this.f18780b.get(Long.valueOf(j));
        if (innerOverlay == null) {
            return 0;
        }
        String data = innerOverlay.getData();
        if (this.c.LayersIsShow(j)) {
            bundle.putString("jsondata", data);
            Bundle param = innerOverlay.getParam();
            if (param != null) {
                bundle.putBundle("param", param);
            }
        } else {
            bundle.putString("jsondata", null);
        }
        if (y.f19021a) {
            String str = f18779a;
            StringBuilder sbV = androidx.compose.foundation.text.o.v(j, "MapLayerDataReq:", " tag:");
            sbV.append(innerOverlay.getLayerTag());
            sbV.append(" [");
            sbV.append(System.currentTimeMillis() - jCurrentTimeMillis);
            sbV.append("ms] LayerData:");
            sbV.append(data);
            y.a(str, sbV.toString());
        }
        return innerOverlay.getType();
    }

    @Override // com.baidu.platform.comjni.map.basemap.a
    public boolean a(long j) {
        return this.f18780b.containsKey(Long.valueOf(j));
    }

    public void a(InnerOverlay innerOverlay) {
        this.f18780b.put(Long.valueOf(innerOverlay.mLayerID), innerOverlay);
        innerOverlay.SetMapParam(innerOverlay.mLayerID, this.c);
    }

    public void a(Overlay overlay) {
        this.f18780b.remove(Long.valueOf(overlay.mLayerID));
    }

    public void a() {
        if (this.c != null) {
            for (Long l3 : this.f18780b.keySet()) {
                if (l3.longValue() > 0) {
                    this.c.ClearLayer(l3.longValue());
                    this.c.RemoveLayer(l3.longValue());
                }
            }
        }
        this.f18780b.clear();
    }
}
