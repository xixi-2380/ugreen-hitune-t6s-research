package com.baidu.bbalbscesium.c.d;

import androidx.compose.foundation.text.o;
import com.google.android.exoplayer2.AbstractC1141j;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.MGF1ParameterSpec;
import java.util.Locale;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.OAEPParameterSpec;
import javax.crypto.spec.PSource;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;
import p167n.B;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final byte[] f15859a = new byte[0];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f15860b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private f f15861d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte[] f15863f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f15864g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f15865h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private d f15866i;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private OAEPParameterSpec f15862e = null;
    private String j = MessageDigestAlgorithms.SHA_1;
    private String c = "PKCS1Padding";

    private void b(byte[] bArr, int i3, int i10) {
        int length;
        if (i10 == 0 || bArr == null) {
            return;
        }
        int i11 = this.f15864g;
        int i12 = i11 + i10;
        byte[] bArr2 = this.f15863f;
        if (i12 > bArr2.length) {
            length = bArr2.length + 1;
        } else {
            System.arraycopy(bArr, i3, bArr2, i11, i10);
            length = this.f15864g + i10;
        }
        this.f15864g = length;
    }

    public void a(int i3, d dVar, SecureRandom secureRandom) throws InvalidKeyException {
        try {
            a(i3, dVar, secureRandom, null);
        } catch (InvalidAlgorithmParameterException e10) {
            InvalidKeyException invalidKeyException = new InvalidKeyException("Wrong parameters");
            invalidKeyException.initCause(e10);
            throw invalidKeyException;
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001c  */
    private void a(int i3, d dVar, SecureRandom secureRandom, AlgorithmParameterSpec algorithmParameterSpec) throws InvalidKeyException, InvalidAlgorithmParameterException {
        boolean z10;
        OAEPParameterSpec oAEPParameterSpec;
        if (i3 == 1) {
            z10 = true;
        } else {
            if (i3 != 2) {
                if (i3 == 3) {
                    z10 = true;
                } else if (i3 != 4) {
                    throw new InvalidKeyException(B.b(i3, "Unknown mode: "));
                }
            }
            z10 = false;
        }
        if (dVar == null) {
            throw new InvalidKeyException("only support helios key");
        }
        this.f15860b = z10 ? 1 : 4;
        this.f15866i = dVar;
        int iA = b.a(dVar.a());
        this.f15865h = iA;
        this.f15864g = 0;
        String str = this.c;
        if (str == "NoPadding") {
            if (algorithmParameterSpec != null) {
                throw new InvalidAlgorithmParameterException("Parameters not supported");
            }
            this.f15861d = f.a(3, iA, secureRandom);
            this.f15863f = new byte[iA];
            return;
        }
        if (str == "PKCS1Padding") {
            if (algorithmParameterSpec != null) {
                throw new InvalidAlgorithmParameterException("Parameters not supported");
            }
            f fVarA = f.a(this.f15860b > 2 ? 1 : 2, iA, secureRandom);
            this.f15861d = fVarA;
            if (z10) {
                this.f15863f = new byte[fVarA.a()];
                return;
            } else {
                this.f15863f = new byte[iA];
                return;
            }
        }
        int i10 = this.f15860b;
        if (i10 == 3 || i10 == 4) {
            throw new InvalidKeyException("OAEP cannot be used to sign or verify signatures");
        }
        if (algorithmParameterSpec == null) {
            oAEPParameterSpec = new OAEPParameterSpec(this.j, "MGF1", MGF1ParameterSpec.SHA1, PSource.PSpecified.DEFAULT);
        } else {
            if (!(algorithmParameterSpec instanceof OAEPParameterSpec)) {
                throw new InvalidAlgorithmParameterException("Wrong Parameters for OAEP Padding");
            }
            oAEPParameterSpec = (OAEPParameterSpec) algorithmParameterSpec;
        }
        f fVarA2 = f.a(4, iA, secureRandom, oAEPParameterSpec);
        this.f15861d = fVarA2;
        if (z10) {
            this.f15863f = new byte[fVarA2.a()];
        } else {
            this.f15863f = new byte[iA];
        }
    }

    public void a(String str) throws NoSuchPaddingException {
        if (str.equalsIgnoreCase("NoPadding")) {
            this.c = "NoPadding";
            return;
        }
        if (str.equalsIgnoreCase("PKCS1Padding")) {
            this.c = "PKCS1Padding";
            return;
        }
        String lowerCase = str.toLowerCase(Locale.ENGLISH);
        if (lowerCase.equals("oaeppadding")) {
            this.c = "OAEP";
        } else {
            if (lowerCase.startsWith("oaepwith") && lowerCase.endsWith("andmgf1padding")) {
                this.c = "OAEP";
                this.j = AbstractC1141j.l(14, 8, str);
                throw new NoSuchPaddingException("MessageDigest not available for ".concat(str));
            }
            throw new NoSuchPaddingException(o.C("Padding ", str, " not supported"));
        }
    }

    private byte[] a() throws IllegalBlockSizeException {
        int i3 = this.f15864g;
        byte[] bArr = this.f15863f;
        if (i3 > bArr.length) {
            throw new IllegalBlockSizeException(o.p(new StringBuilder("Data must not be longer than "), this.f15863f.length, " bytes"));
        }
        try {
            int i10 = this.f15860b;
            if (i10 == 1) {
                byte[] bArrA = b.a(this.f15861d.a(bArr, 0, i3), this.f15866i);
                this.f15864g = 0;
                return bArrA;
            }
            if (i10 == 2) {
                throw new UnsupportedOperationException("only verify supported");
            }
            if (i10 == 3) {
                throw new UnsupportedOperationException("only verify supported");
            }
            if (i10 != 4) {
                throw new AssertionError("Internal error");
            }
            byte[] bArrB = this.f15861d.b(b.a(b.a(bArr, 0, i3), this.f15866i));
            this.f15864g = 0;
            return bArrB;
        } catch (Throwable th) {
            this.f15864g = 0;
            throw th;
        }
    }

    public byte[] a(byte[] bArr, int i3, int i10) {
        b(bArr, i3, i10);
        return a();
    }
}
