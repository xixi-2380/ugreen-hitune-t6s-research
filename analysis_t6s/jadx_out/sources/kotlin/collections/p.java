package kotlin.collections;

import androidx.appcompat.widget.d1;
import androidx.core.view.C0878i0;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes5.dex */
public abstract class p extends p095h3.d {
    public static int A0(Object[] objArr, Object obj) {
        kotlin.jvm.internal.h.g(objArr, "<this>");
        int i3 = 0;
        if (obj == null) {
            int length = objArr.length;
            while (i3 < length) {
                if (objArr[i3] == null) {
                    return i3;
                }
                i3++;
            }
            return -1;
        }
        int length2 = objArr.length;
        while (i3 < length2) {
            if (obj.equals(objArr[i3])) {
                return i3;
            }
            i3++;
        }
        return -1;
    }

    public static final void B0(Object[] objArr, StringBuilder sb2, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, CharSequence charSequence4, Function1 function1) {
        kotlin.jvm.internal.h.g(objArr, "<this>");
        sb2.append(charSequence2);
        int i3 = 0;
        for (Object obj : objArr) {
            i3++;
            if (i3 > 1) {
                sb2.append(charSequence);
            }
            J.c.i(sb2, obj, function1);
        }
        sb2.append(charSequence3);
    }

    public static String C0(int i3, int[] iArr) {
        kotlin.jvm.internal.h.g(iArr, "<this>");
        StringBuilder sb2 = new StringBuilder();
        sb2.append((CharSequence) "");
        int i10 = 0;
        for (int i11 : iArr) {
            i10++;
            if (i10 > 1) {
                sb2.append((CharSequence) ", ");
            }
            sb2.append((CharSequence) String.valueOf(i11));
        }
        sb2.append((CharSequence) "");
        return sb2.toString();
    }

    public static String D0(byte[] bArr, String str, Function1 function1) {
        kotlin.jvm.internal.h.g(bArr, "<this>");
        StringBuilder sb2 = new StringBuilder();
        sb2.append((CharSequence) "");
        int i3 = 0;
        for (byte b10 : bArr) {
            i3++;
            if (i3 > 1) {
                sb2.append((CharSequence) str);
            }
            if (function1 != null) {
                sb2.append((CharSequence) function1.invoke(Byte.valueOf(b10)));
            } else {
                sb2.append((CharSequence) String.valueOf((int) b10));
            }
        }
        sb2.append((CharSequence) "");
        return sb2.toString();
    }

    public static String E0(Object[] objArr, String str, String str2, String str3, Function1 function1, int i3) {
        if ((i3 & 1) != 0) {
            str = ", ";
        }
        String str4 = str;
        String str5 = (i3 & 2) != 0 ? "" : str2;
        String str6 = (i3 & 4) != 0 ? "" : str3;
        if ((i3 & 32) != 0) {
            function1 = null;
        }
        kotlin.jvm.internal.h.g(objArr, "<this>");
        StringBuilder sb2 = new StringBuilder();
        B0(objArr, sb2, str4, str5, str6, "...", function1);
        return sb2.toString();
    }

    public static Object F0(Object[] objArr) {
        kotlin.jvm.internal.h.g(objArr, "<this>");
        if (objArr.length != 0) {
            return objArr[objArr.length - 1];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    public static byte[] G0(byte b10, byte[] bArr) {
        kotlin.jvm.internal.h.g(bArr, "<this>");
        int length = bArr.length;
        byte[] bArrCopyOf = Arrays.copyOf(bArr, length + 1);
        bArrCopyOf[length] = b10;
        return bArrCopyOf;
    }

    public static byte[] H0(byte[] bArr, byte[] elements) {
        kotlin.jvm.internal.h.g(elements, "elements");
        int length = bArr.length;
        int length2 = elements.length;
        byte[] bArrCopyOf = Arrays.copyOf(bArr, length + length2);
        System.arraycopy(elements, 0, bArrCopyOf, length, length2);
        kotlin.jvm.internal.h.d(bArrCopyOf);
        return bArrCopyOf;
    }

    public static Object[] I0(Object[] objArr, ArrayList arrayList) {
        int length = objArr.length;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, arrayList.size() + length);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            objArrCopyOf[length] = it.next();
            length++;
        }
        kotlin.jvm.internal.h.d(objArrCopyOf);
        return objArrCopyOf;
    }

