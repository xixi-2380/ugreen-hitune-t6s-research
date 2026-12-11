package com.google.common.collect;

import java.util.Comparator;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class f4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f21840a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f21841b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f21842d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f21843e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public f4 f21844f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public f4 f21845g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public f4 f21846h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public f4 f21847i;

    public f4(Object obj, int i3) {
        com.google.common.base.y.f(i3 > 0);
        this.f21840a = obj;
        this.f21841b = i3;
        this.f21842d = i3;
        this.c = 1;
        this.f21843e = 1;
        this.f21844f = null;
        this.f21845g = null;
    }

    public final f4 a(Comparator comparator, Object obj, int i3, int[] iArr) {
        int iCompare = comparator.compare(obj, this.f21840a);
        if (iCompare < 0) {
            f4 f4Var = this.f21844f;
            if (f4Var == null) {
                iArr[0] = 0;
                b(i3, obj);
                return this;
            }
            int i10 = f4Var.f21843e;
            f4 f4VarA = f4Var.a(comparator, obj, i3, iArr);
            this.f21844f = f4VarA;
            if (iArr[0] == 0) {
                this.c++;
            }
            this.f21842d += (long) i3;
            if (f4VarA.f21843e != i10) {
                return i();
            }
        } else {
            if (iCompare <= 0) {
                int i11 = this.f21841b;
                iArr[0] = i11;
                long j = i3;
                com.google.common.base.y.f(((long) i11) + j <= 2147483647L);
                this.f21841b += i3;
                this.f21842d += j;
                return this;
            }
            f4 f4Var2 = this.f21845g;
            if (f4Var2 == null) {
                iArr[0] = 0;
                c(i3, obj);
                return this;
            }
            int i12 = f4Var2.f21843e;
            f4 f4VarA2 = f4Var2.a(comparator, obj, i3, iArr);
            this.f21845g = f4VarA2;
            if (iArr[0] == 0) {
                this.c++;
            }
            this.f21842d += (long) i3;
            if (f4VarA2.f21843e != i12) {
                return i();
            }
        }
        return this;
    }

    public final void b(int i3, Object obj) {
        this.f21844f = new f4(obj, i3);
        f4 f4Var = this.f21846h;
        Objects.requireNonNull(f4Var);
        TreeMultiset.successor(f4Var, this.f21844f, this);
        this.f21843e = Math.max(2, this.f21843e);
        this.c++;
        this.f21842d += (long) i3;
    }

    public final void c(int i3, Object obj) {
        f4 f4Var = new f4(obj, i3);
        this.f21845g = f4Var;
        f4 f4Var2 = this.f21847i;
        Objects.requireNonNull(f4Var2);
        TreeMultiset.successor(this, f4Var, f4Var2);
        this.f21843e = Math.max(2, this.f21843e);
        this.c++;
        this.f21842d += (long) i3;
    }

    public final int d() {
        f4 f4Var = this.f21844f;
        int i3 = f4Var == null ? 0 : f4Var.f21843e;
        f4 f4Var2 = this.f21845g;
        return i3 - (f4Var2 != null ? f4Var2.f21843e : 0);
    }

    public final f4 e(Object obj, Comparator comparator) {
        int iCompare = comparator.compare(obj, this.f21840a);
        if (iCompare < 0) {
            f4 f4Var = this.f21844f;
            if (f4Var != null) {
                return (f4) com.google.common.base.y.w(f4Var.e(obj, comparator), this);
            }
        } else if (iCompare != 0) {
            f4 f4Var2 = this.f21845g;
            if (f4Var2 == null) {
                return null;
            }
            return f4Var2.e(obj, comparator);
        }
        return this;
    }

    public final int f(Object obj, Comparator comparator) {
        int iCompare = comparator.compare(obj, this.f21840a);
        if (iCompare < 0) {
            f4 f4Var = this.f21844f;
            if (f4Var == null) {
                return 0;
            }
            return f4Var.f(obj, comparator);
        }
        if (iCompare <= 0) {
            return this.f21841b;
        }
        f4 f4Var2 = this.f21845g;
        if (f4Var2 == null) {
            return 0;
        }
        return f4Var2.f(obj, comparator);
    }

    public final f4 g() {
        int i3 = this.f21841b;
        this.f21841b = 0;
        f4 f4Var = this.f21846h;
        Objects.requireNonNull(f4Var);
        f4 f4Var2 = this.f21847i;
        Objects.requireNonNull(f4Var2);
        TreeMultiset.successor(f4Var, f4Var2);
        f4 f4Var3 = this.f21844f;
        if (f4Var3 == null) {
            return this.f21845g;
        }
        f4 f4Var4 = this.f21845g;
        if (f4Var4 == null) {
            return f4Var3;
        }
        if (f4Var3.f21843e >= f4Var4.f21843e) {
            f4 f4Var5 = this.f21846h;
            Objects.requireNonNull(f4Var5);
            f4Var5.f21844f = this.f21844f.m(f4Var5);
            f4Var5.f21845g = this.f21845g;
            f4Var5.c = this.c - 1;
            f4Var5.f21842d = this.f21842d - ((long) i3);
            return f4Var5.i();
        }
        f4 f4Var6 = this.f21847i;
        Objects.requireNonNull(f4Var6);
        f4Var6.f21845g = this.f21845g.n(f4Var6);
        f4Var6.f21844f = this.f21844f;
        f4Var6.c = this.c - 1;
        f4Var6.f21842d = this.f21842d - ((long) i3);
        return f4Var6.i();
    }

    public final f4 h(Object obj, Comparator comparator) {
        int iCompare = comparator.compare(obj, this.f21840a);
        if (iCompare > 0) {
            f4 f4Var = this.f21845g;
            if (f4Var != null) {
                return (f4) com.google.common.base.y.w(f4Var.h(obj, comparator), this);
            }
        } else if (iCompare != 0) {
            f4 f4Var2 = this.f21844f;
            if (f4Var2 == null) {
                return null;
            }
            return f4Var2.h(obj, comparator);
        }
        return this;
    }

    public final f4 i() {
        int iD = d();
        if (iD == -2) {
            Objects.requireNonNull(this.f21845g);
            if (this.f21845g.d() > 0) {
                this.f21845g = this.f21845g.p();
            }
            return o();
        }
        if (iD != 2) {
            k();
            return this;
        }
        Objects.requireNonNull(this.f21844f);
        if (this.f21844f.d() < 0) {
            this.f21844f = this.f21844f.o();
        }
        return p();
    }

    public final void j() {
        this.c = TreeMultiset.distinctElements(this.f21845g) + TreeMultiset.distinctElements(this.f21844f) + 1;
        long j = this.f21841b;
        f4 f4Var = this.f21844f;
        long j2 = (f4Var == null ? 0L : f4Var.f21842d) + j;
        f4 f4Var2 = this.f21845g;
        this.f21842d = (f4Var2 != null ? f4Var2.f21842d : 0L) + j2;
        k();
    }

    public final void k() {
        f4 f4Var = this.f21844f;
        int i3 = f4Var == null ? 0 : f4Var.f21843e;
        f4 f4Var2 = this.f21845g;
        this.f21843e = Math.max(i3, f4Var2 != null ? f4Var2.f21843e : 0) + 1;
    }

    public final f4 l(Comparator comparator, Object obj, int i3, int[] iArr) {
        int iCompare = comparator.compare(obj, this.f21840a);
        if (iCompare < 0) {
            f4 f4Var = this.f21844f;
            if (f4Var == null) {
                iArr[0] = 0;
                return this;
            }
            this.f21844f = f4Var.l(comparator, obj, i3, iArr);
            int i10 = iArr[0];
            if (i10 > 0) {
                if (i3 >= i10) {
                    this.c--;
                    this.f21842d -= (long) i10;
                } else {
                    this.f21842d -= (long) i3;
                }
            }
            return i10 == 0 ? this : i();
        }
        if (iCompare <= 0) {
            int i11 = this.f21841b;
            iArr[0] = i11;
            if (i3 >= i11) {
                return g();
            }
            this.f21841b = i11 - i3;
            this.f21842d -= (long) i3;
            return this;
        }
        f4 f4Var2 = this.f21845g;
        if (f4Var2 == null) {
            iArr[0] = 0;
            return this;
        }
        this.f21845g = f4Var2.l(comparator, obj, i3, iArr);
        int i12 = iArr[0];
        if (i12 > 0) {
            if (i3 >= i12) {
                this.c--;
                this.f21842d -= (long) i12;
            } else {
                this.f21842d -= (long) i3;
            }
        }
        return i();
    }

    public final f4 m(f4 f4Var) {
        f4 f4Var2 = this.f21845g;
        if (f4Var2 == null) {
            return this.f21844f;
        }
        this.f21845g = f4Var2.m(f4Var);
        this.c--;
        this.f21842d -= (long) f4Var.f21841b;
        return i();
    }

    public final f4 n(f4 f4Var) {
        f4 f4Var2 = this.f21844f;
        if (f4Var2 == null) {
            return this.f21845g;
        }
        this.f21844f = f4Var2.n(f4Var);
        this.c--;
        this.f21842d -= (long) f4Var.f21841b;
        return i();
    }

    public final f4 o() {
        com.google.common.base.y.r(this.f21845g != null);
        f4 f4Var = this.f21845g;
        this.f21845g = f4Var.f21844f;
        f4Var.f21844f = this;
        f4Var.f21842d = this.f21842d;
        f4Var.c = this.c;
        j();
        f4Var.k();
        return f4Var;
    }

    public final f4 p() {
        com.google.common.base.y.r(this.f21844f != null);
        f4 f4Var = this.f21844f;
        this.f21844f = f4Var.f21845g;
        f4Var.f21845g = this;
        f4Var.f21842d = this.f21842d;
        f4Var.c = this.c;
        j();
        f4Var.k();
        return f4Var;
    }

    public final f4 q(Comparator comparator, Object obj, int i3, int i10, int[] iArr) {
        int iCompare = comparator.compare(obj, this.f21840a);
        if (iCompare < 0) {
            f4 f4Var = this.f21844f;
            if (f4Var != null) {
                this.f21844f = f4Var.q(comparator, obj, i3, i10, iArr);
                int i11 = iArr[0];
                if (i11 == i3) {
                    if (i10 == 0 && i11 != 0) {
                        this.c--;
                    } else if (i10 > 0 && i11 == 0) {
                        this.c++;
                    }
                    this.f21842d += (long) (i10 - i11);
                }
                return i();
            }
            iArr[0] = 0;
            if (i3 == 0 && i10 > 0) {
                b(i10, obj);
                return this;
            }
        } else if (iCompare > 0) {
            f4 f4Var2 = this.f21845g;
            if (f4Var2 != null) {
                this.f21845g = f4Var2.q(comparator, obj, i3, i10, iArr);
                int i12 = iArr[0];
                if (i12 == i3) {
                    if (i10 == 0 && i12 != 0) {
                        this.c--;
                    } else if (i10 > 0 && i12 == 0) {
                        this.c++;
                    }
                    this.f21842d += (long) (i10 - i12);
                }
                return i();
            }
            iArr[0] = 0;
            if (i3 == 0 && i10 > 0) {
                c(i10, obj);
                return this;
            }
        } else {
            int i13 = this.f21841b;
            iArr[0] = i13;
            if (i3 == i13) {
                if (i10 == 0) {
                    return g();
                }
                this.f21842d += (long) (i10 - i13);
                this.f21841b = i10;
            }
        }
        return this;
    }

    public final f4 r(Comparator comparator, Object obj, int i3, int[] iArr) {
        int iCompare = comparator.compare(obj, this.f21840a);
        if (iCompare < 0) {
            f4 f4Var = this.f21844f;
            if (f4Var != null) {
                this.f21844f = f4Var.r(comparator, obj, i3, iArr);
                if (i3 == 0 && iArr[0] != 0) {
                    this.c--;
                } else if (i3 > 0 && iArr[0] == 0) {
                    this.c++;
                }
                this.f21842d += (long) (i3 - iArr[0]);
                return i();
            }
            iArr[0] = 0;
            if (i3 > 0) {
                b(i3, obj);
                return this;
            }
        } else {
            if (iCompare <= 0) {
                int i10 = this.f21841b;
                iArr[0] = i10;
                if (i3 == 0) {
                    return g();
                }
                this.f21842d += (long) (i3 - i10);
                this.f21841b = i3;
                return this;
            }
            f4 f4Var2 = this.f21845g;
            if (f4Var2 != null) {
                this.f21845g = f4Var2.r(comparator, obj, i3, iArr);
                if (i3 == 0 && iArr[0] != 0) {
                    this.c--;
                } else if (i3 > 0 && iArr[0] == 0) {
                    this.c++;
                }
                this.f21842d += (long) (i3 - iArr[0]);
                return i();
            }
            iArr[0] = 0;
            if (i3 > 0) {
                c(i3, obj);
            }
        }
        return this;
    }

    public final String toString() {
        return new Multisets$ImmutableEntry(this.f21840a, this.f21841b).toString();
    }

    public f4() {
        this.f21840a = null;
        this.f21841b = 1;
    }
}
