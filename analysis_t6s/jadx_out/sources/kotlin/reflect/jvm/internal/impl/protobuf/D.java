package kotlin.reflect.jvm.internal.impl.protobuf;

import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class D extends AbstractC1998d {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int[] f34485h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f34486b;
    public final AbstractC1998d c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AbstractC1998d f34487d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f34488e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f34489f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f34490g = 0;

    static {
        ArrayList arrayList = new ArrayList();
        int i3 = 1;
        int i10 = 1;
        while (i3 > 0) {
            arrayList.add(Integer.valueOf(i3));
            int i11 = i10 + i3;
            i10 = i3;
            i3 = i11;
        }
        arrayList.add(Integer.MAX_VALUE);
        f34485h = new int[arrayList.size()];
        int i12 = 0;
        while (true) {
            int[] iArr = f34485h;
            if (i12 >= iArr.length) {
                return;
            }
            iArr[i12] = ((Integer) arrayList.get(i12)).intValue();
            i12++;
        }
    }

    public D(AbstractC1998d abstractC1998d, AbstractC1998d abstractC1998d2) {
        this.c = abstractC1998d;
        this.f34487d = abstractC1998d2;
        int size = abstractC1998d.size();
        this.f34488e = size;
        this.f34486b = abstractC1998d2.size() + size;
        this.f34489f = Math.max(abstractC1998d.f(), abstractC1998d2.f()) + 1;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractC1998d
    public final void e(byte[] bArr, int i3, int i10, int i11) {
        int i12 = i3 + i11;
        AbstractC1998d abstractC1998d = this.c;
        int i13 = this.f34488e;
        if (i12 <= i13) {
            abstractC1998d.e(bArr, i3, i10, i11);
            return;
        }
        AbstractC1998d abstractC1998d2 = this.f34487d;
        if (i3 >= i13) {
            abstractC1998d2.e(bArr, i3 - i13, i10, i11);
            return;
        }
        int i14 = i13 - i3;
        abstractC1998d.e(bArr, i3, i10, i14);
        abstractC1998d2.e(bArr, 0, i10 + i14, i11 - i14);
    }

    public final boolean equals(Object obj) {
        int iN;
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC1998d) {
            AbstractC1998d abstractC1998d = (AbstractC1998d) obj;
            int size = abstractC1998d.size();
            int i3 = this.f34486b;
            if (i3 == size) {
                if (i3 == 0) {
                    return true;
                }
                if (this.f34490g == 0 || (iN = abstractC1998d.n()) == 0 || this.f34490g == iN) {
                    com.google.common.base.k kVar = new com.google.common.base.k(this);
                    w wVarA = kVar.a();
                    com.google.common.base.k kVar2 = new com.google.common.base.k(abstractC1998d);
                    w wVarA2 = kVar2.a();
                    int i10 = 0;
                    int i11 = 0;
                    int i12 = 0;
                    while (true) {
                        int length = wVarA.f34549b.length - i10;
                        int length2 = wVarA2.f34549b.length - i11;
                        int iMin = Math.min(length, length2);
                        if (!(i10 == 0 ? wVarA.r(wVarA2, i11, iMin) : wVarA2.r(wVarA, i10, iMin))) {
                            break;
                        }
                        i12 += iMin;
                        if (i12 >= i3) {
                            if (i12 == i3) {
                                return true;
                            }
                            throw new IllegalStateException();
                        }
                        if (iMin == length) {
                            wVarA = kVar.a();
                            i10 = 0;
                        } else {
                            i10 += iMin;
                        }
                        if (iMin == length2) {
                            wVarA2 = kVar2.a();
                            i11 = 0;
                        } else {
                            i11 += iMin;
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractC1998d
    public final int f() {
        return this.f34489f;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractC1998d
    public final boolean g() {
        return this.f34486b >= f34485h[this.f34489f];
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractC1998d
    public final boolean h() {
        int iK = this.c.k(0, 0, this.f34488e);
        AbstractC1998d abstractC1998d = this.f34487d;
        return abstractC1998d.k(iK, 0, abstractC1998d.size()) == 0;
    }

    public final int hashCode() {
        int iJ = this.f34490g;
        if (iJ == 0) {
            int i3 = this.f34486b;
            iJ = j(i3, 0, i3);
            if (iJ == 0) {
                iJ = 1;
            }
            this.f34490g = iJ;
        }
        return iJ;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new C(this);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractC1998d
    public final int j(int i3, int i10, int i11) {
        int i12 = i10 + i11;
        AbstractC1998d abstractC1998d = this.c;
        int i13 = this.f34488e;
        if (i12 <= i13) {
            return abstractC1998d.j(i3, i10, i11);
        }
        AbstractC1998d abstractC1998d2 = this.f34487d;
        if (i10 >= i13) {
            return abstractC1998d2.j(i3, i10 - i13, i11);
        }
        int i14 = i13 - i10;
        return abstractC1998d2.j(abstractC1998d.j(i3, i10, i14), 0, i11 - i14);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractC1998d
    public final int k(int i3, int i10, int i11) {
        int i12 = i10 + i11;
        AbstractC1998d abstractC1998d = this.c;
        int i13 = this.f34488e;
        if (i12 <= i13) {
            return abstractC1998d.k(i3, i10, i11);
        }
        AbstractC1998d abstractC1998d2 = this.f34487d;
        if (i10 >= i13) {
            return abstractC1998d2.k(i3, i10 - i13, i11);
        }
        int i14 = i13 - i10;
        return abstractC1998d2.k(abstractC1998d.k(i3, i10, i14), 0, i11 - i14);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractC1998d
    public final int n() {
        return this.f34490g;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractC1998d
    public final String o() {
        byte[] bArr;
        int i3 = this.f34486b;
        if (i3 == 0) {
            bArr = s.f34544a;
        } else {
            byte[] bArr2 = new byte[i3];
            e(bArr2, 0, 0, i3);
            bArr = bArr2;
        }
        return new String(bArr, "UTF-8");
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractC1998d
    public final void q(OutputStream outputStream, int i3, int i10) {
        int i11 = i3 + i10;
        AbstractC1998d abstractC1998d = this.c;
        int i12 = this.f34488e;
        if (i11 <= i12) {
            abstractC1998d.q(outputStream, i3, i10);
            return;
        }
        AbstractC1998d abstractC1998d2 = this.f34487d;
        if (i3 >= i12) {
            abstractC1998d2.q(outputStream, i3 - i12, i10);
            return;
        }
        int i13 = i12 - i3;
        abstractC1998d.q(outputStream, i3, i13);
        abstractC1998d2.q(outputStream, 0, i10 - i13);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractC1998d
    public final int size() {
        return this.f34486b;
    }
}
