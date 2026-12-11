package com.google.android.exoplayer2;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.TextureView;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class b0 implements p182o4.j, p044d4.f, SurfaceHolder.Callback, TextureView.SurfaceTextureListener, S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d0 f20738a;

    public b0(d0 d0Var) {
        this.f20738a = d0Var;
    }

    @Override // p182o4.j
    public final void a(List list) {
        d0 d0Var = this.f20738a;
        d0Var.f20775z = list;
        Iterator it = d0Var.f20761h.iterator();
        while (it.hasNext()) {
            ((p182o4.j) it.next()).a(list);
        }
    }

    @Override // p044d4.f
    public final void b(p044d4.c cVar) {
        d0 d0Var = this.f20738a;
        d0Var.k.b(cVar);
        C1146o c1146o = d0Var.f20758e;
        D dA = c1146o.x.a();
        int i3 = 0;
        while (true) {
            p044d4.b[] bVarArr = cVar.f30001a;
            if (i3 >= bVarArr.length) {
                break;
            }
            bVarArr[i3].e(dA);
            i3++;
        }
        E e10 = new E(dA);
        if (!e10.equals(c1146o.x)) {
            c1146o.x = e10;
            C4.m mVar = c1146o.f20843h;
            mVar.b(15, new C1143l(c1146o, 1));
            mVar.a();
        }
        Iterator it = d0Var.f20762i.iterator();
        while (it.hasNext()) {
            ((p044d4.f) it.next()).b(cVar);
        }
    }

    @Override // com.google.android.exoplayer2.S
    public final void n(boolean z10) {
        this.f20738a.getClass();
    }

    @Override // com.google.android.exoplayer2.S
    public final void o(int i3, boolean z10) {
        d0.F1(this.f20738a);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i3, int i10) {
        Surface surface = new Surface(surfaceTexture);
        d0 d0Var = this.f20738a;
        d0Var.I1(surface);
        d0Var.f20771t = surface;
        d0.E1(d0Var, i3, i10);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        d0 d0Var = this.f20738a;
        d0Var.I1(null);
        d0.E1(d0Var, 0, 0);
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i3, int i10) {
        d0.E1(this.f20738a, i3, i10);
    }

    @Override // com.google.android.exoplayer2.S
    public final void s(int i3) {
        d0.F1(this.f20738a);
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceChanged(SurfaceHolder surfaceHolder, int i3, int i10, int i11) {
        d0.E1(this.f20738a, i10, i11);
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceCreated(SurfaceHolder surfaceHolder) {
        this.f20738a.getClass();
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        d0 d0Var = this.f20738a;
        d0Var.getClass();
        d0.E1(d0Var, 0, 0);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }
}
