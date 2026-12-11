package Gc;

import com.alibaba.fastjson.asm.Opcodes;
import com.jieli.lib.gif.GifError;
import com.quick.qt.analytics.pro.az;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import java.util.ServiceLoader;
import kotlin.Pair;
import kotlin.collections.s;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.descriptors.AbstractC1973n;
import kotlin.reflect.jvm.internal.impl.descriptors.C1972m;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor$Kind;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1961b;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1962c;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1977s;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.U;
import kotlin.reflect.jvm.internal.impl.resolve.ExternalOverridabilityCondition$Contract;
import kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil$OverrideCompatibilityInfo$Result;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2018c;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2037w;
import kotlin.reflect.jvm.internal.impl.types.C2020e;
import kotlin.reflect.jvm.internal.impl.types.J;
import org.apache.commons.codec.binary.BaseNCodec;
import p201pc.F;
import p201pc.G;
import p201pc.I;
import p201pc.Q;
import p201pc.t;
import p201pc.u;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class n {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final List f2340b = s.e1(ServiceLoader.load(f.class, f.class.getClassLoader()));
    public static final n c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final c f2341d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kotlin.reflect.jvm.internal.impl.types.checker.c f2342a;

    static {
        c cVar = new c();
        f2341d = cVar;
        c = new n(cVar);
    }

    public n(kotlin.reflect.jvm.internal.impl.types.checker.c cVar) {
        if (cVar != null) {
            this.f2342a = cVar;
        } else {
            a(5);
            throw null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:103:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:17:0x0035 A[FALL_THROUGH] */
    public static /* synthetic */ void a(int i3) {
        String str;
        int i10;
        if (i3 != 11 && i3 != 12 && i3 != 16 && i3 != 21 && i3 != 93 && i3 != 96 && i3 != 101 && i3 != 42 && i3 != 43) {
            switch (i3) {
                default:
                    switch (i3) {
                        default:
                            switch (i3) {
                                default:
                                    switch (i3) {
                                        case 88:
                                        case Opcodes.DUP /* 89 */:
                                        case 90:
                                            break;
                                        default:
                                            str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                                            break;
                                    }
                                case 78:
                                case Opcodes.IASTORE /* 79 */:
                                case 80:
                                case 81:
                                case 82:
                                    str = "@NotNull method %s.%s must not return null";
                                    break;
                            }
                        case 30:
                        case 31:
                        case 32:
                        case 33:
                        case 34:
                        case 35:
                        case 36:
                        case 37:
                            str = "@NotNull method %s.%s must not return null";
                            break;
                    }
                case 24:
                case 25:
                case 26:
                case 27:
                    str = "@NotNull method %s.%s must not return null";
                    break;
            }
        } else {
            str = "@NotNull method %s.%s must not return null";
        }
        if (i3 != 11 && i3 != 12 && i3 != 16 && i3 != 21 && i3 != 93 && i3 != 96 && i3 != 101 && i3 != 42 && i3 != 43) {
            switch (i3) {
                case 24:
                case 25:
                case 26:
                case 27:
                    i10 = 2;
                    break;
                default:
                    switch (i3) {
                        case 30:
                        case 31:
                        case 32:
                        case 33:
                        case 34:
                        case 35:
                        case 36:
                        case 37:
                            i10 = 2;
                            break;
                        default:
                            switch (i3) {
                                case 78:
                                case Opcodes.IASTORE /* 79 */:
                                case 80:
                                case 81:
                                case 82:
                                    i10 = 2;
                                    break;
                                default:
                                    switch (i3) {
                                        case 88:
                                        case Opcodes.DUP /* 89 */:
                                        case 90:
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
            case 7:
                objArr[0] = "kotlinTypePreparator";
                break;
            case 2:
                objArr[0] = "customSubtype";
                break;
            case 3:
            case 6:
            default:
                objArr[0] = "kotlinTypeRefiner";
                break;
            case 4:
                objArr[0] = "equalityAxioms";
                break;
            case 5:
                objArr[0] = "axioms";
                break;
            case 8:
            case 9:
                objArr[0] = "candidateSet";
                break;
            case 10:
                objArr[0] = "transformFirst";
                break;
            case 11:
            case 12:
            case 16:
            case 21:
            case 24:
            case 25:
            case 26:
            case 27:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 42:
            case 43:
            case 78:
            case Opcodes.IASTORE /* 79 */:
            case 80:
            case 81:
            case 82:
            case 88:
            case Opcodes.DUP /* 89 */:
            case 90:
            case 93:
            case 96:
            case 101:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/resolve/OverridingUtil";
                break;
            case 13:
                objArr[0] = "f";
                break;
            case 14:
                objArr[0] = "g";
                break;
            case 15:
            case 17:
                objArr[0] = "descriptor";
                break;
            case 18:
                objArr[0] = "result";
                break;
            case 19:
            case 22:
            case 28:
            case 38:
                objArr[0] = "superDescriptor";
                break;
            case 20:
            case 23:
            case 29:
            case 39:
                objArr[0] = "subDescriptor";
                break;
            case 40:
                objArr[0] = "firstParameters";
                break;
            case 41:
                objArr[0] = "secondParameters";
                break;
            case 44:
                objArr[0] = "typeInSuper";
                break;
            case 45:
                objArr[0] = "typeInSub";
                break;
            case 46:
            case 49:
            case 75:
                objArr[0] = "typeCheckerState";
                break;
            case 47:
                objArr[0] = "superTypeParameter";
                break;
            case 48:
                objArr[0] = "subTypeParameter";
                break;
            case 50:
                objArr[0] = "name";
                break;
            case 51:
                objArr[0] = "membersFromSupertypes";
                break;
            case 52:
                objArr[0] = "membersFromCurrent";
                break;
            case 53:
            case 59:
            case 62:
            case 84:
            case 87:
            case 94:
                objArr[0] = "current";
                break;
            case 54:
            case 60:
            case 64:
            case 85:
            case 104:
                objArr[0] = "strategy";
                break;
            case 55:
                objArr[0] = "overriding";
                break;
            case 56:
                objArr[0] = "fromSuper";
                break;
            case 57:
                objArr[0] = "fromCurrent";
                break;
            case 58:
                objArr[0] = "descriptorsFromSuper";
                break;
            case 61:
            case 63:
                objArr[0] = "notOverridden";
                break;
            case 65:
            case 67:
            case 71:
                objArr[0] = az.av;
                break;
            case 66:
            case 68:
            case 73:
                objArr[0] = "b";
                break;
            case 69:
                objArr[0] = "candidate";
                break;
            case 70:
            case 86:
            case 91:
            case GifError.ERR_WRONG_RECORD /* 107 */:
                objArr[0] = "descriptors";
                break;
            case 72:
                objArr[0] = "aReturnType";
                break;
            case 74:
                objArr[0] = "bReturnType";
                break;
            case BaseNCodec.MIME_CHUNK_SIZE /* 76 */:
            case 83:
                objArr[0] = "overridables";
                break;
            case 77:
            case 99:
                objArr[0] = "descriptorByHandle";
                break;
            case 92:
                objArr[0] = "classModality";
                break;
            case 95:
                objArr[0] = "toFilter";
                break;
            case 97:
            case 102:
                objArr[0] = "overrider";
                break;
            case 98:
            case 103:
                objArr[0] = "extractFrom";
                break;
            case 100:
                objArr[0] = "onConflict";
                break;
            case GifError.ERR_NO_IMAG_DSCR /* 105 */:
            case GifError.ERR_D_NO_COLOR_MAP /* 106 */:
                objArr[0] = "memberDescriptor";
                break;
        }
        if (i3 == 11 || i3 == 12) {
            objArr[1] = "filterOverrides";
        } else if (i3 == 16) {
            objArr[1] = "getOverriddenDeclarations";
        } else if (i3 == 21) {
            objArr[1] = "isOverridableBy";
        } else if (i3 == 93) {
            objArr[1] = "getMinimalModality";
        } else if (i3 == 96) {
            objArr[1] = "filterVisibleFakeOverrides";
        } else if (i3 == 101) {
            objArr[1] = "extractMembersOverridableInBothWays";
        } else if (i3 != 42 && i3 != 43) {
            switch (i3) {
                case 24:
                case 25:
                case 26:
                case 27:
                    objArr[1] = "isOverridableBy";
                    break;
                default:
                    switch (i3) {
                        case 30:
                        case 31:
                        case 32:
                        case 33:
                        case 34:
                        case 35:
                        case 36:
                        case 37:
                            objArr[1] = "isOverridableByWithoutExternalConditions";
                            break;
                        default:
                            switch (i3) {
                                case 78:
                                case Opcodes.IASTORE /* 79 */:
                                case 80:
                                case 81:
                                case 82:
                                    objArr[1] = "selectMostSpecificMember";
                                    break;
                                default:
                                    switch (i3) {
                                        case 88:
                                        case Opcodes.DUP /* 89 */:
                                        case 90:
                                            objArr[1] = "determineModalityForFakeOverride";
                                            break;
                                        default:
                                            objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/OverridingUtil";
                                            break;
                                    }
                                    break;
                            }
                            break;
                    }
                    break;
            }
        } else {
            objArr[1] = "createTypeCheckerState";
        }
        switch (i3) {
            case 1:
            case 2:
                objArr[2] = "createWithTypePreparatorAndCustomSubtype";
                break;
            case 3:
            case 4:
                objArr[2] = "create";
                break;
            case 5:
            case 6:
            case 7:
                objArr[2] = "<init>";
                break;
            case 8:
                objArr[2] = "filterOutOverridden";
                break;
            case 9:
            case 10:
                objArr[2] = "filterOverrides";
                break;
            case 11:
            case 12:
            case 16:
            case 21:
            case 24:
            case 25:
            case 26:
            case 27:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 42:
            case 43:
            case 78:
            case Opcodes.IASTORE /* 79 */:
            case 80:
            case 81:
            case 82:
            case 88:
            case Opcodes.DUP /* 89 */:
            case 90:
            case 93:
            case 96:
            case 101:
                break;
            case 13:
            case 14:
                objArr[2] = "overrides";
                break;
            case 15:
                objArr[2] = "getOverriddenDeclarations";
                break;
            case 17:
            case 18:
                objArr[2] = "collectOverriddenDeclarations";
                break;
            case 19:
            case 20:
            case 22:
            case 23:
                objArr[2] = "isOverridableBy";
                break;
            case 28:
            case 29:
                objArr[2] = "isOverridableByWithoutExternalConditions";
                break;
            case 38:
            case 39:
                objArr[2] = "getBasicOverridabilityProblem";
                break;
            case 40:
            case 41:
                objArr[2] = "createTypeCheckerState";
                break;
            case 44:
            case 45:
            case 46:
                objArr[2] = "areTypesEquivalent";
                break;
            case 47:
            case 48:
            case 49:
                objArr[2] = "areTypeParametersEquivalent";
                break;
            case 50:
            case 51:
            case 52:
            case 53:
            case 54:
                objArr[2] = "generateOverridesInFunctionGroup";
                break;
            case 55:
            case 56:
                objArr[2] = "isVisibleForOverride";
                break;
            case 57:
            case 58:
            case 59:
            case 60:
                objArr[2] = "extractAndBindOverridesForMember";
                break;
            case 61:
                objArr[2] = "allHasSameContainingDeclaration";
                break;
            case 62:
            case 63:
            case 64:
                objArr[2] = "createAndBindFakeOverrides";
                break;
            case 65:
            case 66:
                objArr[2] = "isMoreSpecific";
                break;
            case 67:
            case 68:
                objArr[2] = "isVisibilityMoreSpecific";
                break;
            case 69:
            case 70:
                objArr[2] = "isMoreSpecificThenAllOf";
                break;
            case 71:
            case 72:
            case 73:
            case 74:
            case 75:
                objArr[2] = "isReturnTypeMoreSpecific";
                break;
            case BaseNCodec.MIME_CHUNK_SIZE /* 76 */:
            case 77:
                objArr[2] = "selectMostSpecificMember";
                break;
            case 83:
            case 84:
            case 85:
                objArr[2] = "createAndBindFakeOverride";
                break;
            case 86:
            case 87:
                objArr[2] = "determineModalityForFakeOverride";
                break;
            case 91:
            case 92:
                objArr[2] = "getMinimalModality";
                break;
            case 94:
            case 95:
                objArr[2] = "filterVisibleFakeOverrides";
                break;
            case 97:
            case 98:
            case 99:
            case 100:
            case 102:
            case 103:
            case 104:
                objArr[2] = "extractMembersOverridableInBothWays";
                break;
            case GifError.ERR_NO_IMAG_DSCR /* 105 */:
                objArr[2] = "resolveUnknownVisibilityForMember";
                break;
            case GifError.ERR_D_NO_COLOR_MAP /* 106 */:
                objArr[2] = "computeVisibilityToInherit";
                break;
            case GifError.ERR_WRONG_RECORD /* 107 */:
                objArr[2] = "findMaxVisibility";
                break;
            default:
                objArr[2] = "createWithTypeRefiner";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i3 != 11 && i3 != 12 && i3 != 16 && i3 != 21 && i3 != 93 && i3 != 96 && i3 != 101 && i3 != 42 && i3 != 43) {
            switch (i3) {
                case 24:
                case 25:
                case 26:
                case 27:
                    break;
                default:
                    switch (i3) {
                        case 30:
                        case 31:
                        case 32:
                        case 33:
                        case 34:
                        case 35:
                        case 36:
                        case 37:
                            break;
                        default:
                            switch (i3) {
                                case 78:
                                case Opcodes.IASTORE /* 79 */:
                                case 80:
                                case 81:
                                case 82:
                                    break;
                                default:
                                    switch (i3) {
                                        case 88:
                                        case Opcodes.DUP /* 89 */:
                                        case 90:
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

    public static boolean b(AbstractC2037w abstractC2037w, AbstractC2037w abstractC2037w2, J j) {
        if (abstractC2037w == null) {
            a(44);
            throw null;
        }
        if (abstractC2037w2 == null) {
            a(45);
            throw null;
        }
        if (AbstractC2018c.j(abstractC2037w) && AbstractC2018c.j(abstractC2037w2)) {
            return true;
        }
        return C2020e.g(j, abstractC2037w.w(), abstractC2037w2.w());
    }

    public static void c(InterfaceC1962c interfaceC1962c, LinkedHashSet linkedHashSet) {
        if (interfaceC1962c == null) {
            a(17);
            throw null;
        }
        if (interfaceC1962c.getKind().isReal()) {
            linkedHashSet.add(interfaceC1962c);
            return;
        }
        if (interfaceC1962c.h().isEmpty()) {
            throw new IllegalStateException("No overridden descriptors found for (fake override) " + interfaceC1962c);
        }
        Iterator it = interfaceC1962c.h().iterator();
        while (it.hasNext()) {
            c((InterfaceC1962c) it.next(), linkedHashSet);
        }
    }

    public static ArrayList d(InterfaceC1961b interfaceC1961b) {
        u uVarV = interfaceC1961b.V();
        ArrayList arrayList = new ArrayList();
        if (uVarV != null) {
            arrayList.add(uVarV.getType());
        }
        Iterator it = interfaceC1961b.N().iterator();
        while (it.hasNext()) {
            arrayList.add(((Q) ((U) it.next())).getType());
        }
        return arrayList;
    }

    public static void e(Collection collection, InterfaceC1964e interfaceC1964e, p pVar) {
        Modality modalityO;
        if (collection == null) {
            a(83);
            throw null;
        }
        if (interfaceC1964e == null) {
            a(84);
            throw null;
        }
        j jVar = new j(interfaceC1964e);
        Collection collection2 = collection;
        kotlin.jvm.internal.h.g(collection2, "<this>");
        ArrayList arrayList = new ArrayList();
        for (Object obj : collection2) {
            if (((Boolean) jVar.invoke(obj)).booleanValue()) {
                arrayList.add(obj);
            }
        }
        boolean zIsEmpty = arrayList.isEmpty();
        if (!zIsEmpty) {
            collection = arrayList;
        }
        Iterator it = collection.iterator();
        boolean z10 = false;
        boolean z11 = false;
        boolean z12 = false;
        while (true) {
            if (!it.hasNext()) {
                if (interfaceC1964e.r0() && interfaceC1964e.o() != Modality.ABSTRACT && interfaceC1964e.o() != Modality.SEALED) {
                    z10 = true;
                }
                if (z11 && !z12) {
                    modalityO = Modality.OPEN;
                    if (modalityO != null) {
                        break;
                    }
                    a(89);
                    throw null;
                }
                if (!z11 && z12) {
                    modalityO = z10 ? interfaceC1964e.o() : Modality.ABSTRACT;
                    if (modalityO != null) {
                        break;
                    }
                    a(90);
                    throw null;
                }
                HashSet<InterfaceC1962c> hashSet = new HashSet();
                for (InterfaceC1962c interfaceC1962c : collection) {
                    if (interfaceC1962c == null) {
                        a(15);
                        throw null;
                    }
                    LinkedHashSet linkedHashSet = new LinkedHashSet();
                    c(interfaceC1962c, linkedHashSet);
                    hashSet.addAll(linkedHashSet);
                }
                if (!hashSet.isEmpty() && kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.c.j((InterfaceC1969j) hashSet.iterator().next()).O0(kotlin.reflect.jvm.internal.impl.types.checker.h.f34854a) != null) {
                    throw new ClassCastException();
                }
                if (hashSet.size() > 1) {
                    LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                    for (Object obj2 : hashSet) {
                        Iterator it2 = linkedHashSet2.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                linkedHashSet2.add(obj2);
                                break;
                            }
                            Pair pair = new Pair((InterfaceC1961b) obj2, (InterfaceC1961b) it2.next());
                            InterfaceC1961b interfaceC1961b = (InterfaceC1961b) pair.component1();
                            InterfaceC1961b interfaceC1961b2 = (InterfaceC1961b) pair.component2();
                            if (!q(interfaceC1961b, interfaceC1961b2)) {
                                if (q(interfaceC1961b2, interfaceC1961b)) {
                                    break;
                                }
                            } else {
                                it2.remove();
                            }
                        }
                    }
                    hashSet = linkedHashSet2;
                }
                Modality modalityO2 = interfaceC1964e.o();
                if (modalityO2 == null) {
                    a(92);
                    throw null;
                }
                Modality modality = Modality.ABSTRACT;
                for (InterfaceC1962c interfaceC1962c2 : hashSet) {
                    Modality modalityO3 = (z10 && interfaceC1962c2.o() == Modality.ABSTRACT) ? modalityO2 : interfaceC1962c2.o();
                    if (modalityO3.compareTo(modality) < 0) {
                        modality = modalityO3;
                    }
                }
                if (modality != null) {
                    modalityO = modality;
                    break;
                } else {
                    a(93);
                    throw null;
                }
            }
            InterfaceC1962c interfaceC1962c3 = (InterfaceC1962c) it.next();
            int i3 = l.c[interfaceC1962c3.o().ordinal()];
            if (i3 == 1) {
                modalityO = Modality.FINAL;
                if (modalityO != null) {
                    break;
                }
                a(88);
                throw null;
            }
            if (i3 == 2) {
                throw new IllegalStateException("Member cannot have SEALED modality: " + interfaceC1962c3);
            }
            if (i3 == 3) {
                z11 = true;
            } else if (i3 == 4) {
                z12 = true;
            }
        }
        InterfaceC1962c interfaceC1962cH0 = ((InterfaceC1962c) s(collection, new i(0))).h0(interfaceC1964e, modalityO, zIsEmpty ? AbstractC1973n.f34078h : AbstractC1973n.f34077g, CallableMemberDescriptor$Kind.FAKE_OVERRIDE);
        pVar.p(interfaceC1962cH0, collection);
        pVar.b(interfaceC1962cH0);
    }

    public static ArrayList g(Object obj, LinkedList linkedList, Function1 function1, Function1 function2) {
        if (obj == null) {
            a(97);
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(obj);
        InterfaceC1961b interfaceC1961b = (InterfaceC1961b) function1.invoke(obj);
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            InterfaceC1961b interfaceC1961b2 = (InterfaceC1961b) function1.invoke(next);
            if (obj == next) {
                it.remove();
            } else {
                OverridingUtil$OverrideCompatibilityInfo$Result overridingUtil$OverrideCompatibilityInfo$ResultJ = j(interfaceC1961b, interfaceC1961b2);
                if (overridingUtil$OverrideCompatibilityInfo$ResultJ == OverridingUtil$OverrideCompatibilityInfo$Result.OVERRIDABLE) {
                    arrayList.add(next);
                    it.remove();
                } else if (overridingUtil$OverrideCompatibilityInfo$ResultJ == OverridingUtil$OverrideCompatibilityInfo$Result.CONFLICT) {
                    function2.invoke(next);
                    it.remove();
                }
            }
        }
        return arrayList;
    }

    public static m i(InterfaceC1961b interfaceC1961b, InterfaceC1961b interfaceC1961b2) {
        boolean z10;
        m mVarC;
        if (interfaceC1961b == null) {
            a(38);
            throw null;
        }
        if (interfaceC1961b2 == null) {
            a(39);
            throw null;
        }
        boolean z11 = interfaceC1961b instanceof InterfaceC1977s;
        if ((z11 && !(interfaceC1961b2 instanceof InterfaceC1977s)) || (((z10 = interfaceC1961b instanceof kotlin.reflect.jvm.internal.impl.descriptors.J)) && !(interfaceC1961b2 instanceof kotlin.reflect.jvm.internal.impl.descriptors.J))) {
            return m.c("Member kind mismatch");
        }
        if (!z11 && !z10) {
            throw new IllegalArgumentException("This type of CallableDescriptor cannot be checked for overridability: " + interfaceC1961b);
        }
        if (!interfaceC1961b.getName().equals(interfaceC1961b2.getName())) {
            return m.c("Name mismatch");
        }
        if ((interfaceC1961b.V() == null) != (interfaceC1961b2.V() == null)) {
            mVarC = m.c("Receiver presence mismatch");
        } else {
            mVarC = interfaceC1961b.N().size() != interfaceC1961b2.N().size() ? m.c("Value parameter number mismatch") : null;
        }
        if (mVarC != null) {
            return mVarC;
        }
        return null;
    }

    public static OverridingUtil$OverrideCompatibilityInfo$Result j(InterfaceC1961b interfaceC1961b, InterfaceC1961b interfaceC1961b2) {
        n nVar = c;
        OverridingUtil$OverrideCompatibilityInfo$Result overridingUtil$OverrideCompatibilityInfo$ResultB = nVar.l(interfaceC1961b2, interfaceC1961b, null).b();
        OverridingUtil$OverrideCompatibilityInfo$Result overridingUtil$OverrideCompatibilityInfo$ResultB2 = nVar.m(interfaceC1961b, interfaceC1961b2, null, false).b();
        OverridingUtil$OverrideCompatibilityInfo$Result overridingUtil$OverrideCompatibilityInfo$Result = OverridingUtil$OverrideCompatibilityInfo$Result.OVERRIDABLE;
        if (overridingUtil$OverrideCompatibilityInfo$ResultB == overridingUtil$OverrideCompatibilityInfo$Result && overridingUtil$OverrideCompatibilityInfo$ResultB2 == overridingUtil$OverrideCompatibilityInfo$Result) {
            return overridingUtil$OverrideCompatibilityInfo$Result;
        }
        OverridingUtil$OverrideCompatibilityInfo$Result overridingUtil$OverrideCompatibilityInfo$Result2 = OverridingUtil$OverrideCompatibilityInfo$Result.CONFLICT;
        return (overridingUtil$OverrideCompatibilityInfo$ResultB == overridingUtil$OverrideCompatibilityInfo$Result2 || overridingUtil$OverrideCompatibilityInfo$ResultB2 == overridingUtil$OverrideCompatibilityInfo$Result2) ? overridingUtil$OverrideCompatibilityInfo$Result2 : OverridingUtil$OverrideCompatibilityInfo$Result.INCOMPATIBLE;
    }

    public static boolean k(InterfaceC1961b interfaceC1961b, InterfaceC1961b interfaceC1961b2) {
        if (interfaceC1961b == null) {
            a(65);
            throw null;
        }
        if (interfaceC1961b2 == null) {
            a(66);
            throw null;
        }
        AbstractC2037w returnType = interfaceC1961b.getReturnType();
        AbstractC2037w returnType2 = interfaceC1961b2.getReturnType();
        if (!p(interfaceC1961b, interfaceC1961b2)) {
            return false;
        }
        J jF = c.f(interfaceC1961b.getTypeParameters(), interfaceC1961b2.getTypeParameters());
        if (interfaceC1961b instanceof InterfaceC1977s) {
            return o(interfaceC1961b, returnType, interfaceC1961b2, returnType2, jF);
        }
        if (!(interfaceC1961b instanceof kotlin.reflect.jvm.internal.impl.descriptors.J)) {
            throw new IllegalArgumentException("Unexpected callable: " + interfaceC1961b.getClass());
        }
        kotlin.reflect.jvm.internal.impl.descriptors.J j = (kotlin.reflect.jvm.internal.impl.descriptors.J) interfaceC1961b;
        kotlin.reflect.jvm.internal.impl.descriptors.J j2 = (kotlin.reflect.jvm.internal.impl.descriptors.J) interfaceC1961b2;
        I setter = j.getSetter();
        I setter2 = j2.getSetter();
        if (!((setter == null || setter2 == null) ? true : p(setter, setter2))) {
            return false;
        }
        if (j.U() && j2.U()) {
            return C2020e.g(jF, returnType.w(), returnType2.w());
        }
        return (j.U() || !j2.U()) && o(interfaceC1961b, returnType, interfaceC1961b2, returnType2, jF);
    }

    public static boolean o(InterfaceC1961b interfaceC1961b, AbstractC2037w abstractC2037w, InterfaceC1961b interfaceC1961b2, AbstractC2037w abstractC2037w2, J j) {
        if (interfaceC1961b == null) {
            a(71);
            throw null;
        }
        if (abstractC2037w == null) {
            a(72);
            throw null;
        }
        if (interfaceC1961b2 == null) {
            a(73);
            throw null;
        }
        if (abstractC2037w2 == null) {
            a(74);
            throw null;
        }
        return C2020e.m(C2020e.f34876a, j, abstractC2037w.w(), abstractC2037w2.w());
    }

    public static boolean p(InterfaceC1961b interfaceC1961b, InterfaceC1961b interfaceC1961b2) {
        if (interfaceC1961b == null) {
            a(67);
            throw null;
        }
        if (interfaceC1961b2 != null) {
            Integer numB = AbstractC1973n.b(interfaceC1961b.getVisibility(), interfaceC1961b2.getVisibility());
            return numB == null || numB.intValue() >= 0;
        }
        a(68);
        throw null;
    }

    public static boolean q(InterfaceC1961b interfaceC1961b, InterfaceC1961b interfaceC1961b2) {
        if (interfaceC1961b == null) {
            a(13);
            throw null;
        }
        if (interfaceC1961b2 == null) {
            a(14);
            throw null;
        }
        boolean zEquals = interfaceC1961b.equals(interfaceC1961b2);
        c cVar = c.f2327a;
        if (!zEquals && cVar.c(interfaceC1961b.a(), interfaceC1961b2.a(), false)) {
            return true;
        }
        InterfaceC1961b interfaceC1961bA = interfaceC1961b2.a();
        int i3 = e.f2328a;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        e.b(interfaceC1961b.a(), linkedHashSet);
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            if (cVar.c(interfaceC1961bA, (InterfaceC1961b) it.next(), false)) {
                return true;
            }
        }
        return false;
    }

    public static void r(InterfaceC1962c interfaceC1962c, Function1 function1) {
        C1972m c1972m;
        C1972m c1972mF;
        C1972m c1972m2;
        if (interfaceC1962c == null) {
            a(GifError.ERR_NO_IMAG_DSCR);
            throw null;
        }
        for (InterfaceC1962c interfaceC1962c2 : interfaceC1962c.h()) {
            if (interfaceC1962c2.getVisibility() == AbstractC1973n.f34077g) {
                r(interfaceC1962c2, function1);
            }
        }
        if (interfaceC1962c.getVisibility() != AbstractC1973n.f34077g) {
            return;
        }
        Collection<InterfaceC1962c> collectionH = interfaceC1962c.h();
        if (collectionH == null) {
            a(GifError.ERR_WRONG_RECORD);
            throw null;
        }
        if (!collectionH.isEmpty()) {
            Iterator it = collectionH.iterator();
            loop3: while (true) {
                c1972m = null;
                while (true) {
                    if (!it.hasNext()) {
                        break loop3;
                    }
                    C1972m visibility = ((InterfaceC1962c) it.next()).getVisibility();
                    if (c1972m != null) {
                        Integer numB = AbstractC1973n.b(visibility, c1972m);
                        if (numB != null) {
                            if (numB.intValue() > 0) {
                            }
                        }
                    }
                    c1972m = visibility;
                }
            }
            if (c1972m == null) {
                c1972mF = null;
                break;
            }
            Iterator it2 = collectionH.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    c1972mF = c1972m;
                    break;
                }
                Integer numB2 = AbstractC1973n.b(c1972m, ((InterfaceC1962c) it2.next()).getVisibility());
                if (numB2 == null || numB2.intValue() < 0) {
                    c1972mF = null;
                    break;
                }
            }
        } else {
            c1972mF = AbstractC1973n.f34080l;
        }
        if (c1972mF == null) {
            c1972mF = null;
            break;
        }
        if (interfaceC1962c.getKind() == CallableMemberDescriptor$Kind.FAKE_OVERRIDE) {
            for (InterfaceC1962c interfaceC1962c3 : collectionH) {
                if (interfaceC1962c3.o() != Modality.ABSTRACT && !interfaceC1962c3.getVisibility().equals(c1972mF)) {
                    c1972mF = null;
                    break;
                }
            }
        } else {
            c1972mF = AbstractC1973n.f(c1972mF.f34070a.c());
        }
        if (c1972mF == null) {
            if (function1 != null) {
                function1.invoke(interfaceC1962c);
            }
            c1972m2 = AbstractC1973n.f34075e;
        } else {
            c1972m2 = c1972mF;
        }
        if (interfaceC1962c instanceof G) {
            G g3 = (G) interfaceC1962c;
            if (c1972m2 == null) {
                G.T0(20);
                throw null;
            }
            g3.k = c1972m2;
            Iterator it3 = ((kotlin.reflect.jvm.internal.impl.descriptors.J) interfaceC1962c).v().iterator();
            while (it3.hasNext()) {
                r((kotlin.reflect.jvm.internal.impl.descriptors.I) it3.next(), c1972mF == null ? null : function1);
            }
            return;
        }
        if (interfaceC1962c instanceof t) {
            t tVar = (t) interfaceC1962c;
            if (c1972m2 != null) {
                tVar.f37286m = c1972m2;
                return;
            } else {
                t.T0(10);
                throw null;
            }
        }
        F f10 = (F) interfaceC1962c;
        f10.f37188l = c1972m2;
        if (c1972m2 != f10.G1().getVisibility()) {
            f10.f37184f = false;
        }
    }

    public static Object s(Collection collection, Function1 function1) {
        Object next;
        if (collection.size() == 1) {
            Object objB0 = s.B0(collection);
            if (objB0 != null) {
                return objB0;
            }
            a(78);
            throw null;
        }
        ArrayList arrayList = new ArrayList(2);
        ArrayList arrayList2 = new ArrayList(kotlin.collections.u.h0(collection));
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            arrayList2.add(function1.invoke(it.next()));
        }
        Object objB1 = s.B0(collection);
        InterfaceC1961b interfaceC1961b = (InterfaceC1961b) function1.invoke(objB1);
        for (Object obj : collection) {
            InterfaceC1961b interfaceC1961b2 = (InterfaceC1961b) function1.invoke(obj);
            if (interfaceC1961b2 == null) {
                a(69);
                throw null;
            }
            Iterator it2 = arrayList2.iterator();
            do {
                if (!it2.hasNext()) {
                    arrayList.add(obj);
                    break;
                }
            } while (k(interfaceC1961b2, (InterfaceC1961b) it2.next()));
            if (k(interfaceC1961b2, interfaceC1961b) && !k(interfaceC1961b, interfaceC1961b2)) {
                objB1 = obj;
            }
        }
        if (arrayList.isEmpty()) {
            if (objB1 != null) {
                return objB1;
            }
            a(79);
            throw null;
        }
        if (arrayList.size() == 1) {
            Object objB2 = s.B0(arrayList);
            if (objB2 != null) {
                return objB2;
            }
            a(80);
            throw null;
        }
        Iterator it3 = arrayList.iterator();
        do {
            if (!it3.hasNext()) {
                next = null;
                break;
            }
            next = it3.next();
        } while (AbstractC2018c.k(((InterfaceC1961b) function1.invoke(next)).getReturnType()));
        if (next != null) {
            return next;
        }
        Object objB3 = s.B0(arrayList);
        if (objB3 != null) {
            return objB3;
        }
        a(82);
        throw null;
    }

    public final J f(List list, List list2) {
        if (list == null) {
            a(40);
            throw null;
        }
        if (list2 == null) {
            a(41);
            throw null;
        }
        boolean zIsEmpty = list.isEmpty();
        kotlin.reflect.jvm.internal.impl.types.checker.e eVar = kotlin.reflect.jvm.internal.impl.types.checker.e.f34852a;
        kotlin.reflect.jvm.internal.impl.types.checker.f fVar = kotlin.reflect.jvm.internal.impl.types.checker.f.f34853a;
        kotlin.reflect.jvm.internal.impl.types.checker.c cVar = this.f2342a;
        if (zIsEmpty) {
            return new J(true, true, new A3.a((HashMap) null, cVar), eVar, fVar);
        }
        HashMap map = new HashMap();
        for (int i3 = 0; i3 < list.size(); i3++) {
            map.put(((kotlin.reflect.jvm.internal.impl.descriptors.Q) list.get(i3)).x(), ((kotlin.reflect.jvm.internal.impl.descriptors.Q) list2.get(i3)).x());
        }
        return new J(true, true, new A3.a(map, cVar), eVar, fVar);
    }

    public final void h(kotlin.reflect.jvm.internal.impl.name.h hVar, Collection collection, Collection collection2, InterfaceC1964e interfaceC1964e, p pVar) {
        Integer numB;
        if (hVar == null) {
            a(50);
            throw null;
        }
        if (collection == null) {
            a(51);
            throw null;
        }
        if (collection2 == null) {
            a(52);
            throw null;
        }
        if (interfaceC1964e == null) {
            a(53);
            throw null;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(collection);
        Iterator it = collection2.iterator();
        while (true) {
            int i3 = 0;
            if (!it.hasNext()) {
                if (linkedHashSet.size() >= 2) {
                    InterfaceC1969j interfaceC1969jG = ((InterfaceC1962c) linkedHashSet.iterator().next()).g();
                    if (!linkedHashSet.isEmpty()) {
                        Iterator it2 = linkedHashSet.iterator();
                        while (it2.hasNext()) {
                            if (((InterfaceC1962c) it2.next()).g() != interfaceC1969jG) {
                                LinkedList<InterfaceC1962c> linkedList = new LinkedList(linkedHashSet);
                                while (!linkedList.isEmpty()) {
                                    linkedList.isEmpty();
                                    InterfaceC1962c interfaceC1962c = null;
                                    for (InterfaceC1962c interfaceC1962c2 : linkedList) {
                                        if (interfaceC1962c == null || ((numB = AbstractC1973n.b(interfaceC1962c.getVisibility(), interfaceC1962c2.getVisibility())) != null && numB.intValue() < 0)) {
                                            interfaceC1962c = interfaceC1962c2;
                                        }
                                    }
                                    kotlin.jvm.internal.h.d(interfaceC1962c);
                                    e(g(interfaceC1962c, linkedList, new i(1), new k(i3, pVar, interfaceC1962c)), interfaceC1964e, pVar);
                                }
                                return;
                            }
                        }
                    }
                }
                Iterator it3 = linkedHashSet.iterator();
                while (it3.hasNext()) {
                    e(Collections.singleton((InterfaceC1962c) it3.next()), interfaceC1964e, pVar);
                }
                return;
            }
            InterfaceC1962c interfaceC1962c3 = (InterfaceC1962c) it.next();
            if (interfaceC1962c3 == null) {
                a(57);
                throw null;
            }
            ArrayList arrayList = new ArrayList(collection.size());
            int i10 = Vc.h.c;
            Vc.h hVarF = Vc.k.f();
            Iterator it4 = collection.iterator();
            while (it4.hasNext()) {
                InterfaceC1962c interfaceC1962c4 = (InterfaceC1962c) it4.next();
                OverridingUtil$OverrideCompatibilityInfo$Result overridingUtil$OverrideCompatibilityInfo$ResultB = l(interfaceC1962c4, interfaceC1962c3, interfaceC1964e).b();
                boolean z10 = !AbstractC1973n.e(interfaceC1962c4.getVisibility()) && AbstractC1973n.c(AbstractC1973n.f34082n, interfaceC1962c4, interfaceC1962c3) == null;
                int i11 = l.f2337b[overridingUtil$OverrideCompatibilityInfo$ResultB.ordinal()];
                if (i11 == 1) {
                    if (z10) {
                        hVarF.add(interfaceC1962c4);
                    }
                    arrayList.add(interfaceC1962c4);
                } else if (i11 == 2) {
                    if (z10) {
                        pVar.d(interfaceC1962c4, interfaceC1962c3);
                    }
                    arrayList.add(interfaceC1962c4);
                }
            }
            pVar.p(interfaceC1962c3, hVarF);
            linkedHashSet.removeAll(arrayList);
        }
    }

    public final m l(InterfaceC1961b interfaceC1961b, InterfaceC1961b interfaceC1961b2, InterfaceC1964e interfaceC1964e) {
        if (interfaceC1961b == null) {
            a(19);
            throw null;
        }
        if (interfaceC1961b2 != null) {
            return m(interfaceC1961b, interfaceC1961b2, interfaceC1964e, false);
        }
        a(20);
        throw null;
    }

    public final m m(InterfaceC1961b interfaceC1961b, InterfaceC1961b interfaceC1961b2, InterfaceC1964e interfaceC1964e, boolean z10) {
        if (interfaceC1961b == null) {
            a(22);
            throw null;
        }
        if (interfaceC1961b2 == null) {
            a(23);
            throw null;
        }
        m mVarN = n(interfaceC1961b, interfaceC1961b2, z10);
        boolean z11 = mVarN.b() == OverridingUtil$OverrideCompatibilityInfo$Result.OVERRIDABLE;
        List<f> list = f2340b;
        for (f fVar : list) {
            if (fVar.a() != ExternalOverridabilityCondition$Contract.CONFLICTS_ONLY && (!z11 || fVar.a() != ExternalOverridabilityCondition$Contract.SUCCESS_ONLY)) {
                int i3 = l.f2336a[fVar.b(interfaceC1961b, interfaceC1961b2, interfaceC1964e).ordinal()];
                if (i3 == 1) {
                    z11 = true;
                } else if (i3 == 2) {
                    return m.c("External condition");
                }
            }
        }
        if (!z11) {
            return mVarN;
        }
        for (f fVar2 : list) {
            if (fVar2.a() == ExternalOverridabilityCondition$Contract.CONFLICTS_ONLY) {
                int i10 = l.f2336a[fVar2.b(interfaceC1961b, interfaceC1961b2, interfaceC1964e).ordinal()];
                if (i10 == 1) {
                    throw new IllegalStateException("Contract violation in " + fVar2.getClass().getName() + " condition. It's not supposed to end with success");
                }
                if (i10 == 2) {
                    return m.c("External condition");
                }
            }
        }
        m mVar = m.c;
        if (mVar != null) {
            return mVar;
        }
        m.a(0);
        throw null;
    }

    public final m n(InterfaceC1961b interfaceC1961b, InterfaceC1961b interfaceC1961b2, boolean z10) {
        if (interfaceC1961b == null) {
            a(28);
            throw null;
        }
        if (interfaceC1961b2 == null) {
            a(29);
            throw null;
        }
        m mVarI = i(interfaceC1961b, interfaceC1961b2);
        if (mVarI != null) {
            return mVarI;
        }
        ArrayList arrayListD = d(interfaceC1961b);
        ArrayList arrayListD2 = d(interfaceC1961b2);
        List typeParameters = interfaceC1961b.getTypeParameters();
        List typeParameters2 = interfaceC1961b2.getTypeParameters();
        if (typeParameters.size() != typeParameters2.size()) {
            for (int i3 = 0; i3 < arrayListD.size(); i3++) {
                if (!kotlin.reflect.jvm.internal.impl.types.checker.d.f34851a.a((AbstractC2037w) arrayListD.get(i3), (AbstractC2037w) arrayListD2.get(i3))) {
                    return m.c("Type parameter number mismatch");
                }
            }
            return new m(OverridingUtil$OverrideCompatibilityInfo$Result.CONFLICT, "Type parameter number mismatch");
        }
        J jF = f(typeParameters, typeParameters2);
        for (int i10 = 0; i10 < typeParameters.size(); i10++) {
            kotlin.reflect.jvm.internal.impl.descriptors.Q q3 = (kotlin.reflect.jvm.internal.impl.descriptors.Q) typeParameters.get(i10);
            kotlin.reflect.jvm.internal.impl.descriptors.Q q6 = (kotlin.reflect.jvm.internal.impl.descriptors.Q) typeParameters2.get(i10);
            if (q3 == null) {
                a(47);
                throw null;
            }
            if (q6 == null) {
                a(48);
                throw null;
            }
            List<AbstractC2037w> upperBounds = q3.getUpperBounds();
            ArrayList arrayList = new ArrayList(q6.getUpperBounds());
            if (upperBounds.size() == arrayList.size()) {
                for (AbstractC2037w abstractC2037w : upperBounds) {
                    ListIterator listIterator = arrayList.listIterator();
                    do {
                        if (listIterator.hasNext()) {
                        }
                    } while (!b(abstractC2037w, (AbstractC2037w) listIterator.next(), jF));
                    listIterator.remove();
                }
            }
            return m.c("Type parameter bounds mismatch");
        }
        for (int i11 = 0; i11 < arrayListD.size(); i11++) {
            if (!b((AbstractC2037w) arrayListD.get(i11), (AbstractC2037w) arrayListD2.get(i11), jF)) {
                return m.c("Value parameter type mismatch");
            }
        }
        if ((interfaceC1961b instanceof InterfaceC1977s) && (interfaceC1961b2 instanceof InterfaceC1977s) && ((InterfaceC1977s) interfaceC1961b).isSuspend() != ((InterfaceC1977s) interfaceC1961b2).isSuspend()) {
            return new m(OverridingUtil$OverrideCompatibilityInfo$Result.CONFLICT, "Incompatible suspendability");
        }
        if (z10) {
            AbstractC2037w returnType = interfaceC1961b.getReturnType();
            AbstractC2037w returnType2 = interfaceC1961b2.getReturnType();
            if (returnType != null && returnType2 != null && (!AbstractC2018c.j(returnType2) || !AbstractC2018c.j(returnType))) {
                if (!C2020e.m(C2020e.f34876a, jF, returnType2.w(), returnType.w())) {
                    return new m(OverridingUtil$OverrideCompatibilityInfo$Result.CONFLICT, "Return type mismatch");
                }
            }
        }
        m mVar = m.c;
        if (mVar != null) {
            return mVar;
        }
        m.a(0);
        throw null;
    }
}
