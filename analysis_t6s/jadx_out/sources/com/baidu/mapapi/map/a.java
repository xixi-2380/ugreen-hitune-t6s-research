package com.baidu.mapapi.map;

import android.os.Bundle;
import com.baidu.mapapi.model.LatLngBounds;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
class a implements Overlay.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ BaiduMap f17830a;

    public a(BaiduMap baiduMap) {
        this.f17830a = baiduMap;
    }

    @Override // com.baidu.mapapi.map.Overlay.a
    public LatLngBounds a(Overlay overlay) {
        if (this.f17830a.j == null || overlay == null) {
            return null;
        }
        Bundle bundle = new Bundle();
        overlay.a(bundle);
        return this.f17830a.j.b(bundle);
    }

    @Override // com.baidu.mapapi.map.Overlay.a
    public void b(Overlay overlay) {
        if (this.f17830a.f17352Y) {
            return;
        }
        if (overlay != null && this.f17830a.k.contains(overlay)) {
            Bundle bundleA = overlay.a();
            if (this.f17830a.j != null) {
                this.f17830a.j.f(bundleA);
            }
            this.f17830a.k.remove(overlay);
        }
        if (overlay != null && this.f17830a.f17362m.contains(overlay)) {
            this.f17830a.f17362m.remove(overlay);
        }
        if (overlay == null || !this.f17830a.f17361l.contains(overlay)) {
            return;
        }
        Marker marker = (Marker) overlay;
        if (marker.f17596t != null) {
            this.f17830a.f17361l.remove(marker);
            if (this.f17830a.f17361l.size() != 0 || this.f17830a.j == null) {
                return;
            }
            this.f17830a.j.c(false);
        }
    }

    @Override // com.baidu.mapapi.map.Overlay.a
    public void c(Overlay overlay) {
        if (this.f17830a.f17352Y) {
            return;
        }
        if (overlay != null && this.f17830a.k.contains(overlay)) {
            boolean z10 = false;
            if (overlay instanceof Marker) {
                Marker marker = (Marker) overlay;
                if (marker.f17581b != null) {
                    ArrayList<BitmapDescriptor> arrayList = marker.f17596t;
                    if (arrayList != null && arrayList.size() > 1) {
                        Bundle bundle = new Bundle();
                        if (this.f17830a.j != null && !this.f17830a.f17352Y) {
                            marker.remove();
                            marker.f17596t.clear();
                            this.f17830a.j.c(overlay.a(bundle));
                            this.f17830a.k.add(overlay);
                            z10 = true;
                        }
                    }
                } else {
                    ArrayList<BitmapDescriptor> arrayList2 = marker.f17596t;
                    if (arrayList2 != null && arrayList2.size() != 0) {
                        if (this.f17830a.f17361l.contains(marker)) {
                            this.f17830a.f17361l.remove(marker);
                        }
                        this.f17830a.f17361l.add(marker);
                        if (this.f17830a.j != null) {
                            this.f17830a.j.c(true);
                        }
                    }
                }
            }
            if (this.f17830a.j != null && !z10 && !this.f17830a.f17352Y) {
                this.f17830a.j.e(overlay.a(new Bundle()));
            }
        }
        if (this.f17830a.f17362m.contains(overlay)) {
            this.f17830a.f17362m.remove(overlay);
        }
        if (overlay instanceof Marker) {
            this.f17830a.f17362m.add((Marker) overlay);
        }
    }

    @Override // com.baidu.mapapi.map.Overlay.a
    public boolean d(Overlay overlay) {
        return (this.f17830a.k == null || this.f17830a.k.contains(overlay)) ? false : true;
    }
}
