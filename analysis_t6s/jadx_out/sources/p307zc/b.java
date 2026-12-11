package p307zc;

import Oc.i;
import java.util.Map;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e;
import kotlin.reflect.jvm.internal.impl.descriptors.M;
import kotlin.reflect.jvm.internal.impl.name.c;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2037w;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class b implements p177nc.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f39612a = new b();

    @Override // p177nc.b
    public final Map a() {
        throw new IllegalStateException("No methods should be called on this descriptor. Only its presence matters");
    }

    @Override // p177nc.b
    public final M b() {
        throw new IllegalStateException("No methods should be called on this descriptor. Only its presence matters");
    }

    @Override // p177nc.b
    public final c c() {
        InterfaceC1964e interfaceC1964eD = kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.c.d(this);
        if (interfaceC1964eD != null) {
            if (i.f(interfaceC1964eD)) {
                interfaceC1964eD = null;
            }
            if (interfaceC1964eD != null) {
                return kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.c.c(interfaceC1964eD);
            }
        }
        return null;
    }

    @Override // p177nc.b
    public final AbstractC2037w getType() {
        throw new IllegalStateException("No methods should be called on this descriptor. Only its presence matters");
    }

    public final String toString() {
        return "[EnhancedType]";
    }
}
