package com.google.android.exoplayer2.drm;

import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class DefaultDrmSessionManager$MissingSchemeDataException extends Exception {
    private DefaultDrmSessionManager$MissingSchemeDataException(UUID uuid) {
        String strValueOf = String.valueOf(uuid);
        StringBuilder sb2 = new StringBuilder(strValueOf.length() + 29);
        sb2.append("Media does not support uuid: ");
        sb2.append(strValueOf);
        super(sb2.toString());
    }
}
