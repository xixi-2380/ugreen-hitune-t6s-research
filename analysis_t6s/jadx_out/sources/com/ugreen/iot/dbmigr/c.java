package com.ugreen.iot.dbmigr;

import androidx.compose.foundation.text.o;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f28386a;

    public c(String str) {
        this.f28386a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && h.b(this.f28386a, ((c) obj).f28386a);
    }

    public final int hashCode() {
        return this.f28386a.hashCode();
    }

    public final String toString() {
        return o.C("Failed(errorType=", this.f28386a, ")");
    }
}
