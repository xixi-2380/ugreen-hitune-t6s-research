package Jc;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.collections.builders.ListBuilder;
import kotlin.collections.y;
import kotlin.jvm.internal.h;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e;
import p201pc.G;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class a implements d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f2993b;

    public a(EmptyList inner) {
        h.g(inner, "inner");
        this.f2993b = inner;
    }

    public final void a(InterfaceC1964e thisDescriptor, ArrayList arrayList, U2.a c) {
        h.g(thisDescriptor, "thisDescriptor");
        h.g(c, "c");
        Iterator it = this.f2993b.iterator();
        while (it.hasNext()) {
            ((a) ((d) it.next())).a(thisDescriptor, arrayList, c);
        }
    }

    public final void b(InterfaceC1964e thisDescriptor, kotlin.reflect.jvm.internal.impl.name.h name, ArrayList arrayList, U2.a c) {
        h.g(thisDescriptor, "thisDescriptor");
        h.g(name, "name");
        h.g(c, "c");
        Iterator it = this.f2993b.iterator();
        while (it.hasNext()) {
            ((a) ((d) it.next())).b(thisDescriptor, name, arrayList, c);
        }
    }

    public final void c(InterfaceC1964e thisDescriptor, kotlin.reflect.jvm.internal.impl.name.h name, ListBuilder listBuilder, U2.a c) {
        h.g(thisDescriptor, "thisDescriptor");
        h.g(name, "name");
        h.g(c, "c");
        Iterator it = this.f2993b.iterator();
        while (it.hasNext()) {
            ((a) ((d) it.next())).c(thisDescriptor, name, listBuilder, c);
        }
    }

    public final void d(InterfaceC1964e thisDescriptor, kotlin.reflect.jvm.internal.impl.name.h name, ArrayList arrayList, U2.a c) {
        h.g(thisDescriptor, "thisDescriptor");
        h.g(name, "name");
        h.g(c, "c");
        Iterator it = this.f2993b.iterator();
        while (it.hasNext()) {
            ((a) ((d) it.next())).d(thisDescriptor, name, arrayList, c);
        }
    }

    public final ArrayList e(InterfaceC1964e thisDescriptor, U2.a c) {
        h.g(thisDescriptor, "thisDescriptor");
        h.g(c, "c");
        ArrayList arrayList = new ArrayList();
        Iterator it = this.f2993b.iterator();
        while (it.hasNext()) {
            y.l0(((a) ((d) it.next())).e(thisDescriptor, c), arrayList);
        }
        return arrayList;
    }

    public final ArrayList f(InterfaceC1964e thisDescriptor, U2.a c) {
        h.g(thisDescriptor, "thisDescriptor");
        h.g(c, "c");
        ArrayList arrayList = new ArrayList();
        Iterator it = this.f2993b.iterator();
        while (it.hasNext()) {
            y.l0(((a) ((d) it.next())).f(thisDescriptor, c), arrayList);
        }
        return arrayList;
    }

    public final ArrayList g(InterfaceC1964e thisDescriptor, U2.a c) {
        h.g(thisDescriptor, "thisDescriptor");
        h.g(c, "c");
        ArrayList arrayList = new ArrayList();
        Iterator it = this.f2993b.iterator();
        while (it.hasNext()) {
            y.l0(((a) ((d) it.next())).g(thisDescriptor, c), arrayList);
        }
        return arrayList;
    }

    public final G h(InterfaceC1964e interfaceC1964e, G propertyDescriptor, U2.a c) {
        h.g(propertyDescriptor, "propertyDescriptor");
        h.g(c, "c");
        Iterator it = this.f2993b.iterator();
        while (it.hasNext()) {
            propertyDescriptor = ((a) ((d) it.next())).h(interfaceC1964e, propertyDescriptor, c);
        }
        return propertyDescriptor;
    }
}
