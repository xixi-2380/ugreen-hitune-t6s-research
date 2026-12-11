package coil.request;

import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class e extends k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Drawable f14359a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j f14360b;
    public final Throwable c;

    public e(Drawable drawable, j jVar, Throwable th) {
        this.f14359a = drawable;
        this.f14360b = jVar;
        this.c = th;
    }

    @Override // coil.request.k
    public final Drawable a() {
        return this.f14359a;
    }

    @Override // coil.request.k
    public final j b() {
        return this.f14360b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return kotlin.jvm.internal.h.b(this.f14359a, eVar.f14359a) && kotlin.jvm.internal.h.b(this.f14360b, eVar.f14360b) && kotlin.jvm.internal.h.b(this.c, eVar.c);
    }

    public final int hashCode() {
        Drawable drawable = this.f14359a;
        return this.c.hashCode() + ((this.f14360b.hashCode() + ((drawable != null ? drawable.hashCode() : 0) * 31)) * 31);
    }
}
