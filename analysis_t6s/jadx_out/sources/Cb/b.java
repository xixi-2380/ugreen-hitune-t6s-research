package Cb;

import androidx.compose.foundation.text.o;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends p095h3.d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f710e;

    public b(String str) {
        this.f710e = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && kotlin.jvm.internal.h.b(this.f710e, ((b) obj).f710e);
    }

    public final int hashCode() {
        return this.f710e.hashCode();
    }

    public final String toString() {
        return o.t(new StringBuilder("ConfigurationFetchFailure(message="), this.f710e, ')');
    }
}
