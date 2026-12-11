package Gc;

import com.quick.qt.analytics.pro.az;
import java.util.Collection;
import kotlin.collections.s;
import kotlin.jvm.functions.Function2;
import kotlin.reflect.jvm.internal.impl.descriptors.C;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor$Kind;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1961b;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1962c;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1979u;
import kotlin.reflect.jvm.internal.impl.descriptors.M;
import kotlin.reflect.jvm.internal.impl.descriptors.Q;
import kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil$OverrideCompatibilityInfo$Result;
import kotlin.reflect.jvm.internal.impl.types.K;
import p201pc.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class c implements kotlin.reflect.jvm.internal.impl.types.checker.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f2327a = new c();

    public static /* synthetic */ void b(int i3) {
        Object[] objArr = new Object[3];
        if (i3 != 1) {
            objArr[0] = az.av;
        } else {
            objArr[0] = "b";
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/OverridingUtil$1";
        objArr[2] = "equals";
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    public static M e(InterfaceC1961b interfaceC1961b) {
        while (interfaceC1961b instanceof InterfaceC1962c) {
            InterfaceC1962c interfaceC1962c = (InterfaceC1962c) interfaceC1961b;
            if (interfaceC1962c.getKind() != CallableMemberDescriptor$Kind.FAKE_OVERRIDE) {
                break;
            }
            Collection collectionH = interfaceC1962c.h();
            kotlin.jvm.internal.h.f(collectionH, "getOverriddenDescriptors(...)");
            interfaceC1961b = (InterfaceC1962c) s.U0(collectionH);
            if (interfaceC1961b == null) {
                return null;
            }
        }
        return interfaceC1961b.b();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.c
    public boolean a(K k, K k2) {
        if (k == null) {
            b(0);
            throw null;
        }
        if (k2 != null) {
            return k.equals(k2);
        }
        b(1);
        throw null;
    }

    public boolean c(InterfaceC1969j interfaceC1969j, InterfaceC1969j interfaceC1969j2, boolean z10) {
        if ((interfaceC1969j instanceof InterfaceC1964e) && (interfaceC1969j2 instanceof InterfaceC1964e)) {
            return kotlin.jvm.internal.h.b(((InterfaceC1964e) interfaceC1969j).x(), ((InterfaceC1964e) interfaceC1969j2).x());
        }
        if ((interfaceC1969j instanceof Q) && (interfaceC1969j2 instanceof Q)) {
            return d((Q) interfaceC1969j, (Q) interfaceC1969j2, z10, a.f2324a);
        }
        if (!(interfaceC1969j instanceof InterfaceC1961b) || !(interfaceC1969j2 instanceof InterfaceC1961b)) {
            return ((interfaceC1969j instanceof C) && (interfaceC1969j2 instanceof C)) ? kotlin.jvm.internal.h.b(((B) ((C) interfaceC1969j)).f37178f, ((B) ((C) interfaceC1969j2)).f37178f) : kotlin.jvm.internal.h.b(interfaceC1969j, interfaceC1969j2);
        }
        InterfaceC1961b interfaceC1961b = (InterfaceC1961b) interfaceC1969j;
        InterfaceC1961b interfaceC1961b2 = (InterfaceC1961b) interfaceC1969j2;
        if (!interfaceC1961b.equals(interfaceC1961b2)) {
            if (kotlin.jvm.internal.h.b(interfaceC1961b.getName(), interfaceC1961b2.getName()) && ((!(interfaceC1961b instanceof InterfaceC1979u) || !(interfaceC1961b2 instanceof InterfaceC1979u) || ((InterfaceC1979u) interfaceC1961b).r0() == ((InterfaceC1979u) interfaceC1961b2).r0()) && ((!kotlin.jvm.internal.h.b(interfaceC1961b.g(), interfaceC1961b2.g()) || (z10 && kotlin.jvm.internal.h.b(e(interfaceC1961b), e(interfaceC1961b2)))) && !e.o(interfaceC1961b) && !e.o(interfaceC1961b2)))) {
                InterfaceC1969j interfaceC1969jG = interfaceC1961b.g();
                InterfaceC1969j interfaceC1969jG2 = interfaceC1961b2.g();
                if (((interfaceC1969jG instanceof InterfaceC1962c) || (interfaceC1969jG2 instanceof InterfaceC1962c)) ? false : c(interfaceC1969jG, interfaceC1969jG2, z10)) {
                    n nVar = new n(new Z1.p(interfaceC1961b, 1, interfaceC1961b2, z10));
                    OverridingUtil$OverrideCompatibilityInfo$Result overridingUtil$OverrideCompatibilityInfo$ResultB = nVar.m(interfaceC1961b, interfaceC1961b2, null, true).b();
                    OverridingUtil$OverrideCompatibilityInfo$Result overridingUtil$OverrideCompatibilityInfo$Result = OverridingUtil$OverrideCompatibilityInfo$Result.OVERRIDABLE;
                    if (overridingUtil$OverrideCompatibilityInfo$ResultB != overridingUtil$OverrideCompatibilityInfo$Result || nVar.m(interfaceC1961b2, interfaceC1961b, null, true).b() != overridingUtil$OverrideCompatibilityInfo$Result) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public boolean d(Q a2, Q b10, boolean z10, Function2 function2) {
        kotlin.jvm.internal.h.g(a2, "a");
        kotlin.jvm.internal.h.g(b10, "b");
        if (a2.equals(b10)) {
            return true;
        }
        if (kotlin.jvm.internal.h.b(a2.g(), b10.g())) {
            return false;
        }
        InterfaceC1969j interfaceC1969jG = a2.g();
        InterfaceC1969j interfaceC1969jG2 = b10.g();
        return (((interfaceC1969jG instanceof InterfaceC1962c) || (interfaceC1969jG2 instanceof InterfaceC1962c)) ? ((Boolean) function2.invoke(interfaceC1969jG, interfaceC1969jG2)).booleanValue() : c(interfaceC1969jG, interfaceC1969jG2, z10)) && a2.getIndex() == b10.getIndex();
    }
}
