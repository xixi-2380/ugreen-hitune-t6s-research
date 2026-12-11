package androidx.compose.foundation.lazy.staggeredgrid;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class c extends androidx.compose.foundation.lazy.layout.t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final B5.b f9029a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final org.bouncycastle.jcajce.util.a f9030b;

    public c(Function1 function1) {
        B5.b bVar = new B5.b(6);
        this.f9029a = bVar;
        this.f9030b = new org.bouncycastle.jcajce.util.a(bVar, 18);
        function1.invoke(this);
    }

    @Override // androidx.compose.foundation.lazy.layout.t
    public final B5.b m() {
        return this.f9029a;
    }
}
