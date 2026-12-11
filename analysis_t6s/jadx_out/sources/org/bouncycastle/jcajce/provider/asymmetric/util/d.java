package org.bouncycastle.jcajce.provider.asymmetric.util;

import Cd.f;
import Cd.i;
import Cd.j;
import Id.m;
import Qd.g;
import Qd.q;
import java.math.BigInteger;
import java.security.spec.ECField;
import java.security.spec.ECFieldF2m;
import java.security.spec.ECFieldFp;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPoint;
import java.security.spec.EllipticCurve;
import java.util.Collections;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import org.bouncycastle.util.h;
import p130jd.AbstractC1918m;
import p130jd.AbstractC1924t;
import p130jd.AbstractC1927w;
import p130jd.C1922q;

/* JADX INFO: loaded from: classes5.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashMap f36550a = new HashMap();

    static {
        j jVar;
        j jVar2;
        j jVar3;
        j jVar4;
        j jVar5;
        j jVar6;
        Enumeration enumerationElements = Ed.b.f1427e.elements();
        while (enumerationElements.hasMoreElements()) {
            String str = (String) enumerationElements.nextElement();
            C1922q c1922q = (C1922q) f.f743a.get(h.c(str));
            i iVarB = null;
            i iVarB2 = (c1922q == null || (jVar6 = (j) f.f744b.get(c1922q)) == null) ? null : jVar6.b();
            if (iVarB2 == null) {
                C1922q c1922q2 = (C1922q) p274wd.e.f38272a.get(h.c(str));
                iVarB2 = (c1922q2 == null || (jVar5 = (j) p274wd.e.f38273b.get(c1922q2)) == null) ? null : jVar5.b();
            }
            if (iVarB2 == null) {
                C1922q c1922q3 = (C1922q) p238sd.a.f37698a.get(h.e(str));
                iVarB2 = (c1922q3 == null || (jVar4 = (j) p274wd.e.f38273b.get(c1922q3)) == null) ? null : jVar4.b();
            }
            if (iVarB2 == null) {
                C1922q c1922q4 = (C1922q) p284xd.a.f38483a.get(h.c(str));
                iVarB2 = (c1922q4 == null || (jVar3 = (j) p284xd.a.f38484b.get(c1922q4)) == null) ? null : jVar3.b();
            }
            if (iVarB2 == null) {
                C1922q c1922q5 = (C1922q) p141kd.a.f33818a.get(h.c(str));
                iVarB2 = (c1922q5 == null || (jVar2 = (j) p141kd.a.f33819b.get(c1922q5)) == null) ? null : jVar2.b();
            }
            if (iVarB2 == null) {
                C1922q c1922q6 = (C1922q) p178nd.b.f36191a.get(str);
                iVarB2 = c1922q6 == null ? null : p178nd.b.b(c1922q6);
            }
            if (iVarB2 == null) {
                C1922q c1922q7 = (C1922q) p202pd.a.f37321a.get(h.c(str));
                if (c1922q7 != null && (jVar = (j) p202pd.a.f37322b.get(c1922q7)) != null) {
                    iVarB = jVar.b();
                }
            } else {
                iVarB = iVarB2;
            }
            if (iVarB != null) {
                f36550a.put(iVarB.f750b, Ed.b.d(str).f750b);
            }
        }
        Qd.h hVar = Ed.b.d("Curve25519").f750b;
        f36550a.put(new g(hVar.f4338a.b(), hVar.f4339b.w(), hVar.c.w(), hVar.f4340d, hVar.f4341e), hVar);
    }

    public static Qd.h a(EllipticCurve ellipticCurve) {
        int i3;
        ECField field = ellipticCurve.getField();
        BigInteger a2 = ellipticCurve.getA();
        BigInteger b10 = ellipticCurve.getB();
        if (field instanceof ECFieldFp) {
            g gVar = new g(((ECFieldFp) field).getP(), a2, b10, null, null);
            HashMap map = f36550a;
            return map.containsKey(gVar) ? (Qd.h) map.get(gVar) : gVar;
        }
        ECFieldF2m eCFieldF2m = (ECFieldF2m) field;
        int m2 = eCFieldF2m.getM();
        int[] midTermsOfReductionPolynomial = eCFieldF2m.getMidTermsOfReductionPolynomial();
        int[] iArr = new int[3];
        if (midTermsOfReductionPolynomial.length == 1) {
            iArr[0] = midTermsOfReductionPolynomial[0];
        } else {
            if (midTermsOfReductionPolynomial.length != 3) {
                throw new IllegalArgumentException("Only Trinomials and pentanomials supported");
            }
            int i10 = midTermsOfReductionPolynomial[0];
            int i11 = midTermsOfReductionPolynomial[1];
            if (i10 >= i11 || i10 >= (i3 = midTermsOfReductionPolynomial[2])) {
                int i12 = midTermsOfReductionPolynomial[2];
                if (i11 < i12) {
                    iArr[0] = i11;
                    int i13 = midTermsOfReductionPolynomial[0];
                    if (i13 < i12) {
                        iArr[1] = i13;
                        iArr[2] = i12;
                    } else {
                        iArr[1] = i12;
                        iArr[2] = i13;
                    }
                } else {
                    iArr[0] = i12;
                    int i14 = midTermsOfReductionPolynomial[0];
                    if (i14 < i11) {
                        iArr[1] = i14;
                        iArr[2] = midTermsOfReductionPolynomial[1];
                    } else {
                        iArr[1] = i11;
                        iArr[2] = i14;
                    }
                }
            } else {
                iArr[0] = i10;
                if (i11 < i3) {
                    iArr[1] = i11;
                    iArr[2] = i3;
                } else {
                    iArr[1] = i3;
                    iArr[2] = midTermsOfReductionPolynomial[1];
                }
            }
        }
        return new Qd.f(m2, iArr[0], iArr[1], iArr[2], a2, b10);
    }

    public static EllipticCurve b(Qd.h hVar) {
        ECField eCFieldF2m;
        Xd.a aVar = hVar.f4338a;
        if (aVar.a() == 1) {
            eCFieldF2m = new ECFieldFp(aVar.b());
        } else {
            int[] iArr = ((Xd.d) aVar).f5773b.f5771a;
            int[] iArr2 = iArr == null ? null : (int[]) iArr.clone();
            int length = iArr2.length;
            int i3 = length - 1;
            int i10 = length - 2;
            if (i10 < 0) {
                StringBuffer stringBuffer = new StringBuffer(1);
                stringBuffer.append(" > ");
                stringBuffer.append(i3);
                throw new IllegalArgumentException(stringBuffer.toString());
            }
            int[] iArr3 = new int[i10];
            System.arraycopy(iArr2, 1, iArr3, 0, Math.min(iArr2.length - 1, i10));
            int i11 = length - 3;
            for (int i12 = 0; i12 < i11; i12++) {
                int i13 = iArr3[i12];
                iArr3[i12] = iArr3[i11];
                iArr3[i11] = i13;
                i11--;
            }
            eCFieldF2m = new ECFieldF2m(iArr[iArr.length - 1], iArr3);
        }
        return new EllipticCurve(eCFieldF2m, hVar.f4339b.w(), hVar.c.w(), null);
    }

    public static q c(Qd.h hVar, ECPoint eCPoint) {
        return hVar.c(eCPoint.getAffineX(), eCPoint.getAffineY());
    }

    public static q d(ECParameterSpec eCParameterSpec, ECPoint eCPoint) {
        return c(a(eCParameterSpec.getCurve()), eCPoint);
    }

    public static ECPoint e(q qVar) {
        q qVarO = qVar.o();
        qVarO.b();
        return new ECPoint(qVarO.f4354b.w(), qVarO.e().w());
    }

    public static Pd.d f(ECParameterSpec eCParameterSpec) {
        Qd.h hVarA = a(eCParameterSpec.getCurve());
        q qVarC = c(hVarA, eCParameterSpec.getGenerator());
        BigInteger order = eCParameterSpec.getOrder();
        BigInteger bigIntegerValueOf = BigInteger.valueOf(eCParameterSpec.getCofactor());
        byte[] seed = eCParameterSpec.getCurve().getSeed();
        return eCParameterSpec instanceof Pd.c ? new Pd.b(((Pd.c) eCParameterSpec).f4114a, hVarA, qVarC, order, bigIntegerValueOf, seed) : new Pd.d(hVarA, qVarC, order, bigIntegerValueOf, seed);
    }

    public static ECParameterSpec g(EllipticCurve ellipticCurve, Pd.d dVar) {
        ECPoint eCPointE = e(dVar.c);
        return dVar instanceof Pd.b ? new Pd.c(((Pd.b) dVar).f4113f, ellipticCurve, eCPointE, dVar.f4117d, dVar.f4118e) : new ECParameterSpec(ellipticCurve, eCPointE, dVar.f4117d, dVar.f4118e.intValue());
    }

    public static ECParameterSpec h(Cd.g gVar, Qd.h hVar) {
        AbstractC1924t abstractC1924t = gVar.f745a;
        if (abstractC1924t instanceof C1922q) {
            C1922q c1922q = (C1922q) abstractC1924t;
            i iVarR = G2.a.r(c1922q);
            if (iVarR == null) {
                Map mapUnmodifiableMap = Collections.unmodifiableMap(((org.bouncycastle.jce.provider.a) BouncyCastleProvider.CONFIGURATION).f36579f);
                if (!mapUnmodifiableMap.isEmpty()) {
                    iVarR = (i) mapUnmodifiableMap.get(c1922q);
                }
            }
            org.bouncycastle.util.d.b(iVarR.f753f);
            return new Pd.c(G2.a.p(c1922q), b(hVar), e(iVarR.c.h()), iVarR.f751d, iVarR.f752e);
        }
        if (abstractC1924t instanceof AbstractC1918m) {
            return null;
        }
        AbstractC1927w abstractC1927wU = AbstractC1927w.u(abstractC1924t);
        if (abstractC1927wU.size() <= 3) {
            p178nd.e eVarH = p178nd.e.h(abstractC1927wU);
            Pd.b bVarW = R5.a.w(p178nd.b.c(eVarH.f36197a));
            return new Pd.c(p178nd.b.c(eVarH.f36197a), b(bVarW.f4115a), e(bVarW.c), bVarW.f4117d, bVarW.f4118e);
        }
        i iVarH = i.h(abstractC1927wU);
        org.bouncycastle.util.d.b(iVarH.f753f);
        EllipticCurve ellipticCurveB = b(hVar);
        return iVarH.f752e != null ? new ECParameterSpec(ellipticCurveB, e(iVarH.c.h()), iVarH.f751d, iVarH.f752e.intValue()) : new ECParameterSpec(ellipticCurveB, e(iVarH.c.h()), iVarH.f751d, 1);
    }

    public static Qd.h i(Ld.a aVar, Cd.g gVar) {
        org.bouncycastle.jce.provider.a aVar2 = (org.bouncycastle.jce.provider.a) aVar;
        Set setUnmodifiableSet = Collections.unmodifiableSet(aVar2.f36578e);
        AbstractC1924t abstractC1924t = gVar.f745a;
        if (!(abstractC1924t instanceof C1922q)) {
            if (abstractC1924t instanceof AbstractC1918m) {
                return aVar2.a().f4115a;
            }
            AbstractC1927w abstractC1927wU = AbstractC1927w.u(abstractC1924t);
            if (setUnmodifiableSet.isEmpty()) {
                return abstractC1927wU.size() > 3 ? i.h(abstractC1927wU).f750b : p178nd.b.b(C1922q.v(abstractC1927wU.v(0))).f750b;
            }
            throw new IllegalStateException("encoded parameters not acceptable");
        }
        C1922q c1922qV = C1922q.v(abstractC1924t);
        if (!setUnmodifiableSet.isEmpty() && !setUnmodifiableSet.contains(c1922qV)) {
            throw new IllegalStateException("named curve not acceptable");
        }
        i iVarR = G2.a.r(c1922qV);
        if (iVarR == null) {
            iVarR = (i) Collections.unmodifiableMap(aVar2.f36579f).get(c1922qV);
        }
        return iVarR.f750b;
    }

    public static m j(Ld.a aVar, ECParameterSpec eCParameterSpec) {
        if (eCParameterSpec != null) {
            return G2.a.q(aVar, f(eCParameterSpec));
        }
        Pd.d dVarA = ((org.bouncycastle.jce.provider.a) aVar).a();
        return new m(dVarA.f4115a, dVarA.c, dVarA.f4117d, dVarA.f4118e, dVarA.f4116b);
    }
}
