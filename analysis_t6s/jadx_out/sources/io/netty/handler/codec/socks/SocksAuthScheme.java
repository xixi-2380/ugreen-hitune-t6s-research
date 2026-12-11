package io.netty.handler.codec.socks;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public enum SocksAuthScheme {
    NO_AUTH((byte) 0),
    AUTH_GSSAPI((byte) 1),
    AUTH_PASSWORD((byte) 2),
    UNKNOWN((byte) -1);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte f32662b;

    SocksAuthScheme(byte b10) {
        this.f32662b = b10;
    }

    @Deprecated
    public static SocksAuthScheme fromByte(byte b10) {
        return valueOf(b10);
    }

    public byte byteValue() {
        return this.f32662b;
    }

    public static SocksAuthScheme valueOf(byte b10) {
        for (SocksAuthScheme socksAuthScheme : values()) {
            if (socksAuthScheme.f32662b == b10) {
                return socksAuthScheme;
            }
        }
        return UNKNOWN;
    }
}
