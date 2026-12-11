package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.InterfaceC1944d;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.types.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC2024i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ kotlin.reflect.y[] f34882a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final A3.e f34883b;

    static {
        kotlin.jvm.internal.l lVar = kotlin.jvm.internal.k.f33897a;
        f34882a = new kotlin.reflect.y[]{lVar.h(new PropertyReference1Impl(lVar.c(AbstractC2024i.class, "descriptors"), "annotationsAttribute", "getAnnotationsAttribute(Lorg/jetbrains/kotlin/types/TypeAttributes;)Lorg/jetbrains/kotlin/types/AnnotationsTypeAttribute;"))};
        kotlin.reflect.jvm.internal.impl.load.java.z zVar = H.f34826b;
        InterfaceC1944d interfaceC1944dB = lVar.b(C2023h.class);
        zVar.getClass();
        String strV = interfaceC1944dB.v();
        kotlin.jvm.internal.h.d(strV);
        f34883b = new A3.e(zVar.c0(strV), 5);
    }

    public static final p177nc.g a(H h10) {
        p177nc.g gVar;
        kotlin.jvm.internal.h.g(h10, "<this>");
        C2023h c2023h = (C2023h) f34883b.getValue(h10, f34882a[0]);
        return (c2023h == null || (gVar = c2023h.f34881a) == null) ? p177nc.f.f36174a : gVar;
    }
}
