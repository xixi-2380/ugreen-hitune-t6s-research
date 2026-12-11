package Gc;

import com.alibaba.fastjson.asm.Opcodes;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import kotlin.reflect.jvm.internal.impl.descriptors.AbstractC1973n;
import kotlin.reflect.jvm.internal.impl.descriptors.C;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor$Kind;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.G;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1961b;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1962c;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1966g;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1970k;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1971l;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1982x;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.N;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2037w;
import kotlin.reflect.jvm.internal.impl.types.K;
import org.apache.commons.codec.binary.BaseNCodec;
import p201pc.B;
import p201pc.I;
import p201pc.w;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f2328a = 0;

    static {
        new kotlin.reflect.jvm.internal.impl.name.c("kotlin.jvm.JvmName");
    }

    public static /* synthetic */ void a(int i3) {
        String str;
        int i10;
        switch (i3) {
            case 4:
            case 7:
            case 9:
            case 10:
            case 12:
            case 22:
            case 40:
            case 42:
            case 43:
            case 47:
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            case 60:
            case 62:
            case 63:
            case 65:
            case 72:
            case BaseNCodec.MIME_CHUNK_SIZE /* 76 */:
            case 83:
            case 84:
            case 86:
            case Opcodes.DUP /* 89 */:
            case 94:
            case 96:
                str = "@NotNull method %s.%s must not return null";
                break;
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i3) {
            case 4:
            case 7:
            case 9:
            case 10:
            case 12:
            case 22:
            case 40:
            case 42:
            case 43:
            case 47:
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            case 60:
            case 62:
            case 63:
            case 65:
            case 72:
            case BaseNCodec.MIME_CHUNK_SIZE /* 76 */:
            case 83:
            case 84:
            case 86:
            case Opcodes.DUP /* 89 */:
            case 94:
            case 96:
                i10 = 2;
                break;
            default:
                i10 = 3;
                break;
        }
        Object[] objArr = new Object[i10];
        switch (i3) {
            case 1:
            case 2:
            case 3:
            case 5:
            case 6:
            case 8:
            case 11:
            case 13:
            case 14:
            case 15:
            case 21:
            case 23:
            case 24:
            case 34:
            case 35:
            case 36:
            case 57:
            case 58:
            case 59:
            case 61:
            case 64:
            case 82:
            case 95:
            case 97:
                objArr[0] = "descriptor";
                break;
            case 4:
            case 7:
            case 9:
            case 10:
            case 12:
            case 22:
            case 40:
            case 42:
            case 43:
            case 47:
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            case 60:
            case 62:
            case 63:
            case 65:
            case 72:
            case BaseNCodec.MIME_CHUNK_SIZE /* 76 */:
            case 83:
            case 84:
            case 86:
            case Opcodes.DUP /* 89 */:
            case 94:
            case 96:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/resolve/DescriptorUtils";
                break;
            case 16:
                objArr[0] = "first";
                break;
            case 17:
                objArr[0] = "second";
                break;
            case 18:
            case 19:
                objArr[0] = "aClass";
                break;
            case 20:
                objArr[0] = "kotlinType";
                break;
            case 25:
                objArr[0] = "declarationDescriptor";
                break;
            case 26:
            case 28:
                objArr[0] = "subClass";
                break;
            case 27:
            case 29:
            case 33:
                objArr[0] = "superClass";
                break;
            case 30:
            case 32:
            case 45:
            case 67:
                objArr[0] = "type";
                break;
            case 31:
                objArr[0] = "other";
                break;
            case 37:
                objArr[0] = "classKind";
                break;
            case 38:
            case 39:
            case 41:
            case 44:
            case 48:
            case 54:
            case 68:
            case 69:
            case 70:
            case 77:
            case 78:
                objArr[0] = "classDescriptor";
                break;
            case 46:
                objArr[0] = "typeConstructor";
                break;
            case 55:
                objArr[0] = "innerClassName";
                break;
            case 56:
                objArr[0] = "location";
                break;
            case 66:
                objArr[0] = "variable";
                break;
            case 71:
                objArr[0] = "f";
                break;
            case 73:
                objArr[0] = "current";
                break;
            case 74:
                objArr[0] = "result";
                break;
            case 75:
                objArr[0] = "memberDescriptor";
                break;
            case Opcodes.IASTORE /* 79 */:
            case 80:
            case 81:
                objArr[0] = "annotated";
                break;
            case 85:
            case 87:
            case 90:
            case 92:
                objArr[0] = "scope";
                break;
            case 88:
            case 91:
            case 93:
                objArr[0] = "name";
                break;
            default:
                objArr[0] = "containingDeclaration";
                break;
        }
        switch (i3) {
            case 4:
                objArr[1] = "getFqNameSafe";
                break;
            case 7:
                objArr[1] = "getFqNameUnsafe";
                break;
            case 9:
            case 10:
                objArr[1] = "getFqNameFromTopLevelClass";
                break;
            case 12:
                objArr[1] = "getClassIdForNonLocalClass";
                break;
            case 22:
                objArr[1] = "getContainingModule";
                break;
            case 40:
                objArr[1] = "getSuperclassDescriptors";
                break;
            case 42:
            case 43:
                objArr[1] = "getSuperClassType";
                break;
            case 47:
                objArr[1] = "getClassDescriptorForTypeConstructor";
                break;
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
                objArr[1] = "getDefaultConstructorVisibility";
                break;
            case 60:
                objArr[1] = "unwrapFakeOverride";
                break;
            case 62:
            case 63:
                objArr[1] = "unwrapSubstitutionOverride";
                break;
            case 65:
                objArr[1] = "unwrapFakeOverrideToAnyDeclaration";
                break;
            case 72:
                objArr[1] = "getAllOverriddenDescriptors";
                break;
            case BaseNCodec.MIME_CHUNK_SIZE /* 76 */:
                objArr[1] = "getAllOverriddenDeclarations";
                break;
            case 83:
            case 84:
                objArr[1] = "getContainingSourceFile";
                break;
            case 86:
                objArr[1] = "getAllDescriptors";
                break;
            case Opcodes.DUP /* 89 */:
                objArr[1] = "getFunctionByName";
                break;
            case 94:
                objArr[1] = "getPropertyByName";
                break;
            case 96:
                objArr[1] = "getDirectMember";
                break;
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/DescriptorUtils";
                break;
        }
        switch (i3) {
            case 1:
                objArr[2] = "isLocal";
                break;
            case 2:
                objArr[2] = "getFqName";
                break;
            case 3:
                objArr[2] = "getFqNameSafe";
                break;
            case 4:
            case 7:
            case 9:
            case 10:
            case 12:
            case 22:
            case 40:
            case 42:
            case 43:
            case 47:
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            case 60:
            case 62:
            case 63:
            case 65:
            case 72:
            case BaseNCodec.MIME_CHUNK_SIZE /* 76 */:
            case 83:
            case 84:
            case 86:
            case Opcodes.DUP /* 89 */:
            case 94:
            case 96:
                break;
            case 5:
                objArr[2] = "getFqNameSafeIfPossible";
                break;
            case 6:
                objArr[2] = "getFqNameUnsafe";
                break;
            case 8:
                objArr[2] = "getFqNameFromTopLevelClass";
                break;
            case 11:
                objArr[2] = "getClassIdForNonLocalClass";
                break;
            case 13:
                objArr[2] = "isExtension";
                break;
            case 14:
                objArr[2] = "isOverride";
                break;
            case 15:
                objArr[2] = "isStaticDeclaration";
                break;
            case 16:
            case 17:
                objArr[2] = "areInSameModule";
                break;
            case 18:
            case 19:
                objArr[2] = "getParentOfType";
                break;
            case 20:
            case 23:
                objArr[2] = "getContainingModuleOrNull";
                break;
            case 21:
                objArr[2] = "getContainingModule";
                break;
            case 24:
                objArr[2] = "getContainingClass";
                break;
            case 25:
                objArr[2] = "isAncestor";
                break;
            case 26:
            case 27:
                objArr[2] = "isDirectSubclass";
                break;
            case 28:
            case 29:
                objArr[2] = "isSubclass";
                break;
            case 30:
            case 31:
                objArr[2] = "isSameClass";
                break;
            case 32:
            case 33:
                objArr[2] = "isSubtypeOfClass";
                break;
            case 34:
                objArr[2] = "isAnonymousObject";
                break;
            case 35:
                objArr[2] = "isAnonymousFunction";
                break;
            case 36:
                objArr[2] = "isEnumEntry";
                break;
            case 37:
                objArr[2] = "isKindOf";
                break;
            case 38:
                objArr[2] = "hasAbstractMembers";
                break;
            case 39:
                objArr[2] = "getSuperclassDescriptors";
                break;
            case 41:
                objArr[2] = "getSuperClassType";
                break;
            case 44:
                objArr[2] = "getSuperClassDescriptor";
                break;
            case 45:
                objArr[2] = "getClassDescriptorForType";
                break;
            case 46:
                objArr[2] = "getClassDescriptorForTypeConstructor";
                break;
            case 48:
                objArr[2] = "getDefaultConstructorVisibility";
                break;
            case 54:
            case 55:
            case 56:
                objArr[2] = "getInnerClassByName";
                break;
            case 57:
                objArr[2] = "isStaticNestedClass";
                break;
            case 58:
                objArr[2] = "isTopLevelOrInnerClass";
                break;
            case 59:
                objArr[2] = "unwrapFakeOverride";
                break;
            case 61:
                objArr[2] = "unwrapSubstitutionOverride";
                break;
            case 64:
                objArr[2] = "unwrapFakeOverrideToAnyDeclaration";
                break;
            case 66:
            case 67:
                objArr[2] = "shouldRecordInitializerForProperty";
                break;
            case 68:
                objArr[2] = "classCanHaveAbstractFakeOverride";
                break;
            case 69:
                objArr[2] = "classCanHaveAbstractDeclaration";
                break;
            case 70:
                objArr[2] = "classCanHaveOpenMembers";
                break;
            case 71:
                objArr[2] = "getAllOverriddenDescriptors";
                break;
            case 73:
            case 74:
                objArr[2] = "collectAllOverriddenDescriptors";
                break;
            case 75:
                objArr[2] = "getAllOverriddenDeclarations";
                break;
            case 77:
                objArr[2] = "isSingletonOrAnonymousObject";
                break;
            case 78:
                objArr[2] = "canHaveDeclaredConstructors";
                break;
            case Opcodes.IASTORE /* 79 */:
                objArr[2] = "getJvmName";
                break;
            case 80:
                objArr[2] = "findJvmNameAnnotation";
                break;
            case 81:
                objArr[2] = "hasJvmNameAnnotation";
                break;
            case 82:
                objArr[2] = "getContainingSourceFile";
                break;
            case 85:
                objArr[2] = "getAllDescriptors";
                break;
            case 87:
            case 88:
                objArr[2] = "getFunctionByName";
                break;
            case 90:
            case 91:
                objArr[2] = "getFunctionByNameOrNull";
                break;
            case 92:
            case 93:
                objArr[2] = "getPropertyByName";
                break;
            case 95:
                objArr[2] = "getDirectMember";
                break;
            case 97:
                objArr[2] = "isMethodOfAny";
                break;
            default:
                objArr[2] = "getDispatchReceiverParameterIfNeeded";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i3) {
            case 4:
            case 7:
            case 9:
            case 10:
            case 12:
            case 22:
            case 40:
            case 42:
            case 43:
            case 47:
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            case 60:
            case 62:
            case 63:
            case 65:
            case 72:
            case BaseNCodec.MIME_CHUNK_SIZE /* 76 */:
            case 83:
            case 84:
            case 86:
            case Opcodes.DUP /* 89 */:
            case 94:
            case 96:
                throw new IllegalStateException(str2);
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    public static void b(InterfaceC1961b interfaceC1961b, LinkedHashSet linkedHashSet) {
        if (interfaceC1961b == null) {
            a(73);
            throw null;
        }
        if (linkedHashSet.contains(interfaceC1961b)) {
            return;
        }
        Iterator it = interfaceC1961b.a().h().iterator();
        while (it.hasNext()) {
            InterfaceC1961b interfaceC1961bA = ((InterfaceC1961b) it.next()).a();
            b(interfaceC1961bA, linkedHashSet);
            linkedHashSet.add(interfaceC1961bA);
        }
    }

    public static InterfaceC1964e c(AbstractC2037w abstractC2037w) {
        if (abstractC2037w == null) {
            a(45);
            throw null;
        }
        K kS = abstractC2037w.s();
        if (kS == null) {
            a(46);
            throw null;
        }
        InterfaceC1964e interfaceC1964e = (InterfaceC1964e) kS.a();
        if (interfaceC1964e != null) {
            return interfaceC1964e;
        }
        a(47);
        throw null;
    }

    public static InterfaceC1982x d(InterfaceC1969j interfaceC1969j) {
        if (interfaceC1969j == null) {
            a(21);
            throw null;
        }
        InterfaceC1982x interfaceC1982xE = e(interfaceC1969j);
        if (interfaceC1982xE != null) {
            return interfaceC1982xE;
        }
        a(22);
        throw null;
    }

    public static InterfaceC1982x e(InterfaceC1969j interfaceC1969j) {
        if (interfaceC1969j == null) {
            a(23);
            throw null;
        }
        while (interfaceC1969j != null) {
            if (interfaceC1969j instanceof InterfaceC1982x) {
                return (InterfaceC1982x) interfaceC1969j;
            }
            if (interfaceC1969j instanceof G) {
                return ((w) ((G) interfaceC1969j)).f37304d;
            }
            interfaceC1969j = interfaceC1969j.g();
        }
        return null;
    }

    public static N f(InterfaceC1969j interfaceC1969j) {
        N n6 = N.f34063b;
        if (interfaceC1969j == null) {
            a(82);
            throw null;
        }
        if (interfaceC1969j instanceof I) {
            interfaceC1969j = ((I) interfaceC1969j).G1();
        }
        if (interfaceC1969j instanceof InterfaceC1970k) {
            ((InterfaceC1970k) interfaceC1969j).b().getClass();
        }
        return n6;
    }

    public static kotlin.reflect.jvm.internal.impl.name.e g(InterfaceC1969j interfaceC1969j) {
        if (interfaceC1969j != null) {
            kotlin.reflect.jvm.internal.impl.name.c cVarH = h(interfaceC1969j);
            return cVarH != null ? cVarH.i() : g(interfaceC1969j.g()).b(interfaceC1969j.getName());
        }
        a(2);
        throw null;
    }

    public static kotlin.reflect.jvm.internal.impl.name.c h(InterfaceC1969j interfaceC1969j) {
        if (interfaceC1969j == null) {
            a(5);
            throw null;
        }
        if ((interfaceC1969j instanceof InterfaceC1982x) || Oc.i.f(interfaceC1969j)) {
            return kotlin.reflect.jvm.internal.impl.name.c.c;
        }
        if (interfaceC1969j instanceof G) {
            return ((w) ((G) interfaceC1969j)).f37305e;
        }
        if (interfaceC1969j instanceof C) {
            return ((B) ((C) interfaceC1969j)).f37178f;
        }
        return null;
    }

    public static InterfaceC1969j i(InterfaceC1969j interfaceC1969j, Class cls, boolean z10) {
        if (interfaceC1969j == null) {
            return null;
        }
        if (z10) {
            interfaceC1969j = interfaceC1969j.g();
        }
        while (interfaceC1969j != null) {
            if (cls.isInstance(interfaceC1969j)) {
                return interfaceC1969j;
            }
            interfaceC1969j = interfaceC1969j.g();
        }
        return null;
    }

    public static InterfaceC1964e j(InterfaceC1964e interfaceC1964e) {
        if (interfaceC1964e == null) {
            a(44);
            throw null;
        }
        Iterator it = interfaceC1964e.x().r().iterator();
        while (it.hasNext()) {
            InterfaceC1964e interfaceC1964eC = c((AbstractC2037w) it.next());
            if (interfaceC1964eC.getKind() != ClassKind.INTERFACE) {
                return interfaceC1964eC;
            }
        }
        return null;
    }

    public static boolean k(InterfaceC1969j interfaceC1969j) {
        return n(interfaceC1969j, ClassKind.CLASS) && interfaceC1969j.getName().equals(kotlin.reflect.jvm.internal.impl.name.j.f34456a);
    }

    public static boolean l(InterfaceC1969j interfaceC1969j) {
        return n(interfaceC1969j, ClassKind.OBJECT) && ((InterfaceC1964e) interfaceC1969j).g0();
    }

    public static boolean m(InterfaceC1969j interfaceC1969j) {
        if (interfaceC1969j != null) {
            return n(interfaceC1969j, ClassKind.ENUM_ENTRY);
        }
        a(36);
        throw null;
    }

    public static boolean n(InterfaceC1969j interfaceC1969j, ClassKind classKind) {
        if (classKind != null) {
            return (interfaceC1969j instanceof InterfaceC1964e) && ((InterfaceC1964e) interfaceC1969j).getKind() == classKind;
        }
        a(37);
        throw null;
    }

    public static boolean o(InterfaceC1969j interfaceC1969j) {
        if (interfaceC1969j == null) {
            a(1);
            throw null;
        }
        while (interfaceC1969j != null) {
            if (k(interfaceC1969j) || ((interfaceC1969j instanceof InterfaceC1971l) && ((InterfaceC1971l) interfaceC1969j).getVisibility() == AbstractC1973n.f34076f)) {
                return true;
            }
            interfaceC1969j = interfaceC1969j.g();
        }
        return false;
    }

    public static boolean p(AbstractC2037w abstractC2037w, InterfaceC1969j interfaceC1969j) {
        if (abstractC2037w == null) {
            a(30);
            throw null;
        }
        if (interfaceC1969j == null) {
            a(31);
            throw null;
        }
        InterfaceC1966g interfaceC1966gA = abstractC2037w.s().a();
        if (interfaceC1966gA == null) {
            return false;
        }
        InterfaceC1969j interfaceC1969jA = interfaceC1966gA.a();
        return (interfaceC1969jA instanceof InterfaceC1966g) && (interfaceC1969j instanceof InterfaceC1966g) && ((InterfaceC1966g) interfaceC1969j).x().equals(((InterfaceC1966g) interfaceC1969jA).x());
    }

    public static boolean q(InterfaceC1969j interfaceC1969j) {
        return (n(interfaceC1969j, ClassKind.CLASS) || n(interfaceC1969j, ClassKind.INTERFACE)) && ((InterfaceC1964e) interfaceC1969j).o() == Modality.SEALED;
    }

    public static boolean r(AbstractC2037w abstractC2037w, InterfaceC1969j interfaceC1969j) {
        if (abstractC2037w == null) {
            a(32);
            throw null;
        }
        if (interfaceC1969j == null) {
            a(33);
            throw null;
        }
        if (p(abstractC2037w, interfaceC1969j)) {
            return true;
        }
        Iterator it = abstractC2037w.s().r().iterator();
        while (it.hasNext()) {
            if (r((AbstractC2037w) it.next(), interfaceC1969j)) {
                return true;
            }
        }
        return false;
    }

    public static boolean s(InterfaceC1969j interfaceC1969j) {
        return interfaceC1969j != null && (interfaceC1969j.g() instanceof C);
    }

    public static InterfaceC1962c t(InterfaceC1962c interfaceC1962c) {
        if (interfaceC1962c == null) {
            a(59);
            throw null;
        }
        while (interfaceC1962c.getKind() == CallableMemberDescriptor$Kind.FAKE_OVERRIDE) {
            Collection collectionH = interfaceC1962c.h();
            if (collectionH.isEmpty()) {
                throw new IllegalStateException("Fake override should have at least one overridden descriptor: " + interfaceC1962c);
            }
            interfaceC1962c = (InterfaceC1962c) collectionH.iterator().next();
        }
        return interfaceC1962c;
    }
}
