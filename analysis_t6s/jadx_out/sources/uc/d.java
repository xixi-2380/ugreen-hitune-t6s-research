package uc;

import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1971l;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1982x;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2037w;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import p152lc.n;
import p201pc.Q;

/* JADX INFO: loaded from: classes5.dex */
public final class d implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f37848a = new d();

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        AbstractC2037w type;
        InterfaceC1982x module = (InterfaceC1982x) obj;
        Object obj2 = e.f37849a;
        kotlin.jvm.internal.h.g(module, "module");
        InterfaceC1971l interfaceC1971lI = p000a.a.I(c.f37846b, module.f().i(n.f35744t));
        return (interfaceC1971lI == null || (type = ((Q) interfaceC1971lI).getType()) == null) ? Oc.i.c(ErrorTypeKind.UNMAPPED_ANNOTATION_TARGET_TYPE, new String[0]) : type;
    }
}
