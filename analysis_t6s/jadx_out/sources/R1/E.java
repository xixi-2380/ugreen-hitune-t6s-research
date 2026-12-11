package R1;

import android.net.Uri;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class E implements r {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Set f4382b = Collections.unmodifiableSet(new HashSet(Arrays.asList("file", "content", "android.resource")));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f4383a;

    public E(D d10) {
        this.f4383a = d10;
    }

    @Override // R1.r
    public final boolean a(Object obj) {
        return f4382b.contains(((Uri) obj).getScheme());
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [R1.D, java.lang.Object] */
    @Override // R1.r
    public final q b(Object obj, int i3, int i10, N1.g gVar) {
        Uri uri = (Uri) obj;
        return new q(new p057e2.b(uri), this.f4383a.p(uri));
    }
}
