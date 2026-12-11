package p130jd;

import androidx.compose.foundation.text.o;
import com.realsil.sdk.bbpro.params.Mmi;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.math.BigInteger;
import java.util.concurrent.ConcurrentHashMap;
import org.bouncycastle.util.d;
import p082g1.a;

/* JADX INFO: renamed from: jd.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C1922q extends AbstractC1924t {
    public static final C1907b c = new C1907b(C1922q.class, 13);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ConcurrentHashMap f33690d = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f33691a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public byte[] f33692b;

    public C1922q(String str) {
        char cCharAt;
        if (str == null) {
            throw new NullPointerException("'identifier' cannot be null");
        }
        boolean zT = false;
        if (str.length() >= 3 && str.charAt(1) == '.' && (cCharAt = str.charAt(0)) >= '0' && cCharAt <= '2') {
            zT = C1925u.t(2, str);
        }
        if (!zT) {
            throw new IllegalArgumentException(o.C("string ", str, " not an OID"));
        }
        this.f33691a = str;
    }

    public static C1922q s(byte[] bArr, boolean z10) {
        C1922q c1922q = (C1922q) f33690d.get(new C1921p(bArr));
        return c1922q == null ? new C1922q(bArr, z10) : c1922q;
    }

    public static C1922q v(Object obj) {
        if (obj == null || (obj instanceof C1922q)) {
            return (C1922q) obj;
        }
        if (obj instanceof InterfaceC1912g) {
            AbstractC1924t abstractC1924tE = ((InterfaceC1912g) obj).e();
            if (abstractC1924tE instanceof C1922q) {
                return (C1922q) abstractC1924tE;
            }
        } else if (obj instanceof byte[]) {
            try {
                return (C1922q) c.Y0((byte[]) obj);
            } catch (IOException e10) {
                throw new IllegalArgumentException("failed to construct object identifier from byte[]: " + e10.getMessage());
            }
        }
        throw new IllegalArgumentException("illegal object in getInstance: ".concat(obj.getClass().getName()));
    }

    @Override // p130jd.AbstractC1924t
    public final boolean h(AbstractC1924t abstractC1924t) {
        if (abstractC1924t == this) {
            return true;
        }
        if (!(abstractC1924t instanceof C1922q)) {
            return false;
        }
        return this.f33691a.equals(((C1922q) abstractC1924t).f33691a);
    }

    @Override // p130jd.AbstractC1924t, p130jd.AbstractC1919n
    public final int hashCode() {
        return this.f33691a.hashCode();
    }

    @Override // p130jd.AbstractC1924t
    public final void i(a aVar, boolean z10) throws IOException {
        aVar.p(6, u(), z10);
    }

    @Override // p130jd.AbstractC1924t
    public final boolean j() {
        return false;
    }

    @Override // p130jd.AbstractC1924t
    public final int n(boolean z10) {
        return a.i(u().length, z10);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x005b  */
    /* JADX WARN: Code duplicated, block: B:20:0x005d  */
    /* JADX WARN: Code duplicated, block: B:21:0x005f  */
    /* JADX WARN: Code duplicated, block: B:23:0x0065  */
    /* JADX WARN: Code duplicated, block: B:24:0x006b  */
    /* JADX WARN: Code duplicated, block: B:28:0x007e A[LOOP:0: B:18:0x0059->B:28:0x007e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:31:0x0079 A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x0079 -> B:16:0x0044). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final void t(java.io.ByteArrayOutputStream r12) {
        /*
            r11 = this;
            java.lang.String r0 = r11.f33691a
            r1 = 46
            r2 = 0
            int r3 = r0.indexOf(r1, r2)
            r4 = -1
            if (r3 != r4) goto L12
            java.lang.String r2 = r0.substring(r2)
            r3 = r4
            goto L18
        L12:
            java.lang.String r2 = r0.substring(r2, r3)
            int r3 = r3 + 1
        L18:
            int r2 = java.lang.Integer.parseInt(r2)
            int r2 = r2 * 40
            r5 = 0
            if (r3 != r4) goto L24
            r6 = r3
            r3 = r5
            goto L36
        L24:
            int r6 = r0.indexOf(r1, r3)
            if (r6 != r4) goto L30
            java.lang.String r3 = r0.substring(r3)
            r6 = r4
            goto L36
        L30:
            java.lang.String r3 = r0.substring(r3, r6)
            int r6 = r6 + 1
        L36:
            int r7 = r3.length()
            r8 = 18
            if (r7 > r8) goto L48
            long r9 = (long) r2
            long r2 = java.lang.Long.parseLong(r3)
            long r2 = r2 + r9
        L44:
            p130jd.C1925u.u(r12, r2)
            goto L59
        L48:
            java.math.BigInteger r7 = new java.math.BigInteger
            r7.<init>(r3)
            long r2 = (long) r2
            java.math.BigInteger r2 = java.math.BigInteger.valueOf(r2)
            java.math.BigInteger r2 = r7.add(r2)
            p130jd.C1925u.v(r12, r2)
        L59:
            if (r6 == r4) goto L87
            if (r6 != r4) goto L5f
            r2 = r5
            goto L73
        L5f:
            int r2 = r0.indexOf(r1, r6)
            if (r2 != r4) goto L6b
            java.lang.String r2 = r0.substring(r6)
            r6 = r4
            goto L73
        L6b:
            java.lang.String r3 = r0.substring(r6, r2)
            int r2 = r2 + 1
            r6 = r2
            r2 = r3
        L73:
            int r3 = r2.length()
            if (r3 > r8) goto L7e
            long r2 = java.lang.Long.parseLong(r2)
            goto L44
        L7e:
            java.math.BigInteger r3 = new java.math.BigInteger
            r3.<init>(r2)
            p130jd.C1925u.v(r12, r3)
            goto L59
        L87:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p130jd.C1922q.t(java.io.ByteArrayOutputStream):void");
    }

    public final String toString() {
        return this.f33691a;
    }

    public final synchronized byte[] u() {
        try {
            if (this.f33692b == null) {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                t(byteArrayOutputStream);
                this.f33692b = byteArrayOutputStream.toByteArray();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f33692b;
    }

    public final C1922q w() {
        C1921p c1921p = new C1921p(u());
        ConcurrentHashMap concurrentHashMap = f33690d;
        C1922q c1922q = (C1922q) concurrentHashMap.get(c1921p);
        if (c1922q != null) {
            return c1922q;
        }
        C1922q c1922q2 = (C1922q) concurrentHashMap.putIfAbsent(c1921p, this);
        return c1922q2 == null ? this : c1922q2;
    }

    public C1922q(String str, C1922q c1922q) {
        if (C1925u.t(0, str)) {
            this.f33691a = o.u(new StringBuilder(), c1922q.f33691a, ".", str);
            return;
        }
        throw new IllegalArgumentException(o.C("string ", str, " not a valid OID branch"));
    }

    public C1922q(byte[] bArr, boolean z10) {
        boolean z11;
        byte[] bArr2 = bArr;
        StringBuffer stringBuffer = new StringBuffer();
        boolean z12 = true;
        long j = 0;
        BigInteger bigIntegerShiftLeft = null;
        for (int i3 = 0; i3 != bArr2.length; i3++) {
            byte b10 = bArr2[i3];
            if (j <= 72057594037927808L) {
                z11 = z12;
                long j2 = j + ((long) (b10 & Mmi.BBPro.AU_MMI_RWS_ENGAGED_COUNT));
                if ((b10 & 128) == 0) {
                    if (z11) {
                        if (j2 < 40) {
                            stringBuffer.append('0');
                        } else if (j2 < 80) {
                            stringBuffer.append('1');
                            j2 -= 40;
                        } else {
                            stringBuffer.append('2');
                            j2 -= 80;
                        }
                        z12 = false;
                    } else {
                        z12 = z11;
                    }
                    stringBuffer.append('.');
                    stringBuffer.append(j2);
                    j = 0;
                } else {
                    j = j2 << 7;
                    z12 = z11;
                }
            } else {
                z11 = z12;
                BigInteger bigIntegerOr = (bigIntegerShiftLeft == null ? BigInteger.valueOf(j) : bigIntegerShiftLeft).or(BigInteger.valueOf(b10 & Mmi.BBPro.AU_MMI_RWS_ENGAGED_COUNT));
                if ((b10 & 128) == 0) {
                    if (z11) {
                        stringBuffer.append('2');
                        bigIntegerOr = bigIntegerOr.subtract(BigInteger.valueOf(80L));
                        z12 = false;
                    } else {
                        z12 = z11;
                    }
                    stringBuffer.append('.');
                    stringBuffer.append(bigIntegerOr);
                    j = 0;
                    bigIntegerShiftLeft = null;
                } else {
                    bigIntegerShiftLeft = bigIntegerOr.shiftLeft(7);
                    z12 = z11;
                }
            }
        }
        this.f33691a = stringBuffer.toString();
        this.f33692b = z10 ? d.b(bArr2) : bArr2;
    }
}
