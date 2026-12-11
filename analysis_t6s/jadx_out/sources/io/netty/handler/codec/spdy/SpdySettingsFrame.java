package io.netty.handler.codec.spdy;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public interface SpdySettingsFrame extends SpdyFrame {
    public static final int SETTINGS_CLIENT_CERTIFICATE_VECTOR_SIZE = 8;
    public static final int SETTINGS_CURRENT_CWND = 5;
    public static final int SETTINGS_DOWNLOAD_BANDWIDTH = 2;
    public static final int SETTINGS_DOWNLOAD_RETRANS_RATE = 6;
    public static final int SETTINGS_INITIAL_WINDOW_SIZE = 7;
    public static final int SETTINGS_MAX_CONCURRENT_STREAMS = 4;
    public static final int SETTINGS_MINOR_VERSION = 0;
    public static final int SETTINGS_ROUND_TRIP_TIME = 3;
    public static final int SETTINGS_UPLOAD_BANDWIDTH = 1;

    boolean clearPreviouslyPersistedSettings();

    int getValue(int i3);

    Set<Integer> ids();

    boolean isPersistValue(int i3);

    boolean isPersisted(int i3);

    boolean isSet(int i3);

    SpdySettingsFrame removeValue(int i3);

    SpdySettingsFrame setClearPreviouslyPersistedSettings(boolean z10);

    SpdySettingsFrame setPersistValue(int i3, boolean z10);

    SpdySettingsFrame setPersisted(int i3, boolean z10);

    SpdySettingsFrame setValue(int i3, int i10);

    SpdySettingsFrame setValue(int i3, int i10, boolean z10, boolean z11);
}
