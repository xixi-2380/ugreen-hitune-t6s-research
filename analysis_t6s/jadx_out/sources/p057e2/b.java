package p057e2;

import N1.d;
import androidx.compose.foundation.text.o;
import java.security.MessageDigest;
import p071f2.f;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class b implements d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f30197b;

    public b(Object obj) {
        f.c(obj, "Argument must not be null");
        this.f30197b = obj;
    }

    @Override // N1.d
    public final void b(MessageDigest messageDigest) {
        messageDigest.update(this.f30197b.toString().getBytes(d.f3511a));
    }

    @Override // N1.d
    public final boolean equals(Object obj) {
        if (obj instanceof b) {
            return this.f30197b.equals(((b) obj).f30197b);
        }
        return false;
    }

    @Override // N1.d
    public final int hashCode() {
        return this.f30197b.hashCode();
    }

    public final String toString() {
        return o.r(new StringBuilder("ObjectKey{object="), this.f30197b, '}');
    }
}
