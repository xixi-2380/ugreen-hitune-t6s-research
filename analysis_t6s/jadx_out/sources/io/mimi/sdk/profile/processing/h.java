package io.mimi.sdk.profile.processing;

import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.D;
import kotlinx.coroutines.x0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final D0.a f31885a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f31886b;
    public x0 c;

    public h(D0.a aVar, long j) {
        this.f31885a = aVar;
        this.f31886b = j;
    }

    public final void a(Function1 function1) {
        x0 x0Var = this.c;
        if (x0Var != null) {
            x0Var.a(null);
        }
        this.c = D.A(this.f31885a, null, null, new DebounceExecutor$execute$2(this, function1, null), 3);
    }
}
