package p201pc;

import Gc.e;
import Lc.s;
import com.swmansion.rnscreens.Y;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1966g;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j;
import kotlin.reflect.jvm.internal.impl.name.h;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.c;
import kotlin.reflect.jvm.internal.impl.storage.i;
import kotlin.reflect.jvm.internal.impl.storage.k;
import kotlin.reflect.jvm.internal.impl.storage.n;
import kotlin.reflect.jvm.internal.impl.types.A;
import kotlin.reflect.jvm.internal.impl.types.P;
import kotlin.reflect.jvm.internal.impl.types.S;
import kotlin.reflect.jvm.internal.impl.types.checker.f;
import kotlin.reflect.jvm.internal.impl.types.checker.g;

/* JADX INFO: renamed from: pc.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC2169b extends y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f37226a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i f37227b;
    public final i c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final i f37228d;

    public AbstractC2169b(n nVar, h hVar) {
        if (nVar == null) {
            k(0);
            throw null;
        }
        if (hVar == null) {
            k(1);
            throw null;
        }
        this.f37226a = hVar;
        k kVar = (k) nVar;
        this.f37227b = new i(kVar, new C2168a(this, 0));
        this.c = new i(kVar, new C2168a(this, 1));
        this.f37228d = new i(kVar, new C2168a(this, 2));
    }

    public static /* synthetic */ void k(int i3) {
        String str = (i3 == 2 || i3 == 3 || i3 == 4 || i3 == 5 || i3 == 6 || i3 == 9 || i3 == 12 || i3 == 14 || i3 == 16 || i3 == 17 || i3 == 19 || i3 == 20) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i3 == 2 || i3 == 3 || i3 == 4 || i3 == 5 || i3 == 6 || i3 == 9 || i3 == 12 || i3 == 14 || i3 == 16 || i3 == 17 || i3 == 19 || i3 == 20) ? 2 : 3];
        switch (i3) {
            case 1:
                objArr[0] = "name";
                break;
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 9:
            case 12:
            case 14:
            case 16:
            case 17:
            case 19:
            case 20:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractClassDescriptor";
                break;
            case 7:
            case 13:
                objArr[0] = "typeArguments";
                break;
            case 8:
            case 11:
                objArr[0] = "kotlinTypeRefiner";
                break;
            case 10:
            case 15:
                objArr[0] = "typeSubstitution";
                break;
            case 18:
                objArr[0] = "substitutor";
                break;
            default:
                objArr[0] = "storageManager";
                break;
        }
        if (i3 == 2) {
            objArr[1] = "getName";
        } else if (i3 == 3) {
            objArr[1] = "getOriginal";
        } else if (i3 == 4) {
            objArr[1] = "getUnsubstitutedInnerClassesScope";
        } else if (i3 == 5) {
            objArr[1] = "getThisAsReceiverParameter";
        } else if (i3 == 6) {
            objArr[1] = "getContextReceivers";
        } else if (i3 == 9 || i3 == 12 || i3 == 14 || i3 == 16) {
            objArr[1] = "getMemberScope";
        } else if (i3 == 17) {
            objArr[1] = "getUnsubstitutedMemberScope";
        } else if (i3 == 19) {
            objArr[1] = "substitute";
        } else if (i3 != 20) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractClassDescriptor";
        } else {
            objArr[1] = "getDefaultType";
        }
        switch (i3) {
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 9:
            case 12:
            case 14:
            case 16:
            case 17:
            case 19:
            case 20:
                break;
            case 7:
            case 8:
            case 10:
            case 11:
            case 13:
            case 15:
                objArr[2] = "getMemberScope";
                break;
            case 18:
                objArr[2] = "substitute";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i3 != 2 && i3 != 3 && i3 != 4 && i3 != 5 && i3 != 6 && i3 != 9 && i3 != 12 && i3 != 14 && i3 != 16 && i3 != 17 && i3 != 19 && i3 != 20) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e
    public final u S0() {
        u uVar = (u) this.f37228d.invoke();
        if (uVar != null) {
            return uVar;
        }
        k(5);
        throw null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e
    public Lc.n Z() {
        Lc.n nVar = (Lc.n) this.c.invoke();
        if (nVar != null) {
            return nVar;
        }
        k(4);
        throw null;
    }

    @Override // p201pc.y, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j
    public final InterfaceC1966g a() {
        return this;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e
    public Lc.n b0() {
        c.i(e.d(this));
        Lc.n nVarJ = j(f.f34853a);
        if (nVarJ != null) {
            return nVarJ;
        }
        k(17);
        throw null;
    }

    @Override // p201pc.y
    public Lc.n d(P p3, g gVar) {
        if (!p3.e()) {
            return new s(j(gVar), new S(p3));
        }
        Lc.n nVarJ = j(gVar);
        if (nVarJ != null) {
            return nVarJ;
        }
        k(12);
        throw null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e
    public List d0() {
        List list = Collections.EMPTY_LIST;
        if (list != null) {
            return list;
        }
        k(6);
        throw null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j
    public final h getName() {
        h hVar = this.f37226a;
        if (hVar != null) {
            return hVar;
        }
        k(2);
        throw null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1966g
    public final A l() {
        A a2 = (A) this.f37227b.invoke();
        if (a2 != null) {
            return a2;
        }
        k(20);
        throw null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.O
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public InterfaceC1964e c(S s10) {
        if (s10 != null) {
            return s10.f34843a.e() ? this : new x(this, s10);
        }
        k(18);
        throw null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j
    public final Object q0(Y y6, Object obj) {
        return y6.m(this, obj);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e
    public final Lc.n x0(P p3) {
        c.i(e.d(this));
        Lc.n nVarD = d(p3, f.f34853a);
        if (nVarD != null) {
            return nVarD;
        }
        k(16);
        throw null;
    }

    @Override // p201pc.y, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j
    public final InterfaceC1969j a() {
        return this;
    }

    @Override // p201pc.y, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j
    public final InterfaceC1964e a() {
        return this;
    }
}
