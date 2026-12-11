package Xa;

import kotlin.jvm.internal.h;
import okhttp3.HttpUrl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HttpUrl f5766a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f5767b;

    public c(HttpUrl url, long j) {
        h.g(url, "url");
        this.f5766a = url;
        this.f5767b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof c) {
            c cVar = (c) obj;
            if (h.b(this.f5766a, cVar.f5766a)) {
                long j = cVar.f5767b;
                int i3 = kotlin.time.a.c;
                return this.f5767b == j;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.f5766a.hashCode() * 31;
        int i3 = kotlin.time.a.c;
        return Long.hashCode(this.f5767b) + iHashCode;
    }

    public final String toString() {
        return "BaseUrl(url=" + this.f5766a + ", timeToLiveInSeconds=" + ((Object) kotlin.time.a.h(this.f5767b)) + ')';
    }
}
