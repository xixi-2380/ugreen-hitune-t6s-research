package A9;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import com.baidu.mapapi.map.BaiduMap;
import com.baidu.mapapi.map.BitmapDescriptor;
import com.baidu.mapapi.map.BitmapDescriptorFactory;
import com.baidu.mapapi.map.MapStatusUpdateFactory;
import com.baidu.mapapi.map.MarkerOptions;
import com.baidu.mapapi.model.LatLng;
import com.jieli.lib.gif.GifError;
import com.ugreen.iot.R;
import kotlin.jvm.internal.h;
import kotlin.m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class c implements p051dc.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f145a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l9.d f146b;
    public final /* synthetic */ d c;

    public /* synthetic */ c(l9.d dVar, d dVar2, int i3) {
        this.f145a = i3;
        this.f146b = dVar;
        this.c = dVar2;
    }

    @Override // p051dc.a
    public final Object invoke() {
        BitmapDescriptor bitmapDescriptorFromResource;
        switch (this.f145a) {
            case 0:
                l9.d dVar = this.f146b;
                LatLng latLng = new LatLng(dVar.f35658a, dVar.f35659b);
                BaiduMap baiduMap = this.c.f148e;
                if (baiduMap != null) {
                    baiduMap.setMapStatus(MapStatusUpdateFactory.newLatLngZoom(latLng, 15.0f));
                }
                break;
            default:
                d dVar2 = this.c;
                l9.d dVar3 = this.f146b;
                LatLng latLng2 = new LatLng(dVar3.f35658a, dVar3.f35659b);
                try {
                    Context contextRequireContext = dVar2.requireContext();
                    h.f(contextRequireContext, "requireContext(...)");
                    Drawable drawable = contextRequireContext.getDrawable(R.drawable.find_ear);
                    if (drawable == null) {
                        bitmapDescriptorFromResource = BitmapDescriptorFactory.fromResource(R.drawable.find_ear);
                        h.f(bitmapDescriptorFromResource, "fromResource(...)");
                    } else {
                        int intrinsicWidth = drawable.getIntrinsicWidth();
                        int intrinsicHeight = GifError.ERR_D_DATA_TOO_BIG;
                        int intrinsicWidth2 = intrinsicWidth > 0 ? drawable.getIntrinsicWidth() : 108;
                        if (drawable.getIntrinsicHeight() > 0) {
                            intrinsicHeight = drawable.getIntrinsicHeight();
                        }
                        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(intrinsicWidth2, intrinsicHeight, Bitmap.Config.ARGB_8888);
                        h.f(bitmapCreateBitmap, "createBitmap(...)");
                        Canvas canvas = new Canvas(bitmapCreateBitmap);
                        drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
                        drawable.draw(canvas);
                        bitmapDescriptorFromResource = BitmapDescriptorFactory.fromBitmap(bitmapCreateBitmap);
                        h.d(bitmapDescriptorFromResource);
                    }
                } catch (Exception unused) {
                    bitmapDescriptorFromResource = BitmapDescriptorFactory.fromResource(R.drawable.find_ear);
                    h.d(bitmapDescriptorFromResource);
                }
                BaiduMap baiduMap2 = dVar2.f148e;
                if (baiduMap2 != null) {
                    baiduMap2.addOverlay(new MarkerOptions().position(latLng2).icon(bitmapDescriptorFromResource));
                }
                break;
        }
        return m.f33901a;
    }
}
