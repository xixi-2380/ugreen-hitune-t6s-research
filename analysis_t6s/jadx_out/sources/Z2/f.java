package Z2;

import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class f extends a implements d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Drawable f6485d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f6486e;

    @Override // Z2.b
    public final int D() {
        return getHeight() * e() * 4;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f6485d = null;
        this.f6486e = true;
    }

    @Override // Z2.b, Z2.h
    public final int e() {
        Drawable drawable = this.f6485d;
        if (drawable == null) {
            return 0;
        }
        Integer numValueOf = Integer.valueOf(drawable.getIntrinsicWidth());
        if (numValueOf.intValue() < 0) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 0;
    }

    public final void finalize() throws Throwable {
        if (this.f6486e) {
            return;
        }
        p252u2.a.v("CloseableImage", "finalize: %s %x still open.", f.class.getSimpleName(), Integer.valueOf(System.identityHashCode(this)));
        try {
            close();
        } finally {
            super.finalize();
        }
    }

    @Override // Z2.b, Z2.h
    public final int getHeight() {
        Drawable drawable = this.f6485d;
        if (drawable == null) {
            return 0;
        }
        Integer numValueOf = Integer.valueOf(drawable.getIntrinsicHeight());
        if (numValueOf.intValue() < 0) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 0;
    }
}
