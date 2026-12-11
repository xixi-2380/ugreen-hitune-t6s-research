package kotlin.reflect.jvm.internal.impl.types;

import com.quick.qt.analytics.pro.az;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class U {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Oc.g f34845a = Oc.i.c(ErrorTypeKind.DONT_CARE, new String[0]);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Oc.g f34846b = Oc.i.c(ErrorTypeKind.UNINFERRED_LAMBDA_PARAMETER_TYPE, new String[0]);
    public static final T c = new T("NO_EXPECTED_TYPE");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final T f34847d = new T("UNIT_EXPECTED_TYPE");

    /* JADX WARN: Code duplicated, block: B:17:0x0035  */
    /* JADX WARN: Code duplicated, block: B:75:0x010b  */
    /* JADX WARN: Code duplicated, block: B:82:0x0120  */
    public static /* synthetic */ void a(int i3) {
        String str;
        int i10;
        if (i3 != 4 && i3 != 9 && i3 != 11 && i3 != 15 && i3 != 17 && i3 != 19 && i3 != 26 && i3 != 35 && i3 != 48 && i3 != 53 && i3 != 6 && i3 != 7) {
            switch (i3) {
                case 56:
                case 57:
                case 58:
                case 59:
                    str = "@NotNull method %s.%s must not return null";
                    break;
                default:
                    str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                    break;
            }
        } else {
            str = "@NotNull method %s.%s must not return null";
        }
        if (i3 != 4 && i3 != 9 && i3 != 11 && i3 != 15 && i3 != 17 && i3 != 19 && i3 != 26 && i3 != 35 && i3 != 48 && i3 != 53 && i3 != 6 && i3 != 7) {
            switch (i3) {
                case 56:
                case 57:
                case 58:
                case 59:
                    i10 = 2;
                    break;
                default:
                    i10 = 3;
                    break;
            }
        } else {
            i10 = 2;
        }
        Object[] objArr = new Object[i10];
        switch (i3) {
            case 4:
            case 6:
            case 7:
            case 9:
            case 11:
            case 15:
            case 17:
            case 19:
            case 26:
            case 35:
            case 48:
            case 53:
            case 56:
            case 57:
            case 58:
            case 59:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/types/TypeUtils";
                break;
            case 5:
            case 8:
            case 10:
            case 18:
            case 23:
            case 25:
            case 27:
            case 28:
            case 29:
            case 30:
            case 38:
            case 40:
            default:
                objArr[0] = "type";
                break;
            case 12:
                objArr[0] = "typeConstructor";
                break;
            case 13:
                objArr[0] = "unsubstitutedMemberScope";
                break;
            case 14:
                objArr[0] = "refinedTypeFactory";
                break;
            case 16:
                objArr[0] = "parameters";
                break;
            case 20:
                objArr[0] = "subType";
                break;
            case 21:
                objArr[0] = "superType";
                break;
            case 22:
                objArr[0] = "substitutor";
                break;
            case 24:
                objArr[0] = "result";
                break;
            case 31:
            case 33:
                objArr[0] = "clazz";
                break;
            case 32:
                objArr[0] = "typeArguments";
                break;
            case 34:
                objArr[0] = "projections";
                break;
            case 36:
                objArr[0] = az.av;
                break;
            case 37:
                objArr[0] = "b";
                break;
            case 39:
                objArr[0] = "typeParameters";
                break;
            case 41:
                objArr[0] = "typeParameterConstructors";
                break;
            case 42:
                objArr[0] = "specialType";
                break;
            case 43:
            case 44:
                objArr[0] = "isSpecialType";
                break;
            case 45:
            case 46:
                objArr[0] = "parameterDescriptor";
                break;
            case 47:
            case 51:
                objArr[0] = "numberValueTypeConstructor";
                break;
            case 49:
            case 50:
                objArr[0] = "supertypes";
                break;
            case 52:
            case 55:
                objArr[0] = "expectedType";
                break;
            case 54:
                objArr[0] = "literalTypeConstructor";
                break;
        }
        if (i3 == 4) {
            objArr[1] = "makeNullableAsSpecified";
        } else if (i3 == 9) {
            objArr[1] = "makeNullableIfNeeded";
        } else if (i3 == 11 || i3 == 15) {
            objArr[1] = "makeUnsubstitutedType";
        } else if (i3 == 17) {
            objArr[1] = "getDefaultTypeProjections";
        } else if (i3 == 19) {
            objArr[1] = "getImmediateSupertypes";
        } else if (i3 == 26) {
            objArr[1] = "getAllSupertypes";
        } else if (i3 == 35) {
            objArr[1] = "substituteProjectionsForParameters";
        } else if (i3 == 48) {
            objArr[1] = "getDefaultPrimitiveNumberType";
        } else if (i3 != 53) {
            if (i3 != 6 && i3 != 7) {
                switch (i3) {
                    case 56:
                    case 57:
                    case 58:
                    case 59:
                        objArr[1] = "getPrimitiveNumberType";
                        break;
                    default:
                        objArr[1] = "kotlin/reflect/jvm/internal/impl/types/TypeUtils";
                        break;
                }
            } else {
                objArr[1] = "makeNullableIfNeeded";
            }
        } else {
            objArr[1] = "getPrimitiveNumberType";
        }
        switch (i3) {
            case 1:
                objArr[2] = "makeNullable";
                break;
            case 2:
                objArr[2] = "makeNotNullable";
                break;
            case 3:
                objArr[2] = "makeNullableAsSpecified";
                break;
            case 4:
            case 6:
            case 7:
            case 9:
            case 11:
            case 15:
            case 17:
            case 19:
            case 26:
            case 35:
            case 48:
            case 53:
            case 56:
            case 57:
            case 58:
            case 59:
                break;
            case 5:
            case 8:
                objArr[2] = "makeNullableIfNeeded";
                break;
            case 10:
                objArr[2] = "canHaveSubtypes";
                break;
            case 12:
            case 13:
            case 14:
                objArr[2] = "makeUnsubstitutedType";
                break;
            case 16:
                objArr[2] = "getDefaultTypeProjections";
                break;
            case 18:
                objArr[2] = "getImmediateSupertypes";
                break;
            case 20:
            case 21:
            case 22:
                objArr[2] = "createSubstitutedSupertype";
                break;
            case 23:
            case 24:
                objArr[2] = "collectAllSupertypes";
                break;
            case 25:
                objArr[2] = "getAllSupertypes";
                break;
            case 27:
                objArr[2] = "isNullableType";
                break;
            case 28:
                objArr[2] = "acceptsNullable";
                break;
            case 29:
                objArr[2] = "hasNullableSuperType";
                break;
            case 30:
                objArr[2] = "getClassDescriptor";
                break;
            case 31:
            case 32:
                objArr[2] = "substituteParameters";
                break;
            case 33:
            case 34:
                objArr[2] = "substituteProjectionsForParameters";
                break;
            case 36:
            case 37:
                objArr[2] = "equalTypes";
                break;
            case 38:
            case 39:
                objArr[2] = "dependsOnTypeParameters";
                break;
            case 40:
            case 41:
                objArr[2] = "dependsOnTypeConstructors";
                break;
            case 42:
            case 43:
            case 44:
                objArr[2] = "contains";
                break;
            case 45:
            case 46:
                objArr[2] = "makeStarProjection";
                break;
            case 47:
            case 49:
                objArr[2] = "getDefaultPrimitiveNumberType";
                break;
            case 50:
                objArr[2] = "findByFqName";
                break;
            case 51:
            case 52:
            case 54:
            case 55:
                objArr[2] = "getPrimitiveNumberType";
                break;
            case 60:
                objArr[2] = "isTypeParameter";
                break;
            case 61:
                objArr[2] = "isReifiedTypeParameter";
                break;
            case 62:
                objArr[2] = "isNonReifiedTypeParameter";
                break;
            case 63:
                objArr[2] = "getTypeParameterDescriptorOrNull";
                break;
            default:
                objArr[2] = "noExpectedType";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i3 != 4 && i3 != 9 && i3 != 11 && i3 != 15 && i3 != 17 && i3 != 19 && i3 != 26 && i3 != 35 && i3 != 48 && i3 != 53 && i3 != 6 && i3 != 7) {
            switch (i3) {
                case 56:
                case 57:
                case 58:
                case 59:
                    break;
                default:
                    throw new IllegalArgumentException(str2);
            }
        }
        throw new IllegalStateException(str2);
    }

    public static boolean b(AbstractC2037w abstractC2037w) {
        if (abstractC2037w == null) {
            a(28);
            throw null;
        }
        if (abstractC2037w.t()) {
            return true;
        }
        return AbstractC2018c.k(abstractC2037w) && b(((AbstractC2032q) abstractC2037w.w()).c);
    }

    public static boolean c(AbstractC2037w abstractC2037w, Function1 function1, Vc.h hVar) {
        if (abstractC2037w == null) {
            return false;
        }
        W w = abstractC2037w.w();
        if (l(abstractC2037w)) {
            return ((Boolean) function1.invoke(w)).booleanValue();
        }
        if (hVar != null && hVar.contains(abstractC2037w)) {
            return false;
        }
        if (((Boolean) function1.invoke(w)).booleanValue()) {
            return true;
        }
        if (hVar == null) {
            int i3 = Vc.h.c;
            hVar = Vc.k.f();
        }
        hVar.add(abstractC2037w);
        AbstractC2032q abstractC2032q = w instanceof AbstractC2032q ? (AbstractC2032q) w : null;
        if (abstractC2032q != null && (c(abstractC2032q.f34890b, function1, hVar) || c(abstractC2032q.c, function1, hVar))) {
            return true;
        }
        if ((w instanceof C2028m) && c(((C2028m) w).f34887b, function1, hVar)) {
            return true;
        }
        K kS = abstractC2037w.s();
        if (kS instanceof C2036v) {
            Iterator it = ((C2036v) kS).f34898b.iterator();
            while (it.hasNext()) {
                if (c((AbstractC2037w) it.next(), function1, hVar)) {
                    return true;
                }
            }
            return false;
        }
        for (N n6 : abstractC2037w.p()) {
            if (!n6.c() && c(n6.b(), function1, hVar)) {
                return true;
            }
        }
        return false;
    }

    public static List d(List list) {
        if (list == null) {
            a(16);
            throw null;
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new F(((kotlin.reflect.jvm.internal.impl.descriptors.Q) it.next()).l()));
        }
        List listE1 = kotlin.collections.s.e1(arrayList);
        if (listE1 != null) {
            return listE1;
        }
        a(17);
        throw null;
    }

    public static boolean e(AbstractC2037w abstractC2037w) {
        if (abstractC2037w == null) {
            a(27);
            throw null;
        }
        if (!abstractC2037w.t() && (!AbstractC2018c.k(abstractC2037w) || !e(((AbstractC2032q) abstractC2037w.w()).c))) {
            if (!(abstractC2037w.w() instanceof C2028m)) {
                if (f(abstractC2037w)) {
                    if (!(abstractC2037w.s().a() instanceof InterfaceC1964e)) {
                        S sD = S.d(abstractC2037w);
                        Collection<AbstractC2037w> collectionR = abstractC2037w.s().r();
                        ArrayList arrayList = new ArrayList(collectionR.size());
                        for (AbstractC2037w abstractC2037w2 : collectionR) {
                            if (abstractC2037w2 == null) {
                                a(21);
                                throw null;
                            }
                            AbstractC2037w abstractC2037wI = sD.i(abstractC2037w2, Variance.INVARIANT);
                            AbstractC2037w abstractC2037wH = abstractC2037wI != null ? h(abstractC2037wI, abstractC2037w.t()) : null;
                            if (abstractC2037wH != null) {
                                arrayList.add(abstractC2037wH);
                            }
                        }
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            if (e((AbstractC2037w) it.next())) {
                                return true;
                            }
                        }
                    }
                    return false;
                }
                K kS = abstractC2037w.s();
                if (kS instanceof C2036v) {
                    Iterator it2 = ((C2036v) kS).f34898b.iterator();
                    while (it2.hasNext()) {
                        if (e((AbstractC2037w) it2.next())) {
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public static boolean f(AbstractC2037w abstractC2037w) {
        if (abstractC2037w == null) {
            a(60);
            throw null;
        }
        if ((abstractC2037w.s().a() instanceof kotlin.reflect.jvm.internal.impl.descriptors.Q ? (kotlin.reflect.jvm.internal.impl.descriptors.Q) abstractC2037w.s().a() : null) != null) {
            return true;
        }
        abstractC2037w.s();
        return false;
    }

    public static W g(AbstractC2037w abstractC2037w, boolean z10) {
        if (abstractC2037w == null) {
            a(3);
            throw null;
        }
        W wY = abstractC2037w.w().y(z10);
        if (wY != null) {
            return wY;
        }
        a(4);
        throw null;
    }

    public static AbstractC2037w h(AbstractC2037w abstractC2037w, boolean z10) {
        if (abstractC2037w != null) {
            return z10 ? g(abstractC2037w, true) : abstractC2037w;
        }
        a(8);
        throw null;
    }

    public static A i(A a2, boolean z10) {
        if (a2 == null) {
            a(5);
            throw null;
        }
        if (!z10) {
            return a2;
        }
        A aY = a2.y(true);
        if (aY != null) {
            return aY;
        }
        a(6);
        throw null;
    }

    public static F j(kotlin.reflect.jvm.internal.impl.descriptors.Q q3) {
        if (q3 != null) {
            return new F(q3);
        }
        a(45);
        throw null;
    }

    public static N k(kotlin.reflect.jvm.internal.impl.descriptors.Q q3, p273wc.a aVar) {
        if (q3 != null) {
            return aVar.f38254b == TypeUsage.SUPERTYPE ? new F(AbstractC2018c.w(q3)) : new F(q3);
        }
        a(46);
        throw null;
    }

    public static boolean l(AbstractC2037w abstractC2037w) {
        if (abstractC2037w != null) {
            return abstractC2037w == c || abstractC2037w == f34847d;
        }
        a(0);
        throw null;
    }
}
