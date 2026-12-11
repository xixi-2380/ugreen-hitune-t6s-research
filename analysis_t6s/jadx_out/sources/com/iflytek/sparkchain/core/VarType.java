package com.iflytek.sparkchain.core;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public enum VarType implements Const {
    STRING(0),
    INT(1),
    DOUBLE(2),
    BOOL(3),
    UNKNOWN(-1);


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f22561a;

    VarType(int i3) {
        this.f22561a = i3;
    }

    public static VarType valueOf(int i3) {
        if (i3 == 0) {
            return STRING;
        }
        if (i3 == 1) {
            return INT;
        }
        if (i3 == 2) {
            return DOUBLE;
        }
        if (i3 == 3) {
            return BOOL;
        }
        if (i3 == -1) {
            return UNKNOWN;
        }
        throw new IllegalArgumentException("type not supported");
    }

    @Override // com.iflytek.sparkchain.core.Const
    public int getValue() {
        return this.f22561a;
    }
}
