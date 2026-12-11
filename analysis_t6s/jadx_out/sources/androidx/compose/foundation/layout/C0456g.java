package androidx.compose.foundation.layout;

import androidx.compose.ui.unit.LayoutDirection;

/* JADX INFO: renamed from: androidx.compose.foundation.layout.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0456g implements InterfaceC0457h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8708a;

    @Override // androidx.compose.foundation.layout.InterfaceC0457h
    public final void b(T.b bVar, int i3, int[] iArr, LayoutDirection layoutDirection, int[] iArr2) {
        switch (this.f8708a) {
            case 0:
                if (layoutDirection != LayoutDirection.Ltr) {
                    AbstractC0460k.b(iArr, iArr2, true);
                } else {
                    AbstractC0460k.c(i3, iArr, iArr2, false);
                }
                break;
            default:
                if (layoutDirection != LayoutDirection.Ltr) {
                    AbstractC0460k.c(i3, iArr, iArr2, true);
                } else {
                    AbstractC0460k.b(iArr, iArr2, false);
                }
                break;
        }
    }

    public final String toString() {
        switch (this.f8708a) {
            case 0:
                return "Arrangement#End";
            default:
                return "Arrangement#Start";
        }
    }
}
