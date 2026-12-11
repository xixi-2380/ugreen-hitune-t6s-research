package p131je;

import Bd.g;
import Zd.f;
import androidx.compose.foundation.text.o;
import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyFactorySpi;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.KeySpec;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import org.bouncycastle.pqc.jcajce.provider.lms.BCLMSPrivateKey;
import org.bouncycastle.pqc.jcajce.provider.lms.BCLMSPublicKey;
import org.bouncycastle.pqc.jcajce.provider.mceliece.BCMcElieceCCA2PrivateKey;
import org.bouncycastle.pqc.jcajce.provider.mceliece.BCMcElieceCCA2PublicKey;
import org.bouncycastle.pqc.jcajce.provider.mceliece.BCMcEliecePrivateKey;
import org.bouncycastle.pqc.jcajce.provider.mceliece.BCMcEliecePublicKey;
import org.bouncycastle.pqc.jcajce.provider.newhope.BCNHPrivateKey;
import org.bouncycastle.pqc.jcajce.provider.newhope.BCNHPublicKey;
import org.bouncycastle.pqc.jcajce.provider.qtesla.BCqTESLAPrivateKey;
import org.bouncycastle.pqc.jcajce.provider.qtesla.BCqTESLAPublicKey;
import org.bouncycastle.pqc.jcajce.provider.rainbow.BCRainbowPrivateKey;
import org.bouncycastle.pqc.jcajce.provider.rainbow.BCRainbowPublicKey;
import org.bouncycastle.pqc.jcajce.provider.sphincs.BCSphincs256PrivateKey;
import org.bouncycastle.pqc.jcajce.provider.sphincs.BCSphincs256PublicKey;
import org.bouncycastle.pqc.jcajce.provider.xmss.BCXMSSMTPrivateKey;
import org.bouncycastle.pqc.jcajce.provider.xmss.BCXMSSMTPublicKey;
import org.bouncycastle.pqc.jcajce.provider.xmss.BCXMSSPrivateKey;
import org.bouncycastle.pqc.jcajce.provider.xmss.BCXMSSPublicKey;
import p025be.b;
import p130jd.AbstractC1924t;
import p130jd.AbstractC1927w;
import p130jd.C1917l;
import p130jd.C1922q;
import p130jd.r;
import re.d;
import re.e;
import ud.c;

