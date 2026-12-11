package androidx.compose.ui.platform;

import android.graphics.RenderNode;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0 f11782a = new C0();

    public final void a(RenderNode renderNode, androidx.compose.ui.graphics.Q q3) {
        renderNode.setRenderEffect(q3 != null ? q3.a() : null);
    }
}
