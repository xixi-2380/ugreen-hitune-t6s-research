package androidx.compose.foundation.lazy.grid;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class h implements androidx.compose.foundation.lazy.layout.q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function2 f8829a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Function1 f8830b;
    public final androidx.compose.runtime.internal.a c;

    public h(Function2 function2, Function1 function1, androidx.compose.runtime.internal.a aVar) {
        this.f8829a = function2;
        this.f8830b = function1;
        this.c = aVar;
    }

    @Override // androidx.compose.foundation.lazy.layout.q
    public final Function1 getKey() {
        return null;
    }

    @Override // androidx.compose.foundation.lazy.layout.q
    public final Function1 getType() {
        return this.f8830b;
    }
}
