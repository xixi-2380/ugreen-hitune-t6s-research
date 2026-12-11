package p224rc;

import java.util.ArrayList;
import kotlin.jvm.internal.h;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1962c;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.n;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.o;
import yc.c;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class d implements o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final d f37536b = new d();
    public static final d c = new d();

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.o
    public void a(InterfaceC1964e interfaceC1964e, ArrayList arrayList) {
        throw new IllegalStateException("Incomplete hierarchy for class " + interfaceC1964e.getName() + ", unresolved classes " + arrayList);
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.o
    public void b(InterfaceC1962c descriptor) {
        h.g(descriptor, "descriptor");
        throw new IllegalStateException("Cannot infer visibility for " + descriptor);
    }

    public f c(c javaElement) {
        h.g(javaElement, "javaElement");
        return new f((n) javaElement);
    }
}
