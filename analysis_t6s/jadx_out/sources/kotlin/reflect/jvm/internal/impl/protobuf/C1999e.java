package kotlin.reflect.jvm.internal.impl.protobuf;

import com.realsil.sdk.bbpro.params.Mmi;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.protobuf.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class C1999e {
    public int c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final InputStream f34515e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f34516f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f34519i;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f34518h = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f34512a = new byte[4096];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f34513b = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f34514d = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f34517g = 0;

    public C1999e(InputStream inputStream) {
        this.f34515e = inputStream;
    }

    public final int a() {
        int i3 = this.f34518h;
        if (i3 == Integer.MAX_VALUE) {
            return -1;
        }
        return i3 - (this.f34517g + this.f34514d);
    }

    public final void b(int i3) {
        this.f34518h = i3;
        n();
    }

    public final int c(int i3) throws InvalidProtocolBufferException {
        if (i3 < 0) {
            throw InvalidProtocolBufferException.negativeSize();
        }
        int i10 = this.f34517g + this.f34514d + i3;
        int i11 = this.f34518h;
        if (i10 > i11) {
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        this.f34518h = i10;
        n();
        return i11;
    }

    public final w d() {
        int iJ = j();
        int i3 = this.f34513b;
        int i10 = this.f34514d;
        if (iJ > i3 - i10 || iJ <= 0) {
            return iJ == 0 ? AbstractC1998d.f34511a : new w(g(iJ));
        }
        byte[] bArr = new byte[iJ];
        System.arraycopy(this.f34512a, i10, bArr, 0, iJ);
        w wVar = new w(bArr);
        this.f34514d += iJ;
        return wVar;
    }

    public final int e() {
        return j();
    }

    public final y f(A a2, C2002h c2002h) throws InvalidProtocolBufferException {
        int iJ = j();
        if (this.f34519i >= 64) {
            throw InvalidProtocolBufferException.recursionLimitExceeded();
        }
        int iC = c(iJ);
        this.f34519i++;
        y yVar = (y) a2.a(this, c2002h);
        if (this.f34516f != 0) {
            throw InvalidProtocolBufferException.invalidEndTag();
        }
        this.f34519i--;
        b(iC);
        return yVar;
    }

    public final byte[] g(int i3) throws InvalidProtocolBufferException {
        if (i3 <= 0) {
            if (i3 == 0) {
                return s.f34544a;
            }
            throw InvalidProtocolBufferException.negativeSize();
        }
        int i10 = this.f34517g;
        int i11 = this.f34514d;
        int i12 = i10 + i11 + i3;
        int i13 = this.f34518h;
        if (i12 > i13) {
            q((i13 - i10) - i11);
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        byte[] bArr = this.f34512a;
        if (i3 < 4096) {
            byte[] bArr2 = new byte[i3];
            int i14 = this.f34513b - i11;
            System.arraycopy(bArr, i11, bArr2, 0, i14);
            this.f34514d = this.f34513b;
            int i15 = i3 - i14;
            if (i15 > 0) {
                o(i15);
            }
            System.arraycopy(bArr, 0, bArr2, i14, i15);
            this.f34514d = i15;
            return bArr2;
        }
        int i16 = this.f34513b;
        this.f34517g = i10 + i16;
        this.f34514d = 0;
        this.f34513b = 0;
        int length = i16 - i11;
        int i17 = i3 - length;
        ArrayList<byte[]> arrayList = new ArrayList();
        while (i17 > 0) {
            int iMin = Math.min(i17, 4096);
            byte[] bArr3 = new byte[iMin];
            int i18 = 0;
            while (i18 < iMin) {
                InputStream inputStream = this.f34515e;
                int i19 = inputStream == null ? -1 : inputStream.read(bArr3, i18, iMin - i18);
                if (i19 == -1) {
                    throw InvalidProtocolBufferException.truncatedMessage();
                }
                this.f34517g += i19;
                i18 += i19;
            }
            i17 -= iMin;
            arrayList.add(bArr3);
        }
        byte[] bArr4 = new byte[i3];
        System.arraycopy(bArr, i11, bArr4, 0, length);
        for (byte[] bArr5 : arrayList) {
            System.arraycopy(bArr5, 0, bArr4, length, bArr5.length);
            length += bArr5.length;
        }
        return bArr4;
    }

    public final int h() throws InvalidProtocolBufferException {
        int i3 = this.f34514d;
        if (this.f34513b - i3 < 4) {
            o(4);
            i3 = this.f34514d;
        }
        this.f34514d = i3 + 4;
        byte[] bArr = this.f34512a;
        return ((bArr[i3 + 3] & 255) << 24) | (bArr[i3] & 255) | ((bArr[i3 + 1] & 255) << 8) | ((bArr[i3 + 2] & 255) << 16);
    }

    public final long i() throws InvalidProtocolBufferException {
        int i3 = this.f34514d;
        if (this.f34513b - i3 < 8) {
            o(8);
            i3 = this.f34514d;
        }
        this.f34514d = i3 + 8;
        byte[] bArr = this.f34512a;
        return ((((long) bArr[i3 + 7]) & 255) << 56) | (((long) bArr[i3]) & 255) | ((((long) bArr[i3 + 1]) & 255) << 8) | ((((long) bArr[i3 + 2]) & 255) << 16) | ((((long) bArr[i3 + 3]) & 255) << 24) | ((((long) bArr[i3 + 4]) & 255) << 32) | ((((long) bArr[i3 + 5]) & 255) << 40) | ((((long) bArr[i3 + 6]) & 255) << 48);
    }

    public final int j() {
        int i3;
        int i10 = this.f34514d;
        int i11 = this.f34513b;
        if (i11 != i10) {
            int i12 = i10 + 1;
            byte[] bArr = this.f34512a;
            byte b10 = bArr[i10];
            if (b10 >= 0) {
                this.f34514d = i12;
                return b10;
            }
            if (i11 - i12 >= 9) {
                int i13 = i10 + 2;
                int i14 = (bArr[i12] << 7) ^ b10;
                long j = i14;
                if (j < 0) {
                    i3 = (int) ((-128) ^ j);
                } else {
                    int i15 = i10 + 3;
                    int i16 = (bArr[i13] << 14) ^ i14;
                    long j2 = i16;
                    if (j2 >= 0) {
                        i3 = (int) (16256 ^ j2);
                    } else {
                        int i17 = i10 + 4;
                        int i18 = i16 ^ (bArr[i15] << 21);
                        long j3 = i18;
                        if (j3 < 0) {
                            i3 = (int) ((-2080896) ^ j3);
                        } else {
                            i15 = i10 + 5;
                            byte b11 = bArr[i17];
                            int i19 = (int) (((long) (i18 ^ (b11 << BinaryMemcacheOpcodes.TOUCH))) ^ 266354560);
                            if (b11 < 0) {
                                i17 = i10 + 6;
                                if (bArr[i15] < 0) {
                                    i15 = i10 + 7;
                                    if (bArr[i17] < 0) {
                                        i17 = i10 + 8;
                                        if (bArr[i15] < 0) {
                                            i15 = i10 + 9;
                                            if (bArr[i17] < 0) {
                                                int i20 = i10 + 10;
                                                if (bArr[i15] >= 0) {
                                                    i13 = i20;
                                                    i3 = i19;
                                                }
                                            }
                                        }
                                    }
                                }
                                i3 = i19;
                            }
                            i3 = i19;
                        }
                        i13 = i17;
                    }
                    i13 = i15;
                }
                this.f34514d = i13;
                return i3;
            }
        }
        return (int) l();
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x00b6, code lost:
    
        if (r3[r2] < 0) goto L39;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long k() {
        /*
            r12 = this;
            int r0 = r12.f34514d
            int r1 = r12.f34513b
            if (r1 != r0) goto L8
            goto Lb8
        L8:
            int r2 = r0 + 1
            byte[] r3 = r12.f34512a
            r4 = r3[r0]
            if (r4 < 0) goto L14
            r12.f34514d = r2
            long r0 = (long) r4
            return r0
        L14:
            int r1 = r1 - r2
            r5 = 9
            if (r1 >= r5) goto L1b
            goto Lb8
        L1b:
            int r1 = r0 + 2
            r2 = r3[r2]
            int r2 = r2 << 7
            r2 = r2 ^ r4
            long r4 = (long) r2
            r6 = 0
            int r2 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r2 >= 0) goto L2e
            r2 = -128(0xffffffffffffff80, double:NaN)
        L2b:
            long r2 = r2 ^ r4
            goto Lc1
        L2e:
            int r2 = r0 + 3
            r1 = r3[r1]
            int r1 = r1 << 14
            long r8 = (long) r1
            long r4 = r4 ^ r8
            int r1 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r1 < 0) goto L42
            r0 = 16256(0x3f80, double:8.0315E-320)
        L3c:
            long r0 = r0 ^ r4
            r10 = r0
            r1 = r2
            r2 = r10
            goto Lc1
        L42:
            int r1 = r0 + 4
            r2 = r3[r2]
            int r2 = r2 << 21
            long r8 = (long) r2
            long r4 = r4 ^ r8
            int r2 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r2 >= 0) goto L52
            r2 = -2080896(0xffffffffffe03f80, double:NaN)
            goto L2b
        L52:
            int r2 = r0 + 5
            r1 = r3[r1]
            long r8 = (long) r1
            r1 = 28
            long r8 = r8 << r1
            long r4 = r4 ^ r8
            int r1 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r1 < 0) goto L63
            r0 = 266354560(0xfe03f80, double:1.315966377E-315)
            goto L3c
        L63:
            int r1 = r0 + 6
            r2 = r3[r2]
            long r8 = (long) r2
            r2 = 35
            long r8 = r8 << r2
            long r4 = r4 ^ r8
            int r2 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r2 >= 0) goto L76
            r2 = -34093383808(0xfffffff80fe03f80, double:NaN)
            goto L2b
        L76:
            int r2 = r0 + 7
            r1 = r3[r1]
            long r8 = (long) r1
            r1 = 42
            long r8 = r8 << r1
            long r4 = r4 ^ r8
            int r1 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r1 < 0) goto L89
            r0 = 4363953127296(0x3f80fe03f80, double:2.1560793202584E-311)
            goto L3c
        L89:
            int r1 = r0 + 8
            r2 = r3[r2]
            long r8 = (long) r2
            r2 = 49
            long r8 = r8 << r2
            long r4 = r4 ^ r8
            int r2 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r2 >= 0) goto L9c
            r2 = -558586000294016(0xfffe03f80fe03f80, double:NaN)
            goto L2b
        L9c:
            int r2 = r0 + 9
            r1 = r3[r1]
            long r8 = (long) r1
            r1 = 56
            long r8 = r8 << r1
            long r4 = r4 ^ r8
            r8 = 71499008037633920(0xfe03f80fe03f80, double:6.838959413692434E-304)
            long r4 = r4 ^ r8
            int r1 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r1 >= 0) goto Lbf
            int r1 = r0 + 10
            r0 = r3[r2]
            long r2 = (long) r0
            int r0 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r0 >= 0) goto Lbd
        Lb8:
            long r0 = r12.l()
            return r0
        Lbd:
            r2 = r4
            goto Lc1
        Lbf:
            r1 = r2
            goto Lbd
        Lc1:
            r12.f34514d = r1
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.protobuf.C1999e.k():long");
    }

    public final long l() throws InvalidProtocolBufferException {
        long j = 0;
        for (int i3 = 0; i3 < 64; i3 += 7) {
            if (this.f34514d == this.f34513b) {
                o(1);
            }
            int i10 = this.f34514d;
            this.f34514d = i10 + 1;
            byte b10 = this.f34512a[i10];
            j |= ((long) (b10 & Mmi.BBPro.AU_MMI_RWS_ENGAGED_COUNT)) << i3;
            if ((b10 & 128) == 0) {
                return j;
            }
        }
        throw InvalidProtocolBufferException.malformedVarint();
    }

    public final int m() throws InvalidProtocolBufferException {
        if (this.f34514d == this.f34513b && !r(1)) {
            this.f34516f = 0;
            return 0;
        }
        int iJ = j();
        this.f34516f = iJ;
        if ((iJ >>> 3) != 0) {
            return iJ;
        }
        throw InvalidProtocolBufferException.invalidTag();
    }

    public final void n() {
        int i3 = this.f34513b + this.c;
        this.f34513b = i3;
        int i10 = this.f34517g + i3;
        int i11 = this.f34518h;
        if (i10 <= i11) {
            this.c = 0;
            return;
        }
        int i12 = i10 - i11;
        this.c = i12;
        this.f34513b = i3 - i12;
    }

    public final void o(int i3) throws InvalidProtocolBufferException {
        if (!r(i3)) {
            throw InvalidProtocolBufferException.truncatedMessage();
        }
    }

    public final boolean p(int i3, C2000f c2000f) throws IOException {
        int iM;
        int i10 = i3 & 7;
        if (i10 == 0) {
            long jK = k();
            c2000f.t(i3);
            c2000f.u(jK);
            return true;
        }
        if (i10 == 1) {
            long jI = i();
            c2000f.t(i3);
            c2000f.s(jI);
            return true;
        }
        if (i10 == 2) {
            w wVarD = d();
            c2000f.t(i3);
            c2000f.t(wVarD.size());
            c2000f.p(wVarD);
            return true;
        }
        if (i10 != 3) {
            if (i10 == 4) {
                return false;
            }
            if (i10 != 5) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            int iH = h();
            c2000f.t(i3);
            c2000f.r(iH);
            return true;
        }
        c2000f.t(i3);
        do {
            iM = m();
            if (iM == 0) {
                break;
            }
        } while (p(iM, c2000f));
        int i11 = ((i3 >>> 3) << 3) | 4;
        if (this.f34516f != i11) {
            throw InvalidProtocolBufferException.invalidEndTag();
        }
        c2000f.t(i11);
        return true;
    }

    public final void q(int i3) throws InvalidProtocolBufferException {
        int i10 = this.f34513b;
        int i11 = this.f34514d;
        if (i3 <= i10 - i11 && i3 >= 0) {
            this.f34514d = i11 + i3;
            return;
        }
        if (i3 < 0) {
            throw InvalidProtocolBufferException.negativeSize();
        }
        int i12 = this.f34517g;
        int i13 = i12 + i11 + i3;
        int i14 = this.f34518h;
        if (i13 > i14) {
            q((i14 - i12) - i11);
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        int i15 = i10 - i11;
        this.f34514d = i10;
        o(1);
        while (true) {
            int i16 = i3 - i15;
            int i17 = this.f34513b;
            if (i16 <= i17) {
                this.f34514d = i16;
                return;
            } else {
                i15 += i17;
                this.f34514d = i17;
                o(1);
            }
        }
    }

    public final boolean r(int i3) throws IOException {
        InputStream inputStream;
        int i10 = this.f34514d;
        int i11 = i10 + i3;
        int i12 = this.f34513b;
        if (i11 <= i12) {
            StringBuilder sb2 = new StringBuilder(77);
            sb2.append("refillBuffer() called when ");
            sb2.append(i3);
            sb2.append(" bytes were already available in buffer");
            throw new IllegalStateException(sb2.toString());
        }
        if (this.f34517g + i10 + i3 <= this.f34518h && (inputStream = this.f34515e) != null) {
            byte[] bArr = this.f34512a;
            if (i10 > 0) {
                if (i12 > i10) {
                    System.arraycopy(bArr, i10, bArr, 0, i12 - i10);
                }
                this.f34517g += i10;
                this.f34513b -= i10;
                this.f34514d = 0;
            }
            int i13 = this.f34513b;
            int i14 = inputStream.read(bArr, i13, bArr.length - i13);
            if (i14 == 0 || i14 < -1 || i14 > bArr.length) {
                StringBuilder sb3 = new StringBuilder(102);
                sb3.append("InputStream#read(byte[]) returned invalid result: ");
                sb3.append(i14);
                sb3.append("\nThe InputStream implementation is buggy.");
                throw new IllegalStateException(sb3.toString());
            }
            if (i14 > 0) {
                this.f34513b += i14;
                if ((this.f34517g + i3) - 67108864 > 0) {
                    throw InvalidProtocolBufferException.sizeLimitExceeded();
                }
                n();
                if (this.f34513b >= i3) {
                    return true;
                }
                return r(i3);
            }
        }
        return false;
    }
}
