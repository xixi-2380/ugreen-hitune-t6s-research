package Lc;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.EmptyList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class f {
    public static final l c = new l();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f3236d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f3237e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f3238f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f3239g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f3240h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f3241i;
    public static final int j;
    public static final int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f3242l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final f f3243m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final f f3244n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final f f3245o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final f f3246p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final f f3247q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final ArrayList f3248r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final ArrayList f3249s;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f3250a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3251b;

    static {
        e eVar;
        int i3 = f3236d;
        int i10 = i3 << 1;
        f3237e = i3;
        int i11 = i3 << 2;
        f3238f = i10;
        int i12 = i3 << 3;
        f3239g = i11;
        int i13 = i3 << 4;
        f3240h = i12;
        int i14 = i3 << 5;
        f3241i = i13;
        j = i14;
        f3236d = i3 << 7;
        int i15 = (i3 << 6) - 1;
        k = i15;
        int i16 = i3 | i10 | i11;
        f3242l = i16;
        f3243m = new f(i15);
        f3244n = new f(i13 | i14);
        new f(i3);
        new f(i10);
        new f(i11);
        f3245o = new f(i16);
        new f(i12);
        f3246p = new f(i13);
        f3247q = new f(i14);
        new f(i10 | i13 | i14);
        Field[] fields = f.class.getFields();
        kotlin.jvm.internal.h.f(fields, "getFields(...)");
        ArrayList arrayList = new ArrayList();
        for (Field field : fields) {
            if (Modifier.isStatic(field.getModifiers())) {
                arrayList.add(field);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (true) {
            e eVar2 = null;
            if (!it.hasNext()) {
                break;
            }
            Field field2 = (Field) it.next();
            Object obj = field2.get(null);
            f fVar = obj instanceof f ? (f) obj : null;
            if (fVar != null) {
                int i17 = fVar.f3251b;
                String name = field2.getName();
                kotlin.jvm.internal.h.f(name, "getName(...)");
                eVar2 = new e(i17, name);
            }
            if (eVar2 != null) {
                arrayList2.add(eVar2);
            }
        }
        f3248r = arrayList2;
        Field[] fields2 = f.class.getFields();
        kotlin.jvm.internal.h.f(fields2, "getFields(...)");
        ArrayList arrayList3 = new ArrayList();
        for (Field field3 : fields2) {
            if (Modifier.isStatic(field3.getModifiers())) {
                arrayList3.add(field3);
            }
        }
        ArrayList<Field> arrayList4 = new ArrayList();
        for (Object obj2 : arrayList3) {
            if (kotlin.jvm.internal.h.b(((Field) obj2).getType(), Integer.TYPE)) {
                arrayList4.add(obj2);
            }
        }
        ArrayList arrayList5 = new ArrayList();
        for (Field field4 : arrayList4) {
            Object obj3 = field4.get(null);
            kotlin.jvm.internal.h.e(obj3, "null cannot be cast to non-null type kotlin.Int");
            int iIntValue = ((Integer) obj3).intValue();
            if (iIntValue == ((-iIntValue) & iIntValue)) {
                String name2 = field4.getName();
                kotlin.jvm.internal.h.f(name2, "getName(...)");
                eVar = new e(iIntValue, name2);
            } else {
                eVar = null;
            }
            if (eVar != null) {
                arrayList5.add(eVar);
            }
        }
        f3249s = arrayList5;
    }

    public f(int i3) {
        this(i3, EmptyList.INSTANCE);
    }

    public final boolean a(int i3) {
        return (i3 & this.f3251b) != 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!f.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        kotlin.jvm.internal.h.e(obj, "null cannot be cast to non-null type org.jetbrains.kotlin.resolve.scopes.DescriptorKindFilter");
        f fVar = (f) obj;
        return kotlin.jvm.internal.h.b(this.f3250a, fVar.f3250a) && this.f3251b == fVar.f3251b;
    }

    public final int hashCode() {
        return (this.f3250a.hashCode() * 31) + this.f3251b;
    }

    public final String toString() {
        Object next;
        Iterator it = f3248r.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((e) next).f3234a != this.f3251b);
        e eVar = (e) next;
        String strI0 = eVar != null ? eVar.f3235b : null;
        if (strI0 == null) {
            ArrayList arrayList = new ArrayList();
            for (e eVar2 : f3249s) {
                String str = a(eVar2.f3234a) ? eVar2.f3235b : null;
                if (str != null) {
                    arrayList.add(str);
                }
            }
            strI0 = kotlin.collections.s.I0(arrayList, " | ", null, null, null, 62);
        }
        return D0.c.o(D0.c.s("DescriptorKindFilter(", strI0, ", "), this.f3250a, ')');
    }

    public f(int i3, List excludes) {
        kotlin.jvm.internal.h.g(excludes, "excludes");
        this.f3250a = excludes;
        Iterator it = excludes.iterator();
        while (it.hasNext()) {
            i3 &= ~((d) it.next()).a();
        }
        this.f3251b = i3;
    }
}
