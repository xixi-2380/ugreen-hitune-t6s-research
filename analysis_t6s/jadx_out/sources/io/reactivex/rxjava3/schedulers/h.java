package io.reactivex.rxjava3.schedulers;

import androidx.compose.foundation.text.o;
import java.util.Objects;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f33113a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f33114b;
    public final TimeUnit c;

    public h(long j, TimeUnit timeUnit, Object obj) {
        Objects.requireNonNull(obj, "value is null");
        this.f33113a = obj;
        this.f33114b = j;
        Objects.requireNonNull(timeUnit, "unit is null");
        this.c = timeUnit;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof h) {
            h hVar = (h) obj;
            if (Objects.equals(this.f33113a, hVar.f33113a) && this.f33114b == hVar.f33114b && Objects.equals(this.c, hVar.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.f33113a.hashCode() * 31;
        long j = this.f33114b;
        return this.c.hashCode() + ((iHashCode + ((int) (j ^ (j >>> 31)))) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Timed[time=");
        sb2.append(this.f33114b);
        sb2.append(", unit=");
        sb2.append(this.c);
        sb2.append(", value=");
        return o.s(sb2, this.f33113a, "]");
    }
}
