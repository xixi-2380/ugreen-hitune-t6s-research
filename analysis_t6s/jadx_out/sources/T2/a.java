package T2;

import java.util.Arrays;
import kotlin.Lazy;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class a {
    public static final Lazy c = kotlin.d.b(new E9.a(4));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4810a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4811b;

    public a(int i3, int i10) {
        this.f4810a = i3;
        this.f4811b = i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!a.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        h.e(obj, "null cannot be cast to non-null type com.facebook.imagepipeline.common.BytesRange");
        a aVar = (a) obj;
        return this.f4810a == aVar.f4810a && this.f4811b == aVar.f4811b;
    }

    public final int hashCode() {
        return (this.f4810a * 31) + this.f4811b;
    }

    public final String toString() {
        return String.format(null, "%s-%s", Arrays.copyOf(new Object[]{p206q2.a.j(this.f4810a), p206q2.a.j(this.f4811b)}, 2));
    }
}
