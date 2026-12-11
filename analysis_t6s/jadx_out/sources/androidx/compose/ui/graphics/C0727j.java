package androidx.compose.ui.graphics;

import android.graphics.PathMeasure;

/* JADX INFO: renamed from: androidx.compose.ui.graphics.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0727j implements O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final PathMeasure f11244a;

    public C0727j(PathMeasure pathMeasure) {
        this.f11244a = pathMeasure;
    }

    public final boolean a(float f10, float f11, C0726i c0726i) {
        if (c0726i == null) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        return this.f11244a.getSegment(f10, f11, c0726i.f11241a, true);
    }
}
