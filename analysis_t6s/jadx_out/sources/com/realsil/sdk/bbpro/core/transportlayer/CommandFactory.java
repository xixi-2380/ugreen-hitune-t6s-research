package com.realsil.sdk.bbpro.core.transportlayer;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class CommandFactory {
    public static Command fromCommandId(int i3) {
        return new Command.Builder().writeType(2).packet(i3, null).build();
    }

    public static Command fromCommandIdWithParameters(int i3, byte[] bArr) {
        return new Command.Builder().writeType(2).packet(i3, bArr).build();
    }
}
