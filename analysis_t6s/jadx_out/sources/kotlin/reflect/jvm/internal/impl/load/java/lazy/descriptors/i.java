package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import java.util.Comparator;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class i implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return R5.a.l(kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.c.g((InterfaceC1964e) obj).b(), kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.c.g((InterfaceC1964e) obj2).b());
    }
}
