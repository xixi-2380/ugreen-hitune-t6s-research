package androidx.appcompat.widget;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class P0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f7703a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f7704b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f7705d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f7706e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f7707f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f7708g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f7709h;

    public final void a(int i3, int i10) {
        this.c = i3;
        this.f7705d = i10;
        this.f7709h = true;
        if (this.f7708g) {
            if (i10 != Integer.MIN_VALUE) {
                this.f7703a = i10;
            }
            if (i3 != Integer.MIN_VALUE) {
                this.f7704b = i3;
                return;
            }
            return;
        }
        if (i3 != Integer.MIN_VALUE) {
            this.f7703a = i3;
        }
        if (i10 != Integer.MIN_VALUE) {
            this.f7704b = i10;
        }
    }
}
