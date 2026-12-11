package kotlin.collections;

import androidx.appcompat.widget.d1;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class t extends kotlin.reflect.full.a {
    public static ArrayList X(Object... objArr) {
        return objArr.length == 0 ? new ArrayList() : new ArrayList(new n(objArr, true));
    }

    public static int Y(ArrayList arrayList, Comparable comparable) {
        int size = arrayList.size();
        kotlin.jvm.internal.h.g(arrayList, "<this>");
        int size2 = arrayList.size();
        if (size < 0) {
            throw new IllegalArgumentException(d1.m(size, "fromIndex (0) is greater than toIndex (", ")."));
        }
        if (size > size2) {
            throw new IndexOutOfBoundsException(d1.l(size, size2, "toIndex (", ") is greater than size (", ")."));
        }
        int i3 = size - 1;
        int i10 = 0;
        while (i10 <= i3) {
            int i11 = (i10 + i3) >>> 1;
            int iL = R5.a.l((Comparable) arrayList.get(i11), comparable);
            if (iL < 0) {
                i10 = i11 + 1;
            } else {
                if (iL <= 0) {
                    return i11;
                }
                i3 = i11 - 1;
            }
        }
        return -(i10 + 1);
    }

    public static p119ic.i Z(Collection collection) {
        kotlin.jvm.internal.h.g(collection, "<this>");
        return new p119ic.i(0, collection.size() - 1, 1);
    }

    public static int a0(List list) {
        kotlin.jvm.internal.h.g(list, "<this>");
        return list.size() - 1;
    }

    public static List b0(Object... elements) {
        kotlin.jvm.internal.h.g(elements, "elements");
        return elements.length > 0 ? p.a0(elements) : EmptyList.INSTANCE;
    }

    public static List c0(Object obj) {
        return obj != null ? kotlin.reflect.full.a.H(obj) : EmptyList.INSTANCE;
    }

    public static ArrayList d0(Object... elements) {
        kotlin.jvm.internal.h.g(elements, "elements");
        return elements.length == 0 ? new ArrayList() : new ArrayList(new n(elements, true));
    }

    public static final List e0(List list) {
        int size = list.size();
        if (size != 0) {
            return size != 1 ? list : kotlin.reflect.full.a.H(list.get(0));
        }
        return EmptyList.INSTANCE;
    }

    public static void f0() {
        throw new ArithmeticException("Count overflow has happened.");
    }

    public static void g0() {
        throw new ArithmeticException("Index overflow has happened.");
    }
}