/* JADX INFO: loaded from: classes5.dex */
public final class a extends KeyFactorySpi implements Md.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33713a;

    public /* synthetic */ a(int i3) {
        this.f33713a = i3;
    }

    @Override // Md.a
    public final PrivateKey a(c cVar) {
        f fVar;
        switch (this.f33713a) {
            case 0:
                return new BCLMSPrivateKey(cVar);
            case 1:
                AbstractC1924t abstractC1924tI = cVar.i();
                abstractC1924tI.getClass();
                Zd.a aVarH = Zd.a.h(abstractC1924tI);
                int i3 = aVarH.f6836a;
                int i10 = aVarH.f6837b;
                byte[] bArr = aVarH.c;
                return new BCMcElieceCCA2PrivateKey(new b(i3, i10, new re.b(bArr), new e(new re.b(bArr), aVarH.f6838d), new d(aVarH.f6839e), null));
            case 2:
                AbstractC1924t abstractC1924tI2 = cVar.i();
                abstractC1924tI2.getClass();
                Zd.c cVarH = Zd.c.h(abstractC1924tI2);
                int i11 = cVarH.f6844a;
                int i12 = cVarH.f6845b;
                byte[] bArr2 = cVarH.c;
                return new BCMcEliecePrivateKey(new p025be.d(i11, i12, new re.b(bArr2), new e(new re.b(bArr2), cVarH.f6846d), new d(cVarH.f6848f), new d(cVarH.f6849g), new re.a(cVarH.f6847e)));
            case 3:
                return new BCNHPrivateKey(cVar);
            case 4:
                return new BCqTESLAPrivateKey(cVar);
            case 5:
                AbstractC1924t abstractC1924tI3 = cVar.i();
                int i13 = 0;
                if (abstractC1924tI3 != null) {
                    AbstractC1927w abstractC1927wU = AbstractC1927w.u(abstractC1924tI3);
                    fVar = new f();
                    if (abstractC1927wU.v(0) instanceof C1917l) {
                        fVar.f6860a = C1917l.s(abstractC1927wU.v(0));
                    } else {
                        fVar.f6861b = C1922q.v(abstractC1927wU.v(0));
                    }
                    AbstractC1927w abstractC1927w = (AbstractC1927w) abstractC1927wU.v(1);
                    fVar.c = new byte[abstractC1927w.size()][];
                    for (int i14 = 0; i14 < abstractC1927w.size(); i14++) {
                        fVar.c[i14] = ((r) abstractC1927w.v(i14)).f33694a;
                    }
                    fVar.f6862d = ((r) ((AbstractC1927w) abstractC1927wU.v(2)).v(0)).f33694a;
                    AbstractC1927w abstractC1927w2 = (AbstractC1927w) abstractC1927wU.v(3);
                    fVar.f6863e = new byte[abstractC1927w2.size()][];
                    for (int i15 = 0; i15 < abstractC1927w2.size(); i15++) {
                        fVar.f6863e[i15] = ((r) abstractC1927w2.v(i15)).f33694a;
                    }
                    fVar.f6864f = ((r) ((AbstractC1927w) abstractC1927wU.v(4)).v(0)).f33694a;
                    fVar.f6865g = ((r) ((AbstractC1927w) abstractC1927wU.v(5)).v(0)).f33694a;
                    AbstractC1927w abstractC1927w3 = (AbstractC1927w) abstractC1927wU.v(6);
                    byte[][][][] bArr3 = new byte[abstractC1927w3.size()][][][];
                    byte[][][][] bArr4 = new byte[abstractC1927w3.size()][][][];
                    byte[][][] bArr5 = new byte[abstractC1927w3.size()][][];
                    byte[][] bArr6 = new byte[abstractC1927w3.size()][];
                    int i16 = 0;
                    while (i16 < abstractC1927w3.size()) {
                        AbstractC1927w abstractC1927w4 = (AbstractC1927w) abstractC1927w3.v(i16);
                        AbstractC1927w abstractC1927w5 = (AbstractC1927w) abstractC1927w4.v(i13);
                        bArr3[i16] = new byte[abstractC1927w5.size()][][];
                        for (int i17 = i13; i17 < abstractC1927w5.size(); i17++) {
                            AbstractC1927w abstractC1927w6 = (AbstractC1927w) abstractC1927w5.v(i17);
                            bArr3[i16][i17] = new byte[abstractC1927w6.size()][];
                            for (int i18 = 0; i18 < abstractC1927w6.size(); i18++) {
                                bArr3[i16][i17][i18] = ((r) abstractC1927w6.v(i18)).f33694a;
                            }
                        }
                        AbstractC1927w abstractC1927w7 = (AbstractC1927w) abstractC1927w4.v(1);
                        bArr4[i16] = new byte[abstractC1927w7.size()][][];
                        for (int i19 = 0; i19 < abstractC1927w7.size(); i19++) {
                            AbstractC1927w abstractC1927w8 = (AbstractC1927w) abstractC1927w7.v(i19);
                            bArr4[i16][i19] = new byte[abstractC1927w8.size()][];
                            for (int i20 = 0; i20 < abstractC1927w8.size(); i20++) {
                                bArr4[i16][i19][i20] = ((r) abstractC1927w8.v(i20)).f33694a;
                            }
                        }
                        AbstractC1927w abstractC1927w9 = (AbstractC1927w) abstractC1927w4.v(2);
                        bArr5[i16] = new byte[abstractC1927w9.size()][];
                        for (int i21 = 0; i21 < abstractC1927w9.size(); i21++) {
                            bArr5[i16][i21] = ((r) abstractC1927w9.v(i21)).f33694a;
                        }
                        bArr6[i16] = ((r) abstractC1927w4.v(3)).f33694a;
                        i16++;
                        i13 = 0;
                    }
                    int length = fVar.f6865g.length - 1;
                    fVar.f6866h = new p067ee.a[length];
                    int i22 = 0;
                    while (i22 < length) {
                        byte[] bArr7 = fVar.f6865g;
                        byte b10 = bArr7[i22];
                        int i23 = i22 + 1;
                        byte b11 = bArr7[i23];
                        short[][][] sArrW = p000a.b.w(bArr3[i22]);
                        short[][][] sArrW2 = p000a.b.w(bArr4[i22]);
                        short[][] sArrU = p000a.b.u(bArr5[i22]);
                        short[] sArrS = p000a.b.s(bArr6[i22]);
                        p067ee.a aVar = new p067ee.a();
                        int i24 = b10 & 255;
                        aVar.f30279a = i24;
                        int i25 = b11 & 255;
                        aVar.f30280b = i25;
                        aVar.c = i25 - i24;
                        aVar.f30281d = sArrW;
                        aVar.f30282e = sArrW2;
                        aVar.f30283f = sArrU;
                        aVar.f30284g = sArrS;
                        fVar.f6866h[i22] = aVar;
                        i22 = i23;
                    }
                } else {
                    fVar = null;
                }
                short[][] sArrU2 = p000a.b.u(fVar.c);
                short[] sArrS2 = p000a.b.s(fVar.f6862d);
                short[][] sArrU3 = p000a.b.u(fVar.f6863e);
                short[] sArrS3 = p000a.b.s(fVar.f6864f);
                byte[] bArr8 = fVar.f6865g;
                int[] iArr = new int[bArr8.length];
                for (int i26 = 0; i26 < bArr8.length; i26++) {
                    iArr[i26] = bArr8[i26] & 255;
                }
                return new BCRainbowPrivateKey(sArrU2, sArrS2, sArrU3, sArrS3, iArr, fVar.f6866h);
            case 6:
                return new BCSphincs256PrivateKey(cVar);
            case 7:
                return new BCXMSSPrivateKey(cVar);
            default:
                return new BCXMSSMTPrivateKey(cVar);
        }
    }

    @Override // Md.a
    public final PublicKey b(g gVar) {
        Zd.g gVar2;
        switch (this.f33713a) {
            case 0:
                return new BCLMSPublicKey(gVar);
            case 1:
                Zd.b bVarH = Zd.b.h(gVar.i());
                return new BCMcElieceCCA2PublicKey(new p025be.c(bVarH.f6841a, bVarH.f6842b, bVarH.c, p078fc.b.y(bVarH.f6843d).b()));
            case 2:
                AbstractC1924t abstractC1924tI = gVar.i();
                Zd.d dVar = abstractC1924tI != null ? new Zd.d(AbstractC1927w.u(abstractC1924tI)) : null;
                return new BCMcEliecePublicKey(new p025be.e(dVar.f6850a, dVar.f6851b, new re.a(dVar.c)));
            case 3:
                return new BCNHPublicKey(gVar);
            case 4:
                return new BCqTESLAPublicKey(gVar);
            case 5:
                AbstractC1924t abstractC1924tI2 = gVar.i();
                if (abstractC1924tI2 != null) {
                    AbstractC1927w abstractC1927wU = AbstractC1927w.u(abstractC1924tI2);
                    gVar2 = new Zd.g();
                    if (abstractC1927wU.v(0) instanceof C1917l) {
                        gVar2.f6867a = C1917l.s(abstractC1927wU.v(0));
                    } else {
                        gVar2.f6868b = C1922q.v(abstractC1927wU.v(0));
                    }
                    gVar2.c = C1917l.s(abstractC1927wU.v(1));
                    AbstractC1927w abstractC1927wU2 = AbstractC1927w.u(abstractC1927wU.v(2));
                    gVar2.f6869d = new byte[abstractC1927wU2.size()][];
                    for (int i3 = 0; i3 < abstractC1927wU2.size(); i3++) {
                        gVar2.f6869d[i3] = r.s(abstractC1927wU2.v(i3)).f33694a;
                    }
                    AbstractC1927w abstractC1927w = (AbstractC1927w) abstractC1927wU.v(3);
                    gVar2.f6870e = new byte[abstractC1927w.size()][];
                    for (int i10 = 0; i10 < abstractC1927w.size(); i10++) {
                        gVar2.f6870e[i10] = r.s(abstractC1927w.v(i10)).f33694a;
                    }
                    gVar2.f6871f = r.s(((AbstractC1927w) abstractC1927wU.v(4)).v(0)).f33694a;
                } else {
                    gVar2 = null;
                }
                return new BCRainbowPublicKey(gVar2.c.y(), p000a.b.u(gVar2.f6869d), p000a.b.u(gVar2.f6870e), p000a.b.s(gVar2.f6871f));
            case 6:
                return new BCSphincs256PublicKey(gVar);
            case 7:
                return new BCXMSSPublicKey(gVar);
            default:
                return new BCXMSSMTPublicKey(gVar);
        }
    }

    @Override // java.security.KeyFactorySpi
    public final PrivateKey engineGeneratePrivate(KeySpec keySpec) throws InvalidKeySpecException {
        switch (this.f33713a) {
            case 0:
                if (keySpec instanceof PKCS8EncodedKeySpec) {
                    try {
                        return new BCLMSPrivateKey(c.h(AbstractC1924t.p(((PKCS8EncodedKeySpec) keySpec).getEncoded())));
                    } catch (Exception e10) {
                        throw new InvalidKeySpecException(e10.toString(), e10);
                    }
                }
                throw new InvalidKeySpecException("unsupported key specification: " + keySpec.getClass() + ".");
            case 1:
                if (!(keySpec instanceof PKCS8EncodedKeySpec)) {
                    throw new InvalidKeySpecException("Unsupported key specification: " + keySpec.getClass() + ".");
                }
                try {
                    c cVarH = c.h(AbstractC1924t.p(((PKCS8EncodedKeySpec) keySpec).getEncoded()));
                    try {
                        if (!Zd.e.c.o(cVarH.f37871b.f490a)) {
                            throw new InvalidKeySpecException("Unable to recognise OID in McEliece public key");
                        }
                        Zd.a aVarH = Zd.a.h(cVarH.i());
                        int i3 = aVarH.f6836a;
                        byte[] bArr = aVarH.c;
                        return new BCMcElieceCCA2PrivateKey(new b(i3, aVarH.f6837b, new re.b(bArr), new e(new re.b(bArr), aVarH.f6838d), new d(aVarH.f6839e), p078fc.b.y(aVarH.f6840f).b()));
                    } catch (IOException unused) {
                        throw new InvalidKeySpecException("Unable to decode PKCS8EncodedKeySpec.");
                    }
                } catch (IOException e11) {
                    throw new InvalidKeySpecException("Unable to decode PKCS8EncodedKeySpec: " + e11);
                }
            case 2:
                if (!(keySpec instanceof PKCS8EncodedKeySpec)) {
                    throw new InvalidKeySpecException("Unsupported key specification: " + keySpec.getClass() + ".");
                }
                try {
                    c cVarH2 = c.h(AbstractC1924t.p(((PKCS8EncodedKeySpec) keySpec).getEncoded()));
                    try {
                        if (!Zd.e.f6853b.o(cVarH2.f37871b.f490a)) {
                            throw new InvalidKeySpecException("Unable to recognise OID in McEliece private key");
                        }
                        Zd.c cVarH3 = Zd.c.h(cVarH2.i());
                        int i10 = cVarH3.f6844a;
                        byte[] bArr2 = cVarH3.c;
                        return new BCMcEliecePrivateKey(new p025be.d(i10, cVarH3.f6845b, new re.b(bArr2), new e(new re.b(bArr2), cVarH3.f6846d), new d(cVarH3.f6848f), new d(cVarH3.f6849g), new re.a(cVarH3.f6847e)));
                    } catch (IOException unused2) {
                        throw new InvalidKeySpecException("Unable to decode PKCS8EncodedKeySpec.");
                    }
                } catch (IOException e12) {
                    throw new InvalidKeySpecException("Unable to decode PKCS8EncodedKeySpec: " + e12);
                }
            case 3:
                if (keySpec instanceof PKCS8EncodedKeySpec) {
                    try {
                        return new BCNHPrivateKey(c.h(AbstractC1924t.p(((PKCS8EncodedKeySpec) keySpec).getEncoded())));
                    } catch (Exception e13) {
                        throw new InvalidKeySpecException(e13.toString());
                    }
                }
                throw new InvalidKeySpecException("Unsupported key specification: " + keySpec.getClass() + ".");
            case 4:
                if (keySpec instanceof PKCS8EncodedKeySpec) {
                    try {
                        return new BCqTESLAPrivateKey(c.h(AbstractC1924t.p(((PKCS8EncodedKeySpec) keySpec).getEncoded())));
                    } catch (Exception e14) {
                        throw new InvalidKeySpecException(e14.toString());
                    }
                }
                throw new InvalidKeySpecException("Unsupported key specification: " + keySpec.getClass() + ".");
            case 5:
                if (keySpec instanceof qe.b) {
                    return new BCRainbowPrivateKey((qe.b) keySpec);
                }
                if (keySpec instanceof PKCS8EncodedKeySpec) {
                    try {
                        return a(c.h(AbstractC1924t.p(((PKCS8EncodedKeySpec) keySpec).getEncoded())));
                    } catch (Exception e15) {
                        throw new InvalidKeySpecException(e15.toString());
                    }
                }
                throw new InvalidKeySpecException("Unsupported key specification: " + keySpec.getClass() + ".");
            case 6:
                if (keySpec instanceof PKCS8EncodedKeySpec) {
                    try {
                        return new BCSphincs256PrivateKey(c.h(AbstractC1924t.p(((PKCS8EncodedKeySpec) keySpec).getEncoded())));
                    } catch (Exception e16) {
                        throw new InvalidKeySpecException(e16.toString());
                    }
                }
                throw new InvalidKeySpecException("Unsupported key specification: " + keySpec.getClass() + ".");
            case 7:
                if (keySpec instanceof PKCS8EncodedKeySpec) {
                    try {
                        return new BCXMSSPrivateKey(c.h(AbstractC1924t.p(((PKCS8EncodedKeySpec) keySpec).getEncoded())));
                    } catch (Exception e17) {
                        throw new InvalidKeySpecException(e17.toString());
                    }
                }
                throw new InvalidKeySpecException("unsupported key specification: " + keySpec.getClass() + ".");
            default:
                if (keySpec instanceof PKCS8EncodedKeySpec) {
                    try {
                        return new BCXMSSMTPrivateKey(c.h(AbstractC1924t.p(((PKCS8EncodedKeySpec) keySpec).getEncoded())));
                    } catch (Exception e18) {
                        throw new InvalidKeySpecException(e18.toString());
                    }
                }
                throw new InvalidKeySpecException("unsupported key specification: " + keySpec.getClass() + ".");
        }
    }

    @Override // java.security.KeyFactorySpi
    public final PublicKey engineGeneratePublic(KeySpec keySpec) throws InvalidKeySpecException {
        switch (this.f33713a) {
            case 0:
                if (keySpec instanceof X509EncodedKeySpec) {
                    try {
                        return new BCLMSPublicKey(g.h(((X509EncodedKeySpec) keySpec).getEncoded()));
                    } catch (Exception e10) {
                        throw new InvalidKeySpecException(e10.toString(), e10);
                    }
                }
                throw new InvalidKeySpecException("unknown key specification: " + keySpec + ".");
            case 1:
                if (!(keySpec instanceof X509EncodedKeySpec)) {
                    throw new InvalidKeySpecException("Unsupported key specification: " + keySpec.getClass() + ".");
                }
                try {
                    g gVarH = g.h(AbstractC1924t.p(((X509EncodedKeySpec) keySpec).getEncoded()));
                    try {
                        if (!Zd.e.c.o(gVarH.f500a.f490a)) {
                            throw new InvalidKeySpecException("Unable to recognise OID in McEliece private key");
                        }
                        Zd.b bVarH = Zd.b.h(gVarH.i());
                        return new BCMcElieceCCA2PublicKey(new p025be.c(bVarH.f6841a, bVarH.f6842b, bVarH.c, p078fc.b.y(bVarH.f6843d).b()));
                    } catch (IOException e11) {
                        throw new InvalidKeySpecException("Unable to decode X509EncodedKeySpec: " + e11.getMessage());
                    }
                } catch (IOException e12) {
                    throw new InvalidKeySpecException(e12.toString());
                }
            case 2:
                if (!(keySpec instanceof X509EncodedKeySpec)) {
                    throw new InvalidKeySpecException("Unsupported key specification: " + keySpec.getClass() + ".");
                }
                try {
                    g gVarH2 = g.h(AbstractC1924t.p(((X509EncodedKeySpec) keySpec).getEncoded()));
                    try {
                        if (!Zd.e.f6853b.o(gVarH2.f500a.f490a)) {
                            throw new InvalidKeySpecException("Unable to recognise OID in McEliece public key");
                        }
                        AbstractC1924t abstractC1924tI = gVarH2.i();
                        Zd.d dVar = abstractC1924tI != null ? new Zd.d(AbstractC1927w.u(abstractC1924tI)) : null;
                        return new BCMcEliecePublicKey(new p025be.e(dVar.f6850a, dVar.f6851b, new re.a(dVar.c)));
                    } catch (IOException e13) {
                        throw new InvalidKeySpecException("Unable to decode X509EncodedKeySpec: " + e13.getMessage());
                    }
                } catch (IOException e14) {
                    throw new InvalidKeySpecException(e14.toString());
                }
            case 3:
                if (keySpec instanceof X509EncodedKeySpec) {
                    try {
                        return new BCNHPublicKey(g.h(((X509EncodedKeySpec) keySpec).getEncoded()));
                    } catch (Exception e15) {
                        throw new InvalidKeySpecException(e15.toString());
                    }
                }
                throw new InvalidKeySpecException("Unknown key specification: " + keySpec + ".");
            case 4:
                if (keySpec instanceof X509EncodedKeySpec) {
                    try {
                        return new BCqTESLAPublicKey(g.h(((X509EncodedKeySpec) keySpec).getEncoded()));
                    } catch (Exception e16) {
                        throw new InvalidKeySpecException(e16.toString());
                    }
                }
                throw new InvalidKeySpecException("Unknown key specification: " + keySpec + ".");
            case 5:
                if (keySpec instanceof qe.c) {
                    return new BCRainbowPublicKey((qe.c) keySpec);
                }
                if (keySpec instanceof X509EncodedKeySpec) {
                    try {
                        return b(g.h(((X509EncodedKeySpec) keySpec).getEncoded()));
                    } catch (Exception e17) {
                        throw new InvalidKeySpecException(e17.toString());
                    }
                }
                throw new InvalidKeySpecException("Unknown key specification: " + keySpec + ".");
            case 6:
                if (keySpec instanceof X509EncodedKeySpec) {
                    try {
                        return new BCSphincs256PublicKey(g.h(((X509EncodedKeySpec) keySpec).getEncoded()));
                    } catch (Exception e18) {
                        throw new InvalidKeySpecException(e18.toString());
                    }
                }
                throw new InvalidKeySpecException("Unknown key specification: " + keySpec + ".");
            case 7:
                if (keySpec instanceof X509EncodedKeySpec) {
                    try {
                        return new BCXMSSPublicKey(g.h(((X509EncodedKeySpec) keySpec).getEncoded()));
                    } catch (Exception e19) {
                        throw new InvalidKeySpecException(e19.toString());
                    }
                }
                throw new InvalidKeySpecException("unknown key specification: " + keySpec + ".");
            default:
                if (keySpec instanceof X509EncodedKeySpec) {
                    try {
                        return new BCXMSSMTPublicKey(g.h(((X509EncodedKeySpec) keySpec).getEncoded()));
                    } catch (Exception e20) {
                        throw new InvalidKeySpecException(e20.toString());
                    }
                }
                throw new InvalidKeySpecException("unknown key specification: " + keySpec + ".");
        }
    }

    @Override // java.security.KeyFactorySpi
    public final KeySpec engineGetKeySpec(Key key, Class cls) throws InvalidKeySpecException {
        switch (this.f33713a) {
            case 0:
                if (key instanceof BCLMSPrivateKey) {
                    if (PKCS8EncodedKeySpec.class.isAssignableFrom(cls)) {
                        return new PKCS8EncodedKeySpec(key.getEncoded());
                    }
                } else {
                    if (!(key instanceof BCLMSPublicKey)) {
                        throw new InvalidKeySpecException("unsupported key type: " + key.getClass() + ".");
                    }
                    if (X509EncodedKeySpec.class.isAssignableFrom(cls)) {
                        return new X509EncodedKeySpec(key.getEncoded());
                    }
                }
                throw new InvalidKeySpecException(o.n("unknown key specification: ", ".", cls));
            case 1:
                return null;
            case 2:
                return null;
            case 3:
                if (key instanceof BCNHPrivateKey) {
                    if (PKCS8EncodedKeySpec.class.isAssignableFrom(cls)) {
                        return new PKCS8EncodedKeySpec(key.getEncoded());
                    }
                } else {
                    if (!(key instanceof BCNHPublicKey)) {
                        throw new InvalidKeySpecException("Unsupported key type: " + key.getClass() + ".");
                    }
                    if (X509EncodedKeySpec.class.isAssignableFrom(cls)) {
                        return new X509EncodedKeySpec(key.getEncoded());
                    }
                }
                throw new InvalidKeySpecException(o.n("Unknown key specification: ", ".", cls));
            case 4:
                if (key instanceof BCqTESLAPrivateKey) {
                    if (PKCS8EncodedKeySpec.class.isAssignableFrom(cls)) {
                        return new PKCS8EncodedKeySpec(key.getEncoded());
                    }
                } else {
                    if (!(key instanceof BCqTESLAPublicKey)) {
                        throw new InvalidKeySpecException("Unsupported key type: " + key.getClass() + ".");
                    }
                    if (X509EncodedKeySpec.class.isAssignableFrom(cls)) {
                        return new X509EncodedKeySpec(key.getEncoded());
                    }
                }
                throw new InvalidKeySpecException(o.n("Unknown key specification: ", ".", cls));
            case 5:
                if (key instanceof BCRainbowPrivateKey) {
                    if (PKCS8EncodedKeySpec.class.isAssignableFrom(cls)) {
                        return new PKCS8EncodedKeySpec(key.getEncoded());
                    }
                    if (qe.b.class.isAssignableFrom(cls)) {
                        BCRainbowPrivateKey bCRainbowPrivateKey = (BCRainbowPrivateKey) key;
                        short[][] invA1 = bCRainbowPrivateKey.getInvA1();
                        short[] b10 = bCRainbowPrivateKey.getB1();
                        short[][] invA2 = bCRainbowPrivateKey.getInvA2();
                        short[] b11 = bCRainbowPrivateKey.getB2();
                        int[] vi2 = bCRainbowPrivateKey.getVi();
                        p067ee.a[] layers = bCRainbowPrivateKey.getLayers();
                        qe.b bVar = new qe.b();
                        bVar.f37485a = invA1;
                        bVar.f37486b = b10;
                        bVar.c = invA2;
                        bVar.f37487d = b11;
                        bVar.f37488e = vi2;
                        bVar.f37489f = layers;
                        return bVar;
                    }
                } else {
                    if (!(key instanceof BCRainbowPublicKey)) {
                        throw new InvalidKeySpecException("Unsupported key type: " + key.getClass() + ".");
                    }
                    if (X509EncodedKeySpec.class.isAssignableFrom(cls)) {
                        return new X509EncodedKeySpec(key.getEncoded());
                    }
                    if (qe.c.class.isAssignableFrom(cls)) {
                        BCRainbowPublicKey bCRainbowPublicKey = (BCRainbowPublicKey) key;
                        int docLength = bCRainbowPublicKey.getDocLength();
                        short[][] coeffQuadratic = bCRainbowPublicKey.getCoeffQuadratic();
                        short[][] coeffSingular = bCRainbowPublicKey.getCoeffSingular();
                        short[] coeffScalar = bCRainbowPublicKey.getCoeffScalar();
                        qe.c cVar = new qe.c();
                        cVar.f37492d = docLength;
                        cVar.f37490a = coeffQuadratic;
                        cVar.f37491b = coeffSingular;
                        cVar.c = coeffScalar;
                        return cVar;
                    }
                }
                throw new InvalidKeySpecException(o.n("Unknown key specification: ", ".", cls));
            case 6:
                if (key instanceof BCSphincs256PrivateKey) {
                    if (PKCS8EncodedKeySpec.class.isAssignableFrom(cls)) {
                        return new PKCS8EncodedKeySpec(key.getEncoded());
                    }
                } else {
                    if (!(key instanceof BCSphincs256PublicKey)) {
                        throw new InvalidKeySpecException("Unsupported key type: " + key.getClass() + ".");
                    }
                    if (X509EncodedKeySpec.class.isAssignableFrom(cls)) {
                        return new X509EncodedKeySpec(key.getEncoded());
                    }
                }
                throw new InvalidKeySpecException(o.n("Unknown key specification: ", ".", cls));
            case 7:
                if (key instanceof BCXMSSPrivateKey) {
                    if (PKCS8EncodedKeySpec.class.isAssignableFrom(cls)) {
                        return new PKCS8EncodedKeySpec(key.getEncoded());
                    }
                } else {
                    if (!(key instanceof BCXMSSPublicKey)) {
                        throw new InvalidKeySpecException("unsupported key type: " + key.getClass() + ".");
                    }
                    if (X509EncodedKeySpec.class.isAssignableFrom(cls)) {
                        return new X509EncodedKeySpec(key.getEncoded());
                    }
                }
                throw new InvalidKeySpecException(o.n("unknown key specification: ", ".", cls));
            default:
                if (key instanceof BCXMSSMTPrivateKey) {
                    if (PKCS8EncodedKeySpec.class.isAssignableFrom(cls)) {
                        return new PKCS8EncodedKeySpec(key.getEncoded());
                    }
                } else {
                    if (!(key instanceof BCXMSSMTPublicKey)) {
                        throw new InvalidKeySpecException("unsupported key type: " + key.getClass() + ".");
                    }
                    if (X509EncodedKeySpec.class.isAssignableFrom(cls)) {
                        return new X509EncodedKeySpec(key.getEncoded());
                    }
                }
                throw new InvalidKeySpecException(o.n("unknown key specification: ", ".", cls));
        }
    }

    @Override // java.security.KeyFactorySpi
    public final Key engineTranslateKey(Key key) throws InvalidKeyException {
        switch (this.f33713a) {
            case 0:
                if ((key instanceof BCLMSPrivateKey) || (key instanceof BCLMSPublicKey)) {
                    return key;
                }
                throw new InvalidKeyException("unsupported key type");
            case 1:
                return null;
            case 2:
                return null;
            case 3:
                if ((key instanceof BCNHPrivateKey) || (key instanceof BCNHPublicKey)) {
                    return key;
                }
                throw new InvalidKeyException("Unsupported key type");
            case 4:
                if ((key instanceof BCqTESLAPrivateKey) || (key instanceof BCqTESLAPublicKey)) {
                    return key;
                }
                throw new InvalidKeyException("Unsupported key type");
            case 5:
                if ((key instanceof BCRainbowPrivateKey) || (key instanceof BCRainbowPublicKey)) {
                    return key;
                }
                throw new InvalidKeyException("Unsupported key type");
            case 6:
                if ((key instanceof BCSphincs256PrivateKey) || (key instanceof BCSphincs256PublicKey)) {
                    return key;
                }
                throw new InvalidKeyException("Unsupported key type");
            case 7:
                if ((key instanceof BCXMSSPrivateKey) || (key instanceof BCXMSSPublicKey)) {
                    return key;
                }
                throw new InvalidKeyException("unsupported key type");
            default:
                if ((key instanceof BCXMSSMTPrivateKey) || (key instanceof BCXMSSMTPublicKey)) {
                    return key;
                }
                throw new InvalidKeyException("unsupported key type");
        }
    }
}
