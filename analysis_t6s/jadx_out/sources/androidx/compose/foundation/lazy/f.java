package androidx.compose.foundation.lazy;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class f implements androidx.compose.foundation.lazy.layout.q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function1 f8800a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.compose.runtime.internal.a f8801b;

    public f(Function1 function1, androidx.compose.runtime.internal.a aVar) {
        this.f8800a = function1;
        this.f8801b = aVar;
    }

    @Override // androidx.compose.foundation.lazy.layout.q
    public final Function1 getKey() {
        return null;
    }

    @Override // androidx.compose.foundation.lazy.layout.q
    public final Function1 getType() {
        return this.f8800a;
    }
}
