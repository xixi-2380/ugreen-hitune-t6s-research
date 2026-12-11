package kotlin.reflect.jvm.internal.impl.resolve.constants;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1982x;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class h {
    public static b a(List list, InterfaceC1982x interfaceC1982x, PrimitiveType primitiveType) {
        List listE1 = kotlin.collections.s.e1(list);
        ArrayList arrayList = new ArrayList();
        Iterator it = listE1.iterator();
        while (it.hasNext()) {
            g gVarB = b(it.next(), null);
            if (gVarB != null) {
                arrayList.add(gVarB);
            }
        }
        return interfaceC1982x != null ? new z(arrayList, interfaceC1982x.f().p(primitiveType)) : new b(new Gc.o(primitiveType, 10), arrayList);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v18, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r0v19, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v20, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v21, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v23, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r0v24, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v26, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v27, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v29, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r0v30, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v31, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v32, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v34, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r0v35, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v36, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v37, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v39, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r0v40, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v42, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v43, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v46, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r0v47, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v48, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v49, types: [java.util.ArrayList] */
    public static g b(Object obj, p201pc.z zVar) {
        ?? H2;
        ?? H10;
        ?? H11;
        ?? H12;
        ?? H13;
        ?? H14;
        if (obj instanceof Byte) {
            return new d(((Number) obj).byteValue());
        }
        if (obj instanceof Short) {
            return new x(((Number) obj).shortValue());
        }
        if (obj instanceof Integer) {
            return new k(((Number) obj).intValue());
        }
        if (obj instanceof Long) {
            return new v(((Number) obj).longValue());
        }
        if (obj instanceof Character) {
            return new e((Character) obj);
        }
        if (obj instanceof Float) {
            return new c(((Number) obj).floatValue());
        }
        if (obj instanceof Double) {
            return new c(((Number) obj).doubleValue());
        }
        if (obj instanceof Boolean) {
            return new c((Boolean) obj);
        }
        if (obj instanceof String) {
            return new y((String) obj);
        }
        if (obj instanceof byte[]) {
            return a(kotlin.collections.p.O0((byte[]) obj), zVar, PrimitiveType.BYTE);
        }
        int i3 = 0;
        if (obj instanceof short[]) {
            short[] sArr = (short[]) obj;
            int length = sArr.length;
            if (length == 0) {
                H14 = EmptyList.INSTANCE;
            } else if (length != 1) {
                H14 = new ArrayList(sArr.length);
                int length2 = sArr.length;
                while (i3 < length2) {
                    H14.add(Short.valueOf(sArr[i3]));
                    i3++;
                }
            } else {
                H14 = kotlin.reflect.full.a.H(Short.valueOf(sArr[0]));
            }
            return a(H14, zVar, PrimitiveType.SHORT);
        }
        if (obj instanceof int[]) {
            return a(kotlin.collections.p.P0((int[]) obj), zVar, PrimitiveType.INT);
        }
        if (obj instanceof long[]) {
            long[] jArr = (long[]) obj;
            int length3 = jArr.length;
            if (length3 == 0) {
                H13 = EmptyList.INSTANCE;
            } else if (length3 != 1) {
                H13 = new ArrayList(jArr.length);
                int length4 = jArr.length;
                while (i3 < length4) {
                    H13.add(Long.valueOf(jArr[i3]));
                    i3++;
                }
            } else {
                H13 = kotlin.reflect.full.a.H(Long.valueOf(jArr[0]));
            }
            return a(H13, zVar, PrimitiveType.LONG);
        }
        if (obj instanceof char[]) {
            char[] cArr = (char[]) obj;
            int length5 = cArr.length;
            if (length5 == 0) {
                H12 = EmptyList.INSTANCE;
            } else if (length5 != 1) {
                H12 = new ArrayList(cArr.length);
                int length6 = cArr.length;
                while (i3 < length6) {
                    H12.add(Character.valueOf(cArr[i3]));
                    i3++;
                }
            } else {
                H12 = kotlin.reflect.full.a.H(Character.valueOf(cArr[0]));
            }
            return a(H12, zVar, PrimitiveType.CHAR);
        }
        if (obj instanceof float[]) {
            float[] fArr = (float[]) obj;
            int length7 = fArr.length;
            if (length7 == 0) {
                H11 = EmptyList.INSTANCE;
            } else if (length7 != 1) {
                H11 = new ArrayList(fArr.length);
                int length8 = fArr.length;
                while (i3 < length8) {
                    H11.add(Float.valueOf(fArr[i3]));
                    i3++;
                }
            } else {
                H11 = kotlin.reflect.full.a.H(Float.valueOf(fArr[0]));
            }
            return a(H11, zVar, PrimitiveType.FLOAT);
        }
        if (obj instanceof double[]) {
            double[] dArr = (double[]) obj;
            int length9 = dArr.length;
            if (length9 == 0) {
                H10 = EmptyList.INSTANCE;
            } else if (length9 != 1) {
                H10 = new ArrayList(dArr.length);
                int length10 = dArr.length;
                while (i3 < length10) {
                    H10.add(Double.valueOf(dArr[i3]));
                    i3++;
                }
            } else {
                H10 = kotlin.reflect.full.a.H(Double.valueOf(dArr[0]));
            }
            return a(H10, zVar, PrimitiveType.DOUBLE);
        }
        if (!(obj instanceof boolean[])) {
            if (obj == null) {
                return new w(null);
            }
            return null;
        }
        boolean[] zArr = (boolean[]) obj;
        int length11 = zArr.length;
        if (length11 == 0) {
            H2 = EmptyList.INSTANCE;
        } else if (length11 != 1) {
            H2 = new ArrayList(zArr.length);
            int length12 = zArr.length;
            while (i3 < length12) {
                H2.add(Boolean.valueOf(zArr[i3]));
                i3++;
            }
        } else {
            H2 = kotlin.reflect.full.a.H(Boolean.valueOf(zArr[0]));
        }
        return a(H2, zVar, PrimitiveType.BOOLEAN);
    }
}
