package com.ugreen.common.dbmigr;

import androidx.appcompat.widget.d1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f27565a;

    public b(int i3) {
        this.f27565a = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && this.f27565a == ((b) obj).f27565a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f27565a);
    }

    public final String toString() {
        return d1.m(this.f27565a, "BatchTranslationStats(translationsCreated=", ")");
    }
}
