package androidx.compose.foundation.pager;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class j implements androidx.compose.foundation.lazy.layout.q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function1 f9104a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p051dc.p f9105b;

    public j(Function1 function1, p051dc.p pVar) {
        this.f9104a = function1;
        this.f9105b = pVar;
    }

    @Override // androidx.compose.foundation.lazy.layout.q
    public final Function1 getKey() {
        return this.f9104a;
    }
}
