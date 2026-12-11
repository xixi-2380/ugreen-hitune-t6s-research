package com.baidu.platform.comapi.map;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.SurfaceHolder;
import android.view.SurfaceView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
class ai extends SurfaceView implements SurfaceHolder.Callback2 {
    protected ag k;

    public ai(Context context) {
        super(context);
        a(context, ah.a.OPENGL_ES, true);
    }

    public void a(Context context, ah.a aVar, boolean z10) {
        if (this.k != null) {
            return;
        }
        this.k = a(aVar, z10, context);
        getHolder().addCallback(this);
    }

    public Bitmap captureImageFromSurface(int i3, int i10, int i11, int i12, Object obj, Bitmap.Config config) {
        return this.k.a(i3, i10, i11, i12, obj, config);
    }

    public int getDebugFlags() {
        return this.k.f();
    }

    public ag getRenderControl() {
        return this.k;
    }

    public int getRenderMode() {
        return this.k.g();
    }

    public ah.a getViewType() {
        ag agVar = this.k;
        return agVar != null ? agVar.b() : ah.a.AUTO;
    }

    @Override // android.view.SurfaceView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.k.k();
    }

    @Override // android.view.SurfaceView, android.view.View
    public void onDetachedFromWindow() {
        this.k.l();
        super.onDetachedFromWindow();
    }

    public void onPause() {
        this.k.i();
    }

    public void onResume() {
        this.k.j();
    }

    public void queueEvent(Runnable runnable) {
        this.k.a(runnable);
    }

    public void requestRender() {
        this.k.h();
    }

    public void setDebugFlags(int i3) {
        this.k.b(i3);
    }

    public void setRenderMode(int i3) {
        this.k.d(i3);
    }

    public void setRenderer(ap apVar) {
        this.k.a(apVar);
    }

    public void surfaceChanged(SurfaceHolder surfaceHolder, int i3, int i10, int i11) {
        this.k.surfaceChanged(surfaceHolder, i3, i10, i11);
    }

    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        this.k.surfaceCreated(surfaceHolder);
    }

    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        this.k.surfaceDestroyed(surfaceHolder);
    }

    @TargetApi(26)
    public void surfaceRedrawNeededAsync(SurfaceHolder surfaceHolder, Runnable runnable) {
        this.k.surfaceRedrawNeededAsync(surfaceHolder, runnable);
    }

    public ai(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context, ah.a.OPENGL_ES, true);
    }

    public ai(Context context, ah.a aVar) {
        super(context);
        a(context, aVar, true);
    }

    public ag a(ah.a aVar, boolean z10, Context context) {
        return ah.a(this, aVar, z10, context);
    }

    public ai(Context context, ah.a aVar, boolean z10) {
        super(context);
        a(context, aVar, z10);
    }

    public ai(Context context, boolean z10) {
        super(context);
        a(context, ah.a.OPENGL_ES, z10);
    }

    @Deprecated
    public void surfaceRedrawNeeded(SurfaceHolder surfaceHolder) {
    }
}
