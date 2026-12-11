package androidx.compose.runtime;

import android.os.Trace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class r implements InterfaceC0708t0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Set f10830a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public androidx.collection.w f10833e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f10831b = new ArrayList();
    public final ArrayList c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f10832d = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f10834f = new ArrayList();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final androidx.collection.o f10835g = new androidx.collection.o();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final androidx.collection.o f10836h = new androidx.collection.o();

    public r(Set set) {
        this.f10830a = set;
    }

    public final void a() {
        Set set = this.f10830a;
        if (set.isEmpty()) {
            return;
        }
        Trace.beginSection("Compose:abandons");
        try {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                InterfaceC0710u0 interfaceC0710u0 = (InterfaceC0710u0) it.next();
                it.remove();
                interfaceC0710u0.c();
            }
            Trace.endSection();
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    public final void b() {
        c(Integer.MIN_VALUE);
        ArrayList arrayList = this.c;
        boolean zIsEmpty = arrayList.isEmpty();
        Set set = this.f10830a;
        if (!zIsEmpty) {
            Trace.beginSection("Compose:onForgotten");
            try {
                androidx.collection.w wVar = this.f10833e;
                int size = arrayList.size();
                while (true) {
                    size--;
                    if (-1 >= size) {
                        break;
                    }
                    Object obj = arrayList.get(size);
                    if (obj instanceof InterfaceC0710u0) {
                        set.remove(obj);
                        ((InterfaceC0710u0) obj).d();
                    }
                    if (obj instanceof InterfaceC0679h) {
                        if (wVar == null || !wVar.a(obj)) {
                            ((InterfaceC0679h) obj).a();
                        } else {
                            ((InterfaceC0679h) obj).onRelease();
                        }
                    }
                }
                Trace.endSection();
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        }
        ArrayList arrayList2 = this.f10831b;
        if (arrayList2.isEmpty()) {
            return;
        }
        Trace.beginSection("Compose:onRemembered");
        try {
            int size2 = arrayList2.size();
            for (int i3 = 0; i3 < size2; i3++) {
                InterfaceC0710u0 interfaceC0710u0 = (InterfaceC0710u0) arrayList2.get(i3);
                set.remove(interfaceC0710u0);
                interfaceC0710u0.b();
            }
            Trace.endSection();
        } catch (Throwable th2) {
            Trace.endSection();
            throw th2;
        }
    }

    public final void c(int i3) {
        ArrayList arrayList = this.f10834f;
        if (arrayList.isEmpty()) {
            return;
        }
        int i10 = 0;
        ArrayList arrayListD0 = null;
        int i11 = 0;
        androidx.collection.o oVar = null;
        androidx.collection.o oVar2 = null;
        while (true) {
            androidx.collection.o oVar3 = this.f10836h;
            if (i11 >= oVar3.f8071b) {
                break;
            }
            if (i3 <= oVar3.b(i11)) {
                Object objRemove = arrayList.remove(i11);
                int iC = oVar3.c(i11);
                int iC2 = this.f10835g.c(i11);
                if (arrayListD0 == null) {
                    arrayListD0 = kotlin.collections.t.d0(objRemove);
                    oVar2 = new androidx.collection.o();
                    oVar2.a(iC);
                    oVar = new androidx.collection.o();
                    oVar.a(iC2);
                } else {
                    kotlin.jvm.internal.h.e(oVar, "null cannot be cast to non-null type androidx.collection.MutableIntList");
                    kotlin.jvm.internal.h.e(oVar2, "null cannot be cast to non-null type androidx.collection.MutableIntList");
                    arrayListD0.add(objRemove);
                    oVar2.a(iC);
                    oVar.a(iC2);
                }
            } else {
                i11++;
            }
        }
        if (arrayListD0 != null) {
            kotlin.jvm.internal.h.e(oVar, "null cannot be cast to non-null type androidx.collection.MutableIntList");
            kotlin.jvm.internal.h.e(oVar2, "null cannot be cast to non-null type androidx.collection.MutableIntList");
            int size = arrayListD0.size() - 1;
            while (i10 < size) {
                int i12 = i10 + 1;
                int size2 = arrayListD0.size();
                for (int i13 = i12; i13 < size2; i13++) {
                    int iB = oVar2.b(i10);
                    int iB2 = oVar2.b(i13);
                    if (iB < iB2 || (iB2 == iB && oVar.b(i10) < oVar.b(i13))) {
                        Object obj = arrayListD0.get(i10);
                        arrayListD0.set(i10, arrayListD0.get(i13));
                        arrayListD0.set(i13, obj);
                        int iB3 = oVar.b(i10);
                        oVar.d(i10, oVar.b(i13));
                        oVar.d(i13, iB3);
                        int iB4 = oVar2.b(i10);
                        oVar2.d(i10, oVar2.b(i13));
                        oVar2.d(i13, iB4);
                    }
                }
                i10 = i12;
            }
            this.c.addAll(arrayListD0);
        }
    }

    public final void d(int i3, Object obj, int i10, int i11) {
        c(i3);
        if (i11 < 0 || i11 >= i3) {
            this.c.add(obj);
            return;
        }
        this.f10834f.add(obj);
        this.f10835g.a(i10);
        this.f10836h.a(i11);
    }
}
