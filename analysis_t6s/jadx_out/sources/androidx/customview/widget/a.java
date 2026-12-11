package androidx.customview.widget;

import android.os.Bundle;
import android.view.accessibility.AccessibilityNodeInfo;
import o0.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class a extends h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b f12835b;

    public a(b bVar) {
        this.f12835b = bVar;
    }

    @Override // o0.h
    public final o0.e a(int i3) {
        return new o0.e(AccessibilityNodeInfo.obtain(this.f12835b.obtainAccessibilityNodeInfo(i3).f36228a));
    }

    @Override // o0.h
    public final o0.e b(int i3) {
        b bVar = this.f12835b;
        int i10 = i3 == 2 ? bVar.mAccessibilityFocusedVirtualViewId : bVar.mKeyboardFocusedVirtualViewId;
        if (i10 == Integer.MIN_VALUE) {
            return null;
        }
        return a(i10);
    }

    @Override // o0.h
    public final boolean c(int i3, int i10, Bundle bundle) {
        return this.f12835b.performAction(i3, i10, bundle);
    }
}
