package p201pc;

import com.swmansion.rnscreens.Y;
import java.util.List;
import kotlin.m;
import kotlin.reflect.jvm.internal.C2048u;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1966g;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1970k;
import kotlin.reflect.jvm.internal.impl.descriptors.M;
import kotlin.reflect.jvm.internal.impl.descriptors.N;
import kotlin.reflect.jvm.internal.impl.descriptors.Q;
import kotlin.reflect.jvm.internal.impl.name.h;
import kotlin.reflect.jvm.internal.impl.storage.i;
import kotlin.reflect.jvm.internal.impl.storage.k;
import kotlin.reflect.jvm.internal.impl.storage.n;
import kotlin.reflect.jvm.internal.impl.types.A;
import kotlin.reflect.jvm.internal.impl.types.K;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import p129jc.C1905b;
import p177nc.g;

/* JADX INFO: renamed from: pc.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC2175h extends AbstractC2181n implements Q {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Variance f37235f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f37236g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f37237h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final i f37238i;
    public final i j;
    public final k k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC2175h(n nVar, InterfaceC1969j interfaceC1969j, g gVar, h hVar, Variance variance, boolean z10, int i3, N n6) {
        super(interfaceC1969j, gVar, hVar, M.f34062q1);
        if (nVar == null) {
            T0(0);
            throw null;
        }
        if (interfaceC1969j == null) {
            T0(1);
            throw null;
        }
        if (gVar == null) {
            T0(2);
            throw null;
        }
        if (hVar == null) {
            T0(3);
            throw null;
        }
        if (variance == null) {
            T0(4);
            throw null;
        }
        if (n6 == null) {
            T0(6);
            throw null;
        }
        this.f37235f = variance;
        this.f37236g = z10;
        this.f37237h = i3;
        C2048u c2048u = new C2048u(this, nVar, n6);
        k kVar = (k) nVar;
        this.f37238i = new i(kVar, c2048u);
        this.j = new i(kVar, new C1905b(this, hVar, 12));
        this.k = kVar;
    }

    public static /* synthetic */ void T0(int i3) {
        String str;
        int i10;
        switch (i3) {
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
                str = "@NotNull method %s.%s must not return null";
                break;
            case 12:
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i3) {
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
                i10 = 2;
                break;
            case 12:
            default:
                i10 = 3;
                break;
        }
        Object[] objArr = new Object[i10];
        switch (i3) {
            case 1:
                objArr[0] = "containingDeclaration";
                break;
            case 2:
                objArr[0] = "annotations";
                break;
            case 3:
                objArr[0] = "name";
                break;
            case 4:
                objArr[0] = "variance";
                break;
            case 5:
                objArr[0] = "source";
                break;
            case 6:
                objArr[0] = "supertypeLoopChecker";
                break;
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractTypeParameterDescriptor";
                break;
            case 12:
                objArr[0] = "bounds";
                break;
            default:
                objArr[0] = "storageManager";
                break;
        }
        switch (i3) {
            case 7:
                objArr[1] = "getVariance";
                break;
            case 8:
                objArr[1] = "getUpperBounds";
                break;
            case 9:
                objArr[1] = "getTypeConstructor";
                break;
            case 10:
                objArr[1] = "getDefaultType";
                break;
            case 11:
                objArr[1] = "getOriginal";
                break;
            case 12:
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractTypeParameterDescriptor";
                break;
            case 13:
                objArr[1] = "processBoundsWithoutCycles";
                break;
            case 14:
                objArr[1] = "getStorageManager";
                break;
        }
        switch (i3) {
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
                break;
            case 12:
                objArr[2] = "processBoundsWithoutCycles";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i3) {
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
                throw new IllegalStateException(str2);
            case 12:
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.Q
    public final boolean D() {
        return this.f37236g;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.Q
    public final Variance F() {
        Variance variance = this.f37235f;
        if (variance != null) {
            return variance;
        }
        T0(7);
        throw null;
    }

    public List G1(List list) {
        if (list == null) {
            T0(12);
            throw null;
        }
        if (list != null) {
            return list;
        }
        T0(13);
        throw null;
    }

    public abstract List H1();

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.Q
    public final n S() {
        k kVar = this.k;
        if (kVar != null) {
            return kVar;
        }
        T0(14);
        throw null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.Q
    public final boolean Y() {
        return false;
    }

    @Override // p201pc.AbstractC2181n, p201pc.AbstractC2180m, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j
    public final InterfaceC1966g a() {
        return this;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.Q
    public final int getIndex() {
        return this.f37237h;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.Q
    public final List getUpperBounds() {
        List listR = ((C2174g) x()).r();
        if (listR != null) {
            return listR;
        }
        T0(8);
        throw null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1966g
    public final A l() {
        A a2 = (A) this.j.invoke();
        if (a2 != null) {
            return a2;
        }
        T0(10);
        throw null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j
    public final Object q0(Y y6, Object obj) {
        switch (y6.f26120a) {
            case 19:
                return null;
            default:
                ((kotlin.reflect.jvm.internal.impl.renderer.i) y6.f26121b).a0(this, (StringBuilder) obj, true);
                return m.f33901a;
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1966g
    public final K x() {
        K k = (K) this.f37238i.invoke();
        if (k != null) {
            return k;
        }
        T0(9);
        throw null;
    }

    @Override // p201pc.AbstractC2181n, p201pc.AbstractC2180m, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j
    public final InterfaceC1969j a() {
        return this;
    }

    @Override // p201pc.AbstractC2181n, p201pc.AbstractC2180m, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j
    public final Q a() {
        return this;
    }

    @Override // p201pc.AbstractC2181n
    /* JADX INFO: renamed from: F1 */
    public final InterfaceC1970k a() {
        return this;
    }
}
