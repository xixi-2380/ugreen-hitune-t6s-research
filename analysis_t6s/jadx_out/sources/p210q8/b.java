package p210q8;

import D0.c;
import com.topstep.fitcloud.sdk.v2.dfu.FcDfuManager$DfuState;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FcDfuManager$DfuState f37430a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f37431b;

    public b(FcDfuManager$DfuState state, int i3) {
        h.g(state, "state");
        this.f37430a = state;
        this.f37431b = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f37430a == bVar.f37430a && this.f37431b == bVar.f37431b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f37431b) + (this.f37430a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("StateProgress(state=");
        sb2.append(this.f37430a);
        sb2.append(", progress=");
        return c.m(sb2, this.f37431b, ')');
    }
}
