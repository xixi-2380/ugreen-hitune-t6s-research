package A9;

import com.baidu.location.BDAbstractLocationListener;
import com.baidu.location.BDLocation;
import com.baidu.location.LocationClient;
import com.tencent.mars.xlog.Log;
import com.ugreen.common.l;
import com.ugreen.common.map.CoordType;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends BDAbstractLocationListener {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final /* synthetic */ b f139A;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final /* synthetic */ Function1 f140z;

    public a(Function1 function1, b bVar) {
        this.f140z = function1;
        this.f139A = bVar;
    }

    @Override // com.baidu.location.BDAbstractLocationListener
    public final void onReceiveLocation(BDLocation bDLocation) {
        l9.e eVar;
        if (bDLocation == null) {
            boolean z10 = l.f27667a;
            Log.i("BaiduLocationService", "requestSingleLocation: location is null");
            try {
                this.f140z.invoke(null);
                return;
            } finally {
                LocationClient locationClient = this.f139A.f141a;
                if (locationClient != null) {
                    locationClient.unRegisterLocationListener(this);
                }
                this.f139A.f();
            }
        }
        if (bDLocation.getLocType() == 61 || bDLocation.getLocType() == 161 || bDLocation.getLocType() == 66) {
            l9.e eVar2 = new l9.e(bDLocation.getLatitude(), bDLocation.getLongitude(), CoordType.BD09, bDLocation.getRadius());
            this.f139A.c = eVar2;
            eVar = eVar2;
        } else {
            boolean z11 = l.f27667a;
            Log.i("BaiduLocationService", "Unsupported locType=" + bDLocation.getLocType());
            eVar = new l9.e(bDLocation.getLatitude(), bDLocation.getLongitude(), CoordType.BD09, bDLocation.getRadius());
        }
        try {
            this.f140z.invoke(eVar);
        } finally {
            LocationClient locationClient2 = this.f139A.f141a;
            if (locationClient2 != null) {
                locationClient2.unRegisterLocationListener(this);
            }
            this.f139A.f();
        }
    }
}
