package we;

import android.view.accessibility.AccessibilityNodeInfo;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f38329a;

    public /* synthetic */ h(Object obj) {
        this.f38329a = obj;
    }

    public static h a(int i3, int i10, int i11, int i12, boolean z10) {
        return new h(AccessibilityNodeInfo.CollectionItemInfo.obtain(i3, i10, i11, i12, false, z10));
    }
}
