package androidx.compose.material3;

import kotlin.Result;
import kotlinx.coroutines.C2122k;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class W2 implements V2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C2122k f10060a;

    public W2(C2122k c2122k) {
        this.f10060a = c2122k;
    }

    public final void a() {
        C2122k c2122k = this.f10060a;
        if (c2122k.w()) {
            c2122k.resumeWith(Result.m708constructorimpl(SnackbarResult.Dismissed));
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && W2.class == obj.getClass() && this.f10060a.equals(((W2) obj).f10060a);
    }

    public final int hashCode() {
        throw null;
    }
}
