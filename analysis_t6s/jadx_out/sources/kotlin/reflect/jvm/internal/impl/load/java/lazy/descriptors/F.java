package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2037w;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class F extends B {
    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.B
    public void n(ArrayList arrayList, kotlin.reflect.jvm.internal.impl.name.h name) {
        kotlin.jvm.internal.h.g(name, "name");
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.B
    public final p201pc.u p() {
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.B
    public final A s(kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.s method, ArrayList arrayList, AbstractC2037w abstractC2037w, List valueParameters) {
        kotlin.jvm.internal.h.g(method, "method");
        kotlin.jvm.internal.h.g(valueParameters, "valueParameters");
        return new A(abstractC2037w, valueParameters, arrayList, EmptyList.INSTANCE);
    }
}
