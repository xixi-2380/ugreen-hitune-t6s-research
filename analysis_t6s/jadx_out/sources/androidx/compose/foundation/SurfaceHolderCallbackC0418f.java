package androidx.compose.foundation;

import android.graphics.Rect;
import android.view.SurfaceHolder;

/* JADX INFO: renamed from: androidx.compose.foundation.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class SurfaceHolderCallbackC0418f extends AbstractC0448k implements SurfaceHolder.Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f8424a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f8425b;

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceChanged(SurfaceHolder surfaceHolder, int i3, int i10, int i11) {
        if (this.f8424a == i10 && this.f8425b == i11) {
            return;
        }
        this.f8424a = i10;
        this.f8425b = i11;
        surfaceHolder.getSurface();
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceCreated(SurfaceHolder surfaceHolder) {
        Rect surfaceFrame = surfaceHolder.getSurfaceFrame();
        this.f8424a = surfaceFrame.width();
        this.f8425b = surfaceFrame.height();
        surfaceHolder.getSurface();
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        surfaceHolder.getSurface();
    }
}
