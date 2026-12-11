package com.ugreen.device.manager;

import androidx.compose.foundation.text.o;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class h extends i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f28187a;

    public h(String str) {
        this.f28187a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof h) && kotlin.jvm.internal.h.b(this.f28187a, ((h) obj).f28187a);
    }

    public final int hashCode() {
        return this.f28187a.hashCode();
    }

    public final String toString() {
        return o.C("Error(errorMessage=", this.f28187a, ")");
    }
}
