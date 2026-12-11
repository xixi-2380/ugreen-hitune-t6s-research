package R1;

import android.net.Uri;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class F implements r {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Set f4384b = Collections.unmodifiableSet(new HashSet(Arrays.asList("http", "https")));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r f4385a;

    public F(r rVar) {
        this.f4385a = rVar;
    }

    @Override // R1.r
    public final boolean a(Object obj) {
        return f4384b.contains(((Uri) obj).getScheme());
    }

    @Override // R1.r
    public final q b(Object obj, int i3, int i10, N1.g gVar) {
        return this.f4385a.b(new h(((Uri) obj).toString()), i3, i10, gVar);
    }
}
