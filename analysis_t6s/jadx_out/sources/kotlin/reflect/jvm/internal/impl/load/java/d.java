package kotlin.reflect.jvm.internal.impl.load.java;

import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1977s;
import p201pc.AbstractC2180m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class d extends C {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final /* synthetic */ int f34159l = 0;

    /* JADX WARN: Multi-variable type inference failed */
    public static final InterfaceC1977s a(InterfaceC1977s functionDescriptor) {
        kotlin.jvm.internal.h.g(functionDescriptor, "functionDescriptor");
        kotlin.reflect.jvm.internal.impl.name.h name = ((AbstractC2180m) functionDescriptor).getName();
        kotlin.jvm.internal.h.f(name, "getName(...)");
        if (b(name)) {
            return (InterfaceC1977s) kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.c.b(functionDescriptor, C1987c.f34152b);
        }
        return null;
    }

    public static boolean b(kotlin.reflect.jvm.internal.impl.name.h hVar) {
        kotlin.jvm.internal.h.g(hVar, "<this>");
        return C.f34144e.contains(hVar);
    }
}
