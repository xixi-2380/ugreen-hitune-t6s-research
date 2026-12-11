package com.baidu.platform.comapi.map;

import android.graphics.Bitmap;
import android.view.Surface;
import android.view.SurfaceHolder;
import com.baidu.mapapi.OpenLogUtil;
import com.baidu.platform.comjni.map.basemap.AppBaseMap;
import java.lang.ref.WeakReference;
import javax.microedition.khronos.opengles.GL10;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
class o implements ap {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static boolean f18990d = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f18991a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f18992b;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private aj f18995g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private WeakReference<MapSurfaceView> f18996h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private WeakReference<h> f18997i;
    private c j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f18998l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f18999m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f19000n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f19001o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Bitmap.Config f19002p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private e f19003q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f19004r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f19005s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f19006t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f19007u;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private AppBaseMap f18993e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f18994f = false;
    private volatile boolean k = false;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long f19008v = 0;
    private boolean w = false;
    private volatile boolean x = false;
    public int c = 0;

    public o(WeakReference<MapSurfaceView> weakReference, aj ajVar) {
        this.f18995g = ajVar;
        this.f18996h = weakReference;
    }

    private boolean c() {
        return this.f18993e != null && this.f18994f;
    }

    public void b() {
        this.x = true;
    }

    private void b(Object obj) {
        Object obj2;
        h hVar;
        int i3;
        int i10;
        MapSurfaceView mapSurfaceView;
        int i11;
        int i12;
        if (this.j == null) {
            return;
        }
        WeakReference<MapSurfaceView> weakReference = this.f18996h;
        if (weakReference == null || (mapSurfaceView = weakReference.get()) == null || (i11 = this.f18998l) <= 0 || (i12 = this.f18999m) <= 0) {
            obj2 = obj;
        } else {
            obj2 = obj;
            com.baidu.platform.comapi.util.k.a(new q(this, mapSurfaceView.captureImageFromSurface(this.f19000n, this.f19001o, i11, i12, obj2, this.f19002p)), 0L);
        }
        WeakReference<h> weakReference2 = this.f18997i;
        if (weakReference2 == null || (hVar = weakReference2.get()) == null || (i3 = this.f18998l) <= 0 || (i10 = this.f18999m) <= 0) {
            return;
        }
        com.baidu.platform.comapi.util.k.a(new r(this, hVar.captureImageFromSurface(this.f19000n, this.f19001o, i3, i10, obj2, this.f19002p)), 0L);
    }

    public void a() {
        this.x = false;
    }

    public void a(AppBaseMap appBaseMap) {
        this.f18993e = appBaseMap;
    }

    public void a(boolean z10) {
        this.f18994f = z10;
    }

    @Override // com.baidu.platform.comapi.map.ap
    public void a(SurfaceHolder surfaceHolder, int i3, int i10, int i11) {
        this.f19004r = false;
        this.f19005s = 0;
        this.f19007u = 0;
        this.f19006t = 0;
        if (c()) {
            this.f18993e.renderInit(i3, i10, surfaceHolder != null ? surfaceHolder.getSurface() : null, i11);
            if (OpenLogUtil.isMapLogEnable()) {
                com.baidu.mapsdkplatform.comapi.commonutils.b.a().a("BasicMap onSurfaceCreated ok");
            }
        }
    }

    public o(h hVar, aj ajVar) {
        this.f18997i = new WeakReference<>(hVar);
        this.f18995g = ajVar;
    }

    @Override // com.baidu.platform.comapi.map.ap
    public void a(int i3, int i10) {
        AppBaseMap appBaseMap = this.f18993e;
        if (appBaseMap != null) {
            appBaseMap.renderResize(i3, i10);
        }
        if (OpenLogUtil.isMapLogEnable()) {
            com.baidu.mapsdkplatform.comapi.commonutils.b.a().a("BasicMap onSurfaceChanged width = " + i3 + "; height = " + i10);
        }
    }

