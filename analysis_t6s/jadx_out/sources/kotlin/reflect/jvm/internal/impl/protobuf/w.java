package kotlin.reflect.jvm.internal.impl.protobuf;

import androidx.appcompat.widget.d1;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public class w extends AbstractC1998d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f34549b;
    public int c = 0;

    public w(byte[] bArr) {
        this.f34549b = bArr;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractC1998d
    public void e(byte[] bArr, int i3, int i10, int i11) {
        System.arraycopy(this.f34549b, i3, bArr, i10, i11);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC1998d) || size() != ((AbstractC1998d) obj).size()) {
            return false;
        }
        if (size() == 0) {
            return true;
        }
        if (obj instanceof w) {
            return r((w) obj, 0, size());
        }
        if (obj instanceof D) {
            return obj.equals(this);
        }
        String strValueOf = String.valueOf(obj.getClass());
        throw new IllegalArgumentException(d1.p("Has a new type of ByteString been created? Found ", strValueOf, new StringBuilder(strValueOf.length() + 49)));
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractC1998d
    public final int f() {
        return 0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractC1998d
    public final boolean g() {
        return true;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractC1998d
    public final boolean h() {
        byte[] bArr = this.f34549b;
        return H.c(bArr, 0, bArr.length) == 0;
    }

    public final int hashCode() {
        int iJ = this.c;
        if (iJ == 0) {
            int size = size();
            iJ = j(size, 0, size);
            if (iJ == 0) {
                iJ = 1;
            }
            this.c = iJ;
        }
        return iJ;
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return new v(this);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractC1998d
    public final int j(int i3, int i10, int i11) {
        for (int i12 = i10; i12 < i10 + i11; i12++) {
            i3 = (i3 * 31) + this.f34549b[i12];
        }
        return i3;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0018, code lost:
    
        if (r0[r9] > (-65)) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x001c, code lost:
    
        r9 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0049, code lost:
    
        if (r0[r9] > (-65)) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0092, code lost:
    
        if (r0[r8] > (-65)) goto L59;
     */
    @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractC1998d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int k(int r8, int r9, int r10) {
        /*
            r7 = this;
            int r10 = r10 + r9
            byte[] r0 = r7.f34549b
            if (r8 == 0) goto L95
            if (r9 < r10) goto L8
            return r8
        L8:
            byte r1 = (byte) r8
            r2 = -32
            r3 = -1
            r4 = -65
            if (r1 >= r2) goto L1f
            r8 = -62
            if (r1 < r8) goto L94
            int r8 = r9 + 1
            r9 = r0[r9]
            if (r9 <= r4) goto L1c
            goto L94
        L1c:
            r9 = r8
            goto L95
        L1f:
            r5 = -16
            if (r1 >= r5) goto L4c
            int r8 = r8 >> 8
            int r8 = ~r8
            byte r8 = (byte) r8
            if (r8 != 0) goto L37
            int r8 = r9 + 1
            r9 = r0[r9]
            if (r8 < r10) goto L34
            int r8 = kotlin.reflect.jvm.internal.impl.protobuf.H.a(r1, r9)
            return r8
        L34:
            r6 = r9
            r9 = r8
            r8 = r6
        L37:
            if (r8 > r4) goto L94
            r5 = -96
            if (r1 != r2) goto L3f
            if (r8 < r5) goto L94
        L3f:
            r2 = -19
            if (r1 != r2) goto L45
            if (r8 >= r5) goto L94
        L45:
            int r8 = r9 + 1
            r9 = r0[r9]
            if (r9 <= r4) goto L1c
            goto L94
        L4c:
            int r2 = r8 >> 8
            int r2 = ~r2
            byte r2 = (byte) r2
            if (r2 != 0) goto L5f
            int r8 = r9 + 1
            r2 = r0[r9]
            if (r8 < r10) goto L5d
            int r8 = kotlin.reflect.jvm.internal.impl.protobuf.H.a(r1, r2)
            return r8
        L5d:
            r9 = 0
            goto L65
        L5f:
            int r8 = r8 >> 16
            byte r8 = (byte) r8
            r6 = r9
            r9 = r8
            r8 = r6
        L65:
            if (r9 != 0) goto L81
            int r9 = r8 + 1
            r8 = r0[r8]
            if (r9 < r10) goto L7e
            r9 = -12
            if (r1 > r9) goto L7d
            if (r2 > r4) goto L7d
            if (r8 <= r4) goto L76
            goto L7d
        L76:
            int r9 = r2 << 8
            r9 = r9 ^ r1
            int r8 = r8 << 16
            r8 = r8 ^ r9
            return r8
        L7d:
            return r3
        L7e:
            r6 = r9
            r9 = r8
            r8 = r6
        L81:
            if (r2 > r4) goto L94
            int r1 = r1 << 28
            int r2 = r2 + 112
            int r2 = r2 + r1
            int r1 = r2 >> 30
            if (r1 != 0) goto L94
            if (r9 > r4) goto L94
            int r9 = r8 + 1
            r8 = r0[r8]
            if (r8 <= r4) goto L95
        L94:
            return r3
        L95:
            int r8 = kotlin.reflect.jvm.internal.impl.protobuf.H.c(r0, r9, r10)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.protobuf.w.k(int, int, int):int");
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractC1998d
    public final int n() {
        return this.c;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractC1998d
    public final String o() {
        byte[] bArr = this.f34549b;
        return new String(bArr, 0, bArr.length, "UTF-8");
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractC1998d
    public final void q(OutputStream outputStream, int i3, int i10) throws IOException {
        outputStream.write(this.f34549b, i3, i10);
    }

    public final boolean r(w wVar, int i3, int i10) {
        byte[] bArr = wVar.f34549b;
        int length = bArr.length;
        byte[] bArr2 = this.f34549b;
        if (i10 > length) {
            int length2 = bArr2.length;
            StringBuilder sb2 = new StringBuilder(40);
            sb2.append("Length too large: ");
            sb2.append(i10);
            sb2.append(length2);
            throw new IllegalArgumentException(sb2.toString());
        }
        if (i3 + i10 <= bArr.length) {
            int i11 = 0;
            while (i11 < i10) {
                if (bArr2[i11] != bArr[i3]) {
                    return false;
                }
                i11++;
                i3++;
            }
            return true;
        }
        int length3 = wVar.f34549b.length;
        StringBuilder sb3 = new StringBuilder(59);
        sb3.append("Ran off end of other: ");
        sb3.append(i3);
        sb3.append(", ");
        sb3.append(i10);
        throw new IllegalArgumentException(d1.r(sb3, length3, ", "));
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractC1998d
    public int size() {
        return this.f34549b.length;
    }
}
