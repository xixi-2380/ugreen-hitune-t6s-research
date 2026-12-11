package com.journeyapps.barcodescanner;

import C4.u;
import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.AttributeSet;
import android.util.Log;
import android.view.SurfaceView;
import android.view.TextureView;
import com.bumptech.glide.load.resource.bitmap.y;
import com.google.zxing.DecodeHintType;
import com.quick.qt.analytics.pro.az;
import com.ugreen.iot.R;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class BarcodeView extends g {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public DecodeMode f23604A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public y f23605B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public L8.a f23606C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public m f23607D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final Handler f23608E;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public enum DecodeMode {
        NONE,
        SINGLE,
        CONTINUOUS
    }

    public BarcodeView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f23604A = DecodeMode.NONE;
        this.f23605B = null;
        c cVar = new c(this);
        this.f23607D = new u(6, false);
        this.f23608E = new Handler(cVar);
    }

    public final l f() {
        l lVar;
        if (this.f23607D == null) {
            this.f23607D = new u(6, false);
        }
        Q9.a aVar = new Q9.a();
        HashMap map = new HashMap();
        map.put(DecodeHintType.NEED_RESULT_POINT_CALLBACK, aVar);
        u uVar = (u) this.f23607D;
        uVar.getClass();
        EnumMap enumMap = new EnumMap(DecodeHintType.class);
        enumMap.putAll(map);
        EnumMap enumMap2 = (EnumMap) uVar.f640e;
        if (enumMap2 != null) {
            enumMap.putAll(enumMap2);
        }
        Set set = (Set) uVar.f638b;
        if (set != null) {
            enumMap.put(DecodeHintType.POSSIBLE_FORMATS, set);
        }
        String str = (String) uVar.f639d;
        if (str != null) {
            enumMap.put(DecodeHintType.CHARACTER_SET, str);
        }
        com.google.zxing.c cVar = new com.google.zxing.c();
        cVar.c(enumMap);
        int i3 = uVar.c;
        if (i3 == 0) {
            lVar = new l(cVar);
        } else if (i3 == 1) {
            lVar = new o(cVar);
        } else if (i3 != 2) {
            lVar = new l(cVar);
        } else {
            p pVar = new p(cVar);
            pVar.c = true;
            lVar = pVar;
        }
        aVar.f4316b = lVar;
        return lVar;
    }

    public final void g() {
        TextureView textureView;
        SurfaceView surfaceView;
        i();
        G2.a.X();
        Log.d("g", "pause()");
        this.f23637i = -1;
        P5.f fVar = this.f23630a;
        if (fVar != null) {
            G2.a.X();
            if (fVar.f4048f) {
                fVar.f4044a.f(fVar.f4052l);
            } else {
                fVar.f4049g = true;
            }
            fVar.f4048f = false;
            this.f23630a = null;
            this.f23635g = false;
        } else {
            this.c.sendEmptyMessage(R.id.zxing_camera_closed);
        }
        if (this.f23642p == null && (surfaceView = this.f23633e) != null) {
            surfaceView.getHolder().removeCallback(this.w);
        }
        if (this.f23642p == null && (textureView = this.f23634f) != null) {
            textureView.setSurfaceTextureListener(null);
        }
        this.f23639m = null;
        this.f23640n = null;
        this.f23644r = null;
        u uVar = this.f23636h;
        q qVar = (q) uVar.f640e;
        if (qVar != null) {
            qVar.disable();
        }
        uVar.f640e = null;
        uVar.f638b = null;
        uVar.f639d = null;
        this.f23649y.j();
    }

    public m getDecoderFactory() {
        return this.f23607D;
    }

    public final void h() {
        i();
        if (this.f23604A == DecodeMode.NONE || !this.f23635g) {
            return;
        }
        L8.a aVar = new L8.a(getCameraInstance(), f(), this.f23608E);
        this.f23606C = aVar;
        aVar.f3209g = getPreviewFramingRect();
        L8.a aVar2 = this.f23606C;
        aVar2.getClass();
        G2.a.X();
        HandlerThread handlerThread = new HandlerThread(az.av);
        aVar2.c = handlerThread;
        handlerThread.start();
        aVar2.f3206d = new Handler(((HandlerThread) aVar2.c).getLooper(), (P5.a) aVar2.f3211i);
        aVar2.f3204a = true;
        P5.f fVar = (P5.f) aVar2.f3205b;
        fVar.f4050h.post(new P5.d(fVar, (org.bouncycastle.jcajce.util.a) aVar2.j, 0));
    }

    public final void i() {
        L8.a aVar = this.f23606C;
        if (aVar != null) {
            aVar.getClass();
            G2.a.X();
            synchronized (aVar.f3210h) {
                aVar.f3204a = false;
                ((Handler) aVar.f3206d).removeCallbacksAndMessages(null);
                ((HandlerThread) aVar.c).quit();
            }
            this.f23606C = null;
        }
    }

    public void setDecoderFactory(m mVar) {
        G2.a.X();
        this.f23607D = mVar;
        L8.a aVar = this.f23606C;
        if (aVar != null) {
            aVar.f3207e = f();
        }
    }
}
