package N3;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class o implements f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public C0240e f3635b;
    public C0240e c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public C0240e f3636d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public C0240e f3637e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ByteBuffer f3638f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ByteBuffer f3639g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f3640h;

    public o() {
        ByteBuffer byteBuffer = f.f3589a;
        this.f3638f = byteBuffer;
        this.f3639g = byteBuffer;
        C0240e c0240e = C0240e.f3585e;
        this.f3636d = c0240e;
        this.f3637e = c0240e;
        this.f3635b = c0240e;
        this.c = c0240e;
    }

    @Override // N3.f
    public ByteBuffer a() {
        ByteBuffer byteBuffer = this.f3639g;
        this.f3639g = f.f3589a;
        return byteBuffer;
    }

    @Override // N3.f
    public final C0240e c(C0240e c0240e) {
        this.f3636d = c0240e;
        this.f3637e = f(c0240e);
        return isActive() ? this.f3637e : C0240e.f3585e;
    }

    @Override // N3.f
    public final void d() {
        this.f3640h = true;
        h();
    }

    @Override // N3.f
    public boolean e() {
        return this.f3640h && this.f3639g == f.f3589a;
    }

    public abstract C0240e f(C0240e c0240e);

    @Override // N3.f
    public final void flush() {
        this.f3639g = f.f3589a;
        this.f3640h = false;
        this.f3635b = this.f3636d;
        this.c = this.f3637e;
        g();
    }

    @Override // N3.f
    public boolean isActive() {
        return this.f3637e != C0240e.f3585e;
    }

    public final ByteBuffer j(int i3) {
        if (this.f3638f.capacity() < i3) {
            this.f3638f = ByteBuffer.allocateDirect(i3).order(ByteOrder.nativeOrder());
        } else {
            this.f3638f.clear();
        }
        ByteBuffer byteBuffer = this.f3638f;
        this.f3639g = byteBuffer;
        return byteBuffer;
    }

    @Override // N3.f
    public final void reset() {
        flush();
        this.f3638f = f.f3589a;
        C0240e c0240e = C0240e.f3585e;
        this.f3636d = c0240e;
        this.f3637e = c0240e;
        this.f3635b = c0240e;
        this.c = c0240e;
        i();
    }

    public void g() {
    }

    public void h() {
    }

    public void i() {
    }
}
