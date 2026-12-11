package kotlinx.coroutines;

import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class r0 extends x0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Continuation f35344d;

    public r0(kotlin.coroutines.h hVar, Function2 function2) {
        super(hVar, false);
        this.f35344d = J.c.r(function2, this, this);
    }

    @Override // kotlinx.coroutines.p0
    public final void f0() {
        try {
            kotlinx.coroutines.internal.a.h(Result.m708constructorimpl(kotlin.m.f33901a), J.c.J(this.f35344d));
        } catch (Throwable th) {
            resumeWith(Result.m708constructorimpl(kotlin.f.a(th)));
            throw th;
        }
    }
}
