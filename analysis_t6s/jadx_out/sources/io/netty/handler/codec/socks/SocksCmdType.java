package io.netty.handler.codec.socks;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public enum SocksCmdType {
    CONNECT((byte) 1),
    BIND((byte) 2),
    UDP((byte) 3),
    UNKNOWN((byte) -1);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte f32665b;

    SocksCmdType(byte b10) {
        this.f32665b = b10;
    }

    @Deprecated
    public static SocksCmdType fromByte(byte b10) {
        return valueOf(b10);
    }

    public byte byteValue() {
        return this.f32665b;
    }

    public static SocksCmdType valueOf(byte b10) {
        for (SocksCmdType socksCmdType : values()) {
            if (socksCmdType.f32665b == b10) {
                return socksCmdType;
            }
        }
        return UNKNOWN;
    }
}
