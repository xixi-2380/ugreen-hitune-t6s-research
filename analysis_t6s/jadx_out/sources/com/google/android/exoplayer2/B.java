package com.google.android.exoplayer2;

import android.net.Uri;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Uri f20588a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f20589b;
    public final List c;

    public B(Uri uri, p078fc.b bVar, p058e3.a aVar) {
        List list = Collections.EMPTY_LIST;
        this.f20588a = uri;
        this.f20589b = list;
        this.c = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof B) || !this.f20588a.equals(((B) obj).f20588a)) {
            return false;
        }
        int i3 = C4.G.f575a;
        if (!C4.G.a(null, null) || !C4.G.a(null, null)) {
            return false;
        }
        List list = Collections.EMPTY_LIST;
        return list.equals(list) && list.equals(list);
    }

    public final int hashCode() {
        int iHashCode = this.f20588a.hashCode() * 923521;
        List list = Collections.EMPTY_LIST;
        return (list.hashCode() + ((list.hashCode() + iHashCode) * 961)) * 31;
    }
}
