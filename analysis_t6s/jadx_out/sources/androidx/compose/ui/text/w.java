package androidx.compose.ui.text;

import androidx.compose.ui.graphics.AbstractC0734q;
import androidx.compose.ui.graphics.C0737u;
import androidx.compose.ui.graphics.V;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long f12456a = G2.a.w(14);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f12457b = G2.a.w(0);
    public static final long c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final long f12458d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f12459e = 0;

    static {
        int i3 = C0737u.f11264g;
        c = C0737u.f11262e;
        f12458d = C0737u.f11260b;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0146  */
    /* JADX WARN: Code duplicated, block: B:101:0x0149  */
    /* JADX WARN: Code duplicated, block: B:103:0x014d  */
    /* JADX WARN: Code duplicated, block: B:106:0x0155  */
    /* JADX WARN: Code duplicated, block: B:107:0x015c  */
    /* JADX WARN: Code duplicated, block: B:109:0x0164  */
    /* JADX WARN: Code duplicated, block: B:111:0x0168  */
    /* JADX WARN: Code duplicated, block: B:114:0x016e  */
    /* JADX WARN: Code duplicated, block: B:115:0x0171  */
    /* JADX WARN: Code duplicated, block: B:119:0x017a  */
    /* JADX WARN: Code duplicated, block: B:121:0x017e  */
    /* JADX WARN: Code duplicated, block: B:123:0x0183  */
    /* JADX WARN: Code duplicated, block: B:126:0x018a  */
    /* JADX WARN: Code duplicated, block: B:128:0x018d  */
    /* JADX WARN: Code duplicated, block: B:129:0x0190  */
    /* JADX WARN: Code duplicated, block: B:79:0x010b  */
    /* JADX WARN: Code duplicated, block: B:7:0x0027 A[PHI: r10
  0x0027: PHI (r10v8 long) = 
  (r10v1 long)
  (r10v1 long)
  (r10v1 long)
  (r10v1 long)
  (r10v1 long)
  (r10v1 long)
  (r10v1 long)
  (r10v1 long)
  (r10v1 long)
  (r10v1 long)
  (r10v1 long)
  (r10v9 long)
 binds: [B:36:0x0088, B:48:0x00b2, B:45:0x00a8, B:42:0x009e, B:39:0x0094, B:34:0x007c, B:29:0x006f, B:25:0x005f, B:22:0x0059, B:19:0x004f, B:16:0x0045, B:5:0x0024] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:80:0x0110  */
    /* JADX WARN: Code duplicated, block: B:82:0x0116  */
    /* JADX WARN: Code duplicated, block: B:83:0x011d  */
    /* JADX WARN: Code duplicated, block: B:86:0x0127  */
    /* JADX WARN: Code duplicated, block: B:87:0x012a  */
    /* JADX WARN: Code duplicated, block: B:91:0x0132  */
    /* JADX WARN: Code duplicated, block: B:93:0x0136  */
    /* JADX WARN: Code duplicated, block: B:94:0x0139  */
    /* JADX WARN: Code duplicated, block: B:96:0x013d  */
    /* JADX WARN: Code duplicated, block: B:97:0x0140  */
    public static final v a(v vVar, long j, AbstractC0734q abstractC0734q, float f10, long j2, androidx.compose.ui.text.font.s sVar, androidx.compose.ui.text.font.p pVar, androidx.compose.ui.text.font.q qVar, androidx.compose.ui.text.font.k kVar, String str, long j3, androidx.compose.ui.text.style.a aVar, androidx.compose.ui.text.style.n nVar, S.b bVar, long j9, androidx.compose.ui.text.style.i iVar, V v3, q qVar2, G.f fVar) {
        long j10;
        androidx.compose.ui.text.style.n nVar2;
        long j11;
        q qVar3;
        G.f fVar2;
        androidx.compose.ui.text.style.m cVar;
        androidx.compose.ui.text.font.k kVar2;
        androidx.compose.ui.text.font.s sVar2;
        androidx.compose.ui.text.font.p pVar2;
        androidx.compose.ui.text.font.q qVar4;
        long j12;
        S.b bVar2;
        q qVar5;
        G.f fVar3;
        String str2 = str;
        androidx.compose.ui.text.style.a aVar2 = aVar;
        androidx.compose.ui.text.style.i iVar2 = iVar;
        V v8 = v3;
        if (!G2.a.B(j2)) {
            j10 = j2;
            if (!T.m.a(j10, vVar.f12444b)) {
                nVar2 = nVar;
                j11 = j9;
                qVar3 = qVar2;
                fVar2 = fVar;
            }
            if (abstractC0734q != null) {
                cVar = androidx.compose.ui.text.style.k.a(abstractC0734q, f10);
            } else if (j != C0737u.f11263f) {
                cVar = new androidx.compose.ui.text.style.c(j);
            } else {
                cVar = androidx.compose.ui.text.style.l.f12418a;
            }
            androidx.compose.ui.text.style.m mVarC = vVar.f12443a.c(cVar);
            if (kVar == null) {
                kVar2 = vVar.f12447f;
            } else {
                kVar2 = kVar;
            }
            if (G2.a.B(j10)) {
                j10 = vVar.f12444b;
            }
            if (sVar == null) {
                sVar2 = vVar.c;
            } else {
                sVar2 = sVar;
            }
            if (pVar == null) {
                pVar2 = vVar.f12445d;
            } else {
                pVar2 = pVar;
            }
            if (qVar == null) {
                qVar4 = vVar.f12446e;
            } else {
                qVar4 = qVar;
            }
            if (str2 == null) {
                str2 = vVar.f12448g;
            }
            if (G2.a.B(j3)) {
                j12 = vVar.f12449h;
            } else {
                j12 = j3;
            }
            if (aVar2 == null) {
                aVar2 = vVar.f12450i;
            }
            if (nVar2 == null) {
                nVar2 = vVar.j;
            }
            long j13 = j12;
            if (bVar == null) {
                bVar2 = vVar.k;
            } else {
                bVar2 = bVar;
            }
            if (j11 == C0737u.f11263f) {
                j11 = vVar.f12451l;
            }
            if (iVar2 == null) {
                iVar2 = vVar.f12452m;
            }
            if (v8 == null) {
                v8 = vVar.f12453n;
            }
            qVar5 = vVar.f12454o;
            if (qVar5 == null) {
                qVar5 = qVar3;
            }
            if (fVar2 == null) {
                fVar3 = vVar.f12455p;
            } else {
                fVar3 = fVar2;
            }
            return new v(mVarC, j10, sVar2, pVar2, qVar4, kVar2, str2, j13, aVar2, nVar2, bVar2, j11, iVar2, v8, qVar5, fVar3);
        }
        j10 = j2;
        if ((abstractC0734q != null || j == C0737u.f11263f || C0737u.c(j, vVar.f12443a.b())) && ((pVar == null || pVar.equals(vVar.f12445d)) && ((sVar == null || sVar.equals(vVar.c)) && ((kVar == null || kVar == vVar.f12447f) && (G2.a.B(j3) || T.m.a(j3, vVar.f12449h)))))) {
            if ((iVar2 == null || iVar2.equals(vVar.f12452m)) && kotlin.jvm.internal.h.b(abstractC0734q, vVar.f12443a.d()) && ((abstractC0734q == null || f10 == vVar.f12443a.a()) && ((qVar == null || qVar.equals(vVar.f12446e)) && ((str2 == null || str2.equals(vVar.f12448g)) && (aVar2 == null || aVar2.equals(vVar.f12450i)))))) {
                if (nVar != null) {
                    nVar2 = nVar;
                    if (nVar2.equals(vVar.j)) {
                    }
                } else {
                    nVar2 = nVar;
                }
                if (bVar == null || bVar.equals(vVar.k)) {
                    if (j9 != C0737u.f11263f) {
                        j11 = j9;
                        if (C0737u.c(j11, vVar.f12451l)) {
                        }
                    } else {
                        j11 = j9;
                    }
                    if (v8 == null || v8.equals(vVar.f12453n)) {
                        qVar3 = qVar2;
                        if (qVar3 == null || qVar3.equals(vVar.f12454o)) {
                            fVar2 = fVar;
                            if (fVar2 == null || fVar2.equals(vVar.f12455p)) {
                                return vVar;
                            }
                        }
                    }
                    fVar2 = fVar;
                }
                qVar3 = qVar2;
                fVar2 = fVar;
            } else {
                nVar2 = nVar;
            }
            j11 = j9;
            qVar3 = qVar2;
            fVar2 = fVar;
        } else {
            nVar2 = nVar;
            j11 = j9;
            qVar3 = qVar2;
            fVar2 = fVar;
        }
        if (abstractC0734q != null) {
            cVar = androidx.compose.ui.text.style.k.a(abstractC0734q, f10);
        } else if (j != C0737u.f11263f) {
            cVar = new androidx.compose.ui.text.style.c(j);
        } else {
            cVar = androidx.compose.ui.text.style.l.f12418a;
        }
        androidx.compose.ui.text.style.m mVarC2 = vVar.f12443a.c(cVar);
        if (kVar == null) {
            kVar2 = vVar.f12447f;
        } else {
            kVar2 = kVar;
        }
        if (G2.a.B(j10)) {
            j10 = vVar.f12444b;
        }
        if (sVar == null) {
            sVar2 = vVar.c;
        } else {
            sVar2 = sVar;
        }
        if (pVar == null) {
            pVar2 = vVar.f12445d;
        } else {
            pVar2 = pVar;
        }
        if (qVar == null) {
            qVar4 = vVar.f12446e;
        } else {
            qVar4 = qVar;
        }
        if (str2 == null) {
            str2 = vVar.f12448g;
        }
        if (G2.a.B(j3)) {
            j12 = j3;
        } else {
            j12 = vVar.f12449h;
        }
        if (aVar2 == null) {
            aVar2 = vVar.f12450i;
        }
        if (nVar2 == null) {
            nVar2 = vVar.j;
        }
        long j14 = j12;
        if (bVar == null) {
            bVar2 = vVar.k;
        } else {
            bVar2 = bVar;
        }
        if (j11 == C0737u.f11263f) {
            j11 = vVar.f12451l;
        }
        if (iVar2 == null) {
            iVar2 = vVar.f12452m;
        }
        if (v8 == null) {
            v8 = vVar.f12453n;
        }
        qVar5 = vVar.f12454o;
        if (qVar5 == null) {
            qVar5 = qVar3;
        }
        if (fVar2 == null) {
            fVar3 = vVar.f12455p;
        } else {
            fVar3 = fVar2;
        }
        return new v(mVarC2, j10, sVar2, pVar2, qVar4, kVar2, str2, j14, aVar2, nVar2, bVar2, j11, iVar2, v8, qVar5, fVar3);
    }

    public static final Object b(float f10, Object obj, Object obj2) {
        return ((double) f10) < 0.5d ? obj : obj2;
    }

    public static final long c(long j, long j2, float f10) {
        if (G2.a.B(j) || G2.a.B(j2)) {
            return ((T.m) b(f10, new T.m(j), new T.m(j2))).f4799a;
        }
        if (G2.a.B(j) || G2.a.B(j2)) {
            throw new IllegalArgumentException("Cannot perform operation for Unspecified type.");
        }
        if (T.n.a(T.m.b(j), T.m.b(j2))) {
            return G2.a.F(ve.a.K(T.m.c(j), T.m.c(j2), f10), 1095216660480L & j);
        }
        throw new IllegalArgumentException(("Cannot perform operation for " + ((Object) T.n.b(T.m.b(j))) + " and " + ((Object) T.n.b(T.m.b(j2)))).toString());
    }
}
