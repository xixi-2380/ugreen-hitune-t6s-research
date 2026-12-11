package R6;

import Z6.k;
import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public int f4503A;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f4506a;
    public String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f4508d;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int[] f4516n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public k f4517o;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f4522t;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4507b = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f4509e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f4510f = 3;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f4511g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4512h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f4513i = 0;
    public int j = 1;
    public boolean k = false;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public byte[] f4514l = Z6.c.f6666h;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f4515m = false;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f4518p = true;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f4519q = 0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f4520r = false;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f4521s = true;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f4523u = false;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f4524v = 15;
    public int w = -1;
    public boolean x = true;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f4525y = 0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f4526z = false;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public boolean f4504B = false;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public boolean f4505C = false;

    public final void a(Z6.c cVar) {
        this.f4507b = cVar.f6668a;
        this.c = cVar.f6669b;
        this.f4508d = cVar.c;
        this.k = cVar.f6670d;
        this.f4514l = cVar.f6671e;
        this.f4515m = cVar.f6672f;
        this.f4516n = cVar.f6673g;
    }

    public final d b() {
        int i3;
        k kVar = this.f4517o;
        int i10 = 0;
        if (kVar != null) {
            int i11 = kVar.f6776f;
            this.f4510f = i11;
            int i12 = kVar.f6769b;
            this.f4511g = i12;
            int i13 = kVar.f6777g;
            this.f4512h = i13;
            int i14 = kVar.f6757P;
            if (i14 == 1) {
                i3 = 0;
            } else {
                i3 = i14 == 2 ? 1 : 15;
            }
            this.f4524v = i3;
            boolean z10 = kVar.f6756O;
            this.f4523u = z10;
            this.w = kVar.f6768a0;
            this.x = kVar.f6786r;
            this.f4525y = kVar.f6770b0;
            this.f4505C = kVar.f6773d0;
            if (i12 == 16) {
                this.f4504B = true;
                if (z10) {
                    this.f4521s = false;
                }
                this.f4513i = 4;
                c();
                k kVar2 = this.f4517o;
                int i15 = kVar2.w;
                if (i15 != 2) {
                    if (i15 == 1) {
                        int i16 = this.f4513i;
                        this.f4513i = i16 | 2;
                        if (!this.f4523u || this.f4504B) {
                            this.f4513i = i16 | 3;
                        }
                    } else {
                        int i17 = this.f4513i;
                        this.f4513i = i17 | 2;
                        if (!this.f4523u || this.f4504B) {
                            this.f4513i = i17 | 3;
                        }
                    }
                }
                if (this.f4522t == 19) {
                    this.f4513i |= 3;
                    if (this.f4523u) {
                        this.f4524v = kVar2.g();
                    }
                }
            } else if (i12 == 21) {
                if (z10) {
                    this.f4521s = false;
                }
                if (i13 == 0) {
                    this.f4518p = false;
                }
                this.f4513i = 4;
                c();
                k kVar3 = this.f4517o;
                int i18 = kVar3.w;
                if (i18 != 2) {
                    if (i18 == 1) {
                        int i19 = this.f4513i;
                        this.f4513i = i19 | 2;
                        if (!this.f4523u) {
                            this.f4513i = i19 | 3;
                        }
                    } else {
                        int i20 = this.f4513i;
                        this.f4513i = i20 | 2;
                        if (!this.f4523u) {
                            this.f4513i = i20 | 3;
                        }
                    }
                }
                if (this.f4522t == 19) {
                    this.f4513i |= 3;
                    if (this.f4523u) {
                        this.f4524v = kVar3.g();
                    }
                }
                k kVar4 = this.f4517o;
                if (kVar4.f6786r && kVar4.f6787s == 0) {
                    this.f4513i = 8;
                }
            } else if (i12 == 17) {
                this.f4504B = true;
                if (z10) {
                    this.f4521s = false;
                }
                this.f4526z = true;
                this.f4513i = 4;
                c();
                int i21 = this.f4517o.w;
                if (i21 != 2) {
                    if (i21 == 1) {
                        if (!this.f4523u || this.f4504B) {
                            this.f4513i |= 1;
                        }
                        c();
                    } else {
                        int i22 = this.f4513i;
                        this.f4513i = i22 | 2;
                        if (!this.f4523u || this.f4504B) {
                            this.f4513i = i22 | 3;
                        }
                    }
                }
                if (this.f4522t == 19) {
                    this.f4513i |= 3;
                    if (this.f4523u) {
                        this.f4524v = this.f4517o.g();
                    }
                }
            } else {
                if (i11 <= 3 && this.f4522t == 0) {
                    this.f4523u = false;
                }
                if (!this.f4523u) {
                    this.f4513i = 3;
                } else if (i11 == 5 || i11 == 9 || i11 == 12) {
                    this.f4513i = 2;
                } else {
                    this.f4513i = 2;
                }
            }
        } else {
            this.f4520r = false;
            this.f4518p = false;
            this.f4521s = false;
            this.f4513i = 7;
        }
        if (this.f4510f == 11) {
            int[] iArr = this.f4516n;
            int i23 = J6.a.f2926h.f4495a;
            if (iArr != null && iArr.length != 0 && i23 >= 0 && i23 < iArr.length && iArr.length > 0) {
                int i24 = iArr[0];
                if (i23 > 0) {
                    while (i10 < i23) {
                        int i25 = i10 + 1;
                        iArr[i10] = iArr[i25];
                        i10 = i25;
                    }
                } else {
                    while (i10 > i23) {
                        iArr[i10] = iArr[i10 - 1];
                        i10--;
                    }
                }
                iArr[i23] = i24;
            }
            this.f4515m = true;
        }
        Context context = this.f4506a;
        int i26 = this.f4510f;
        int i27 = this.f4511g;
        int i28 = this.f4512h;
        int i29 = this.f4513i;
        int i30 = this.f4507b;
        String str = this.c;
        String str2 = this.f4508d;
        boolean z11 = this.k;
        byte[] bArr = this.f4514l;
        boolean z12 = this.f4515m;
        int[] iArr2 = this.f4516n;
        boolean z13 = this.f4523u;
        int i31 = this.f4524v;
        k kVar5 = this.f4517o;
        boolean z14 = this.f4518p;
        int i32 = this.f4519q;
        boolean z15 = this.f4520r;
        boolean z16 = this.f4521s;
        int i33 = this.j;
        int i34 = this.f4522t;
        int i35 = this.w;
        boolean z17 = this.x;
        int i36 = this.f4525y;
        boolean z18 = this.f4526z;
        int i37 = this.f4503A;
        boolean z19 = this.f4505C;
        d dVar = new d();
        dVar.f4528a = context;
        dVar.f4529b = i26;
        dVar.c = i27;
        dVar.f4530d = i28;
        dVar.f4531e = i29;
        dVar.f4533g = i30;
        dVar.f4534h = str;
        dVar.f4535i = str2;
        dVar.j = z11;
        dVar.k = bArr;
        dVar.f4536l = z12;
        dVar.f4537m = iArr2;
        dVar.f4544t = z13;
        dVar.f4545u = i31;
        dVar.f4538n = kVar5;
        dVar.f4539o = z14;
        dVar.f4540p = i32;
        dVar.f4541q = z15;
        dVar.f4542r = z16;
        dVar.f4532f = i33;
        dVar.f4543s = i34;
        dVar.f4546v = i35;
        dVar.w = z17;
        dVar.x = i36;
        dVar.f4547y = z18;
        dVar.f4548z = i37;
        dVar.f4527A = z19;
        return dVar;
    }

    public final void c() {
        int i3 = this.f4509e;
        if (i3 == 3) {
            this.j = 2;
            return;
        }
        if (i3 == 4) {
            this.j = 4;
            return;
        }
        int i10 = this.f4517o.f6789u;
        if (i10 == 1) {
            this.j = 1;
        } else if (i10 == 2) {
            this.j = 0;
        } else if (i10 == 0) {
            this.j = 3;
        }
    }
}
