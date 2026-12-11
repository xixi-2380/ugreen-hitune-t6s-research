package org.bouncycastle.pqc.jcajce.provider.mceliece;

import Id.AbstractC0230b;
import Zd.e;
import androidx.compose.foundation.text.o;
import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.security.PublicKey;
import org.bouncycastle.crypto.b;
import p025be.c;
import p130jd.C1913h;
import p130jd.C1917l;
import p130jd.P;
import p130jd.Y;
import p130jd.b0;
import re.a;

/* JADX INFO: loaded from: classes5.dex */
public class BCMcElieceCCA2PublicKey implements b, PublicKey {
    private static final long serialVersionUID = 1;
    private c params;

    public BCMcElieceCCA2PublicKey(c cVar) {
        this.params = cVar;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof BCMcElieceCCA2PublicKey)) {
            BCMcElieceCCA2PublicKey bCMcElieceCCA2PublicKey = (BCMcElieceCCA2PublicKey) obj;
            if (this.params.c == bCMcElieceCCA2PublicKey.getN() && this.params.f13936d == bCMcElieceCCA2PublicKey.getT() && this.params.f13937e.equals(bCMcElieceCCA2PublicKey.getG())) {
                return true;
            }
        }
        return false;
    }

    @Override // java.security.Key
    public String getAlgorithm() {
        return "McEliece-CCA2";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        c cVar = this.params;
        int i3 = cVar.c;
        int i10 = cVar.f13936d;
        a aVar = cVar.f13937e;
        Bd.a aVarX = p078fc.b.x(cVar.f13929b);
        a aVar2 = new a(aVar.a());
        Bd.a aVar3 = new Bd.a(e.c);
        try {
            C1913h c1913h = new C1913h();
            c1913h.a(new C1917l(i3));
            c1913h.a(new C1917l(i10));
            c1913h.a(new Y(aVar2.a()));
            c1913h.a(aVarX);
            b0 b0Var = new b0(c1913h, 0);
            b0Var.f33656d = -1;
            P p3 = new P(b0Var.g(), 0);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            C1913h c1913h2 = new C1913h(2);
            c1913h2.a(aVar3);
            c1913h2.a(p3);
            b0 b0Var2 = new b0(c1913h2, 0);
            b0Var2.f33656d = -1;
            b0Var2.i(new p082g1.a(byteArrayOutputStream, 10), true);
            return byteArrayOutputStream.toByteArray();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "X.509";
    }

    public a getG() {
        return this.params.f13937e;
    }

    public int getK() {
        return this.params.f13937e.f37541a;
    }

    public AbstractC0230b getKeyParams() {
        return this.params;
    }

    public int getN() {
        return this.params.c;
    }

    public int getT() {
        return this.params.f13936d;
    }

    public int hashCode() {
        c cVar = this.params;
        return cVar.f13937e.hashCode() + (((cVar.f13936d * 37) + cVar.c) * 37);
    }

    public String toString() {
        StringBuilder sbR = D0.c.r(o.p(D0.c.r(o.p(new StringBuilder("McEliecePublicKey:\n length of the code         : "), this.params.c, ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE), " error correction capability: "), this.params.f13936d, ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE), " generator matrix           : ");
        sbR.append(this.params.f13937e.toString());
        return sbR.toString();
    }
}
