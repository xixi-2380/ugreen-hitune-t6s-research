package io.netty.handler.codec.haproxy;

import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public enum HAProxyCommand {
    LOCAL((byte) 0),
    PROXY((byte) 1);

    private static final byte COMMAND_MASK = 15;
    private final byte byteValue;

    HAProxyCommand(byte b10) {
        this.byteValue = b10;
    }

    public byte byteValue() {
        return this.byteValue;
    }

    public static HAProxyCommand valueOf(byte b10) {
        int i3 = b10 & 15;
        byte b11 = (byte) i3;
        if (b11 == 0) {
            return LOCAL;
        }
        if (b11 == 1) {
            return PROXY;
        }
        throw new IllegalArgumentException(B.b(i3, "unknown command: "));
    }
}
