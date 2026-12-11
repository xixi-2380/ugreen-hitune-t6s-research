package P7;

import androidx.compose.foundation.text.o;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends com.facebook.imagepipeline.nativecode.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f4104b;

    public b(String str) {
        this.f4104b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && h.b(this.f4104b, ((b) obj).f4104b);
    }

    public final int hashCode() {
        return this.f4104b.hashCode();
    }

    public final String toString() {
        return o.C("UriString(uri=", this.f4104b, ")");
    }
}