    @Override // com.baidu.platform.comapi.map.ap
    public void a(SurfaceHolder surfaceHolder) {
        Surface surface = surfaceHolder != null ? surfaceHolder.getSurface() : null;
        AppBaseMap appBaseMap = this.f18993e;
        if (appBaseMap != null) {
            appBaseMap.surfaceDestroyed(surface);
        }
        if (OpenLogUtil.isMapLogEnable()) {
            com.baidu.mapsdkplatform.comapi.commonutils.b.a().a("BasicMap onSurfaceDestroyed");
        }
    }

    @Override // com.baidu.platform.comapi.map.ap
    public void a(Object obj) {
        e eVar;
        h hVar;
        MapSurfaceView mapSurfaceView;
        MapSurfaceView mapSurfaceView2;
        if (c()) {
            if (!this.w) {
                this.w = true;
                WeakReference<MapSurfaceView> weakReference = this.f18996h;
                if (weakReference != null && (mapSurfaceView2 = weakReference.get()) != null) {
                    try {
                        mapSurfaceView2.post(new p(this, mapSurfaceView2));
                    } catch (Exception unused) {
                    }
                }
            }
            if (f18990d) {
                f18990d = false;
                return;
            }
            if (this.x) {
                return;
            }
            int iDraw = this.f18993e.Draw();
            WeakReference<MapSurfaceView> weakReference2 = this.f18996h;
            if (weakReference2 != null && (mapSurfaceView = weakReference2.get()) != null) {
                if (iDraw == 1) {
                    mapSurfaceView.requestRender();
                } else if (mapSurfaceView.getRenderMode() != 0) {
                    mapSurfaceView.setRenderMode(0);
                }
            }
            WeakReference<h> weakReference3 = this.f18997i;
            if (weakReference3 != null && (hVar = weakReference3.get()) != null) {
                if (iDraw == 1) {
                    hVar.requestRender();
                } else if (hVar.getRenderMode() != 0) {
                    hVar.setRenderMode(0);
                }
            }
            if (this.k) {
                this.k = false;
                if (this.j != null) {
                    b(obj);
                }
            }
            if (!this.f19004r) {
                int i3 = this.f19005s + 1;
                this.f19005s = i3;
                if (i3 == 2 && (eVar = this.f19003q) != null) {
                    eVar.a();
                    if (OpenLogUtil.isMapLogEnable()) {
                        com.baidu.mapsdkplatform.comapi.commonutils.b.a().a("BasicMap onDrawFirstFrame");
                    }
                }
                this.f19004r = this.f19005s == 2;
            }
            WeakReference<MapSurfaceView> weakReference4 = this.f18996h;
            if (weakReference4 == null || weakReference4.get() == null || this.f18996h.get().getBaseMap() == null || this.f18996h.get().getBaseMap().f18198h == null) {
                return;
            }
            for (ak akVar : this.f18996h.get().getBaseMap().f18198h) {
                if (this.f18996h.get().getBaseMap() == null) {
                    return;
                }
                com.baidu.mapsdkplatform.comapi.map.x xVarJ = this.f18996h.get().getBaseMap().J();
                if (akVar != null) {
                    akVar.a((GL10) null, xVarJ);
                }
            }
        }
    }

    public void a(c cVar, int i3, int i10) {
        this.k = true;
        this.j = cVar;
        this.f18998l = i3;
        this.f18999m = i10;
        this.f19002p = null;
    }

    public void a(c cVar, int i3, int i10, Bitmap.Config config) {
        this.k = true;
        this.j = cVar;
        this.f18998l = i3;
        this.f18999m = i10;
        this.f19002p = config;
    }

    public void a(c cVar, int i3, int i10, int i11, int i12, Bitmap.Config config) {
        this.k = true;
        this.j = cVar;
        this.f19000n = i3;
        this.f19001o = i10;
        this.f18998l = i11;
        this.f18999m = i12;
        this.f19002p = config;
    }

    public void a(e eVar) {
        this.f19003q = eVar;
    }
}
