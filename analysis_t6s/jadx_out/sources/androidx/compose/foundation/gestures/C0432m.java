package androidx.compose.foundation.gestures;

import kotlinx.coroutines.C2122k;

/* JADX INFO: renamed from: androidx.compose.foundation.gestures.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0432m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p051dc.a f8535a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C2122k f8536b;

    public C0432m(p051dc.a aVar, C2122k c2122k) {
        this.f8535a = aVar;
        this.f8536b = c2122k;
    }

    public final String toString() {
        C2122k c2122k = this.f8536b;
        if (c2122k.f35324e.get(kotlinx.coroutines.A.f35035b) != null) {
            throw new ClassCastException();
        }
        StringBuilder sb2 = new StringBuilder("Request@");
        int iHashCode = hashCode();
        F0.a.l(16);
        String string = Integer.toString(iHashCode, 16);
        kotlin.jvm.internal.h.f(string, "toString(this, checkRadix(radix))");
        sb2.append(string);
        sb2.append("(currentBounds()=");
        sb2.append(this.f8535a.invoke());
        sb2.append(", continuation=");
        sb2.append(c2122k);
        sb2.append(')');
        return sb2.toString();
    }
}
