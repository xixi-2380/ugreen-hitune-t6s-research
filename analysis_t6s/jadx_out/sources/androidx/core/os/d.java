package androidx.core.os;

import android.os.LocaleList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LocaleList f12678a;

    public d(LocaleList localeList) {
        this.f12678a = localeList;
    }

    public final boolean equals(Object obj) {
        return this.f12678a.equals(((d) obj).f12678a);
    }

    public final int hashCode() {
        return this.f12678a.hashCode();
    }

    public final String toString() {
        return this.f12678a.toString();
    }
}
