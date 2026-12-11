package androidx.recyclerview.widget;

/* JADX INFO: renamed from: androidx.recyclerview.widget.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0982h implements Y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Y f13470a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f13471b = 0;
    public int c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f13472d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f13473e = null;

    public C0982h(Y y6) {
        this.f13470a = y6;
    }

    @Override // androidx.recyclerview.widget.Y
    public final void a(int i3, int i10) {
        int i11;
        if (this.f13471b == 1 && i3 >= (i11 = this.c)) {
            int i12 = this.f13472d;
            if (i3 <= i11 + i12) {
                this.f13472d = i12 + i10;
                this.c = Math.min(i3, i11);
                return;
            }
        }
        e();
        this.c = i3;
        this.f13472d = i10;
        this.f13471b = 1;
    }

    @Override // androidx.recyclerview.widget.Y
    public final void b(int i3, int i10) {
        int i11;
        if (this.f13471b == 2 && (i11 = this.c) >= i3 && i11 <= i3 + i10) {
            this.f13472d += i10;
            this.c = i3;
        } else {
            e();
            this.c = i3;
            this.f13472d = i10;
            this.f13471b = 2;
        }
    }

    @Override // androidx.recyclerview.widget.Y
    public final void c(int i3, int i10, Object obj) {
        int i11;
        int i12;
        int i13;
        if (this.f13471b == 3 && i3 <= (i12 = this.f13472d + (i11 = this.c)) && (i13 = i3 + i10) >= i11 && this.f13473e == obj) {
            this.c = Math.min(i3, i11);
            this.f13472d = Math.max(i12, i13) - this.c;
            return;
        }
        e();
        this.c = i3;
        this.f13472d = i10;
        this.f13473e = obj;
        this.f13471b = 3;
    }

    @Override // androidx.recyclerview.widget.Y
    public final void d(int i3, int i10) {
        e();
        this.f13470a.d(i3, i10);
    }

    public final void e() {
        int i3 = this.f13471b;
        if (i3 == 0) {
            return;
        }
        Y y6 = this.f13470a;
        if (i3 == 1) {
            y6.a(this.c, this.f13472d);
        } else if (i3 == 2) {
            y6.b(this.c, this.f13472d);
        } else if (i3 == 3) {
            y6.c(this.c, this.f13472d, this.f13473e);
        }
        this.f13473e = null;
        this.f13471b = 0;
    }
}
