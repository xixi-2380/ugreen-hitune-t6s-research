package b3;

import android.graphics.Bitmap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f13808a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f13809b;
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f13810d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Ac.e f13811e;

    public c(int i3, int i10) {
        if (!(i3 > 0)) {
            throw new IllegalArgumentException();
        }
        if (!(i10 > 0)) {
            throw new IllegalArgumentException();
        }
        this.c = i3;
        this.f13810d = i10;
        this.f13811e = new Ac.e(this, 26);
    }

    public final synchronized void a(Bitmap bitmap) {
        int iD = p095h3.b.d(bitmap);
        p242t2.g.b(this.f13808a > 0, "No bitmaps registered.");
        long j = iD;
        p242t2.g.c(j <= this.f13809b, "Bitmap size bigger than the total registered size: %d, %d", Integer.valueOf(iD), Long.valueOf(this.f13809b));
        this.f13809b -= j;
        this.f13808a--;
    }

    public final synchronized int b() {
        return this.f13810d;
    }
}
