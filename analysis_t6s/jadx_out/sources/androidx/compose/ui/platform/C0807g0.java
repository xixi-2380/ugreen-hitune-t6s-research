package androidx.compose.ui.platform;

/* JADX INFO: renamed from: androidx.compose.ui.platform.g0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0807g0 implements androidx.compose.runtime.saveable.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p051dc.a f11952a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.runtime.saveable.h f11953b;

    public C0807g0(androidx.compose.runtime.saveable.h hVar, p051dc.a aVar) {
        this.f11952a = aVar;
        this.f11953b = hVar;
    }

    @Override // androidx.compose.runtime.saveable.g
    public final boolean c(Object obj) {
        return this.f11953b.c(obj);
    }

    @Override // androidx.compose.runtime.saveable.g
    public final Object d(String str) {
        return this.f11953b.d(str);
    }

    @Override // androidx.compose.runtime.saveable.g
    public final androidx.compose.runtime.saveable.f e(String str, p051dc.a aVar) {
        return this.f11953b.e(str, aVar);
    }
}
