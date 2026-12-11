package io.netty.handler.codec.socks;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public enum SocksAuthStatus {
    SUCCESS((byte) 0),
    FAILURE((byte) -1);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte f32663b;

    SocksAuthStatus(byte b10) {
        this.f32663b = b10;
    }

    @Deprecated
    public static SocksAuthStatus fromByte(byte b10) {
        return valueOf(b10);
    }

    public byte byteValue() {
        return this.f32663b;
    }

    public static SocksAuthStatus valueOf(byte b10) {
        for (SocksAuthStatus socksAuthStatus : values()) {
            if (socksAuthStatus.f32663b == b10) {
                return socksAuthStatus;
            }
        }
        return FAILURE;
    }
}
