package uc;

import Gc.n;
import Gc.p;
import java.util.Collection;
import java.util.LinkedHashSet;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor$Kind;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1962c;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.o;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class a extends p {
    public final /* synthetic */ o c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LinkedHashSet f37839d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f37840e;

    public a(o oVar, LinkedHashSet linkedHashSet, boolean z10) {
        this.c = oVar;
        this.f37839d = linkedHashSet;
        this.f37840e = z10;
    }

    public static /* synthetic */ void a(int i3) {
        Object[] objArr = new Object[3];
        if (i3 == 1) {
            objArr[0] = "fromSuper";
        } else if (i3 == 2) {
            objArr[0] = "fromCurrent";
        } else if (i3 == 3) {
            objArr[0] = "member";
        } else if (i3 != 4) {
            objArr[0] = "fakeOverride";
        } else {
            objArr[0] = "overridden";
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/components/DescriptorResolverUtils$1";
        if (i3 == 1 || i3 == 2) {
            objArr[2] = "conflict";
        } else if (i3 == 3 || i3 == 4) {
            objArr[2] = "setOverriddenDescriptors";
        } else {
            objArr[2] = "addFakeOverride";
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    @Override // Gc.p
    public final void b(InterfaceC1962c interfaceC1962c) {
        if (interfaceC1962c == null) {
            a(0);
            throw null;
        }
        n.r(interfaceC1962c, new Gc.o(this, 21));
        this.f37839d.add(interfaceC1962c);
    }

    @Override // Gc.p
    public final void d(InterfaceC1962c interfaceC1962c, InterfaceC1962c interfaceC1962c2) {
        if (interfaceC1962c2 != null) {
            return;
        }
        a(2);
        throw null;
    }

    @Override // Gc.p
    public final void p(InterfaceC1962c interfaceC1962c, Collection collection) {
        if (interfaceC1962c == null) {
            a(3);
            throw null;
        }
        if (!this.f37840e || interfaceC1962c.getKind() == CallableMemberDescriptor$Kind.FAKE_OVERRIDE) {
            interfaceC1962c.J0(collection);
        }
    }
}
