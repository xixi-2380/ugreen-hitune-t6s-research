package Id;

/* JADX INFO: loaded from: classes5.dex */
public final class A implements org.bouncycastle.crypto.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f2774a;

    public A(byte[] bArr) {
        int length = bArr.length;
        byte[] bArr2 = new byte[length];
        this.f2774a = bArr2;
        System.arraycopy(bArr, 0, bArr2, 0, length);
    }
}
