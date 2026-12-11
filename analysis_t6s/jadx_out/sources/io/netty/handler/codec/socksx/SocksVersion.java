package io.netty.handler.codec.socksx;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public enum SocksVersion {
    SOCKS4a((byte) 4),
    SOCKS5((byte) 5),
    UNKNOWN((byte) -1);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte f32668b;

    SocksVersion(byte b10) {
        this.f32668b = b10;
    }

    public byte byteValue() {
        return this.f32668b;
    }

    public static SocksVersion valueOf(byte b10) {
        SocksVersion socksVersion = SOCKS4a;
        if (b10 == socksVersion.byteValue()) {
            return socksVersion;
        }
        SocksVersion socksVersion2 = SOCKS5;
        return b10 == socksVersion2.byteValue() ? socksVersion2 : UNKNOWN;
    }
}
