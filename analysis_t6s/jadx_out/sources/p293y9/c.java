package p293y9;

import androidx.media3.common.d;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f39382a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f39383b;

    public c(int i3, String imageUrl) {
        h.g(imageUrl, "imageUrl");
        this.f39382a = i3;
        this.f39383b = imageUrl;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f39382a == cVar.f39382a && h.b(this.f39383b, cVar.f39383b);
    }

    public final int hashCode() {
        return this.f39383b.hashCode() + (Integer.hashCode(this.f39382a) * 31);
    }

    public final String toString() {
        return d.g("WhiteNoiseImage(imageType=", this.f39382a, ", imageUrl=", this.f39383b, ")");
    }
}
