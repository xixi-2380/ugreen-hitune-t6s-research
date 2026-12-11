package org.apache.commons.lang3.time;

import java.util.TimeZone;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TimeZone f36473a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f36474b;

    public j(TimeZone timeZone, boolean z10) {
        this.f36473a = timeZone;
        this.f36474b = z10 ? timeZone.getDSTSavings() : 0;
    }
}
