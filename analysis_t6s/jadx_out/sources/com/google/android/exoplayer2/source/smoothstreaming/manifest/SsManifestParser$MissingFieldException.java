package com.google.android.exoplayer2.source.smoothstreaming.manifest;

import com.google.android.exoplayer2.ParserException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class SsManifestParser$MissingFieldException extends ParserException {
    /* JADX WARN: Illegal instructions before constructor call */
    public SsManifestParser$MissingFieldException(String str) {
        String strValueOf = String.valueOf(str);
        super(strValueOf.length() != 0 ? "Missing required field: ".concat(strValueOf) : new String("Missing required field: "), null, true, 4);
    }
}
