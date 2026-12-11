package androidx.compose.ui.layout;

import java.util.Map;

/* JADX INFO: renamed from: androidx.compose.ui.layout.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0757n implements I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11505a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f11506b;
    public final /* synthetic */ Map c;

    public C0757n(int i3, int i10, Map map) {
        this.f11505a = i3;
        this.f11506b = i10;
        this.c = map;
    }

    @Override // androidx.compose.ui.layout.I
    public final Map a() {
        return this.c;
    }

    @Override // androidx.compose.ui.layout.I
    public final int e() {
        return this.f11505a;
    }

    @Override // androidx.compose.ui.layout.I
    public final int getHeight() {
        return this.f11506b;
    }

    @Override // androidx.compose.ui.layout.I
    public final void b() {
    }
}
