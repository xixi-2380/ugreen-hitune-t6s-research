package p191p1;

import android.graphics.Bitmap;
import androidx.appcompat.widget.d1;
import java.util.Map;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Bitmap f36958a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f36959b;

    public c(Bitmap bitmap, Map map) {
        this.f36958a = bitmap;
        this.f36959b = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return h.b(this.f36958a, cVar.f36958a) && h.b(this.f36959b, cVar.f36959b);
    }

    public final int hashCode() {
        return this.f36959b.hashCode() + (this.f36958a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Value(bitmap=");
        sb2.append(this.f36958a);
        sb2.append(", extras=");
        return d1.t(sb2, this.f36959b, ')');
    }
}
