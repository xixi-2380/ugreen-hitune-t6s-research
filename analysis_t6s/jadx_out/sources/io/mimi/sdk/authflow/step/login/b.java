package io.mimi.sdk.authflow.step.login;

import androidx.appcompat.widget.d1;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f31244a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f31245b;
    public final boolean c;

    public b(String str, String str2, boolean z10) {
        this.f31244a = str;
        this.f31245b = str2;
        this.c = z10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return h.b(this.f31244a, bVar.f31244a) && h.b(this.f31245b, bVar.f31245b) && this.c == bVar.c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r1v6, types: [int] */
    public final int hashCode() {
        String str = this.f31244a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f31245b;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        boolean z10 = this.c;
        ?? r3 = z10;
        if (z10) {
            r3 = 1;
        }
        return iHashCode2 + r3;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("LoginStepData(user=");
        sb2.append(this.f31244a);
        sb2.append(", password=");
        sb2.append(this.f31245b);
        sb2.append(", openedFromSignUp=");
        return d1.u(sb2, this.c, ')');
    }
}
