package androidx.compose.runtime.changelist;

import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.P0;
import java.util.ArrayList;

/* JADX INFO: renamed from: androidx.compose.runtime.changelist.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0666b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0691n f10699a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public C0665a f10700b;
    public boolean c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f10703f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f10704g;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f10707l;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.compose.foundation.text2.input.internal.k f10701d = new androidx.compose.foundation.text2.input.internal.k();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f10702e = true;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final P0 f10705h = new P0(0);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f10706i = -1;
    public int j = -1;
    public int k = -1;

    public C0666b(C0691n c0691n, C0665a c0665a) {
        this.f10699a = c0691n;
        this.f10700b = c0665a;
    }

    public final void a() {
        c();
        P0 p3 = this.f10705h;
        if (p3.f10663b.isEmpty()) {
            this.f10704g++;
        } else {
            ArrayList arrayList = p3.f10663b;
            arrayList.remove(arrayList.size() - 1);
        }
    }

    public final void b() {
        Throwable th;
        int i3;
        C0666b c0666b = this;
        int i10 = c0666b.f10704g;
        int i11 = 0;
        if (i10 > 0) {
            E e10 = c0666b.f10700b.f10698a;
            A a2 = A.c;
            int i12 = a2.f10687b;
            e10.j(a2);
            p058e3.a.B(e10, 0, i10);
            int i13 = e10.f10696g;
            th = null;
            int i14 = a2.f10686a;
            i3 = 1;
            if (i13 != E.b(e10, i14) || e10.f10697h != E.b(e10, i12)) {
                StringBuilder sb2 = new StringBuilder();
                int i15 = 0;
                while (i15 < i14) {
                    int i16 = i14;
                    if (((1 << i15) & e10.f10696g) != 0) {
                        if (i11 > 0) {
                            sb2.append(", ");
                        }
                        sb2.append(a2.b(i15));
                        i11++;
                    }
                    i15++;
                    i14 = i16;
                }
                String string = sb2.toString();
                StringBuilder sbX = androidx.compose.foundation.text.o.x(string, "StringBuilder().apply(builderAction).toString()");
                int i17 = 0;
                int i18 = 0;
                while (i18 < i12) {
                    int i19 = i12;
                    if (((1 << i18) & e10.f10697h) != 0) {
                        if (i11 > 0) {
                            sbX.append(", ");
                        }
                        sbX.append(a2.c(i18));
                        i17++;
                    }
                    i18++;
                    i12 = i19;
                }
                String string2 = sbX.toString();
                kotlin.jvm.internal.h.f(string2, "StringBuilder().apply(builderAction).toString()");
                StringBuilder sb3 = new StringBuilder("Error while pushing ");
                sb3.append(a2);
                sb3.append(". Not all arguments were provided. Missing ");
                androidx.compose.foundation.text.o.z(i11, " int arguments (", string, ") and ", sb3);
                androidx.compose.foundation.text.o.D(i17, " object arguments (", string2, ").", sb3);
                throw null;
            }
            c0666b.f10704g = 0;
        } else {
            th = null;
            i3 = 1;
            c0666b = this;
        }
        P0 p3 = c0666b.f10705h;
        ArrayList arrayList = p3.f10663b;
        ArrayList arrayList2 = p3.f10663b;
        if (arrayList.isEmpty()) {
            return;
        }
        C0665a c0665a = c0666b.f10700b;
        int size = arrayList2.size();
        Object[] objArr = new Object[size];
        for (int i20 = 0; i20 < size; i20++) {
            objArr[i20] = arrayList2.get(i20);
        }
        c0665a.getClass();
        if (size != 0) {
            E e11 = c0665a.f10698a;
            g gVar = g.c;
            int i21 = gVar.f10687b;
            int i22 = gVar.f10686a;
            e11.j(gVar);
            p058e3.a.C(e11, 0, objArr);
            if (e11.f10696g != E.b(e11, i22) || e11.f10697h != E.b(e11, i21)) {
                StringBuilder sb4 = new StringBuilder();
                int i23 = 0;
                for (int i24 = 0; i24 < i22; i24++) {
                    if (((i3 << i24) & e11.f10696g) != 0) {
                        if (i23 > 0) {
                            sb4.append(", ");
                        }
                        sb4.append(gVar.b(i24));
                        i23++;
                    }
                }
                String string3 = sb4.toString();
                StringBuilder sbX2 = androidx.compose.foundation.text.o.x(string3, "StringBuilder().apply(builderAction).toString()");
                int i25 = 0;
                int i26 = 0;
                while (i25 < i21) {
                    int i27 = i21;
                    if (((i3 << i25) & e11.f10697h) != 0) {
                        if (i23 > 0) {
                            sbX2.append(", ");
                        }
                        sbX2.append(gVar.c(i25));
                        i26++;
                    }
                    i25++;
                    i21 = i27;
                }
                String string4 = sbX2.toString();
                kotlin.jvm.internal.h.f(string4, "StringBuilder().apply(builderAction).toString()");
                StringBuilder sb5 = new StringBuilder("Error while pushing ");
                sb5.append(gVar);
                sb5.append(". Not all arguments were provided. Missing ");
                androidx.compose.foundation.text.o.z(i23, " int arguments (", string3, ") and ", sb5);
                androidx.compose.foundation.text.o.D(i26, " object arguments (", string4, ").", sb5);
                throw th;
            }
        }
        arrayList2.clear();
    }

    public final void c() {
        int i3 = this.f10707l;
        if (i3 > 0) {
            int i10 = this.f10706i;
            if (i10 >= 0) {
                b();
                E e10 = this.f10700b.f10698a;
                t tVar = t.c;
                int i11 = tVar.f10687b;
                e10.j(tVar);
                p058e3.a.B(e10, 0, i10);
                p058e3.a.B(e10, 1, i3);
                int i12 = e10.f10696g;
                int i13 = tVar.f10686a;
                if (i12 != E.b(e10, i13) || e10.f10697h != E.b(e10, i11)) {
                    StringBuilder sb2 = new StringBuilder();
                    int i14 = 0;
                    int i15 = 0;
                    while (i15 < i13) {
                        int i16 = i13;
                        if (((1 << i15) & e10.f10696g) != 0) {
                            if (i14 > 0) {
                                sb2.append(", ");
                            }
                            sb2.append(tVar.b(i15));
                            i14++;
                        }
                        i15++;
                        i13 = i16;
                    }
                    String string = sb2.toString();
                    StringBuilder sbX = androidx.compose.foundation.text.o.x(string, "StringBuilder().apply(builderAction).toString()");
                    int i17 = 0;
                    int i18 = 0;
                    while (i18 < i11) {
                        int i19 = i11;
                        if (((1 << i18) & e10.f10697h) != 0) {
                            if (i14 > 0) {
                                sbX.append(", ");
                            }
                            sbX.append(tVar.c(i18));
                            i17++;
                        }
                        i18++;
                        i11 = i19;
                    }
                    String string2 = sbX.toString();
                    kotlin.jvm.internal.h.f(string2, "StringBuilder().apply(builderAction).toString()");
                    StringBuilder sb3 = new StringBuilder("Error while pushing ");
                    sb3.append(tVar);
                    sb3.append(". Not all arguments were provided. Missing ");
                    androidx.compose.foundation.text.o.z(i14, " int arguments (", string, ") and ", sb3);
                    androidx.compose.foundation.text.o.D(i17, " object arguments (", string2, ").", sb3);
                    throw null;
                }
                this.f10706i = -1;
            } else {
                int i20 = this.k;
                int i21 = this.j;
                b();
                E e11 = this.f10700b.f10698a;
                q qVar = q.c;
                int i22 = qVar.f10687b;
                e11.j(qVar);
                p058e3.a.B(e11, 1, i20);
                p058e3.a.B(e11, 0, i21);
                p058e3.a.B(e11, 2, i3);
                int i23 = e11.f10696g;
                int i24 = qVar.f10686a;
                if (i23 != E.b(e11, i24) || e11.f10697h != E.b(e11, i22)) {
                    int i25 = 0;
                    StringBuilder sb4 = new StringBuilder();
                    for (int i26 = 0; i26 < i24; i26++) {
                        if (((1 << i26) & e11.f10696g) != 0) {
                            if (i25 > 0) {
                                sb4.append(", ");
                            }
                            sb4.append(qVar.b(i26));
                            i25++;
                        }
                    }
                    String string3 = sb4.toString();
                    StringBuilder sbX2 = androidx.compose.foundation.text.o.x(string3, "StringBuilder().apply(builderAction).toString()");
                    int i27 = 0;
                    int i28 = 0;
                    while (i27 < i22) {
                        int i29 = i22;
                        if (((1 << i27) & e11.f10697h) != 0) {
                            if (i25 > 0) {
                                sbX2.append(", ");
                            }
                            sbX2.append(qVar.c(i27));
                            i28++;
                        }
                        i27++;
                        i22 = i29;
                    }
                    String string4 = sbX2.toString();
                    kotlin.jvm.internal.h.f(string4, "StringBuilder().apply(builderAction).toString()");
                    StringBuilder sb5 = new StringBuilder("Error while pushing ");
                    sb5.append(qVar);
                    sb5.append(". Not all arguments were provided. Missing ");
                    androidx.compose.foundation.text.o.z(i25, " int arguments (", string3, ") and ", sb5);
                    androidx.compose.foundation.text.o.D(i28, " object arguments (", string4, ").", sb5);
                    throw null;
                }
                this.j = -1;
                this.k = -1;
            }
            this.f10707l = 0;
        }
    }

    public final void d(boolean z10) {
        C0691n c0691n = this.f10699a;
        int i3 = z10 ? c0691n.f10788F.f11001i : c0691n.f10788F.f10999g;
        int i10 = i3 - this.f10703f;
        if (i10 < 0) {
            C0663c.u("Tried to seek backward");
            throw null;
        }
        if (i10 > 0) {
            E e10 = this.f10700b.f10698a;
            C0668d c0668d = C0668d.c;
            int i11 = c0668d.f10687b;
            e10.j(c0668d);
            p058e3.a.B(e10, 0, i10);
            int i12 = e10.f10696g;
            int i13 = c0668d.f10686a;
            if (i12 == E.b(e10, i13) && e10.f10697h == E.b(e10, i11)) {
                this.f10703f = i3;
                return;
            }
            StringBuilder sb2 = new StringBuilder();
            int i14 = 0;
            for (int i15 = 0; i15 < i13; i15++) {
                if (((1 << i15) & e10.f10696g) != 0) {
                    if (i14 > 0) {
                        sb2.append(", ");
                    }
                    sb2.append(c0668d.b(i15));
                    i14++;
                }
            }
            String string = sb2.toString();
            StringBuilder sbX = androidx.compose.foundation.text.o.x(string, "StringBuilder().apply(builderAction).toString()");
            int i16 = 0;
            for (int i17 = 0; i17 < i11; i17++) {
                if (((1 << i17) & e10.f10697h) != 0) {
                    if (i14 > 0) {
                        sbX.append(", ");
                    }
                    sbX.append(c0668d.c(i17));
                    i16++;
                }
            }
            String string2 = sbX.toString();
            kotlin.jvm.internal.h.f(string2, "StringBuilder().apply(builderAction).toString()");
            StringBuilder sb3 = new StringBuilder("Error while pushing ");
            sb3.append(c0668d);
            sb3.append(". Not all arguments were provided. Missing ");
            androidx.compose.foundation.text.o.z(i14, " int arguments (", string, ") and ", sb3);
            androidx.compose.foundation.text.o.D(i16, " object arguments (", string2, ").", sb3);
            throw null;
        }
    }

    public final void e(int i3, int i10) {
        if (i10 > 0) {
            if (!(i3 >= 0)) {
                C0663c.u("Invalid remove index " + i3);
                throw null;
            }
            if (this.f10706i == i3) {
                this.f10707l += i10;
                return;
            }
            c();
            this.f10706i = i3;
            this.f10707l = i10;
        }
    }
}
