package androidx.compose.runtime;

import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;

/* JADX INFO: renamed from: androidx.compose.runtime.k0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0686k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f10769a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f10770b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f10771d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final androidx.collection.p f10772e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Lazy f10773f;

    public C0686k0(int i3, ArrayList arrayList) {
        this.f10769a = arrayList;
        this.f10770b = i3;
        if (i3 < 0) {
            C0663c.T("Invalid start index");
            throw null;
        }
        this.f10771d = new ArrayList();
        androidx.collection.p pVar = new androidx.collection.p();
        int size = arrayList.size();
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            O o3 = (O) this.f10769a.get(i11);
            int i12 = o3.c;
            int i13 = o3.f10656d;
            pVar.d(i12, new J(i11, i10, i13));
            i10 += i13;
        }
        this.f10772e = pVar;
        this.f10773f = kotlin.d.b(new p051dc.a() { // from class: androidx.compose.runtime.Pending$keyMap$2
            {
                super(0);
            }

            @Override // p051dc.a
            public /* synthetic */ Object invoke() {
                return new C0660a0(m278invokeSAeQiB4());
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r5v2, types: [androidx.compose.runtime.O, java.lang.Object] */
            /* JADX WARN: Type inference failed for: r5v3 */
            /* JADX WARN: Type inference failed for: r5v5, types: [java.util.ArrayList] */
            /* JADX WARN: Type inference failed for: r5v6 */
            /* JADX WARN: Type inference failed for: r6v3, types: [java.lang.Object[]] */
            /* JADX WARN: Type inference failed for: r6v4, types: [java.lang.Object[]] */
            /* JADX INFO: renamed from: invoke-SAeQiB4, reason: not valid java name */
            public final androidx.collection.t m278invokeSAeQiB4() {
                androidx.collection.t tVar = new androidx.collection.t(this.this$0.f10769a.size());
                C0686k0 c0686k0 = this.this$0;
                int size2 = c0686k0.f10769a.size();
                for (int i14 = 0; i14 < size2; i14++) {
                    ?? D2 = (O) c0686k0.f10769a.get(i14);
                    Object obj = D2.f10655b;
                    int i15 = D2.f10654a;
                    Object n6 = obj != null ? new N(Integer.valueOf(i15), D2.f10655b) : Integer.valueOf(i15);
                    int iE = tVar.e(n6);
                    boolean z10 = iE < 0;
                    Object obj2 = z10 ? null : tVar.c[iE];
                    if (obj2 != null) {
                        if (!(obj2 instanceof List) || ((obj2 instanceof p065ec.a) && !(obj2 instanceof p065ec.c))) {
                            D2 = kotlin.collections.t.d0(obj2, D2);
                        } else {
                            List listB = kotlin.jvm.internal.n.b(obj2);
                            listB.add(D2);
                            D2 = listB;
                        }
                    }
                    if (z10) {
                        int i16 = ~iE;
                        tVar.f8094b[i16] = n6;
                        tVar.c[i16] = D2;
                    } else {
                        tVar.c[iE] = D2;
                    }
                }
                return tVar;
            }
        });
    }

    public final boolean a(int i3, int i10) {
        int i11;
        androidx.collection.p pVar = this.f10772e;
        J j = (J) pVar.b(i3);
        if (j == null) {
            return false;
        }
        int i12 = j.f10639b;
        int i13 = i10 - j.c;
        j.c = i10;
        if (i13 == 0) {
            return true;
        }
        Object[] objArr = pVar.c;
        long[] jArr = pVar.f8072a;
        int length = jArr.length - 2;
        if (length < 0) {
            return true;
        }
        int i14 = 0;
        while (true) {
            long j2 = jArr[i14];
            if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i15 = 8 - ((~(i14 - length)) >>> 31);
                for (int i16 = 0; i16 < i15; i16++) {
                    if ((255 & j2) < 128) {
                        J j3 = (J) objArr[(i14 << 3) + i16];
                        if (j3.f10639b >= i12 && !j3.equals(j) && (i11 = j3.f10639b + i13) >= 0) {
                            j3.f10639b = i11;
                        }
                    }
                    j2 >>= 8;
                }
                if (i15 != 8) {
                    return true;
                }
            }
            if (i14 == length) {
                return true;
            }
            i14++;
        }
    }
}
