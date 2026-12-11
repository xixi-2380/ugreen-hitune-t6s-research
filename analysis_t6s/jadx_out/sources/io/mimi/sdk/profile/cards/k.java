package io.mimi.sdk.profile.cards;

import io.mimi.sdk.profile.processing.PresetType;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f31758a;

    static {
        int[] iArr = new int[PresetType.values().length];
        try {
            iArr[PresetType.SOFTER.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[PresetType.RECOMMENDED.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[PresetType.RICHER.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f31758a = iArr;
    }
}
