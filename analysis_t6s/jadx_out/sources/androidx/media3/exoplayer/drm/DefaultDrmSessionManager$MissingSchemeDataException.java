package androidx.media3.exoplayer.drm;

import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class DefaultDrmSessionManager$MissingSchemeDataException extends Exception {
    private DefaultDrmSessionManager$MissingSchemeDataException(UUID uuid) {
        super("Media does not support uuid: " + uuid);
    }
}
