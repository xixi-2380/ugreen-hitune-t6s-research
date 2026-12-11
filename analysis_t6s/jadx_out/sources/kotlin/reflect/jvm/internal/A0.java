package kotlin.reflect.jvm.internal;

import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.yalantis.ucrop.view.CropImageView;
import java.lang.annotation.Annotation;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReference;
import kotlin.jvm.internal.PropertyReference;
import kotlin.reflect.InterfaceC1943c;
import kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1961b;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1962c;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1966g;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1982x;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Function;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Property;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$TypeParameter;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;
import kotlin.reflect.jvm.internal.impl.resolve.constants.C2009a;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2037w;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class A0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final kotlin.reflect.jvm.internal.impl.name.c f33920a = new kotlin.reflect.jvm.internal.impl.name.c("kotlin.jvm.JvmStatic");

    public static final r a(Object obj) {
        r rVar = obj instanceof r ? (r) obj : null;
        if (rVar != null) {
            return rVar;
        }
        F fB = b(obj);
        return fB != null ? fB : c(obj);
    }

    public static final F b(Object obj) {
        F f10 = obj instanceof F ? (F) obj : null;
        if (f10 != null) {
            return f10;
        }
        FunctionReference functionReference = obj instanceof FunctionReference ? (FunctionReference) obj : null;
        InterfaceC1943c interfaceC1943cCompute = functionReference != null ? functionReference.compute() : null;
        if (interfaceC1943cCompute instanceof F) {
            return (F) interfaceC1943cCompute;
        }
        return null;
    }

    public static final k0 c(Object obj) {
        k0 k0Var = obj instanceof k0 ? (k0) obj : null;
        if (k0Var != null) {
            return k0Var;
        }
        PropertyReference propertyReference = obj instanceof PropertyReference ? (PropertyReference) obj : null;
        InterfaceC1943c interfaceC1943cCompute = propertyReference != null ? propertyReference.compute() : null;
        if (interfaceC1943cCompute instanceof k0) {
            return (k0) interfaceC1943cCompute;
        }
        return null;
    }

    public static final ArrayList d(p177nc.a aVar) throws IllegalAccessException, InvocationTargetException {
        List listH;
        kotlin.jvm.internal.h.g(aVar, "<this>");
        p177nc.g annotations = aVar.getAnnotations();
        ArrayList<Annotation> arrayList = new ArrayList();
        Iterator it = annotations.iterator();
        while (true) {
            Annotation annotationJ = null;
            if (!it.hasNext()) {
                break;
            }
            p177nc.b bVar = (p177nc.b) it.next();
            kotlin.reflect.jvm.internal.impl.descriptors.M mB = bVar.b();
            if (mB instanceof p224rc.a) {
                annotationJ = ((p224rc.a) mB).f37532a;
            } else if (mB instanceof p224rc.f) {
                kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.n nVar = ((p224rc.f) mB).f37539a;
                kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.e eVar = nVar instanceof kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.e ? (kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.e) nVar : null;
                if (eVar != null) {
                    annotationJ = eVar.f34104a;
                }
            } else {
                annotationJ = j(bVar);
            }
            if (annotationJ != null) {
                arrayList.add(annotationJ);
            }
        }
        if (!arrayList.isEmpty()) {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                if (ve.a.C(ve.a.A((Annotation) it2.next())).getSimpleName().equals("Container")) {
                    ArrayList arrayList2 = new ArrayList();
                    for (Annotation annotation : arrayList) {
                        Class clsC = ve.a.C(ve.a.A(annotation));
                        if (!clsC.getSimpleName().equals("Container") || clsC.getAnnotation(kotlin.jvm.internal.m.class) == null) {
                            listH = kotlin.reflect.full.a.H(annotation);
                        } else {
                            Object objInvoke = clsC.getDeclaredMethod(TmpConstant.PROPERTY_VALUE, null).invoke(annotation, null);
                            kotlin.jvm.internal.h.e(objInvoke, "null cannot be cast to non-null type kotlin.Array<out kotlin.Annotation>");
                            listH = kotlin.collections.p.a0((Annotation[]) objInvoke);
                        }
                        kotlin.collections.y.l0(listH, arrayList2);
                    }
                    return arrayList2;
                }
            }
        }
        return arrayList;
    }

    public static final Object e(Type type) {
        if (!(type instanceof Class)) {
            return null;
        }
        Class cls = (Class) type;
        if (!cls.isPrimitive()) {
            return null;
        }
        if (cls.equals(Boolean.TYPE)) {
            return Boolean.FALSE;
        }
        if (cls.equals(Character.TYPE)) {
            return (char) 0;
        }
        if (cls.equals(Byte.TYPE)) {
            return (byte) 0;
        }
        if (cls.equals(Short.TYPE)) {
            return (short) 0;
        }
        if (cls.equals(Integer.TYPE)) {
            return 0;
        }
        if (cls.equals(Float.TYPE)) {
            return Float.valueOf(CropImageView.DEFAULT_ASPECT_RATIO);
        }
        if (cls.equals(Long.TYPE)) {
            return 0L;
        }
        if (cls.equals(Double.TYPE)) {
            return Double.valueOf(0.0d);
        }
        if (cls.equals(Void.TYPE)) {
            throw new IllegalStateException("Parameter with void type is illegal");
        }
        throw new UnsupportedOperationException(androidx.media3.common.d.j("Unknown primitive: ", type));
    }

    public static final InterfaceC1961b f(Class moduleAnchor, GeneratedMessageLite.ExtendableMessage proto, Dc.f nameResolver, G1.d dVar, Dc.a metadataVersion, Function2 createDescriptor) {
        List<ProtoBuf$TypeParameter> typeParameterList;
        kotlin.jvm.internal.h.g(moduleAnchor, "moduleAnchor");
        kotlin.jvm.internal.h.g(proto, "proto");
        kotlin.jvm.internal.h.g(nameResolver, "nameResolver");
        kotlin.jvm.internal.h.g(metadataVersion, "metadataVersion");
        kotlin.jvm.internal.h.g(createDescriptor, "createDescriptor");
        p224rc.e eVarA = s0.a(moduleAnchor);
        if (proto instanceof ProtoBuf$Function) {
            typeParameterList = ((ProtoBuf$Function) proto).getTypeParameterList();
        } else {
            if (!(proto instanceof ProtoBuf$Property)) {
                throw new IllegalStateException(("Unsupported message: " + proto).toString());
            }
            typeParameterList = ((ProtoBuf$Property) proto).getTypeParameterList();
        }
        List<ProtoBuf$TypeParameter> list = typeParameterList;
        kotlin.reflect.jvm.internal.impl.serialization.deserialization.l lVar = eVarA.f37537a;
        InterfaceC1982x interfaceC1982x = lVar.f34750b;
        Dc.k kVar = Dc.k.f1097b;
        kotlin.jvm.internal.h.d(list);
        return (InterfaceC1961b) createDescriptor.invoke(new kotlin.reflect.jvm.internal.impl.serialization.deserialization.v(new com.ugreen.iot.ui.dialog.w(lVar, nameResolver, interfaceC1982x, dVar, kVar, metadataVersion, null, null, list)), proto);
    }

    public static final p201pc.u g(InterfaceC1962c interfaceC1962c) {
        kotlin.jvm.internal.h.g(interfaceC1962c, "<this>");
        if (interfaceC1962c.R() == null) {
            return null;
        }
        InterfaceC1969j interfaceC1969jG = interfaceC1962c.g();
        kotlin.jvm.internal.h.e(interfaceC1969jG, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
        return ((InterfaceC1964e) interfaceC1969jG).S0();
    }

    public static final boolean h(o0 o0Var) {
        AbstractC2037w abstractC2037w = o0Var.f34930a;
        return abstractC2037w != null && Gc.g.h(abstractC2037w);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final Class i(ClassLoader classLoader, kotlin.reflect.jvm.internal.impl.name.b bVar, int i3) {
        String str = kotlin.reflect.jvm.internal.impl.builtins.jvm.d.f33999a;
        kotlin.reflect.jvm.internal.impl.name.e eVarI = bVar.a().i();
        kotlin.jvm.internal.h.f(eVarI, "toUnsafe(...)");
        kotlin.reflect.jvm.internal.impl.name.b bVarF = kotlin.reflect.jvm.internal.impl.builtins.jvm.d.f(eVarI);
        if (bVarF != null) {
            bVar = bVarF;
        }
        String strB = bVar.f34441a.b();
        String strB2 = bVar.f34442b.b();
        if (strB.equals("kotlin")) {
            switch (strB2.hashCode()) {
                case -901856463:
                    if (strB2.equals("BooleanArray")) {
                        return boolean[].class;
                    }
                    break;
                case -763279523:
                    if (strB2.equals("ShortArray")) {
                        return short[].class;
                    }
                    break;
                case -755911549:
                    if (strB2.equals("CharArray")) {
                        return char[].class;
                    }
                    break;
                case -74930671:
                    if (strB2.equals("ByteArray")) {
                        return byte[].class;
                    }
                    break;
                case 22374632:
                    if (strB2.equals("DoubleArray")) {
                        return double[].class;
                    }
                    break;
                case 63537721:
                    if (strB2.equals("Array")) {
                        return Object[].class;
                    }
                    break;
                case 601811914:
                    if (strB2.equals("IntArray")) {
                        return int[].class;
                    }
                    break;
                case 948852093:
                    if (strB2.equals("FloatArray")) {
                        return float[].class;
                    }
                    break;
                case 2104330525:
                    if (strB2.equals("LongArray")) {
                        return long[].class;
                    }
                    break;
            }
        }
        StringBuilder sb2 = new StringBuilder();
        if (i3 > 0) {
            for (int i10 = 0; i10 < i3; i10++) {
                sb2.append("[");
            }
            sb2.append("L");
        }
        if (strB.length() > 0) {
            sb2.append(strB.concat("."));
        }
        sb2.append(kotlin.text.x.r0('.', strB2, '$'));
        if (i3 > 0) {
            sb2.append(";");
        }
        String string = sb2.toString();
        kotlin.jvm.internal.h.f(string, "toString(...)");
        return J.c.f0(classLoader, string);
    }

    public static final Annotation j(p177nc.b bVar) {
        InterfaceC1964e interfaceC1964eD = kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.c.d(bVar);
        Class clsK = interfaceC1964eD != null ? k(interfaceC1964eD) : null;
        if (clsK == null) {
            clsK = null;
        }
        if (clsK == null) {
            return null;
        }
        Set<Map.Entry> setEntrySet = bVar.a().entrySet();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : setEntrySet) {
            kotlin.reflect.jvm.internal.impl.name.h hVar = (kotlin.reflect.jvm.internal.impl.name.h) entry.getKey();
            kotlin.reflect.jvm.internal.impl.resolve.constants.g gVar = (kotlin.reflect.jvm.internal.impl.resolve.constants.g) entry.getValue();
            ClassLoader classLoader = clsK.getClassLoader();
            kotlin.jvm.internal.h.f(classLoader, "getClassLoader(...)");
            Object objL = l(gVar, classLoader);
            Pair pair = objL != null ? new Pair(hVar.b(), objL) : null;
            if (pair != null) {
                arrayList.add(pair);
            }
        }
        Map mapS = kotlin.collections.E.S(arrayList);
        Set setKeySet = mapS.keySet();
        ArrayList arrayList2 = new ArrayList(kotlin.collections.u.h0(setKeySet));
        Iterator it = setKeySet.iterator();
        while (it.hasNext()) {
            arrayList2.add(clsK.getDeclaredMethod((String) it.next(), null));
        }
        return (Annotation) p000a.a.y(clsK, mapS, arrayList2);
    }

    public static final Class k(InterfaceC1964e interfaceC1964e) {
        kotlin.jvm.internal.h.g(interfaceC1964e, "<this>");
        kotlin.reflect.jvm.internal.impl.descriptors.M mB = interfaceC1964e.b();
        kotlin.jvm.internal.h.f(mB, "getSource(...)");
        if (mB instanceof kotlin.reflect.jvm.internal.impl.load.kotlin.t) {
            return ((kotlin.reflect.jvm.internal.impl.load.kotlin.t) mB).f34363a.f37533a;
        }
        if (mB instanceof p224rc.f) {
            kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.n nVar = ((p224rc.f) mB).f37539a;
            kotlin.jvm.internal.h.e(nVar, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.runtime.structure.ReflectJavaClass");
            return ((kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.j) nVar).f34110a;
        }
        kotlin.reflect.jvm.internal.impl.name.b bVarF = kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.c.f(interfaceC1964e);
        if (bVarF == null) {
            return null;
        }
        return i(kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.d.d(interfaceC1964e.getClass()), bVarF, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object l(kotlin.reflect.jvm.internal.impl.resolve.constants.g gVar, ClassLoader classLoader) {
        AbstractC2037w abstractC2037w;
        Class clsI;
        if (gVar instanceof C2009a) {
            return j((p177nc.b) ((C2009a) gVar).f34629a);
        }
        int i3 = 0;
        if (gVar instanceof kotlin.reflect.jvm.internal.impl.resolve.constants.b) {
            kotlin.reflect.jvm.internal.impl.resolve.constants.b bVar = (kotlin.reflect.jvm.internal.impl.resolve.constants.b) gVar;
            kotlin.reflect.jvm.internal.impl.resolve.constants.z zVar = bVar instanceof kotlin.reflect.jvm.internal.impl.resolve.constants.z ? (kotlin.reflect.jvm.internal.impl.resolve.constants.z) bVar : null;
            if (zVar != null && (abstractC2037w = zVar.c) != null) {
                Object obj = bVar.f34629a;
                Iterable iterable = (Iterable) obj;
                ArrayList arrayList = new ArrayList(kotlin.collections.u.h0(iterable));
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    arrayList.add(l((kotlin.reflect.jvm.internal.impl.resolve.constants.g) it.next(), classLoader));
                }
                kotlin.reflect.jvm.internal.impl.name.h hVar = p152lc.i.f35689e;
                InterfaceC1966g interfaceC1966gA = abstractC2037w.s().a();
                PrimitiveType primitiveTypeQ = interfaceC1966gA == null ? null : p152lc.i.q(interfaceC1966gA);
                switch (primitiveTypeQ == null ? -1 : z0.f34973a[primitiveTypeQ.ordinal()]) {
                    case -1:
                        if (!p152lc.i.x(abstractC2037w)) {
                            throw new IllegalStateException(("Not an array type: " + abstractC2037w).toString());
                        }
                        AbstractC2037w abstractC2037wB = ((kotlin.reflect.jvm.internal.impl.types.N) kotlin.collections.s.T0(abstractC2037w.p())).b();
                        kotlin.jvm.internal.h.f(abstractC2037wB, "getType(...)");
                        InterfaceC1966g interfaceC1966gA2 = abstractC2037wB.s().a();
                        InterfaceC1964e interfaceC1964e = interfaceC1966gA2 instanceof InterfaceC1964e ? (InterfaceC1964e) interfaceC1966gA2 : null;
                        if (interfaceC1964e == null) {
                            throw new IllegalStateException(("Not a class type: " + abstractC2037wB).toString());
                        }
                        if (p152lc.i.F(abstractC2037wB)) {
                            int size = ((List) obj).size();
                            String[] strArr = new String[size];
                            while (i3 < size) {
                                Object obj2 = arrayList.get(i3);
                                kotlin.jvm.internal.h.e(obj2, "null cannot be cast to non-null type kotlin.String");
                                strArr[i3] = obj2;
                                i3++;
                            }
                            return strArr;
                        }
                        if (p152lc.i.b(interfaceC1964e, p152lc.n.f35715Q)) {
                            int size2 = ((List) obj).size();
                            Class[] clsArr = new Class[size2];
                            while (i3 < size2) {
                                Object obj3 = arrayList.get(i3);
                                kotlin.jvm.internal.h.e(obj3, "null cannot be cast to non-null type java.lang.Class<*>");
                                clsArr[i3] = obj3;
                                i3++;
                            }
                            return clsArr;
                        }
                        kotlin.reflect.jvm.internal.impl.name.b bVarF = kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.c.f(interfaceC1964e);
                        if (bVarF != null && (clsI = i(classLoader, bVarF, 0)) != null) {
                            Object objNewInstance = Array.newInstance((Class<?>) clsI, ((List) obj).size());
                            kotlin.jvm.internal.h.e(objNewInstance, "null cannot be cast to non-null type kotlin.Array<in kotlin.Any?>");
                            Object[] objArr = (Object[]) objNewInstance;
                            int size3 = arrayList.size();
                            while (i3 < size3) {
                                objArr[i3] = arrayList.get(i3);
                                i3++;
                            }
                            return objArr;
                        }
                        break;
                    case 0:
                    default:
                        throw new NoWhenBranchMatchedException();
                    case 1:
                        int size4 = ((List) obj).size();
                        boolean[] zArr = new boolean[size4];
                        while (i3 < size4) {
                            Object obj4 = arrayList.get(i3);
                            kotlin.jvm.internal.h.e(obj4, "null cannot be cast to non-null type kotlin.Boolean");
                            zArr[i3] = ((Boolean) obj4).booleanValue();
                            i3++;
                        }
                        return zArr;
                    case 2:
                        int size5 = ((List) obj).size();
                        char[] cArr = new char[size5];
                        while (i3 < size5) {
                            Object obj5 = arrayList.get(i3);
                            kotlin.jvm.internal.h.e(obj5, "null cannot be cast to non-null type kotlin.Char");
                            cArr[i3] = ((Character) obj5).charValue();
                            i3++;
                        }
                        return cArr;
                    case 3:
                        int size6 = ((List) obj).size();
                        byte[] bArr = new byte[size6];
                        while (i3 < size6) {
                            Object obj6 = arrayList.get(i3);
                            kotlin.jvm.internal.h.e(obj6, "null cannot be cast to non-null type kotlin.Byte");
                            bArr[i3] = ((Byte) obj6).byteValue();
                            i3++;
                        }
                        return bArr;
                    case 4:
                        int size7 = ((List) obj).size();
                        short[] sArr = new short[size7];
                        while (i3 < size7) {
                            Object obj7 = arrayList.get(i3);
                            kotlin.jvm.internal.h.e(obj7, "null cannot be cast to non-null type kotlin.Short");
                            sArr[i3] = ((Short) obj7).shortValue();
                            i3++;
                        }
                        return sArr;
                    case 5:
                        int size8 = ((List) obj).size();
                        int[] iArr = new int[size8];
                        while (i3 < size8) {
                            Object obj8 = arrayList.get(i3);
                            kotlin.jvm.internal.h.e(obj8, "null cannot be cast to non-null type kotlin.Int");
                            iArr[i3] = ((Integer) obj8).intValue();
                            i3++;
                        }
                        return iArr;
                    case 6:
                        int size9 = ((List) obj).size();
                        float[] fArr = new float[size9];
                        while (i3 < size9) {
                            Object obj9 = arrayList.get(i3);
                            kotlin.jvm.internal.h.e(obj9, "null cannot be cast to non-null type kotlin.Float");
                            fArr[i3] = ((Float) obj9).floatValue();
                            i3++;
                        }
                        return fArr;
                    case 7:
                        int size10 = ((List) obj).size();
                        long[] jArr = new long[size10];
                        while (i3 < size10) {
                            Object obj10 = arrayList.get(i3);
                            kotlin.jvm.internal.h.e(obj10, "null cannot be cast to non-null type kotlin.Long");
                            jArr[i3] = ((Long) obj10).longValue();
                            i3++;
                        }
                        return jArr;
                    case 8:
                        int size11 = ((List) obj).size();
                        double[] dArr = new double[size11];
                        while (i3 < size11) {
                            Object obj11 = arrayList.get(i3);
                            kotlin.jvm.internal.h.e(obj11, "null cannot be cast to non-null type kotlin.Double");
                            dArr[i3] = ((Double) obj11).doubleValue();
                            i3++;
                        }
                        return dArr;
                }
            }
        } else if (gVar instanceof kotlin.reflect.jvm.internal.impl.resolve.constants.i) {
            Pair pair = (Pair) ((kotlin.reflect.jvm.internal.impl.resolve.constants.i) gVar).f34629a;
            kotlin.reflect.jvm.internal.impl.name.b bVar2 = (kotlin.reflect.jvm.internal.impl.name.b) pair.component1();
            kotlin.reflect.jvm.internal.impl.name.h hVar2 = (kotlin.reflect.jvm.internal.impl.name.h) pair.component2();
            Class clsI2 = i(classLoader, bVar2, 0);
            if (clsI2 != null) {
                return Enum.valueOf(clsI2, hVar2.b());
            }
        } else {
            if (!(gVar instanceof kotlin.reflect.jvm.internal.impl.resolve.constants.u)) {
                if ((gVar instanceof kotlin.reflect.jvm.internal.impl.resolve.constants.j) || (gVar instanceof kotlin.reflect.jvm.internal.impl.resolve.constants.w)) {
                    return null;
                }
                return gVar.b();
            }
            kotlin.reflect.jvm.internal.impl.resolve.constants.t tVar = (kotlin.reflect.jvm.internal.impl.resolve.constants.t) ((kotlin.reflect.jvm.internal.impl.resolve.constants.u) gVar).f34629a;
            if (tVar instanceof kotlin.reflect.jvm.internal.impl.resolve.constants.s) {
                kotlin.reflect.jvm.internal.impl.resolve.constants.f fVar = ((kotlin.reflect.jvm.internal.impl.resolve.constants.s) tVar).f34637a;
                return i(classLoader, fVar.f34627a, fVar.f34628b);
            }
            if (!(tVar instanceof kotlin.reflect.jvm.internal.impl.resolve.constants.r)) {
                throw new NoWhenBranchMatchedException();
            }
            InterfaceC1966g interfaceC1966gA3 = ((kotlin.reflect.jvm.internal.impl.resolve.constants.r) tVar).f34636a.s().a();
            InterfaceC1964e interfaceC1964e2 = interfaceC1966gA3 instanceof InterfaceC1964e ? (InterfaceC1964e) interfaceC1966gA3 : null;
            if (interfaceC1964e2 != null) {
                return k(interfaceC1964e2);
            }
        }
        return null;
    }
}
