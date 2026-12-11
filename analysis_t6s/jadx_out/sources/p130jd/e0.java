package p130jd;

import com.realsil.sdk.bbpro.params.Mmi;
import java.io.IOException;
import java.util.Arrays;
import okio.Utf8;
import org.bouncycastle.util.d;
import org.bouncycastle.util.h;
import p082g1.a;
import se.c;

/* JADX INFO: loaded from: classes5.dex */
public final class e0 extends AbstractC1924t implements InterfaceC1929y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f33664a;

    static {
        new C1907b(e0.class, 21);
    }

    public e0(byte[] bArr) {
        this.f33664a = bArr;
    }

    @Override // p130jd.InterfaceC1929y
    public final String getString() {
        String str = h.f36694a;
        byte[] bArr = this.f33664a;
        int length = bArr.length;
        char[] cArr = new char[length];
        short[] sArr = c.f37709a;
        int i3 = 0;
        int i10 = 0;
        loop0: while (i3 < bArr.length) {
            int i11 = i3 + 1;
            byte b10 = bArr[i3];
            if (b10 < 0) {
                short s10 = c.f37709a[b10 & Mmi.BBPro.AU_MMI_RWS_ENGAGED_COUNT];
                int i12 = s10 >>> 8;
                byte b11 = (byte) s10;
                while (true) {
                    if (b11 >= 0) {
                        if (i11 < bArr.length) {
                            int i13 = i11 + 1;
                            byte b12 = bArr[i11];
                            i12 = (i12 << 6) | (b12 & Utf8.REPLACEMENT_BYTE);
                            b11 = c.f37710b[b11 + ((b12 & 255) >>> 4)];
                            i11 = i13;
                        }
                    } else if (b11 != -2) {
                        if (i12 <= 65535) {
                            if (i10 < length) {
                                cArr[i10] = (char) i12;
                                i10++;
                                i3 = i11;
                            }
                        } else if (i10 < length - 1) {
                            int i14 = i10 + 1;
                            cArr[i10] = (char) ((i12 >>> 10) + Utf8.HIGH_SURROGATE_HEADER);
                            i10 += 2;
                            cArr[i14] = (char) ((i12 & 1023) | Utf8.LOG_SURROGATE_HEADER);
                            i3 = i11;
                        }
                    }
                    i10 = -1;
                    break;
                }
            }
            if (i10 >= length) {
                i10 = -1;
                break;
            }
            cArr[i10] = (char) b10;
            i3 = i11;
            i10++;
        }
        if (i10 >= 0) {
            return new String(cArr, 0, i10);
        }
        throw new IllegalArgumentException("Invalid UTF-8 input");
    }

    @Override // p130jd.AbstractC1924t
    public final boolean h(AbstractC1924t abstractC1924t) {
        if (abstractC1924t instanceof e0) {
            return Arrays.equals(this.f33664a, ((e0) abstractC1924t).f33664a);
        }
        return false;
    }

    @Override // p130jd.AbstractC1924t, p130jd.AbstractC1919n
    public final int hashCode() {
        return d.h(this.f33664a);
    }

    @Override // p130jd.AbstractC1924t
    public final void i(a aVar, boolean z10) throws IOException {
        aVar.p(12, this.f33664a, z10);
    }

    @Override // p130jd.AbstractC1924t
    public final boolean j() {
        return false;
    }

    @Override // p130jd.AbstractC1924t
    public final int n(boolean z10) {
        return a.i(this.f33664a.length, z10);
    }

    public final String toString() {
        return getString();
    }
}
