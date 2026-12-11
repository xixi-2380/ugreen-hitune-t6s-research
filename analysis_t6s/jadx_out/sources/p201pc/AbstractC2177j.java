package p201pc;

import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j;
import kotlin.reflect.jvm.internal.impl.descriptors.M;
import kotlin.reflect.jvm.internal.impl.name.h;
import kotlin.reflect.jvm.internal.impl.storage.n;

/* JADX INFO: renamed from: pc.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC2177j extends AbstractC2169b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final InterfaceC1969j f37240e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final M f37241f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC2177j(n nVar, InterfaceC1969j interfaceC1969j, h hVar, M m2) {
        super(nVar, hVar);
        if (nVar == null) {
            k(0);
            throw null;
        }
        if (interfaceC1969j == null) {
            k(1);
            throw null;
        }
        if (hVar == null) {
            k(2);
            throw null;
        }
        this.f37240e = interfaceC1969j;
        this.f37241f = m2;
    }

    public static /* synthetic */ void k(int i3) {
        String str = (i3 == 4 || i3 == 5) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i3 == 4 || i3 == 5) ? 2 : 3];
        if (i3 == 1) {
            objArr[0] = "containingDeclaration";
        } else if (i3 == 2) {
            objArr[0] = "name";
        } else if (i3 == 3) {
            objArr[0] = "source";
        } else if (i3 == 4 || i3 == 5) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassDescriptorBase";
        } else {
            objArr[0] = "storageManager";
        }
        if (i3 == 4) {
            objArr[1] = "getContainingDeclaration";
        } else if (i3 != 5) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassDescriptorBase";
        } else {
            objArr[1] = "getSource";
        }
        if (i3 != 4 && i3 != 5) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i3 != 4 && i3 != 5) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1970k
    public final M b() {
        M m2 = this.f37241f;
        if (m2 != null) {
            return m2;
        }
        k(5);
        throw null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j
    public final InterfaceC1969j g() {
        InterfaceC1969j interfaceC1969j = this.f37240e;
        if (interfaceC1969j != null) {
            return interfaceC1969j;
        }
        k(4);
        throw null;
    }

    public boolean isExternal() {
        return false;
    }
}
