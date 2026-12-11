package com.swmansion.rnscreens;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class X {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f26119a;

    static {
        int[] iArr = new int[SearchBarView$SearchBarAutoCapitalize.values().length];
        try {
            iArr[SearchBarView$SearchBarAutoCapitalize.NONE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[SearchBarView$SearchBarAutoCapitalize.WORDS.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[SearchBarView$SearchBarAutoCapitalize.SENTENCES.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[SearchBarView$SearchBarAutoCapitalize.CHARACTERS.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        f26119a = iArr;
    }
}
