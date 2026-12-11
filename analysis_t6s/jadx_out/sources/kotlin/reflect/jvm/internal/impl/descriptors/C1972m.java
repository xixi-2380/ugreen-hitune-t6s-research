package kotlin.reflect.jvm.internal.impl.descriptors;

import kotlin.reflect.jvm.internal.impl.types.AbstractC2037w;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.descriptors.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class C1972m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g0 f34070a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f34071b;

    public C1972m(g0 delegate, int i3) {
        this.f34071b = i3;
        kotlin.jvm.internal.h.g(delegate, "delegate");
        this.f34070a = delegate;
    }

    /* JADX WARN: Code duplicated, block: B:135:0x0291 A[ADDED_TO_REGION, LOOP:1: B:135:0x0291->B:147:0x02c2, LOOP_START, PHI: r8
  0x0291: PHI (r8v2 kotlin.reflect.jvm.internal.impl.descriptors.j) = (r8v0 kotlin.reflect.jvm.internal.impl.descriptors.j), (r8v3 kotlin.reflect.jvm.internal.impl.descriptors.j) binds: [B:133:0x028e, B:147:0x02c2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:136:0x0293  */
    /* JADX WARN: Code duplicated, block: B:138:0x0296  */
    /* JADX WARN: Code duplicated, block: B:147:0x02c2 A[LOOP:1: B:135:0x0291->B:147:0x02c2, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:158:0x02c0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:159:0x029a A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [kotlin.reflect.jvm.internal.impl.descriptors.j] */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r7v0, types: [kotlin.reflect.jvm.internal.impl.descriptors.j, kotlin.reflect.jvm.internal.impl.descriptors.l] */
    /* JADX WARN: Type inference failed for: r7v6, types: [kotlin.reflect.jvm.internal.impl.descriptors.j] */
    /* JADX WARN: Type inference failed for: r7v7, types: [kotlin.reflect.jvm.internal.impl.descriptors.j] */
    /* JADX WARN: Type inference failed for: r7v9, types: [kotlin.reflect.jvm.internal.impl.descriptors.j] */
    public final boolean a(Mc.d dVar, InterfaceC1971l interfaceC1971l, InterfaceC1969j interfaceC1969j) {
        InterfaceC1969j interfaceC1969jI;
        InterfaceC1964e interfaceC1964e;
        switch (this.f34071b) {
            case 0:
                if (interfaceC1969j == null) {
                    throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "from", "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$1", "isVisible"));
                }
                if (Gc.e.s(interfaceC1971l) && Gc.e.f(interfaceC1969j) != N.f34063b) {
                    return AbstractC1973n.d(interfaceC1971l, interfaceC1969j);
                }
                if (interfaceC1971l instanceof InterfaceC1968i) {
                    ((InterfaceC1968i) interfaceC1971l).g();
                }
                while (interfaceC1971l != 0) {
                    interfaceC1971l = interfaceC1971l.g();
                    if (((interfaceC1971l instanceof InterfaceC1964e) && !Gc.e.l(interfaceC1971l)) || (interfaceC1971l instanceof C)) {
                        if (interfaceC1971l != 0) {
                            while (interfaceC1969j != null) {
                                if (interfaceC1971l != interfaceC1969j) {
                                    if (interfaceC1969j instanceof C) {
                                        interfaceC1969j = interfaceC1969j.g();
                                    } else if ((interfaceC1971l instanceof C) || !((p201pc.B) ((C) interfaceC1971l)).f37178f.equals(((p201pc.B) ((C) interfaceC1969j)).f37178f) || !Gc.e.d(interfaceC1969j).equals(Gc.e.d(interfaceC1971l))) {
                                    }
                                }
                                return true;
                            }
                        }
                        return false;
                    }
                }
                if (interfaceC1971l != 0) {
                    while (interfaceC1969j != null) {
                        if (interfaceC1971l != interfaceC1969j) {
                            if (interfaceC1969j instanceof C) {
                                interfaceC1969j = interfaceC1969j.g();
                            } else if (interfaceC1971l instanceof C) {
                            }
                        }
                        return true;
                    }
                }
                return false;
            case 1:
                if (interfaceC1969j == null) {
                    throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "from", "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$2", "isVisible"));
                }
                if (AbstractC1973n.f34072a.a(dVar, interfaceC1971l, interfaceC1969j)) {
                    if (dVar == AbstractC1973n.f34082n) {
                        return true;
                    }
                    if (dVar != AbstractC1973n.f34081m && (interfaceC1969jI = Gc.e.i(interfaceC1971l, InterfaceC1964e.class, true)) != null && (dVar instanceof Mc.c)) {
                        return ((Mc.c) dVar).f3482a.a().equals(interfaceC1969jI.a());
                    }
                }
                return false;
            case 2:
                if (interfaceC1969j == null) {
                    throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "from", "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$3", "isVisible"));
                }
                InterfaceC1964e interfaceC1964e2 = (InterfaceC1964e) Gc.e.i(interfaceC1971l, InterfaceC1964e.class, true);
                InterfaceC1964e interfaceC1964e3 = (InterfaceC1964e) Gc.e.i(interfaceC1969j, InterfaceC1964e.class, false);
                if (interfaceC1964e3 != null) {
                    if (interfaceC1964e2 != null && Gc.e.l(interfaceC1964e2) && (interfaceC1964e = (InterfaceC1964e) Gc.e.i(interfaceC1964e2, InterfaceC1964e.class, true)) != null && Gc.e.r(interfaceC1964e3.l(), interfaceC1964e.a())) {
                        return true;
                    }
                    ?? T6 = interfaceC1971l instanceof InterfaceC1962c ? Gc.e.t((InterfaceC1962c) interfaceC1971l) : interfaceC1971l;
                    InterfaceC1964e interfaceC1964e4 = (InterfaceC1964e) Gc.e.i(T6, InterfaceC1964e.class, true);
                    if (interfaceC1964e4 != null) {
                        if (Gc.e.r(interfaceC1964e3.l(), interfaceC1964e4.a()) && dVar != AbstractC1973n.f34083o) {
                            if (!(T6 instanceof InterfaceC1962c) || (T6 instanceof InterfaceC1968i) || dVar == AbstractC1973n.f34082n) {
                                return true;
                            }
                            if (dVar != AbstractC1973n.f34081m && dVar != null) {
                                AbstractC2037w type = dVar.getType();
                                if (Gc.e.r(type, interfaceC1964e3)) {
                                    return true;
                                }
                                type.w();
                            }
                        }
                        return a(dVar, interfaceC1971l, interfaceC1964e3.g());
                    }
                }
                return false;
            case 3:
                if (interfaceC1969j == null) {
                    throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "from", "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$4", "isVisible"));
                }
                if (!Gc.e.d(interfaceC1969j).Q(Gc.e.d(interfaceC1971l))) {
                    return false;
                }
                AbstractC1973n.f34084p.getClass();
                return true;
            case 4:
                if (interfaceC1969j != null) {
                    return true;
                }
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "from", "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$5", "isVisible"));
            case 5:
                if (interfaceC1969j == null) {
                    throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "from", "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$6", "isVisible"));
                }
                throw new IllegalStateException("This method shouldn't be invoked for LOCAL visibility");
            case 6:
                if (interfaceC1969j == null) {
                    throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "from", "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$7", "isVisible"));
                }
                throw new IllegalStateException("Visibility is unknown yet");
            case 7:
                if (interfaceC1969j != null) {
                    return false;
                }
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "from", "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$8", "isVisible"));
            case 8:
                if (interfaceC1969j != null) {
                    return false;
                }
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "from", "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$9", "isVisible"));
            case 9:
                if (interfaceC1969j != null) {
                    return kotlin.reflect.jvm.internal.impl.load.java.n.c(interfaceC1971l, interfaceC1969j);
                }
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "from", "kotlin/reflect/jvm/internal/impl/load/java/JavaDescriptorVisibilities$1", "isVisible"));
            case 10:
                if (interfaceC1969j != null) {
                    return kotlin.reflect.jvm.internal.impl.load.java.n.b(dVar, interfaceC1971l, interfaceC1969j);
                }
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "from", "kotlin/reflect/jvm/internal/impl/load/java/JavaDescriptorVisibilities$2", "isVisible"));
            default:
                if (interfaceC1969j != null) {
                    return kotlin.reflect.jvm.internal.impl.load.java.n.b(dVar, interfaceC1971l, interfaceC1969j);
                }
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "from", "kotlin/reflect/jvm/internal/impl/load/java/JavaDescriptorVisibilities$3", "isVisible"));
        }
    }

    public final String toString() {
        return this.f34070a.b();
    }
}
