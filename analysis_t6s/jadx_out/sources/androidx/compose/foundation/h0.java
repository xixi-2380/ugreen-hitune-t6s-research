package androidx.compose.foundation;

import android.view.View;
import android.widget.Magnifier;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class h0 implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h0 f8566a = new h0();

    @Override // androidx.compose.foundation.f0
    public final e0 a(View view, boolean z10, long j, float f10, float f11, boolean z11, T.b bVar, float f12) {
        return new g0(new Magnifier(view));
    }

    @Override // androidx.compose.foundation.f0
    public final boolean b() {
        return false;
    }
}
