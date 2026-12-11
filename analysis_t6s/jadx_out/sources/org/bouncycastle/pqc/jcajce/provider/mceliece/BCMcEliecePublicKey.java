package org.bouncycastle.pqc.jcajce.provider.mceliece;

import D0.c;
import Id.AbstractC0230b;
import androidx.compose.foundation.text.o;
import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.security.PublicKey;
import p025be.e;
import p130jd.C1913h;
import p130jd.C1917l;
import p130jd.P;
import p130jd.Y;
import p130jd.b0;
import re.a;

/* JADX INFO: loaded from: classes5.dex */
public class BCMcEliecePublicKey implements PublicKey {
    private static final long serialVersionUID = 1;
    private e params;

    public BCMcEliecePublicKey(e eVar) {
        this.params = eVar;
    }

    public boolean equals(Object obj) {
        if (obj instanceof BCMcEliecePublicKey) {
            BCMcEliecePublicKey bCMcEliecePublicKey = (BCMcEliecePublicKey) obj;
            if (this.params.f13945b == bCMcEliecePublicKey.getN() && this.params.c == bCMcEliecePublicKey.getT() && this.params.f13946d.equals(bCMcEliecePublicKey.getG())) {
                return true;
            }
        }
        return false;
    }

    @Override // java.security.Key
    public String getAlgorithm() {
        return "McEliece";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        e eVar = this.params;
        int i3 = eVar.f13945b;
        int i10 = eVar.c;
        a aVar = new a(eVar.f13946d);
        Bd.a aVar2 = new Bd.a(Zd.e.f6853b);
        try {
            C1913h c1913h = new C1913h();
            c1913h.a(new C1917l(i3));
            c1913h.a(new C1917l(i10));
            c1913h.a(new Y(aVar.a()));
            b0 b0Var = new b0(c1913h, 0);
            b0Var.f33656d = -1;
            P p3 = new P(b0Var.g(), 0);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            C1913h c1913h2 = new C1913h(2);
            c1913h2.a(aVar2);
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
        return this.params.f13946d;
    }

    public int getK() {
        return this.params.f13946d.f37541a;
    }

    public AbstractC0230b getKeyParams() {
        return this.params;
    }

    public int getN() {
        return this.params.f13945b;
    }

    public int getT() {
        return this.params.c;
    }

    public int hashCode() {
        e eVar = this.params;
        return eVar.f13946d.hashCode() + (((eVar.c * 37) + eVar.f13945b) * 37);
    }

    public String toString() {
        StringBuilder sbR = c.r(o.p(c.r(o.p(new StringBuilder("McEliecePublicKey:\n length of the code         : "), this.params.f13945b, ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE), " error correction capability: "), this.params.c, ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE), " generator matrix           : ");
        sbR.append(this.params.f13946d);
        return sbR.toString();
    }
}
