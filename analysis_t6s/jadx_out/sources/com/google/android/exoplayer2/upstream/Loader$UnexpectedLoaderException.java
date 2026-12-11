package com.google.android.exoplayer2.upstream;

import com.google.android.exoplayer2.AbstractC1141j;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class Loader$UnexpectedLoaderException extends IOException {
    public Loader$UnexpectedLoaderException(Throwable th) {
        String simpleName = th.getClass().getSimpleName();
        String message = th.getMessage();
        StringBuilder sb2 = new StringBuilder(AbstractC1141j.b(simpleName.length() + 13, message));
        sb2.append("Unexpected ");
        sb2.append(simpleName);
        sb2.append(": ");
        sb2.append(message);
        super(sb2.toString(), th);
    }
}
