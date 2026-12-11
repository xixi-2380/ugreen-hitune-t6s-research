package com.ugreen.common.dbmigr;

import androidx.appcompat.widget.d1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f27566a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f27567b;
    public long c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return kotlin.jvm.internal.h.b(this.f27566a, cVar.f27566a) && this.f27567b == cVar.f27567b && this.c == cVar.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + d1.d(this.f27566a.hashCode() * 31, 31, this.f27567b);
    }

    public final String toString() {
        return "RecordingResult(fileId=" + this.f27566a + ", recordId=" + this.f27567b + ", translateId=" + this.c + ")";
    }
}
