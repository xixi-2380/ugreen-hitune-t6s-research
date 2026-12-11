package kotlin.reflect.jvm.internal.impl.builtins.jvm;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor$Kind;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1962c;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1982x;
import p201pc.w;

/* JADX INFO: loaded from: classes5.dex */
public final class f implements Function1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final f f34011b = new f();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34012a = 0;

    public /* synthetic */ f() {
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean z10 = false;
        switch (this.f34012a) {
            case 0:
                InterfaceC1982x module = (InterfaceC1982x) obj;
                e eVar = g.f34013d;
                kotlin.jvm.internal.h.g(module, "module");
                List list = (List) ve.a.G(((w) module.s0(g.f34015f)).f37306f, w.f37303i[0]);
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : list) {
                    if (obj2 instanceof kotlin.reflect.jvm.internal.impl.serialization.deserialization.builtins.c) {
                        arrayList.add(obj2);
                    }
                }
                return (kotlin.reflect.jvm.internal.impl.serialization.deserialization.builtins.c) kotlin.collections.s.C0(arrayList);
            default:
                InterfaceC1962c interfaceC1962c = (InterfaceC1962c) obj;
                if (interfaceC1962c.getKind() == CallableMemberDescriptor$Kind.DECLARATION) {
                    InterfaceC1969j interfaceC1969jG = interfaceC1962c.g();
                    kotlin.jvm.internal.h.e(interfaceC1969jG, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                    String str = d.f33999a;
                    if (d.j.containsKey(Gc.e.g((InterfaceC1964e) interfaceC1969jG))) {
                        z10 = true;
                    }
                }
                return Boolean.valueOf(z10);
        }
    }

    public f(p pVar) {
    }
}
