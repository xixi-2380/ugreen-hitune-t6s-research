package p201pc;

import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1970k;
import kotlin.reflect.jvm.internal.impl.descriptors.M;
import kotlin.reflect.jvm.internal.impl.name.h;
import p177nc.g;

/* JADX INFO: renamed from: pc.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC2181n extends AbstractC2180m implements InterfaceC1970k {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final InterfaceC1969j f37248d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final M f37249e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC2181n(InterfaceC1969j interfaceC1969j, g gVar, h hVar, M m2) {
        super(gVar, hVar);
        if (interfaceC1969j == null) {
            T0(0);
            throw null;
        }
        if (gVar == null) {
            T0(1);
            throw null;
        }
        if (hVar == null) {
            T0(2);
            throw null;
        }
        if (m2 == null) {
            T0(3);
            throw null;
        }
        this.f37248d = interfaceC1969j;
        this.f37249e = m2;
    }

    public static /* synthetic */ void T0(int i3) {
        String str = (i3 == 4 || i3 == 5 || i3 == 6) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i3 == 4 || i3 == 5 || i3 == 6) ? 2 : 3];
        switch (i3) {
            case 1:
                objArr[0] = "annotations";
                break;
            case 2:
                objArr[0] = "name";
                break;
            case 3:
                objArr[0] = "source";
                break;
            case 4:
            case 5:
            case 6:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/DeclarationDescriptorNonRootImpl";
                break;
            default:
                objArr[0] = "containingDeclaration";
                break;
        }
        if (i3 == 4) {
            objArr[1] = "getOriginal";
        } else if (i3 == 5) {
            objArr[1] = "getContainingDeclaration";
        } else if (i3 != 6) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/DeclarationDescriptorNonRootImpl";
        } else {
            objArr[1] = "getSource";
        }
        if (i3 != 4 && i3 != 5 && i3 != 6) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i3 != 4 && i3 != 5 && i3 != 6) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    public M b() {
        M m2 = this.f37249e;
        if (m2 != null) {
            return m2;
        }
        T0(6);
        throw null;
    }

    public InterfaceC1969j g() {
        InterfaceC1969j interfaceC1969j = this.f37248d;
        if (interfaceC1969j != null) {
            return interfaceC1969j;
        }
        T0(5);
        throw null;
    }

    @Override // p201pc.AbstractC2180m, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j
    /* JADX INFO: renamed from: F1 */
    public InterfaceC1970k a() {
        return this;
    }
}
