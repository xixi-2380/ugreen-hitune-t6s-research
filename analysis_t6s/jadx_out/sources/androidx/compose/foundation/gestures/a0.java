package androidx.compose.foundation.gestures;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class a0 implements Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b0 f8488a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Function1 f8489b;

    public a0(b0 b0Var, Function1 function1) {
        this.f8488a = b0Var;
        this.f8489b = function1;
    }

    @Override // androidx.compose.foundation.gestures.Q
    public final float a(float f10) {
        b0 b0Var = this.f8488a;
        long j = ((F.c) this.f8489b.invoke(new F.c(b0Var.d(f10)))).f1553a;
        return b0Var.f8503b == Orientation.Horizontal ? F.c.d(j) : F.c.e(j);
    }
}
