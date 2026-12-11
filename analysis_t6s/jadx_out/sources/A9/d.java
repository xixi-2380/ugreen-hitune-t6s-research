package A9;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.baidu.location.LocationClient;
import com.baidu.mapapi.CoordType;
import com.baidu.mapapi.SDKInitializer;
import com.baidu.mapapi.map.BaiduMap;
import com.baidu.mapapi.map.MapStatusUpdateFactory;
import com.baidu.mapapi.map.MapView;
import com.google.android.exoplayer2.AbstractC1141j;
import com.tencent.mars.xlog.Log;
import com.ugreen.common.l;
import com.ugreen.iot.R;
import kotlin.Metadata;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LA9/d;", "Ll9/a;", "<init>", "()V", "domestic_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class d extends l9.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public MapView f147d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public BaiduMap f148e;

    @Override // l9.a
    public final void i(l9.d dVar) {
        c cVar = new c(dVar, this, 0);
        if (this.f35656b) {
            cVar.invoke();
        } else {
            this.c.add(cVar);
        }
    }

    @Override // l9.a
    public final void l(l9.d dVar) {
        c cVar = new c(dVar, this, 1);
        if (this.f35656b) {
            cVar.invoke();
        } else {
            this.c.add(cVar);
        }
    }

    @Override // androidx.fragment.app.H
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        boolean z10;
        h.g(inflater, "inflater");
        View viewInflate = inflater.inflate(R.layout.fragment_baidu_map, viewGroup, false);
        FrameLayout frameLayout = (FrameLayout) viewInflate.findViewById(R.id.bmapContainer);
        h.d(frameLayout);
        e eVar = e.f149a;
        Context contextRequireContext = requireContext();
        h.f(contextRequireContext, "requireContext(...)");
        if (e.f150b) {
            z10 = true;
        } else {
            synchronized (eVar) {
                if (!e.f150b) {
                    try {
                        Context applicationContext = contextRequireContext.getApplicationContext();
                        SDKInitializer.setAgreePrivacy(applicationContext, true);
                        LocationClient.setAgreePrivacy(true);
                        SDKInitializer.initialize(applicationContext);
                        SDKInitializer.setCoordType(CoordType.BD09LL);
                        e.f150b = true;
                    } catch (Throwable th) {
                        if ((th instanceof VirtualMachineError) || (th instanceof ThreadDeath)) {
                            throw th;
                        }
                        boolean z11 = l.f27667a;
                        Log.e("BaiduMapSdkInitializer", "Baidu map sdk initialize failed: " + android.util.Log.getStackTraceString(th));
                        z10 = false;
                    }
                }
                z10 = true;
            }
        }
        if (z10) {
            try {
                MapView mapView = new MapView(requireContext());
                mapView.setClickable(true);
                mapView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                frameLayout.addView(mapView);
                this.f147d = mapView;
                mapView.showZoomControls(false);
                MapView mapView2 = this.f147d;
                BaiduMap map = mapView2 != null ? mapView2.getMap() : null;
                this.f148e = map;
                if (map == null) {
                    boolean z12 = l.f27667a;
                    Log.e("BaiduMapFragment", "BaiduMap is null after MapView created");
                    k();
                } else {
                    map.setMapType(1);
                    BaiduMap baiduMap = this.f148e;
                    if (baiduMap != null) {
                        baiduMap.setMapStatus(MapStatusUpdateFactory.zoomTo(15.0f));
                    }
                    k();
                }
            } catch (Throwable th2) {
                if ((th2 instanceof VirtualMachineError) || (th2 instanceof ThreadDeath)) {
                    throw th2;
                }
                boolean z13 = l.f27667a;
                AbstractC1141j.z("create MapView failed: ", android.util.Log.getStackTraceString(th2), "BaiduMapFragment");
            }
        } else {
            boolean z14 = l.f27667a;
            Log.e("BaiduMapFragment", "skip create MapView because baidu sdk init failed");
            k();
        }
        return viewInflate;
    }

    @Override // androidx.fragment.app.H
    public final void onDestroyView() {
        MapView mapView = this.f147d;
        if (mapView != null) {
            mapView.onDestroy();
        }
        this.f147d = null;
        this.f148e = null;
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.H
    public final void onPause() {
        super.onPause();
        MapView mapView = this.f147d;
        if (mapView != null) {
            mapView.onPause();
        }
    }

    @Override // androidx.fragment.app.H
    public final void onResume() {
        super.onResume();
        MapView mapView = this.f147d;
        if (mapView != null) {
            mapView.onResume();
        }
    }
}
