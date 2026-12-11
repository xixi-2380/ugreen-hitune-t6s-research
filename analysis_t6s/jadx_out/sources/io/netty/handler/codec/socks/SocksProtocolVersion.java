package io.netty.handler.codec.socks;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public enum SocksProtocolVersion {
    SOCKS4a((byte) 4),
    SOCKS5((byte) 5),
    UNKNOWN((byte) -1);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte f32666b;

    SocksProtocolVersion(byte b10) {
        this.f32666b = b10;
    }

    @Deprecated
    public static SocksProtocolVersion fromByte(byte b10) {
        return valueOf(b10);
    }

    public byte byteValue() {
        return this.f32666b;
    }

    public static SocksProtocolVersion valueOf(byte b10) {
        for (SocksProtocolVersion socksProtocolVersion : values()) {
            if (socksProtocolVersion.f32666b == b10) {
                return socksProtocolVersion;
            }
        }
        return UNKNOWN;
    }
}