    public static char J0(char[] cArr) {
        int length = cArr.length;
        if (length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        if (length == 1) {
            return cArr[0];
        }
        throw new IllegalArgumentException("Array has more than one element.");
    }

    public static Object K0(Object[] objArr) {
        kotlin.jvm.internal.h.g(objArr, "<this>");
        int length = objArr.length;
        if (length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        if (length == 1) {
            return objArr[0];
        }
        throw new IllegalArgumentException("Array has more than one element.");
    }

    public static byte[] L0(byte[] bArr, p119ic.i indices) {
        kotlin.jvm.internal.h.g(bArr, "<this>");
        kotlin.jvm.internal.h.g(indices, "indices");
        return indices.isEmpty() ? new byte[0] : m0(indices.f31153a, indices.f31154b + 1, bArr);
    }

    public static void M0(Comparator comparator, Object[] objArr) {
        kotlin.jvm.internal.h.g(objArr, "<this>");
        kotlin.jvm.internal.h.g(comparator, "comparator");
        if (objArr.length > 1) {
            Arrays.sort(objArr, comparator);
        }
    }

    public static final void N0(Object[] objArr, AbstractSet abstractSet) {
        kotlin.jvm.internal.h.g(objArr, "<this>");
        for (Object obj : objArr) {
            abstractSet.add(obj);
        }
    }

    public static List O0(byte[] bArr) {
        kotlin.jvm.internal.h.g(bArr, "<this>");
        int length = bArr.length;
        if (length != 0) {
            return length != 1 ? R0(bArr) : kotlin.reflect.full.a.H(Byte.valueOf(bArr[0]));
        }
        return EmptyList.INSTANCE;
    }

    public static List P0(int[] iArr) {
        kotlin.jvm.internal.h.g(iArr, "<this>");
        int length = iArr.length;
        if (length != 0) {
            return length != 1 ? S0(iArr) : kotlin.reflect.full.a.H(Integer.valueOf(iArr[0]));
        }
        return EmptyList.INSTANCE;
    }

    public static List Q0(Object[] objArr) {
        kotlin.jvm.internal.h.g(objArr, "<this>");
        int length = objArr.length;
        if (length != 0) {
            return length != 1 ? T0(objArr) : kotlin.reflect.full.a.H(objArr[0]);
        }
        return EmptyList.INSTANCE;
    }

    public static ArrayList R0(byte[] bArr) {
        kotlin.jvm.internal.h.g(bArr, "<this>");
        ArrayList arrayList = new ArrayList(bArr.length);
        for (byte b10 : bArr) {
            arrayList.add(Byte.valueOf(b10));
        }
        return arrayList;
    }

    public static ArrayList S0(int[] iArr) {
        kotlin.jvm.internal.h.g(iArr, "<this>");
        ArrayList arrayList = new ArrayList(iArr.length);
        for (int i3 : iArr) {
            arrayList.add(Integer.valueOf(i3));
        }
        return arrayList;
    }

    public static ArrayList T0(Object[] objArr) {
        kotlin.jvm.internal.h.g(objArr, "<this>");
        return new ArrayList(new n(objArr, false));
    }

    public static Set U0(Object[] objArr) {
        kotlin.jvm.internal.h.g(objArr, "<this>");
        int length = objArr.length;
        if (length == 0) {
            return EmptySet.INSTANCE;
        }
        if (length == 1) {
            return ve.a.S(objArr[0]);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(E.M(objArr.length));
        N0(objArr, linkedHashSet);
        return linkedHashSet;
    }

    public static Iterable Z(Object[] objArr) {
        kotlin.jvm.internal.h.g(objArr, "<this>");
        return objArr.length == 0 ? EmptyList.INSTANCE : new r(objArr, 0);
    }

    public static List a0(Object[] objArr) {
        kotlin.jvm.internal.h.g(objArr, "<this>");
        List listAsList = Arrays.asList(objArr);
        kotlin.jvm.internal.h.f(listAsList, "asList(...)");
        return listAsList;
    }

    public static kotlin.sequences.j b0(Object[] objArr) {
        return objArr.length == 0 ? kotlin.sequences.g.f34985a : new C0878i0(objArr, 1);
    }

    public static boolean c0(Object obj, Object[] objArr) {
        kotlin.jvm.internal.h.g(objArr, "<this>");
        return A0(objArr, obj) >= 0;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0010 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:12:0x0012 A[RETURN] */
    public static boolean d0(char[] cArr, char c) {
        int length = cArr.length;
        int i3 = 0;
        while (i3 < length) {
            if (c == cArr[i3]) {
                if (i3 >= 0) {
                    return true;
                }
                return false;
            }
            i3++;
        }
        i3 = -1;
        if (i3 >= 0) {
            return true;
        }
        return false;
    }

    public static boolean e0(Object[] objArr, Object[] objArr2) {
        if (objArr == objArr2) {
            return true;
        }
        if (objArr == null || objArr2 == null || objArr.length != objArr2.length) {
            return false;
        }
        int length = objArr.length;
        for (int i3 = 0; i3 < length; i3++) {
            Object obj = objArr[i3];
            Object obj2 = objArr2[i3];
            if (obj != obj2) {
                if (obj == null || obj2 == null) {
                    return false;
                }
                if ((obj instanceof Object[]) && (obj2 instanceof Object[])) {
                    if (!e0((Object[]) obj, (Object[]) obj2)) {
                        return false;
                    }
                } else if ((obj instanceof byte[]) && (obj2 instanceof byte[])) {
                    if (!Arrays.equals((byte[]) obj, (byte[]) obj2)) {
                        return false;
                    }
                } else if ((obj instanceof short[]) && (obj2 instanceof short[])) {
                    if (!Arrays.equals((short[]) obj, (short[]) obj2)) {
                        return false;
                    }
                } else if ((obj instanceof int[]) && (obj2 instanceof int[])) {
                    if (!Arrays.equals((int[]) obj, (int[]) obj2)) {
                        return false;
                    }
                } else if ((obj instanceof long[]) && (obj2 instanceof long[])) {
                    if (!Arrays.equals((long[]) obj, (long[]) obj2)) {
                        return false;
                    }
                } else if ((obj instanceof float[]) && (obj2 instanceof float[])) {
                    if (!Arrays.equals((float[]) obj, (float[]) obj2)) {
                        return false;
                    }
                } else if ((obj instanceof double[]) && (obj2 instanceof double[])) {
                    if (!Arrays.equals((double[]) obj, (double[]) obj2)) {
                        return false;
                    }
                } else if ((obj instanceof char[]) && (obj2 instanceof char[])) {
                    if (!Arrays.equals((char[]) obj, (char[]) obj2)) {
                        return false;
                    }
                } else if ((obj instanceof boolean[]) && (obj2 instanceof boolean[])) {
                    if (!Arrays.equals((boolean[]) obj, (boolean[]) obj2)) {
                        return false;
                    }
                } else if ((obj instanceof kotlin.j) && (obj2 instanceof kotlin.j)) {
                    byte[] bArr = ((kotlin.j) obj).f33887a;
                    byte[] bArr2 = ((kotlin.j) obj2).f33887a;
                    if (bArr == null) {
                        bArr = null;
                    }
                    if (bArr2 == null) {
                        bArr2 = null;
                    }
                    if (!Arrays.equals(bArr, bArr2)) {
                        return false;
                    }
                } else if (!obj.equals(obj2)) {
                    return false;
                }
            }
        }
        return true;
    }

    public static void f0(int i3, int i10, int[] iArr, int[] destination, int i11) {
        kotlin.jvm.internal.h.g(iArr, "<this>");
        kotlin.jvm.internal.h.g(destination, "destination");
        System.arraycopy(iArr, i10, destination, i3, i11 - i10);
    }

    public static void g0(byte[] bArr, int i3, int i10, byte[] destination, int i11) {
        kotlin.jvm.internal.h.g(bArr, "<this>");
        kotlin.jvm.internal.h.g(destination, "destination");
        System.arraycopy(bArr, i10, destination, i3, i11 - i10);
    }

    public static void h0(char[] cArr, char[] destination, int i3, int i10, int i11) {
        kotlin.jvm.internal.h.g(cArr, "<this>");
        kotlin.jvm.internal.h.g(destination, "destination");
        System.arraycopy(cArr, i10, destination, i3, i11 - i10);
    }

    public static void i0(Object[] objArr, int i3, Object[] destination, int i10, int i11) {
        kotlin.jvm.internal.h.g(objArr, "<this>");
        kotlin.jvm.internal.h.g(destination, "destination");
        System.arraycopy(objArr, i10, destination, i3, i11 - i10);
    }

    public static /* synthetic */ void j0(int i3, int i10, int[] iArr, int[] iArr2, int i11) {
        if ((i11 & 2) != 0) {
            i3 = 0;
        }
        if ((i11 & 8) != 0) {
            i10 = iArr.length;
        }
        f0(i3, 0, iArr, iArr2, i10);
    }

    public static /* synthetic */ void k0(byte[] bArr, int i3, int i10, byte[] bArr2, int i11, int i12) {
        if ((i12 & 2) != 0) {
            i3 = 0;
        }
        if ((i12 & 4) != 0) {
            i10 = 0;
        }
        if ((i12 & 8) != 0) {
            i11 = bArr.length;
        }
        g0(bArr, i3, i10, bArr2, i11);
    }

    public static /* synthetic */ void l0(Object[] objArr, int i3, Object[] objArr2, int i10, int i11) {
        if ((i11 & 4) != 0) {
            i3 = 0;
        }
        if ((i11 & 8) != 0) {
            i10 = objArr.length;
        }
        i0(objArr, 0, objArr2, i3, i10);
    }

    public static byte[] m0(int i3, int i10, byte[] bArr) {
        kotlin.jvm.internal.h.g(bArr, "<this>");
        p095h3.d.o(i10, bArr.length);
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, i3, i10);
        kotlin.jvm.internal.h.f(bArrCopyOfRange, "copyOfRange(...)");
        return bArrCopyOfRange;
    }

    public static Object[] n0(Object[] objArr, int i3, int i10) {
        kotlin.jvm.internal.h.g(objArr, "<this>");
        p095h3.d.o(i10, objArr.length);
        Object[] objArrCopyOfRange = Arrays.copyOfRange(objArr, i3, i10);
        kotlin.jvm.internal.h.f(objArrCopyOfRange, "copyOfRange(...)");
        return objArrCopyOfRange;
    }

    public static List o0(Object[] objArr, int i3) {
        kotlin.jvm.internal.h.g(objArr, "<this>");
        if (i3 < 0) {
            throw new IllegalArgumentException(d1.m(i3, "Requested element count ", " is less than zero.").toString());
        }
        int length = objArr.length - i3;
        if (length < 0) {
            length = 0;
        }
        if (length < 0) {
            throw new IllegalArgumentException(d1.m(length, "Requested element count ", " is less than zero.").toString());
        }
        if (length == 0) {
            return EmptyList.INSTANCE;
        }
        int length2 = objArr.length;
        if (length >= length2) {
            return Q0(objArr);
        }
        if (length == 1) {
            return kotlin.reflect.full.a.H(objArr[length2 - 1]);
        }
        ArrayList arrayList = new ArrayList(length);
        for (int i10 = length2 - length; i10 < length2; i10++) {
            arrayList.add(objArr[i10]);
        }
        return arrayList;
    }

    public static void p0(int i3, int i10, Object obj, Object[] objArr) {
        kotlin.jvm.internal.h.g(objArr, "<this>");
        Arrays.fill(objArr, i3, i10, obj);
    }

    public static void q0(int[] iArr, int i3, int i10, int i11) {
        if ((i11 & 4) != 0) {
            i10 = iArr.length;
        }
        kotlin.jvm.internal.h.g(iArr, "<this>");
        Arrays.fill(iArr, 0, i10, i3);
    }

    public static void r0(long[] jArr) {
        int length = jArr.length;
        kotlin.jvm.internal.h.g(jArr, "<this>");
        Arrays.fill(jArr, 0, length, -9187201950435737472L);
    }

    public static ArrayList t0(Object[] objArr) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : objArr) {
            if (obj != null) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static Object u0(Object[] objArr) {
        kotlin.jvm.internal.h.g(objArr, "<this>");
        if (objArr.length != 0) {
            return objArr[0];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    public static Object v0(Object[] objArr) {
        kotlin.jvm.internal.h.g(objArr, "<this>");
        if (objArr.length == 0) {
            return null;
        }
        return objArr[0];
    }

    public static p119ic.i w0(int[] iArr) {
        return new p119ic.i(0, iArr.length - 1, 1);
    }

    public static Integer x0(int i3, int[] iArr) {
        kotlin.jvm.internal.h.g(iArr, "<this>");
        if (i3 < 0 || i3 >= iArr.length) {
            return null;
        }
        return Integer.valueOf(iArr[i3]);
    }

    public static Object y0(Object[] objArr, int i3) {
        kotlin.jvm.internal.h.g(objArr, "<this>");
        if (i3 < 0 || i3 >= objArr.length) {
            return null;
        }
        return objArr[i3];
    }

    public static int z0(int i3, int[] iArr) {
        kotlin.jvm.internal.h.g(iArr, "<this>");
        int length = iArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (i3 == iArr[i10]) {
                return i10;
            }
        }
        return -1;
    }
}
