package androidx.compose.ui.platform;

import android.view.ViewConfiguration;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class V implements R0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ViewConfiguration f11894a;

    public V(ViewConfiguration viewConfiguration) {
        this.f11894a = viewConfiguration;
    }

    @Override // androidx.compose.ui.platform.R0
    public final long a() {
        return ViewConfiguration.getDoubleTapTimeout();
    }

    @Override // androidx.compose.ui.platform.R0
    public final long b() {
        return ViewConfiguration.getLongPressTimeout();
    }

    @Override // androidx.compose.ui.platform.R0
    public final float d() {
        return this.f11894a.getScaledMaximumFlingVelocity();
    }

    @Override // androidx.compose.ui.platform.R0
    public final float e() {
        return this.f11894a.getScaledTouchSlop();
    }
}
