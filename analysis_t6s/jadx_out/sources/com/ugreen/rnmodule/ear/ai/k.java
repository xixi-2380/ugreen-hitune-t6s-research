package com.ugreen.rnmodule.ear.ai;

import androidx.appcompat.widget.d1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class k extends r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f29498a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f29499b;
    public final long c;

    public k(String filePath, long j, long j2) {
        kotlin.jvm.internal.h.g(filePath, "filePath");
        this.f29498a = filePath;
        this.f29499b = j;
        this.c = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return kotlin.jvm.internal.h.b(this.f29498a, kVar.f29498a) && this.f29499b == kVar.f29499b && this.c == kVar.c;
    }

    public final int hashCode() {
        return d1.d(d1.d(this.f29498a.hashCode() * 31, 31, this.f29499b), 31, this.c);
    }

    public final String toString() {
        return "RecordComplete(filePath=" + this.f29498a + ", fileSize=" + this.f29499b + ", fileDuration=" + this.c + ", providerFileId=null)";
    }
}
