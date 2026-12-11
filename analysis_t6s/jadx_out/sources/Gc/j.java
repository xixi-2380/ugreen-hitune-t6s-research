package Gc;

import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.descriptors.AbstractC1973n;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1962c;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e;
import kotlin.reflect.jvm.internal.impl.types.A;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class j implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2332a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final InterfaceC1964e f2333b;

    public j(InterfaceC1964e interfaceC1964e, p273wc.f fVar, A a2, p273wc.a aVar) {
        this.f2333b = interfaceC1964e;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0033  */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean z10;
        switch (this.f2332a) {
            case 0:
                InterfaceC1962c interfaceC1962c = (InterfaceC1962c) obj;
                if (AbstractC1973n.e(interfaceC1962c.getVisibility())) {
                    z10 = false;
                } else {
                    InterfaceC1964e interfaceC1964e = this.f2333b;
                    if (interfaceC1964e == null) {
                        AbstractC1973n.a(3);
                        throw null;
                    }
                    if (AbstractC1973n.c(AbstractC1973n.f34082n, interfaceC1962c, interfaceC1964e) == null) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                }
                return Boolean.valueOf(z10);
            default:
                kotlin.reflect.jvm.internal.impl.types.checker.g kotlinTypeRefiner = (kotlin.reflect.jvm.internal.impl.types.checker.g) obj;
                kotlin.jvm.internal.h.g(kotlinTypeRefiner, "kotlinTypeRefiner");
                kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.c.f(this.f2333b);
                return null;
        }
    }

    public j(InterfaceC1964e interfaceC1964e) {
        this.f2333b = interfaceC1964e;
    }
}
