package io.netty.handler.codec.haproxy;

import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public enum HAProxyProtocolVersion {
    V1((byte) 16),
    V2((byte) 32);

    private static final byte VERSION_MASK = -16;
    private final byte byteValue;

    HAProxyProtocolVersion(byte b10) {
        this.byteValue = b10;
    }

    public byte byteValue() {
        return this.byteValue;
    }

    public static HAProxyProtocolVersion valueOf(byte b10) {
        int i3 = b10 & (-16);
        byte b11 = (byte) i3;
        if (b11 == 16) {
            return V1;
        }
        if (b11 == 32) {
            return V2;
        }
        throw new IllegalArgumentException(B.b(i3, "unknown version: "));
    }
}
