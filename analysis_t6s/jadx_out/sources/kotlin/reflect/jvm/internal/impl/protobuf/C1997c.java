package kotlin.reflect.jvm.internal.impl.protobuf;

import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.protobuf.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class C1997c extends OutputStream {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final byte[] f34506f = new byte[0];
    public int c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f34510e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f34507a = 128;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f34508b = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public byte[] f34509d = new byte[128];

    public final void a(int i3) {
        this.f34508b.add(new w(this.f34509d));
        int length = this.c + this.f34509d.length;
        this.c = length;
        this.f34509d = new byte[Math.max(this.f34507a, Math.max(i3, length >>> 1))];
        this.f34510e = 0;
    }

    public final void c() {
        int i3 = this.f34510e;
        byte[] bArr = this.f34509d;
        int length = bArr.length;
        ArrayList arrayList = this.f34508b;
        if (i3 >= length) {
            arrayList.add(new w(this.f34509d));
            this.f34509d = f34506f;
        } else if (i3 > 0) {
            byte[] bArr2 = new byte[i3];
            System.arraycopy(bArr, 0, bArr2, 0, Math.min(bArr.length, i3));
            arrayList.add(new w(bArr2));
        }
        this.c += this.f34510e;
        this.f34510e = 0;
    }

    public final synchronized AbstractC1998d d() {
        ArrayList arrayList;
        c();
        arrayList = this.f34508b;
        if (arrayList == null) {
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add((AbstractC1998d) it.next());
            }
            arrayList = arrayList2;
        }
        return arrayList.isEmpty() ? AbstractC1998d.f34511a : AbstractC1998d.a(arrayList.iterator(), arrayList.size());
    }

    public final String toString() {
        int i3;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        synchronized (this) {
            i3 = this.c + this.f34510e;
        }
        return String.format("<ByteString.Output@%s size=%d>", hexString, Integer.valueOf(i3));
    }

    @Override // java.io.OutputStream
    public final synchronized void write(int i3) {
        try {
            if (this.f34510e == this.f34509d.length) {
                a(1);
            }
            byte[] bArr = this.f34509d;
            int i10 = this.f34510e;
            this.f34510e = i10 + 1;
            bArr[i10] = (byte) i3;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // java.io.OutputStream
    public final synchronized void write(byte[] bArr, int i3, int i10) {
        try {
            byte[] bArr2 = this.f34509d;
            int length = bArr2.length;
            int i11 = this.f34510e;
            if (i10 <= length - i11) {
                System.arraycopy(bArr, i3, bArr2, i11, i10);
                this.f34510e += i10;
            } else {
                int length2 = bArr2.length - i11;
                System.arraycopy(bArr, i3, bArr2, i11, length2);
                int i12 = i10 - length2;
                a(i12);
                System.arraycopy(bArr, i3 + length2, this.f34509d, 0, i12);
                this.f34510e = i12;
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
