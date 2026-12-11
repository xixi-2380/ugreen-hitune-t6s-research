package androidx.compose.foundation.layout;

import androidx.compose.ui.unit.LayoutDirection;

/* JADX INFO: renamed from: androidx.compose.foundation.layout.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0455f implements InterfaceC0457h, InterfaceC0459j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8705a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f8706b;

    public /* synthetic */ C0455f(int i3, boolean z10) {
        this.f8705a = i3;
    }

    @Override // androidx.compose.foundation.layout.InterfaceC0457h, androidx.compose.foundation.layout.InterfaceC0459j
    public float a() {
        switch (this.f8705a) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
        }
        return this.f8706b;
    }

    @Override // androidx.compose.foundation.layout.InterfaceC0457h
    public void b(T.b bVar, int i3, int[] iArr, LayoutDirection layoutDirection, int[] iArr2) {
        switch (this.f8705a) {
            case 0:
                if (layoutDirection != LayoutDirection.Ltr) {
                    AbstractC0460k.a(i3, iArr, iArr2, true);
                } else {
                    AbstractC0460k.a(i3, iArr, iArr2, false);
                }
                break;
            case 1:
                if (layoutDirection != LayoutDirection.Ltr) {
                    AbstractC0460k.d(i3, iArr, iArr2, true);
                } else {
                    AbstractC0460k.d(i3, iArr, iArr2, false);
                }
                break;
            case 2:
                if (layoutDirection != LayoutDirection.Ltr) {
                    AbstractC0460k.e(i3, iArr, iArr2, true);
                } else {
                    AbstractC0460k.e(i3, iArr, iArr2, false);
                }
                break;
            default:
                if (layoutDirection != LayoutDirection.Ltr) {
                    AbstractC0460k.f(i3, iArr, iArr2, true);
                } else {
                    AbstractC0460k.f(i3, iArr, iArr2, false);
                }
                break;
        }
    }

    @Override // androidx.compose.foundation.layout.InterfaceC0459j
    public void c(T.b bVar, int i3, int[] iArr, int[] iArr2) {
        switch (this.f8705a) {
            case 0:
                AbstractC0460k.a(i3, iArr, iArr2, false);
                break;
            case 1:
                AbstractC0460k.d(i3, iArr, iArr2, false);
                break;
            case 2:
                AbstractC0460k.e(i3, iArr, iArr2, false);
                break;
            default:
                AbstractC0460k.f(i3, iArr, iArr2, false);
                break;
        }
    }

    public String toString() {
        switch (this.f8705a) {
            case 0:
                return "Arrangement#Center";
            case 1:
                return "Arrangement#SpaceAround";
            case 2:
                return "Arrangement#SpaceBetween";
            case 3:
                return "Arrangement#SpaceEvenly";
            default:
                return super.toString();
        }
    }

    public C0455f(int i3) {
        this.f8705a = i3;
        switch (i3) {
            case 1:
                this.f8706b = 0;
                break;
            case 2:
                this.f8706b = 0;
                break;
            case 3:
                this.f8706b = 0;
                break;
            default:
                this.f8706b = 0;
                break;
        }
    }
}
