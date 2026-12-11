package io.mimi.sdk.core.internal.api.resolution.cache;

import androidx.appcompat.widget.d1;
import kotlin.jvm.internal.h;
import okhttp3.HttpUrl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f31364a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f31365b;

    public a(HttpUrl httpUrl, long j) {
        this.f31364a = httpUrl;
        this.f31365b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return h.b(this.f31364a, aVar.f31364a) && this.f31365b == aVar.f31365b;
    }

    public final int hashCode() {
        Object obj = this.f31364a;
        return Long.hashCode(this.f31365b) + ((obj == null ? 0 : obj.hashCode()) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("CacheEntry(value=");
        sb2.append(this.f31364a);
        sb2.append(", expiryInstantMillis=");
        return d1.s(sb2, this.f31365b, ')');
    }
}
