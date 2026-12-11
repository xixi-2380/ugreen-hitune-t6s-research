package org.apache.commons.text;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class i extends h {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ TextStringBuilder f36527i;

    public i(TextStringBuilder textStringBuilder) {
        this.f36527i = textStringBuilder;
    }

    @Override // org.apache.commons.text.h
    public final List f(char[] cArr, int i3) {
        if (cArr != null) {
            return super.f(cArr, i3);
        }
        TextStringBuilder textStringBuilder = this.f36527i;
        return super.f(textStringBuilder.getBuffer(), textStringBuilder.size());
    }
}
