package X1;

import android.content.Context;
import android.graphics.Bitmap;
import com.bumptech.glide.load.engine.A;
import com.bumptech.glide.load.resource.bitmap.C1042d;
import java.security.MessageDigest;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class e implements N1.j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final N1.j f5611b;

    public e(N1.j jVar) {
        p071f2.f.c(jVar, "Argument must not be null");
        this.f5611b = jVar;
    }

    @Override // N1.j
    public final A a(Context context, A a2, int i3, int i10) {
        d dVar = (d) a2.get();
        A c1042d = new C1042d(((h) dVar.f5603a.f5602b).f5626l, com.bumptech.glide.b.a(context).f19254a);
        N1.j jVar = this.f5611b;
        A a10 = jVar.a(context, c1042d, i3, i10);
        if (!c1042d.equals(a10)) {
            c1042d.recycle();
        }
        ((h) dVar.f5603a.f5602b).c(jVar, (Bitmap) a10.get());
        return a2;
    }

    @Override // N1.d
    public final void b(MessageDigest messageDigest) {
        this.f5611b.b(messageDigest);
    }

    @Override // N1.d
    public final boolean equals(Object obj) {
        if (obj instanceof e) {
            return this.f5611b.equals(((e) obj).f5611b);
        }
        return false;
    }

    @Override // N1.d
    public final int hashCode() {
        return this.f5611b.hashCode();
    }
}
