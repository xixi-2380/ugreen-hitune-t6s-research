package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import kotlin.reflect.jvm.internal.impl.descriptors.C1974o;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1962c;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class g extends Gc.p {
    public final /* synthetic */ int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AbstractCollection f34677d;

    public /* synthetic */ g(AbstractCollection abstractCollection, int i3) {
        this.c = i3;
        this.f34677d = abstractCollection;
    }

    public static /* synthetic */ void a(int i3) {
        Object[] objArr = new Object[3];
        if (i3 == 1) {
            objArr[0] = "fromSuper";
        } else if (i3 != 2) {
            objArr[0] = "fakeOverride";
        } else {
            objArr[0] = "fromCurrent";
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/EnumEntrySyntheticClassDescriptor$EnumEntryScope$4";
        if (i3 == 1 || i3 == 2) {
            objArr[2] = "conflict";
        } else {
            objArr[2] = "addFakeOverride";
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    @Override // Gc.p
    public final void b(InterfaceC1962c fakeOverride) {
        switch (this.c) {
            case 0:
                kotlin.jvm.internal.h.g(fakeOverride, "fakeOverride");
                Gc.n.r(fakeOverride, null);
                ((ArrayList) this.f34677d).add(fakeOverride);
                return;
            default:
                if (fakeOverride == null) {
                    a(0);
                    throw null;
                }
                Gc.n.r(fakeOverride, null);
                ((LinkedHashSet) this.f34677d).add(fakeOverride);
                return;
        }
    }

    @Override // Gc.p
    public final void d(InterfaceC1962c interfaceC1962c, InterfaceC1962c fromCurrent) {
        switch (this.c) {
            case 0:
                kotlin.jvm.internal.h.g(fromCurrent, "fromCurrent");
                if (fromCurrent instanceof p201pc.t) {
                    ((p201pc.t) fromCurrent).N1(C1974o.f34086a, interfaceC1962c);
                    return;
                }
                return;
            default:
                if (fromCurrent != null) {
                    return;
                }
                a(2);
                throw null;
        }
    }
}
