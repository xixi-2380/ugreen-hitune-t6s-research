package androidx.compose.ui.platform;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class W0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final W0 f11898a = new W0();

    public final void a(View view, androidx.compose.ui.graphics.Q q3) {
        view.setRenderEffect(q3 != null ? q3.a() : null);
    }
}
