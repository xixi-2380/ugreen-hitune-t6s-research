package coil.fetch;

import android.net.Uri;
import coil.request.m;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class j implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Lazy f14300a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Lazy f14301b;
    public final boolean c;

    public j(Lazy lazy, Lazy lazy2, boolean z10) {
        this.f14300a = lazy;
        this.f14301b = lazy2;
        this.c = z10;
    }

    @Override // coil.fetch.g
    public final h a(Object obj, m mVar) {
        Uri uri = (Uri) obj;
        if (!kotlin.jvm.internal.h.b(uri.getScheme(), "http") && !kotlin.jvm.internal.h.b(uri.getScheme(), "https")) {
            return null;
        }
        return new k(uri.toString(), mVar, this.f14300a, this.f14301b, this.c);
    }
}
