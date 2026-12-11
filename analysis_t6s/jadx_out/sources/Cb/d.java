package Cb;

import androidx.compose.foundation.text.o;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f712a;

    public d(String str) {
        this.f712a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d) && kotlin.jvm.internal.h.b(this.f712a, ((d) obj).f712a);
    }

    public final int hashCode() {
        return this.f712a.hashCode();
    }

    public final String toString() {
        return o.t(new StringBuilder("FinishTestFlow(jsonExtra="), this.f712a, ')');
    }
}
