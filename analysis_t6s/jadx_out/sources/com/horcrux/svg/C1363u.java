package com.horcrux.svg;

import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.common.assets.ReactFontManager;
import com.facebook.react.uimanager.ViewProps;
import com.google.protobuf.DescriptorProtos;

/* JADX INFO: renamed from: com.horcrux.svg.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1363u {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final C1363u f22449p = new C1363u();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final double f22450a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f22451b;
    public final TextProperties$FontStyle c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ReadableMap f22452d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public TextProperties$FontWeight f22453e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f22454f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f22455g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f22456h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final TextProperties$FontVariantLigatures f22457i;
    public final TextProperties$TextAnchor j;
    public final TextProperties$TextDecoration k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final double f22458l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final double f22459m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final double f22460n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f22461o;

    public C1363u() {
        this.f22452d = null;
        this.f22451b = "";
        this.c = TextProperties$FontStyle.normal;
        this.f22453e = TextProperties$FontWeight.Normal;
        this.f22454f = 400;
        this.f22455g = "";
        this.f22456h = "";
        this.f22457i = TextProperties$FontVariantLigatures.normal;
        this.j = TextProperties$TextAnchor.start;
        this.k = TextProperties$TextDecoration.None;
        this.f22461o = false;
        this.f22458l = 0.0d;
        this.f22450a = 12.0d;
        this.f22459m = 0.0d;
        this.f22460n = 0.0d;
    }

    public static double b(ReadableMap readableMap, String str, double d10, double d11, double d12) {
        return readableMap.getType(str) == ReadableType.Number ? readableMap.getDouble(str) * d10 : F.c(d12, d10, d11, readableMap.getString(str));
    }

    public final void a(C1363u c1363u, double d10) {
        long jRound = Math.round(d10);
        if (jRound < 1 || jRound > 1000) {
            this.f22454f = c1363u.f22454f;
            this.f22453e = c1363u.f22453e;
        } else {
            int i3 = (int) jRound;
            this.f22454f = i3;
            this.f22453e = AbstractC1362t.f22447a[Math.round(i3 / 100.0f)];
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0057  */
    /* JADX WARN: Code duplicated, block: B:23:0x0061 A[PHI: r12
  0x0061: PHI (r12v55 int) = (r12v54 int), (r12v58 int) binds: [B:27:0x006b, B:21:0x005e] A[DONT_GENERATE, DONT_INLINE]] */
    public C1363u(ReadableMap readableMap, C1363u c1363u, double d10) {
        ReadableMap readableMap2;
        String string;
        String string2;
        TextProperties$FontVariantLigatures textProperties$FontVariantLigaturesValueOf;
        TextProperties$TextAnchor textProperties$TextAnchorValueOf;
        TextProperties$TextDecoration textProperties$TextDecoration;
        double d11;
        double dB;
        double dB2;
        double dB3;
        int i3;
        double d12 = c1363u.f22450a;
        if (readableMap.hasKey(ViewProps.FONT_SIZE)) {
            readableMap2 = readableMap;
            this.f22450a = b(readableMap, ViewProps.FONT_SIZE, 1.0d, d12, d12);
        } else {
            readableMap2 = readableMap;
            this.f22450a = d12;
        }
        if (readableMap2.hasKey(ViewProps.FONT_WEIGHT)) {
            if (readableMap2.getType(ViewProps.FONT_WEIGHT) == ReadableType.Number) {
                a(c1363u, readableMap2.getDouble(ViewProps.FONT_WEIGHT));
            } else {
                String string3 = readableMap2.getString(ViewProps.FONT_WEIGHT);
                if (TextProperties$FontWeight.hasEnum(string3)) {
                    TextProperties$FontWeight textProperties$FontWeight = TextProperties$FontWeight.get(string3);
                    TextProperties$FontWeight[] textProperties$FontWeightArr = AbstractC1362t.f22447a;
                    TextProperties$FontWeight textProperties$FontWeight2 = TextProperties$FontWeight.Bolder;
                    int i10 = ReactFontManager.TypefaceStyle.BOLD;
                    if (textProperties$FontWeight == textProperties$FontWeight2) {
                        i3 = c1363u.f22454f;
                        if (i3 < 350) {
                            i10 = 400;
                        } else if (i3 >= 550) {
                            i10 = DescriptorProtos.Edition.EDITION_LEGACY_VALUE;
                            if (i3 >= 900) {
                                i10 = i3;
                            }
                        }
                    } else if (textProperties$FontWeight == TextProperties$FontWeight.Lighter) {
                        i3 = c1363u.f22454f;
                        if (i3 < 100) {
                            i10 = i3;
                        } else if (i3 < 550) {
                            i10 = 100;
                        } else if (i3 < 750) {
                            i10 = 400;
                        }
                    } else {
                        i10 = AbstractC1362t.f22448b[textProperties$FontWeight.ordinal()];
                    }
                    this.f22454f = i10;
                    this.f22453e = AbstractC1362t.f22447a[Math.round(i10 / 100.0f)];
                } else if (string3 != null) {
                    a(c1363u, Double.parseDouble(string3));
                } else {
                    this.f22454f = c1363u.f22454f;
                    this.f22453e = c1363u.f22453e;
                }
            }
        } else {
            this.f22454f = c1363u.f22454f;
            this.f22453e = c1363u.f22453e;
        }
        this.f22452d = readableMap2.hasKey("fontData") ? readableMap2.getMap("fontData") : c1363u.f22452d;
        this.f22451b = readableMap2.hasKey(ViewProps.FONT_FAMILY) ? readableMap2.getString(ViewProps.FONT_FAMILY) : c1363u.f22451b;
        this.c = readableMap2.hasKey(ViewProps.FONT_STYLE) ? TextProperties$FontStyle.valueOf(readableMap2.getString(ViewProps.FONT_STYLE)) : c1363u.c;
        if (readableMap2.hasKey("fontFeatureSettings")) {
            string = readableMap2.getString("fontFeatureSettings");
        } else {
            string = c1363u.f22455g;
        }
        this.f22455g = string;
        if (readableMap2.hasKey("fontVariationSettings")) {
            string2 = readableMap2.getString("fontVariationSettings");
        } else {
            string2 = c1363u.f22456h;
        }
        this.f22456h = string2;
        if (readableMap2.hasKey("fontVariantLigatures")) {
            textProperties$FontVariantLigaturesValueOf = TextProperties$FontVariantLigatures.valueOf(readableMap2.getString("fontVariantLigatures"));
        } else {
            textProperties$FontVariantLigaturesValueOf = c1363u.f22457i;
        }
        this.f22457i = textProperties$FontVariantLigaturesValueOf;
        if (readableMap2.hasKey("textAnchor")) {
            textProperties$TextAnchorValueOf = TextProperties$TextAnchor.valueOf(readableMap2.getString("textAnchor"));
        } else {
            textProperties$TextAnchorValueOf = c1363u.j;
        }
        this.j = textProperties$TextAnchorValueOf;
        if (readableMap2.hasKey("textDecoration")) {
            textProperties$TextDecoration = TextProperties$TextDecoration.getEnum(readableMap2.getString("textDecoration"));
        } else {
            textProperties$TextDecoration = c1363u.k;
        }
        this.k = textProperties$TextDecoration;
        boolean zHasKey = readableMap2.hasKey("kerning");
        this.f22461o = zHasKey || c1363u.f22461o;
        if (zHasKey) {
            d11 = d10;
            dB = b(readableMap2, "kerning", d11, this.f22450a, 0.0d);
        } else {
            d11 = d10;
            dB = c1363u.f22458l;
        }
        this.f22458l = dB;
        if (readableMap2.hasKey("wordSpacing")) {
            dB2 = b(readableMap2, "wordSpacing", d11, this.f22450a, 0.0d);
        } else {
            dB2 = c1363u.f22459m;
        }
        this.f22459m = dB2;
        if (readableMap2.hasKey(ViewProps.LETTER_SPACING)) {
            dB3 = b(readableMap2, ViewProps.LETTER_SPACING, d11, this.f22450a, 0.0d);
        } else {
            dB3 = c1363u.f22460n;
        }
        this.f22460n = dB3;
    }
}
