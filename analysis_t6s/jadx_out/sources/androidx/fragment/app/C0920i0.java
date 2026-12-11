package androidx.fragment.app;

import java.util.ArrayList;

/* JADX INFO: renamed from: androidx.fragment.app.i0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0920i0 implements InterfaceC0918h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f12996a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f12997b;
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AbstractC0924k0 f12998d;

    public C0920i0(AbstractC0924k0 abstractC0924k0, String str, int i3, int i10) {
        this.f12998d = abstractC0924k0;
        this.f12996a = str;
        this.f12997b = i3;
        this.c = i10;
    }

    @Override // androidx.fragment.app.InterfaceC0918h0
    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        AbstractC0924k0 abstractC0924k0 = this.f12998d;
        H h10 = abstractC0924k0.f13002A;
        if (h10 != null && this.f12997b < 0 && this.f12996a == null && h10.getChildFragmentManager().V(-1, 0)) {
            return false;
        }
        return abstractC0924k0.W(arrayList, arrayList2, this.f12996a, this.f12997b, this.c);
    }
}
