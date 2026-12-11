package coil.fetch;

import android.graphics.drawable.Drawable;
import androidx.appcompat.widget.d1;
import coil.decode.DataSource;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class e extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Drawable f14297a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f14298b;
    public final DataSource c;

    public e(Drawable drawable, boolean z10, DataSource dataSource) {
        this.f14297a = drawable;
        this.f14298b = z10;
        this.c = dataSource;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return kotlin.jvm.internal.h.b(this.f14297a, eVar.f14297a) && this.f14298b == eVar.f14298b && this.c == eVar.c;
    }

    public final int hashCode() {
        return this.c.hashCode() + d1.e(this.f14297a.hashCode() * 31, 31, this.f14298b);
    }
}
