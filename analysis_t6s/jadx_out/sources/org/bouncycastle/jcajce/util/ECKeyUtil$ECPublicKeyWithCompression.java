package org.bouncycastle.jcajce.util;

import Bd.g;
import Cd.i;
import Cd.j;
import Qd.h;
import Qd.q;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPoint;
import p130jd.AbstractC1918m;
import p130jd.AbstractC1924t;
import p130jd.C1913h;
import p130jd.C1922q;
import p130jd.P;
import p130jd.Y;
import p130jd.b0;
import p130jd.r;

/* JADX INFO: loaded from: classes5.dex */
class ECKeyUtil$ECPublicKeyWithCompression implements ECPublicKey {
    private final ECPublicKey ecPublicKey;

    public ECKeyUtil$ECPublicKeyWithCompression(ECPublicKey eCPublicKey) {
        this.ecPublicKey = eCPublicKey;
    }

    @Override // java.security.Key
    public String getAlgorithm() {
        return this.ecPublicKey.getAlgorithm();
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        h hVar;
        g gVarH = g.h(this.ecPublicKey.getEncoded());
        AbstractC1924t abstractC1924t = Cd.g.h(gVarH.f500a.f491b).f745a;
        if (abstractC1924t instanceof C1922q) {
            C1922q c1922q = (C1922q) abstractC1924t;
            j jVar = (j) Ed.b.c.get(c1922q);
            i iVarB = jVar == null ? null : jVar.b();
            if (iVarB == null) {
                iVarB = p195p6.a.u(c1922q);
            }
            hVar = iVarB.f750b;
        } else {
            if (abstractC1924t instanceof AbstractC1918m) {
                throw new IllegalStateException("unable to identify implictlyCA");
            }
            hVar = i.h(abstractC1924t).f750b;
        }
        q qVarE = hVar.e(gVarH.f501b.v());
        qVarE.o();
        r rVarS = r.s(new Y(qVarE.h(true)));
        try {
            Bd.a aVar = gVarH.f500a;
            P p3 = new P(rVarS.f33694a, 0);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            C1913h c1913h = new C1913h(2);
            c1913h.a(aVar);
            c1913h.a(p3);
            b0 b0Var = new b0(c1913h, 0);
            b0Var.f33656d = -1;
            b0Var.i(new p082g1.a(byteArrayOutputStream, 10), true);
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e10) {
            throw new IllegalStateException("unable to encode EC public key: " + e10.getMessage());
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return this.ecPublicKey.getFormat();
    }

    @Override // java.security.interfaces.ECKey
    public ECParameterSpec getParams() {
        return this.ecPublicKey.getParams();
    }

    @Override // java.security.interfaces.ECPublicKey
    public ECPoint getW() {
        return this.ecPublicKey.getW();
    }
}
