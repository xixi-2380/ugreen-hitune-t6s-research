package kotlin.reflect.jvm.internal.impl.types;

import java.util.ArrayList;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class S {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final S f34842b = new S(P.f34840a);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final P f34843a;

    public S(P p3) {
        this.f34843a = p3;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0021 A[FALL_THROUGH] */
    /* JADX WARN: Code duplicated, block: B:56:0x00b8  */
    public static /* synthetic */ void a(int i3) {
        String str;
        int i10;
        if (i3 != 1 && i3 != 2 && i3 != 8 && i3 != 34 && i3 != 37) {
            switch (i3) {
                default:
                    switch (i3) {
                        default:
                            switch (i3) {
                                default:
                                    switch (i3) {
                                        case 40:
                                        case 41:
                                        case 42:
                                            break;
                                        default:
                                            str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                                            break;
                                    }
                                case 29:
                                case 30:
                                case 31:
                                case 32:
                                    str = "@NotNull method %s.%s must not return null";
                                    break;
                            }
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case 25:
                            str = "@NotNull method %s.%s must not return null";
                            break;
                    }
                case 11:
                case 12:
                case 13:
                    str = "@NotNull method %s.%s must not return null";
                    break;
            }
        } else {
            str = "@NotNull method %s.%s must not return null";
        }
        if (i3 != 1 && i3 != 2 && i3 != 8 && i3 != 34 && i3 != 37) {
            switch (i3) {
                case 11:
                case 12:
                case 13:
                    i10 = 2;
                    break;
                default:
                    switch (i3) {
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case 25:
                            i10 = 2;
                            break;
                        default:
                            switch (i3) {
                                case 29:
                                case 30:
                                case 31:
                                case 32:
                                    i10 = 2;
                                    break;
                                default:
                                    switch (i3) {
                                        case 40:
                                        case 41:
                                        case 42:
                                            i10 = 2;
                                            break;
                                        default:
                                            i10 = 3;
                                            break;
                                    }
                                    break;
                            }
                            break;
                    }
                    break;
            }
        } else {
            i10 = 2;
        }
        Object[] objArr = new Object[i10];
        switch (i3) {
            case 1:
            case 2:
            case 8:
            case 11:
            case 12:
            case 13:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 29:
            case 30:
            case 31:
            case 32:
            case 34:
            case 37:
            case 40:
            case 41:
            case 42:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/types/TypeSubstitutor";
                break;
            case 3:
                objArr[0] = "first";
                break;
            case 4:
                objArr[0] = "second";
                break;
            case 5:
                objArr[0] = "substitutionContext";
                break;
            case 6:
                objArr[0] = com.quick.qt.analytics.pro.j.al;
                break;
            case 7:
            default:
                objArr[0] = "substitution";
                break;
            case 9:
            case 14:
                objArr[0] = "type";
                break;
            case 10:
            case 15:
                objArr[0] = "howThisTypeIsUsed";
                break;
            case 16:
            case 17:
            case 36:
                objArr[0] = "typeProjection";
                break;
            case 18:
            case 28:
                objArr[0] = "originalProjection";
                break;
            case 26:
                objArr[0] = "originalType";
                break;
            case 27:
                objArr[0] = "substituted";
                break;
            case 33:
                objArr[0] = "annotations";
                break;
            case 35:
            case 38:
                objArr[0] = "typeParameterVariance";
                break;
            case 39:
                objArr[0] = "projectionKind";
                break;
        }
        if (i3 == 1) {
            objArr[1] = "replaceWithNonApproximatingSubstitution";
        } else if (i3 == 2) {
            objArr[1] = "replaceWithContravariantApproximatingSubstitution";
        } else if (i3 == 8) {
            objArr[1] = "getSubstitution";
        } else if (i3 == 34) {
            objArr[1] = "filterOutUnsafeVariance";
        } else if (i3 != 37) {
            switch (i3) {
                case 11:
                case 12:
                case 13:
                    objArr[1] = "safeSubstitute";
                    break;
                default:
                    switch (i3) {
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case 25:
                            objArr[1] = "unsafeSubstitute";
                            break;
                        default:
                            switch (i3) {
                                case 29:
                                case 30:
                                case 31:
                                case 32:
                                    objArr[1] = "projectedTypeForConflictedTypeWithUnsafeVariance";
                                    break;
                                default:
                                    switch (i3) {
                                        case 40:
                                        case 41:
                                        case 42:
                                            objArr[1] = "combine";
                                            break;
                                        default:
                                            objArr[1] = "kotlin/reflect/jvm/internal/impl/types/TypeSubstitutor";
                                            break;
                                    }
                                    break;
                            }
                            break;
                    }
                    break;
            }
        } else {
            objArr[1] = "combine";
        }
        switch (i3) {
            case 1:
            case 2:
            case 8:
            case 11:
            case 12:
            case 13:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 29:
            case 30:
            case 31:
            case 32:
            case 34:
            case 37:
            case 40:
            case 41:
            case 42:
                break;
            case 3:
            case 4:
                objArr[2] = "createChainedSubstitutor";
                break;
            case 5:
            case 6:
            default:
                objArr[2] = "create";
                break;
            case 7:
                objArr[2] = "<init>";
                break;
            case 9:
            case 10:
                objArr[2] = "safeSubstitute";
                break;
            case 14:
            case 15:
            case 16:
                objArr[2] = "substitute";
                break;
            case 17:
                objArr[2] = "substituteWithoutApproximation";
                break;
            case 18:
                objArr[2] = "unsafeSubstitute";
                break;
            case 26:
            case 27:
            case 28:
                objArr[2] = "projectedTypeForConflictedTypeWithUnsafeVariance";
                break;
            case 33:
                objArr[2] = "filterOutUnsafeVariance";
                break;
            case 35:
            case 36:
            case 38:
            case 39:
                objArr[2] = "combine";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i3 != 1 && i3 != 2 && i3 != 8 && i3 != 34 && i3 != 37) {
            switch (i3) {
                case 11:
                case 12:
                case 13:
                    break;
                default:
                    switch (i3) {
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case 25:
                            break;
                        default:
                            switch (i3) {
                                case 29:
                                case 30:
                                case 31:
                                case 32:
                                    break;
                                default:
                                    switch (i3) {
                                        case 40:
                                        case 41:
                                        case 42:
                                            break;
                                        default:
                                            throw new IllegalArgumentException(str2);
                                    }
                                    break;
                            }
                            break;
                    }
                    break;
            }
        }
        throw new IllegalStateException(str2);
    }

    public static Variance b(Variance variance, Variance variance2) {
        if (variance == null) {
            a(38);
            throw null;
        }
        if (variance2 == null) {
            a(39);
            throw null;
        }
        Variance variance3 = Variance.INVARIANT;
        if (variance == variance3) {
            if (variance2 != null) {
                return variance2;
            }
            a(40);
            throw null;
        }
        if (variance2 == variance3) {
            if (variance != null) {
                return variance;
            }
            a(41);
            throw null;
        }
        if (variance == variance2) {
            if (variance2 != null) {
                return variance2;
            }
            a(42);
            throw null;
        }
        throw new AssertionError("Variance conflict: type parameter variance '" + variance + "' and projection kind '" + variance2 + "' cannot be combined");
    }

    public static TypeSubstitutor$VarianceConflictType c(Variance variance, Variance variance2) {
        Variance variance3 = Variance.IN_VARIANCE;
        if (variance == variance3 && variance2 == Variance.OUT_VARIANCE) {
            return TypeSubstitutor$VarianceConflictType.OUT_IN_IN_POSITION;
        }
        return (variance == Variance.OUT_VARIANCE && variance2 == variance3) ? TypeSubstitutor$VarianceConflictType.IN_IN_OUT_POSITION : TypeSubstitutor$VarianceConflictType.NO_CONFLICT;
    }

    public static S d(AbstractC2037w abstractC2037w) {
        if (abstractC2037w == null) {
            a(6);
            throw null;
        }
        return new S(L.f34837b.f(abstractC2037w.s(), abstractC2037w.p()));
    }

    public static S e(P p3, P p10) {
        if (p3 == null) {
            a(3);
            throw null;
        }
        if (p10 == null) {
            a(4);
            throw null;
        }
        if (p3.e()) {
            p3 = p10;
        } else if (!p10.e()) {
            p3 = new C2031p(p3, p10);
        }
        return new S(p3);
    }

    public static String h(Object obj) {
        try {
            return obj.toString();
        } catch (Throwable th) {
            if (Vc.k.j(th)) {
                throw th;
            }
            return "[Exception while computing toString(): " + th + "]";
        }
    }

    public final P f() {
        P p3 = this.f34843a;
        if (p3 != null) {
            return p3;
        }
        a(8);
        throw null;
    }

    public final AbstractC2037w g(AbstractC2037w abstractC2037w, Variance variance) {
        if (abstractC2037w == null) {
            a(9);
            throw null;
        }
        if (variance == null) {
            a(10);
            throw null;
        }
        if (this.f34843a.e()) {
            return abstractC2037w;
        }
        try {
            AbstractC2037w abstractC2037wB = j(new F(abstractC2037w, variance), null, 0).b();
            if (abstractC2037wB != null) {
                return abstractC2037wB;
            }
            a(12);
            throw null;
        } catch (TypeSubstitutor$SubstitutionException e10) {
            return Oc.i.c(ErrorTypeKind.UNABLE_TO_SUBSTITUTE_TYPE, e10.getMessage());
        }
    }

    public final AbstractC2037w i(AbstractC2037w abstractC2037w, Variance variance) {
        if (abstractC2037w == null) {
            a(14);
            throw null;
        }
        if (variance == null) {
            a(15);
            throw null;
        }
        N f10 = new F(f().f(abstractC2037w, variance), variance);
        P p3 = this.f34843a;
        if (!p3.e()) {
            try {
                f10 = j(f10, null, 0);
            } catch (TypeSubstitutor$SubstitutionException unused) {
                f10 = null;
            }
        }
        if (p3.a() || p3.b()) {
            boolean zB = p3.b();
            if (f10 == null) {
                f10 = null;
            } else if (!f10.c()) {
                AbstractC2037w abstractC2037wB = f10.b();
                kotlin.jvm.internal.h.f(abstractC2037wB, "getType(...)");
                if (U.c(abstractC2037wB, Rc.b.f4594a, null)) {
                    Variance varianceA = f10.a();
                    kotlin.jvm.internal.h.f(varianceA, "getProjectionKind(...)");
                    if (varianceA == Variance.OUT_VARIANCE) {
                        f10 = new F((AbstractC2037w) R5.a.e(abstractC2037wB).f4593b, varianceA);
                    } else if (zB) {
                        f10 = new F((AbstractC2037w) R5.a.e(abstractC2037wB).f4592a, varianceA);
                    } else {
                        Rc.d dVar = new Rc.d();
                        S s10 = new S(dVar);
                        if (!dVar.e()) {
                            try {
                                f10 = s10.j(f10, null, 0);
                            } catch (TypeSubstitutor$SubstitutionException unused2) {
                                f10 = null;
                            }
                        }
                    }
                }
            }
        }
        if (f10 == null) {
            return null;
        }
        return f10.b();
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:103:0x0207  */
    /* JADX WARN: Code duplicated, block: B:106:0x021d  */
    /* JADX WARN: Code duplicated, block: B:108:0x0225  */
    /* JADX WARN: Code duplicated, block: B:109:0x0228  */
    /* JADX WARN: Code duplicated, block: B:111:0x022b  */
    /* JADX WARN: Code duplicated, block: B:112:0x022e  */
    /* JADX WARN: Code duplicated, block: B:114:0x0231  */
    /* JADX WARN: Code duplicated, block: B:116:0x0235  */
    /* JADX WARN: Code duplicated, block: B:119:0x023d  */
    /* JADX WARN: Code duplicated, block: B:120:0x024c  */
    /* JADX WARN: Code duplicated, block: B:125:0x026f  */
    /* JADX WARN: Code duplicated, block: B:137:0x02b8  */
    /* JADX WARN: Code duplicated, block: B:139:0x02be  */
    /* JADX WARN: Code duplicated, block: B:143:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:158:0x02bf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x0131  */
    /* JADX WARN: Code duplicated, block: B:62:0x0142  */
    /* JADX WARN: Code duplicated, block: B:64:0x0152  */
    /* JADX WARN: Code duplicated, block: B:66:0x015c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:68:0x015f  */
    /* JADX WARN: Code duplicated, block: B:70:0x0173  */
    /* JADX WARN: Code duplicated, block: B:74:0x0183  */
    /* JADX WARN: Code duplicated, block: B:75:0x0186  */
    /* JADX WARN: Code duplicated, block: B:80:0x0190  */
    /* JADX WARN: Code duplicated, block: B:83:0x0197 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:84:0x0198 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:85:0x019a  */
    /* JADX WARN: Code duplicated, block: B:86:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:89:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:91:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:94:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:96:0x01ef  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final N j(N n6, kotlin.reflect.jvm.internal.impl.descriptors.Q q3, int i3) throws Exception {
        AbstractC2037w abstractC2037wB;
        Variance varianceA;
        W w;
        C2016a c2016a;
        A a2;
        List parameters;
        List newArguments;
        ArrayList arrayList;
        boolean z10;
        AbstractC2037w abstractC2037wP;
        kotlin.reflect.jvm.internal.impl.descriptors.Q q6;
        N n8;
        N nJ;
        int i10;
        S s10;
        C2034t c2034t;
        TypeSubstitutor$VarianceConflictType typeSubstitutor$VarianceConflictTypeC;
        Pc.b bVarW;
        InterfaceC2026k interfaceC2026k;
        AbstractC2037w abstractC2037wH;
        p177nc.g gVarC;
        int i11;
        AbstractC2037w abstractC2037wI = null;
        if (n6 == null) {
            a(18);
            throw null;
        }
        P p3 = this.f34843a;
        if (i3 > 100) {
            throw new IllegalStateException("Recursion too deep. Most likely infinite loop while substituting " + h(n6) + "; substitution: " + h(p3));
        }
        if (!n6.c()) {
            AbstractC2037w abstractC2037wB2 = n6.b();
            int i12 = 1;
            if (abstractC2037wB2 instanceof V) {
                V v3 = (V) abstractC2037wB2;
                W wM = v3.m();
                AbstractC2037w abstractC2037wD = v3.d();
                N nJ2 = j(new F(wM, n6.a()), q3, i3 + 1);
                return nJ2.c() ? nJ2 : new F(AbstractC2018c.F(nJ2.b().w(), i(abstractC2037wD, n6.a())), nJ2.a());
            }
            kotlin.jvm.internal.h.g(abstractC2037wB2, "<this>");
            abstractC2037wB2.w();
            if (!(abstractC2037wB2.w() instanceof p273wc.h)) {
                N nD = p3.d(abstractC2037wB2);
                if (nD == null) {
                    nD = null;
                } else if (abstractC2037wB2.getAnnotations().m(p152lc.n.f35747y)) {
                    K kS = nD.b().s();
                    if (kS instanceof kotlin.reflect.jvm.internal.impl.types.checker.k) {
                        N n10 = ((kotlin.reflect.jvm.internal.impl.types.checker.k) kS).f34862a;
                        Variance varianceA2 = n10.a();
                        TypeSubstitutor$VarianceConflictType typeSubstitutor$VarianceConflictTypeC2 = c(n6.a(), varianceA2);
                        TypeSubstitutor$VarianceConflictType typeSubstitutor$VarianceConflictType = TypeSubstitutor$VarianceConflictType.OUT_IN_IN_POSITION;
                        if (typeSubstitutor$VarianceConflictTypeC2 == typeSubstitutor$VarianceConflictType) {
                            nD = new F(n10.b());
                        } else if (q3 != null && c(q3.F(), varianceA2) == typeSubstitutor$VarianceConflictType) {
                            nD = new F(n10.b());
                        }
                    }
                }
                Variance varianceA3 = n6.a();
                if (nD == null && AbstractC2018c.k(abstractC2037wB2)) {
                    Pc.b bVarW2 = abstractC2037wB2.w();
                    InterfaceC2026k interfaceC2026k2 = bVarW2 instanceof InterfaceC2026k ? (InterfaceC2026k) bVarW2 : null;
                    if (!(interfaceC2026k2 != null ? interfaceC2026k2.k() : false)) {
                        AbstractC2032q abstractC2032q = (AbstractC2032q) abstractC2037wB2.w();
                        A a10 = abstractC2032q.c;
                        A a11 = abstractC2032q.f34890b;
                        int i13 = i3 + 1;
                        N nJ3 = j(new F(a11, varianceA3), q3, i13);
                        N nJ4 = j(new F(a10, varianceA3), q3, i13);
                        Variance varianceA4 = nJ3.a();
                        if (nJ3.b() != a11 || nJ4.b() != a10) {
                            return new F(AbstractC2018c.e(AbstractC2018c.b(nJ3.b()), AbstractC2018c.b(nJ4.b())), varianceA4);
                        }
                    } else if (!p152lc.i.D(abstractC2037wB2)) {
                        if (nD != null) {
                            typeSubstitutor$VarianceConflictTypeC = c(varianceA3, nD.a());
                            if (!(abstractC2037wB2.s() instanceof Hc.b)) {
                                i11 = Q.f34841a[typeSubstitutor$VarianceConflictTypeC.ordinal()];
                                if (i11 != 1) {
                                    final String str = "Out-projection in in-position";
                                    throw new Exception(str) { // from class: kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor$SubstitutionException
                                    };
                                }
                                if (i11 == 2) {
                                    return new F(abstractC2037wB2.s().f().n(), Variance.OUT_VARIANCE);
                                }
                            }
                            bVarW = abstractC2037wB2.w();
                            if (bVarW instanceof InterfaceC2026k) {
                                interfaceC2026k = (InterfaceC2026k) bVarW;
                            } else {
                                interfaceC2026k = null;
                            }
                            if (interfaceC2026k != null) {
                                interfaceC2026k = null;
                            } else {
                                interfaceC2026k = null;
                            }
                            if (nD.c()) {
                                return nD;
                            }
                            if (interfaceC2026k != null) {
                                abstractC2037wH = interfaceC2026k.j(nD.b());
                            } else {
                                abstractC2037wH = U.h(nD.b(), abstractC2037wB2.t());
                            }
                            if (!abstractC2037wB2.getAnnotations().isEmpty()) {
                                gVarC = p3.c(abstractC2037wB2.getAnnotations());
                                if (gVarC != null) {
                                    a(33);
                                    throw null;
                                }
                                if (gVarC.m(p152lc.n.f35747y)) {
                                    gVarC = new p177nc.k(gVarC, new C2035u(i12));
                                }
                                abstractC2037wH = kotlin.reflect.full.a.S(abstractC2037wH, new p177nc.h(kotlin.collections.p.Q0(new p177nc.g[]{abstractC2037wH.getAnnotations(), gVarC}), 1));
                            }
                            if (typeSubstitutor$VarianceConflictTypeC == TypeSubstitutor$VarianceConflictType.NO_CONFLICT) {
                                varianceA3 = b(varianceA3, nD.a());
                            }
                            return new F(abstractC2037wH, varianceA3);
                        }
                        abstractC2037wB = n6.b();
                        varianceA = n6.a();
                        if (!(abstractC2037wB.s().a() instanceof kotlin.reflect.jvm.internal.impl.descriptors.Q)) {
                            w = abstractC2037wB.w();
                            if (w instanceof C2016a) {
                                c2016a = (C2016a) w;
                            } else {
                                c2016a = null;
                            }
                            if (c2016a != null) {
                                a2 = c2016a.c;
                            } else {
                                a2 = null;
                            }
                            if (a2 != null) {
                                if (p3 instanceof C2034t) {
                                    c2034t = (C2034t) p3;
                                    if (c2034t.f34894d) {
                                        s10 = new S(new C2034t(c2034t.f34893b, c2034t.c, false));
                                    } else {
                                        s10 = this;
                                    }
                                } else {
                                    s10 = this;
                                }
                                abstractC2037wI = s10.i(a2, Variance.INVARIANT);
                            }
                            parameters = abstractC2037wB.s().getParameters();
                            newArguments = abstractC2037wB.p();
                            arrayList = new ArrayList(parameters.size());
                            z10 = false;
                            for (int i14 = 0; i14 < parameters.size(); i14++) {
                                q6 = (kotlin.reflect.jvm.internal.impl.descriptors.Q) parameters.get(i14);
                                n8 = (N) newArguments.get(i14);
                                nJ = j(n8, q6, i3 + 1);
                                i10 = Q.f34841a[c(q6.F(), nJ.a()).ordinal()];
                                if (i10 != 1) {
                                    nJ = U.j(q6);
                                } else {
                                    nJ = U.j(q6);
                                }
                                if (nJ != n8) {
                                    z10 = true;
                                }
                                arrayList.add(nJ);
                            }
                            if (z10) {
                                newArguments = arrayList;
                            }
                            p177nc.g newAnnotations = p3.c(abstractC2037wB.getAnnotations());
                            kotlin.jvm.internal.h.g(newArguments, "newArguments");
                            kotlin.jvm.internal.h.g(newAnnotations, "newAnnotations");
                            abstractC2037wP = AbstractC2018c.p(abstractC2037wB, newArguments, newAnnotations, 4);
                            if (abstractC2037wP instanceof A) {
                                abstractC2037wP = AbstractC2018c.E((A) abstractC2037wP, (A) abstractC2037wI);
                            }
                            return new F(abstractC2037wP, varianceA);
                        }
                    }
                } else if (!p152lc.i.D(abstractC2037wB2) && !AbstractC2018c.j(abstractC2037wB2)) {
                    if (nD != null) {
                        typeSubstitutor$VarianceConflictTypeC = c(varianceA3, nD.a());
                        if (!(abstractC2037wB2.s() instanceof Hc.b)) {
                            i11 = Q.f34841a[typeSubstitutor$VarianceConflictTypeC.ordinal()];
                            if (i11 != 1) {
                                final String str2 = "Out-projection in in-position";
                                throw new Exception(str2) { // from class: kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor$SubstitutionException
                                };
                            }
                            if (i11 == 2) {
                                return new F(abstractC2037wB2.s().f().n(), Variance.OUT_VARIANCE);
                            }
                        }
                        bVarW = abstractC2037wB2.w();
                        if (bVarW instanceof InterfaceC2026k) {
                            interfaceC2026k = (InterfaceC2026k) bVarW;
                        } else {
                            interfaceC2026k = null;
                        }
                        if (interfaceC2026k != null || !interfaceC2026k.k()) {
                            interfaceC2026k = null;
                        }
                        if (nD.c()) {
                            return nD;
                        }
                        if (interfaceC2026k != null) {
                            abstractC2037wH = interfaceC2026k.j(nD.b());
                        } else {
                            abstractC2037wH = U.h(nD.b(), abstractC2037wB2.t());
                        }
                        if (!abstractC2037wB2.getAnnotations().isEmpty()) {
                            gVarC = p3.c(abstractC2037wB2.getAnnotations());
                            if (gVarC != null) {
                                a(33);
                                throw null;
                            }
                            if (gVarC.m(p152lc.n.f35747y)) {
                                gVarC = new p177nc.k(gVarC, new C2035u(i12));
                            }
                            abstractC2037wH = kotlin.reflect.full.a.S(abstractC2037wH, new p177nc.h(kotlin.collections.p.Q0(new p177nc.g[]{abstractC2037wH.getAnnotations(), gVarC}), 1));
                        }
                        if (typeSubstitutor$VarianceConflictTypeC == TypeSubstitutor$VarianceConflictType.NO_CONFLICT) {
                            varianceA3 = b(varianceA3, nD.a());
                        }
                        return new F(abstractC2037wH, varianceA3);
                    }
                    abstractC2037wB = n6.b();
                    varianceA = n6.a();
                    if (!(abstractC2037wB.s().a() instanceof kotlin.reflect.jvm.internal.impl.descriptors.Q)) {
                        w = abstractC2037wB.w();
                        if (w instanceof C2016a) {
                            c2016a = (C2016a) w;
                        } else {
                            c2016a = null;
                        }
                        if (c2016a != null) {
                            a2 = c2016a.c;
                        } else {
                            a2 = null;
                        }
                        if (a2 != null) {
                            if (p3 instanceof C2034t) {
                                c2034t = (C2034t) p3;
                                if (c2034t.f34894d) {
                                    s10 = this;
                                } else {
                                    s10 = new S(new C2034t(c2034t.f34893b, c2034t.c, false));
                                }
                            } else {
                                s10 = this;
                            }
                            abstractC2037wI = s10.i(a2, Variance.INVARIANT);
                        }
                        parameters = abstractC2037wB.s().getParameters();
                        newArguments = abstractC2037wB.p();
                        arrayList = new ArrayList(parameters.size());
                        z10 = false;
                        while (i14 < parameters.size()) {
                            q6 = (kotlin.reflect.jvm.internal.impl.descriptors.Q) parameters.get(i14);
                            n8 = (N) newArguments.get(i14);
                            nJ = j(n8, q6, i3 + 1);
                            i10 = Q.f34841a[c(q6.F(), nJ.a()).ordinal()];
                            if (i10 != 1 || i10 == 2) {
                                nJ = U.j(q6);
                            } else if (i10 == 3) {
                                Variance varianceF = q6.F();
                                Variance variance = Variance.INVARIANT;
                                if (varianceF != variance && !nJ.c()) {
                                    nJ = new F(nJ.b(), variance);
                                }
                            }
                            if (nJ != n8) {
                                z10 = true;
                            }
                            arrayList.add(nJ);
                        }
                        if (z10) {
                            newArguments = arrayList;
                        }
                        p177nc.g newAnnotations2 = p3.c(abstractC2037wB.getAnnotations());
                        kotlin.jvm.internal.h.g(newArguments, "newArguments");
                        kotlin.jvm.internal.h.g(newAnnotations2, "newAnnotations");
                        abstractC2037wP = AbstractC2018c.p(abstractC2037wB, newArguments, newAnnotations2, 4);
                        if ((abstractC2037wP instanceof A) && (abstractC2037wI instanceof A)) {
                            abstractC2037wP = AbstractC2018c.E((A) abstractC2037wP, (A) abstractC2037wI);
                        }
                        return new F(abstractC2037wP, varianceA);
                    }
                }
            }
        }
        return n6;
    }
}
