package androidx.compose.animation.core;

import androidx.compose.runtime.Q0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class Q implements Q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final V f8174a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Function1 f8175b;
    public Lambda c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ S f8176d;

    /* JADX WARN: Multi-variable type inference failed */
    public Q(S s10, V v3, Function1 function1, Function1 function2) {
        this.f8176d = s10;
        this.f8174a = v3;
        this.f8175b = function1;
        this.c = (Lambda) function2;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.Lambda] */
    /* JADX WARN: Type inference failed for: r1v5, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.Lambda] */
    public final void b(T t3) {
        Object objInvoke = this.c.invoke(t3.a());
        boolean zD = this.f8176d.c.d();
        V v3 = this.f8174a;
        if (zD) {
            v3.e(this.c.invoke(t3.b()), objInvoke, (InterfaceC0394w) this.f8175b.invoke(t3));
        } else {
            v3.f(objInvoke, (InterfaceC0394w) this.f8175b.invoke(t3));
        }
    }

    @Override // androidx.compose.runtime.Q0
    public final Object getValue() {
        b(this.f8176d.c.c());
        return this.f8174a.f8187h.getValue();
    }
}
