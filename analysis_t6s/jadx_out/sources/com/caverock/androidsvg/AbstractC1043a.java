package com.caverock.androidsvg;

/* JADX INFO: renamed from: com.caverock.androidsvg.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC1043a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f19746a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int[] f19747b;

    static {
        int[] iArr = new int[CSSParser$PseudoClassIdents.values().length];
        f19747b = iArr;
        try {
            iArr[CSSParser$PseudoClassIdents.first_child.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f19747b[CSSParser$PseudoClassIdents.last_child.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f19747b[CSSParser$PseudoClassIdents.only_child.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            f19747b[CSSParser$PseudoClassIdents.first_of_type.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            f19747b[CSSParser$PseudoClassIdents.last_of_type.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            f19747b[CSSParser$PseudoClassIdents.only_of_type.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            f19747b[CSSParser$PseudoClassIdents.root.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            f19747b[CSSParser$PseudoClassIdents.empty.ordinal()] = 8;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            f19747b[CSSParser$PseudoClassIdents.nth_child.ordinal()] = 9;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            f19747b[CSSParser$PseudoClassIdents.nth_last_child.ordinal()] = 10;
        } catch (NoSuchFieldError unused10) {
        }
        try {
            f19747b[CSSParser$PseudoClassIdents.nth_of_type.ordinal()] = 11;
        } catch (NoSuchFieldError unused11) {
        }
        try {
            f19747b[CSSParser$PseudoClassIdents.nth_last_of_type.ordinal()] = 12;
        } catch (NoSuchFieldError unused12) {
        }
        try {
            f19747b[CSSParser$PseudoClassIdents.not.ordinal()] = 13;
        } catch (NoSuchFieldError unused13) {
        }
        try {
            f19747b[CSSParser$PseudoClassIdents.target.ordinal()] = 14;
        } catch (NoSuchFieldError unused14) {
        }
        try {
            f19747b[CSSParser$PseudoClassIdents.lang.ordinal()] = 15;
        } catch (NoSuchFieldError unused15) {
        }
        try {
            f19747b[CSSParser$PseudoClassIdents.link.ordinal()] = 16;
        } catch (NoSuchFieldError unused16) {
        }
        try {
            f19747b[CSSParser$PseudoClassIdents.visited.ordinal()] = 17;
        } catch (NoSuchFieldError unused17) {
        }
        try {
            f19747b[CSSParser$PseudoClassIdents.hover.ordinal()] = 18;
        } catch (NoSuchFieldError unused18) {
        }
        try {
            f19747b[CSSParser$PseudoClassIdents.active.ordinal()] = 19;
        } catch (NoSuchFieldError unused19) {
        }
        try {
            f19747b[CSSParser$PseudoClassIdents.focus.ordinal()] = 20;
        } catch (NoSuchFieldError unused20) {
        }
        try {
            f19747b[CSSParser$PseudoClassIdents.enabled.ordinal()] = 21;
        } catch (NoSuchFieldError unused21) {
        }
        try {
            f19747b[CSSParser$PseudoClassIdents.disabled.ordinal()] = 22;
        } catch (NoSuchFieldError unused22) {
        }
        try {
            f19747b[CSSParser$PseudoClassIdents.checked.ordinal()] = 23;
        } catch (NoSuchFieldError unused23) {
        }
        try {
            f19747b[CSSParser$PseudoClassIdents.indeterminate.ordinal()] = 24;
        } catch (NoSuchFieldError unused24) {
        }
        int[] iArr2 = new int[CSSParser$AttribOp.values().length];
        f19746a = iArr2;
        try {
            iArr2[CSSParser$AttribOp.EQUALS.ordinal()] = 1;
        } catch (NoSuchFieldError unused25) {
        }
        try {
            f19746a[CSSParser$AttribOp.INCLUDES.ordinal()] = 2;
        } catch (NoSuchFieldError unused26) {
        }
        try {
            f19746a[CSSParser$AttribOp.DASHMATCH.ordinal()] = 3;
        } catch (NoSuchFieldError unused27) {
        }
    }
}
