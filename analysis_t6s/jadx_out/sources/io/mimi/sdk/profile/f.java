package io.mimi.sdk.profile;

import androidx.appcompat.widget.d1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class f extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f31765a;

    public f(boolean z10) {
        this.f31765a = z10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof f) && this.f31765a == ((f) obj).f31765a;
    }

    public final int hashCode() {
        boolean z10 = this.f31765a;
        if (z10) {
            return 1;
        }
        return z10 ? 1 : 0;
    }

    public final String toString() {
        return d1.u(new StringBuilder("Personalization(isIntroductionScreenShown="), this.f31765a, ')');
    }
}
