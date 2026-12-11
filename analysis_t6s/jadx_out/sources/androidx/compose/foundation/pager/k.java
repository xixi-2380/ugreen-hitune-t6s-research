package androidx.compose.foundation.pager;

import androidx.compose.foundation.lazy.layout.t;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class k extends t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function1 f9106a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final B5.b f9107b;

    public k(p051dc.p pVar, Function1 function1, int i3) {
        this.f9106a = function1;
        B5.b bVar = new B5.b(6);
        bVar.c(i3, new j(function1, pVar));
        this.f9107b = bVar;
    }

    @Override // androidx.compose.foundation.lazy.layout.t
    public final B5.b m() {
        return this.f9107b;
    }
}
