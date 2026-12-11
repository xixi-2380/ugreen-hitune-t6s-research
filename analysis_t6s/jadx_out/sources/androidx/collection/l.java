package androidx.collection;

import java.util.ConcurrentModificationException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f8057a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Object f8058b = new Object();

    public static final void a(g gVar, int i3) {
        gVar.f8049a = new int[i3];
        gVar.f8050b = new Object[i3];
    }

    public static final int b(g gVar, Object obj, int i3) {
        int i10 = gVar.c;
        if (i10 == 0) {
            return -1;
        }
        try {
            int iA = p239t.a.a(i10, i3, gVar.f8049a);
            if (iA < 0 || kotlin.jvm.internal.h.b(obj, gVar.f8050b[iA])) {
                return iA;
            }
            int i11 = iA + 1;
            while (i11 < i10 && gVar.f8049a[i11] == i3) {
                if (kotlin.jvm.internal.h.b(obj, gVar.f8050b[i11])) {
                    return i11;
                }
                i11++;
            }
            for (int i12 = iA - 1; i12 >= 0 && gVar.f8049a[i12] == i3; i12--) {
                if (kotlin.jvm.internal.h.b(obj, gVar.f8050b[i12])) {
                    return i12;
                }
            }
            return ~i11;
        } catch (IndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }
}
