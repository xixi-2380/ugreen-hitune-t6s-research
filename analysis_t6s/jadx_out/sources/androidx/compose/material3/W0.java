package androidx.compose.material3;

import androidx.compose.ui.unit.LayoutDirection;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class W0 implements androidx.compose.ui.window.r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f10050a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final T.b f10051b;
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Lambda f10052d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C0556e f10053e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C0556e f10054f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final S3 f10055g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final S3 f10056h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final C0561f f10057i;
    public final C0561f j;
    public final C0561f k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final T3 f10058l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final T3 f10059m;

    /* JADX WARN: Multi-variable type inference failed */
    public W0(long j, T.b bVar, Function2 function2) {
        int iL = bVar.L(K1.f9924a);
        this.f10050a = j;
        this.f10051b = bVar;
        this.c = iL;
        this.f10052d = (Lambda) function2;
        int iL2 = bVar.L(T.f.a(j));
        androidx.compose.ui.g gVar = androidx.compose.ui.b.f11025l;
        this.f10053e = new C0556e(gVar, gVar, iL2);
        androidx.compose.ui.g gVar2 = androidx.compose.ui.b.f11027n;
        this.f10054f = new C0556e(gVar2, gVar2, iL2);
        this.f10055g = new S3(androidx.compose.ui.a.f11015a);
        this.f10056h = new S3(androidx.compose.ui.a.f11016b);
        int iL3 = bVar.L(T.f.b(j));
        androidx.compose.ui.h hVar = androidx.compose.ui.b.f11024i;
        androidx.compose.ui.h hVar2 = androidx.compose.ui.b.k;
        this.f10057i = new C0561f(hVar, hVar2, iL3);
        this.j = new C0561f(hVar2, hVar, iL3);
        this.k = new C0561f(androidx.compose.ui.b.j, hVar, iL3);
        this.f10058l = new T3(hVar, iL);
        this.f10059m = new T3(hVar2, iL);
    }

    /* JADX WARN: Type inference failed for: r1v15, types: [kotlin.jvm.functions.Function2, kotlin.jvm.internal.Lambda] */
    @Override // androidx.compose.ui.window.r
    public final long a(T.j jVar, long j, LayoutDirection layoutDirection, long j2) {
        Object obj;
        char c;
        int i3;
        Object obj2;
        char c10 = 2;
        int iA = (jVar.a() / 2) + jVar.f4793a;
        int i10 = jVar.f4794b;
        int i11 = jVar.f4795d;
        long jK = ve.a.k(iA, ((i11 - i10) / 2) + i10);
        int i12 = T.i.c;
        int i13 = (int) (j >> 32);
        char c11 = 3;
        int i14 = 0;
        List listB0 = kotlin.collections.t.b0(this.f10053e, this.f10054f, ((int) (jK >> 32)) < i13 / 2 ? this.f10055g : this.f10056h);
        ArrayList arrayList = new ArrayList(listB0.size());
        int i15 = 0;
        for (int size = listB0.size(); i15 < size; size = size) {
            int i16 = i10;
            ArrayList arrayList2 = arrayList;
            arrayList2.add(Integer.valueOf(((L1) listB0.get(i15)).a(jVar, j, (int) (j2 >> 32), layoutDirection)));
            i15++;
            listB0 = listB0;
            arrayList = arrayList2;
            c10 = c10;
            i10 = i16;
        }
        char c12 = c10;
        int i17 = i10;
        ArrayList arrayList3 = arrayList;
        int size2 = arrayList3.size();
        int i18 = 0;
        while (true) {
            obj = null;
            if (i18 >= size2) {
                c = c11;
                i3 = i14;
                obj2 = null;
                break;
            }
            obj2 = arrayList3.get(i18);
            int iIntValue = ((Number) obj2).intValue();
            c = c11;
            i3 = i14;
            if (iIntValue >= 0 && iIntValue + ((int) (j2 >> 32)) <= i13) {
                break;
            }
            i18++;
            c11 = c;
            i14 = i3;
        }
        Integer num = (Integer) obj2;
        int iIntValue2 = num != null ? num.intValue() : ((Number) kotlin.collections.s.K0(arrayList3)).intValue();
        long jK2 = ve.a.k((jVar.a() / 2) + jVar.f4793a, ((i11 - i17) / 2) + i17);
        long j3 = 4294967295L;
        int i19 = (int) (jK2 & 4294967295L);
        int i20 = (int) (j & 4294967295L);
        T3 t3 = i19 < i20 / 2 ? this.f10058l : this.f10059m;
        M1[] m1Arr = new M1[4];
        m1Arr[i3] = this.f10057i;
        m1Arr[1] = this.j;
        m1Arr[c12] = this.k;
        m1Arr[c] = t3;
        List listB1 = kotlin.collections.t.b0(m1Arr);
        ArrayList arrayList4 = new ArrayList(listB1.size());
        int size3 = listB1.size();
        int i21 = i3;
        while (i21 < size3) {
            long j9 = j3;
            arrayList4.add(Integer.valueOf(((M1) listB1.get(i21)).a(jVar, j, (int) (j2 & j9))));
            i21++;
            j3 = j9;
        }
        long j10 = j3;
        int size4 = arrayList4.size();
        for (int i22 = i3; i22 < size4; i22++) {
            Object obj3 = arrayList4.get(i22);
            int iIntValue3 = ((Number) obj3).intValue();
            int i23 = this.c;
            if (iIntValue3 >= i23 && iIntValue3 + ((int) (j2 & j10)) <= i20 - i23) {
                obj = obj3;
                break;
            }
        }
        Integer num2 = (Integer) obj;
        long jK3 = ve.a.k(iIntValue2, num2 != null ? num2.intValue() : ((Number) kotlin.collections.s.K0(arrayList4)).intValue());
        this.f10052d.invoke(jVar, p289y3.a.a(jK3, j2));
        return jK3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof W0)) {
            return false;
        }
        W0 w3 = (W0) obj;
        long j = w3.f10050a;
        int i3 = T.f.f4785d;
        return this.f10050a == j && kotlin.jvm.internal.h.b(this.f10051b, w3.f10051b) && this.c == w3.c && kotlin.jvm.internal.h.b(this.f10052d, w3.f10052d);
    }

    public final int hashCode() {
        int i3 = T.f.f4785d;
        return this.f10052d.hashCode() + androidx.compose.foundation.text.o.c(this.c, (this.f10051b.hashCode() + (Long.hashCode(this.f10050a) * 31)) * 31, 31);
    }

    public final String toString() {
        return "DropdownMenuPositionProvider(contentOffset=" + ((Object) T.f.c(this.f10050a)) + ", density=" + this.f10051b + ", verticalMargin=" + this.c + ", onPositionCalculated=" + this.f10052d + ')';
    }
}
