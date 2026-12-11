package com.realsil.sdk.bbpro.l;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class a {
    public static byte a(int i3, byte b10) {
        if (i3 != 256 && i3 != 257) {
            if (b10 == 2) {
                return (byte) 1;
            }
            if (b10 != 3) {
                return b10 != 4 ? (byte) 0 : (byte) 3;
            }
            return (byte) 2;
        }
        if (b10 == 1) {
            return (byte) 1;
        }
        if (b10 == 2) {
            return (byte) 2;
        }
        if (b10 != 3) {
            return b10 != 4 ? (byte) 0 : (byte) 4;
        }
        return (byte) 3;
    }

    public static byte b(int i3, byte b10) {
        if (i3 != 256 && i3 != 257) {
            if (b10 == 1) {
                return (byte) 2;
            }
            if (b10 != 2) {
                return b10 != 3 ? (byte) 1 : (byte) 4;
            }
            return (byte) 3;
        }
        if (b10 == 1) {
            return (byte) 1;
        }
        if (b10 == 2) {
            return (byte) 2;
        }
        if (b10 != 3) {
            return b10 != 4 ? (byte) 0 : (byte) 4;
        }
        return (byte) 3;
    }
}
