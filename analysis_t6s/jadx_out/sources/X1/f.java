package X1;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import p071f2.n;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class f implements p028c2.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5612a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f5613b;
    public com.bumptech.glide.request.c c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Handler f5614d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f5615e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f5616f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Bitmap f5617g;

    public f(Handler handler, int i3, long j) {
        if (!n.j(Integer.MIN_VALUE, Integer.MIN_VALUE)) {
            throw new IllegalArgumentException("Width and height must both be > 0 or Target#SIZE_ORIGINAL, but given width: -2147483648 and height: -2147483648");
        }
        this.f5612a = Integer.MIN_VALUE;
        this.f5613b = Integer.MIN_VALUE;
        this.f5614d = handler;
        this.f5615e = i3;
        this.f5616f = j;
    }

    @Override // p028c2.e
    public final void b(Object obj) {
        this.f5617g = (Bitmap) obj;
        Handler handler = this.f5614d;
        handler.sendMessageAtTime(handler.obtainMessage(1, this), this.f5616f);
    }

    @Override // p028c2.e
    public final void c(com.bumptech.glide.request.g gVar) throws Throwable {
        gVar.j(this.f5612a, this.f5613b);
    }

    @Override // p028c2.e
    public final void e(Drawable drawable) {
        this.f5617g = null;
    }

    @Override // p028c2.e
    public final void g(com.bumptech.glide.request.c cVar) {
        this.c = cVar;
    }

    @Override // p028c2.e
    public final com.bumptech.glide.request.c getRequest() {
        return this.c;
    }

    @Override // Z1.h
    public final void onDestroy() {
    }

    @Override // Z1.h
    public final void onStart() {
    }

    @Override // Z1.h
    public final void onStop() {
    }

    @Override // p028c2.e
    public final void a(com.bumptech.glide.request.g gVar) {
    }

    @Override // p028c2.e
    public final void d(Drawable drawable) {
    }

    @Override // p028c2.e
    public final void h(Drawable drawable) {
    }
}
