package androidx.compose.ui.text;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f12270a = new f(6, "", null);

    public static final ArrayList a(List list, int i3, int i10) {
        if (i3 > i10) {
            throw new IllegalArgumentException(("start (" + i3 + ") should be less than or equal to end (" + i10 + ')').toString());
        }
        if (list != null) {
            ArrayList arrayList = new ArrayList(list.size());
            int size = list.size();
            for (int i11 = 0; i11 < size; i11++) {
                Object obj = list.get(i11);
                C0849e c0849e = (C0849e) obj;
                if (c(i3, i10, c0849e.f12235b, c0849e.c)) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(arrayList.size());
            int size2 = arrayList.size();
            for (int i12 = 0; i12 < size2; i12++) {
                C0849e c0849e2 = (C0849e) arrayList.get(i12);
                arrayList2.add(new C0849e(Math.max(i3, c0849e2.f12235b) - i3, Math.min(i10, c0849e2.c) - i3, c0849e2.f12236d, c0849e2.f12234a));
            }
            if (!arrayList2.isEmpty()) {
                return arrayList2;
            }
        }
        return null;
    }

    public static final List b(f fVar, int i3, int i10) {
        List list;
        if (i3 == i10 || (list = fVar.f12238b) == null) {
            return null;
        }
        if (i3 == 0 && i10 >= fVar.f12237a.length()) {
            return list;
        }
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            Object obj = list.get(i11);
            C0849e c0849e = (C0849e) obj;
            if (c(i3, i10, c0849e.f12235b, c0849e.c)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size2 = arrayList.size();
        for (int i12 = 0; i12 < size2; i12++) {
            C0849e c0849e2 = (C0849e) arrayList.get(i12);
            arrayList2.add(new C0849e(c0849e2.f12234a, p000a.a.p(c0849e2.f12235b, i3, i10) - i3, p000a.a.p(c0849e2.c, i3, i10) - i3));
        }
        return arrayList2;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x001f  */
    /* JADX WARN: Code duplicated, block: B:19:0x0025 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:20:0x0027  */
    /* JADX WARN: Code duplicated, block: B:21:0x0029  */
    /* JADX WARN: Code duplicated, block: B:23:0x002c  */
    /* JADX WARN: Code duplicated, block: B:24:0x002e  */
    public static final boolean c(int i3, int i10, int i11, int i12) {
        boolean z10;
        boolean z11;
        if (Math.max(i3, i11) >= Math.min(i10, i12)) {
            if (i3 > i11 || i12 > i10) {
                if (i11 <= i3 && i10 <= i12) {
                    if (i12 == i10) {
                        if (i3 == i10) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (i11 == i12) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        if (z10 == z11) {
                        }
                    }
                }
                return false;
            }
            if (i10 == i12) {
                if ((i11 == i12) != (i3 == i10)) {
                    if (i11 <= i3) {
                        if (i12 == i10) {
                            if (i3 == i10) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            if (i11 == i12) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            if (z10 == z11) {
                            }
                        }
                    }
                    return false;
                }
            }
        }
        return true;
    }
}
