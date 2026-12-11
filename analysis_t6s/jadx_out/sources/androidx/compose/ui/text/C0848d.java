package androidx.compose.ui.text;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: androidx.compose.ui.text.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0848d implements Appendable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final StringBuilder f12231a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f12232b;
    public final ArrayList c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f12233d;

    public C0848d() {
        this.f12231a = new StringBuilder(16);
        this.f12232b = new ArrayList();
        this.c = new ArrayList();
        this.f12233d = new ArrayList();
        new ArrayList();
    }

    public final void a(v vVar, int i3, int i10) {
        this.f12232b.add(new C0847c(vVar, i3, i10));
    }

    @Override // java.lang.Appendable
    public final Appendable append(CharSequence charSequence) {
        if (charSequence instanceof f) {
            b((f) charSequence);
            return this;
        }
        this.f12231a.append(charSequence);
        return this;
    }

    public final void b(f fVar) {
        StringBuilder sb2 = this.f12231a;
        int length = sb2.length();
        sb2.append(fVar.f12237a);
        List list = fVar.f12238b;
        if (list != null) {
            int size = list.size();
            for (int i3 = 0; i3 < size; i3++) {
                C0849e c0849e = (C0849e) list.get(i3);
                a((v) c0849e.f12234a, c0849e.f12235b + length, c0849e.c + length);
            }
        }
        List list2 = fVar.c;
        if (list2 != null) {
            int size2 = list2.size();
            for (int i10 = 0; i10 < size2; i10++) {
                C0849e c0849e2 = (C0849e) list2.get(i10);
                this.c.add(new C0847c((n) c0849e2.f12234a, c0849e2.f12235b + length, c0849e2.c + length));
            }
        }
        List list3 = fVar.f12239d;
        if (list3 != null) {
            int size3 = list3.size();
            for (int i11 = 0; i11 < size3; i11++) {
                C0849e c0849e3 = (C0849e) list3.get(i11);
                this.f12233d.add(new C0847c(c0849e3.f12235b + length, c0849e3.c + length, c0849e3.f12236d, c0849e3.f12234a));
            }
        }
    }

    public final f c() {
        StringBuilder sb2 = this.f12231a;
        String string = sb2.toString();
        ArrayList arrayList = this.f12232b;
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            arrayList2.add(((C0847c) arrayList.get(i3)).a(sb2.length()));
        }
        if (arrayList2.isEmpty()) {
            arrayList2 = null;
        }
        ArrayList arrayList3 = this.c;
        ArrayList arrayList4 = new ArrayList(arrayList3.size());
        int size2 = arrayList3.size();
        for (int i10 = 0; i10 < size2; i10++) {
            arrayList4.add(((C0847c) arrayList3.get(i10)).a(sb2.length()));
        }
        if (arrayList4.isEmpty()) {
            arrayList4 = null;
        }
        ArrayList arrayList5 = this.f12233d;
        ArrayList arrayList6 = new ArrayList(arrayList5.size());
        int size3 = arrayList5.size();
        for (int i11 = 0; i11 < size3; i11++) {
            arrayList6.add(((C0847c) arrayList5.get(i11)).a(sb2.length()));
        }
        return new f(string, arrayList2, arrayList4, arrayList6.isEmpty() ? null : arrayList6);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r13v4, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v10, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v11, types: [java.util.ArrayList] */
    @Override // java.lang.Appendable
    public final Appendable append(CharSequence charSequence, int i3, int i10) {
        ?? arrayList;
        ?? arrayList2;
        boolean z10 = charSequence instanceof f;
        ?? r3 = this.f12231a;
        if (z10) {
            f fVar = (f) charSequence;
            int length = r3.length();
            String str = fVar.f12237a;
            r3.append(str, i3, i10);
            List listB = g.b(fVar, i3, i10);
            if (listB != null) {
                int size = listB.size();
                for (int i11 = 0; i11 < size; i11++) {
                    C0849e c0849e = (C0849e) listB.get(i11);
                    a((v) c0849e.f12234a, c0849e.f12235b + length, c0849e.c + length);
                }
            }
            ?? r5 = 0;
            r5 = 0;
            if (i3 == i10 || (arrayList = fVar.c) == 0) {
                arrayList = 0;
            } else if (i3 != 0 || i10 < str.length()) {
                ArrayList arrayList3 = new ArrayList(arrayList.size());
                int size2 = arrayList.size();
                for (int i12 = 0; i12 < size2; i12++) {
                    Object obj = arrayList.get(i12);
                    C0849e c0849e2 = (C0849e) obj;
                    if (g.c(i3, i10, c0849e2.f12235b, c0849e2.c)) {
                        arrayList3.add(obj);
                    }
                }
                arrayList = new ArrayList(arrayList3.size());
                int size3 = arrayList3.size();
                for (int i13 = 0; i13 < size3; i13++) {
                    C0849e c0849e3 = (C0849e) arrayList3.get(i13);
                    arrayList.add(new C0849e(c0849e3.f12234a, p000a.a.p(c0849e3.f12235b, i3, i10) - i3, p000a.a.p(c0849e3.c, i3, i10) - i3));
                }
            }
            if (arrayList != 0) {
                int size4 = arrayList.size();
                for (int i14 = 0; i14 < size4; i14++) {
                    C0849e c0849e4 = (C0849e) arrayList.get(i14);
                    this.c.add(new C0847c((n) c0849e4.f12234a, c0849e4.f12235b + length, c0849e4.c + length));
                }
            }
            if (i3 != i10 && (arrayList2 = fVar.f12239d) != 0) {
                if (i3 != 0 || i10 < str.length()) {
                    ArrayList arrayList4 = new ArrayList(arrayList2.size());
                    int size5 = arrayList2.size();
                    for (int i15 = 0; i15 < size5; i15++) {
                        Object obj2 = arrayList2.get(i15);
                        C0849e c0849e5 = (C0849e) obj2;
                        if (g.c(i3, i10, c0849e5.f12235b, c0849e5.c)) {
                            arrayList4.add(obj2);
                        }
                    }
                    arrayList2 = new ArrayList(arrayList4.size());
                    int size6 = arrayList4.size();
                    for (int i16 = 0; i16 < size6; i16++) {
                        C0849e c0849e6 = (C0849e) arrayList4.get(i16);
                        arrayList2.add(new C0849e(p000a.a.p(c0849e6.f12235b, i3, i10) - i3, p000a.a.p(c0849e6.c, i3, i10) - i3, c0849e6.f12236d, c0849e6.f12234a));
                    }
                }
                r5 = arrayList2;
            }
            if (r5 != 0) {
                int size7 = r5.size();
                for (int i17 = 0; i17 < size7; i17++) {
                    C0849e c0849e7 = (C0849e) r5.get(i17);
                    this.f12233d.add(new C0847c(c0849e7.f12235b + length, c0849e7.c + length, c0849e7.f12236d, c0849e7.f12234a));
                }
            }
            return this;
        }
        r3.append(charSequence, i3, i10);
        return this;
    }

    public C0848d(f fVar) {
        this();
        b(fVar);
    }

    @Override // java.lang.Appendable
    public final Appendable append(char c) {
        this.f12231a.append(c);
        return this;
    }
}
