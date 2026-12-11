package io.netty.handler.codec.socks;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public enum SocksAddressType {
    IPv4((byte) 1),
    DOMAIN((byte) 3),
    IPv6((byte) 4),
    UNKNOWN((byte) -1);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte f32661b;

    SocksAddressType(byte b10) {
        this.f32661b = b10;
    }

    @Deprecated
    public static SocksAddressType fromByte(byte b10) {
        return valueOf(b10);
    }

    public byte byteValue() {
        return this.f32661b;
    }

    public static SocksAddressType valueOf(byte b10) {
        for (SocksAddressType socksAddressType : values()) {
            if (socksAddressType.f32661b == b10) {
                return socksAddressType;
            }
        }
        return UNKNOWN;
    }
}
