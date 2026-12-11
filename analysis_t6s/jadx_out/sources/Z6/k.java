package Z6;

import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import com.iflytek.sparkchain.utils.constants.ErrorCode;
import com.realsil.sdk.bbpro.params.Mmi;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class k {

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public byte[] f6743B;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public byte[] f6746E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public int f6747F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public int f6748G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public int f6749H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public int f6750I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public int f6751J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public int f6752K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public int f6753L;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public boolean f6756O;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public a f6758Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public a f6759R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public byte[] f6760S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public ArrayList f6761T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public byte[] f6762U;
    public ArrayList V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public byte[] f6763W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public ArrayList f6764X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public int f6765Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public int f6766Z;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f6769b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public int f6770b0;
    public a c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f6772d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f6774e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f6778h;
    public boolean k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f6780l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f6782n;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f6785q;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f6776f = 3;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f6777g = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f6779i = 0;
    public int j = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f6781m = 1;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f6783o = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f6784p = true;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f6786r = false;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f6787s = 0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f6788t = false;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f6789u = 0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f6790v = 0;
    public int w = 0;
    public boolean x = false;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f6791y = true;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f6792z = false;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public boolean f6742A = false;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public int f6744C = 256;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public int f6745D = 0;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public int f6754M = 0;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public int f6755N = 1;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public int f6757P = 0;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public int f6768a0 = -1;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public boolean f6771c0 = false;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public boolean f6773d0 = false;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public boolean f6775e0 = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f6767a = p000a.a.f6898b;

    public k(int i3) {
        this.f6769b = i3;
        z(2);
        this.f6758Q = new a(0);
        this.f6759R = new a(0);
        this.c = new a(1);
    }

    public final void A(byte[] bArr) {
        a aVar = new a(1);
        if (bArr != null && bArr.length >= 7) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
            byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
            aVar.f6650b = true;
            byteBufferWrap.get();
            aVar.c = byteBufferWrap.getShort();
            aVar.f6651d = byteBufferWrap.getShort() & 65535;
            byteBufferWrap.getShort();
        }
        this.c = aVar;
    }

    public final void a() {
        if (this.f6754M == 0) {
            this.f6756O = false;
            return;
        }
        this.f6757P = 0;
        for (int i3 = 0; i3 < 16; i3++) {
            int i10 = (this.f6754M >> (i3 * 2)) & 3;
            if (i10 == 1) {
                if (this.f6757P == 0) {
                    this.f6757P = 2;
                }
            } else if (i10 == 2) {
                this.f6757P = 1;
            }
        }
        this.f6756O = this.f6757P != 0;
        if (this.f6767a) {
            F6.b.i(String.format("imageVersionIndicator = 0x%08x, bankEnabled=%b, updateBankIndicator=0x%02X", Integer.valueOf(this.f6754M), Boolean.valueOf(this.f6756O), Integer.valueOf(this.f6757P)));
        }
    }

    public final void b(int i3, byte[] bArr) {
        int length = bArr.length - i3;
        byte[] bArr2 = this.f6760S;
        if (bArr2 == null || bArr2.length <= 0) {
            byte[] bArr3 = new byte[length];
            this.f6760S = bArr3;
            System.arraycopy(bArr, i3, bArr3, 0, length);
        } else {
            byte[] bArr4 = new byte[bArr2.length + length];
            System.arraycopy(bArr2, 0, bArr4, 0, bArr2.length);
            System.arraycopy(bArr, i3, bArr4, this.f6760S.length, length);
            this.f6760S = bArr4;
        }
        this.f6761T = p078fc.b.b0(this.f6769b, this.f6777g, this.f6757P, this.f6754M, this.f6760S, this.f6763W, this.f6775e0);
    }

    public final void c(byte[] bArr) {
        byte[] bArr2 = this.f6763W;
        if (bArr2 == null || bArr2.length == 0) {
            this.f6763W = bArr;
        } else {
            byte[] bArr3 = new byte[bArr2.length + bArr.length];
            System.arraycopy(bArr2, 0, bArr3, 0, bArr2.length);
            System.arraycopy(bArr, 0, bArr3, this.f6763W.length, bArr.length);
            this.f6763W = bArr3;
        }
        this.f6761T = p078fc.b.b0(this.f6769b, this.f6777g, this.f6757P, this.f6754M, this.f6760S, this.f6763W, this.f6775e0);
    }

    public final void d(byte[] bArr) {
        int i3 = this.f6769b;
        if (i3 == 20 || i3 == 21 || i3 == 22) {
            if (bArr == null || bArr.length < 1) {
                return;
            }
            if (bArr[0] == 0) {
                b(1, bArr);
                return;
            } else {
                e(bArr);
                return;
            }
        }
        if (i3 == 16) {
            if (this.f6777g < 4) {
                b(0, bArr);
                return;
            }
            if (bArr == null || bArr.length < 1) {
                return;
            }
            if (bArr[0] == 0) {
                b(1, bArr);
                return;
            } else {
                e(bArr);
                return;
            }
        }
        if (i3 != 17 || this.f6777g < 6) {
            b(0, bArr);
            return;
        }
        if (bArr == null || bArr.length < 1) {
            return;
        }
        if (bArr[0] == 0) {
            b(1, bArr);
        } else {
            e(bArr);
        }
    }

    public final void e(byte[] bArr) {
        int length = bArr.length - 1;
        byte[] bArr2 = this.f6762U;
        if (bArr2 == null || bArr2.length <= 0) {
            byte[] bArr3 = new byte[length];
            this.f6762U = bArr3;
            System.arraycopy(bArr, 1, bArr3, 0, length);
        } else {
            byte[] bArr4 = new byte[bArr2.length + bArr.length];
            System.arraycopy(bArr2, 0, bArr4, 0, bArr2.length);
            System.arraycopy(bArr, 1, bArr4, this.f6762U.length, bArr.length - 1);
            this.f6762U = bArr4;
        }
        this.V = p078fc.b.b0(this.f6769b, this.f6777g, this.f6757P, this.f6754M, this.f6762U, this.f6763W, this.f6775e0);
    }

    public final void f() {
        int i3 = this.f6777g;
        if (i3 == 0) {
            if (this.f6783o == 1) {
                this.f6755N = 2;
                return;
            } else {
                this.f6755N = 1;
                return;
            }
        }
        if (i3 == 1) {
            if (this.f6783o != 1) {
                this.f6755N = 1;
                return;
            } else if (this.f6745D != 0) {
                this.f6755N = 3;
                return;
            } else {
                this.f6755N = 2;
                return;
            }
        }
        if (i3 == 2) {
            this.f6755N = 1;
            return;
        }
        if (this.f6783o != 1) {
            this.f6755N = 1;
        } else if (this.f6745D != 0) {
            this.f6755N = 3;
        } else {
            this.f6755N = 2;
        }
    }

    public final int g() {
        int i3 = this.f6757P;
        if (i3 == 1) {
            return 1;
        }
        return i3 == 2 ? 0 : 15;
    }

    public final j h(int i3) {
        ArrayList arrayList = this.f6761T;
        if (arrayList == null || arrayList.size() <= 0) {
            return null;
        }
        for (j jVar : this.f6761T) {
            if (jVar.f6738a == i3) {
                return jVar;
            }
        }
        return null;
    }

    public final j i(int i3) {
        ArrayList arrayList = this.f6761T;
        if (arrayList == null || arrayList.size() <= 0) {
            return null;
        }
        for (j jVar : this.f6761T) {
            if (jVar.f6739b == i3) {
                return jVar;
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:60:0x009f  */
    public final long j() {
        j jVarH;
        int i3 = this.f6769b;
        if (i3 == 16) {
            int i10 = this.f6776f;
            if (i10 > 3 && (i10 == 5 || i10 == 9 || i10 == 12 || i10 == 4 || i10 == 6 || i10 == 7 || i10 == 8 || i10 == 10)) {
                jVarH = h(5);
            } else {
                jVarH = null;
            }
        } else if (i3 == 17) {
            int i11 = this.f6776f;
            if (i11 <= 3) {
                jVarH = null;
            } else if (i11 == 5 || i11 == 9 || i11 == 12) {
                jVarH = h(5);
            } else if (i11 == 4 || i11 == 6 || i11 == 7 || i11 == 8 || i11 == 10) {
                jVarH = this.f6777g >= 6 ? i(ErrorCode.MSP_ERROR_USER_CANCELLED) : h(5);
            } else {
                jVarH = null;
            }
        } else {
            int i12 = this.f6777g;
            if (i12 == 0) {
                return this.f6748G;
            }
            if (i12 < 1) {
                jVarH = null;
            } else {
                int i13 = this.f6776f;
                if (i13 <= 3) {
                    jVarH = this.f6757P == 2 ? h(2) : h(1);
                } else if (i13 == 5 || i13 == 9 || i13 == 12 || i13 == 4 || i13 == 6 || i13 == 7 || i13 == 8 || i13 == 10) {
                    jVarH = h(5);
                } else {
                    jVarH = null;
                }
            }
        }
        if (jVarH != null) {
            return jVarH.f6740d;
        }
        return 0L;
    }

    public final j k(int i3) {
        ArrayList arrayList = this.V;
        if (arrayList == null || arrayList.isEmpty()) {
            return null;
        }
        for (j jVar : this.V) {
            if (jVar.f6739b == i3) {
                return jVar;
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:64:0x00e6  */
    public final long l() {
        j jVar;
        U6.a aVar = new U6.a();
        aVar.f5220h = this;
        aVar.f5218f = ErrorCode.MSP_ERROR_CODING_LIB_NOT_LOAD;
        int i3 = this.f6769b;
        if (i3 == 16) {
            if (this.f6777g >= 4) {
                jVar = i(ErrorCode.MSP_ERROR_CODING_LIB_NOT_LOAD);
            } else {
                int i10 = this.f6776f;
                if (i10 <= 3) {
                    jVar = h(0);
                } else if (i10 == 5 || i10 == 9 || i10 == 12 || i10 == 4 || i10 == 11 || i10 == 6 || i10 == 7 || i10 == 8 || i10 == 10) {
                    jVar = h(4);
                } else {
                    jVar = null;
                }
            }
        } else if (i3 == 17) {
            int i11 = this.f6776f;
            if (i11 <= 3) {
                jVar = h(0);
            } else if (i11 == 5 || i11 == 9 || i11 == 12) {
                jVar = h(4);
            } else if (i11 == 4 || i11 == 6 || i11 == 11 || i11 == 7 || i11 == 8 || i11 == 10) {
                jVar = this.f6777g >= 6 ? i(ErrorCode.MSP_ERROR_CODING_LIB_NOT_LOAD) : h(4);
            } else {
                jVar = null;
            }
        } else {
            int i12 = this.f6777g;
            if (i12 == 0) {
                jVar = new j(0, (this.f6754M >> (0 * 2)) & 3, 0, this.f6747F);
            } else if (i12 == 1) {
                int i13 = this.f6776f;
                if (i13 <= 3) {
                    jVar = h(0);
                } else if (i13 == 5 || i13 == 9 || i13 == 12 || i13 == 4 || i13 == 11 || i13 == 6 || i13 == 7 || i13 == 8 || i13 == 10) {
                    jVar = h(4);
                } else {
                    jVar = null;
                }
            } else if (i12 == 2) {
                jVar = new j(0, (this.f6754M >> (0 * 2)) & 3, 0, this.f6747F);
            } else {
                jVar = null;
            }
        }
        if (jVar != null) {
            aVar.f5216d = jVar.f6740d;
        }
        return aVar.a().f5223b;
    }

    public final boolean m(byte[] bArr) {
        if (bArr == null || bArr.length < 6) {
            F6.b.k("invalid device mac value");
            return false;
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
        byte[] bArr2 = new byte[6];
        this.f6746E = bArr2;
        byteBufferWrap.get(bArr2, 0, 6);
        return true;
    }

    public final boolean n(byte[] bArr) {
        if (bArr == null || bArr.length < 6) {
            F6.b.k("invalid device mac value");
            return false;
        }
        int length = bArr.length;
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
        byte[] bArr2 = new byte[6];
        this.f6746E = bArr2;
        byteBufferWrap.get(bArr2, 0, 6);
        if (length < 12) {
            return true;
        }
        byte[] bArr3 = new byte[6];
        this.f6743B = bArr3;
        byteBufferWrap.get(bArr3, 0, 6);
        return true;
    }

    public final void o(int i3, byte[] bArr) {
        if (bArr == null) {
            return;
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
        int iRemaining = byteBufferWrap.remaining();
        if (iRemaining <= i3) {
            return;
        }
        int i10 = iRemaining - i3;
        try {
            if (i10 <= 1) {
                this.f6776f = 3;
                this.f6777g = 0;
                this.f6779i = (byte) (byteBufferWrap.get(i3) & 15);
                byte b10 = (byte) ((byteBufferWrap.get(i3) & Mmi.AU_MMI_START_ROLESWAP) >> 4);
                this.j = b10;
                int i11 = this.f6779i;
                if (i11 == 15 && b10 == 15) {
                    this.f6756O = false;
                    this.f6757P = 0;
                } else {
                    this.f6756O = true;
                    if (i11 == 1 || b10 == 1) {
                        this.f6757P = 2;
                    } else {
                        this.f6757P = 1;
                    }
                }
                z(2);
                return;
            }
            this.f6776f = byteBufferWrap.get(i3) & 255;
            byte b11 = (byte) (byteBufferWrap.get(i3 + 1) & 15);
            this.f6777g = b11;
            if (b11 == 0) {
                if (i10 >= 3) {
                    int i12 = i3 + 2;
                    this.f6779i = (byte) (byteBufferWrap.get(i12) & 15);
                    this.j = (byte) ((byteBufferWrap.get(i12) & Mmi.AU_MMI_START_ROLESWAP) >> 4);
                }
                this.f6745D = 0;
                if (i10 >= 4) {
                    z(byteBufferWrap.get(i3 + 3));
                }
                if (i10 >= 6) {
                    this.f6744C = (byteBufferWrap.get(i3 + 5) << 8) | byteBufferWrap.get(4);
                }
                if (i10 >= 14) {
                    this.f6750I = (byteBufferWrap.get(i3 + 7) << 8) | byteBufferWrap.get(i3 + 6);
                    this.f6751J = (byteBufferWrap.get(i3 + 9) << 8) | byteBufferWrap.get(i3 + 8);
                    this.f6752K = (byteBufferWrap.get(i3 + 11) << 8) | byteBufferWrap.get(i3 + 10);
                    this.f6753L = byteBufferWrap.get(i3 + 12) | (byteBufferWrap.get(i3 + 13) << 8);
                }
                f();
                int i13 = this.f6779i;
                if (i13 == 15 && this.j == 15) {
                    this.f6756O = false;
                    this.f6757P = 0;
                    return;
                }
                this.f6756O = true;
                if (i13 != 1 && this.j != 1) {
                    this.f6757P = 1;
                    return;
                }
                this.f6757P = 2;
                return;
            }
            if (b11 == 1) {
                if (i10 >= 3) {
                    this.f6778h = byteBufferWrap.get(i3 + 2) & 255;
                }
                if (i10 >= 4) {
                    z(byteBufferWrap.get(i3 + 3));
                }
                if (i10 >= 5) {
                    this.f6744C = byteBufferWrap.getShort(i3 + 4) & 65535;
                }
                if (i10 >= 7) {
                    this.f6745D = byteBufferWrap.get(i3 + 6) & 255;
                }
                if (i10 >= 12) {
                    this.f6754M = byteBufferWrap.getInt(i3 + 8);
                }
                f();
                a();
                return;
            }
            if (b11 == 2) {
                if (i10 >= 3) {
                    this.f6778h = byteBufferWrap.get(i3 + 2) & 255;
                }
                if (i10 >= 4) {
                    z(byteBufferWrap.get(i3 + 3));
                }
                if (i10 >= 5) {
                    this.f6744C = byteBufferWrap.getShort(i3 + 4) & 65535;
                }
                if (i10 >= 7) {
                    this.f6766Z = byteBufferWrap.getShort(i3 + 6) & 65535;
                }
                if (i10 >= 8) {
                    this.f6747F = byteBufferWrap.getShort(i3 + 7) & 65535;
                }
                f();
                a();
            }
        } catch (Exception e10) {
            F6.b.k(e10.toString());
        }
    }

    /* JADX WARN: Code duplicated, block: B:135:0x0280  */
    /* JADX WARN: Code duplicated, block: B:158:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:162:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:163:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:167:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:181:0x0355  */
    /* JADX WARN: Code duplicated, block: B:189:0x03c4  */
    /* JADX WARN: Code duplicated, block: B:191:0x03ce  */
    /* JADX WARN: Code duplicated, block: B:194:0x03d9  */
    /* JADX WARN: Code duplicated, block: B:196:0x03e4  */
    /* JADX WARN: Code duplicated, block: B:198:0x03e7  */
    /* JADX WARN: Code duplicated, block: B:199:0x03ea  */
    /* JADX WARN: Code duplicated, block: B:201:0x03ed  */
    /* JADX WARN: Code duplicated, block: B:205:0x03f6  */
    /* JADX WARN: Code duplicated, block: B:206:0x03f8  */
    /* JADX WARN: Code duplicated, block: B:209:0x041b  */
    /* JADX WARN: Code duplicated, block: B:210:0x041d  */
    /* JADX WARN: Code duplicated, block: B:212:0x0420 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:213:0x0422  */
    /* JADX WARN: Code duplicated, block: B:216:0x042b  */
    /* JADX WARN: Code duplicated, block: B:217:0x0432  */
    /* JADX WARN: Code duplicated, block: B:254:0x03ef A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:256:0x03ef A[SYNTHETIC] */
    public final void p(byte[] bArr) {
        int i3;
        int i10;
        boolean z10;
        boolean z11;
        int i11;
        int i12;
        int i13;
        boolean z12;
        boolean z13;
        int i14;
        byte b10;
        boolean z14;
        int i15;
        boolean z15;
        int i16;
        boolean z16;
        boolean z17;
        int i17;
        int i18;
        int i19;
        boolean z18;
        int i20;
        int i21;
        boolean z19;
        boolean z20;
        boolean z21;
        boolean z22;
        boolean z23;
        boolean z24;
        boolean z25;
        int i22;
        int i23;
        int i24;
        boolean z26;
        boolean z27;
        int i25;
        int i26;
        int i27;
        int i28;
        boolean z28;
        boolean z29;
        int i29;
        int i30;
        boolean z30;
        boolean z31;
        int i31;
        a aVar = new a(0);
        a aVar2 = new a(0);
        if (bArr == null) {
            return;
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
        int iRemaining = byteBufferWrap.remaining();
        if (iRemaining <= 0) {
            F6.b.k(String.format("len(%d) <= offset(%d)", Integer.valueOf(iRemaining), 0));
            return;
        }
        int i32 = 3;
        try {
            i3 = byteBufferWrap.get(0) & 255;
            try {
                b10 = (byte) (byteBufferWrap.get(1) & 15);
                if (b10 < 4) {
                    if (iRemaining >= 3) {
                        try {
                            i10 = byteBufferWrap.get(2) & 255;
                        } catch (Exception e10) {
                            e = e10;
                            z13 = true;
                            z14 = true;
                            i17 = 1;
                            i10 = 0;
                            z10 = false;
                            z11 = false;
                            i11 = 0;
                            i12 = 0;
                            i13 = 0;
                            z12 = false;
                            i14 = 0;
                            i15 = 0;
                            z15 = false;
                            i16 = -1;
                            z16 = false;
                            z17 = false;
                            z18 = false;
                            i19 = 0;
                            i18 = 0;
                            i20 = 0;
                            i21 = 0;
                            z19 = false;
                            z20 = false;
                            F6.b.k(e.toString());
                            boolean z32 = z10;
                            i10 = i10;
                            z21 = z15;
                            i15 = i15;
                            z17 = z17;
                            z22 = z13;
                            z23 = z12;
                            i18 = i18;
                            z24 = z11;
                            z25 = z32;
                            int i33 = i20;
                            i22 = i11;
                            i23 = i33;
                            int i34 = i17;
                            i24 = i13;
                            i17 = i34;
                            z26 = z18;
                            i21 = i21;
                            z19 = z19;
                            z27 = z20;
                            i25 = i14;
                            z16 = z16;
                            i26 = i16;
                            i27 = 0;
                            if (i25 == 0) {
                                z29 = false;
                            } else {
                                i28 = 0;
                                i19 = 0;
                                while (i28 < 16) {
                                    i29 = (i25 >> (i28 * 2)) & 3;
                                    int i35 = i28;
                                    if (i29 == 1) {
                                        if (i19 == 0) {
                                            i19 = 2;
                                        }
                                    } else if (i29 == 2) {
                                        i19 = 1;
                                    }
                                    i28 = i35 + 1;
                                }
                                if (i19 != 0) {
                                    z28 = true;
                                } else {
                                    z28 = false;
                                }
                                boolean z33 = z28;
                                F6.b.i(String.format("imageVersionIndicator = 0x%08x, bankEnabled=%b, updateBankIndicator=0x%02X", Integer.valueOf(i25), Boolean.valueOf(z33), Integer.valueOf(i19)));
                                z29 = z33;
                            }
                            int i36 = i19;
                            if (z29) {
                                i30 = 2;
                            } else {
                                i30 = 1;
                                if (i18 == 1) {
                                    if (i15 > 0) {
                                        i30 = i32;
                                    } else {
                                        i30 = 2;
                                    }
                                }
                            }
                            this.f6776f = i3;
                            this.f6777g = b10;
                            if (b10 < 4) {
                                this.f6778h = i10;
                                this.f6782n = z26;
                                this.f6790v = i12;
                            } else {
                                this.f6784p = z14;
                                this.f6792z = z23;
                                this.f6742A = z21;
                                this.f6765Y = i23;
                            }
                            this.f6783o = i18;
                            this.k = z16;
                            this.f6780l = z17;
                            this.f6781m = i17;
                            this.f6745D = i15;
                            this.f6786r = z25;
                            this.f6787s = i22;
                            this.f6788t = z24;
                            this.f6756O = z29;
                            this.f6757P = i36;
                            this.f6754M = i25;
                            this.f6785q = z19;
                            this.w = i24;
                            this.x = z27;
                            this.f6791y = z22;
                            this.f6789u = i21;
                            this.f6768a0 = i26;
                            this.f6770b0 = i27;
                            this.f6755N = i30;
                        }
                    } else {
                        i10 = 0;
                    }
                    if (iRemaining >= 4) {
                        z14 = true;
                        try {
                            byte b11 = byteBufferWrap.get(3);
                            z16 = (b11 & 1) != 0;
                            z17 = ((b11 & 2) >> 1) != 0;
                            i17 = (b11 & 4) >> 2;
                            z18 = ((b11 & 8) >> 3) != 0;
                            i18 = (b11 & 16) >> 4;
                            z19 = ((b11 & 32) >> 5) != 0;
                            i21 = (b11 & 64) >> 6;
                            i12 = (b11 & 128) >> 7;
                        } catch (Exception e11) {
                            e = e11;
                            z13 = true;
                            z14 = true;
                            i17 = 1;
                            z10 = false;
                            z11 = false;
                            i11 = 0;
                            i12 = 0;
                            i13 = 0;
                            z12 = false;
                            i14 = 0;
                            i15 = 0;
                            z15 = false;
                            i16 = -1;
                            z16 = false;
                            z17 = false;
                            z18 = false;
                            i19 = 0;
                            i18 = 0;
                            i20 = 0;
                            i21 = 0;
                            z19 = false;
                            z20 = false;
                            F6.b.k(e.toString());
                            boolean z34 = z10;
                            i10 = i10;
                            z21 = z15;
                            i15 = i15;
                            z17 = z17;
                            z22 = z13;
                            z23 = z12;
                            i18 = i18;
                            z24 = z11;
                            z25 = z34;
                            int i37 = i20;
                            i22 = i11;
                            i23 = i37;
                            int i38 = i17;
                            i24 = i13;
                            i17 = i38;
                            z26 = z18;
                            i21 = i21;
                            z19 = z19;
                            z27 = z20;
                            i25 = i14;
                            z16 = z16;
                            i26 = i16;
                            i27 = 0;
                            if (i25 == 0) {
                                z29 = false;
                            } else {
                                i28 = 0;
                                i19 = 0;
                                while (i28 < 16) {
                                    i29 = (i25 >> (i28 * 2)) & 3;
                                    int i39 = i28;
                                    if (i29 == 1) {
                                        if (i19 == 0) {
                                            i19 = 2;
                                        }
                                    } else if (i29 == 2) {
                                        i19 = 1;
                                    }
                                    i28 = i39 + 1;
                                }
                                if (i19 != 0) {
                                    z28 = true;
                                } else {
                                    z28 = false;
                                }
                                boolean z35 = z28;
                                F6.b.i(String.format("imageVersionIndicator = 0x%08x, bankEnabled=%b, updateBankIndicator=0x%02X", Integer.valueOf(i25), Boolean.valueOf(z35), Integer.valueOf(i19)));
                                z29 = z35;
                            }
                            int i310 = i19;
                            if (z29) {
                                i30 = 2;
                            } else {
                                i30 = 1;
                                if (i18 == 1) {
                                    if (i15 > 0) {
                                        i30 = i32;
                                    } else {
                                        i30 = 2;
                                    }
                                }
                            }
                            this.f6776f = i3;
                            this.f6777g = b10;
                            if (b10 < 4) {
                                this.f6778h = i10;
                                this.f6782n = z26;
                                this.f6790v = i12;
                            } else {
                                this.f6784p = z14;
                                this.f6792z = z23;
                                this.f6742A = z21;
                                this.f6765Y = i23;
                            }
                            this.f6783o = i18;
                            this.k = z16;
                            this.f6780l = z17;
                            this.f6781m = i17;
                            this.f6745D = i15;
                            this.f6786r = z25;
                            this.f6787s = i22;
                            this.f6788t = z24;
                            this.f6756O = z29;
                            this.f6757P = i310;
                            this.f6754M = i25;
                            this.f6785q = z19;
                            this.w = i24;
                            this.x = z27;
                            this.f6791y = z22;
                            this.f6789u = i21;
                            this.f6768a0 = i26;
                            this.f6770b0 = i27;
                            this.f6755N = i30;
                        }
                    } else {
                        z14 = true;
                        i17 = 1;
                        i12 = 0;
                        z16 = false;
                        z17 = false;
                        z18 = false;
                        i18 = 0;
                        z19 = false;
                        i21 = 0;
                    }
                    if (iRemaining >= 5) {
                        try {
                            i31 = byteBufferWrap.get(4) & 1;
                        } catch (Exception e12) {
                            e = e12;
                            i32 = 3;
                            z13 = z14;
                            z14 = z13;
                            z19 = z19;
                            i21 = i21;
                            z10 = false;
                            z11 = false;
                            i11 = 0;
                            i13 = 0;
                            z12 = false;
                            i14 = 0;
                            i15 = 0;
                            z15 = false;
                            i16 = -1;
                            i20 = 0;
                            z20 = false;
                            i19 = 0;
                            F6.b.k(e.toString());
                            boolean z36 = z10;
                            i10 = i10;
                            z21 = z15;
                            i15 = i15;
                            z17 = z17;
                            z22 = z13;
                            z23 = z12;
                            i18 = i18;
                            z24 = z11;
                            z25 = z36;
                            int i311 = i20;
                            i22 = i11;
                            i23 = i311;
                            int i312 = i17;
                            i24 = i13;
                            i17 = i312;
                            z26 = z18;
                            i21 = i21;
                            z19 = z19;
                            z27 = z20;
                            i25 = i14;
                            z16 = z16;
                            i26 = i16;
                            i27 = 0;
                            if (i25 == 0) {
                                z29 = false;
                            } else {
                                i28 = 0;
                                i19 = 0;
                                while (i28 < 16) {
                                    i29 = (i25 >> (i28 * 2)) & 3;
                                    int i313 = i28;
                                    if (i29 == 1) {
                                        if (i19 == 0) {
                                            i19 = 2;
                                        }
                                    } else if (i29 == 2) {
                                        i19 = 1;
                                    }
                                    i28 = i313 + 1;
                                }
                                if (i19 != 0) {
                                    z28 = true;
                                } else {
                                    z28 = false;
                                }
                                boolean z37 = z28;
                                F6.b.i(String.format("imageVersionIndicator = 0x%08x, bankEnabled=%b, updateBankIndicator=0x%02X", Integer.valueOf(i25), Boolean.valueOf(z37), Integer.valueOf(i19)));
                                z29 = z37;
                            }
                            int i314 = i19;
                            if (z29) {
                                i30 = 2;
                            } else {
                                i30 = 1;
                                if (i18 == 1) {
                                    if (i15 > 0) {
                                        i30 = i32;
                                    } else {
                                        i30 = 2;
                                    }
                                }
                            }
                            this.f6776f = i3;
                            this.f6777g = b10;
                            if (b10 < 4) {
                                this.f6778h = i10;
                                this.f6782n = z26;
                                this.f6790v = i12;
                            } else {
                                this.f6784p = z14;
                                this.f6792z = z23;
                                this.f6742A = z21;
                                this.f6765Y = i23;
                            }
                            this.f6783o = i18;
                            this.k = z16;
                            this.f6780l = z17;
                            this.f6781m = i17;
                            this.f6745D = i15;
                            this.f6786r = z25;
                            this.f6787s = i22;
                            this.f6788t = z24;
                            this.f6756O = z29;
                            this.f6757P = i314;
                            this.f6754M = i25;
                            this.f6785q = z19;
                            this.w = i24;
                            this.x = z27;
                            this.f6791y = z22;
                            this.f6789u = i21;
                            this.f6768a0 = i26;
                            this.f6770b0 = i27;
                            this.f6755N = i30;
                        }
                    } else {
                        i31 = 0;
                    }
                    if (iRemaining >= 7) {
                        try {
                            i15 = byteBufferWrap.get(6) & 255;
                        } catch (Exception e13) {
                            e = e13;
                            z13 = z14;
                            z14 = z13;
                            z10 = false;
                            z11 = false;
                            z12 = false;
                            i14 = 0;
                            i15 = 0;
                            z15 = false;
                            i16 = -1;
                            i20 = 0;
                            z20 = false;
                            i13 = i31;
                            i11 = 0;
                            i19 = 0;
                            F6.b.k(e.toString());
                            boolean z38 = z10;
                            i10 = i10;
                            z21 = z15;
                            i15 = i15;
                            z17 = z17;
                            z22 = z13;
                            z23 = z12;
                            i18 = i18;
                            z24 = z11;
                            z25 = z38;
                            int i315 = i20;
                            i22 = i11;
                            i23 = i315;
                            int i316 = i17;
                            i24 = i13;
                            i17 = i316;
                            z26 = z18;
                            i21 = i21;
                            z19 = z19;
                            z27 = z20;
                            i25 = i14;
                            z16 = z16;
                            i26 = i16;
                            i27 = 0;
                            if (i25 == 0) {
                                z29 = false;
                            } else {
                                i28 = 0;
                                i19 = 0;
                                while (i28 < 16) {
                                    i29 = (i25 >> (i28 * 2)) & 3;
                                    int i317 = i28;
                                    if (i29 == 1) {
                                        if (i19 == 0) {
                                            i19 = 2;
                                        }
                                    } else if (i29 == 2) {
                                        i19 = 1;
                                    }
                                    i28 = i317 + 1;
                                }
                                if (i19 != 0) {
                                    z28 = true;
                                } else {
                                    z28 = false;
                                }
                                boolean z39 = z28;
                                F6.b.i(String.format("imageVersionIndicator = 0x%08x, bankEnabled=%b, updateBankIndicator=0x%02X", Integer.valueOf(i25), Boolean.valueOf(z39), Integer.valueOf(i19)));
                                z29 = z39;
                            }
                            int i318 = i19;
                            if (z29) {
                                i30 = 2;
                            } else {
                                i30 = 1;
                                if (i18 == 1) {
                                    if (i15 > 0) {
                                        i30 = i32;
                                    } else {
                                        i30 = 2;
                                    }
                                }
                            }
                            this.f6776f = i3;
                            this.f6777g = b10;
                            if (b10 < 4) {
                                this.f6778h = i10;
                                this.f6782n = z26;
                                this.f6790v = i12;
                            } else {
                                this.f6784p = z14;
                                this.f6792z = z23;
                                this.f6742A = z21;
                                this.f6765Y = i23;
                            }
                            this.f6783o = i18;
                            this.k = z16;
                            this.f6780l = z17;
                            this.f6781m = i17;
                            this.f6745D = i15;
                            this.f6786r = z25;
                            this.f6787s = i22;
                            this.f6788t = z24;
                            this.f6756O = z29;
                            this.f6757P = i318;
                            this.f6754M = i25;
                            this.f6785q = z19;
                            this.w = i24;
                            this.x = z27;
                            this.f6791y = z22;
                            this.f6789u = i21;
                            this.f6768a0 = i26;
                            this.f6770b0 = i27;
                            this.f6755N = i30;
                        }
                    } else {
                        i15 = 0;
                    }
                    if (iRemaining >= 12) {
                        try {
                            int i40 = byteBufferWrap.getInt(8);
                            boolean z40 = z18;
                            i25 = i40;
                            z26 = z40;
                            z21 = false;
                            z25 = false;
                            z23 = false;
                            i27 = 0;
                            i26 = -1;
                        } catch (Exception e14) {
                            e = e14;
                            z13 = z14;
                            z14 = z13;
                            z10 = false;
                            z11 = false;
                            z12 = false;
                            i14 = 0;
                            z15 = false;
                            i16 = -1;
                            i20 = 0;
                            z20 = false;
                            i13 = i31;
                            i11 = 0;
                            i19 = 0;
                            F6.b.k(e.toString());
                            boolean z310 = z10;
                            i10 = i10;
                            z21 = z15;
                            i15 = i15;
                            z17 = z17;
                            z22 = z13;
                            z23 = z12;
                            i18 = i18;
                            z24 = z11;
                            z25 = z310;
                            int i319 = i20;
                            i22 = i11;
                            i23 = i319;
                            int i3110 = i17;
                            i24 = i13;
                            i17 = i3110;
                            z26 = z18;
                            i21 = i21;
                            z19 = z19;
                            z27 = z20;
                            i25 = i14;
                            z16 = z16;
                            i26 = i16;
                            i27 = 0;
                        }
                    } else {
                        z26 = z18;
                        z21 = false;
                        z25 = false;
                        z23 = false;
                        i27 = 0;
                        i26 = -1;
                        i25 = 0;
                    }
                    i19 = 0;
                    z24 = false;
                    i22 = 0;
                    z27 = false;
                    i24 = i31;
                    z22 = z14;
                    i23 = 0;
                } else {
                    if (iRemaining >= 3) {
                        try {
                            byte b12 = byteBufferWrap.get(2);
                            z16 = (b12 & 1) != 0;
                            z17 = ((b12 & 2) >> 1) != 0;
                            i17 = (b12 & 4) >> 2;
                            i18 = (b12 & 8) >> 3;
                            z14 = ((b12 & 16) >> 4) == 1;
                            int i41 = (b12 & Mmi.AU_MMI_AUDIO_EQ_NEXT) >> 5;
                            z12 = i41 == 1;
                            z15 = i41 == 2;
                            z11 = (b12 & 128) == 128;
                        } catch (Exception e15) {
                            e = e15;
                            i32 = 3;
                            i10 = 0;
                            z10 = false;
                            z11 = false;
                            i11 = 0;
                            i12 = 0;
                            i13 = 0;
                            z12 = false;
                            z13 = true;
                            i14 = 0;
                            z14 = true;
                            i15 = 0;
                            z15 = false;
                            i16 = -1;
                            z16 = false;
                            z17 = false;
                            i17 = 1;
                            z18 = false;
                            i19 = 0;
                            i18 = 0;
                            i20 = 0;
                            i21 = 0;
                            z19 = false;
                            z20 = false;
                            F6.b.k(e.toString());
                            boolean z311 = z10;
                            i10 = i10;
                            z21 = z15;
                            i15 = i15;
                            z17 = z17;
                            z22 = z13;
                            z23 = z12;
                            i18 = i18;
                            z24 = z11;
                            z25 = z311;
                            int i3111 = i20;
                            i22 = i11;
                            i23 = i3111;
                            int i3112 = i17;
                            i24 = i13;
                            i17 = i3112;
                            z26 = z18;
                            i21 = i21;
                            z19 = z19;
                            z27 = z20;
                            i25 = i14;
                            z16 = z16;
                            i26 = i16;
                            i27 = 0;
                            if (i25 == 0) {
                                z29 = false;
                            } else {
                                i28 = 0;
                                i19 = 0;
                                while (i28 < 16) {
                                    i29 = (i25 >> (i28 * 2)) & 3;
                                    int i3113 = i28;
                                    if (i29 == 1) {
                                        if (i19 == 0) {
                                            i19 = 2;
                                        }
                                    } else if (i29 == 2) {
                                        i19 = 1;
                                    }
                                    i28 = i3113 + 1;
                                }
                                if (i19 != 0) {
                                    z28 = true;
                                } else {
                                    z28 = false;
                                }
                                boolean z312 = z28;
                                F6.b.i(String.format("imageVersionIndicator = 0x%08x, bankEnabled=%b, updateBankIndicator=0x%02X", Integer.valueOf(i25), Boolean.valueOf(z312), Integer.valueOf(i19)));
                                z29 = z312;
                            }
                            int i3114 = i19;
                            if (z29) {
                                i30 = 2;
                            } else {
                                i30 = 1;
                                if (i18 == 1) {
                                    if (i15 > 0) {
                                        i30 = i32;
                                    } else {
                                        i30 = 2;
                                    }
                                }
                            }
                            this.f6776f = i3;
                            this.f6777g = b10;
                            if (b10 < 4) {
                                this.f6778h = i10;
                                this.f6782n = z26;
                                this.f6790v = i12;
                            } else {
                                this.f6784p = z14;
                                this.f6792z = z23;
                                this.f6742A = z21;
                                this.f6765Y = i23;
                            }
                            this.f6783o = i18;
                            this.k = z16;
                            this.f6780l = z17;
                            this.f6781m = i17;
                            this.f6745D = i15;
                            this.f6786r = z25;
                            this.f6787s = i22;
                            this.f6788t = z24;
                            this.f6756O = z29;
                            this.f6757P = i3114;
                            this.f6754M = i25;
                            this.f6785q = z19;
                            this.w = i24;
                            this.x = z27;
                            this.f6791y = z22;
                            this.f6789u = i21;
                            this.f6768a0 = i26;
                            this.f6770b0 = i27;
                            this.f6755N = i30;
                        }
                    } else {
                        z11 = false;
                        z12 = false;
                        z14 = true;
                        z15 = false;
                        z16 = false;
                        z17 = false;
                        i17 = 1;
                        i18 = 0;
                    }
                    if (iRemaining >= 4) {
                        try {
                            byte b13 = byteBufferWrap.get(3);
                            i32 = 3;
                            i13 = b13 & 3;
                            i21 = (b13 & 12) >> 2;
                            z19 = i13 == 2;
                            z20 = ((b13 & 16) >> 4) != 0;
                            z30 = ((b13 & 32) >> 5) == 0;
                        } catch (Exception e16) {
                            e = e16;
                            i32 = 3;
                            z11 = z11;
                            i18 = i18;
                            i10 = 0;
                            z10 = false;
                            i11 = 0;
                            i12 = 0;
                            i13 = 0;
                            z13 = true;
                            i14 = 0;
                            i15 = 0;
                            i16 = -1;
                            z18 = false;
                            i19 = 0;
                            i20 = 0;
                            i21 = 0;
                            z19 = false;
                            z20 = false;
                            F6.b.k(e.toString());
                            boolean z313 = z10;
                            i10 = i10;
                            z21 = z15;
                            i15 = i15;
                            z17 = z17;
                            z22 = z13;
                            z23 = z12;
                            i18 = i18;
                            z24 = z11;
                            z25 = z313;
                            int i3115 = i20;
                            i22 = i11;
                            i23 = i3115;
                            int i3116 = i17;
                            i24 = i13;
                            i17 = i3116;
                            z26 = z18;
                            i21 = i21;
                            z19 = z19;
                            z27 = z20;
                            i25 = i14;
                            z16 = z16;
                            i26 = i16;
                            i27 = 0;
                            if (i25 == 0) {
                                z29 = false;
                            } else {
                                i28 = 0;
                                i19 = 0;
                                while (i28 < 16) {
                                    i29 = (i25 >> (i28 * 2)) & 3;
                                    int i3117 = i28;
                                    if (i29 == 1) {
                                        if (i19 == 0) {
                                            i19 = 2;
                                        }
                                    } else if (i29 == 2) {
                                        i19 = 1;
                                    }
                                    i28 = i3117 + 1;
                                }
                                if (i19 != 0) {
                                    z28 = true;
                                } else {
                                    z28 = false;
                                }
                                boolean z314 = z28;
                                F6.b.i(String.format("imageVersionIndicator = 0x%08x, bankEnabled=%b, updateBankIndicator=0x%02X", Integer.valueOf(i25), Boolean.valueOf(z314), Integer.valueOf(i19)));
                                z29 = z314;
                            }
                            int i3118 = i19;
                            if (z29) {
                                i30 = 2;
                            } else {
                                i30 = 1;
                                if (i18 == 1) {
                                    if (i15 > 0) {
                                        i30 = i32;
                                    } else {
                                        i30 = 2;
                                    }
                                }
                            }
                            this.f6776f = i3;
                            this.f6777g = b10;
                            if (b10 < 4) {
                                this.f6778h = i10;
                                this.f6782n = z26;
                                this.f6790v = i12;
                            } else {
                                this.f6784p = z14;
                                this.f6792z = z23;
                                this.f6742A = z21;
                                this.f6765Y = i23;
                            }
                            this.f6783o = i18;
                            this.k = z16;
                            this.f6780l = z17;
                            this.f6781m = i17;
                            this.f6745D = i15;
                            this.f6786r = z25;
                            this.f6787s = i22;
                            this.f6788t = z24;
                            this.f6756O = z29;
                            this.f6757P = i3118;
                            this.f6754M = i25;
                            this.f6785q = z19;
                            this.w = i24;
                            this.x = z27;
                            this.f6791y = z22;
                            this.f6789u = i21;
                            this.f6768a0 = i26;
                            this.f6770b0 = i27;
                            this.f6755N = i30;
                        }
                    } else {
                        i32 = 3;
                        i13 = 0;
                        z30 = true;
                        i21 = 0;
                        z19 = false;
                        z20 = false;
                    }
                    if (iRemaining >= 5) {
                        try {
                            i15 = byteBufferWrap.get(4) & 255;
                        } catch (Exception e17) {
                            e = e17;
                            z13 = z30;
                            i10 = 0;
                            z10 = false;
                            i11 = 0;
                            i12 = 0;
                            i14 = 0;
                            i15 = 0;
                            i16 = -1;
                            z18 = false;
                            i19 = 0;
                            i20 = 0;
                            F6.b.k(e.toString());
                            boolean z315 = z10;
                            i10 = i10;
                            z21 = z15;
                            i15 = i15;
                            z17 = z17;
                            z22 = z13;
                            z23 = z12;
                            i18 = i18;
                            z24 = z11;
                            z25 = z315;
                            int i3119 = i20;
                            i22 = i11;
                            i23 = i3119;
                            int i31110 = i17;
                            i24 = i13;
                            i17 = i31110;
                            z26 = z18;
                            i21 = i21;
                            z19 = z19;
                            z27 = z20;
                            i25 = i14;
                            z16 = z16;
                            i26 = i16;
                            i27 = 0;
                            if (i25 == 0) {
                                z29 = false;
                            } else {
                                i28 = 0;
                                i19 = 0;
                                while (i28 < 16) {
                                    i29 = (i25 >> (i28 * 2)) & 3;
                                    int i31111 = i28;
                                    if (i29 == 1) {
                                        if (i19 == 0) {
                                            i19 = 2;
                                        }
                                    } else if (i29 == 2) {
                                        i19 = 1;
                                    }
                                    i28 = i31111 + 1;
                                }
                                if (i19 != 0) {
                                    z28 = true;
                                } else {
                                    z28 = false;
                                }
                                boolean z316 = z28;
                                F6.b.i(String.format("imageVersionIndicator = 0x%08x, bankEnabled=%b, updateBankIndicator=0x%02X", Integer.valueOf(i25), Boolean.valueOf(z316), Integer.valueOf(i19)));
                                z29 = z316;
                            }
                            int i31112 = i19;
                            if (z29) {
                                i30 = 2;
                            } else {
                                i30 = 1;
                                if (i18 == 1) {
                                    if (i15 > 0) {
                                        i30 = i32;
                                    } else {
                                        i30 = 2;
                                    }
                                }
                            }
                            this.f6776f = i3;
                            this.f6777g = b10;
                            if (b10 < 4) {
                                this.f6778h = i10;
                                this.f6782n = z26;
                                this.f6790v = i12;
                            } else {
                                this.f6784p = z14;
                                this.f6792z = z23;
                                this.f6742A = z21;
                                this.f6765Y = i23;
                            }
                            this.f6783o = i18;
                            this.k = z16;
                            this.f6780l = z17;
                            this.f6781m = i17;
                            this.f6745D = i15;
                            this.f6786r = z25;
                            this.f6787s = i22;
                            this.f6788t = z24;
                            this.f6756O = z29;
                            this.f6757P = i31112;
                            this.f6754M = i25;
                            this.f6785q = z19;
                            this.w = i24;
                            this.x = z27;
                            this.f6791y = z22;
                            this.f6789u = i21;
                            this.f6768a0 = i26;
                            this.f6770b0 = i27;
                            this.f6755N = i30;
                        }
                    } else {
                        i15 = 0;
                    }
                    if (iRemaining >= 6) {
                        try {
                            int i42 = byteBufferWrap.get(5) & 255;
                            aVar.a(i42);
                            if (i42 == 0) {
                                i14 = i32;
                                i19 = 0;
                            } else if (i42 == 1) {
                                i19 = 2;
                                i14 = 1;
                            } else if (i42 == 2) {
                                i19 = 1;
                                i14 = 2;
                            } else {
                                i19 = 0;
                                i14 = 0;
                            }
                        } catch (Exception e18) {
                            e = e18;
                            boolean z41 = z30;
                            i15 = i15;
                            z13 = z41;
                            i10 = 0;
                            z10 = false;
                            i11 = 0;
                            i12 = 0;
                            i14 = 0;
                            i16 = -1;
                            z18 = false;
                            i19 = 0;
                            i20 = 0;
                            F6.b.k(e.toString());
                            boolean z317 = z10;
                            i10 = i10;
                            z21 = z15;
                            i15 = i15;
                            z17 = z17;
                            z22 = z13;
                            z23 = z12;
                            i18 = i18;
                            z24 = z11;
                            z25 = z317;
                            int i31113 = i20;
                            i22 = i11;
                            i23 = i31113;
                            int i31114 = i17;
                            i24 = i13;
                            i17 = i31114;
                            z26 = z18;
                            i21 = i21;
                            z19 = z19;
                            z27 = z20;
                            i25 = i14;
                            z16 = z16;
                            i26 = i16;
                            i27 = 0;
                            if (i25 == 0) {
                                z29 = false;
                            } else {
                                i28 = 0;
                                i19 = 0;
                                while (i28 < 16) {
                                    i29 = (i25 >> (i28 * 2)) & 3;
                                    int i31115 = i28;
                                    if (i29 == 1) {
                                        if (i19 == 0) {
                                            i19 = 2;
                                        }
                                    } else if (i29 == 2) {
                                        i19 = 1;
                                    }
                                    i28 = i31115 + 1;
                                }
                                if (i19 != 0) {
                                    z28 = true;
                                } else {
                                    z28 = false;
                                }
                                boolean z318 = z28;
                                F6.b.i(String.format("imageVersionIndicator = 0x%08x, bankEnabled=%b, updateBankIndicator=0x%02X", Integer.valueOf(i25), Boolean.valueOf(z318), Integer.valueOf(i19)));
                                z29 = z318;
                            }
                            int i31116 = i19;
                            if (z29) {
                                i30 = 2;
                            } else {
                                i30 = 1;
                                if (i18 == 1) {
                                    if (i15 > 0) {
                                        i30 = i32;
                                    } else {
                                        i30 = 2;
                                    }
                                }
                            }
                            this.f6776f = i3;
                            this.f6777g = b10;
                            if (b10 < 4) {
                                this.f6778h = i10;
                                this.f6782n = z26;
                                this.f6790v = i12;
                            } else {
                                this.f6784p = z14;
                                this.f6792z = z23;
                                this.f6742A = z21;
                                this.f6765Y = i23;
                            }
                            this.f6783o = i18;
                            this.k = z16;
                            this.f6780l = z17;
                            this.f6781m = i17;
                            this.f6745D = i15;
                            this.f6786r = z25;
                            this.f6787s = i22;
                            this.f6788t = z24;
                            this.f6756O = z29;
                            this.f6757P = i31116;
                            this.f6754M = i25;
                            this.f6785q = z19;
                            this.w = i24;
                            this.x = z27;
                            this.f6791y = z22;
                            this.f6789u = i21;
                            this.f6768a0 = i26;
                            this.f6770b0 = i27;
                            this.f6755N = i30;
                        }
                    } else {
                        i19 = 0;
                        i14 = 0;
                    }
                    if (iRemaining >= 8) {
                        try {
                            i20 = byteBufferWrap.getShort(6) & 65535;
                        } catch (Exception e19) {
                            e = e19;
                            boolean z42 = z30;
                            i15 = i15;
                            z13 = z42;
                            i19 = i19;
                            z11 = z11;
                            i18 = i18;
                            i10 = 0;
                            z10 = false;
                            i11 = 0;
                            i12 = 0;
                            i16 = -1;
                            z18 = false;
                            i20 = 0;
                            F6.b.k(e.toString());
                            boolean z319 = z10;
                            i10 = i10;
                            z21 = z15;
                            i15 = i15;
                            z17 = z17;
                            z22 = z13;
                            z23 = z12;
                            i18 = i18;
                            z24 = z11;
                            z25 = z319;
                            int i31117 = i20;
                            i22 = i11;
                            i23 = i31117;
                            int i31118 = i17;
                            i24 = i13;
                            i17 = i31118;
                            z26 = z18;
                            i21 = i21;
                            z19 = z19;
                            z27 = z20;
                            i25 = i14;
                            z16 = z16;
                            i26 = i16;
                            i27 = 0;
                            if (i25 == 0) {
                                z29 = false;
                            } else {
                                i28 = 0;
                                i19 = 0;
                                while (i28 < 16) {
                                    i29 = (i25 >> (i28 * 2)) & 3;
                                    int i31119 = i28;
                                    if (i29 == 1) {
                                        if (i19 == 0) {
                                            i19 = 2;
                                        }
                                    } else if (i29 == 2) {
                                        i19 = 1;
                                    }
                                    i28 = i31119 + 1;
                                }
                                if (i19 != 0) {
                                    z28 = true;
                                } else {
                                    z28 = false;
                                }
                                boolean z3110 = z28;
                                F6.b.i(String.format("imageVersionIndicator = 0x%08x, bankEnabled=%b, updateBankIndicator=0x%02X", Integer.valueOf(i25), Boolean.valueOf(z3110), Integer.valueOf(i19)));
                                z29 = z3110;
                            }
                            int i311110 = i19;
                            if (z29) {
                                i30 = 2;
                            } else {
                                i30 = 1;
                                if (i18 == 1) {
                                    if (i15 > 0) {
                                        i30 = i32;
                                    } else {
                                        i30 = 2;
                                    }
                                }
                            }
                            this.f6776f = i3;
                            this.f6777g = b10;
                            if (b10 < 4) {
                                this.f6778h = i10;
                                this.f6782n = z26;
                                this.f6790v = i12;
                            } else {
                                this.f6784p = z14;
                                this.f6792z = z23;
                                this.f6742A = z21;
                                this.f6765Y = i23;
                            }
                            this.f6783o = i18;
                            this.k = z16;
                            this.f6780l = z17;
                            this.f6781m = i17;
                            this.f6745D = i15;
                            this.f6786r = z25;
                            this.f6787s = i22;
                            this.f6788t = z24;
                            this.f6756O = z29;
                            this.f6757P = i311110;
                            this.f6754M = i25;
                            this.f6785q = z19;
                            this.w = i24;
                            this.x = z27;
                            this.f6791y = z22;
                            this.f6789u = i21;
                            this.f6768a0 = i26;
                            this.f6770b0 = i27;
                            this.f6755N = i30;
                        }
                    } else {
                        i20 = 0;
                    }
                    if (iRemaining >= 9) {
                        try {
                            aVar2.a(byteBufferWrap.get(8) & 255);
                            if (iRemaining >= 10) {
                                try {
                                    if ((byteBufferWrap.get(9) & 4) == 4) {
                                        z31 = true;
                                    } else {
                                        z31 = false;
                                    }
                                    i11 = 1;
                                } catch (Exception e20) {
                                    e = e20;
                                    z13 = z30;
                                    i10 = 0;
                                    z10 = false;
                                    i11 = 0;
                                    i12 = 0;
                                    i16 = -1;
                                    z18 = false;
                                    F6.b.k(e.toString());
                                    boolean z3111 = z10;
                                    i10 = i10;
                                    z21 = z15;
                                    i15 = i15;
                                    z17 = z17;
                                    z22 = z13;
                                    z23 = z12;
                                    i18 = i18;
                                    z24 = z11;
                                    z25 = z3111;
                                    int i311111 = i20;
                                    i22 = i11;
                                    i23 = i311111;
                                    int i311112 = i17;
                                    i24 = i13;
                                    i17 = i311112;
                                    z26 = z18;
                                    i21 = i21;
                                    z19 = z19;
                                    z27 = z20;
                                    i25 = i14;
                                    z16 = z16;
                                    i26 = i16;
                                    i27 = 0;
                                    if (i25 == 0) {
                                        z29 = false;
                                    } else {
                                        i28 = 0;
                                        i19 = 0;
                                        while (i28 < 16) {
                                            i29 = (i25 >> (i28 * 2)) & 3;
                                            int i311113 = i28;
                                            if (i29 == 1) {
                                                if (i19 == 0) {
                                                    i19 = 2;
                                                }
                                            } else if (i29 == 2) {
                                                i19 = 1;
                                            }
                                            i28 = i311113 + 1;
                                        }
                                        if (i19 != 0) {
                                            z28 = true;
                                        } else {
                                            z28 = false;
                                        }
                                        boolean z3112 = z28;
                                        F6.b.i(String.format("imageVersionIndicator = 0x%08x, bankEnabled=%b, updateBankIndicator=0x%02X", Integer.valueOf(i25), Boolean.valueOf(z3112), Integer.valueOf(i19)));
                                        z29 = z3112;
                                    }
                                    int i311114 = i19;
                                    if (z29) {
                                        i30 = 2;
                                    } else {
                                        i30 = 1;
                                        if (i18 == 1) {
                                            if (i15 > 0) {
                                                i30 = i32;
                                            } else {
                                                i30 = 2;
                                            }
                                        }
                                    }
                                    this.f6776f = i3;
                                    this.f6777g = b10;
                                    if (b10 < 4) {
                                        this.f6778h = i10;
                                        this.f6782n = z26;
                                        this.f6790v = i12;
                                    } else {
                                        this.f6784p = z14;
                                        this.f6792z = z23;
                                        this.f6742A = z21;
                                        this.f6765Y = i23;
                                    }
                                    this.f6783o = i18;
                                    this.k = z16;
                                    this.f6780l = z17;
                                    this.f6781m = i17;
                                    this.f6745D = i15;
                                    this.f6786r = z25;
                                    this.f6787s = i22;
                                    this.f6788t = z24;
                                    this.f6756O = z29;
                                    this.f6757P = i311114;
                                    this.f6754M = i25;
                                    this.f6785q = z19;
                                    this.w = i24;
                                    this.x = z27;
                                    this.f6791y = z22;
                                    this.f6789u = i21;
                                    this.f6768a0 = i26;
                                    this.f6770b0 = i27;
                                    this.f6755N = i30;
                                }
                            } else {
                                z31 = false;
                                i11 = 0;
                            }
                            if (iRemaining >= 14 || b10 < 9) {
                                int i43 = i20;
                                i22 = i11;
                                i23 = i43;
                                int i44 = i17;
                                i24 = i13;
                                i17 = i44;
                                boolean z43 = z17;
                                z22 = z30;
                                z17 = z43;
                                z25 = z31;
                                z24 = z11;
                                z21 = z15;
                                i21 = i21;
                                z19 = z19;
                                z27 = z20;
                                z26 = false;
                                i10 = 0;
                                i12 = 0;
                                i27 = 0;
                                i15 = i15;
                                z23 = z12;
                                i18 = i18;
                                i25 = i14;
                                z16 = z16;
                                i26 = -1;
                            } else {
                                try {
                                    int i45 = byteBufferWrap.getShort(10) & 65535;
                                    try {
                                        z25 = z31;
                                        z21 = z15;
                                        i15 = i15;
                                        z23 = z12;
                                        i18 = i18;
                                        i25 = i14;
                                        z16 = z16;
                                        i26 = i45;
                                        int i46 = i20;
                                        i22 = i11;
                                        i23 = i46;
                                        int i47 = i17;
                                        i24 = i13;
                                        i17 = i47;
                                        boolean z44 = z17;
                                        z22 = z30;
                                        z17 = z44;
                                        i27 = byteBufferWrap.getShort(12) & 65535;
                                        z24 = z11;
                                        i21 = i21;
                                        z19 = z19;
                                        z27 = z20;
                                        z26 = false;
                                        i10 = 0;
                                        i12 = 0;
                                    } catch (Exception e21) {
                                        e = e21;
                                        boolean z45 = z30;
                                        i15 = i15;
                                        z13 = z45;
                                        z10 = z31;
                                        i16 = i45;
                                        z11 = z11;
                                        i18 = i18;
                                        i10 = 0;
                                        i12 = 0;
                                        z18 = false;
                                        F6.b.k(e.toString());
                                        boolean z3113 = z10;
                                        i10 = i10;
                                        z21 = z15;
                                        i15 = i15;
                                        z17 = z17;
                                        z22 = z13;
                                        z23 = z12;
                                        i18 = i18;
                                        z24 = z11;
                                        z25 = z3113;
                                        int i311115 = i20;
                                        i22 = i11;
                                        i23 = i311115;
                                        int i311116 = i17;
                                        i24 = i13;
                                        i17 = i311116;
                                        z26 = z18;
                                        i21 = i21;
                                        z19 = z19;
                                        z27 = z20;
                                        i25 = i14;
                                        z16 = z16;
                                        i26 = i16;
                                        i27 = 0;
                                    }
                                } catch (Exception e22) {
                                    e = e22;
                                    boolean z46 = z30;
                                    i15 = i15;
                                    z13 = z46;
                                    z10 = z31;
                                    i10 = 0;
                                    i12 = 0;
                                    i16 = -1;
                                    z18 = false;
                                    F6.b.k(e.toString());
                                    boolean z3114 = z10;
                                    i10 = i10;
                                    z21 = z15;
                                    i15 = i15;
                                    z17 = z17;
                                    z22 = z13;
                                    z23 = z12;
                                    i18 = i18;
                                    z24 = z11;
                                    z25 = z3114;
                                    int i311117 = i20;
                                    i22 = i11;
                                    i23 = i311117;
                                    int i311118 = i17;
                                    i24 = i13;
                                    i17 = i311118;
                                    z26 = z18;
                                    i21 = i21;
                                    z19 = z19;
                                    z27 = z20;
                                    i25 = i14;
                                    z16 = z16;
                                    i26 = i16;
                                    i27 = 0;
                                    if (i25 == 0) {
                                        z29 = false;
                                    } else {
                                        i28 = 0;
                                        i19 = 0;
                                        while (i28 < 16) {
                                            i29 = (i25 >> (i28 * 2)) & 3;
                                            int i311119 = i28;
                                            if (i29 == 1) {
                                                if (i19 == 0) {
                                                    i19 = 2;
                                                }
                                            } else if (i29 == 2) {
                                                i19 = 1;
                                            }
                                            i28 = i311119 + 1;
                                        }
                                        if (i19 != 0) {
                                            z28 = true;
                                        } else {
                                            z28 = false;
                                        }
                                        boolean z3115 = z28;
                                        F6.b.i(String.format("imageVersionIndicator = 0x%08x, bankEnabled=%b, updateBankIndicator=0x%02X", Integer.valueOf(i25), Boolean.valueOf(z3115), Integer.valueOf(i19)));
                                        z29 = z3115;
                                    }
                                    int i3111110 = i19;
                                    if (z29) {
                                        i30 = 2;
                                    } else {
                                        i30 = 1;
                                        if (i18 == 1) {
                                            if (i15 > 0) {
                                                i30 = i32;
                                            } else {
                                                i30 = 2;
                                            }
                                        }
                                    }
                                    this.f6776f = i3;
                                    this.f6777g = b10;
                                    if (b10 < 4) {
                                        this.f6778h = i10;
                                        this.f6782n = z26;
                                        this.f6790v = i12;
                                    } else {
                                        this.f6784p = z14;
                                        this.f6792z = z23;
                                        this.f6742A = z21;
                                        this.f6765Y = i23;
                                    }
                                    this.f6783o = i18;
                                    this.k = z16;
                                    this.f6780l = z17;
                                    this.f6781m = i17;
                                    this.f6745D = i15;
                                    this.f6786r = z25;
                                    this.f6787s = i22;
                                    this.f6788t = z24;
                                    this.f6756O = z29;
                                    this.f6757P = i3111110;
                                    this.f6754M = i25;
                                    this.f6785q = z19;
                                    this.w = i24;
                                    this.x = z27;
                                    this.f6791y = z22;
                                    this.f6789u = i21;
                                    this.f6768a0 = i26;
                                    this.f6770b0 = i27;
                                    this.f6755N = i30;
                                }
                            }
                        } catch (Exception e23) {
                            e = e23;
                            z13 = z30;
                            i10 = 0;
                            z10 = false;
                            i11 = 0;
                            i12 = 0;
                            i16 = -1;
                            z18 = false;
                            F6.b.k(e.toString());
                            boolean z3116 = z10;
                            i10 = i10;
                            z21 = z15;
                            i15 = i15;
                            z17 = z17;
                            z22 = z13;
                            z23 = z12;
                            i18 = i18;
                            z24 = z11;
                            z25 = z3116;
                            int i3111111 = i20;
                            i22 = i11;
                            i23 = i3111111;
                            int i3111112 = i17;
                            i24 = i13;
                            i17 = i3111112;
                            z26 = z18;
                            i21 = i21;
                            z19 = z19;
                            z27 = z20;
                            i25 = i14;
                            z16 = z16;
                            i26 = i16;
                            i27 = 0;
                            if (i25 == 0) {
                                z29 = false;
                            } else {
                                i28 = 0;
                                i19 = 0;
                                while (i28 < 16) {
                                    i29 = (i25 >> (i28 * 2)) & 3;
                                    int i3111113 = i28;
                                    if (i29 == 1) {
                                        if (i19 == 0) {
                                            i19 = 2;
                                        }
                                    } else if (i29 == 2) {
                                        i19 = 1;
                                    }
                                    i28 = i3111113 + 1;
                                }
                                if (i19 != 0) {
                                    z28 = true;
                                } else {
                                    z28 = false;
                                }
                                boolean z3117 = z28;
                                F6.b.i(String.format("imageVersionIndicator = 0x%08x, bankEnabled=%b, updateBankIndicator=0x%02X", Integer.valueOf(i25), Boolean.valueOf(z3117), Integer.valueOf(i19)));
                                z29 = z3117;
                            }
                            int i3111114 = i19;
                            if (z29) {
                                i30 = 2;
                            } else {
                                i30 = 1;
                                if (i18 == 1) {
                                    if (i15 > 0) {
                                        i30 = i32;
                                    } else {
                                        i30 = 2;
                                    }
                                }
                            }
                            this.f6776f = i3;
                            this.f6777g = b10;
                            if (b10 < 4) {
                                this.f6778h = i10;
                                this.f6782n = z26;
                                this.f6790v = i12;
                            } else {
                                this.f6784p = z14;
                                this.f6792z = z23;
                                this.f6742A = z21;
                                this.f6765Y = i23;
                            }
                            this.f6783o = i18;
                            this.k = z16;
                            this.f6780l = z17;
                            this.f6781m = i17;
                            this.f6745D = i15;
                            this.f6786r = z25;
                            this.f6787s = i22;
                            this.f6788t = z24;
                            this.f6756O = z29;
                            this.f6757P = i3111114;
                            this.f6754M = i25;
                            this.f6785q = z19;
                            this.w = i24;
                            this.x = z27;
                            this.f6791y = z22;
                            this.f6789u = i21;
                            this.f6768a0 = i26;
                            this.f6770b0 = i27;
                            this.f6755N = i30;
                        }
                    } else {
                        if (iRemaining >= 10) {
                            if ((byteBufferWrap.get(9) & 4) == 4) {
                                z31 = true;
                            } else {
                                z31 = false;
                            }
                            i11 = 1;
                        } else {
                            z31 = false;
                            i11 = 0;
                        }
                        if (iRemaining >= 14) {
                            int i48 = i20;
                            i22 = i11;
                            i23 = i48;
                            int i49 = i17;
                            i24 = i13;
                            i17 = i49;
                            boolean z47 = z17;
                            z22 = z30;
                            z17 = z47;
                            z25 = z31;
                            z24 = z11;
                            z21 = z15;
                            i21 = i21;
                            z19 = z19;
                            z27 = z20;
                            z26 = false;
                            i10 = 0;
                            i12 = 0;
                            i27 = 0;
                            i15 = i15;
                            z23 = z12;
                            i18 = i18;
                            i25 = i14;
                            z16 = z16;
                            i26 = -1;
                        } else {
                            int i410 = i20;
                            i22 = i11;
                            i23 = i410;
                            int i411 = i17;
                            i24 = i13;
                            i17 = i411;
                            boolean z48 = z17;
                            z22 = z30;
                            z17 = z48;
                            z25 = z31;
                            z24 = z11;
                            z21 = z15;
                            i21 = i21;
                            z19 = z19;
                            z27 = z20;
                            z26 = false;
                            i10 = 0;
                            i12 = 0;
                            i27 = 0;
                            i15 = i15;
                            z23 = z12;
                            i18 = i18;
                            i25 = i14;
                            z16 = z16;
                            i26 = -1;
                        }
                    }
                }
            } catch (Exception e24) {
                e = e24;
                i32 = 3;
                i10 = 0;
                z10 = false;
                z11 = false;
                i11 = 0;
                i12 = 0;
                i13 = 0;
                z12 = false;
                z13 = true;
                i14 = 0;
                b10 = 0;
                z14 = true;
                i15 = 0;
                z15 = false;
                i16 = -1;
                z16 = false;
                z17 = false;
                i17 = 1;
                z18 = false;
                i19 = 0;
                i18 = 0;
                i20 = 0;
                i21 = 0;
                z19 = false;
                z20 = false;
                F6.b.k(e.toString());
                boolean z3118 = z10;
                i10 = i10;
                z21 = z15;
                i15 = i15;
                z17 = z17;
                z22 = z13;
                z23 = z12;
                i18 = i18;
                z24 = z11;
                z25 = z3118;
                int i3111115 = i20;
                i22 = i11;
                i23 = i3111115;
                int i3111116 = i17;
                i24 = i13;
                i17 = i3111116;
                z26 = z18;
                i21 = i21;
                z19 = z19;
                z27 = z20;
                i25 = i14;
                z16 = z16;
                i26 = i16;
                i27 = 0;
                if (i25 == 0) {
                    z29 = false;
                } else {
                    i28 = 0;
                    i19 = 0;
                    while (i28 < 16) {
                        i29 = (i25 >> (i28 * 2)) & 3;
                        int i3111117 = i28;
                        if (i29 == 1) {
                            if (i19 == 0) {
                                i19 = 2;
                            }
                        } else if (i29 == 2) {
                            i19 = 1;
                        }
                        i28 = i3111117 + 1;
                    }
                    if (i19 != 0) {
                        z28 = true;
                    } else {
                        z28 = false;
                    }
                    boolean z3119 = z28;
                    F6.b.i(String.format("imageVersionIndicator = 0x%08x, bankEnabled=%b, updateBankIndicator=0x%02X", Integer.valueOf(i25), Boolean.valueOf(z3119), Integer.valueOf(i19)));
                    z29 = z3119;
                }
                int i3111118 = i19;
                if (z29) {
                    i30 = 2;
                } else {
                    i30 = 1;
                    if (i18 == 1) {
                        if (i15 > 0) {
                            i30 = i32;
                        } else {
                            i30 = 2;
                        }
                    }
                }
                this.f6776f = i3;
                this.f6777g = b10;
                if (b10 < 4) {
                    this.f6778h = i10;
                    this.f6782n = z26;
                    this.f6790v = i12;
                } else {
                    this.f6784p = z14;
                    this.f6792z = z23;
                    this.f6742A = z21;
                    this.f6765Y = i23;
                }
                this.f6783o = i18;
                this.k = z16;
                this.f6780l = z17;
                this.f6781m = i17;
                this.f6745D = i15;
                this.f6786r = z25;
                this.f6787s = i22;
                this.f6788t = z24;
                this.f6756O = z29;
                this.f6757P = i3111118;
                this.f6754M = i25;
                this.f6785q = z19;
                this.w = i24;
                this.x = z27;
                this.f6791y = z22;
                this.f6789u = i21;
                this.f6768a0 = i26;
                this.f6770b0 = i27;
                this.f6755N = i30;
            }
        } catch (Exception e25) {
            e = e25;
            i32 = 3;
            i3 = 3;
        }
        if (i25 == 0) {
            z29 = false;
        } else {
            i28 = 0;
            i19 = 0;
            while (i28 < 16) {
                i29 = (i25 >> (i28 * 2)) & 3;
                int i3111119 = i28;
                if (i29 == 1) {
                    if (i19 == 0) {
                        i19 = 2;
                    }
                } else if (i29 == 2) {
                    i19 = 1;
                }
                i28 = i3111119 + 1;
            }
            if (i19 != 0) {
                z28 = true;
            } else {
                z28 = false;
            }
            boolean z31110 = z28;
            F6.b.i(String.format("imageVersionIndicator = 0x%08x, bankEnabled=%b, updateBankIndicator=0x%02X", Integer.valueOf(i25), Boolean.valueOf(z31110), Integer.valueOf(i19)));
            z29 = z31110;
        }
        int i31111110 = i19;
        if (z29) {
            i30 = 2;
        } else {
            i30 = 1;
            if (i18 == 1) {
                if (i15 > 0) {
                    i30 = i32;
                } else {
                    i30 = 2;
                }
            }
        }
        this.f6776f = i3;
        this.f6777g = b10;
        if (b10 < 4) {
            this.f6778h = i10;
            this.f6782n = z26;
            this.f6790v = i12;
        } else {
            this.f6784p = z14;
            this.f6792z = z23;
            this.f6742A = z21;
            this.f6765Y = i23;
        }
        this.f6783o = i18;
        this.k = z16;
        this.f6780l = z17;
        this.f6781m = i17;
        this.f6745D = i15;
        this.f6786r = z25;
        this.f6787s = i22;
        this.f6788t = z24;
        this.f6756O = z29;
        this.f6757P = i31111110;
        this.f6754M = i25;
        this.f6785q = z19;
        this.w = i24;
        this.x = z27;
        this.f6791y = z22;
        this.f6789u = i21;
        this.f6768a0 = i26;
        this.f6770b0 = i27;
        this.f6755N = i30;
    }

    /* JADX WARN: Code duplicated, block: B:127:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:129:0x0203  */
    /* JADX WARN: Code duplicated, block: B:132:0x0209  */
    /* JADX WARN: Code duplicated, block: B:137:0x0233  */
    public final void q(byte[] bArr) {
        boolean z10;
        int i3;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        int i10;
        int i11;
        int i12;
        boolean z16;
        int i13;
        boolean z17;
        boolean z18;
        int i14;
        int i15;
        int i16;
        int i17;
        byte b10;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        boolean z19;
        boolean z20;
        int i23;
        int i24;
        int i25;
        boolean z21;
        boolean z22;
        boolean z23;
        byte b11;
        int i26;
        boolean z24;
        boolean z25;
        boolean z26;
        boolean z27;
        int i27;
        boolean z28;
        int i28;
        int i29;
        boolean z29;
        boolean z30;
        int i30;
        boolean z31;
        int i31;
        a aVar = new a(0);
        a aVar2 = new a(0);
        a aVar3 = new a(0);
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
        int iRemaining = byteBufferWrap.remaining();
        if (iRemaining <= 0) {
            F6.b.k(String.format("len(%d) <= offset(%d)", Integer.valueOf(iRemaining), 0));
            return;
        }
        int i32 = iRemaining >= 1 ? byteBufferWrap.get(0) & 255 : 3;
        byte b12 = iRemaining >= 2 ? (byte) (byteBufferWrap.get(1) & 15) : (byte) 0;
        if (b12 <= 5) {
            byte b13 = iRemaining >= 3 ? byteBufferWrap.get(2) : (byte) 0;
            if (iRemaining >= 4) {
                byte b14 = byteBufferWrap.get(3);
                z29 = (b14 & 1) != 0;
                z15 = ((b14 & 2) >> 1) != 0;
                i10 = (b14 & 4) >> 2;
                z30 = ((b14 & 8) >> 3) != 0;
                i30 = (b14 & 16) >> 4;
                z31 = ((b14 & 32) >> 5) != 0;
                i29 = (b14 & 64) >> 6;
            } else {
                i10 = 1;
                i29 = 0;
                z29 = false;
                z15 = false;
                z30 = false;
                i30 = 0;
                z31 = false;
            }
            int i33 = iRemaining >= 5 ? byteBufferWrap.get(4) & 1 : 0;
            int i34 = iRemaining >= 7 ? byteBufferWrap.get(6) & 255 : 0;
            i23 = iRemaining >= 12 ? byteBufferWrap.getInt(8) : 0;
            if (i23 == 0) {
                z20 = false;
                i31 = 0;
            } else {
                i31 = 0;
                for (int i35 = 0; i35 < 16; i35++) {
                    int i36 = (i23 >> (i35 * 2)) & 3;
                    if (i36 == 1) {
                        if (i31 == 0) {
                            i31 = 2;
                        }
                    } else if (i36 == 2) {
                        i31 = 1;
                    }
                }
                z20 = i31 != 0;
                F6.b.i(String.format("imageVersionIndicator = 0x%08x, bankEnabled=%b, updateBankIndicator=0x%02X", Integer.valueOf(i23), Boolean.valueOf(z20), Integer.valueOf(i31)));
            }
            i24 = i31;
            i14 = i34;
            i21 = i33;
            i25 = i29;
            z19 = true;
            z25 = z29;
            i27 = i30;
            z21 = z31;
            z26 = false;
            i17 = 0;
            z13 = false;
            z24 = false;
            i26 = 0;
            z27 = false;
            i20 = 0;
            z22 = false;
            i22 = -1;
            b11 = b13;
            z23 = z30;
        } else {
            if (iRemaining >= 3) {
                byte b15 = byteBufferWrap.get(2);
                z14 = (b15 & 1) != 0;
                z15 = ((b15 & 2) >> 1) != 0;
                i10 = (b15 & 4) >> 2;
                i11 = (b15 & 8) >> 3;
                int i37 = (b15 & 48) >> 4;
                z10 = i37 == 1;
                z13 = i37 == 2;
                z12 = (b15 & 64) == 64;
                z11 = (b15 & 128) == 128;
                i3 = 1;
            } else {
                z10 = false;
                i3 = 0;
                z11 = false;
                z12 = false;
                z13 = false;
                z14 = false;
                z15 = false;
                i10 = 1;
                i11 = 0;
            }
            if (iRemaining >= 4) {
                byte b16 = byteBufferWrap.get(3);
                i12 = b16 & 3;
                i13 = (b16 & 12) >> 2;
                z17 = i12 == 2;
                z18 = ((b16 & 16) >> 4) != 0;
                z16 = ((b16 & 32) >> 5) == 0;
            } else {
                i12 = 0;
                z16 = true;
                i13 = 0;
                z17 = false;
                z18 = false;
            }
            i14 = iRemaining >= 5 ? byteBufferWrap.get(4) & 255 : 0;
            boolean z32 = z10;
            if (iRemaining >= 6) {
                int i38 = byteBufferWrap.get(5) & 255;
                aVar.a(i38);
                if (i38 == 0) {
                    i15 = 3;
                    i16 = 0;
                } else if (i38 == 1) {
                    i15 = 1;
                    i16 = 2;
                } else if (i38 == 2) {
                    i15 = 2;
                    i16 = 1;
                }
                if (iRemaining >= 8) {
                    i17 = byteBufferWrap.getShort(6) & 65535;
                } else {
                    i17 = 0;
                }
                int i39 = i15;
                if (iRemaining >= 9) {
                    aVar2.a(byteBufferWrap.get(8) & 255);
                }
                boolean z33 = aVar.f6650b;
                if (b12 >= 11 || iRemaining < 13) {
                    b10 = 12;
                    i18 = 0;
                    i19 = -1;
                } else {
                    int i40 = byteBufferWrap.getShort(9) & 65535;
                    i18 = byteBufferWrap.getShort(11) & 65535;
                    i19 = i40;
                    b10 = 12;
                }
                if (b12 >= b10 && iRemaining >= 14) {
                    byteBufferWrap.get(13);
                }
                i20 = i18;
                i21 = i12;
                i22 = i19;
                z19 = z16;
                z20 = z33;
                i23 = i39;
                i24 = i16;
                i25 = i13;
                z21 = z17;
                z22 = z18;
                z23 = false;
                b11 = 0;
                i26 = i3;
                z24 = z12;
                z25 = z14;
                z26 = z32;
                z27 = z11;
                i27 = i11;
            }
            i15 = 0;
            i16 = 0;
            if (iRemaining >= 8) {
                i17 = byteBufferWrap.getShort(6) & 65535;
            } else {
                i17 = 0;
            }
            int i310 = i15;
            if (iRemaining >= 9) {
                aVar2.a(byteBufferWrap.get(8) & 255);
            }
            boolean z34 = aVar.f6650b;
            if (b12 >= 11) {
                b10 = 12;
                i18 = 0;
                i19 = -1;
            } else {
                b10 = 12;
                i18 = 0;
                i19 = -1;
            }
            if (b12 >= b10) {
                byteBufferWrap.get(13);
            }
            i20 = i18;
            i21 = i12;
            i22 = i19;
            z19 = z16;
            z20 = z34;
            i23 = i310;
            i24 = i16;
            i25 = i13;
            z21 = z17;
            z22 = z18;
            z23 = false;
            b11 = 0;
            i26 = i3;
            z24 = z12;
            z25 = z14;
            z26 = z32;
            z27 = z11;
            i27 = i11;
        }
        int i41 = i10;
        if (!z20) {
            z28 = z25;
            i28 = 1;
            if (i27 == 1) {
                if (i14 > 0) {
                    i28 = 3;
                }
            }
            this.f6776f = i32;
            this.f6777g = b12;
            this.f6778h = b11;
            this.f6782n = z23;
            this.f6792z = z26;
            this.f6742A = z13;
            this.f6758Q = aVar2;
            this.f6759R = aVar3;
            this.f6757P = i24;
            this.f6765Y = i17;
            this.f6756O = z20;
            this.f6783o = i27;
            this.f6745D = i14;
            this.f6754M = i23;
            this.k = z28;
            this.f6780l = z15;
            this.f6781m = i41;
            this.f6786r = z27;
            this.f6787s = i26;
            this.f6788t = z24;
            this.f6768a0 = i22;
            this.f6770b0 = i20;
            this.f6785q = z21;
            this.f6789u = i25;
            this.w = i21;
            this.x = z22;
            this.f6791y = z19;
            this.f6755N = i28;
        }
        z28 = z25;
        i28 = 2;
        this.f6776f = i32;
        this.f6777g = b12;
        this.f6778h = b11;
        this.f6782n = z23;
        this.f6792z = z26;
        this.f6742A = z13;
        this.f6758Q = aVar2;
        this.f6759R = aVar3;
        this.f6757P = i24;
        this.f6765Y = i17;
        this.f6756O = z20;
        this.f6783o = i27;
        this.f6745D = i14;
        this.f6754M = i23;
        this.k = z28;
        this.f6780l = z15;
        this.f6781m = i41;
        this.f6786r = z27;
        this.f6787s = i26;
        this.f6788t = z24;
        this.f6768a0 = i22;
        this.f6770b0 = i20;
        this.f6785q = z21;
        this.f6789u = i25;
        this.w = i21;
        this.x = z22;
        this.f6791y = z19;
        this.f6755N = i28;
    }

    /* JADX WARN: Code duplicated, block: B:112:0x015f  */
    public final void r(byte[] bArr) {
        int i3;
        int i10;
        boolean z10;
        byte b10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        boolean z11;
        int i16;
        boolean z12;
        boolean z13;
        boolean z14;
        int i17;
        boolean z15;
        int i18;
        int i19;
        int i20;
        boolean z16;
        boolean z17;
        boolean z18;
        boolean z19;
        boolean z20;
        int i21;
        int i22;
        int i23;
        if (bArr == null) {
            return;
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
        int iRemaining = byteBufferWrap.remaining();
        if (iRemaining <= 0) {
            return;
        }
        int i24 = 1;
        int i25 = 256;
        try {
            i10 = byteBufferWrap.get(0) & 255;
            try {
                b10 = (byte) (byteBufferWrap.get(1) & 15);
                if (iRemaining >= 3) {
                    try {
                        i15 = byteBufferWrap.get(2) & 255;
                    } catch (Exception e10) {
                        e = e10;
                        z10 = false;
                        i12 = 0;
                        i14 = 0;
                        i15 = 0;
                        z11 = false;
                        i16 = 0;
                        z12 = false;
                        z13 = false;
                        z14 = false;
                        i17 = 0;
                        z15 = false;
                        i24 = 1;
                        i3 = 1;
                        i13 = -1;
                        i11 = 0;
                        b10 = b10;
                        F6.b.k(e.toString());
                        b10 = b10;
                        i18 = i3;
                        i19 = i11;
                        i20 = i24;
                        z16 = z13;
                        z17 = z10;
                        z18 = z14;
                        z19 = z11;
                        z20 = z15;
                        i21 = i17;
                        this.f6776f = i10;
                        this.f6777g = b10;
                        this.f6778h = i15;
                        this.k = z12;
                        this.f6780l = z16;
                        this.f6781m = i18;
                        this.f6782n = z18;
                        this.f6783o = i16;
                        this.f6771c0 = z20;
                        this.f6744C = i25;
                        this.f6745D = i12;
                        this.f6754M = i14;
                        this.f6768a0 = i13;
                        this.f6770b0 = i21;
                        this.f6755N = i20;
                        this.f6756O = z19;
                        this.f6757P = i19;
                        this.f6786r = z17;
                    }
                } else {
                    i15 = 0;
                }
                if (iRemaining >= 4) {
                    try {
                        byte b11 = byteBufferWrap.get(3);
                        z12 = (b11 & 1) != 0;
                        z13 = ((b11 & 2) >> 1) != 0;
                        i3 = (b11 & 4) >> 2;
                        z14 = ((b11 & 8) >> 3) != 0;
                        int i26 = (b11 & 16) >> 4;
                        z15 = b10 < 4 ? b10 == 3 : ((b11 & 32) >> 5) != 0;
                        z10 = b10 >= 5 && (b11 & 64) == 64;
                        i16 = i26;
                    } catch (Exception e11) {
                        e = e11;
                        i24 = 1;
                        i3 = 1;
                        b10 = b10;
                        z10 = false;
                        i11 = 0;
                        i12 = 0;
                        i13 = -1;
                        i14 = 0;
                        z11 = false;
                        i16 = 0;
                        z12 = false;
                        z13 = false;
                        z14 = false;
                        i17 = 0;
                        z15 = false;
                        F6.b.k(e.toString());
                        b10 = b10;
                        i18 = i3;
                        i19 = i11;
                        i20 = i24;
                        z16 = z13;
                        z17 = z10;
                        z18 = z14;
                        z19 = z11;
                        z20 = z15;
                        i21 = i17;
                        this.f6776f = i10;
                        this.f6777g = b10;
                        this.f6778h = i15;
                        this.k = z12;
                        this.f6780l = z16;
                        this.f6781m = i18;
                        this.f6782n = z18;
                        this.f6783o = i16;
                        this.f6771c0 = z20;
                        this.f6744C = i25;
                        this.f6745D = i12;
                        this.f6754M = i14;
                        this.f6768a0 = i13;
                        this.f6770b0 = i21;
                        this.f6755N = i20;
                        this.f6756O = z19;
                        this.f6757P = i19;
                        this.f6786r = z17;
                    }
                } else {
                    i3 = 1;
                    z10 = false;
                    i16 = 0;
                    z12 = false;
                    z13 = false;
                    z14 = false;
                    z15 = false;
                }
                if (iRemaining >= 5) {
                    try {
                        i25 = byteBufferWrap.getShort(4) & 65535;
                    } catch (Exception e12) {
                        e = e12;
                        i11 = 0;
                        i12 = 0;
                        i13 = -1;
                        i14 = 0;
                        z11 = false;
                        i17 = 0;
                        F6.b.k(e.toString());
                        b10 = b10;
                        i18 = i3;
                        i19 = i11;
                        i20 = i24;
                        z16 = z13;
                        z17 = z10;
                        z18 = z14;
                        z19 = z11;
                        z20 = z15;
                        i21 = i17;
                        this.f6776f = i10;
                        this.f6777g = b10;
                        this.f6778h = i15;
                        this.k = z12;
                        this.f6780l = z16;
                        this.f6781m = i18;
                        this.f6782n = z18;
                        this.f6783o = i16;
                        this.f6771c0 = z20;
                        this.f6744C = i25;
                        this.f6745D = i12;
                        this.f6754M = i14;
                        this.f6768a0 = i13;
                        this.f6770b0 = i21;
                        this.f6755N = i20;
                        this.f6756O = z19;
                        this.f6757P = i19;
                        this.f6786r = z17;
                    }
                }
                i12 = iRemaining >= 7 ? byteBufferWrap.get(6) & 255 : 0;
                if (iRemaining >= 12) {
                    try {
                        i14 = byteBufferWrap.getInt(8);
                    } catch (Exception e13) {
                        e = e13;
                        i11 = 0;
                        i13 = -1;
                        i14 = 0;
                        z11 = false;
                        i17 = 0;
                        F6.b.k(e.toString());
                        b10 = b10;
                        i18 = i3;
                        i19 = i11;
                        i20 = i24;
                        z16 = z13;
                        z17 = z10;
                        z18 = z14;
                        z19 = z11;
                        z20 = z15;
                        i21 = i17;
                        this.f6776f = i10;
                        this.f6777g = b10;
                        this.f6778h = i15;
                        this.k = z12;
                        this.f6780l = z16;
                        this.f6781m = i18;
                        this.f6782n = z18;
                        this.f6783o = i16;
                        this.f6771c0 = z20;
                        this.f6744C = i25;
                        this.f6745D = i12;
                        this.f6754M = i14;
                        this.f6768a0 = i13;
                        this.f6770b0 = i21;
                        this.f6755N = i20;
                        this.f6756O = z19;
                        this.f6757P = i19;
                        this.f6786r = z17;
                    }
                } else {
                    i14 = 0;
                }
                if (iRemaining < 14 || b10 < 4) {
                    i13 = -1;
                } else {
                    try {
                        i13 = byteBufferWrap.getShort(12) & 65535;
                    } catch (Exception e14) {
                        e = e14;
                        i11 = 0;
                        i13 = -1;
                        z11 = false;
                        i24 = 1;
                        i17 = 0;
                        F6.b.k(e.toString());
                        b10 = b10;
                        i18 = i3;
                        i19 = i11;
                        i20 = i24;
                        z16 = z13;
                        z17 = z10;
                        z18 = z14;
                        z19 = z11;
                        z20 = z15;
                        i21 = i17;
                        this.f6776f = i10;
                        this.f6777g = b10;
                        this.f6778h = i15;
                        this.k = z12;
                        this.f6780l = z16;
                        this.f6781m = i18;
                        this.f6782n = z18;
                        this.f6783o = i16;
                        this.f6771c0 = z20;
                        this.f6744C = i25;
                        this.f6745D = i12;
                        this.f6754M = i14;
                        this.f6768a0 = i13;
                        this.f6770b0 = i21;
                        this.f6755N = i20;
                        this.f6756O = z19;
                        this.f6757P = i19;
                        this.f6786r = z17;
                    }
                }
                if (iRemaining < 16 || b10 < 5) {
                    i22 = 0;
                } else {
                    try {
                        i22 = byteBufferWrap.getShort(14) & 65535;
                    } catch (Exception e15) {
                        e = e15;
                        i11 = 0;
                        z11 = false;
                        i24 = 1;
                        i17 = 0;
                        F6.b.k(e.toString());
                        b10 = b10;
                        i18 = i3;
                        i19 = i11;
                        i20 = i24;
                        z16 = z13;
                        z17 = z10;
                        z18 = z14;
                        z19 = z11;
                        z20 = z15;
                        i21 = i17;
                    }
                }
                if (i14 == 0) {
                    i17 = i22;
                    i11 = 0;
                    z11 = false;
                } else {
                    int i27 = 0;
                    i11 = 0;
                    for (int i28 = 16; i27 < i28; i28 = 16) {
                        int i29 = (i14 >> (i27 * 2)) & 3;
                        if (i29 == 1) {
                            if (i11 == 0) {
                                i11 = 2;
                            }
                        } else if (i29 == 2) {
                            i11 = 1;
                        }
                        i27++;
                    }
                    z11 = i11 != 0;
                    try {
                        i17 = i22;
                        try {
                            F6.b.i(String.format("imageVersionIndicator = 0x%08x, bankEnabled=%b, updateBankIndicator=0x%02X", Integer.valueOf(i14), Boolean.valueOf(z11), Integer.valueOf(i11)));
                        } catch (Exception e16) {
                            e = e16;
                            i24 = 1;
                            z10 = z10;
                            b10 = b10;
                            F6.b.k(e.toString());
                            b10 = b10;
                            i18 = i3;
                            i19 = i11;
                            i20 = i24;
                            z16 = z13;
                            z17 = z10;
                            z18 = z14;
                            z19 = z11;
                            z20 = z15;
                            i21 = i17;
                        }
                    } catch (Exception e17) {
                        e = e17;
                        i17 = i22;
                    }
                }
                if (z11) {
                    i23 = 2;
                } else if (i16 != 1) {
                    i23 = 1;
                } else if (i12 > 0) {
                    i23 = 3;
                } else {
                    i23 = 2;
                }
                z16 = z13;
                z17 = z10;
                i18 = i3;
                i19 = i11;
                i20 = i23;
                z18 = z14;
                i21 = i17;
                z19 = z11;
                z20 = z15;
            } catch (Exception e18) {
                e = e18;
                i24 = 1;
                i3 = 1;
                z10 = false;
                b10 = 0;
                i11 = 0;
                i12 = 0;
                i13 = -1;
                i14 = 0;
                i15 = 0;
                z11 = false;
                i16 = 0;
                z12 = false;
                z13 = false;
                z14 = false;
                i17 = 0;
                z15 = false;
                F6.b.k(e.toString());
                b10 = b10;
                i18 = i3;
                i19 = i11;
                i20 = i24;
                z16 = z13;
                z17 = z10;
                z18 = z14;
                z19 = z11;
                z20 = z15;
                i21 = i17;
                this.f6776f = i10;
                this.f6777g = b10;
                this.f6778h = i15;
                this.k = z12;
                this.f6780l = z16;
                this.f6781m = i18;
                this.f6782n = z18;
                this.f6783o = i16;
                this.f6771c0 = z20;
                this.f6744C = i25;
                this.f6745D = i12;
                this.f6754M = i14;
                this.f6768a0 = i13;
                this.f6770b0 = i21;
                this.f6755N = i20;
                this.f6756O = z19;
                this.f6757P = i19;
                this.f6786r = z17;
            }
        } catch (Exception e19) {
            e = e19;
            i24 = 1;
            i3 = 1;
            i10 = 3;
        }
        this.f6776f = i10;
        this.f6777g = b10;
        this.f6778h = i15;
        this.k = z12;
        this.f6780l = z16;
        this.f6781m = i18;
        this.f6782n = z18;
        this.f6783o = i16;
        this.f6771c0 = z20;
        this.f6744C = i25;
        this.f6745D = i12;
        this.f6754M = i14;
        this.f6768a0 = i13;
        this.f6770b0 = i21;
        this.f6755N = i20;
        this.f6756O = z19;
        this.f6757P = i19;
        this.f6786r = z17;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0164  */
    /* JADX WARN: Code duplicated, block: B:111:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:119:0x0221  */
    /* JADX WARN: Code duplicated, block: B:121:0x0225  */
    /* JADX WARN: Code duplicated, block: B:123:0x022a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:124:0x022c  */
    /* JADX WARN: Code duplicated, block: B:83:0x012e  */
    /* JADX WARN: Code duplicated, block: B:90:0x0145  */
    /* JADX WARN: Code duplicated, block: B:93:0x014b  */
    /* JADX WARN: Code duplicated, block: B:97:0x015f A[Catch: Exception -> 0x0157, TRY_LEAVE, TryCatch #7 {Exception -> 0x0157, blocks: (B:94:0x014d, B:97:0x015f), top: B:141:0x014d }] */
    public final void s(byte[] bArr) {
        boolean z10;
        int i3;
        boolean z11;
        boolean z12;
        int i10;
        boolean z13;
        boolean z14;
        int i11;
        byte b10;
        boolean z15;
        int i12;
        int i13;
        boolean z16;
        boolean z17;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        boolean z18;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        boolean z19;
        boolean z20;
        byte b11;
        int i25;
        int i26;
        boolean z21;
        boolean z22;
        int i27;
        int i28;
        boolean z23;
        int i29;
        int i30;
        a aVar;
        int i31;
        int i32;
        int i33;
        int i34;
        boolean z24;
        a aVar2 = new a(0);
        a aVar3 = new a(0);
        a aVar4 = new a(0);
        if (bArr == null) {
            return;
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
        int iRemaining = byteBufferWrap.remaining();
        if (iRemaining <= 0) {
            return;
        }
        try {
            i11 = byteBufferWrap.get(0) & 255;
            try {
                b10 = (byte) (byteBufferWrap.get(1) & 15);
                if (iRemaining >= 3) {
                    try {
                        byte b12 = byteBufferWrap.get(2);
                        z16 = (b12 & 1) != 0;
                        z17 = ((b12 & 2) >> 1) != 0;
                        i14 = (b12 & 4) >> 2;
                        i15 = (b12 & 8) >> 3;
                        z11 = ((b12 & 16) >> 4) == 1;
                        z13 = ((b12 & 32) >> 5) == 1;
                        i32 = 7;
                        z14 = (b12 & 64) == 64;
                        z15 = ((b12 & 128) >> 7) == 1;
                        i13 = 1;
                    } catch (Exception e10) {
                        e = e10;
                        z11 = true;
                        i14 = 1;
                        z10 = false;
                        i3 = 0;
                        z12 = false;
                        i10 = 0;
                        z13 = false;
                        z14 = false;
                        z15 = false;
                        i12 = 0;
                        i13 = 0;
                        z16 = false;
                        z17 = false;
                        i15 = 0;
                        i16 = 0;
                        i17 = -1;
                        i18 = 0;
                        i19 = 0;
                        F6.b.k(e.toString());
                        int i35 = i12;
                        b11 = b10;
                        i26 = i35;
                        z18 = z10;
                        i21 = i13;
                        i30 = i15;
                        i20 = i18;
                        i29 = i19;
                        i22 = i3;
                        z20 = z15;
                        z23 = z16;
                        z19 = z14;
                        i25 = i11;
                        z21 = z17;
                        i24 = 0;
                        z22 = z13;
                        i27 = i10;
                        i28 = i14;
                        i23 = i17;
                        if (z18) {
                            aVar = aVar4;
                            i31 = 1;
                            if (i30 == 1) {
                                if (i26 > 0) {
                                    i31 = 3;
                                }
                            }
                            this.f6776f = i25;
                            this.f6777g = b11;
                            this.k = z23;
                            this.f6780l = z21;
                            this.f6781m = i28;
                            this.f6783o = i30;
                            this.f6784p = z11;
                            this.f6773d0 = z22;
                            this.f6775e0 = z20;
                            this.w = i27;
                            this.f6789u = i29;
                            this.f6785q = z12;
                            this.f6745D = i26;
                            this.f6755N = i31;
                            this.f6758Q = aVar3;
                            this.f6759R = aVar;
                            this.f6756O = z18;
                            this.f6757P = i20;
                            this.f6754M = i16;
                            this.f6765Y = i22;
                            this.f6768a0 = i23;
                            this.f6770b0 = i24;
                            this.f6786r = z19;
                            this.f6787s = i21;
                        }
                        aVar = aVar4;
                        i31 = 2;
                        this.f6776f = i25;
                        this.f6777g = b11;
                        this.k = z23;
                        this.f6780l = z21;
                        this.f6781m = i28;
                        this.f6783o = i30;
                        this.f6784p = z11;
                        this.f6773d0 = z22;
                        this.f6775e0 = z20;
                        this.w = i27;
                        this.f6789u = i29;
                        this.f6785q = z12;
                        this.f6745D = i26;
                        this.f6755N = i31;
                        this.f6758Q = aVar3;
                        this.f6759R = aVar;
                        this.f6756O = z18;
                        this.f6757P = i20;
                        this.f6754M = i16;
                        this.f6765Y = i22;
                        this.f6768a0 = i23;
                        this.f6770b0 = i24;
                        this.f6786r = z19;
                        this.f6787s = i21;
                    }
                } else {
                    i32 = 7;
                    z11 = true;
                    i14 = 1;
                    z13 = false;
                    z14 = false;
                    z15 = false;
                    i13 = 0;
                    z16 = false;
                    z17 = false;
                    i15 = 0;
                }
                if (iRemaining >= 4) {
                    try {
                        byte b13 = byteBufferWrap.get(3);
                        i10 = b13 & 3;
                        i19 = (b13 & 12) >> 2;
                        z12 = i10 == 2;
                    } catch (Exception e11) {
                        e = e11;
                        z10 = false;
                        i3 = 0;
                        z12 = false;
                        i10 = 0;
                        i12 = 0;
                        i16 = 0;
                        i17 = -1;
                        i18 = 0;
                        i19 = 0;
                        F6.b.k(e.toString());
                        int i36 = i12;
                        b11 = b10;
                        i26 = i36;
                        z18 = z10;
                        i21 = i13;
                        i30 = i15;
                        i20 = i18;
                        i29 = i19;
                        i22 = i3;
                        z20 = z15;
                        z23 = z16;
                        z19 = z14;
                        i25 = i11;
                        z21 = z17;
                        i24 = 0;
                        z22 = z13;
                        i27 = i10;
                        i28 = i14;
                        i23 = i17;
                        if (z18) {
                            aVar = aVar4;
                            i31 = 1;
                            if (i30 == 1) {
                                if (i26 > 0) {
                                    i31 = 3;
                                }
                            }
                            this.f6776f = i25;
                            this.f6777g = b11;
                            this.k = z23;
                            this.f6780l = z21;
                            this.f6781m = i28;
                            this.f6783o = i30;
                            this.f6784p = z11;
                            this.f6773d0 = z22;
                            this.f6775e0 = z20;
                            this.w = i27;
                            this.f6789u = i29;
                            this.f6785q = z12;
                            this.f6745D = i26;
                            this.f6755N = i31;
                            this.f6758Q = aVar3;
                            this.f6759R = aVar;
                            this.f6756O = z18;
                            this.f6757P = i20;
                            this.f6754M = i16;
                            this.f6765Y = i22;
                            this.f6768a0 = i23;
                            this.f6770b0 = i24;
                            this.f6786r = z19;
                            this.f6787s = i21;
                        }
                        aVar = aVar4;
                        i31 = 2;
                        this.f6776f = i25;
                        this.f6777g = b11;
                        this.k = z23;
                        this.f6780l = z21;
                        this.f6781m = i28;
                        this.f6783o = i30;
                        this.f6784p = z11;
                        this.f6773d0 = z22;
                        this.f6775e0 = z20;
                        this.w = i27;
                        this.f6789u = i29;
                        this.f6785q = z12;
                        this.f6745D = i26;
                        this.f6755N = i31;
                        this.f6758Q = aVar3;
                        this.f6759R = aVar;
                        this.f6756O = z18;
                        this.f6757P = i20;
                        this.f6754M = i16;
                        this.f6765Y = i22;
                        this.f6768a0 = i23;
                        this.f6770b0 = i24;
                        this.f6786r = z19;
                        this.f6787s = i21;
                    }
                } else {
                    z12 = false;
                    i10 = 0;
                    i19 = 0;
                }
                if (iRemaining >= 6) {
                    try {
                        i12 = byteBufferWrap.getShort(4) & 65535;
                    } catch (Exception e12) {
                        e = e12;
                        z10 = false;
                        i3 = 0;
                        i12 = 0;
                        i16 = 0;
                        i17 = -1;
                        i18 = 0;
                        F6.b.k(e.toString());
                        int i37 = i12;
                        b11 = b10;
                        i26 = i37;
                        z18 = z10;
                        i21 = i13;
                        i30 = i15;
                        i20 = i18;
                        i29 = i19;
                        i22 = i3;
                        z20 = z15;
                        z23 = z16;
                        z19 = z14;
                        i25 = i11;
                        z21 = z17;
                        i24 = 0;
                        z22 = z13;
                        i27 = i10;
                        i28 = i14;
                        i23 = i17;
                        if (z18) {
                            aVar = aVar4;
                            i31 = 1;
                            if (i30 == 1) {
                                if (i26 > 0) {
                                    i31 = 3;
                                }
                            }
                            this.f6776f = i25;
                            this.f6777g = b11;
                            this.k = z23;
                            this.f6780l = z21;
                            this.f6781m = i28;
                            this.f6783o = i30;
                            this.f6784p = z11;
                            this.f6773d0 = z22;
                            this.f6775e0 = z20;
                            this.w = i27;
                            this.f6789u = i29;
                            this.f6785q = z12;
                            this.f6745D = i26;
                            this.f6755N = i31;
                            this.f6758Q = aVar3;
                            this.f6759R = aVar;
                            this.f6756O = z18;
                            this.f6757P = i20;
                            this.f6754M = i16;
                            this.f6765Y = i22;
                            this.f6768a0 = i23;
                            this.f6770b0 = i24;
                            this.f6786r = z19;
                            this.f6787s = i21;
                        }
                        aVar = aVar4;
                        i31 = 2;
                        this.f6776f = i25;
                        this.f6777g = b11;
                        this.k = z23;
                        this.f6780l = z21;
                        this.f6781m = i28;
                        this.f6783o = i30;
                        this.f6784p = z11;
                        this.f6773d0 = z22;
                        this.f6775e0 = z20;
                        this.w = i27;
                        this.f6789u = i29;
                        this.f6785q = z12;
                        this.f6745D = i26;
                        this.f6755N = i31;
                        this.f6758Q = aVar3;
                        this.f6759R = aVar;
                        this.f6756O = z18;
                        this.f6757P = i20;
                        this.f6754M = i16;
                        this.f6765Y = i22;
                        this.f6768a0 = i23;
                        this.f6770b0 = i24;
                        this.f6786r = z19;
                        this.f6787s = i21;
                    }
                } else {
                    i12 = 0;
                }
                z11 = z11;
                if (iRemaining >= i32) {
                    try {
                        int i38 = byteBufferWrap.get(6) & 255;
                        aVar2.a(i38);
                        if (i38 == 0) {
                            z12 = z12;
                            i33 = 3;
                            i18 = 0;
                        } else {
                            z12 = z12;
                            if (i38 == 1) {
                                i33 = 1;
                                i18 = 2;
                            } else if (i38 == 2) {
                                i33 = 2;
                                i18 = 1;
                            }
                        }
                        if (iRemaining >= 9) {
                            try {
                                i34 = byteBufferWrap.getShort(7) & 65535;
                            } catch (Exception e13) {
                                e = e13;
                                i16 = i33;
                                z10 = false;
                                i3 = 0;
                                i17 = -1;
                                F6.b.k(e.toString());
                                int i39 = i12;
                                b11 = b10;
                                i26 = i39;
                                z18 = z10;
                                i21 = i13;
                                i30 = i15;
                                i20 = i18;
                                i29 = i19;
                                i22 = i3;
                                z20 = z15;
                                z23 = z16;
                                z19 = z14;
                                i25 = i11;
                                z21 = z17;
                                i24 = 0;
                                z22 = z13;
                                i27 = i10;
                                i28 = i14;
                                i23 = i17;
                                if (z18) {
                                    aVar = aVar4;
                                    i31 = 1;
                                    if (i30 == 1) {
                                        if (i26 > 0) {
                                            i31 = 3;
                                        }
                                    }
                                    this.f6776f = i25;
                                    this.f6777g = b11;
                                    this.k = z23;
                                    this.f6780l = z21;
                                    this.f6781m = i28;
                                    this.f6783o = i30;
                                    this.f6784p = z11;
                                    this.f6773d0 = z22;
                                    this.f6775e0 = z20;
                                    this.w = i27;
                                    this.f6789u = i29;
                                    this.f6785q = z12;
                                    this.f6745D = i26;
                                    this.f6755N = i31;
                                    this.f6758Q = aVar3;
                                    this.f6759R = aVar;
                                    this.f6756O = z18;
                                    this.f6757P = i20;
                                    this.f6754M = i16;
                                    this.f6765Y = i22;
                                    this.f6768a0 = i23;
                                    this.f6770b0 = i24;
                                    this.f6786r = z19;
                                    this.f6787s = i21;
                                }
                                aVar = aVar4;
                                i31 = 2;
                                this.f6776f = i25;
                                this.f6777g = b11;
                                this.k = z23;
                                this.f6780l = z21;
                                this.f6781m = i28;
                                this.f6783o = i30;
                                this.f6784p = z11;
                                this.f6773d0 = z22;
                                this.f6775e0 = z20;
                                this.w = i27;
                                this.f6789u = i29;
                                this.f6785q = z12;
                                this.f6745D = i26;
                                this.f6755N = i31;
                                this.f6758Q = aVar3;
                                this.f6759R = aVar;
                                this.f6756O = z18;
                                this.f6757P = i20;
                                this.f6754M = i16;
                                this.f6765Y = i22;
                                this.f6768a0 = i23;
                                this.f6770b0 = i24;
                                this.f6786r = z19;
                                this.f6787s = i21;
                            }
                        } else {
                            i34 = 0;
                        }
                        i16 = i33;
                        if (iRemaining >= 10) {
                            try {
                                aVar3.a(byteBufferWrap.get(9) & 255);
                                z24 = aVar2.f6650b;
                                if (b10 >= 4 || iRemaining < 13) {
                                    int i40 = i12;
                                    b11 = b10;
                                    i26 = i40;
                                    z18 = z24;
                                    i21 = i13;
                                    z23 = z16;
                                    i30 = i15;
                                    i20 = i18;
                                    i29 = i19;
                                    z11 = z11;
                                    i22 = i34;
                                    z19 = z14;
                                    z20 = z15;
                                    z12 = z12;
                                    z22 = z13;
                                    i25 = i11;
                                    z21 = z17;
                                    i24 = 0;
                                    i27 = i10;
                                    i28 = i14;
                                    i23 = -1;
                                } else {
                                    try {
                                        int i41 = byteBufferWrap.getShort(10) & 65535;
                                        try {
                                            int i42 = i14;
                                            i23 = i41;
                                            z23 = z16;
                                            z19 = z14;
                                            z22 = z13;
                                            i27 = i10;
                                            i28 = i42;
                                            int i43 = i12;
                                            b11 = b10;
                                            i26 = i43;
                                            z18 = z24;
                                            i21 = i13;
                                            i20 = i18;
                                            i29 = i19;
                                            z11 = z11;
                                            z20 = z15;
                                            i25 = i11;
                                            z21 = z17;
                                            i24 = byteBufferWrap.getShort(12) & 65535;
                                            i30 = i15;
                                            i22 = i34;
                                            z12 = z12;
                                        } catch (Exception e14) {
                                            e = e14;
                                            i17 = i41;
                                            z10 = z24;
                                            i3 = i34;
                                            z12 = z12;
                                            z11 = z11;
                                            F6.b.k(e.toString());
                                            int i310 = i12;
                                            b11 = b10;
                                            i26 = i310;
                                            z18 = z10;
                                            i21 = i13;
                                            i30 = i15;
                                            i20 = i18;
                                            i29 = i19;
                                            i22 = i3;
                                            z20 = z15;
                                            z23 = z16;
                                            z19 = z14;
                                            i25 = i11;
                                            z21 = z17;
                                            i24 = 0;
                                            z22 = z13;
                                            i27 = i10;
                                            i28 = i14;
                                            i23 = i17;
                                        }
                                    } catch (Exception e15) {
                                        e = e15;
                                        z10 = z24;
                                        i3 = i34;
                                        i17 = -1;
                                        F6.b.k(e.toString());
                                        int i311 = i12;
                                        b11 = b10;
                                        i26 = i311;
                                        z18 = z10;
                                        i21 = i13;
                                        i30 = i15;
                                        i20 = i18;
                                        i29 = i19;
                                        i22 = i3;
                                        z20 = z15;
                                        z23 = z16;
                                        z19 = z14;
                                        i25 = i11;
                                        z21 = z17;
                                        i24 = 0;
                                        z22 = z13;
                                        i27 = i10;
                                        i28 = i14;
                                        i23 = i17;
                                        if (z18) {
                                            aVar = aVar4;
                                            i31 = 1;
                                            if (i30 == 1) {
                                                if (i26 > 0) {
                                                    i31 = 3;
                                                }
                                            }
                                            this.f6776f = i25;
                                            this.f6777g = b11;
                                            this.k = z23;
                                            this.f6780l = z21;
                                            this.f6781m = i28;
                                            this.f6783o = i30;
                                            this.f6784p = z11;
                                            this.f6773d0 = z22;
                                            this.f6775e0 = z20;
                                            this.w = i27;
                                            this.f6789u = i29;
                                            this.f6785q = z12;
                                            this.f6745D = i26;
                                            this.f6755N = i31;
                                            this.f6758Q = aVar3;
                                            this.f6759R = aVar;
                                            this.f6756O = z18;
                                            this.f6757P = i20;
                                            this.f6754M = i16;
                                            this.f6765Y = i22;
                                            this.f6768a0 = i23;
                                            this.f6770b0 = i24;
                                            this.f6786r = z19;
                                            this.f6787s = i21;
                                        }
                                        aVar = aVar4;
                                        i31 = 2;
                                        this.f6776f = i25;
                                        this.f6777g = b11;
                                        this.k = z23;
                                        this.f6780l = z21;
                                        this.f6781m = i28;
                                        this.f6783o = i30;
                                        this.f6784p = z11;
                                        this.f6773d0 = z22;
                                        this.f6775e0 = z20;
                                        this.w = i27;
                                        this.f6789u = i29;
                                        this.f6785q = z12;
                                        this.f6745D = i26;
                                        this.f6755N = i31;
                                        this.f6758Q = aVar3;
                                        this.f6759R = aVar;
                                        this.f6756O = z18;
                                        this.f6757P = i20;
                                        this.f6754M = i16;
                                        this.f6765Y = i22;
                                        this.f6768a0 = i23;
                                        this.f6770b0 = i24;
                                        this.f6786r = z19;
                                        this.f6787s = i21;
                                    }
                                }
                            } catch (Exception e16) {
                                e = e16;
                                i3 = i34;
                                z10 = false;
                                i17 = -1;
                                F6.b.k(e.toString());
                                int i312 = i12;
                                b11 = b10;
                                i26 = i312;
                                z18 = z10;
                                i21 = i13;
                                i30 = i15;
                                i20 = i18;
                                i29 = i19;
                                i22 = i3;
                                z20 = z15;
                                z23 = z16;
                                z19 = z14;
                                i25 = i11;
                                z21 = z17;
                                i24 = 0;
                                z22 = z13;
                                i27 = i10;
                                i28 = i14;
                                i23 = i17;
                                if (z18) {
                                    aVar = aVar4;
                                    i31 = 1;
                                    if (i30 == 1) {
                                        if (i26 > 0) {
                                            i31 = 3;
                                        }
                                    }
                                    this.f6776f = i25;
                                    this.f6777g = b11;
                                    this.k = z23;
                                    this.f6780l = z21;
                                    this.f6781m = i28;
                                    this.f6783o = i30;
                                    this.f6784p = z11;
                                    this.f6773d0 = z22;
                                    this.f6775e0 = z20;
                                    this.w = i27;
                                    this.f6789u = i29;
                                    this.f6785q = z12;
                                    this.f6745D = i26;
                                    this.f6755N = i31;
                                    this.f6758Q = aVar3;
                                    this.f6759R = aVar;
                                    this.f6756O = z18;
                                    this.f6757P = i20;
                                    this.f6754M = i16;
                                    this.f6765Y = i22;
                                    this.f6768a0 = i23;
                                    this.f6770b0 = i24;
                                    this.f6786r = z19;
                                    this.f6787s = i21;
                                }
                                aVar = aVar4;
                                i31 = 2;
                                this.f6776f = i25;
                                this.f6777g = b11;
                                this.k = z23;
                                this.f6780l = z21;
                                this.f6781m = i28;
                                this.f6783o = i30;
                                this.f6784p = z11;
                                this.f6773d0 = z22;
                                this.f6775e0 = z20;
                                this.w = i27;
                                this.f6789u = i29;
                                this.f6785q = z12;
                                this.f6745D = i26;
                                this.f6755N = i31;
                                this.f6758Q = aVar3;
                                this.f6759R = aVar;
                                this.f6756O = z18;
                                this.f6757P = i20;
                                this.f6754M = i16;
                                this.f6765Y = i22;
                                this.f6768a0 = i23;
                                this.f6770b0 = i24;
                                this.f6786r = z19;
                                this.f6787s = i21;
                            }
                        } else {
                            z24 = aVar2.f6650b;
                            if (b10 >= 4) {
                                int i44 = i12;
                                b11 = b10;
                                i26 = i44;
                                z18 = z24;
                                i21 = i13;
                                z23 = z16;
                                i30 = i15;
                                i20 = i18;
                                i29 = i19;
                                z11 = z11;
                                i22 = i34;
                                z19 = z14;
                                z20 = z15;
                                z12 = z12;
                                z22 = z13;
                                i25 = i11;
                                z21 = z17;
                                i24 = 0;
                                i27 = i10;
                                i28 = i14;
                                i23 = -1;
                            } else {
                                int i45 = i12;
                                b11 = b10;
                                i26 = i45;
                                z18 = z24;
                                i21 = i13;
                                z23 = z16;
                                i30 = i15;
                                i20 = i18;
                                i29 = i19;
                                z11 = z11;
                                i22 = i34;
                                z19 = z14;
                                z20 = z15;
                                z12 = z12;
                                z22 = z13;
                                i25 = i11;
                                z21 = z17;
                                i24 = 0;
                                i27 = i10;
                                i28 = i14;
                                i23 = -1;
                            }
                        }
                    } catch (Exception e17) {
                        e = e17;
                        z12 = z12;
                        z11 = z11;
                        z10 = false;
                        i3 = 0;
                        i16 = 0;
                        i17 = -1;
                        i18 = 0;
                        F6.b.k(e.toString());
                        int i313 = i12;
                        b11 = b10;
                        i26 = i313;
                        z18 = z10;
                        i21 = i13;
                        i30 = i15;
                        i20 = i18;
                        i29 = i19;
                        i22 = i3;
                        z20 = z15;
                        z23 = z16;
                        z19 = z14;
                        i25 = i11;
                        z21 = z17;
                        i24 = 0;
                        z22 = z13;
                        i27 = i10;
                        i28 = i14;
                        i23 = i17;
                        if (z18) {
                            aVar = aVar4;
                            i31 = 1;
                            if (i30 == 1) {
                                if (i26 > 0) {
                                    i31 = 3;
                                }
                            }
                            this.f6776f = i25;
                            this.f6777g = b11;
                            this.k = z23;
                            this.f6780l = z21;
                            this.f6781m = i28;
                            this.f6783o = i30;
                            this.f6784p = z11;
                            this.f6773d0 = z22;
                            this.f6775e0 = z20;
                            this.w = i27;
                            this.f6789u = i29;
                            this.f6785q = z12;
                            this.f6745D = i26;
                            this.f6755N = i31;
                            this.f6758Q = aVar3;
                            this.f6759R = aVar;
                            this.f6756O = z18;
                            this.f6757P = i20;
                            this.f6754M = i16;
                            this.f6765Y = i22;
                            this.f6768a0 = i23;
                            this.f6770b0 = i24;
                            this.f6786r = z19;
                            this.f6787s = i21;
                        }
                        aVar = aVar4;
                        i31 = 2;
                        this.f6776f = i25;
                        this.f6777g = b11;
                        this.k = z23;
                        this.f6780l = z21;
                        this.f6781m = i28;
                        this.f6783o = i30;
                        this.f6784p = z11;
                        this.f6773d0 = z22;
                        this.f6775e0 = z20;
                        this.w = i27;
                        this.f6789u = i29;
                        this.f6785q = z12;
                        this.f6745D = i26;
                        this.f6755N = i31;
                        this.f6758Q = aVar3;
                        this.f6759R = aVar;
                        this.f6756O = z18;
                        this.f6757P = i20;
                        this.f6754M = i16;
                        this.f6765Y = i22;
                        this.f6768a0 = i23;
                        this.f6770b0 = i24;
                        this.f6786r = z19;
                        this.f6787s = i21;
                    }
                    if (z18) {
                        aVar = aVar4;
                        i31 = 1;
                        if (i30 == 1) {
                            if (i26 > 0) {
                                i31 = 3;
                            }
                        }
                        this.f6776f = i25;
                        this.f6777g = b11;
                        this.k = z23;
                        this.f6780l = z21;
                        this.f6781m = i28;
                        this.f6783o = i30;
                        this.f6784p = z11;
                        this.f6773d0 = z22;
                        this.f6775e0 = z20;
                        this.w = i27;
                        this.f6789u = i29;
                        this.f6785q = z12;
                        this.f6745D = i26;
                        this.f6755N = i31;
                        this.f6758Q = aVar3;
                        this.f6759R = aVar;
                        this.f6756O = z18;
                        this.f6757P = i20;
                        this.f6754M = i16;
                        this.f6765Y = i22;
                        this.f6768a0 = i23;
                        this.f6770b0 = i24;
                        this.f6786r = z19;
                        this.f6787s = i21;
                    }
                    aVar = aVar4;
                    i31 = 2;
                    this.f6776f = i25;
                    this.f6777g = b11;
                    this.k = z23;
                    this.f6780l = z21;
                    this.f6781m = i28;
                    this.f6783o = i30;
                    this.f6784p = z11;
                    this.f6773d0 = z22;
                    this.f6775e0 = z20;
                    this.w = i27;
                    this.f6789u = i29;
                    this.f6785q = z12;
                    this.f6745D = i26;
                    this.f6755N = i31;
                    this.f6758Q = aVar3;
                    this.f6759R = aVar;
                    this.f6756O = z18;
                    this.f6757P = i20;
                    this.f6754M = i16;
                    this.f6765Y = i22;
                    this.f6768a0 = i23;
                    this.f6770b0 = i24;
                    this.f6786r = z19;
                    this.f6787s = i21;
                }
                z12 = z12;
                i33 = 0;
                i18 = 0;
                if (iRemaining >= 9) {
                    i34 = byteBufferWrap.getShort(7) & 65535;
                } else {
                    i34 = 0;
                }
                i16 = i33;
                if (iRemaining >= 10) {
                    aVar3.a(byteBufferWrap.get(9) & 255);
                    z24 = aVar2.f6650b;
                    if (b10 >= 4) {
                        int i46 = i12;
                        b11 = b10;
                        i26 = i46;
                        z18 = z24;
                        i21 = i13;
                        z23 = z16;
                        i30 = i15;
                        i20 = i18;
                        i29 = i19;
                        z11 = z11;
                        i22 = i34;
                        z19 = z14;
                        z20 = z15;
                        z12 = z12;
                        z22 = z13;
                        i25 = i11;
                        z21 = z17;
                        i24 = 0;
                        i27 = i10;
                        i28 = i14;
                        i23 = -1;
                    } else {
                        int i47 = i12;
                        b11 = b10;
                        i26 = i47;
                        z18 = z24;
                        i21 = i13;
                        z23 = z16;
                        i30 = i15;
                        i20 = i18;
                        i29 = i19;
                        z11 = z11;
                        i22 = i34;
                        z19 = z14;
                        z20 = z15;
                        z12 = z12;
                        z22 = z13;
                        i25 = i11;
                        z21 = z17;
                        i24 = 0;
                        i27 = i10;
                        i28 = i14;
                        i23 = -1;
                    }
                } else {
                    z24 = aVar2.f6650b;
                    if (b10 >= 4) {
                        int i48 = i12;
                        b11 = b10;
                        i26 = i48;
                        z18 = z24;
                        i21 = i13;
                        z23 = z16;
                        i30 = i15;
                        i20 = i18;
                        i29 = i19;
                        z11 = z11;
                        i22 = i34;
                        z19 = z14;
                        z20 = z15;
                        z12 = z12;
                        z22 = z13;
                        i25 = i11;
                        z21 = z17;
                        i24 = 0;
                        i27 = i10;
                        i28 = i14;
                        i23 = -1;
                    } else {
                        int i49 = i12;
                        b11 = b10;
                        i26 = i49;
                        z18 = z24;
                        i21 = i13;
                        z23 = z16;
                        i30 = i15;
                        i20 = i18;
                        i29 = i19;
                        z11 = z11;
                        i22 = i34;
                        z19 = z14;
                        z20 = z15;
                        z12 = z12;
                        z22 = z13;
                        i25 = i11;
                        z21 = z17;
                        i24 = 0;
                        i27 = i10;
                        i28 = i14;
                        i23 = -1;
                    }
                }
            } catch (Exception e18) {
                e = e18;
                z10 = false;
                i3 = 0;
                z11 = true;
                z12 = false;
                i10 = 0;
                z13 = false;
                z14 = false;
                b10 = 0;
                z15 = false;
                i12 = 0;
                i13 = 0;
                z16 = false;
                z17 = false;
                i14 = 1;
                i15 = 0;
                i16 = 0;
                i17 = -1;
                i18 = 0;
                i19 = 0;
                F6.b.k(e.toString());
                int i314 = i12;
                b11 = b10;
                i26 = i314;
                z18 = z10;
                i21 = i13;
                i30 = i15;
                i20 = i18;
                i29 = i19;
                i22 = i3;
                z20 = z15;
                z23 = z16;
                z19 = z14;
                i25 = i11;
                z21 = z17;
                i24 = 0;
                z22 = z13;
                i27 = i10;
                i28 = i14;
                i23 = i17;
                if (z18) {
                    aVar = aVar4;
                    i31 = 1;
                    if (i30 == 1) {
                        if (i26 > 0) {
                            i31 = 3;
                        }
                    }
                    this.f6776f = i25;
                    this.f6777g = b11;
                    this.k = z23;
                    this.f6780l = z21;
                    this.f6781m = i28;
                    this.f6783o = i30;
                    this.f6784p = z11;
                    this.f6773d0 = z22;
                    this.f6775e0 = z20;
                    this.w = i27;
                    this.f6789u = i29;
                    this.f6785q = z12;
                    this.f6745D = i26;
                    this.f6755N = i31;
                    this.f6758Q = aVar3;
                    this.f6759R = aVar;
                    this.f6756O = z18;
                    this.f6757P = i20;
                    this.f6754M = i16;
                    this.f6765Y = i22;
                    this.f6768a0 = i23;
                    this.f6770b0 = i24;
                    this.f6786r = z19;
                    this.f6787s = i21;
                }
                aVar = aVar4;
                i31 = 2;
                this.f6776f = i25;
                this.f6777g = b11;
                this.k = z23;
                this.f6780l = z21;
                this.f6781m = i28;
                this.f6783o = i30;
                this.f6784p = z11;
                this.f6773d0 = z22;
                this.f6775e0 = z20;
                this.w = i27;
                this.f6789u = i29;
                this.f6785q = z12;
                this.f6745D = i26;
                this.f6755N = i31;
                this.f6758Q = aVar3;
                this.f6759R = aVar;
                this.f6756O = z18;
                this.f6757P = i20;
                this.f6754M = i16;
                this.f6765Y = i22;
                this.f6768a0 = i23;
                this.f6770b0 = i24;
                this.f6786r = z19;
                this.f6787s = i21;
            }
        } catch (Exception e19) {
            e = e19;
            z10 = false;
            i3 = 0;
            z11 = true;
            z12 = false;
            i10 = 0;
            z13 = false;
            z14 = false;
            i11 = 3;
        }
        if (z18) {
            aVar = aVar4;
            i31 = 1;
            if (i30 == 1) {
                if (i26 > 0) {
                    i31 = 3;
                }
            }
            this.f6776f = i25;
            this.f6777g = b11;
            this.k = z23;
            this.f6780l = z21;
            this.f6781m = i28;
            this.f6783o = i30;
            this.f6784p = z11;
            this.f6773d0 = z22;
            this.f6775e0 = z20;
            this.w = i27;
            this.f6789u = i29;
            this.f6785q = z12;
            this.f6745D = i26;
            this.f6755N = i31;
            this.f6758Q = aVar3;
            this.f6759R = aVar;
            this.f6756O = z18;
            this.f6757P = i20;
            this.f6754M = i16;
            this.f6765Y = i22;
            this.f6768a0 = i23;
            this.f6770b0 = i24;
            this.f6786r = z19;
            this.f6787s = i21;
        }
        aVar = aVar4;
        i31 = 2;
        this.f6776f = i25;
        this.f6777g = b11;
        this.k = z23;
        this.f6780l = z21;
        this.f6781m = i28;
        this.f6783o = i30;
        this.f6784p = z11;
        this.f6773d0 = z22;
        this.f6775e0 = z20;
        this.w = i27;
        this.f6789u = i29;
        this.f6785q = z12;
        this.f6745D = i26;
        this.f6755N = i31;
        this.f6758Q = aVar3;
        this.f6759R = aVar;
        this.f6756O = z18;
        this.f6757P = i20;
        this.f6754M = i16;
        this.f6765Y = i22;
        this.f6768a0 = i23;
        this.f6770b0 = i24;
        this.f6786r = z19;
        this.f6787s = i21;
    }

    /* JADX WARN: Code duplicated, block: B:52:0x00d2 A[Catch: Exception -> 0x00cb, TryCatch #1 {Exception -> 0x00cb, blocks: (B:47:0x00c1, B:52:0x00d2, B:53:0x00db), top: B:87:0x00c1 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x00f4 A[PHI: r6 r9 r10 r11 r12 r13 r14 r15 r16 r17 r18 r21
  0x00f4: PHI (r6v7 boolean) = (r6v5 boolean), (r6v12 boolean) binds: [B:75:0x0121, B:55:0x00df] A[DONT_GENERATE, DONT_INLINE]
  0x00f4: PHI (r9v7 int) = (r9v5 int), (r9v14 int) binds: [B:75:0x0121, B:55:0x00df] A[DONT_GENERATE, DONT_INLINE]
  0x00f4: PHI (r10v6 boolean) = (r10v4 boolean), (r10v11 boolean) binds: [B:75:0x0121, B:55:0x00df] A[DONT_GENERATE, DONT_INLINE]
  0x00f4: PHI (r11v9 boolean) = (r11v5 boolean), (r11v15 boolean) binds: [B:75:0x0121, B:55:0x00df] A[DONT_GENERATE, DONT_INLINE]
  0x00f4: PHI (r12v6 int) = (r12v4 int), (r12v8 int) binds: [B:75:0x0121, B:55:0x00df] A[DONT_GENERATE, DONT_INLINE]
  0x00f4: PHI (r13v5 byte) = (r13v3 byte), (r13v8 byte) binds: [B:75:0x0121, B:55:0x00df] A[DONT_GENERATE, DONT_INLINE]
  0x00f4: PHI (r14v4 int) = (r14v2 int), (r14v15 int) binds: [B:75:0x0121, B:55:0x00df] A[DONT_GENERATE, DONT_INLINE]
  0x00f4: PHI (r15v4 boolean) = (r15v2 boolean), (r15v7 boolean) binds: [B:75:0x0121, B:55:0x00df] A[DONT_GENERATE, DONT_INLINE]
  0x00f4: PHI (r16v4 boolean) = (r16v2 boolean), (r16v8 boolean) binds: [B:75:0x0121, B:55:0x00df] A[DONT_GENERATE, DONT_INLINE]
  0x00f4: PHI (r17v3 int) = (r17v2 int), (r17v5 int) binds: [B:75:0x0121, B:55:0x00df] A[DONT_GENERATE, DONT_INLINE]
  0x00f4: PHI (r18v3 int) = (r18v2 int), (r18v5 int) binds: [B:75:0x0121, B:55:0x00df] A[DONT_GENERATE, DONT_INLINE]
  0x00f4: PHI (r21v3 int) = (r21v1 int), (r21v7 int) binds: [B:75:0x0121, B:55:0x00df] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:78:0x012d  */
    /* JADX WARN: Code duplicated, block: B:79:0x012f  */
    /* JADX WARN: Code duplicated, block: B:81:0x0132 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:82:0x0134  */
    /* JADX WARN: Code duplicated, block: B:95:0x00e1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final void t(byte[] bArr) {
        boolean z10;
        int i3;
        boolean z11;
        boolean z12;
        int i10;
        byte b10;
        int i11;
        boolean z13;
        boolean z14;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        boolean z15;
        int i17;
        int i18;
        a aVar = new a(0);
        a aVar2 = new a(0);
        a aVar3 = new a(0);
        if (bArr == null) {
            return;
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
        int iRemaining = byteBufferWrap.remaining();
        if (iRemaining <= 0) {
            F6.b.k(String.format("len(%d) <= offset(%d)", Integer.valueOf(iRemaining), 0));
            return;
        }
        if (iRemaining < 7) {
            F6.b.k(String.format("len(%d) <= PAYLOAD_LENGTH(%d)", Integer.valueOf(iRemaining), 7));
            return;
        }
        try {
            i10 = byteBufferWrap.get(0) & 255;
            try {
                b10 = (byte) (byteBufferWrap.get(1) & 15);
                try {
                    byte b11 = byteBufferWrap.get(2);
                    z13 = (b11 & 1) != 0;
                    z14 = ((b11 & 2) >> 1) != 0;
                    i12 = (b11 & 4) >> 2;
                    i13 = (b11 & 8) >> 3;
                    z11 = ((b11 & 16) >> 4) == 1;
                    z10 = (b11 & 32) == 32;
                    try {
                        i3 = byteBufferWrap.getShort(4) & 65535;
                        try {
                            int i19 = byteBufferWrap.get(6) & 255;
                            aVar.a(i19);
                            if (i19 == 0) {
                                i11 = 0;
                                i14 = 3;
                            } else if (i19 == 1) {
                                i14 = 1;
                                i11 = 2;
                            } else if (i19 == 2) {
                                i11 = 1;
                                i14 = 2;
                            } else {
                                i11 = 0;
                                i14 = 0;
                            }
                            if (iRemaining >= 8) {
                                try {
                                    aVar2.a(byteBufferWrap.get(7) & 255);
                                    if (iRemaining >= 9) {
                                        aVar3.a(byteBufferWrap.get(8) & 255);
                                    }
                                    z12 = aVar.f6650b;
                                    if (iRemaining >= 11) {
                                        try {
                                            i17 = byteBufferWrap.getShort(9) & 65535;
                                            z15 = z14;
                                            i16 = i12;
                                            i15 = i13;
                                        } catch (Exception e10) {
                                            e = e10;
                                            F6.b.k(e.toString());
                                            z15 = z14;
                                            i16 = i12;
                                            i15 = i13;
                                            i17 = -1;
                                        }
                                    } else {
                                        z15 = z14;
                                        i16 = i12;
                                        i15 = i13;
                                        i17 = -1;
                                    }
                                } catch (Exception e11) {
                                    e = e11;
                                    z12 = false;
                                    F6.b.k(e.toString());
                                    z15 = z14;
                                    i16 = i12;
                                    i15 = i13;
                                    i17 = -1;
                                    boolean z16 = z12;
                                    int i20 = i14;
                                    if (aVar.f6650b) {
                                        i18 = 2;
                                    } else {
                                        i18 = 1;
                                        if (i15 == 1) {
                                            if (i3 > 0) {
                                                i18 = 3;
                                            } else {
                                                i18 = 2;
                                            }
                                        }
                                    }
                                    this.f6776f = i10;
                                    this.f6777g = b10;
                                    this.k = z13;
                                    this.f6780l = z15;
                                    this.f6781m = i16;
                                    this.f6783o = i15;
                                    this.f6784p = z11;
                                    this.f6786r = z10;
                                    this.f6787s = 0;
                                    this.f6745D = i3;
                                    this.f6768a0 = i17;
                                    this.f6770b0 = 0;
                                    this.f6755N = i18;
                                    this.f6757P = i11;
                                    this.f6754M = i20;
                                    this.f6758Q = aVar2;
                                    this.f6759R = aVar3;
                                    this.f6756O = z16;
                                }
                            } else {
                                if (iRemaining >= 9) {
                                    aVar3.a(byteBufferWrap.get(8) & 255);
                                }
                                z12 = aVar.f6650b;
                                if (iRemaining >= 11) {
                                    i17 = byteBufferWrap.getShort(9) & 65535;
                                    z15 = z14;
                                    i16 = i12;
                                    i15 = i13;
                                } else {
                                    z15 = z14;
                                    i16 = i12;
                                    i15 = i13;
                                    i17 = -1;
                                }
                            }
                        } catch (Exception e12) {
                            e = e12;
                            z12 = false;
                            i11 = 0;
                            i14 = 0;
                            F6.b.k(e.toString());
                            z15 = z14;
                            i16 = i12;
                            i15 = i13;
                            i17 = -1;
                            boolean z17 = z12;
                            int i21 = i14;
                            if (aVar.f6650b) {
                                i18 = 2;
                            } else {
                                i18 = 1;
                                if (i15 == 1) {
                                    if (i3 > 0) {
                                        i18 = 3;
                                    } else {
                                        i18 = 2;
                                    }
                                }
                            }
                            this.f6776f = i10;
                            this.f6777g = b10;
                            this.k = z13;
                            this.f6780l = z15;
                            this.f6781m = i16;
                            this.f6783o = i15;
                            this.f6784p = z11;
                            this.f6786r = z10;
                            this.f6787s = 0;
                            this.f6745D = i3;
                            this.f6768a0 = i17;
                            this.f6770b0 = 0;
                            this.f6755N = i18;
                            this.f6757P = i11;
                            this.f6754M = i21;
                            this.f6758Q = aVar2;
                            this.f6759R = aVar3;
                            this.f6756O = z17;
                        }
                    } catch (Exception e13) {
                        e = e13;
                        i3 = 0;
                    }
                } catch (Exception e14) {
                    e = e14;
                    z10 = false;
                    i3 = 0;
                    z11 = true;
                    z12 = false;
                    i11 = 0;
                    z13 = false;
                    z14 = false;
                    i12 = 1;
                    i13 = 0;
                    i14 = 0;
                    F6.b.k(e.toString());
                    z15 = z14;
                    i16 = i12;
                    i15 = i13;
                    i17 = -1;
                    boolean z18 = z12;
                    int i22 = i14;
                    if (aVar.f6650b) {
                        i18 = 2;
                    } else {
                        i18 = 1;
                        if (i15 == 1) {
                            if (i3 > 0) {
                                i18 = 3;
                            } else {
                                i18 = 2;
                            }
                        }
                    }
                    this.f6776f = i10;
                    this.f6777g = b10;
                    this.k = z13;
                    this.f6780l = z15;
                    this.f6781m = i16;
                    this.f6783o = i15;
                    this.f6784p = z11;
                    this.f6786r = z10;
                    this.f6787s = 0;
                    this.f6745D = i3;
                    this.f6768a0 = i17;
                    this.f6770b0 = 0;
                    this.f6755N = i18;
                    this.f6757P = i11;
                    this.f6754M = i22;
                    this.f6758Q = aVar2;
                    this.f6759R = aVar3;
                    this.f6756O = z18;
                }
            } catch (Exception e15) {
                e = e15;
                z10 = false;
                i3 = 0;
                z11 = true;
                z12 = false;
                b10 = 0;
                i11 = 0;
                z13 = false;
                z14 = false;
                i12 = 1;
                i13 = 0;
                i14 = 0;
                F6.b.k(e.toString());
                z15 = z14;
                i16 = i12;
                i15 = i13;
                i17 = -1;
                boolean z19 = z12;
                int i23 = i14;
                if (aVar.f6650b) {
                    i18 = 2;
                } else {
                    i18 = 1;
                    if (i15 == 1) {
                        if (i3 > 0) {
                            i18 = 3;
                        } else {
                            i18 = 2;
                        }
                    }
                }
                this.f6776f = i10;
                this.f6777g = b10;
                this.k = z13;
                this.f6780l = z15;
                this.f6781m = i16;
                this.f6783o = i15;
                this.f6784p = z11;
                this.f6786r = z10;
                this.f6787s = 0;
                this.f6745D = i3;
                this.f6768a0 = i17;
                this.f6770b0 = 0;
                this.f6755N = i18;
                this.f6757P = i11;
                this.f6754M = i23;
                this.f6758Q = aVar2;
                this.f6759R = aVar3;
                this.f6756O = z19;
            }
        } catch (Exception e16) {
            e = e16;
            z10 = false;
            i3 = 0;
            z11 = true;
            z12 = false;
            i10 = 3;
        }
        boolean z110 = z12;
        int i24 = i14;
        if (aVar.f6650b) {
            i18 = 2;
        } else {
            i18 = 1;
            if (i15 == 1) {
                if (i3 > 0) {
                    i18 = 3;
                } else {
                    i18 = 2;
                }
            }
        }
        this.f6776f = i10;
        this.f6777g = b10;
        this.k = z13;
        this.f6780l = z15;
        this.f6781m = i16;
        this.f6783o = i15;
        this.f6784p = z11;
        this.f6786r = z10;
        this.f6787s = 0;
        this.f6745D = i3;
        this.f6768a0 = i17;
        this.f6770b0 = 0;
        this.f6755N = i18;
        this.f6757P = i11;
        this.f6754M = i24;
        this.f6758Q = aVar2;
        this.f6759R = aVar3;
        this.f6756O = z110;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("DeviceInfo{");
        sb2.append("\nIPV=".concat(String.format("I%02XP%04XV%02XCID%02XPID%02X", Integer.valueOf(this.f6776f), Integer.valueOf(this.f6769b), Integer.valueOf(this.f6777g), (byte) 0, (byte) 0)));
        a aVar = this.c;
        if (aVar != null) {
            androidx.media3.common.d.A(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE, aVar.toString(), sb2);
        }
        if (this.f6772d) {
            sb2.append("\n\tBAS:");
            sb2.append(String.format(Locale.US, "\npriBat=0x%02X(%d), secBat=0x%02X(%d)", Integer.valueOf(this.f6774e), Integer.valueOf(this.f6774e), 0, 0));
        }
        if (this.f6776f > 3) {
            sb2.append("\ndeviceMac: ".concat(p058e3.a.k(this.f6746E, false)));
        }
        sb2.append("\tbufferCheck=" + this.k + ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
        if (this.k) {
            sb2.append(String.format(Locale.US, "\t\tmaxBufferCheckSize=0x%04X(%d)\n", Integer.valueOf(this.f6744C), Integer.valueOf(this.f6744C)));
        }
        sb2.append("\taesEncryptEnabled=" + this.f6780l);
        if (this.f6780l) {
            sb2.append(String.format("\t,mode=0x%02X", Integer.valueOf(this.f6781m)));
        }
        boolean z10 = this.f6782n;
        boolean z11 = this.f6775e0;
        boolean z12 = this.f6771c0;
        StringBuilder sbQ = androidx.media3.common.d.q("\n\tcopyImage=", ", longImageVersion=", ", handShake=", z10, z11);
        sbQ.append(z12);
        sbQ.append(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
        sb2.append(sbQ.toString());
        sb2.append(String.format("\tupdateImageFlag=0x%02X\n", Integer.valueOf(this.f6783o)));
        sb2.append(String.format("\trwsEnabled=%b, rwsMode=0x%02X, budRole: 0x%02X\n", Boolean.valueOf(this.f6785q), Integer.valueOf(this.w), Integer.valueOf(this.f6789u)));
        if (this.f6785q) {
            sb2.append(String.format("\t\trwsUpdateFlag:0x%02X, rwsBdAddr: %s\n", Integer.valueOf(this.f6790v), p058e3.a.k(this.f6743B, true)));
        }
        sb2.append(String.format("UpdateMechanism=0x%02X\n", Integer.valueOf(this.f6755N)));
        if (this.f6755N == 3) {
            sb2.append(String.format(Locale.US, "\notaTempBufferSize=0x%04X(%d)\n", Integer.valueOf(this.f6745D), Integer.valueOf(this.f6745D)));
        }
        int i3 = this.f6769b;
        if (i3 == 0) {
            int i10 = this.f6777g;
            if (i10 == 0) {
                Locale locale = Locale.US;
                sb2.append(String.format(locale, "\tpatchVersion=0x%04X\n", Integer.valueOf(this.f6747F)));
                sb2.append(String.format(locale, "\tpatchFreeBank=0x%02X\n", Integer.valueOf(this.j)));
                sb2.append(String.format(locale, "\tappVersion=0x%04X\n", Integer.valueOf(this.f6748G)));
                sb2.append(String.format("\tappFreeBank=0x%02X\n", Integer.valueOf(this.f6779i)));
                sb2.append("\tpatchExtensionVersion=" + this.f6749H + ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
                if (this.f6776f > 3) {
                    sb2.append("\tappData0=" + this.f6750I + ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
                    sb2.append("\tappData1=" + this.f6751J + ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
                    sb2.append("\tappData2=" + this.f6752K + ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
                    sb2.append("\tappData3=" + this.f6753L + ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
                }
            } else if (i10 == 1) {
                Locale locale2 = Locale.US;
                sb2.append(String.format(locale2, "\tsecureVersion=0x%04X(%d)\n", Integer.valueOf(this.f6778h), Integer.valueOf(this.f6778h)));
                sb2.append(String.format(locale2, "\timageVersionIndicator=0x%08X\n", Integer.valueOf(this.f6754M)));
                sb2.append(String.format(locale2, "\tupdateBankIndicator=0x%02X\n", Integer.valueOf(this.f6757P)));
            } else if (i10 == 2) {
                Locale locale3 = Locale.US;
                sb2.append(String.format(locale3, "\tnoTempImageId=0x%04X\n", Integer.valueOf(this.f6766Z)));
                sb2.append(String.format(locale3, "\tpatchVersion=0x%04X\n", Integer.valueOf(this.f6747F)));
            }
        } else if (i3 == 17) {
            Locale locale4 = Locale.US;
            sb2.append(String.format(locale4, "\tsecureVersion=0x%04X(%d)\n", Integer.valueOf(this.f6778h), Integer.valueOf(this.f6778h)));
            sb2.append(String.format(locale4, "\timageVersionIndicator=0x%08X\n", Integer.valueOf(this.f6754M)));
            sb2.append(String.format(locale4, "\tupdateBankIndicator=0x%02X(%d)\n", Integer.valueOf(this.f6757P), Integer.valueOf(this.f6757P)));
            if (this.f6777g >= 6) {
                sb2.append(String.format(locale4, "\tmtu=0x%04X\n", Integer.valueOf(this.f6765Y)));
            }
        } else if (i3 == 16) {
            Locale locale5 = Locale.US;
            sb2.append(String.format(locale5, "\tsecureVersion=0x%04X(%d)\n", Integer.valueOf(this.f6778h), Integer.valueOf(this.f6778h)));
            sb2.append(String.format(locale5, "\timageVersionIndicator=0x%08X\n", Integer.valueOf(this.f6754M)));
            sb2.append(String.format(locale5, "\tupdateBankIndicator=0x%02X(%d)\n", Integer.valueOf(this.f6757P), Integer.valueOf(this.f6757P)));
            if (this.f6777g > 4) {
                sb2.append(String.format(locale5, "\tmtu=0x%04X\n", Integer.valueOf(this.f6765Y)));
            }
        } else if (i3 == 20 || i3 == 22) {
            Locale locale6 = Locale.US;
            sb2.append(String.format(locale6, "\tsecureVersion=0x%04X(%d)\n", Integer.valueOf(this.f6778h), Integer.valueOf(this.f6778h)));
            sb2.append(String.format(locale6, "\timageVersionIndicator=0x%08X, updateBankIndicator=0x%02X(%d)\n", Integer.valueOf(this.f6754M), Integer.valueOf(this.f6757P), Integer.valueOf(this.f6757P)));
            sb2.append(String.format(locale6, "\tmtu=0x%04X\n", Integer.valueOf(this.f6765Y)));
        } else if (i3 == 21) {
            Locale locale7 = Locale.US;
            sb2.append(String.format(locale7, "\tsecureVersion=0x%04X(%d)\n", Integer.valueOf(this.f6778h), Integer.valueOf(this.f6778h)));
            sb2.append(String.format(locale7, "\timageVersionIndicator=0x%08X\n", Integer.valueOf(this.f6754M)));
            sb2.append(String.format(locale7, "\tupdateBankIndicator=0x%02X(%d)\n", Integer.valueOf(this.f6757P), Integer.valueOf(this.f6757P)));
            sb2.append(String.format(locale7, "\tmtu=0x%04X\n", Integer.valueOf(this.f6765Y)));
        } else {
            Locale locale8 = Locale.US;
            sb2.append(String.format(locale8, "\tsecureVersion=0x%04X(%d)\n", Integer.valueOf(this.f6778h), Integer.valueOf(this.f6778h)));
            sb2.append(String.format(locale8, "\timageVersionIndicator=0x%08X\n", Integer.valueOf(this.f6754M)));
            sb2.append(String.format(locale8, "\tupdateBankIndicator=0x%02X(%d)\n", Integer.valueOf(this.f6757P), Integer.valueOf(this.f6757P)));
        }
        sb2.append("\tcompress=" + this.f6786r + ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
        if (this.f6786r) {
            sb2.append(String.format(Locale.US, "\t\tcompressedImageHeaderOffset=0x%04X(%d)\n", Integer.valueOf(this.f6770b0), Integer.valueOf(this.f6770b0)));
        }
        sb2.append(String.format(Locale.US, "\timageHeaderOffset=0x%04X(%d)\n", Integer.valueOf(this.f6768a0), Integer.valueOf(this.f6768a0)));
        sb2.append("bankEnabled=" + this.f6756O + ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
        a aVar2 = this.f6758Q;
        if (aVar2 != null) {
            sb2.append(String.format("bootBankInfo=%b\n", aVar2.toString()));
        }
        sb2.append("reportImageNumberFeature=" + this.f6788t + ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
        sb2.append("}");
        return sb2.toString();
    }

    /* JADX WARN: Code duplicated, block: B:102:0x016e  */
    /* JADX WARN: Code duplicated, block: B:103:0x0192  */
    /* JADX WARN: Code duplicated, block: B:115:0x020d  */
    /* JADX WARN: Code duplicated, block: B:116:0x020f  */
    /* JADX WARN: Code duplicated, block: B:118:0x0212 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:119:0x0214  */
    /* JADX WARN: Code duplicated, block: B:120:0x0216  */
    /* JADX WARN: Code duplicated, block: B:77:0x0121  */
    /* JADX WARN: Code duplicated, block: B:84:0x0132  */
    /* JADX WARN: Code duplicated, block: B:87:0x0138  */
    /* JADX WARN: Code duplicated, block: B:91:0x014a  */
    /* JADX WARN: Code duplicated, block: B:93:0x014e A[Catch: Exception -> 0x0144, TRY_LEAVE, TryCatch #7 {Exception -> 0x0144, blocks: (B:88:0x013a, B:93:0x014e), top: B:137:0x013a }] */
    /* JADX WARN: Code duplicated, block: B:99:0x0168  */
    public final void u(byte[] bArr) {
        int i3;
        boolean z10;
        int i10;
        int i11;
        int i12;
        int i13;
        boolean z11;
        int i14;
        byte b10;
        int i15;
        int i16;
        boolean z12;
        boolean z13;
        int i17;
        int i18;
        int i19;
        int i20;
        boolean z14;
        boolean z15;
        int i21;
        boolean z16;
        boolean z17;
        int i22;
        int i23;
        int i24;
        boolean z18;
        int i25;
        int i26;
        byte b11;
        int i27;
        boolean z19;
        int i28;
        int i29;
        int i30;
        boolean z20;
        int i31;
        boolean z21;
        boolean z22;
        int i32;
        boolean z23;
        int i33;
        int i34;
        a aVar = new a(0);
        a aVar2 = new a(0);
        a aVar3 = new a(0);
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
        int iRemaining = byteBufferWrap.remaining();
        if (iRemaining <= 0) {
            return;
        }
        try {
            i14 = byteBufferWrap.get(0) & 255;
            try {
                b10 = (byte) (byteBufferWrap.get(1) & 15);
                if (iRemaining >= 3) {
                    try {
                        byte b12 = byteBufferWrap.get(2);
                        z12 = (b12 & 1) != 0;
                        z13 = ((b12 & 2) >> 1) != 0;
                        i17 = (b12 & 4) >> 2;
                        i18 = (b12 & 8) >> 3;
                        z10 = ((b12 & 16) >> 4) == 1;
                        z23 = ((b12 & 32) >> 5) == 1;
                        z15 = (b12 & 64) == 64;
                        i16 = 1;
                    } catch (Exception e10) {
                        e = e10;
                        i3 = 0;
                        z10 = true;
                        i10 = 0;
                        i11 = 0;
                        i12 = 0;
                        i13 = -1;
                        z11 = false;
                        i15 = 0;
                        i16 = 0;
                        z12 = false;
                        z13 = false;
                        i17 = 1;
                        i18 = 0;
                        i19 = 0;
                        i20 = 0;
                        z14 = false;
                        z15 = false;
                        F6.b.k(e.toString());
                        int i35 = i19;
                        i23 = i13;
                        i29 = i35;
                        i21 = i20;
                        z22 = z14;
                        z17 = z15;
                        z16 = z10;
                        i22 = i16;
                        i31 = i17;
                        z18 = z11;
                        b11 = b10;
                        z19 = z12;
                        i28 = i18;
                        i24 = i3;
                        i26 = i15;
                        z21 = z13;
                        i25 = i12;
                        i27 = i14;
                        i30 = i11;
                        z20 = false;
                        int i36 = i31;
                        F6.b.i("nandFlashSupported=" + z22);
                        if (!z20) {
                            i32 = 2;
                        } else if (i28 == 1) {
                            i32 = 1;
                        } else if (i26 > 0) {
                            i32 = 3;
                        } else {
                            i32 = 2;
                        }
                        this.f6776f = i27;
                        this.f6777g = b11;
                        this.f6745D = i26;
                        this.f6758Q = aVar2;
                        this.f6759R = aVar3;
                        this.f6756O = z20;
                        this.f6757P = i29;
                        this.f6765Y = i30;
                        this.f6754M = i10;
                        this.k = z19;
                        this.f6780l = z21;
                        this.f6781m = i36;
                        this.f6783o = i28;
                        this.f6784p = z16;
                        this.f6773d0 = z22;
                        this.f6786r = z17;
                        this.f6787s = i22;
                        this.f6768a0 = i23;
                        this.f6770b0 = i24;
                        this.f6785q = z18;
                        this.f6789u = i21;
                        this.w = i25;
                        this.x = false;
                        this.f6791y = true;
                        this.f6755N = i32;
                    }
                } else {
                    z23 = false;
                    z15 = false;
                    z10 = true;
                    i16 = 0;
                    z12 = false;
                    z13 = false;
                    i17 = 1;
                    i18 = 0;
                }
                if (iRemaining >= 4) {
                    try {
                        byte b13 = byteBufferWrap.get(3);
                        i12 = b13 & 3;
                        i20 = (b13 & 12) >> 2;
                        z11 = i12 == 2;
                    } catch (Exception e11) {
                        e = e11;
                        z14 = z23;
                        z15 = z15;
                        z10 = z10;
                        i3 = 0;
                        i10 = 0;
                        i11 = 0;
                        i12 = 0;
                        i13 = -1;
                        z11 = false;
                        i15 = 0;
                        i19 = 0;
                        i20 = 0;
                        F6.b.k(e.toString());
                        int i37 = i19;
                        i23 = i13;
                        i29 = i37;
                        i21 = i20;
                        z22 = z14;
                        z17 = z15;
                        z16 = z10;
                        i22 = i16;
                        i31 = i17;
                        z18 = z11;
                        b11 = b10;
                        z19 = z12;
                        i28 = i18;
                        i24 = i3;
                        i26 = i15;
                        z21 = z13;
                        i25 = i12;
                        i27 = i14;
                        i30 = i11;
                        z20 = false;
                        int i38 = i31;
                        F6.b.i("nandFlashSupported=" + z22);
                        if (!z20) {
                            i32 = 2;
                        } else if (i28 == 1) {
                            i32 = 1;
                        } else if (i26 > 0) {
                            i32 = 3;
                        } else {
                            i32 = 2;
                        }
                        this.f6776f = i27;
                        this.f6777g = b11;
                        this.f6745D = i26;
                        this.f6758Q = aVar2;
                        this.f6759R = aVar3;
                        this.f6756O = z20;
                        this.f6757P = i29;
                        this.f6765Y = i30;
                        this.f6754M = i10;
                        this.k = z19;
                        this.f6780l = z21;
                        this.f6781m = i38;
                        this.f6783o = i28;
                        this.f6784p = z16;
                        this.f6773d0 = z22;
                        this.f6786r = z17;
                        this.f6787s = i22;
                        this.f6768a0 = i23;
                        this.f6770b0 = i24;
                        this.f6785q = z18;
                        this.f6789u = i21;
                        this.w = i25;
                        this.x = false;
                        this.f6791y = true;
                        this.f6755N = i32;
                    }
                } else {
                    i12 = 0;
                    z11 = false;
                    i20 = 0;
                }
                if (iRemaining >= 6) {
                    try {
                        i15 = byteBufferWrap.getShort(4) & 65535;
                    } catch (Exception e12) {
                        e = e12;
                        z14 = z23;
                        i3 = 0;
                        i10 = 0;
                        i11 = 0;
                        i13 = -1;
                        i15 = 0;
                        i19 = 0;
                        F6.b.k(e.toString());
                        int i39 = i19;
                        i23 = i13;
                        i29 = i39;
                        i21 = i20;
                        z22 = z14;
                        z17 = z15;
                        z16 = z10;
                        i22 = i16;
                        i31 = i17;
                        z18 = z11;
                        b11 = b10;
                        z19 = z12;
                        i28 = i18;
                        i24 = i3;
                        i26 = i15;
                        z21 = z13;
                        i25 = i12;
                        i27 = i14;
                        i30 = i11;
                        z20 = false;
                        int i310 = i31;
                        F6.b.i("nandFlashSupported=" + z22);
                        if (!z20) {
                            i32 = 2;
                        } else if (i28 == 1) {
                            i32 = 1;
                        } else if (i26 > 0) {
                            i32 = 3;
                        } else {
                            i32 = 2;
                        }
                        this.f6776f = i27;
                        this.f6777g = b11;
                        this.f6745D = i26;
                        this.f6758Q = aVar2;
                        this.f6759R = aVar3;
                        this.f6756O = z20;
                        this.f6757P = i29;
                        this.f6765Y = i30;
                        this.f6754M = i10;
                        this.k = z19;
                        this.f6780l = z21;
                        this.f6781m = i310;
                        this.f6783o = i28;
                        this.f6784p = z16;
                        this.f6773d0 = z22;
                        this.f6786r = z17;
                        this.f6787s = i22;
                        this.f6768a0 = i23;
                        this.f6770b0 = i24;
                        this.f6785q = z18;
                        this.f6789u = i21;
                        this.w = i25;
                        this.x = false;
                        this.f6791y = true;
                        this.f6755N = i32;
                    }
                } else {
                    i15 = 0;
                }
                z14 = z23;
                if (iRemaining >= 7) {
                    try {
                        int i40 = byteBufferWrap.get(6) & 255;
                        aVar.a(i40);
                        if (i40 == 0) {
                            z15 = z15;
                            i10 = 3;
                            i19 = 0;
                        } else {
                            z15 = z15;
                            if (i40 == 1) {
                                i10 = 1;
                                i19 = 2;
                            } else if (i40 == 2) {
                                i10 = 2;
                                i19 = 1;
                            }
                        }
                        if (iRemaining >= 9) {
                            try {
                                i11 = byteBufferWrap.getShort(7) & 65535;
                            } catch (Exception e13) {
                                e = e13;
                                i3 = 0;
                                i11 = 0;
                                i13 = -1;
                                F6.b.k(e.toString());
                                int i311 = i19;
                                i23 = i13;
                                i29 = i311;
                                i21 = i20;
                                z22 = z14;
                                z17 = z15;
                                z16 = z10;
                                i22 = i16;
                                i31 = i17;
                                z18 = z11;
                                b11 = b10;
                                z19 = z12;
                                i28 = i18;
                                i24 = i3;
                                i26 = i15;
                                z21 = z13;
                                i25 = i12;
                                i27 = i14;
                                i30 = i11;
                                z20 = false;
                                int i312 = i31;
                                F6.b.i("nandFlashSupported=" + z22);
                                if (!z20) {
                                    i32 = 2;
                                } else if (i28 == 1) {
                                    i32 = 1;
                                } else if (i26 > 0) {
                                    i32 = 3;
                                } else {
                                    i32 = 2;
                                }
                                this.f6776f = i27;
                                this.f6777g = b11;
                                this.f6745D = i26;
                                this.f6758Q = aVar2;
                                this.f6759R = aVar3;
                                this.f6756O = z20;
                                this.f6757P = i29;
                                this.f6765Y = i30;
                                this.f6754M = i10;
                                this.k = z19;
                                this.f6780l = z21;
                                this.f6781m = i312;
                                this.f6783o = i28;
                                this.f6784p = z16;
                                this.f6773d0 = z22;
                                this.f6786r = z17;
                                this.f6787s = i22;
                                this.f6768a0 = i23;
                                this.f6770b0 = i24;
                                this.f6785q = z18;
                                this.f6789u = i21;
                                this.w = i25;
                                this.x = false;
                                this.f6791y = true;
                                this.f6755N = i32;
                            }
                        } else {
                            i11 = 0;
                        }
                        i33 = i10;
                        if (iRemaining >= 10) {
                            try {
                                aVar2.a(byteBufferWrap.get(9) & 255);
                                if (iRemaining >= 14) {
                                    i34 = byteBufferWrap.getShort(10) & 65535;
                                    try {
                                        i3 = byteBufferWrap.getShort(12) & 65535;
                                    } catch (Exception e14) {
                                        e = e14;
                                        boolean z24 = z10;
                                        i13 = i34;
                                        z10 = z24;
                                        i10 = i33;
                                        i3 = 0;
                                        F6.b.k(e.toString());
                                        int i313 = i19;
                                        i23 = i13;
                                        i29 = i313;
                                        i21 = i20;
                                        z22 = z14;
                                        z17 = z15;
                                        z16 = z10;
                                        i22 = i16;
                                        i31 = i17;
                                        z18 = z11;
                                        b11 = b10;
                                        z19 = z12;
                                        i28 = i18;
                                        i24 = i3;
                                        i26 = i15;
                                        z21 = z13;
                                        i25 = i12;
                                        i27 = i14;
                                        i30 = i11;
                                        z20 = false;
                                        int i314 = i31;
                                        F6.b.i("nandFlashSupported=" + z22);
                                        if (!z20) {
                                            i32 = 2;
                                        } else if (i28 == 1) {
                                            i32 = 1;
                                        } else if (i26 > 0) {
                                            i32 = 3;
                                        } else {
                                            i32 = 2;
                                        }
                                        this.f6776f = i27;
                                        this.f6777g = b11;
                                        this.f6745D = i26;
                                        this.f6758Q = aVar2;
                                        this.f6759R = aVar3;
                                        this.f6756O = z20;
                                        this.f6757P = i29;
                                        this.f6765Y = i30;
                                        this.f6754M = i10;
                                        this.k = z19;
                                        this.f6780l = z21;
                                        this.f6781m = i314;
                                        this.f6783o = i28;
                                        this.f6784p = z16;
                                        this.f6773d0 = z22;
                                        this.f6786r = z17;
                                        this.f6787s = i22;
                                        this.f6768a0 = i23;
                                        this.f6770b0 = i24;
                                        this.f6785q = z18;
                                        this.f6789u = i21;
                                        this.w = i25;
                                        this.x = false;
                                        this.f6791y = true;
                                        this.f6755N = i32;
                                    }
                                } else {
                                    i3 = 0;
                                    i34 = -1;
                                }
                                try {
                                    if (aVar.f6650b) {
                                        i21 = i20;
                                        z22 = z14;
                                        z17 = z15;
                                        i10 = i33;
                                        z16 = z10;
                                        i22 = i16;
                                        i29 = i19;
                                        i23 = i34;
                                        b11 = b10;
                                        z19 = z12;
                                        i31 = i17;
                                        z18 = z11;
                                        i26 = i15;
                                        i28 = i18;
                                        i24 = i3;
                                        i27 = i14;
                                        z21 = z13;
                                        i25 = i12;
                                        i30 = i11;
                                        z20 = true;
                                    } else {
                                        i21 = i20;
                                        z22 = z14;
                                        z17 = z15;
                                        i10 = i33;
                                        z16 = z10;
                                        i22 = i16;
                                        i29 = i19;
                                        i23 = i34;
                                        b11 = b10;
                                        z19 = z12;
                                        i31 = i17;
                                        z18 = z11;
                                        i26 = i15;
                                        i28 = i18;
                                        i24 = i3;
                                        i27 = i14;
                                        z21 = z13;
                                        i25 = i12;
                                        i30 = i11;
                                        z20 = false;
                                    }
                                } catch (Exception e15) {
                                    e = e15;
                                    boolean z25 = z10;
                                    i13 = i34;
                                    z10 = z25;
                                    i10 = i33;
                                    F6.b.k(e.toString());
                                    int i315 = i19;
                                    i23 = i13;
                                    i29 = i315;
                                    i21 = i20;
                                    z22 = z14;
                                    z17 = z15;
                                    z16 = z10;
                                    i22 = i16;
                                    i31 = i17;
                                    z18 = z11;
                                    b11 = b10;
                                    z19 = z12;
                                    i28 = i18;
                                    i24 = i3;
                                    i26 = i15;
                                    z21 = z13;
                                    i25 = i12;
                                    i27 = i14;
                                }
                            } catch (Exception e16) {
                                e = e16;
                                i10 = i33;
                                i3 = 0;
                                i13 = -1;
                                F6.b.k(e.toString());
                                int i316 = i19;
                                i23 = i13;
                                i29 = i316;
                                i21 = i20;
                                z22 = z14;
                                z17 = z15;
                                z16 = z10;
                                i22 = i16;
                                i31 = i17;
                                z18 = z11;
                                b11 = b10;
                                z19 = z12;
                                i28 = i18;
                                i24 = i3;
                                i26 = i15;
                                z21 = z13;
                                i25 = i12;
                                i27 = i14;
                                i30 = i11;
                                z20 = false;
                                int i317 = i31;
                                F6.b.i("nandFlashSupported=" + z22);
                                if (!z20) {
                                    i32 = 2;
                                } else if (i28 == 1) {
                                    i32 = 1;
                                } else if (i26 > 0) {
                                    i32 = 3;
                                } else {
                                    i32 = 2;
                                }
                                this.f6776f = i27;
                                this.f6777g = b11;
                                this.f6745D = i26;
                                this.f6758Q = aVar2;
                                this.f6759R = aVar3;
                                this.f6756O = z20;
                                this.f6757P = i29;
                                this.f6765Y = i30;
                                this.f6754M = i10;
                                this.k = z19;
                                this.f6780l = z21;
                                this.f6781m = i317;
                                this.f6783o = i28;
                                this.f6784p = z16;
                                this.f6773d0 = z22;
                                this.f6786r = z17;
                                this.f6787s = i22;
                                this.f6768a0 = i23;
                                this.f6770b0 = i24;
                                this.f6785q = z18;
                                this.f6789u = i21;
                                this.w = i25;
                                this.x = false;
                                this.f6791y = true;
                                this.f6755N = i32;
                            }
                        } else {
                            if (iRemaining >= 14) {
                                i34 = byteBufferWrap.getShort(10) & 65535;
                                i3 = byteBufferWrap.getShort(12) & 65535;
                            } else {
                                i3 = 0;
                                i34 = -1;
                            }
                            if (aVar.f6650b) {
                                i21 = i20;
                                z22 = z14;
                                z17 = z15;
                                i10 = i33;
                                z16 = z10;
                                i22 = i16;
                                i29 = i19;
                                i23 = i34;
                                b11 = b10;
                                z19 = z12;
                                i31 = i17;
                                z18 = z11;
                                i26 = i15;
                                i28 = i18;
                                i24 = i3;
                                i27 = i14;
                                z21 = z13;
                                i25 = i12;
                                i30 = i11;
                                z20 = true;
                            } else {
                                i21 = i20;
                                z22 = z14;
                                z17 = z15;
                                i10 = i33;
                                z16 = z10;
                                i22 = i16;
                                i29 = i19;
                                i23 = i34;
                                b11 = b10;
                                z19 = z12;
                                i31 = i17;
                                z18 = z11;
                                i26 = i15;
                                i28 = i18;
                                i24 = i3;
                                i27 = i14;
                                z21 = z13;
                                i25 = i12;
                                i30 = i11;
                                z20 = false;
                            }
                        }
                    } catch (Exception e17) {
                        e = e17;
                        i3 = 0;
                        i10 = 0;
                        i11 = 0;
                        i13 = -1;
                        i19 = 0;
                        F6.b.k(e.toString());
                        int i318 = i19;
                        i23 = i13;
                        i29 = i318;
                        i21 = i20;
                        z22 = z14;
                        z17 = z15;
                        z16 = z10;
                        i22 = i16;
                        i31 = i17;
                        z18 = z11;
                        b11 = b10;
                        z19 = z12;
                        i28 = i18;
                        i24 = i3;
                        i26 = i15;
                        z21 = z13;
                        i25 = i12;
                        i27 = i14;
                        i30 = i11;
                        z20 = false;
                        int i319 = i31;
                        F6.b.i("nandFlashSupported=" + z22);
                        if (!z20) {
                            i32 = 2;
                        } else if (i28 == 1) {
                            i32 = 1;
                        } else if (i26 > 0) {
                            i32 = 3;
                        } else {
                            i32 = 2;
                        }
                        this.f6776f = i27;
                        this.f6777g = b11;
                        this.f6745D = i26;
                        this.f6758Q = aVar2;
                        this.f6759R = aVar3;
                        this.f6756O = z20;
                        this.f6757P = i29;
                        this.f6765Y = i30;
                        this.f6754M = i10;
                        this.k = z19;
                        this.f6780l = z21;
                        this.f6781m = i319;
                        this.f6783o = i28;
                        this.f6784p = z16;
                        this.f6773d0 = z22;
                        this.f6786r = z17;
                        this.f6787s = i22;
                        this.f6768a0 = i23;
                        this.f6770b0 = i24;
                        this.f6785q = z18;
                        this.f6789u = i21;
                        this.w = i25;
                        this.x = false;
                        this.f6791y = true;
                        this.f6755N = i32;
                    }
                    int i3110 = i31;
                    F6.b.i("nandFlashSupported=" + z22);
                    if (!z20) {
                        i32 = 2;
                    } else if (i28 == 1) {
                        i32 = 1;
                    } else if (i26 > 0) {
                        i32 = 3;
                    } else {
                        i32 = 2;
                    }
                    this.f6776f = i27;
                    this.f6777g = b11;
                    this.f6745D = i26;
                    this.f6758Q = aVar2;
                    this.f6759R = aVar3;
                    this.f6756O = z20;
                    this.f6757P = i29;
                    this.f6765Y = i30;
                    this.f6754M = i10;
                    this.k = z19;
                    this.f6780l = z21;
                    this.f6781m = i3110;
                    this.f6783o = i28;
                    this.f6784p = z16;
                    this.f6773d0 = z22;
                    this.f6786r = z17;
                    this.f6787s = i22;
                    this.f6768a0 = i23;
                    this.f6770b0 = i24;
                    this.f6785q = z18;
                    this.f6789u = i21;
                    this.w = i25;
                    this.x = false;
                    this.f6791y = true;
                    this.f6755N = i32;
                }
                z15 = z15;
                i10 = 0;
                i19 = 0;
                if (iRemaining >= 9) {
                    i11 = byteBufferWrap.getShort(7) & 65535;
                } else {
                    i11 = 0;
                }
                i33 = i10;
                if (iRemaining >= 10) {
                    aVar2.a(byteBufferWrap.get(9) & 255);
                    if (iRemaining >= 14) {
                        i34 = byteBufferWrap.getShort(10) & 65535;
                        i3 = byteBufferWrap.getShort(12) & 65535;
                    } else {
                        i3 = 0;
                        i34 = -1;
                    }
                    if (aVar.f6650b) {
                        i21 = i20;
                        z22 = z14;
                        z17 = z15;
                        i10 = i33;
                        z16 = z10;
                        i22 = i16;
                        i29 = i19;
                        i23 = i34;
                        b11 = b10;
                        z19 = z12;
                        i31 = i17;
                        z18 = z11;
                        i26 = i15;
                        i28 = i18;
                        i24 = i3;
                        i27 = i14;
                        z21 = z13;
                        i25 = i12;
                        i30 = i11;
                        z20 = true;
                    } else {
                        i21 = i20;
                        z22 = z14;
                        z17 = z15;
                        i10 = i33;
                        z16 = z10;
                        i22 = i16;
                        i29 = i19;
                        i23 = i34;
                        b11 = b10;
                        z19 = z12;
                        i31 = i17;
                        z18 = z11;
                        i26 = i15;
                        i28 = i18;
                        i24 = i3;
                        i27 = i14;
                        z21 = z13;
                        i25 = i12;
                        i30 = i11;
                        z20 = false;
                    }
                } else {
                    if (iRemaining >= 14) {
                        i34 = byteBufferWrap.getShort(10) & 65535;
                        i3 = byteBufferWrap.getShort(12) & 65535;
                    } else {
                        i3 = 0;
                        i34 = -1;
                    }
                    if (aVar.f6650b) {
                        i21 = i20;
                        z22 = z14;
                        z17 = z15;
                        i10 = i33;
                        z16 = z10;
                        i22 = i16;
                        i29 = i19;
                        i23 = i34;
                        b11 = b10;
                        z19 = z12;
                        i31 = i17;
                        z18 = z11;
                        i26 = i15;
                        i28 = i18;
                        i24 = i3;
                        i27 = i14;
                        z21 = z13;
                        i25 = i12;
                        i30 = i11;
                        z20 = true;
                    } else {
                        i21 = i20;
                        z22 = z14;
                        z17 = z15;
                        i10 = i33;
                        z16 = z10;
                        i22 = i16;
                        i29 = i19;
                        i23 = i34;
                        b11 = b10;
                        z19 = z12;
                        i31 = i17;
                        z18 = z11;
                        i26 = i15;
                        i28 = i18;
                        i24 = i3;
                        i27 = i14;
                        z21 = z13;
                        i25 = i12;
                        i30 = i11;
                        z20 = false;
                    }
                }
            } catch (Exception e18) {
                e = e18;
                i3 = 0;
                z10 = true;
                i10 = 0;
                i11 = 0;
                i12 = 0;
                i13 = -1;
                z11 = false;
                b10 = 0;
                i15 = 0;
                i16 = 0;
                z12 = false;
                z13 = false;
                i17 = 1;
                i18 = 0;
                i19 = 0;
                i20 = 0;
                z14 = false;
                z15 = false;
                F6.b.k(e.toString());
                int i3111 = i19;
                i23 = i13;
                i29 = i3111;
                i21 = i20;
                z22 = z14;
                z17 = z15;
                z16 = z10;
                i22 = i16;
                i31 = i17;
                z18 = z11;
                b11 = b10;
                z19 = z12;
                i28 = i18;
                i24 = i3;
                i26 = i15;
                z21 = z13;
                i25 = i12;
                i27 = i14;
                i30 = i11;
                z20 = false;
                int i3112 = i31;
                F6.b.i("nandFlashSupported=" + z22);
                if (!z20) {
                    i32 = 2;
                } else if (i28 == 1) {
                    i32 = 1;
                } else if (i26 > 0) {
                    i32 = 3;
                } else {
                    i32 = 2;
                }
                this.f6776f = i27;
                this.f6777g = b11;
                this.f6745D = i26;
                this.f6758Q = aVar2;
                this.f6759R = aVar3;
                this.f6756O = z20;
                this.f6757P = i29;
                this.f6765Y = i30;
                this.f6754M = i10;
                this.k = z19;
                this.f6780l = z21;
                this.f6781m = i3112;
                this.f6783o = i28;
                this.f6784p = z16;
                this.f6773d0 = z22;
                this.f6786r = z17;
                this.f6787s = i22;
                this.f6768a0 = i23;
                this.f6770b0 = i24;
                this.f6785q = z18;
                this.f6789u = i21;
                this.w = i25;
                this.x = false;
                this.f6791y = true;
                this.f6755N = i32;
            }
        } catch (Exception e19) {
            e = e19;
            i3 = 0;
            z10 = true;
            i10 = 0;
            i11 = 0;
            i12 = 0;
            i13 = -1;
            z11 = false;
            i14 = 3;
        }
        int i3113 = i31;
        F6.b.i("nandFlashSupported=" + z22);
        if (!z20) {
            i32 = 2;
        } else if (i28 == 1) {
            i32 = 1;
        } else if (i26 > 0) {
            i32 = 3;
        } else {
            i32 = 2;
        }
        this.f6776f = i27;
        this.f6777g = b11;
        this.f6745D = i26;
        this.f6758Q = aVar2;
        this.f6759R = aVar3;
        this.f6756O = z20;
        this.f6757P = i29;
        this.f6765Y = i30;
        this.f6754M = i10;
        this.k = z19;
        this.f6780l = z21;
        this.f6781m = i3113;
        this.f6783o = i28;
        this.f6784p = z16;
        this.f6773d0 = z22;
        this.f6786r = z17;
        this.f6787s = i22;
        this.f6768a0 = i23;
        this.f6770b0 = i24;
        this.f6785q = z18;
        this.f6789u = i21;
        this.w = i25;
        this.x = false;
        this.f6791y = true;
        this.f6755N = i32;
    }

    public final void v(byte[] bArr) {
        this.f6760S = bArr;
        this.f6761T = p078fc.b.b0(this.f6769b, this.f6777g, this.f6757P, this.f6754M, bArr, this.f6763W, this.f6775e0);
    }

    public final void w(byte[] bArr) {
        this.f6763W = bArr;
        this.f6761T = p078fc.b.b0(this.f6769b, this.f6777g, this.f6757P, this.f6754M, this.f6760S, bArr, this.f6775e0);
    }

    public final void x(byte[] bArr) {
        int i3 = this.f6769b;
        if (i3 == 20 || i3 == 21 || i3 == 22) {
            if (bArr == null || bArr.length < 1) {
                v(null);
                return;
            }
            byte b10 = bArr[0];
            int length = bArr.length - 1;
            byte[] bArr2 = new byte[length];
            System.arraycopy(bArr, 1, bArr2, 0, length);
            if (b10 == 0) {
                v(bArr2);
                return;
            } else {
                y(bArr2);
                return;
            }
        }
        if (i3 == 16) {
            if (this.f6777g < 4) {
                v(bArr);
                return;
            }
            if (bArr == null || bArr.length < 1) {
                v(null);
                return;
            }
            byte b11 = bArr[0];
            int length2 = bArr.length - 1;
            byte[] bArr3 = new byte[length2];
            System.arraycopy(bArr, 1, bArr3, 0, length2);
            if (b11 == 0) {
                v(bArr3);
                return;
            } else {
                y(bArr3);
                return;
            }
        }
        if (i3 != 17 || this.f6777g < 6) {
            v(bArr);
            return;
        }
        if (bArr == null || bArr.length < 1) {
            v(null);
            return;
        }
        byte b12 = bArr[0];
        int length3 = bArr.length - 1;
        byte[] bArr4 = new byte[length3];
        System.arraycopy(bArr, 1, bArr4, 0, length3);
        if (b12 == 0) {
            v(bArr4);
        } else {
            y(bArr4);
        }
    }

    public final void y(byte[] bArr) {
        this.f6762U = bArr;
        this.V = p078fc.b.b0(this.f6769b, this.f6777g, this.f6757P, this.f6754M, bArr, this.f6763W, this.f6775e0);
    }

    public final void z(int i3) {
        this.k = (i3 & 1) != 0;
        this.f6780l = ((i3 & 2) >> 1) != 0;
        this.f6781m = (i3 & 4) >> 2;
        this.f6782n = ((i3 & 8) >> 3) != 0;
        this.f6783o = (i3 & 16) >> 4;
        this.f6785q = ((i3 & 32) >> 5) != 0;
        f();
    }
}
