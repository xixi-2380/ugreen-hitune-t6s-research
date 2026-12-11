package Hd;

import Id.A;
import com.realsil.sdk.bbpro.params.Mmi;
import java.util.Hashtable;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;
import org.bouncycastle.crypto.d;
import org.bouncycastle.util.e;

/* JADX INFO: loaded from: classes5.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f2539a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f2540b;
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public e f2541d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public e f2542e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final byte[] f2543f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final byte[] f2544g;

    static {
        Hashtable hashtable = new Hashtable();
        hashtable.put("GOST3411", 32);
        hashtable.put(MessageDigestAlgorithms.MD2, 16);
        hashtable.put("MD4", 64);
        hashtable.put(MessageDigestAlgorithms.MD5, 64);
        hashtable.put("RIPEMD128", 64);
        hashtable.put("RIPEMD160", 64);
        hashtable.put(MessageDigestAlgorithms.SHA_1, 64);
        hashtable.put(MessageDigestAlgorithms.SHA_224, 64);
        hashtable.put(MessageDigestAlgorithms.SHA_256, 64);
        hashtable.put(MessageDigestAlgorithms.SHA_384, 128);
        hashtable.put(MessageDigestAlgorithms.SHA_512, 128);
        hashtable.put("Tiger", 64);
        hashtable.put("Whirlpool", 64);
    }

    public a(d dVar) {
        int iE = dVar.e();
        this.f2539a = dVar;
        int iC = dVar.c();
        this.f2540b = iC;
        this.c = iE;
        this.f2543f = new byte[iE];
        this.f2544g = new byte[iE + iC];
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, org.bouncycastle.crypto.d] */
    public final int a(byte[] bArr) {
        ?? r3 = this.f2539a;
        int i3 = this.c;
        byte[] bArr2 = this.f2544g;
        r3.d(i3, bArr2);
        e eVar = this.f2542e;
        if (eVar != null) {
            ((e) r3).f(eVar);
            r3.update(bArr2, i3, r3.c());
        } else {
            r3.update(bArr2, 0, bArr2.length);
        }
        int iD = r3.d(0, bArr);
        while (i3 < bArr2.length) {
            bArr2[i3] = 0;
            i3++;
        }
        e eVar2 = this.f2541d;
        if (eVar2 != null) {
            ((e) r3).f(eVar2);
            return iD;
        }
        byte[] bArr3 = this.f2543f;
        r3.update(bArr3, 0, bArr3.length);
        return iD;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, org.bouncycastle.crypto.d] */
    public final void b(A a2) {
        ?? r3 = this.f2539a;
        r3.reset();
        byte[] bArr = a2.f2774a;
        int length = bArr.length;
        byte[] bArr2 = this.f2543f;
        int i3 = this.c;
        if (length > i3) {
            r3.update(bArr, 0, length);
            r3.d(0, bArr2);
            length = this.f2540b;
        } else {
            System.arraycopy(bArr, 0, bArr2, 0, length);
        }
        while (length < bArr2.length) {
            bArr2[length] = 0;
            length++;
        }
        byte[] bArr3 = this.f2544g;
        System.arraycopy(bArr2, 0, bArr3, 0, i3);
        for (int i10 = 0; i10 < i3; i10++) {
            bArr2[i10] = (byte) (bArr2[i10] ^ Mmi.AU_MMI_AV_FASTFORWARD);
        }
        for (int i11 = 0; i11 < i3; i11++) {
            bArr3[i11] = (byte) (bArr3[i11] ^ Mmi.AU_MMI_ENTER_DUT_FROM_SPP);
        }
        e eVarCopy = ((e) r3).copy();
        this.f2542e = eVarCopy;
        ((d) eVarCopy).update(bArr3, 0, i3);
        r3.update(bArr2, 0, bArr2.length);
        this.f2541d = ((e) r3).copy();
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, org.bouncycastle.crypto.d] */
    public final void c(byte[] bArr, int i3) {
        this.f2539a.update(bArr, 0, i3);
    }
}
