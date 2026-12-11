package kotlin.reflect.jvm.internal;

import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes5.dex */
public final class l0 implements p051dc.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34916a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final o0 f34917b;

    public /* synthetic */ l0(o0 o0Var, int i3) {
        this.f34916a = i3;
        this.f34917b = o0Var;
    }

    @Override // p051dc.a
    public final Object invoke() {
        switch (this.f34916a) {
            case 0:
                o0 o0Var = this.f34917b;
                return o0Var.a(o0Var.f34930a);
            default:
                t0 t0Var = this.f34917b.f34931b;
                Type type = t0Var != null ? (Type) t0Var.invoke() : null;
                kotlin.jvm.internal.h.d(type);
                return kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.d.c(type);
        }
    }
}
