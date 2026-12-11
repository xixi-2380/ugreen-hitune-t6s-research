package p152lc;

import com.alibaba.fastjson.asm.Opcodes;
import com.aliyun.alink.linkkit.api.LinkKitErrorCode;
import com.aliyun.alink.linksdk.alcs.coap.option.OptionNumberRegistry;
import com.jieli.bluetooth_connect.constant.GattError;
import com.jieli.lib.gif.GifError;
import com.quick.qt.commonsdk.statistics.UMErrorCode;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptySet;
import kotlin.collections.p;
import kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import kotlin.reflect.jvm.internal.impl.descriptors.AbstractC1976q;
import kotlin.reflect.jvm.internal.impl.descriptors.C;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1966g;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1977s;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1982x;
import kotlin.reflect.jvm.internal.impl.descriptors.J;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.name.h;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.builtins.b;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.builtins.c;
import kotlin.reflect.jvm.internal.impl.storage.e;
import kotlin.reflect.jvm.internal.impl.storage.k;
import kotlin.reflect.jvm.internal.impl.types.A;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2018c;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2037w;
import kotlin.reflect.jvm.internal.impl.types.F;
import kotlin.reflect.jvm.internal.impl.types.K;
import kotlin.reflect.jvm.internal.impl.types.N;
import kotlin.reflect.jvm.internal.impl.types.U;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.W;
import org.apache.commons.codec.binary.BaseNCodec;
import p165mc.j;
import p177nc.f;
import p177nc.g;
import p187oc.a;
import p187oc.d;
import p201pc.B;
import p201pc.H;
import p201pc.I;
import p201pc.z;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class i {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final h f35689e = h.g("<built-ins module>");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public z f35690a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final kotlin.reflect.jvm.internal.impl.storage.i f35691b;
    public final e c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final k f35692d;

    public i(k kVar) {
        this.f35692d = kVar;
        kVar.b(new f(this, 0));
        this.f35691b = new kotlin.reflect.jvm.internal.impl.storage.i(kVar, new f(this, 1));
        this.c = kVar.c(new g(this, 0));
    }

    public static boolean A(AbstractC2037w abstractC2037w, kotlin.reflect.jvm.internal.impl.name.e eVar) {
        if (eVar != null) {
            return z(abstractC2037w, eVar) && !abstractC2037w.t();
        }
        a(OptionNumberRegistry.RESERVED_3);
        throw null;
    }

    public static boolean B(InterfaceC1977s interfaceC1977s) {
        if (interfaceC1977s == null) {
            a(162);
            throw null;
        }
        if (interfaceC1977s.a().getAnnotations().m(n.f35737m)) {
            return true;
        }
        if (!(interfaceC1977s instanceof J)) {
            return false;
        }
        J j = (J) interfaceC1977s;
        boolean zU = j.U();
        H getter = j.getGetter();
        I setter = j.getSetter();
        if (getter == null || !B(getter)) {
            return false;
        }
        if (zU) {
            return setter != null && B(setter);
        }
        return true;
    }

    public static boolean C(AbstractC2037w abstractC2037w, kotlin.reflect.jvm.internal.impl.name.e eVar) {
        if (abstractC2037w == null) {
            a(GifError.ERR_D_NO_COLOR_MAP);
            throw null;
        }
        if (eVar != null) {
            return !abstractC2037w.t() && z(abstractC2037w, eVar);
        }
        a(GifError.ERR_WRONG_RECORD);
        throw null;
    }

    public static boolean D(AbstractC2037w abstractC2037w) {
        if (abstractC2037w == null) {
            a(137);
            throw null;
        }
        if (abstractC2037w != null) {
            return z(abstractC2037w, n.f35726b) && !U.e(abstractC2037w);
        }
        a(139);
        throw null;
    }

    public static boolean E(AbstractC2037w abstractC2037w) {
        if (abstractC2037w.t()) {
            return false;
        }
        InterfaceC1966g interfaceC1966gA = abstractC2037w.s().a();
        return (interfaceC1966gA instanceof InterfaceC1964e) && s((InterfaceC1964e) interfaceC1966gA) != null;
    }

    public static boolean F(AbstractC2037w abstractC2037w) {
        return C(abstractC2037w, n.f35732f);
    }

    public static boolean G(K k, kotlin.reflect.jvm.internal.impl.name.e eVar) {
        if (k == null) {
            a(102);
            throw null;
        }
        if (eVar != null) {
            InterfaceC1966g interfaceC1966gA = k.a();
            return (interfaceC1966gA instanceof InterfaceC1964e) && b((InterfaceC1964e) interfaceC1966gA, eVar);
        }
        a(103);
        throw null;
    }

    public static boolean H(InterfaceC1966g interfaceC1966g) {
        if (interfaceC1966g == null) {
            a(10);
            throw null;
        }
        for (InterfaceC1969j interfaceC1969jG = interfaceC1966g; interfaceC1969jG != null; interfaceC1969jG = interfaceC1969jG.g()) {
            if (interfaceC1969jG instanceof C) {
                return ((B) ((C) interfaceC1969jG)).f37178f.h(o.k);
            }
        }
        return false;
    }

    public static /* synthetic */ void a(int i3) {
        String str;
        int i10;
        switch (i3) {
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 11:
            case 13:
            case 15:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
            case 45:
            case 46:
            case 48:
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            case 55:
            case 56:
            case 57:
            case 58:
            case 59:
            case 60:
            case 61:
            case 62:
            case 63:
            case 64:
            case 65:
            case 66:
            case 67:
            case 69:
            case 70:
            case 71:
            case 75:
            case 82:
            case 85:
            case 87:
            case 88:
                str = "@NotNull method %s.%s must not return null";
                break;
            case 9:
            case 10:
            case 12:
            case 14:
            case 16:
            case 17:
            case 47:
            case 54:
            case 68:
            case 72:
            case 73:
            case 74:
            case BaseNCodec.MIME_CHUNK_SIZE /* 76 */:
            case 77:
            case 78:
            case Opcodes.IASTORE /* 79 */:
            case 80:
            case 81:
            case 83:
            case 84:
            case 86:
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i3) {
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 11:
            case 13:
            case 15:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
            case 45:
            case 46:
            case 48:
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            case 55:
            case 56:
            case 57:
            case 58:
            case 59:
            case 60:
            case 61:
            case 62:
            case 63:
            case 64:
            case 65:
            case 66:
            case 67:
            case 69:
            case 70:
            case 71:
            case 75:
            case 82:
            case 85:
            case 87:
            case 88:
                i10 = 2;
                break;
            case 9:
            case 10:
            case 12:
            case 14:
            case 16:
            case 17:
            case 47:
            case 54:
            case 68:
            case 72:
            case 73:
            case 74:
            case BaseNCodec.MIME_CHUNK_SIZE /* 76 */:
            case 77:
            case 78:
            case Opcodes.IASTORE /* 79 */:
            case 80:
            case 81:
            case 83:
            case 84:
            case 86:
            default:
                i10 = 3;
                break;
        }
        Object[] objArr = new Object[i10];
        switch (i3) {
            case 1:
            case 73:
                objArr[0] = "module";
                break;
            case 2:
                objArr[0] = "computation";
                break;
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 11:
            case 13:
            case 15:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
            case 45:
            case 46:
            case 48:
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            case 55:
            case 56:
            case 57:
            case 58:
            case 59:
            case 60:
            case 61:
            case 62:
            case 63:
            case 64:
            case 65:
            case 66:
            case 67:
            case 69:
            case 70:
            case 71:
            case 75:
            case 82:
            case 85:
            case 87:
            case 88:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns";
                break;
            case 9:
            case 10:
            case 77:
            case 78:
            case 90:
            case 97:
            case 104:
            case GifError.ERR_D_DATA_TOO_BIG /* 108 */:
            case GifError.ERR_D_NOT_ENOUGH_MEM /* 109 */:
            case 144:
            case 147:
            case Opcodes.LCMP /* 148 */:
            case 150:
            case Opcodes.IFLE /* 158 */:
            case Opcodes.IF_ICMPEQ /* 159 */:
            case 160:
            case 161:
                objArr[0] = "descriptor";
                break;
            case 12:
            case 99:
            case 101:
            case 103:
            case GifError.ERR_NO_IMAG_DSCR /* 105 */:
            case GifError.ERR_WRONG_RECORD /* 107 */:
            case OptionNumberRegistry.RESERVED_3 /* 136 */:
                objArr[0] = "fqName";
                break;
            case 14:
                objArr[0] = "simpleName";
                break;
            case 16:
            case 17:
            case 54:
            case Opcodes.DUP /* 89 */:
            case 91:
            case 92:
            case 93:
            case 94:
            case 95:
            case 96:
            case 98:
            case 100:
            case GifError.ERR_D_NO_COLOR_MAP /* 106 */:
            case 110:
            case 111:
            case 112:
            case UMErrorCode.E_UM_BE_FILE_OVERSIZE /* 114 */:
            case 115:
            case 116:
            case 117:
            case 118:
            case 119:
            case 120:
            case 121:
            case LinkKitErrorCode.ERROR_PARAMS_SECURE_MODE_ITLS_WITH_PS_NULL /* 122 */:
            case LinkKitErrorCode.ERROR_STATE_LINKKIT_DEINITING /* 123 */:
            case 124:
            case 125:
            case 126:
            case 127:
            case 128:
            case 129:
            case 130:
            case 131:
            case OptionNumberRegistry.RESERVED_2 /* 132 */:
            case GattError.GATT_ERROR /* 133 */:
            case 134:
            case 135:
            case 137:
            case 138:
            case 139:
            case OptionNumberRegistry.RESERVED_4 /* 140 */:
            case 141:
            case 142:
            case 143:
            case 145:
            case 146:
            case Opcodes.FCMPL /* 149 */:
            case Opcodes.DCMPL /* 151 */:
            case 152:
            case Opcodes.IFEQ /* 153 */:
            case Opcodes.IFNE /* 154 */:
            case 155:
            case 156:
            case 157:
            case 163:
                objArr[0] = "type";
                break;
            case 47:
                objArr[0] = "classSimpleName";
                break;
            case 68:
                objArr[0] = "arrayType";
                break;
            case 72:
                objArr[0] = "notNullArrayType";
                break;
            case 74:
                objArr[0] = "primitiveType";
                break;
            case BaseNCodec.MIME_CHUNK_SIZE /* 76 */:
                objArr[0] = "kotlinType";
                break;
            case Opcodes.IASTORE /* 79 */:
            case 83:
                objArr[0] = "projectionType";
                break;
            case 80:
            case 84:
            case 86:
                objArr[0] = "argument";
                break;
            case 81:
                objArr[0] = "annotations";
                break;
            case 102:
                objArr[0] = "typeConstructor";
                break;
            case 113:
                objArr[0] = "classDescriptor";
                break;
            case 162:
                objArr[0] = "declarationDescriptor";
                break;
            default:
                objArr[0] = "storageManager";
                break;
        }
        switch (i3) {
            case 3:
                objArr[1] = "getAdditionalClassPartsProvider";
                break;
            case 4:
                objArr[1] = "getPlatformDependentDeclarationFilter";
                break;
            case 5:
                objArr[1] = "getClassDescriptorFactories";
                break;
            case 6:
                objArr[1] = "getStorageManager";
                break;
            case 7:
                objArr[1] = "getBuiltInsModule";
                break;
            case 8:
                objArr[1] = "getBuiltInPackagesImportedByDefault";
                break;
            case 9:
            case 10:
            case 12:
            case 14:
            case 16:
            case 17:
            case 47:
            case 54:
            case 68:
            case 72:
            case 73:
            case 74:
            case BaseNCodec.MIME_CHUNK_SIZE /* 76 */:
            case 77:
            case 78:
            case Opcodes.IASTORE /* 79 */:
            case 80:
            case 81:
            case 83:
            case 84:
            case 86:
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns";
                break;
            case 11:
                objArr[1] = "getBuiltInsPackageScope";
                break;
            case 13:
                objArr[1] = "getBuiltInClassByFqName";
                break;
            case 15:
                objArr[1] = "getBuiltInClassByName";
                break;
            case 18:
                objArr[1] = "getSuspendFunction";
                break;
            case 19:
                objArr[1] = "getKFunction";
                break;
            case 20:
                objArr[1] = "getKSuspendFunction";
                break;
            case 21:
                objArr[1] = "getKClass";
                break;
            case 22:
                objArr[1] = "getKType";
                break;
            case 23:
                objArr[1] = "getKCallable";
                break;
            case 24:
                objArr[1] = "getKProperty";
                break;
            case 25:
                objArr[1] = "getKProperty0";
                break;
            case 26:
                objArr[1] = "getKProperty1";
                break;
            case 27:
                objArr[1] = "getKProperty2";
                break;
            case 28:
                objArr[1] = "getKMutableProperty0";
                break;
            case 29:
                objArr[1] = "getKMutableProperty1";
                break;
            case 30:
                objArr[1] = "getKMutableProperty2";
                break;
            case 31:
                objArr[1] = "getIterator";
                break;
            case 32:
                objArr[1] = "getIterable";
                break;
            case 33:
                objArr[1] = "getMutableIterable";
                break;
            case 34:
                objArr[1] = "getMutableIterator";
                break;
            case 35:
                objArr[1] = "getCollection";
                break;
            case 36:
                objArr[1] = "getMutableCollection";
                break;
            case 37:
                objArr[1] = "getList";
                break;
            case 38:
                objArr[1] = "getMutableList";
                break;
            case 39:
                objArr[1] = "getSet";
                break;
            case 40:
                objArr[1] = "getMutableSet";
                break;
            case 41:
                objArr[1] = "getMap";
                break;
            case 42:
                objArr[1] = "getMutableMap";
                break;
            case 43:
                objArr[1] = "getMapEntry";
                break;
            case 44:
                objArr[1] = "getMutableMapEntry";
                break;
            case 45:
                objArr[1] = "getListIterator";
                break;
            case 46:
                objArr[1] = "getMutableListIterator";
                break;
            case 48:
                objArr[1] = "getBuiltInTypeByClassName";
                break;
            case 49:
                objArr[1] = "getNothingType";
                break;
            case 50:
                objArr[1] = "getNullableNothingType";
                break;
            case 51:
                objArr[1] = "getAnyType";
                break;
            case 52:
                objArr[1] = "getNullableAnyType";
                break;
            case 53:
                objArr[1] = "getDefaultBound";
                break;
            case 55:
                objArr[1] = "getPrimitiveKotlinType";
                break;
            case 56:
                objArr[1] = "getNumberType";
                break;
            case 57:
                objArr[1] = "getByteType";
                break;
            case 58:
                objArr[1] = "getShortType";
                break;
            case 59:
                objArr[1] = "getIntType";
                break;
            case 60:
                objArr[1] = "getLongType";
                break;
            case 61:
                objArr[1] = "getFloatType";
                break;
            case 62:
                objArr[1] = "getDoubleType";
                break;
            case 63:
                objArr[1] = "getCharType";
                break;
            case 64:
                objArr[1] = "getBooleanType";
                break;
            case 65:
                objArr[1] = "getUnitType";
                break;
            case 66:
                objArr[1] = "getStringType";
                break;
            case 67:
                objArr[1] = "getIterableType";
                break;
            case 69:
            case 70:
            case 71:
                objArr[1] = "getArrayElementType";
                break;
            case 75:
                objArr[1] = "getPrimitiveArrayKotlinType";
                break;
            case 82:
            case 85:
                objArr[1] = "getArrayType";
                break;
            case 87:
                objArr[1] = "getEnumType";
                break;
            case 88:
                objArr[1] = "getAnnotationType";
                break;
        }
        switch (i3) {
            case 1:
                objArr[2] = "setBuiltInsModule";
                break;
            case 2:
                objArr[2] = "setPostponedBuiltinsModuleComputation";
                break;
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 11:
            case 13:
            case 15:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
            case 45:
            case 46:
            case 48:
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            case 55:
            case 56:
            case 57:
            case 58:
            case 59:
            case 60:
            case 61:
            case 62:
            case 63:
            case 64:
            case 65:
            case 66:
            case 67:
            case 69:
            case 70:
            case 71:
            case 75:
            case 82:
            case 85:
            case 87:
            case 88:
                break;
            case 9:
                objArr[2] = "isBuiltIn";
                break;
            case 10:
                objArr[2] = "isUnderKotlinPackage";
                break;
            case 12:
                objArr[2] = "getBuiltInClassByFqName";
                break;
            case 14:
                objArr[2] = "getBuiltInClassByName";
                break;
            case 16:
                objArr[2] = "getPrimitiveClassDescriptor";
                break;
            case 17:
                objArr[2] = "getPrimitiveArrayClassDescriptor";
                break;
            case 47:
                objArr[2] = "getBuiltInTypeByClassName";
                break;
            case 54:
                objArr[2] = "getPrimitiveKotlinType";
                break;
            case 68:
                objArr[2] = "getArrayElementType";
                break;
            case 72:
            case 73:
                objArr[2] = "getElementTypeForUnsignedArray";
                break;
            case 74:
                objArr[2] = "getPrimitiveArrayKotlinType";
                break;
            case BaseNCodec.MIME_CHUNK_SIZE /* 76 */:
                objArr[2] = "getPrimitiveArrayKotlinTypeByPrimitiveKotlinType";
                break;
            case 77:
            case 94:
                objArr[2] = "getPrimitiveType";
                break;
            case 78:
                objArr[2] = "getPrimitiveArrayType";
                break;
            case Opcodes.IASTORE /* 79 */:
            case 80:
            case 81:
            case 83:
            case 84:
                objArr[2] = "getArrayType";
                break;
            case 86:
                objArr[2] = "getEnumType";
                break;
            case Opcodes.DUP /* 89 */:
                objArr[2] = "isArray";
                break;
            case 90:
            case 91:
                objArr[2] = "isArrayOrPrimitiveArray";
                break;
            case 92:
                objArr[2] = "isPrimitiveArray";
                break;
            case 93:
                objArr[2] = "getPrimitiveArrayElementType";
                break;
            case 95:
                objArr[2] = "isPrimitiveType";
                break;
            case 96:
                objArr[2] = "isPrimitiveTypeOrNullablePrimitiveType";
                break;
            case 97:
                objArr[2] = "isPrimitiveClass";
                break;
            case 98:
            case 99:
            case 100:
            case 101:
                objArr[2] = "isConstructedFromGivenClass";
                break;
            case 102:
            case 103:
                objArr[2] = "isTypeConstructorForGivenClass";
                break;
            case 104:
            case GifError.ERR_NO_IMAG_DSCR /* 105 */:
                objArr[2] = "classFqNameEquals";
                break;
            case GifError.ERR_D_NO_COLOR_MAP /* 106 */:
            case GifError.ERR_WRONG_RECORD /* 107 */:
                objArr[2] = "isNotNullConstructedFromGivenClass";
                break;
            case GifError.ERR_D_DATA_TOO_BIG /* 108 */:
                objArr[2] = "isSpecialClassWithNoSupertypes";
                break;
            case GifError.ERR_D_NOT_ENOUGH_MEM /* 109 */:
            case 110:
                objArr[2] = "isAny";
                break;
            case 111:
            case 113:
                objArr[2] = "isBoolean";
                break;
            case 112:
                objArr[2] = "isBooleanOrNullableBoolean";
                break;
            case UMErrorCode.E_UM_BE_FILE_OVERSIZE /* 114 */:
                objArr[2] = "isNumber";
                break;
            case 115:
                objArr[2] = "isChar";
                break;
            case 116:
                objArr[2] = "isCharOrNullableChar";
                break;
            case 117:
                objArr[2] = "isInt";
                break;
            case 118:
                objArr[2] = "isByte";
                break;
            case 119:
                objArr[2] = "isLong";
                break;
            case 120:
                objArr[2] = "isLongOrNullableLong";
                break;
            case 121:
                objArr[2] = "isShort";
                break;
            case LinkKitErrorCode.ERROR_PARAMS_SECURE_MODE_ITLS_WITH_PS_NULL /* 122 */:
                objArr[2] = "isFloat";
                break;
            case LinkKitErrorCode.ERROR_STATE_LINKKIT_DEINITING /* 123 */:
                objArr[2] = "isFloatOrNullableFloat";
                break;
            case 124:
                objArr[2] = "isDouble";
                break;
            case 125:
                objArr[2] = "isUByte";
                break;
            case 126:
                objArr[2] = "isUShort";
                break;
            case 127:
                objArr[2] = "isUInt";
                break;
            case 128:
                objArr[2] = "isULong";
                break;
            case 129:
                objArr[2] = "isUByteArray";
                break;
            case 130:
                objArr[2] = "isUShortArray";
                break;
            case 131:
                objArr[2] = "isUIntArray";
                break;
            case OptionNumberRegistry.RESERVED_2 /* 132 */:
                objArr[2] = "isULongArray";
                break;
            case GattError.GATT_ERROR /* 133 */:
                objArr[2] = "isUnsignedArrayType";
                break;
            case 134:
                objArr[2] = "isDoubleOrNullableDouble";
                break;
            case 135:
            case OptionNumberRegistry.RESERVED_3 /* 136 */:
                objArr[2] = "isConstructedFromGivenClassAndNotNullable";
                break;
            case 137:
                objArr[2] = "isNothing";
                break;
            case 138:
                objArr[2] = "isNullableNothing";
                break;
            case 139:
                objArr[2] = "isNothingOrNullableNothing";
                break;
            case OptionNumberRegistry.RESERVED_4 /* 140 */:
                objArr[2] = "isAnyOrNullableAny";
                break;
            case 141:
                objArr[2] = "isNullableAny";
                break;
            case 142:
                objArr[2] = "isDefaultBound";
                break;
            case 143:
                objArr[2] = "isUnit";
                break;
            case 144:
                objArr[2] = "mayReturnNonUnitValue";
                break;
            case 145:
                objArr[2] = "isUnitOrNullableUnit";
                break;
            case 146:
                objArr[2] = "isBooleanOrSubtype";
                break;
            case 147:
                objArr[2] = "isMemberOfAny";
                break;
            case Opcodes.LCMP /* 148 */:
            case Opcodes.FCMPL /* 149 */:
                objArr[2] = "isEnum";
                break;
            case 150:
            case Opcodes.DCMPL /* 151 */:
                objArr[2] = "isComparable";
                break;
            case 152:
                objArr[2] = "isCollectionOrNullableCollection";
                break;
            case Opcodes.IFEQ /* 153 */:
                objArr[2] = "isListOrNullableList";
                break;
            case Opcodes.IFNE /* 154 */:
                objArr[2] = "isSetOrNullableSet";
                break;
            case 155:
                objArr[2] = "isMapOrNullableMap";
                break;
            case 156:
                objArr[2] = "isIterableOrNullableIterable";
                break;
            case 157:
                objArr[2] = "isThrowableOrNullableThrowable";
                break;
            case Opcodes.IFLE /* 158 */:
                objArr[2] = "isThrowable";
                break;
            case Opcodes.IF_ICMPEQ /* 159 */:
                objArr[2] = "isKClass";
                break;
            case 160:
                objArr[2] = "isNonPrimitiveArray";
                break;
            case 161:
                objArr[2] = "isCloneable";
                break;
            case 162:
                objArr[2] = "isDeprecated";
                break;
            case 163:
                objArr[2] = "isNotNullOrNullableFunctionSupertype";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i3) {
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 11:
            case 13:
            case 15:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
            case 45:
            case 46:
            case 48:
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            case 55:
            case 56:
            case 57:
            case 58:
            case 59:
            case 60:
            case 61:
            case 62:
            case 63:
            case 64:
            case 65:
            case 66:
            case 67:
            case 69:
            case 70:
            case 71:
            case 75:
            case 82:
            case 85:
            case 87:
            case 88:
                throw new IllegalStateException(str2);
            case 9:
            case 10:
            case 12:
            case 14:
            case 16:
            case 17:
            case 47:
            case 54:
            case 68:
            case 72:
            case 73:
            case 74:
            case BaseNCodec.MIME_CHUNK_SIZE /* 76 */:
            case 77:
            case 78:
            case Opcodes.IASTORE /* 79 */:
            case 80:
            case 81:
            case 83:
            case 84:
            case 86:
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    public static boolean b(InterfaceC1964e interfaceC1964e, kotlin.reflect.jvm.internal.impl.name.e eVar) {
        if (interfaceC1964e == null) {
            a(104);
            throw null;
        }
        if (eVar != null) {
            return interfaceC1964e.getName().equals(eVar.f()) && eVar.equals(Gc.e.g(interfaceC1964e));
        }
        a(GifError.ERR_NO_IMAG_DSCR);
        throw null;
    }

    public static PrimitiveType q(InterfaceC1966g interfaceC1966g) {
        if (interfaceC1966g == null) {
            a(78);
            throw null;
        }
        if (n.f35727b0.contains(interfaceC1966g.getName())) {
            return (PrimitiveType) n.f35730d0.get(Gc.e.g(interfaceC1966g));
        }
        return null;
    }

    public static PrimitiveType s(InterfaceC1964e interfaceC1964e) {
        if (n.f35725a0.contains(interfaceC1964e.getName())) {
            return (PrimitiveType) n.f35728c0.get(Gc.e.g(interfaceC1964e));
        }
        return null;
    }

    public static boolean w(AbstractC2037w abstractC2037w) {
        if (abstractC2037w != null) {
            return z(abstractC2037w, n.f35724a);
        }
        a(OptionNumberRegistry.RESERVED_4);
        throw null;
    }

    public static boolean x(AbstractC2037w abstractC2037w) {
        if (abstractC2037w != null) {
            return z(abstractC2037w, n.f35733g);
        }
        a(89);
        throw null;
    }

    public static boolean y(InterfaceC1969j interfaceC1969j) {
        if (interfaceC1969j != null) {
            return Gc.e.i(interfaceC1969j, c.class, false) != null;
        }
        a(9);
        throw null;
    }

    public static boolean z(AbstractC2037w abstractC2037w, kotlin.reflect.jvm.internal.impl.name.e eVar) {
        if (abstractC2037w == null) {
            a(98);
            throw null;
        }
        if (eVar != null) {
            return G(abstractC2037w.s(), eVar);
        }
        a(99);
        throw null;
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object, kotlin.Lazy] */
    public final void c(boolean z10) {
        h moduleName = f35689e;
        kotlin.jvm.internal.h.g(moduleName, "moduleName");
        k kVar = this.f35692d;
        z zVar = new z(moduleName, kVar, this, 48);
        this.f35690a = zVar;
        c.f35680a.getClass();
        zVar.f37319i = ((b) ((c) b.f35679b.getValue())).a(kVar, this.f35690a, l(), o(), d(), z10);
        z zVar2 = this.f35690a;
        zVar2.getClass();
        List descriptors = p.Q0(new z[]{zVar2});
        kotlin.jvm.internal.h.g(descriptors, "descriptors");
        EmptySet friends = EmptySet.INSTANCE;
        kotlin.jvm.internal.h.g(friends, "friends");
        zVar2.f37318h = new p082g1.c(descriptors, friends, EmptyList.INSTANCE, friends);
    }

    public p187oc.b d() {
        return a.f36401b;
    }

    public final A e() {
        A aL = j("Any").l();
        if (aL != null) {
            return aL;
        }
        a(51);
        throw null;
    }

    public final AbstractC2037w f(AbstractC2037w abstractC2037w) {
        kotlin.reflect.jvm.internal.impl.name.b bVarF;
        kotlin.reflect.jvm.internal.impl.name.b bVar;
        InterfaceC1964e interfaceC1964eD;
        A aL = null;
        if (abstractC2037w == null) {
            a(68);
            throw null;
        }
        if (x(abstractC2037w)) {
            if (abstractC2037w.p().size() != 1) {
                throw new IllegalStateException();
            }
            AbstractC2037w abstractC2037wB = ((N) abstractC2037w.p().get(0)).b();
            if (abstractC2037wB != null) {
                return abstractC2037wB;
            }
            a(69);
            throw null;
        }
        W wG = U.g(abstractC2037w, false);
        AbstractC2037w abstractC2037w2 = (AbstractC2037w) ((h) this.f35691b.invoke()).f35688b.get(wG);
        if (abstractC2037w2 != null) {
            return abstractC2037w2;
        }
        int i3 = Gc.e.f2328a;
        InterfaceC1966g interfaceC1966gA = wG.s().a();
        InterfaceC1982x interfaceC1982xE = interfaceC1966gA == null ? null : Gc.e.e(interfaceC1966gA);
        if (interfaceC1982xE != null) {
            InterfaceC1966g interfaceC1966gA2 = wG.s().a();
            if (interfaceC1966gA2 != null) {
                Set set = q.f35764a;
                h name = interfaceC1966gA2.getName();
                kotlin.jvm.internal.h.g(name, "name");
                if (q.f35767e.contains(name) && (bVarF = kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.c.f(interfaceC1966gA2)) != null && (bVar = (kotlin.reflect.jvm.internal.impl.name.b) q.c.get(bVarF)) != null && (interfaceC1964eD = AbstractC1976q.d(interfaceC1982xE, bVar)) != null) {
                    aL = interfaceC1964eD.l();
                }
            }
            if (aL != null) {
                return aL;
            }
        }
        throw new IllegalStateException("not array: " + abstractC2037w);
    }

    public final A g(Variance variance, AbstractC2037w abstractC2037w, g gVar) {
        if (variance == null) {
            a(79);
            throw null;
        }
        if (abstractC2037w != null) {
            return AbstractC2018c.s(AbstractC2018c.B(gVar), j("Array"), Collections.singletonList(new F(abstractC2037w, variance)));
        }
        a(80);
        throw null;
    }

    public final A h(Variance variance, W w) {
        if (variance == null) {
            a(83);
            throw null;
        }
        if (w != null) {
            return g(variance, w, f.f36174a);
        }
        a(84);
        throw null;
    }

    public final InterfaceC1964e i(kotlin.reflect.jvm.internal.impl.name.c cVar) {
        if (cVar == null) {
            a(12);
            throw null;
        }
        InterfaceC1964e interfaceC1964eJ = AbstractC1976q.j(k(), cVar, NoLookupLocation.FROM_BUILTINS);
        if (interfaceC1964eJ != null) {
            return interfaceC1964eJ;
        }
        a(13);
        throw null;
    }

    public final InterfaceC1964e j(String str) {
        if (str != null) {
            return (InterfaceC1964e) this.c.invoke(h.e(str));
        }
        a(14);
        throw null;
    }

    public final z k() {
        this.f35690a.getClass();
        z zVar = this.f35690a;
        if (zVar != null) {
            return zVar;
        }
        a(7);
        throw null;
    }

    public Iterable l() {
        List listSingletonList = Collections.singletonList(new p165mc.a(this.f35692d, k()));
        if (listSingletonList != null) {
            return listSingletonList;
        }
        a(5);
        throw null;
    }

    public final A m() {
        A aL = j("Nothing").l();
        if (aL != null) {
            return aL;
        }
        a(49);
        throw null;
    }

    public final A n() {
        A aC = e().y(true);
        if (aC != null) {
            return aC;
        }
        a(52);
        throw null;
    }

    public d o() {
        return a.f36402d;
    }

    public final A p(PrimitiveType primitiveType) {
        if (primitiveType == null) {
            a(74);
            throw null;
        }
        A a2 = (A) ((h) this.f35691b.invoke()).f35687a.get(primitiveType);
        if (a2 != null) {
            return a2;
        }
        a(75);
        throw null;
    }

    public final A r(PrimitiveType primitiveType) {
        if (primitiveType == null) {
            a(54);
            throw null;
        }
        A aL = j(primitiveType.getTypeName().b()).l();
        if (aL != null) {
            return aL;
        }
        a(55);
        throw null;
    }

    public final A t() {
        A aL = j("String").l();
        if (aL != null) {
            return aL;
        }
        a(66);
        throw null;
    }

    public final InterfaceC1964e u(int i3) {
        InterfaceC1964e interfaceC1964eI = i(o.f35753f.c(h.e(j.c.f35956b + i3)));
        if (interfaceC1964eI != null) {
            return interfaceC1964eI;
        }
        a(18);
        throw null;
    }

    public final A v() {
        A aL = j("Unit").l();
        if (aL != null) {
            return aL;
        }
        a(65);
        throw null;
    }
}
