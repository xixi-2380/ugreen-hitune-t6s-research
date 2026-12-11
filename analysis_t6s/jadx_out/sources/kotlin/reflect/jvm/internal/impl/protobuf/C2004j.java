package kotlin.reflect.jvm.internal.impl.protobuf;

import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.protobuf.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class C2004j {
    public static final C2004j c = new C2004j(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final E f34529a = new E(16);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f34530b;

    public C2004j() {
    }

    public static int c(WireFormat$FieldType wireFormat$FieldType, Object obj) {
        int iE;
        int size;
        switch (AbstractC2003i.f34528b[wireFormat$FieldType.ordinal()]) {
            case 1:
                ((Double) obj).getClass();
                return 8;
            case 2:
                ((Float) obj).getClass();
                return 4;
            case 3:
                return C2000f.f(((Long) obj).longValue());
            case 4:
                return C2000f.f(((Long) obj).longValue());
            case 5:
                return C2000f.c(((Integer) obj).intValue());
            case 6:
                ((Long) obj).getClass();
                return 8;
            case 7:
                ((Integer) obj).getClass();
                return 4;
            case 8:
                ((Boolean) obj).getClass();
                return 1;
            case 9:
                try {
                    byte[] bytes = ((String) obj).getBytes("UTF-8");
                    return C2000f.e(bytes.length) + bytes.length;
                } catch (UnsupportedEncodingException e10) {
                    throw new RuntimeException("UTF-8 not supported.", e10);
                }
            case 10:
                if (!(obj instanceof AbstractC1998d)) {
                    byte[] bArr = (byte[]) obj;
                    return C2000f.e(bArr.length) + bArr.length;
                }
                AbstractC1998d abstractC1998d = (AbstractC1998d) obj;
                iE = C2000f.e(abstractC1998d.size());
                size = abstractC1998d.size();
                break;
                break;
            case 11:
                return C2000f.e(((Integer) obj).intValue());
            case 12:
                ((Integer) obj).getClass();
                return 4;
            case 13:
                ((Long) obj).getClass();
                return 8;
            case 14:
                int iIntValue = ((Integer) obj).intValue();
                return C2000f.e((iIntValue >> 31) ^ (iIntValue << 1));
            case 15:
                long jLongValue = ((Long) obj).longValue();
                return C2000f.f((jLongValue >> 63) ^ (jLongValue << 1));
            case 16:
                return ((y) obj).getSerializedSize();
            case 17:
                iE = ((y) obj).getSerializedSize();
                size = C2000f.e(iE);
                break;
            case 18:
                return obj instanceof q ? C2000f.c(((q) obj).getNumber()) : C2000f.c(((Integer) obj).intValue());
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
        return size + iE;
    }

    public static int d(o oVar, Object obj) {
        int iG;
        int iC;
        WireFormat$FieldType wireFormat$FieldType = oVar.c;
        int i3 = oVar.f34537b;
        if (oVar.f34538d) {
            int iC2 = 0;
            if (!oVar.f34539e) {
                for (Object obj2 : (List) obj) {
                    int iG2 = C2000f.g(i3);
                    if (wireFormat$FieldType == WireFormat$FieldType.GROUP) {
                        iG2 *= 2;
                    }
                    iC2 += c(wireFormat$FieldType, obj2) + iG2;
                }
                return iC2;
            }
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                iC2 += c(wireFormat$FieldType, it.next());
            }
            iG = C2000f.g(i3) + iC2;
            iC = C2000f.e(iC2);
        } else {
            iG = C2000f.g(i3);
            if (wireFormat$FieldType == WireFormat$FieldType.GROUP) {
                iG *= 2;
            }
            iC = c(wireFormat$FieldType, obj);
        }
        return iC + iG;
    }

    public static boolean e(Map.Entry entry) {
        o oVar = (o) entry.getKey();
        if (oVar.c.getJavaType() != WireFormat$JavaType.MESSAGE) {
            return true;
        }
        if (!oVar.f34538d) {
            Object value = entry.getValue();
            if (value instanceof y) {
                return ((y) value).isInitialized();
            }
            throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
        }
        Iterator it = ((List) entry.getValue()).iterator();
        while (it.hasNext()) {
            if (!((y) it.next()).isInitialized()) {
                return false;
            }
        }
        return true;
    }

    public static Object h(C1999e c1999e, WireFormat$FieldType wireFormat$FieldType) {
        switch (AbstractC2003i.f34528b[wireFormat$FieldType.ordinal()]) {
            case 1:
                return Double.valueOf(Double.longBitsToDouble(c1999e.i()));
            case 2:
                return Float.valueOf(Float.intBitsToFloat(c1999e.h()));
            case 3:
                return Long.valueOf(c1999e.k());
            case 4:
                return Long.valueOf(c1999e.k());
            case 5:
                return Integer.valueOf(c1999e.j());
            case 6:
                return Long.valueOf(c1999e.i());
            case 7:
                return Integer.valueOf(c1999e.h());
            case 8:
                return Boolean.valueOf(c1999e.k() != 0);
            case 9:
                int iJ = c1999e.j();
                int i3 = c1999e.f34513b;
                int i10 = c1999e.f34514d;
                if (iJ > i3 - i10 || iJ <= 0) {
                    return iJ == 0 ? "" : new String(c1999e.g(iJ), "UTF-8");
                }
                String str = new String(c1999e.f34512a, i10, iJ, "UTF-8");
                c1999e.f34514d += iJ;
                return str;
            case 10:
                return c1999e.d();
            case 11:
                return Integer.valueOf(c1999e.j());
            case 12:
                return Integer.valueOf(c1999e.h());
            case 13:
                return Long.valueOf(c1999e.i());
            case 14:
                int iJ2 = c1999e.j();
                return Integer.valueOf((-(iJ2 & 1)) ^ (iJ2 >>> 1));
            case 15:
                long jK = c1999e.k();
                return Long.valueOf((-(jK & 1)) ^ (jK >>> 1));
            case 16:
                throw new IllegalArgumentException("readPrimitiveField() cannot handle nested groups.");
            case 17:
                throw new IllegalArgumentException("readPrimitiveField() cannot handle embedded messages.");
            case 18:
                throw new IllegalArgumentException("readPrimitiveField() cannot handle enums.");
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0021  */
    public static void j(WireFormat$FieldType wireFormat$FieldType, Object obj) {
        obj.getClass();
        boolean z10 = true;
        boolean z11 = false;
        switch (AbstractC2003i.f34527a[wireFormat$FieldType.getJavaType().ordinal()]) {
            case 1:
                z11 = obj instanceof Integer;
                break;
            case 2:
                z11 = obj instanceof Long;
                break;
            case 3:
                z11 = obj instanceof Float;
                break;
            case 4:
                z11 = obj instanceof Double;
                break;
            case 5:
                z11 = obj instanceof Boolean;
                break;
            case 6:
                z11 = obj instanceof String;
                break;
            case 7:
                if (!(obj instanceof AbstractC1998d) && !(obj instanceof byte[])) {
                    z10 = false;
                }
                z11 = z10;
                break;
            case 8:
                if (!(obj instanceof Integer) && !(obj instanceof q)) {
                    z10 = false;
                }
                z11 = z10;
                break;
            case 9:
                z11 = obj instanceof y;
                break;
        }
        if (!z11) {
            throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
        }
    }

    public static void k(C2000f c2000f, WireFormat$FieldType wireFormat$FieldType, Object obj) throws IOException {
        switch (AbstractC2003i.f34528b[wireFormat$FieldType.ordinal()]) {
            case 1:
                double dDoubleValue = ((Double) obj).doubleValue();
                c2000f.getClass();
                c2000f.s(Double.doubleToRawLongBits(dDoubleValue));
                break;
            case 2:
                float fFloatValue = ((Float) obj).floatValue();
                c2000f.getClass();
                c2000f.r(Float.floatToRawIntBits(fFloatValue));
                break;
            case 3:
                c2000f.u(((Long) obj).longValue());
                break;
            case 4:
                c2000f.u(((Long) obj).longValue());
                break;
            case 5:
                c2000f.m(((Integer) obj).intValue());
                break;
            case 6:
                c2000f.s(((Long) obj).longValue());
                break;
            case 7:
                c2000f.r(((Integer) obj).intValue());
                break;
            case 8:
                c2000f.o(((Boolean) obj).booleanValue() ? 1 : 0);
                break;
            case 9:
                c2000f.getClass();
                byte[] bytes = ((String) obj).getBytes("UTF-8");
                c2000f.t(bytes.length);
                c2000f.q(bytes);
                break;
            case 10:
                if (!(obj instanceof AbstractC1998d)) {
                    byte[] bArr = (byte[]) obj;
                    c2000f.getClass();
                    c2000f.t(bArr.length);
                    c2000f.q(bArr);
                } else {
                    AbstractC1998d abstractC1998d = (AbstractC1998d) obj;
                    c2000f.getClass();
                    c2000f.t(abstractC1998d.size());
                    c2000f.p(abstractC1998d);
                }
                break;
            case 11:
                c2000f.t(((Integer) obj).intValue());
                break;
            case 12:
                c2000f.r(((Integer) obj).intValue());
                break;
            case 13:
                c2000f.s(((Long) obj).longValue());
                break;
            case 14:
                int iIntValue = ((Integer) obj).intValue();
                c2000f.t((iIntValue >> 31) ^ (iIntValue << 1));
                break;
            case 15:
                long jLongValue = ((Long) obj).longValue();
                c2000f.u((jLongValue >> 63) ^ (jLongValue << 1));
                break;
            case 16:
                c2000f.getClass();
                ((y) obj).writeTo(c2000f);
                break;
            case 17:
                y yVar = (y) obj;
                c2000f.getClass();
                c2000f.t(yVar.getSerializedSize());
                yVar.writeTo(c2000f);
                break;
            case 18:
                if (!(obj instanceof q)) {
                    c2000f.m(((Integer) obj).intValue());
                } else {
                    c2000f.m(((q) obj).getNumber());
                }
                break;
        }
    }

    public final void a(o oVar, Object obj) {
        List arrayList;
        if (!oVar.f34538d) {
            throw new IllegalArgumentException("addRepeatedField() can only be called on repeated fields.");
        }
        j(oVar.c, obj);
        E e10 = this.f34529a;
        Object obj2 = e10.get(oVar);
        if (obj2 == null) {
            arrayList = new ArrayList();
            e10.put(oVar, arrayList);
        } else {
            arrayList = (List) obj2;
        }
        arrayList.add(obj);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final C2004j clone() {
        E e10;
        C2004j c2004j = new C2004j();
        int i3 = 0;
        while (true) {
            e10 = this.f34529a;
            if (i3 >= e10.f34493b.size()) {
                break;
            }
            Map.Entry entry = (Map.Entry) e10.f34493b.get(i3);
            c2004j.i((o) entry.getKey(), entry.getValue());
            i3++;
        }
        for (Map.Entry entry2 : e10.c()) {
            c2004j.i((o) entry2.getKey(), entry2.getValue());
        }
        return c2004j;
    }

    public final void f() {
        if (this.f34530b) {
            return;
        }
        E e10 = this.f34529a;
        if (!e10.f34494d) {
            for (int i3 = 0; i3 < e10.f34493b.size(); i3++) {
                Map.Entry entry = (Map.Entry) e10.f34493b.get(i3);
                if (((o) entry.getKey()).f34538d) {
                    entry.setValue(Collections.unmodifiableList((List) entry.getValue()));
                }
            }
            for (Map.Entry entry2 : e10.c()) {
                if (((o) entry2.getKey()).f34538d) {
                    entry2.setValue(Collections.unmodifiableList((List) entry2.getValue()));
                }
            }
        }
        if (!e10.f34494d) {
            e10.c = e10.c.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(e10.c);
            e10.f34494d = true;
        }
        this.f34530b = true;
    }

    public final void g(Map.Entry entry) {
        o oVar = (o) entry.getKey();
        Object value = entry.getValue();
        boolean z10 = oVar.f34538d;
        E e10 = this.f34529a;
        if (z10) {
            Object arrayList = e10.get(oVar);
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
            for (Object obj : (List) value) {
                List list = (List) arrayList;
                if (obj instanceof byte[]) {
                    byte[] bArr = (byte[]) obj;
                    byte[] bArr2 = new byte[bArr.length];
                    System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
                    obj = bArr2;
                }
                list.add(obj);
            }
            e10.put(oVar, arrayList);
            return;
        }
        if (oVar.c.getJavaType() != WireFormat$JavaType.MESSAGE) {
            if (value instanceof byte[]) {
                byte[] bArr3 = (byte[]) value;
                byte[] bArr4 = new byte[bArr3.length];
                System.arraycopy(bArr3, 0, bArr4, 0, bArr3.length);
                value = bArr4;
            }
            e10.put(oVar, value);
            return;
        }
        Object obj2 = e10.get(oVar);
        if (obj2 != null) {
            e10.put(oVar, ((AbstractC2006l) ((y) obj2).toBuilder()).b((GeneratedMessageLite) ((y) value)).build());
            return;
        }
        if (value instanceof byte[]) {
            byte[] bArr5 = (byte[]) value;
            byte[] bArr6 = new byte[bArr5.length];
            System.arraycopy(bArr5, 0, bArr6, 0, bArr5.length);
            value = bArr6;
        }
        e10.put(oVar, value);
    }

    public final void i(o oVar, Object obj) {
        boolean z10 = oVar.f34538d;
        WireFormat$FieldType wireFormat$FieldType = oVar.c;
        if (!z10) {
            j(wireFormat$FieldType, obj);
        } else {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
            ArrayList arrayList = new ArrayList();
            arrayList.addAll((List) obj);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                j(wireFormat$FieldType, it.next());
            }
            obj = arrayList;
        }
        this.f34529a.put(oVar, obj);
    }

    public C2004j(int i3) {
        f();
    }
}
