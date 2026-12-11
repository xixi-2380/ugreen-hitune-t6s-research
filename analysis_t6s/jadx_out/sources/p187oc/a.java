package p187oc;

import java.util.Collection;
import kotlin.collections.EmptyList;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e;
import kotlin.reflect.jvm.internal.impl.name.h;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.s;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class a implements b, d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f36401b = new a(0);
    public static final a c = new a(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f36402d = new a(2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f36403a;

    public /* synthetic */ a(int i3) {
        this.f36403a = i3;
    }

    @Override // p187oc.b
    public Collection a(h name, InterfaceC1964e classDescriptor) {
        kotlin.jvm.internal.h.g(name, "name");
        kotlin.jvm.internal.h.g(classDescriptor, "classDescriptor");
        return EmptyList.INSTANCE;
    }

    @Override // p187oc.d
    public boolean b(InterfaceC1964e classDescriptor, s sVar) {
        switch (this.f36403a) {
            case 1:
                kotlin.jvm.internal.h.g(classDescriptor, "classDescriptor");
                return true;
            default:
                kotlin.jvm.internal.h.g(classDescriptor, "classDescriptor");
                return !sVar.getAnnotations().m(e.f36404a);
        }
    }

    @Override // p187oc.b
    public Collection c(InterfaceC1964e interfaceC1964e) {
        return EmptyList.INSTANCE;
    }

    @Override // p187oc.b
    public Collection d(InterfaceC1964e interfaceC1964e) {
        return EmptyList.INSTANCE;
    }

    @Override // p187oc.b
    public Collection e(InterfaceC1964e classDescriptor) {
        kotlin.jvm.internal.h.g(classDescriptor, "classDescriptor");
        return EmptyList.INSTANCE;
    }
}
