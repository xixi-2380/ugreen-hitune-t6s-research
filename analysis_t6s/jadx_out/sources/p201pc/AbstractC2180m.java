package p201pc;

import Ac.c;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j;
import kotlin.reflect.jvm.internal.impl.name.h;
import kotlin.reflect.jvm.internal.impl.renderer.i;
import p177nc.g;

/* JADX INFO: renamed from: pc.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC2180m extends c implements InterfaceC1969j {
    public final h c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC2180m(g gVar, h hVar) {
        super(gVar);
        if (gVar == null) {
            T0(0);
            throw null;
        }
        if (hVar == null) {
            T0(1);
            throw null;
        }
        this.c = hVar;
    }

    public static String E1(InterfaceC1969j interfaceC1969j) {
        try {
            String str = i.f34574e.v(interfaceC1969j) + "[" + interfaceC1969j.getClass().getSimpleName() + "@" + Integer.toHexString(System.identityHashCode(interfaceC1969j)) + "]";
            if (str != null) {
                return str;
            }
            T0(5);
            throw null;
        } catch (Throwable unused) {
            String str2 = interfaceC1969j.getClass().getSimpleName() + " " + interfaceC1969j.getName();
            if (str2 != null) {
                return str2;
            }
            T0(6);
            throw null;
        }
    }

    public static /* synthetic */ void T0(int i3) {
        String str = (i3 == 2 || i3 == 3 || i3 == 5 || i3 == 6) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i3 == 2 || i3 == 3 || i3 == 5 || i3 == 6) ? 2 : 3];
        switch (i3) {
            case 1:
                objArr[0] = "name";
                break;
            case 2:
            case 3:
            case 5:
            case 6:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/DeclarationDescriptorImpl";
                break;
            case 4:
                objArr[0] = "descriptor";
                break;
            default:
                objArr[0] = "annotations";
                break;
        }
        if (i3 == 2) {
            objArr[1] = "getName";
        } else if (i3 == 3) {
            objArr[1] = "getOriginal";
        } else if (i3 == 5 || i3 == 6) {
            objArr[1] = "toString";
        } else {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/DeclarationDescriptorImpl";
        }
        if (i3 != 2 && i3 != 3) {
            if (i3 == 4) {
                objArr[2] = "toString";
            } else if (i3 != 5 && i3 != 6) {
                objArr[2] = "<init>";
            }
        }
        String str2 = String.format(str, objArr);
        if (i3 != 2 && i3 != 3 && i3 != 5 && i3 != 6) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j
    public final h getName() {
        h hVar = this.c;
        if (hVar != null) {
            return hVar;
        }
        T0(2);
        throw null;
    }

    @Override // Ac.c
    public String toString() {
        return E1(this);
    }

    public InterfaceC1969j a() {
        return this;
    }
}
