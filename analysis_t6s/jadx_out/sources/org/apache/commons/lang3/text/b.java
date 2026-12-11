package org.apache.commons.lang3.text;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class b extends h {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ StrBuilder f36443i;

    public b(StrBuilder strBuilder) {
        this.f36443i = strBuilder;
    }

    @Override // org.apache.commons.lang3.text.h
    public final List f(char[] cArr, int i3) {
        if (cArr != null) {
            return super.f(cArr, i3);
        }
        StrBuilder strBuilder = this.f36443i;
        return super.f(strBuilder.buffer, strBuilder.size());
    }
}
