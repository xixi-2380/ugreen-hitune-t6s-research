package p177nc;

import Oc.i;
import java.util.Map;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e;
import kotlin.reflect.jvm.internal.impl.descriptors.M;
import kotlin.reflect.jvm.internal.impl.types.A;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2037w;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class c implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC2037w f36168a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f36169b;
    public final M c;

    public c(A a2, Map map, M m2) {
        if (a2 == null) {
            d(0);
            throw null;
        }
        if (map == null) {
            d(1);
            throw null;
        }
        this.f36168a = a2;
        this.f36169b = map;
        this.c = m2;
    }

    public static /* synthetic */ void d(int i3) {
        String str = (i3 == 3 || i3 == 4 || i3 == 5) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i3 == 3 || i3 == 4 || i3 == 5) ? 2 : 3];
        if (i3 == 1) {
            objArr[0] = "valueArguments";
        } else if (i3 == 2) {
            objArr[0] = "source";
        } else if (i3 == 3 || i3 == 4 || i3 == 5) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptorImpl";
        } else {
            objArr[0] = "annotationType";
        }
        if (i3 == 3) {
            objArr[1] = "getType";
        } else if (i3 == 4) {
            objArr[1] = "getAllValueArguments";
        } else if (i3 != 5) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptorImpl";
        } else {
            objArr[1] = "getSource";
        }
        if (i3 != 3 && i3 != 4 && i3 != 5) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i3 != 3 && i3 != 4 && i3 != 5) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // p177nc.b
    public final Map a() {
        Map map = this.f36169b;
        if (map != null) {
            return map;
        }
        d(4);
        throw null;
    }

    @Override // p177nc.b
    public final M b() {
        M m2 = this.c;
        if (m2 != null) {
            return m2;
        }
        d(5);
        throw null;
    }

    @Override // p177nc.b
    public final kotlin.reflect.jvm.internal.impl.name.c c() {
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
        AbstractC2037w abstractC2037w = this.f36168a;
        if (abstractC2037w != null) {
            return abstractC2037w;
        }
        d(3);
        throw null;
    }

    public final String toString() {
        return kotlin.reflect.jvm.internal.impl.renderer.i.c.w(this, null);
    }
}
