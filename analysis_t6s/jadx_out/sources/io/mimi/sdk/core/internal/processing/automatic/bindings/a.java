package io.mimi.sdk.core.internal.processing.automatic.bindings;

import io.mimi.proto.v1.MimiProto;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f31443a;

    static {
        int[] iArr = new int[MimiProto.Preset.PayloadCase.values().length];
        try {
            iArr[MimiProto.Preset.PayloadCase.DEFINED_PRESET.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[MimiProto.Preset.PayloadCase.DEFAULT_PRESET.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[MimiProto.Preset.PayloadCase.PAYLOAD_NOT_SET.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f31443a = iArr;
    }
}
