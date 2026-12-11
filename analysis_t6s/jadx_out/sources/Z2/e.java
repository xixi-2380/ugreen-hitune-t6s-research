package Z2;

import android.graphics.Bitmap;
import com.alibaba.fastjson.asm.Opcodes;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class e extends a implements c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ int f6479i = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public p276x2.b f6480d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile Bitmap f6481e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final k f6482f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f6483g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f6484h;

    public e(Bitmap bitmap, p276x2.d dVar, k kVar) {
        this.f6481e = bitmap;
        Bitmap bitmap2 = this.f6481e;
        dVar.getClass();
        this.f6480d = p276x2.b.B(bitmap2, dVar, p276x2.b.f38362f);
        this.f6482f = kVar;
        this.f6483g = 0;
        this.f6484h = 0;
    }

    @Override // Z2.b
    public final int D() {
        return p095h3.b.d(this.f6481e);
    }

    @Override // Z2.a, Z2.b
    public final k U() {
        return this.f6482f;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        p276x2.b bVar;
        synchronized (this) {
            bVar = this.f6480d;
            this.f6480d = null;
            this.f6481e = null;
        }
        if (bVar != null) {
            bVar.close();
        }
    }

    @Override // Z2.b, Z2.h
    public final int e() {
        int i3;
        if (this.f6483g % Opcodes.GETFIELD != 0 || (i3 = this.f6484h) == 5 || i3 == 7) {
            Bitmap bitmap = this.f6481e;
            if (bitmap == null) {
                return 0;
            }
            return bitmap.getHeight();
        }
        Bitmap bitmap2 = this.f6481e;
        if (bitmap2 == null) {
            return 0;
        }
        return bitmap2.getWidth();
    }

    public final void finalize() throws Throwable {
        boolean z10;
        synchronized (this) {
            z10 = this.f6480d == null;
        }
        if (z10) {
            return;
        }
        p252u2.a.v("DefaultCloseableStaticBitmap", "finalize: %s %x still open.", e.class.getSimpleName(), Integer.valueOf(System.identityHashCode(this)));
        try {
            close();
        } finally {
            super.finalize();
        }
    }

    @Override // Z2.b, Z2.h
    public final int getHeight() {
        int i3;
        if (this.f6483g % Opcodes.GETFIELD != 0 || (i3 = this.f6484h) == 5 || i3 == 7) {
            Bitmap bitmap = this.f6481e;
            if (bitmap == null) {
                return 0;
            }
            return bitmap.getWidth();
        }
        Bitmap bitmap2 = this.f6481e;
        if (bitmap2 == null) {
            return 0;
        }
        return bitmap2.getHeight();
    }

    public e(p276x2.b bVar, k kVar, int i3, int i10) {
        p276x2.b bVarD = bVar.d();
        bVarD.getClass();
        this.f6480d = bVarD;
        this.f6481e = (Bitmap) bVarD.n();
        this.f6482f = kVar;
        this.f6483g = i3;
        this.f6484h = i10;
    }
}
