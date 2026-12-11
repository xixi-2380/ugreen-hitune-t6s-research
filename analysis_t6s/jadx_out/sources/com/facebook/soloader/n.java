package com.facebook.soloader;

import java.util.zip.ZipEntry;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class n extends x implements Comparable {
    public final ZipEntry c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f20434d;

    public n(String str, ZipEntry zipEntry, int i3) {
        super(str, String.valueOf(zipEntry.getCrc()));
        this.c = zipEntry;
        this.f20434d = i3;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.f20443a.compareTo(((n) obj).f20443a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && n.class == obj.getClass()) {
            n nVar = (n) obj;
            if (this.c.equals(nVar.c) && this.f20434d == nVar.f20434d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode() + (this.f20434d * 31);
    }
}
