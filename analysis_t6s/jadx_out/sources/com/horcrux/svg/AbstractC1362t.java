package com.horcrux.svg;

import com.facebook.react.common.assets.ReactFontManager;
import com.google.protobuf.DescriptorProtos;

/* JADX INFO: renamed from: com.horcrux.svg.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1362t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final TextProperties$FontWeight[] f22447a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int[] f22448b;

    static {
        TextProperties$FontWeight textProperties$FontWeight = TextProperties$FontWeight.w100;
        TextProperties$FontWeight textProperties$FontWeight2 = TextProperties$FontWeight.w200;
        TextProperties$FontWeight textProperties$FontWeight3 = TextProperties$FontWeight.w300;
        TextProperties$FontWeight textProperties$FontWeight4 = TextProperties$FontWeight.Normal;
        TextProperties$FontWeight textProperties$FontWeight5 = TextProperties$FontWeight.w500;
        TextProperties$FontWeight textProperties$FontWeight6 = TextProperties$FontWeight.w600;
        TextProperties$FontWeight textProperties$FontWeight7 = TextProperties$FontWeight.Bold;
        TextProperties$FontWeight textProperties$FontWeight8 = TextProperties$FontWeight.w800;
        TextProperties$FontWeight textProperties$FontWeight9 = TextProperties$FontWeight.w900;
        f22447a = new TextProperties$FontWeight[]{textProperties$FontWeight, textProperties$FontWeight, textProperties$FontWeight2, textProperties$FontWeight3, textProperties$FontWeight4, textProperties$FontWeight5, textProperties$FontWeight6, textProperties$FontWeight7, textProperties$FontWeight8, textProperties$FontWeight9, textProperties$FontWeight9};
        f22448b = new int[]{400, ReactFontManager.TypefaceStyle.BOLD, 100, 200, 300, 400, 500, 600, ReactFontManager.TypefaceStyle.BOLD, 800, DescriptorProtos.Edition.EDITION_LEGACY_VALUE};
    }
}
