package com.baidu.mapsdkplatform.comapi.map.a;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import com.baidu.mapapi.map.track.TraceAnimationListener;
import com.baidu.mapapi.map.track.TraceOptions;
import com.baidu.mapapi.map.track.TraceOverlay;
import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.model.LatLngBounds;
import com.baidu.platform.comapi.UIMsg;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.baidu.platform.comapi.map.MapSurfaceView;
import com.baidu.platform.comapi.map.MapTextureView;
import com.baidu.platform.comapi.map.af;
import com.baidu.platform.comapi.map.ao;
import com.baidu.platform.comapi.map.aq;
import com.baidu.platform.comapi.util.j;
import com.baidu.platform.comapi.util.k;
import com.baidu.platform.comjni.engine.MessageProxy;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.List;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private com.baidu.mapsdkplatform.comapi.map.a.a f18144a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.baidu.mapsdkplatform.comapi.map.d f18145b;
    private int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private TraceAnimationListener f18146d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private b f18148f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private MapSurfaceView f18149g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private MapTextureView f18150h;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private a f18147e = new a();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private volatile boolean f18151i = false;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public class a extends j {
        public a() {
            super(Looper.getMainLooper());
        }

        @Override // com.baidu.platform.comapi.util.j
        public void a(Message message) {
            int i3 = message.what;
            if (i3 != 65302) {
                if (i3 != 65303 || c.this.f18146d == null) {
                    return;
                }
                c.this.f18146d.onTraceUpdatePosition(CoordUtil.mc2ll(new GeoPoint(message.arg2 / 100.0f, message.arg1 / 100.0f)));
                return;
            }
            int i10 = message.arg1;
            if (i10 > 0 && i10 <= 1000 && c.this.f18146d != null) {
                c.this.f18146d.onTraceAnimationUpdate(message.arg1 / 10);
            }
            if (message.arg2 != 1 || c.this.f18146d == null) {
                return;
            }
            c.this.f18146d.onTraceAnimationFinish();
        }
    }

    public c(MapSurfaceView mapSurfaceView) {
        this.c = 1;
        if (mapSurfaceView == null) {
            return;
        }
        this.f18144a = new com.baidu.mapsdkplatform.comapi.map.a.a();
        this.f18149g = mapSurfaceView;
        this.f18145b = mapSurfaceView.getBaseMap();
        mapSurfaceView.addOverlay(this.f18144a);
        this.f18144a.SetOverlayShow(true);
        this.c = 1;
    }

    private List<GeoPoint> d(TraceOverlay traceOverlay) {
        if (traceOverlay == null || traceOverlay.getPoints() == null) {
            return null;
        }
        LatLngBounds.Builder builder = new LatLngBounds.Builder();
        ArrayList arrayList = new ArrayList();
        for (LatLng latLng : traceOverlay.getPoints()) {
            arrayList.add(CoordUtil.ll2mc(latLng));
            builder.include(latLng);
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(TraceOverlay traceOverlay) {
        if (this.f18144a == null || traceOverlay == null) {
            return;
        }
        boolean zIsAnimate = traceOverlay.isAnimate();
        this.f18144a.a(zIsAnimate, traceOverlay.getAnimationTime(), traceOverlay.getAnimationDuration(), traceOverlay.getAnimationType());
        this.f18144a.a(traceOverlay.isRotateWhenTrack());
        af afVar = new af(new ao().a(-15794282).b(14));
        afVar.a(d(traceOverlay));
        afVar.a(new aq().d(-1).a(traceOverlay.getColor()).b(traceOverlay.getWidth()));
        afVar.c = traceOverlay.isTrackMove();
        afVar.f18975d = traceOverlay.isPointMove();
        afVar.a(zIsAnimate, traceOverlay.getAnimationTime(), traceOverlay.getAnimationType());
        if (traceOverlay.getIcon() != null) {
            this.f18144a.setParam(a(traceOverlay.getIcon().getBitmap()));
        }
        this.f18144a.a(afVar);
    }

    public void a() {
        this.f18148f = new d(this);
        MessageProxy.registerMessageHandler(UIMsg.MsgDefine.V_WM_TRACK_MOVE_PROGRESS, this.f18147e);
        MessageProxy.registerMessageHandler(UIMsg.MsgDefine.V_WM_TRACK_MOVE_POSITION, this.f18147e);
    }

    public void b() {
        com.baidu.mapsdkplatform.comapi.map.a.a aVar = this.f18144a;
        if (aVar == null) {
            return;
        }
        aVar.clear();
        this.f18144a.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(TraceOverlay traceOverlay) {
        com.baidu.mapsdkplatform.comapi.map.a.a aVar;
        if (traceOverlay == null || (aVar = this.f18144a) == null) {
            return;
        }
        aVar.clear();
        k.b().execute(new f(this, traceOverlay));
    }

    public TraceOverlay a(TraceOptions traceOptions) {
        if (traceOptions == null) {
            return null;
        }
        TraceOverlay overlay = traceOptions.getOverlay();
        overlay.mListener = this.f18148f;
        k.b().execute(new e(this, overlay));
        return overlay;
    }

    public boolean d() {
        return this.f18151i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(TraceOverlay traceOverlay) {
        if (traceOverlay != null && this.f18144a != null) {
            c();
        }
        return false;
    }

    public c(MapTextureView mapTextureView) {
        this.c = 1;
        if (mapTextureView == null) {
            return;
        }
        this.f18144a = new com.baidu.mapsdkplatform.comapi.map.a.a();
        this.f18150h = mapTextureView;
        this.f18145b = mapTextureView.getBaseMap();
        mapTextureView.addOverlay(this.f18144a);
        this.f18144a.SetOverlayShow(true);
        this.c = 2;
    }

    public void a(TraceAnimationListener traceAnimationListener) {
        this.f18146d = traceAnimationListener;
    }

    private Bundle a(Bitmap bitmap) {
        MessageDigest messageDigest = null;
        if (bitmap == null) {
            return null;
        }
        Bundle bundle = new Bundle();
        bundle.putInt("image_width", bitmap.getWidth());
        bundle.putInt("image_height", bitmap.getHeight());
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bitmap.getHeight() * bitmap.getWidth() * 4);
        bitmap.copyPixelsToBuffer(byteBufferAllocate);
        byte[] bArrArray = byteBufferAllocate.array();
        bundle.putByteArray("image_data", bArrArray);
        try {
            messageDigest = MessageDigest.getInstance(MessageDigestAlgorithms.MD5);
        } catch (NoSuchAlgorithmException e10) {
            e10.printStackTrace();
        }
        if (messageDigest != null) {
            messageDigest.update(bArrArray, 0, bArrArray.length);
            byte[] bArrDigest = messageDigest.digest();
            StringBuilder sb2 = new StringBuilder("");
            for (byte b10 : bArrDigest) {
                sb2.append(Integer.toString((b10 & 255) + 256, 16).substring(1));
            }
            bundle.putString("image_hashcode", sb2.toString());
        }
        return bundle;
    }

    public void c() {
        MapTextureView mapTextureView;
        MapSurfaceView mapSurfaceView;
        MessageProxy.unRegisterMessageHandler(UIMsg.MsgDefine.V_WM_TRACK_MOVE_PROGRESS, this.f18147e);
        MessageProxy.unRegisterMessageHandler(UIMsg.MsgDefine.V_WM_TRACK_MOVE_POSITION, this.f18147e);
        int i3 = this.c;
        if (i3 == 1 && (mapSurfaceView = this.f18149g) != null) {
            mapSurfaceView.removeOverlay(this.f18144a);
        } else if (i3 == 2 && (mapTextureView = this.f18150h) != null) {
            mapTextureView.removeOverlay(this.f18144a);
        }
        if (this.f18146d != null) {
            this.f18146d = null;
        }
        this.f18151i = true;
    }
}
