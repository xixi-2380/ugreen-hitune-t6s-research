package com.caverock.androidsvg;

import android.graphics.Matrix;
import android.util.Log;
import android.util.Xml;
import androidx.appcompat.widget.d1;
import androidx.compose.runtime.P0;
import com.alibaba.fastjson.asm.Opcodes;
import com.aliyun.alink.linkkit.api.LinkKitErrorCode;
import com.jieli.lib.gif.GifError;
import com.luck.picture.lib.config.FileSizeUnit;
import com.yalantis.ucrop.view.CropImageView;
import io.netty.handler.codec.http2.Http2CodecUtil;
import io.netty.util.internal.StringUtil;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.parsers.SAXParserFactory;
import org.apache.commons.codec.binary.BaseNCodec;
import org.xml.sax.Attributes;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;
import org.xml.sax.XMLReader;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class I0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p0 f19662a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public U f19663b;
    public boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f19664d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f19665e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public SVGParser$SVGElem f19666f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public StringBuilder f19667g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f19668h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public StringBuilder f19669i;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:128:0x0297  */
    /* JADX WARN: Code duplicated, block: B:13:0x004d  */
    /* JADX WARN: Code duplicated, block: B:155:0x02de  */
    /* JADX WARN: Code duplicated, block: B:190:0x0346  */
    /* JADX WARN: Code duplicated, block: B:224:0x03a3  */
    /* JADX WARN: Code duplicated, block: B:283:0x046e  */
    public static void D(P p3, String str, String str2) {
        B bR;
        String strU;
        B bS;
        if (str2.length() == 0 || str2.equals("inherit")) {
            return;
        }
        int i3 = A0.f19633b[SVGParser$SVGAttr.fromString(str).ordinal()];
        C1070t c1070t = C1070t.f19818a;
        SVG$Style$FillRule sVG$Style$FillRule = null;
        B bS2 = null;
        SVG$Style$RenderQuality sVG$Style$RenderQuality = null;
        SVG$Style$VectorEffect sVG$Style$VectorEffect = null;
        SVG$Style$FillRule sVG$Style$FillRule2 = null;
        eVar = null;
        eVar = null;
        D1.e eVar = null;
        Boolean bool = null;
        SVG$Style$TextAnchor sVG$Style$TextAnchor = null;
        SVG$Style$TextDirection sVG$Style$TextDirection = null;
        SVG$Style$TextDecoration sVG$Style$TextDecoration = null;
        SVG$Style$FontStyle sVG$Style$FontStyle = null;
        String strSubstring = null;
        bArr = null;
        bArr = null;
        bArr = null;
        bArr = null;
        bArr = null;
        B[] bArr = null;
        SVG$Style$LineJoin sVG$Style$LineJoin = null;
        SVG$Style$LineCap sVG$Style$LineCap = null;
        try {
            switch (i3) {
                case 47:
                    Z zW = w(str2);
                    p3.f19699b = zW;
                    if (zW != null) {
                        p3.f19698a |= 1;
                    }
                    break;
                case 48:
                    if ("nonzero".equals(str2)) {
                        sVG$Style$FillRule = SVG$Style$FillRule.NonZero;
                    } else if ("evenodd".equals(str2)) {
                        sVG$Style$FillRule = SVG$Style$FillRule.EvenOdd;
                    }
                    p3.c = sVG$Style$FillRule;
                    if (sVG$Style$FillRule != null) {
                        p3.f19698a |= 2;
                    }
                    break;
                case 49:
                    Float fV = v(str2);
                    p3.f19700d = fV;
                    if (fV != null) {
                        p3.f19698a |= 4;
                    }
                    break;
                case 50:
                    Z zW2 = w(str2);
                    p3.f19701e = zW2;
                    if (zW2 != null) {
                        p3.f19698a |= 8;
                    }
                    break;
                case 51:
                    Float fV2 = v(str2);
                    p3.f19702f = fV2;
                    if (fV2 != null) {
                        p3.f19698a |= 16;
                    }
                    break;
                case 52:
                    p3.f19703g = s(str2);
                    p3.f19698a |= 32;
                    break;
                case 53:
                    if ("butt".equals(str2)) {
                        sVG$Style$LineCap = SVG$Style$LineCap.Butt;
                    } else if ("round".equals(str2)) {
                        sVG$Style$LineCap = SVG$Style$LineCap.Round;
                    } else if ("square".equals(str2)) {
                        sVG$Style$LineCap = SVG$Style$LineCap.Square;
                    }
                    p3.f19704h = sVG$Style$LineCap;
                    if (sVG$Style$LineCap != null) {
                        p3.f19698a |= 64;
                    }
                    break;
                case 54:
                    if ("miter".equals(str2)) {
                        sVG$Style$LineJoin = SVG$Style$LineJoin.Miter;
                    } else if ("round".equals(str2)) {
                        sVG$Style$LineJoin = SVG$Style$LineJoin.Round;
                    } else if ("bevel".equals(str2)) {
                        sVG$Style$LineJoin = SVG$Style$LineJoin.Bevel;
                    }
                    p3.f19705i = sVG$Style$LineJoin;
                    if (sVG$Style$LineJoin != null) {
                        p3.f19698a |= 128;
                    }
                    break;
                case 55:
                    p3.j = Float.valueOf(p(str2));
                    p3.f19698a |= 256;
                    break;
                case 56:
                    if (!"none".equals(str2)) {
                        G0 g3 = new G0(str2);
                        g3.y();
                        if (!g3.m() && (bR = g3.r()) != null && !bR.g()) {
                            float f10 = bR.f19634a;
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(bR);
                            while (true) {
                                if (!g3.m()) {
                                    g3.x();
                                    B bR2 = g3.r();
                                    if (bR2 != null && !bR2.g()) {
                                        arrayList.add(bR2);
                                        f10 += bR2.f19634a;
                                    }
                                } else if (f10 != CropImageView.DEFAULT_ASPECT_RATIO) {
                                    bArr = (B[]) arrayList.toArray(new B[arrayList.size()]);
                                }
                            }
                        }
                        p3.k = bArr;
                        if (bArr != null) {
                            p3.f19698a |= 512;
                        }
                    } else {
                        p3.k = null;
                        p3.f19698a |= 512;
                    }
                    break;
                case 57:
                    p3.f19706l = s(str2);
                    p3.f19698a |= 1024;
                    break;
                case 58:
                    p3.f19707m = v(str2);
                    p3.f19698a |= 2048;
                    break;
                case 59:
                    p3.f19708n = n(str2);
                    p3.f19698a |= 4096;
                    break;
                case 60:
                    if ("|caption|icon|menu|message-box|small-caption|status-bar|".contains("|" + str2 + '|')) {
                        G0 g10 = new G0(str2);
                        Integer num = null;
                        SVG$Style$FontStyle sVG$Style$FontStyle2 = null;
                        String str3 = null;
                        while (true) {
                            strU = g10.u('/', false);
                            g10.y();
                            if (strU == null) {
                                break;
                            } else if (num == null || sVG$Style$FontStyle2 == null) {
                                if (!strU.equals("normal") && (num != null || (num = (Integer) E0.f19653a.get(strU)) == null)) {
                                    if (sVG$Style$FontStyle2 == null) {
                                        switch (strU) {
                                            case "oblique":
                                                sVG$Style$FontStyle2 = SVG$Style$FontStyle.Oblique;
                                                break;
                                            case "italic":
                                                sVG$Style$FontStyle2 = SVG$Style$FontStyle.Italic;
                                                break;
                                            case "normal":
                                                sVG$Style$FontStyle2 = SVG$Style$FontStyle.Normal;
                                                break;
                                            default:
                                                sVG$Style$FontStyle2 = null;
                                                break;
                                        }
                                        if (sVG$Style$FontStyle2 != null) {
                                            continue;
                                        }
                                    }
                                    if (str3 == null && strU.equals("small-caps")) {
                                        str3 = strU;
                                    }
                                }
                            }
                        }
                        try {
                            bS = (B) D0.f19648a.get(strU);
                            if (bS == null) {
                                bS = s(strU);
                            }
                        } catch (SVGParseException unused) {
                            bS = null;
                        }
                        if (g10.j('/')) {
                            g10.y();
                            String strT = g10.t();
                            if (strT != null) {
                                s(strT);
                            }
                            g10.y();
                        }
                        if (!g10.m()) {
                            int i10 = g10.f19657a;
                            g10.f19657a = g10.f19658b;
                            strSubstring = ((String) g10.c).substring(i10);
                        }
                        p3.f19709o = q(strSubstring);
                        p3.f19710p = bS;
                        p3.f19711q = Integer.valueOf(num == null ? 400 : num.intValue());
                        if (sVG$Style$FontStyle2 == null) {
                            sVG$Style$FontStyle2 = SVG$Style$FontStyle.Normal;
                        }
                        p3.f19712r = sVG$Style$FontStyle2;
                        p3.f19698a |= 122880;
                        break;
                    }
                    break;
                case 61:
                    ArrayList arrayListQ = q(str2);
                    p3.f19709o = arrayListQ;
                    if (arrayListQ != null) {
                        p3.f19698a |= Http2CodecUtil.DEFAULT_HEADER_LIST_SIZE;
                    }
                    break;
                case 62:
                    try {
                        B b10 = (B) D0.f19648a.get(str2);
                        bS2 = b10 == null ? s(str2) : b10;
                        break;
                    } catch (SVGParseException unused2) {
                    }
                    p3.f19710p = bS2;
                    if (bS2 != null) {
                        p3.f19698a |= 16384;
                    }
                    break;
                case 63:
                    Integer num2 = (Integer) E0.f19653a.get(str2);
                    p3.f19711q = num2;
                    if (num2 != null) {
                        p3.f19698a |= 32768;
                    }
                    break;
                case 64:
                    switch (str2) {
                        case "oblique":
                            sVG$Style$FontStyle = SVG$Style$FontStyle.Oblique;
                            break;
                        case "italic":
                            sVG$Style$FontStyle = SVG$Style$FontStyle.Italic;
                            break;
                        case "normal":
                            sVG$Style$FontStyle = SVG$Style$FontStyle.Normal;
                            break;
                    }
                    p3.f19712r = sVG$Style$FontStyle;
                    if (sVG$Style$FontStyle != null) {
                        p3.f19698a |= 65536;
                    }
                    break;
                case 65:
                    switch (str2) {
                        case "line-through":
                            sVG$Style$TextDecoration = SVG$Style$TextDecoration.LineThrough;
                            break;
                        case "underline":
                            sVG$Style$TextDecoration = SVG$Style$TextDecoration.Underline;
                            break;
                        case "none":
                            sVG$Style$TextDecoration = SVG$Style$TextDecoration.None;
                            break;
                        case "blink":
                            sVG$Style$TextDecoration = SVG$Style$TextDecoration.Blink;
                            break;
                        case "overline":
                            sVG$Style$TextDecoration = SVG$Style$TextDecoration.Overline;
                            break;
                    }
                    p3.f19713s = sVG$Style$TextDecoration;
                    if (sVG$Style$TextDecoration != null) {
                        p3.f19698a |= 131072;
                    }
                    break;
                case 66:
                    if (str2.equals("ltr")) {
                        sVG$Style$TextDirection = SVG$Style$TextDirection.LTR;
                    } else if (str2.equals("rtl")) {
                        sVG$Style$TextDirection = SVG$Style$TextDirection.RTL;
                    }
                    p3.f19714t = sVG$Style$TextDirection;
                    if (sVG$Style$TextDirection != null) {
                        p3.f19698a |= 68719476736L;
                    }
                    break;
                case 67:
                    switch (str2) {
                        case "middle":
                            sVG$Style$TextAnchor = SVG$Style$TextAnchor.Middle;
                            break;
                        case "end":
                            sVG$Style$TextAnchor = SVG$Style$TextAnchor.End;
                            break;
                        case "start":
                            sVG$Style$TextAnchor = SVG$Style$TextAnchor.Start;
                            break;
                    }
                    p3.f19715u = sVG$Style$TextAnchor;
                    if (sVG$Style$TextAnchor != null) {
                        p3.f19698a |= 262144;
                    }
                    break;
                case 68:
                    switch (str2) {
                        case "hidden":
                        case "scroll":
                            bool = Boolean.FALSE;
                            break;
                        case "auto":
                        case "visible":
                            bool = Boolean.TRUE;
                            break;
                    }
                    p3.f19716v = bool;
                    if (bool != null) {
                        p3.f19698a |= 524288;
                    }
                    break;
                case 69:
                    String strR = r(str2);
                    p3.x = strR;
                    p3.f19717y = strR;
                    p3.f19718z = strR;
                    p3.f19698a |= 14680064;
                    break;
                case 70:
                    p3.x = r(str2);
                    p3.f19698a |= 2097152;
                    break;
                case 71:
                    p3.f19717y = r(str2);
                    p3.f19698a |= 4194304;
                    break;
                case 72:
                    p3.f19718z = r(str2);
                    p3.f19698a |= 8388608;
                    break;
                case 73:
                    if (str2.indexOf(124) < 0) {
                        if ("|inline|block|list-item|run-in|compact|marker|table|inline-table|table-row-group|table-header-group|table-footer-group|table-row|table-column-group|table-column|table-cell|table-caption|none|".contains("|" + str2 + '|')) {
                            p3.f19685A = Boolean.valueOf(!str2.equals("none"));
                            p3.f19698a |= 16777216;
                            break;
                        }
                    }
                    break;
                case 74:
                    if (str2.indexOf(124) < 0) {
                        if ("|visible|hidden|collapse|".contains("|" + str2 + '|')) {
                            p3.f19686B = Boolean.valueOf(str2.equals("visible"));
                            p3.f19698a |= 33554432;
                            break;
                        }
                    }
                    break;
                case 75:
                    if (str2.equals("currentColor")) {
                        p3.f19687C = c1070t;
                    } else {
                        try {
                            p3.f19687C = n(str2);
                        } catch (SVGParseException e10) {
                            Log.w("SVGParser", e10.getMessage());
                            return;
                        }
                    }
                    p3.f19698a |= 67108864;
                    break;
                case BaseNCodec.MIME_CHUNK_SIZE /* 76 */:
                    p3.f19688D = v(str2);
                    p3.f19698a |= 134217728;
                    break;
                case 77:
                    if (!"auto".equals(str2) && str2.startsWith("rect(")) {
                        G0 g11 = new G0(str2.substring(5));
                        g11.y();
                        B bU = u(g11);
                        g11.x();
                        B bU2 = u(g11);
                        g11.x();
                        B bU3 = u(g11);
                        g11.x();
                        B bU4 = u(g11);
                        g11.y();
                        if (g11.j(')') || g11.m()) {
                            eVar = new D1.e(12, false);
                            eVar.f801b = bU;
                            eVar.c = bU2;
                            eVar.f802d = bU3;
                            eVar.f803e = bU4;
                        }
                    }
                    p3.w = eVar;
                    if (eVar != null) {
                        p3.f19698a |= FileSizeUnit.MB;
                    }
                    break;
                case 78:
                    p3.f19689E = r(str2);
                    p3.f19698a |= 268435456;
                    break;
                case Opcodes.IASTORE /* 79 */:
                    if ("nonzero".equals(str2)) {
                        sVG$Style$FillRule2 = SVG$Style$FillRule.NonZero;
                    } else if ("evenodd".equals(str2)) {
                        sVG$Style$FillRule2 = SVG$Style$FillRule.EvenOdd;
                    }
                    p3.f19690F = sVG$Style$FillRule2;
                    p3.f19698a |= 536870912;
                    break;
                case 80:
                    p3.f19691G = r(str2);
                    p3.f19698a |= FileSizeUnit.GB;
                    break;
                case 81:
                    if (str2.equals("currentColor")) {
                        p3.f19692H = c1070t;
                    } else {
                        try {
                            p3.f19692H = n(str2);
                        } catch (SVGParseException e11) {
                            Log.w("SVGParser", e11.getMessage());
                            return;
                        }
                    }
                    p3.f19698a |= 2147483648L;
                    break;
                case 82:
                    p3.f19693I = v(str2);
                    p3.f19698a |= 4294967296L;
                    break;
                case 83:
                    if (str2.equals("currentColor")) {
                        p3.f19694J = c1070t;
                    } else {
                        try {
                            p3.f19694J = n(str2);
                        } catch (SVGParseException e12) {
                            Log.w("SVGParser", e12.getMessage());
                            return;
                        }
                    }
                    p3.f19698a |= 8589934592L;
                    break;
                case 84:
                    p3.f19695K = v(str2);
                    p3.f19698a |= 17179869184L;
                    break;
                case 85:
                    if (str2.equals("none")) {
                        sVG$Style$VectorEffect = SVG$Style$VectorEffect.None;
                    } else if (str2.equals("non-scaling-stroke")) {
                        sVG$Style$VectorEffect = SVG$Style$VectorEffect.NonScalingStroke;
                    }
                    p3.f19696L = sVG$Style$VectorEffect;
                    if (sVG$Style$VectorEffect != null) {
                        p3.f19698a |= 34359738368L;
                    }
                    break;
                case 86:
                    switch (str2) {
                        case "optimizeQuality":
                            sVG$Style$RenderQuality = SVG$Style$RenderQuality.optimizeQuality;
                            break;
                        case "auto":
                            sVG$Style$RenderQuality = SVG$Style$RenderQuality.auto;
                            break;
                        case "optimizeSpeed":
                            sVG$Style$RenderQuality = SVG$Style$RenderQuality.optimizeSpeed;
                            break;
                    }
                    p3.f19697M = sVG$Style$RenderQuality;
                    if (sVG$Style$RenderQuality != null) {
                        p3.f19698a |= 137438953472L;
                    }
                    break;
            }
        } catch (SVGParseException unused3) {
        }
    }

    public static int b(float f10) {
        if (f10 < CropImageView.DEFAULT_ASPECT_RATIO) {
            return 0;
        }
        if (f10 > 255.0f) {
            return 255;
        }
        return Math.round(f10);
    }

    public static int d(float f10, float f11, float f12) {
        float f13 = CropImageView.DEFAULT_ASPECT_RATIO;
        float f14 = f10 % 360.0f;
        if (f10 < CropImageView.DEFAULT_ASPECT_RATIO) {
            f14 += 360.0f;
        }
        float f15 = f14 / 60.0f;
        float f16 = f11 / 100.0f;
        float f17 = f12 / 100.0f;
        if (f16 < CropImageView.DEFAULT_ASPECT_RATIO) {
            f16 = 0.0f;
        } else if (f16 > 1.0f) {
            f16 = 1.0f;
        }
        if (f17 >= CropImageView.DEFAULT_ASPECT_RATIO) {
            f13 = f17 > 1.0f ? 1.0f : f17;
        }
        float f18 = f13 <= 0.5f ? (f16 + 1.0f) * f13 : (f13 + f16) - (f16 * f13);
        float f19 = (f13 * 2.0f) - f18;
        return b(e(f19, f18, f15 - 2.0f) * 256.0f) | (b(e(f19, f18, f15 + 2.0f) * 256.0f) << 16) | (b(e(f19, f18, f15) * 256.0f) << 8);
    }

    public static float e(float f10, float f11, float f12) {
        if (f12 < CropImageView.DEFAULT_ASPECT_RATIO) {
            f12 += 6.0f;
        }
        if (f12 >= 6.0f) {
            f12 -= 6.0f;
        }
        if (f12 < 1.0f) {
            return d1.a(f11, f10, f12, f10);
        }
        if (f12 < 3.0f) {
            return f11;
        }
        return f12 < 4.0f ? d1.a(4.0f, f12, f11 - f10, f10) : f10;
    }

    public static void f(S s10, Attributes attributes) {
        for (int i3 = 0; i3 < attributes.getLength(); i3++) {
            String strTrim = attributes.getValue(i3).trim();
            switch (A0.f19633b[SVGParser$SVGAttr.fromString(attributes.getLocalName(i3)).ordinal()]) {
                case 21:
                    G0 g3 = new G0(strTrim);
                    HashSet hashSet = new HashSet();
                    while (!g3.m()) {
                        String strT = g3.t();
                        if (strT.startsWith("http://www.w3.org/TR/SVG11/feature#")) {
                            hashSet.add(strT.substring(35));
                        } else {
                            hashSet.add("UNSUPPORTED");
                        }
                        g3.y();
                    }
                    s10.d(hashSet);
                    break;
                case 22:
                    s10.i(strTrim);
                    break;
                case 23:
                    G0 g10 = new G0(strTrim);
                    HashSet hashSet2 = new HashSet();
                    while (!g10.m()) {
                        String strT2 = g10.t();
                        int iIndexOf = strT2.indexOf(45);
                        if (iIndexOf != -1) {
                            strT2 = strT2.substring(0, iIndexOf);
                        }
                        hashSet2.add(new Locale(strT2, "", "").getLanguage());
                        g10.y();
                    }
                    s10.f(hashSet2);
                    break;
                case 24:
                    G0 g11 = new G0(strTrim);
                    HashSet hashSet3 = new HashSet();
                    while (!g11.m()) {
                        hashSet3.add(g11.t());
                        g11.y();
                    }
                    s10.j(hashSet3);
                    break;
                case 25:
                    ArrayList arrayListQ = q(strTrim);
                    s10.h(arrayListQ != null ? new HashSet(arrayListQ) : new HashSet(0));
                    break;
            }
        }
    }

    public static void g(W w, Attributes attributes) throws SVGParseException {
        for (int i3 = 0; i3 < attributes.getLength(); i3++) {
            String qName = attributes.getQName(i3);
            if (qName.equals("id") || qName.equals("xml:id")) {
                w.c = attributes.getValue(i3).trim();
                return;
            }
            if (qName.equals("xml:space")) {
                String strTrim = attributes.getValue(i3).trim();
                if ("default".equals(strTrim)) {
                    w.f19736d = Boolean.FALSE;
                    return;
                } else {
                    if (!"preserve".equals(strTrim)) {
                        throw new SVGParseException(D0.c.k("Invalid value for \"xml:space\" attribute: ", strTrim));
                    }
                    w.f19736d = Boolean.TRUE;
                    return;
                }
            }
        }
    }

    public static void h(AbstractC1073w abstractC1073w, Attributes attributes) throws SVGParseException {
        for (int i3 = 0; i3 < attributes.getLength(); i3++) {
            String strTrim = attributes.getValue(i3).trim();
            int i10 = A0.f19633b[SVGParser$SVGAttr.fromString(attributes.getLocalName(i3)).ordinal()];
            if (i10 != 6) {
                switch (i10) {
                    case 32:
                        if (!"objectBoundingBox".equals(strTrim)) {
                            if (!"userSpaceOnUse".equals(strTrim)) {
                                throw new SVGParseException("Invalid value for attribute gradientUnits");
                            }
                            abstractC1073w.f19831i = Boolean.TRUE;
                        } else {
                            abstractC1073w.f19831i = Boolean.FALSE;
                        }
                        break;
                    case 33:
                        abstractC1073w.j = z(strTrim);
                        break;
                    case 34:
                        try {
                            abstractC1073w.k = SVG$GradientSpread.valueOf(strTrim);
                        } catch (IllegalArgumentException unused) {
                            throw new SVGParseException(androidx.compose.foundation.text.o.C("Invalid spreadMethod attribute. \"", strTrim, "\" is not a valid value."));
                        }
                        break;
                }
            } else if ("".equals(attributes.getURI(i3)) || "http://www.w3.org/1999/xlink".equals(attributes.getURI(i3))) {
                abstractC1073w.f19832l = strTrim;
            }
        }
    }

    public static void i(K k, Attributes attributes, String str) throws SVGParseException {
        for (int i3 = 0; i3 < attributes.getLength(); i3++) {
            if (SVGParser$SVGAttr.fromString(attributes.getLocalName(i3)) == SVGParser$SVGAttr.points) {
                G0 g3 = new G0(attributes.getValue(i3));
                ArrayList arrayList = new ArrayList();
                g3.y();
                while (!g3.m()) {
                    float fQ = g3.q();
                    if (Float.isNaN(fQ)) {
                        throw new SVGParseException(androidx.compose.foundation.text.o.C("Invalid <", str, "> points attribute. Non-coordinate content found in list."));
                    }
                    g3.x();
                    float fQ2 = g3.q();
                    if (Float.isNaN(fQ2)) {
                        throw new SVGParseException(androidx.compose.foundation.text.o.C("Invalid <", str, "> points attribute. There should be an even number of coordinates."));
                    }
                    g3.x();
                    arrayList.add(Float.valueOf(fQ));
                    arrayList.add(Float.valueOf(fQ2));
                }
                k.f19677o = new float[arrayList.size()];
                Iterator it = arrayList.iterator();
                int i10 = 0;
                while (it.hasNext()) {
                    k.f19677o[i10] = ((Float) it.next()).floatValue();
                    i10++;
                }
            }
        }
    }

    public static void j(W w, Attributes attributes) {
        for (int i3 = 0; i3 < attributes.getLength(); i3++) {
            String strTrim = attributes.getValue(i3).trim();
            if (strTrim.length() != 0) {
                int i10 = A0.f19633b[SVGParser$SVGAttr.fromString(attributes.getLocalName(i3)).ordinal()];
                if (i10 == 45) {
                    G0 g3 = new G0(strTrim.replaceAll("/\\*.*?\\*/", ""));
                    while (true) {
                        String strU = g3.u(':', false);
                        g3.y();
                        if (!g3.j(':')) {
                            break;
                        }
                        g3.y();
                        String strU2 = g3.u(';', true);
                        if (strU2 == null) {
                            break;
                        }
                        g3.y();
                        if (g3.m() || g3.j(';')) {
                            if (w.f19738f == null) {
                                w.f19738f = new P();
                            }
                            D(w.f19738f, strU, strU2);
                            g3.y();
                        }
                    }
                } else if (i10 != 46) {
                    if (w.f19737e == null) {
                        w.f19737e = new P();
                    }
                    D(w.f19737e, attributes.getLocalName(i3), attributes.getValue(i3).trim());
                } else {
                    C1047c c1047c = new C1047c(strTrim);
                    ArrayList arrayList = null;
                    while (!c1047c.m()) {
                        String strT = c1047c.t();
                        if (strT != null) {
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                            }
                            arrayList.add(strT);
                            c1047c.y();
                        }
                    }
                    w.f19739g = arrayList;
                }
            }
        }
    }

    public static void k(l0 l0Var, Attributes attributes) {
        for (int i3 = 0; i3 < attributes.getLength(); i3++) {
            String strTrim = attributes.getValue(i3).trim();
            int i10 = A0.f19633b[SVGParser$SVGAttr.fromString(attributes.getLocalName(i3)).ordinal()];
            if (i10 == 1) {
                l0Var.f19780n = t(strTrim);
            } else if (i10 == 2) {
                l0Var.f19781o = t(strTrim);
            } else if (i10 == 19) {
                l0Var.f19782p = t(strTrim);
            } else if (i10 == 20) {
                l0Var.f19783q = t(strTrim);
            }
        }
    }

    public static void l(InterfaceC1076z interfaceC1076z, Attributes attributes) {
        for (int i3 = 0; i3 < attributes.getLength(); i3++) {
            if (SVGParser$SVGAttr.fromString(attributes.getLocalName(i3)) == SVGParser$SVGAttr.transform) {
                interfaceC1076z.k(z(attributes.getValue(i3)));
            }
        }
    }

    public static void m(AbstractC1048c0 abstractC1048c0, Attributes attributes) throws SVGParseException {
        for (int i3 = 0; i3 < attributes.getLength(); i3++) {
            String strTrim = attributes.getValue(i3).trim();
            int i10 = A0.f19633b[SVGParser$SVGAttr.fromString(attributes.getLocalName(i3)).ordinal()];
            if (i10 == 7) {
                x(abstractC1048c0, strTrim);
            } else if (i10 != 87) {
                continue;
            } else {
                G0 g3 = new G0(strTrim);
                g3.y();
                float fQ = g3.q();
                g3.x();
                float fQ2 = g3.q();
                g3.x();
                float fQ3 = g3.q();
                g3.x();
                float fQ4 = g3.q();
                if (Float.isNaN(fQ) || Float.isNaN(fQ2) || Float.isNaN(fQ3) || Float.isNaN(fQ4)) {
                    throw new SVGParseException("Invalid viewBox definition - should have four numbers");
                }
                if (fQ3 < CropImageView.DEFAULT_ASPECT_RATIO) {
                    throw new SVGParseException("Invalid viewBox. width cannot be negative");
                }
                if (fQ4 < CropImageView.DEFAULT_ASPECT_RATIO) {
                    throw new SVGParseException("Invalid viewBox. height cannot be negative");
                }
                abstractC1048c0.f19756o = new F.b(fQ, fQ2, fQ3, fQ4);
            }
        }
    }

    public static C1069s n(String str) throws SVGParseException {
        long j;
        int i3;
        if (str.charAt(0) == '#') {
            int length = str.length();
            B4.w wVar = null;
            if (1 < length) {
                long j2 = 0;
                int i10 = 1;
                while (true) {
                    if (i10 < length) {
                        char cCharAt = str.charAt(i10);
                        if (cCharAt < '0' || cCharAt > '9') {
                            if (cCharAt >= 'A' && cCharAt <= 'F') {
                                j = j2 * 16;
                                i3 = cCharAt - 'A';
                            } else if (cCharAt >= 'a' && cCharAt <= 'f') {
                                j = j2 * 16;
                                i3 = cCharAt - 'a';
                            }
                            j2 = j + ((long) i3) + 10;
                        } else {
                            j2 = (j2 * 16) + ((long) (cCharAt - '0'));
                        }
                        if (j2 <= 4294967295L) {
                            i10++;
                        }
                    }
                    if (i10 != 1) {
                        wVar = new B4.w(j2, i10);
                    }
                }
            }
            if (wVar == null) {
                throw new SVGParseException("Bad hex colour value: ".concat(str));
            }
            long j3 = wVar.f304b;
            int i11 = wVar.f303a;
            if (i11 == 4) {
                int i12 = (int) j3;
                int i13 = i12 & 3840;
                int i14 = i12 & 240;
                int i15 = i12 & 15;
                return new C1069s(i15 | (i13 << 8) | (-16777216) | (i13 << 12) | (i14 << 8) | (i14 << 4) | (i15 << 4));
            }
            if (i11 != 5) {
                if (i11 == 7) {
                    return new C1069s(((int) j3) | (-16777216));
                }
                if (i11 != 9) {
                    throw new SVGParseException("Bad hex colour value: ".concat(str));
                }
                int i16 = (int) j3;
                return new C1069s((i16 >>> 8) | (i16 << 24));
            }
            int i17 = (int) j3;
            int i18 = 61440 & i17;
            int i19 = i17 & 3840;
            int i20 = i17 & 240;
            int i21 = i17 & 15;
            return new C1069s((i21 << 24) | (i21 << 28) | (i18 << 8) | (i18 << 4) | (i19 << 4) | i19 | i20 | (i20 >> 4));
        }
        String lowerCase = str.toLowerCase(Locale.US);
        boolean zStartsWith = lowerCase.startsWith("rgba(");
        if (zStartsWith || lowerCase.startsWith("rgb(")) {
            G0 g3 = new G0(str.substring(zStartsWith ? 5 : 4));
            g3.y();
            float fQ = g3.q();
            if (!Float.isNaN(fQ) && g3.j('%')) {
                fQ = (fQ * 256.0f) / 100.0f;
            }
            float fI = g3.i(fQ);
            if (!Float.isNaN(fI) && g3.j('%')) {
                fI = (fI * 256.0f) / 100.0f;
            }
            float fI2 = g3.i(fI);
            if (!Float.isNaN(fI2) && g3.j('%')) {
                fI2 = (fI2 * 256.0f) / 100.0f;
            }
            if (!zStartsWith) {
                g3.y();
                if (Float.isNaN(fI2) || !g3.j(')')) {
                    throw new SVGParseException("Bad rgb() colour value: ".concat(str));
                }
                return new C1069s((b(fQ) << 16) | (-16777216) | (b(fI) << 8) | b(fI2));
            }
            float fI3 = g3.i(fI2);
            g3.y();
            if (Float.isNaN(fI3) || !g3.j(')')) {
                throw new SVGParseException("Bad rgba() colour value: ".concat(str));
            }
            return new C1069s((b(fI3 * 256.0f) << 24) | (b(fQ) << 16) | (b(fI) << 8) | b(fI2));
        }
        boolean zStartsWith2 = lowerCase.startsWith("hsla(");
        if (!zStartsWith2 && !lowerCase.startsWith("hsl(")) {
            Integer num = (Integer) C0.f19641a.get(lowerCase);
            if (num != null) {
                return new C1069s(num.intValue());
            }
            throw new SVGParseException("Invalid colour keyword: ".concat(lowerCase));
        }
        G0 g10 = new G0(str.substring(zStartsWith2 ? 5 : 4));
        g10.y();
        float fQ2 = g10.q();
        float fI4 = g10.i(fQ2);
        if (!Float.isNaN(fI4)) {
            g10.j('%');
        }
        float fI5 = g10.i(fI4);
        if (!Float.isNaN(fI5)) {
            g10.j('%');
        }
        if (!zStartsWith2) {
            g10.y();
            if (Float.isNaN(fI5) || !g10.j(')')) {
                throw new SVGParseException("Bad hsl() colour value: ".concat(str));
            }
            return new C1069s(d(fQ2, fI4, fI5) | (-16777216));
        }
        float fI6 = g10.i(fI5);
        g10.y();
        if (Float.isNaN(fI6) || !g10.j(')')) {
            throw new SVGParseException("Bad hsla() colour value: ".concat(str));
        }
        return new C1069s((b(fI6 * 256.0f) << 24) | d(fQ2, fI4, fI5));
    }

    public static float o(int i3, String str) throws SVGParseException {
        float fA = new C1065n().a(0, i3, str);
        if (Float.isNaN(fA)) {
            throw new SVGParseException(D0.c.k("Invalid float value: ", str));
        }
        return fA;
    }

    public static float p(String str) throws SVGParseException {
        int length = str.length();
        if (length != 0) {
            return o(length, str);
        }
        throw new SVGParseException("Invalid float value (empty string)");
    }

    public static ArrayList q(String str) {
        G0 g3 = new G0(str);
        ArrayList arrayList = null;
        do {
            String strS = g3.s();
            if (strS == null) {
                strS = g3.u(StringUtil.COMMA, true);
            }
            if (strS == null) {
                return arrayList;
            }
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
            arrayList.add(strS);
            g3.x();
        } while (!g3.m());
        return arrayList;
    }

    public static String r(String str) {
        if (!str.equals("none") && str.startsWith("url(")) {
            return str.endsWith(")") ? str.substring(4, str.length() - 1).trim() : str.substring(4).trim();
        }
        return null;
    }

    public static B s(String str) throws SVGParseException {
        if (str.length() == 0) {
            throw new SVGParseException("Invalid length value (empty string)");
        }
        int length = str.length();
        SVG$Unit sVG$UnitValueOf = SVG$Unit.px;
        char cCharAt = str.charAt(length - 1);
        if (cCharAt == '%') {
            length--;
            sVG$UnitValueOf = SVG$Unit.percent;
        } else if (length > 2 && Character.isLetter(cCharAt) && Character.isLetter(str.charAt(length - 2))) {
            length -= 2;
            try {
                sVG$UnitValueOf = SVG$Unit.valueOf(str.substring(length).toLowerCase(Locale.US));
            } catch (IllegalArgumentException unused) {
                throw new SVGParseException("Invalid length unit specifier: ".concat(str));
            }
        }
        try {
            return new B(o(length, str), sVG$UnitValueOf);
        } catch (NumberFormatException e10) {
            throw new SVGParseException("Invalid length value: ".concat(str), e10);
        }
    }

    public static ArrayList t(String str) throws SVGParseException {
        if (str.length() == 0) {
            throw new SVGParseException("Invalid length list (empty string)");
        }
        ArrayList arrayList = new ArrayList(1);
        G0 g3 = new G0(str);
        g3.y();
        while (!g3.m()) {
            float fQ = g3.q();
            if (Float.isNaN(fQ)) {
                StringBuilder sb2 = new StringBuilder("Invalid length list value: ");
                String str2 = (String) g3.c;
                int i3 = g3.f19657a;
                while (!g3.m() && !G0.o(str2.charAt(g3.f19657a))) {
                    g3.f19657a++;
                }
                String strSubstring = str2.substring(i3, g3.f19657a);
                g3.f19657a = i3;
                sb2.append(strSubstring);
                throw new SVGParseException(sb2.toString());
            }
            SVG$Unit sVG$UnitV = g3.v();
            if (sVG$UnitV == null) {
                sVG$UnitV = SVG$Unit.px;
            }
            arrayList.add(new B(fQ, sVG$UnitV));
            g3.x();
        }
        return arrayList;
    }

    public static B u(G0 g3) {
        return g3.k("auto") ? new B(CropImageView.DEFAULT_ASPECT_RATIO) : g3.r();
    }

    public static Float v(String str) {
        try {
            float fP = p(str);
            float f10 = CropImageView.DEFAULT_ASPECT_RATIO;
            if (fP < CropImageView.DEFAULT_ASPECT_RATIO) {
                fP = f10;
            } else {
                f10 = 1.0f;
                if (fP > 1.0f) {
                    fP = f10;
                }
            }
            return Float.valueOf(fP);
        } catch (SVGParseException unused) {
            return null;
        }
    }

    public static Z w(String str) {
        boolean zStartsWith = str.startsWith("url(");
        Z zN = C1069s.c;
        C1070t c1070t = C1070t.f19818a;
        Z z10 = null;
        if (!zStartsWith) {
            if (str.equals("none")) {
                return zN;
            }
            if (str.equals("currentColor")) {
                return c1070t;
            }
            try {
                return n(str);
            } catch (SVGParseException unused) {
                return null;
            }
        }
        int iIndexOf = str.indexOf(")");
        if (iIndexOf == -1) {
            return new G(str.substring(4).trim(), null);
        }
        String strTrim = str.substring(4, iIndexOf).trim();
        String strTrim2 = str.substring(iIndexOf + 1).trim();
        if (strTrim2.length() > 0) {
            if (!strTrim2.equals("none")) {
                if (strTrim2.equals("currentColor")) {
                    zN = c1070t;
                } else {
                    try {
                        zN = n(strTrim2);
                    } catch (SVGParseException unused2) {
                        zN = null;
                    }
                }
            }
            z10 = zN;
        }
        return new G(strTrim, z10);
    }

    public static void x(AbstractC1044a0 abstractC1044a0, String str) throws SVGParseException {
        PreserveAspectRatio$Scale preserveAspectRatio$Scale;
        G0 g3 = new G0(str);
        g3.y();
        String strT = g3.t();
        if ("defer".equals(strT)) {
            g3.y();
            strT = g3.t();
        }
        PreserveAspectRatio$Alignment preserveAspectRatio$Alignment = (PreserveAspectRatio$Alignment) B0.f19636a.get(strT);
        g3.y();
        if (g3.m()) {
            preserveAspectRatio$Scale = null;
        } else {
            String strT2 = g3.t();
            strT2.getClass();
            if (strT2.equals("meet")) {
                preserveAspectRatio$Scale = PreserveAspectRatio$Scale.meet;
            } else {
                if (!strT2.equals("slice")) {
                    throw new SVGParseException("Invalid preserveAspectRatio definition: ".concat(str));
                }
                preserveAspectRatio$Scale = PreserveAspectRatio$Scale.slice;
            }
        }
        abstractC1044a0.f19748n = new C1066o(preserveAspectRatio$Alignment, preserveAspectRatio$Scale);
    }

    public static HashMap y(G0 g3) {
        HashMap map = new HashMap();
        g3.y();
        String strU = g3.u('=', false);
        while (strU != null) {
            g3.j('=');
            map.put(strU, g3.s());
            g3.y();
            strU = g3.u('=', false);
        }
        return map;
    }

    public static Matrix z(String str) throws SVGParseException {
        Matrix matrix = new Matrix();
        G0 g3 = new G0(str);
        g3.y();
        while (!g3.m()) {
            String str2 = (String) g3.c;
            String strSubstring = null;
            if (!g3.m()) {
                int i3 = g3.f19657a;
                int iCharAt = str2.charAt(i3);
                while (true) {
                    if ((iCharAt >= 97 && iCharAt <= 122) || (iCharAt >= 65 && iCharAt <= 90)) {
                        iCharAt = g3.g();
                    }
                }
                int i10 = g3.f19657a;
                while (G0.o(iCharAt)) {
                    iCharAt = g3.g();
                }
                if (iCharAt == 40) {
                    g3.f19657a++;
                    strSubstring = str2.substring(i3, i10);
                } else {
                    g3.f19657a = i3;
                }
            }
            if (strSubstring == null) {
                throw new SVGParseException("Bad transform function encountered in transform list: ".concat(str));
            }
            switch (strSubstring) {
                case "matrix":
                    g3.y();
                    float fQ = g3.q();
                    g3.x();
                    float fQ2 = g3.q();
                    g3.x();
                    float fQ3 = g3.q();
                    g3.x();
                    float fQ4 = g3.q();
                    g3.x();
                    float fQ5 = g3.q();
                    g3.x();
                    float fQ6 = g3.q();
                    g3.y();
                    if (Float.isNaN(fQ6) || !g3.j(')')) {
                        throw new SVGParseException("Invalid transform list: ".concat(str));
                    }
                    Matrix matrix2 = new Matrix();
                    matrix2.setValues(new float[]{fQ, fQ3, fQ5, fQ2, fQ4, fQ6, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, 1.0f});
                    matrix.preConcat(matrix2);
                    break;
                    break;
                case "rotate":
                    g3.y();
                    float fQ7 = g3.q();
                    float fW = g3.w();
                    float fW2 = g3.w();
                    g3.y();
                    if (Float.isNaN(fQ7) || !g3.j(')')) {
                        throw new SVGParseException("Invalid transform list: ".concat(str));
                    }
                    if (Float.isNaN(fW)) {
                        matrix.preRotate(fQ7);
                    } else {
                        if (Float.isNaN(fW2)) {
                            throw new SVGParseException("Invalid transform list: ".concat(str));
                        }
                        matrix.preRotate(fQ7, fW, fW2);
                    }
                    break;
                    break;
                case "scale":
                    g3.y();
                    float fQ8 = g3.q();
                    float fW3 = g3.w();
                    g3.y();
                    if (Float.isNaN(fQ8) || !g3.j(')')) {
                        throw new SVGParseException("Invalid transform list: ".concat(str));
                    }
                    if (!Float.isNaN(fW3)) {
                        matrix.preScale(fQ8, fW3);
                    } else {
                        matrix.preScale(fQ8, fQ8);
                    }
                    break;
                    break;
                case "skewX":
                    g3.y();
                    float fQ9 = g3.q();
                    g3.y();
                    if (Float.isNaN(fQ9) || !g3.j(')')) {
                        throw new SVGParseException("Invalid transform list: ".concat(str));
                    }
                    matrix.preSkew((float) Math.tan(Math.toRadians(fQ9)), CropImageView.DEFAULT_ASPECT_RATIO);
                    break;
                    break;
                case "skewY":
                    g3.y();
                    float fQ10 = g3.q();
                    g3.y();
                    if (Float.isNaN(fQ10) || !g3.j(')')) {
                        throw new SVGParseException("Invalid transform list: ".concat(str));
                    }
                    matrix.preSkew(CropImageView.DEFAULT_ASPECT_RATIO, (float) Math.tan(Math.toRadians(fQ10)));
                    break;
                    break;
                case "translate":
                    g3.y();
                    float fQ11 = g3.q();
                    float fW4 = g3.w();
                    g3.y();
                    if (Float.isNaN(fQ11) || !g3.j(')')) {
                        throw new SVGParseException("Invalid transform list: ".concat(str));
                    }
                    if (!Float.isNaN(fW4)) {
                        matrix.preTranslate(fQ11, fW4);
                    } else {
                        matrix.preTranslate(fQ11, CropImageView.DEFAULT_ASPECT_RATIO);
                    }
                    break;
                    break;
                default:
                    throw new SVGParseException(androidx.compose.foundation.text.o.C("Invalid transform list fn: ", strSubstring, ")"));
            }
            if (g3.m()) {
                return matrix;
            }
            g3.x();
        }
        return matrix;
    }

    public final void A(InputStream inputStream) throws SVGParseException {
        Log.d("SVGParser", "Falling back to SAX parser");
        try {
            SAXParserFactory sAXParserFactoryNewInstance = SAXParserFactory.newInstance();
            sAXParserFactoryNewInstance.setFeature("http://xml.org/sax/features/external-general-entities", false);
            sAXParserFactoryNewInstance.setFeature("http://xml.org/sax/features/external-parameter-entities", false);
            XMLReader xMLReader = sAXParserFactoryNewInstance.newSAXParser().getXMLReader();
            F0 f10 = new F0(this);
            xMLReader.setContentHandler(f10);
            xMLReader.setProperty("http://xml.org/sax/properties/lexical-handler", f10);
            xMLReader.parse(new InputSource(inputStream));
        } catch (IOException e10) {
            throw new SVGParseException("Stream error", e10);
        } catch (ParserConfigurationException e11) {
            throw new SVGParseException("XML parser problem", e11);
        } catch (SAXException e12) {
            throw new SVGParseException("SVG parse error", e12);
        }
    }

    public final void B(InputStream inputStream) throws SVGParseException {
        try {
            try {
                XmlPullParser xmlPullParserNewPullParser = Xml.newPullParser();
                H0 h10 = new H0();
                h10.f19661a = xmlPullParserNewPullParser;
                xmlPullParserNewPullParser.setFeature("http://xmlpull.org/v1/doc/features.html#process-docdecl", false);
                xmlPullParserNewPullParser.setFeature("http://xmlpull.org/v1/doc/features.html#process-namespaces", true);
                xmlPullParserNewPullParser.setInput(inputStream, null);
                for (int eventType = xmlPullParserNewPullParser.getEventType(); eventType != 1; eventType = xmlPullParserNewPullParser.nextToken()) {
                    if (eventType == 0) {
                        E();
                    } else if (eventType == 8) {
                        Log.d("SVGParser", "PROC INSTR: " + xmlPullParserNewPullParser.getText());
                        G0 g3 = new G0(xmlPullParserNewPullParser.getText());
                        String strT = g3.t();
                        y(g3);
                        strT.equals("xml-stylesheet");
                    } else if (eventType == 10) {
                        if (this.f19662a.f19797a == null && xmlPullParserNewPullParser.getText().contains("<!ENTITY ")) {
                            try {
                                Log.d("SVGParser", "Switching to SAX parser to process entities");
                                inputStream.reset();
                                A(inputStream);
                                return;
                            } catch (IOException unused) {
                                Log.w("SVGParser", "Detected internal entity definitions, but could not parse them.");
                                return;
                            }
                        }
                    } else if (eventType == 2) {
                        String name = xmlPullParserNewPullParser.getName();
                        if (xmlPullParserNewPullParser.getPrefix() != null) {
                            name = xmlPullParserNewPullParser.getPrefix() + ':' + name;
                        }
                        F(xmlPullParserNewPullParser.getNamespace(), xmlPullParserNewPullParser.getName(), name, h10);
                    } else if (eventType == 3) {
                        String name2 = xmlPullParserNewPullParser.getName();
                        if (xmlPullParserNewPullParser.getPrefix() != null) {
                            name2 = xmlPullParserNewPullParser.getPrefix() + ':' + name2;
                        }
                        c(xmlPullParserNewPullParser.getNamespace(), xmlPullParserNewPullParser.getName(), name2);
                    } else if (eventType == 4) {
                        int[] iArr = new int[2];
                        H(xmlPullParserNewPullParser.getTextCharacters(iArr), iArr[0], iArr[1]);
                    } else if (eventType == 5) {
                        G(xmlPullParserNewPullParser.getText());
                    }
                }
            } catch (XmlPullParserException e10) {
                throw new SVGParseException("XML parser problem", e10);
            }
        } catch (IOException e11) {
            throw new SVGParseException("Stream error", e11);
        }
    }

    /* JADX WARN: Code duplicated, block: B:115:0x031b  */
    /* JADX WARN: Code duplicated, block: B:118:0x0322  */
    /* JADX WARN: Code duplicated, block: B:151:0x0360 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:155:0x0342 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r5v3, types: [byte[], java.io.Serializable] */
    public final void C(Attributes attributes) throws SVGParseException {
        int iIntValue;
        char c;
        float fQ;
        float f10;
        float f11;
        float f12;
        float f13;
        int i3;
        char cCharAt;
        Attributes attributes2 = attributes;
        U u3 = this.f19663b;
        if (u3 == null) {
            throw new SVGParseException("Invalid document. Root element must be <svg>");
        }
        H h10 = new H();
        h10.f19744a = this.f19662a;
        h10.f19745b = u3;
        g(h10, attributes2);
        j(h10, attributes2);
        l(h10, attributes2);
        f(h10, attributes2);
        int i10 = 0;
        int i11 = 0;
        while (i11 < attributes2.getLength()) {
            String strTrim = attributes2.getValue(i11).trim();
            int i12 = A0.f19633b[SVGParser$SVGAttr.fromString(attributes2.getLocalName(i11)).ordinal()];
            float f14 = CropImageView.DEFAULT_ASPECT_RATIO;
            if (i12 == 8) {
                G0 g3 = new G0(strTrim);
                G0 g10 = new G0();
                g10.f19657a = i10;
                g10.f19658b = i10;
                g10.c = new byte[8];
                g10.f19659d = new float[16];
                if (!g3.m() && ((iIntValue = g3.p().intValue()) == 77 || iIntValue == 109)) {
                    float f15 = 0.0f;
                    float f16 = 0.0f;
                    float f17 = 0.0f;
                    float f18 = 0.0f;
                    float f19 = 0.0f;
                    float f20 = 0.0f;
                    while (true) {
                        g3.y();
                        int i13 = GifError.ERR_D_DATA_TOO_BIG;
                        float f21 = f14;
                        switch (iIntValue) {
                            case 65:
                            case 97:
                                c = 'm';
                                float fQ2 = g3.q();
                                float fI = g3.i(fQ2);
                                float f22 = f17;
                                float fI2 = g3.i(fI);
                                Boolean boolH = g3.h(Float.valueOf(fI2));
                                Boolean boolH2 = g3.h(boolH);
                                if (boolH2 == null) {
                                    fQ = Float.NaN;
                                } else {
                                    g3.x();
                                    fQ = g3.q();
                                }
                                i11 = i11;
                                float f23 = fQ;
                                float fI3 = g3.i(f23);
                                if (!Float.isNaN(fI3) && fQ2 >= f21 && fI >= f21) {
                                    if (iIntValue == 97) {
                                        f10 = f23 + f15;
                                        fI3 += f22;
                                    } else {
                                        f10 = f23;
                                    }
                                    boolean zBooleanValue = boolH.booleanValue();
                                    boolean zBooleanValue2 = boolH2.booleanValue();
                                    float f24 = f10;
                                    g10.d(fQ2, fI, fI2, zBooleanValue, zBooleanValue2, f24, fI3);
                                    f15 = f24;
                                    f16 = f15;
                                    f17 = fI3;
                                    f18 = f17;
                                    g3.x();
                                    if (g3.m()) {
                                        i3 = g3.f19657a;
                                        if (i3 != g3.f19658b && (((cCharAt = ((String) g3.c).charAt(i3)) >= 'a' && cCharAt <= 'z') || (cCharAt >= 'A' && cCharAt <= 'Z'))) {
                                            iIntValue = g3.p().intValue();
                                        }
                                        f14 = f21;
                                        i11 = i11;
                                    }
                                } else {
                                    Log.e("SVGParser", "Bad path coords for " + ((char) iIntValue) + " path segment");
                                }
                                break;
                            case 67:
                            case 99:
                                float fQ3 = g3.q();
                                float fI4 = g3.i(fQ3);
                                float fI5 = g3.i(fI4);
                                float fI6 = g3.i(fI5);
                                float fI7 = g3.i(fI6);
                                float fI8 = g3.i(fI7);
                                if (!Float.isNaN(fI8)) {
                                    if (iIntValue == 99) {
                                        fI7 += f15;
                                        fI8 += f17;
                                        fQ3 += f15;
                                        fI4 += f17;
                                        fI5 += f15;
                                        fI6 += f17;
                                    }
                                    float f25 = fQ3;
                                    f11 = fI5;
                                    f12 = fI8;
                                    c = 'm';
                                    f18 = fI6;
                                    float f26 = fI4;
                                    f13 = fI7;
                                    g10.c(f25, f26, f11, f18, f13, f12);
                                    f16 = f11;
                                    f15 = f13;
                                    f17 = f12;
                                    i11 = i11;
                                    g3.x();
                                    if (g3.m()) {
                                        i3 = g3.f19657a;
                                        if (i3 != g3.f19658b) {
                                            iIntValue = g3.p().intValue();
                                        }
                                        f14 = f21;
                                        i11 = i11;
                                    }
                                } else {
                                    Log.e("SVGParser", "Bad path coords for " + ((char) iIntValue) + " path segment");
                                    i11 = i11;
                                }
                                break;
                            case 72:
                            case 104:
                                float fQ4 = g3.q();
                                if (!Float.isNaN(fQ4)) {
                                    if (iIntValue == 104) {
                                        fQ4 += f15;
                                    }
                                    f15 = fQ4;
                                    g10.e(f15, f17);
                                    c = 'm';
                                    f16 = f15;
                                    g3.x();
                                    if (g3.m()) {
                                        i3 = g3.f19657a;
                                        if (i3 != g3.f19658b) {
                                            iIntValue = g3.p().intValue();
                                        }
                                        f14 = f21;
                                        i11 = i11;
                                    }
                                } else {
                                    Log.e("SVGParser", "Bad path coords for " + ((char) iIntValue) + " path segment");
                                    i11 = i11;
                                }
                                break;
                            case BaseNCodec.MIME_CHUNK_SIZE /* 76 */:
                            case GifError.ERR_D_DATA_TOO_BIG /* 108 */:
                                float fQ5 = g3.q();
                                float fI9 = g3.i(fQ5);
                                if (!Float.isNaN(fI9)) {
                                    if (iIntValue == 108) {
                                        fQ5 += f15;
                                        fI9 += f17;
                                    }
                                    f15 = fQ5;
                                    f17 = fI9;
                                    g10.e(f15, f17);
                                    c = 'm';
                                    f18 = f17;
                                    f16 = f15;
                                    g3.x();
                                    if (g3.m()) {
                                        i3 = g3.f19657a;
                                        if (i3 != g3.f19658b) {
                                            iIntValue = g3.p().intValue();
                                        }
                                        f14 = f21;
                                        i11 = i11;
                                    }
                                } else {
                                    Log.e("SVGParser", "Bad path coords for " + ((char) iIntValue) + " path segment");
                                    i11 = i11;
                                }
                                break;
                            case 77:
                            case GifError.ERR_D_NOT_ENOUGH_MEM /* 109 */:
                                float fQ6 = g3.q();
                                float fI10 = g3.i(fQ6);
                                if (!Float.isNaN(fI10)) {
                                    if (iIntValue == 109 && g10.f19657a != 0) {
                                        fQ6 += f15;
                                        fI10 += f17;
                                    }
                                    f15 = fQ6;
                                    f17 = fI10;
                                    g10.b(f15, f17);
                                    if (iIntValue != 109) {
                                        i13 = 76;
                                    }
                                    i11 = i11;
                                    f19 = f15;
                                    c = 'm';
                                    f18 = f17;
                                    f20 = f18;
                                    iIntValue = i13;
                                    f16 = f19;
                                    g3.x();
                                    if (g3.m()) {
                                        i3 = g3.f19657a;
                                        if (i3 != g3.f19658b) {
                                            iIntValue = g3.p().intValue();
                                        }
                                        f14 = f21;
                                        i11 = i11;
                                    }
                                } else {
                                    Log.e("SVGParser", "Bad path coords for " + ((char) iIntValue) + " path segment");
                                    i11 = i11;
                                }
                                break;
                            case 81:
                            case 113:
                                float fQ7 = g3.q();
                                float fI11 = g3.i(fQ7);
                                float fI12 = g3.i(fI11);
                                float fI13 = g3.i(fI12);
                                if (!Float.isNaN(fI13)) {
                                    if (iIntValue == 113) {
                                        fI12 += f15;
                                        fI13 += f17;
                                        fQ7 += f15;
                                        fI11 += f17;
                                    }
                                    f15 = fI12;
                                    f17 = fI13;
                                    g10.a(fQ7, fI11, f15, f17);
                                    i11 = i11;
                                    c = 'm';
                                    f16 = fQ7;
                                    f18 = fI11;
                                    g3.x();
                                    if (g3.m()) {
                                        i3 = g3.f19657a;
                                        if (i3 != g3.f19658b) {
                                            iIntValue = g3.p().intValue();
                                        }
                                        f14 = f21;
                                        i11 = i11;
                                    }
                                } else {
                                    Log.e("SVGParser", "Bad path coords for " + ((char) iIntValue) + " path segment");
                                    i11 = i11;
                                }
                                break;
                            case 83:
                            case 115:
                                float f27 = (f15 * 2.0f) - f16;
                                float f28 = (2.0f * f17) - f18;
                                float fQ8 = g3.q();
                                float fI14 = g3.i(fQ8);
                                float fI15 = g3.i(fI14);
                                float fI16 = g3.i(fI15);
                                if (!Float.isNaN(fI16)) {
                                    if (iIntValue == 115) {
                                        fI15 += f15;
                                        fI16 += f17;
                                        fQ8 += f15;
                                        fI14 += f17;
                                    }
                                    f11 = fQ8;
                                    f18 = fI14;
                                    f12 = fI16;
                                    c = 'm';
                                    f13 = fI15;
                                    g10.c(f27, f28, f11, f18, f13, f12);
                                    f16 = f11;
                                    f15 = f13;
                                    f17 = f12;
                                    i11 = i11;
                                    g3.x();
                                    if (g3.m()) {
                                        i3 = g3.f19657a;
                                        if (i3 != g3.f19658b) {
                                            iIntValue = g3.p().intValue();
                                        }
                                        f14 = f21;
                                        i11 = i11;
                                    }
                                } else {
                                    Log.e("SVGParser", "Bad path coords for " + ((char) iIntValue) + " path segment");
                                    i11 = i11;
                                }
                                break;
                            case 84:
                            case 116:
                                f16 = (f15 * 2.0f) - f16;
                                f18 = (2.0f * f17) - f18;
                                float fQ9 = g3.q();
                                float fI17 = g3.i(fQ9);
                                if (!Float.isNaN(fI17)) {
                                    if (iIntValue == 116) {
                                        fQ9 += f15;
                                        fI17 += f17;
                                    }
                                    f15 = fQ9;
                                    f17 = fI17;
                                    g10.a(f16, f18, f15, f17);
                                    i11 = i11;
                                    c = 'm';
                                    g3.x();
                                    if (g3.m()) {
                                        i3 = g3.f19657a;
                                        if (i3 != g3.f19658b) {
                                            iIntValue = g3.p().intValue();
                                        }
                                        f14 = f21;
                                        i11 = i11;
                                    }
                                } else {
                                    Log.e("SVGParser", "Bad path coords for " + ((char) iIntValue) + " path segment");
                                    i11 = i11;
                                }
                                break;
                            case 86:
                            case 118:
                                float fQ10 = g3.q();
                                if (!Float.isNaN(fQ10)) {
                                    if (iIntValue == 118) {
                                        fQ10 += f17;
                                    }
                                    f17 = fQ10;
                                    g10.e(f15, f17);
                                    f18 = f17;
                                    c = 'm';
                                    g3.x();
                                    if (g3.m()) {
                                        i3 = g3.f19657a;
                                        if (i3 != g3.f19658b) {
                                            iIntValue = g3.p().intValue();
                                        }
                                        f14 = f21;
                                        i11 = i11;
                                    }
                                } else {
                                    Log.e("SVGParser", "Bad path coords for " + ((char) iIntValue) + " path segment");
                                    i11 = i11;
                                }
                                break;
                            case 90:
                            case LinkKitErrorCode.ERROR_PARAMS_SECURE_MODE_ITLS_WITH_PS_NULL /* 122 */:
                                g10.close();
                                f15 = f19;
                                f16 = f15;
                                f17 = f20;
                                f18 = f17;
                                c = 'm';
                                g3.x();
                                if (g3.m()) {
                                    i3 = g3.f19657a;
                                    if (i3 != g3.f19658b) {
                                        iIntValue = g3.p().intValue();
                                    }
                                    f14 = f21;
                                    i11 = i11;
                                }
                                break;
                            default:
                                i11 = i11;
                                break;
                        }
                    }
                } else {
                    i11 = i11;
                }
                h10.f19660o = g10;
            } else {
                if (i12 == 9 && p(strTrim) < CropImageView.DEFAULT_ASPECT_RATIO) {
                    throw new SVGParseException("Invalid <path> element. pathLength cannot be negative");
                }
                i11 = i11;
            }
            i11++;
            attributes2 = attributes;
            i10 = 0;
        }
        this.f19663b.g(h10);
    }

    public final void E() {
        p0 p0Var = new p0();
        p0Var.f19797a = null;
        p0Var.f19798b = new P0(1);
        p0Var.c = new HashMap();
        this.f19662a = p0Var;
    }

    public final void F(String str, String str2, String str3, Attributes attributes) throws SVGParseException {
        boolean z10;
        if (this.c) {
            this.f19664d++;
            return;
        }
        if ("http://www.w3.org/2000/svg".equals(str) || "".equals(str)) {
            SVGParser$SVGElem sVGParser$SVGElemFromString = SVGParser$SVGElem.fromString(str2.length() > 0 ? str2 : str3);
            switch (A0.f19632a[sVGParser$SVGElemFromString.ordinal()]) {
                case 1:
                    Q q3 = new Q();
                    q3.f19744a = this.f19662a;
                    q3.f19745b = this.f19663b;
                    g(q3, attributes);
                    j(q3, attributes);
                    f(q3, attributes);
                    m(q3, attributes);
                    for (int i3 = 0; i3 < attributes.getLength(); i3++) {
                        String strTrim = attributes.getValue(i3).trim();
                        int i10 = A0.f19633b[SVGParser$SVGAttr.fromString(attributes.getLocalName(i3)).ordinal()];
                        if (i10 == 1) {
                            q3.f19719p = s(strTrim);
                        } else if (i10 == 2) {
                            q3.f19720q = s(strTrim);
                        } else if (i10 == 3) {
                            B bS = s(strTrim);
                            q3.f19721r = bS;
                            if (bS.g()) {
                                throw new SVGParseException("Invalid <svg> element. width cannot be negative");
                            }
                        } else if (i10 != 4) {
                            continue;
                        } else {
                            B bS2 = s(strTrim);
                            q3.f19722s = bS2;
                            if (bS2.g()) {
                                throw new SVGParseException("Invalid <svg> element. height cannot be negative");
                            }
                        }
                    }
                    U u3 = this.f19663b;
                    if (u3 == null) {
                        this.f19662a.f19797a = q3;
                    } else {
                        u3.g(q3);
                    }
                    this.f19663b = q3;
                    return;
                case 2:
                case 3:
                    if (this.f19663b == null) {
                        throw new SVGParseException("Invalid document. Root element must be <svg>");
                    }
                    C1075y c1075y = new C1075y();
                    c1075y.f19744a = this.f19662a;
                    c1075y.f19745b = this.f19663b;
                    g(c1075y, attributes);
                    j(c1075y, attributes);
                    l(c1075y, attributes);
                    f(c1075y, attributes);
                    this.f19663b.g(c1075y);
                    this.f19663b = c1075y;
                    return;
                case 4:
                    if (this.f19663b == null) {
                        throw new SVGParseException("Invalid document. Root element must be <svg>");
                    }
                    C1071u c1071u = new C1071u();
                    c1071u.f19744a = this.f19662a;
                    c1071u.f19745b = this.f19663b;
                    g(c1071u, attributes);
                    j(c1071u, attributes);
                    l(c1071u, attributes);
                    this.f19663b.g(c1071u);
                    this.f19663b = c1071u;
                    return;
                case 5:
                    if (this.f19663b == null) {
                        throw new SVGParseException("Invalid document. Root element must be <svg>");
                    }
                    n0 n0Var = new n0();
                    n0Var.f19744a = this.f19662a;
                    n0Var.f19745b = this.f19663b;
                    g(n0Var, attributes);
                    j(n0Var, attributes);
                    l(n0Var, attributes);
                    f(n0Var, attributes);
                    for (int i11 = 0; i11 < attributes.getLength(); i11++) {
                        String strTrim2 = attributes.getValue(i11).trim();
                        int i12 = A0.f19633b[SVGParser$SVGAttr.fromString(attributes.getLocalName(i11)).ordinal()];
                        if (i12 == 1) {
                            n0Var.f19789p = s(strTrim2);
                        } else if (i12 == 2) {
                            n0Var.f19790q = s(strTrim2);
                        } else if (i12 == 3) {
                            B bS3 = s(strTrim2);
                            n0Var.f19791r = bS3;
                            if (bS3.g()) {
                                throw new SVGParseException("Invalid <use> element. width cannot be negative");
                            }
                        } else if (i12 == 4) {
                            B bS4 = s(strTrim2);
                            n0Var.f19792s = bS4;
                            if (bS4.g()) {
                                throw new SVGParseException("Invalid <use> element. height cannot be negative");
                            }
                        } else if (i12 == 6 && ("".equals(attributes.getURI(i11)) || "http://www.w3.org/1999/xlink".equals(attributes.getURI(i11)))) {
                            n0Var.f19788o = strTrim2;
                        }
                    }
                    this.f19663b.g(n0Var);
                    this.f19663b = n0Var;
                    return;
                case 6:
                    C(attributes);
                    return;
                case 7:
                    U u5 = this.f19663b;
                    if (u5 == null) {
                        throw new SVGParseException("Invalid document. Root element must be <svg>");
                    }
                    M m2 = new M();
                    m2.f19744a = this.f19662a;
                    m2.f19745b = u5;
                    g(m2, attributes);
                    j(m2, attributes);
                    l(m2, attributes);
                    f(m2, attributes);
                    for (int i13 = 0; i13 < attributes.getLength(); i13++) {
                        String strTrim3 = attributes.getValue(i13).trim();
                        int i14 = A0.f19633b[SVGParser$SVGAttr.fromString(attributes.getLocalName(i13)).ordinal()];
                        if (i14 == 1) {
                            m2.f19678o = s(strTrim3);
                        } else if (i14 == 2) {
                            m2.f19679p = s(strTrim3);
                        } else if (i14 == 3) {
                            B bS5 = s(strTrim3);
                            m2.f19680q = bS5;
                            if (bS5.g()) {
                                throw new SVGParseException("Invalid <rect> element. width cannot be negative");
                            }
                        } else if (i14 == 4) {
                            B bS6 = s(strTrim3);
                            m2.f19681r = bS6;
                            if (bS6.g()) {
                                throw new SVGParseException("Invalid <rect> element. height cannot be negative");
                            }
                        } else if (i14 == 10) {
                            B bS7 = s(strTrim3);
                            m2.f19682s = bS7;
                            if (bS7.g()) {
                                throw new SVGParseException("Invalid <rect> element. rx cannot be negative");
                            }
                        } else if (i14 != 11) {
                            continue;
                        } else {
                            B bS8 = s(strTrim3);
                            m2.f19683t = bS8;
                            if (bS8.g()) {
                                throw new SVGParseException("Invalid <rect> element. ry cannot be negative");
                            }
                        }
                    }
                    this.f19663b.g(m2);
                    return;
                case 8:
                    U u9 = this.f19663b;
                    if (u9 == null) {
                        throw new SVGParseException("Invalid document. Root element must be <svg>");
                    }
                    C1068q c1068q = new C1068q();
                    c1068q.f19744a = this.f19662a;
                    c1068q.f19745b = u9;
                    g(c1068q, attributes);
                    j(c1068q, attributes);
                    l(c1068q, attributes);
                    f(c1068q, attributes);
                    for (int i15 = 0; i15 < attributes.getLength(); i15++) {
                        String strTrim4 = attributes.getValue(i15).trim();
                        switch (A0.f19633b[SVGParser$SVGAttr.fromString(attributes.getLocalName(i15)).ordinal()]) {
                            case 12:
                                c1068q.f19799o = s(strTrim4);
                                break;
                            case 13:
                                c1068q.f19800p = s(strTrim4);
                                break;
                            case 14:
                                B bS9 = s(strTrim4);
                                c1068q.f19801q = bS9;
                                if (bS9.g()) {
                                    throw new SVGParseException("Invalid <circle> element. r cannot be negative");
                                }
                                break;
                                break;
                        }
                    }
                    this.f19663b.g(c1068q);
                    return;
                case 9:
                    U u10 = this.f19663b;
                    if (u10 == null) {
                        throw new SVGParseException("Invalid document. Root element must be <svg>");
                    }
                    C1072v c1072v = new C1072v();
                    c1072v.f19744a = this.f19662a;
                    c1072v.f19745b = u10;
                    g(c1072v, attributes);
                    j(c1072v, attributes);
                    l(c1072v, attributes);
                    f(c1072v, attributes);
                    for (int i16 = 0; i16 < attributes.getLength(); i16++) {
                        String strTrim5 = attributes.getValue(i16).trim();
                        switch (A0.f19633b[SVGParser$SVGAttr.fromString(attributes.getLocalName(i16)).ordinal()]) {
                            case 10:
                                B bS10 = s(strTrim5);
                                c1072v.f19825q = bS10;
                                if (bS10.g()) {
                                    throw new SVGParseException("Invalid <ellipse> element. rx cannot be negative");
                                }
                                break;
                                break;
                            case 11:
                                B bS11 = s(strTrim5);
                                c1072v.f19826r = bS11;
                                if (bS11.g()) {
                                    throw new SVGParseException("Invalid <ellipse> element. ry cannot be negative");
                                }
                                break;
                                break;
                            case 12:
                                c1072v.f19823o = s(strTrim5);
                                break;
                            case 13:
                                c1072v.f19824p = s(strTrim5);
                                break;
                        }
                    }
                    this.f19663b.g(c1072v);
                    return;
                case 10:
                    U u11 = this.f19663b;
                    if (u11 == null) {
                        throw new SVGParseException("Invalid document. Root element must be <svg>");
                    }
                    C c = new C();
                    c.f19744a = this.f19662a;
                    c.f19745b = u11;
                    g(c, attributes);
                    j(c, attributes);
                    l(c, attributes);
                    f(c, attributes);
                    for (int i17 = 0; i17 < attributes.getLength(); i17++) {
                        String strTrim6 = attributes.getValue(i17).trim();
                        switch (A0.f19633b[SVGParser$SVGAttr.fromString(attributes.getLocalName(i17)).ordinal()]) {
                            case 15:
                                c.f19637o = s(strTrim6);
                                break;
                            case 16:
                                c.f19638p = s(strTrim6);
                                break;
                            case 17:
                                c.f19639q = s(strTrim6);
                                break;
                            case 18:
                                c.f19640r = s(strTrim6);
                                break;
                        }
                    }
                    this.f19663b.g(c);
                    return;
                case 11:
                    U u12 = this.f19663b;
                    if (u12 == null) {
                        throw new SVGParseException("Invalid document. Root element must be <svg>");
                    }
                    K k = new K();
                    k.f19744a = this.f19662a;
                    k.f19745b = u12;
                    g(k, attributes);
                    j(k, attributes);
                    l(k, attributes);
                    f(k, attributes);
                    i(k, attributes, "polyline");
                    this.f19663b.g(k);
                    return;
                case 12:
                    U u13 = this.f19663b;
                    if (u13 == null) {
                        throw new SVGParseException("Invalid document. Root element must be <svg>");
                    }
                    L l3 = new L();
                    l3.f19744a = this.f19662a;
                    l3.f19745b = u13;
                    g(l3, attributes);
                    j(l3, attributes);
                    l(l3, attributes);
                    f(l3, attributes);
                    i(l3, attributes, "polygon");
                    this.f19663b.g(l3);
                    return;
                case 13:
                    if (this.f19663b == null) {
                        throw new SVGParseException("Invalid document. Root element must be <svg>");
                    }
                    C1058h0 c1058h0 = new C1058h0();
                    c1058h0.f19744a = this.f19662a;
                    c1058h0.f19745b = this.f19663b;
                    g(c1058h0, attributes);
                    j(c1058h0, attributes);
                    l(c1058h0, attributes);
                    f(c1058h0, attributes);
                    k(c1058h0, attributes);
                    this.f19663b.g(c1058h0);
                    this.f19663b = c1058h0;
                    return;
                case 14:
                    U u14 = this.f19663b;
                    if (u14 == null) {
                        throw new SVGParseException("Invalid document. Root element must be <svg>");
                    }
                    if (!(u14 instanceof j0)) {
                        throw new SVGParseException("Invalid document. <tspan> elements are only valid inside <text> or other <tspan> elements.");
                    }
                    C1056g0 c1056g0 = new C1056g0();
                    c1056g0.f19744a = this.f19662a;
                    c1056g0.f19745b = this.f19663b;
                    g(c1056g0, attributes);
                    j(c1056g0, attributes);
                    f(c1056g0, attributes);
                    k(c1056g0, attributes);
                    this.f19663b.g(c1056g0);
                    this.f19663b = c1056g0;
                    U u15 = c1056g0.f19745b;
                    if (u15 instanceof C1058h0) {
                        c1056g0.f19765r = (C1058h0) u15;
                        return;
                    } else {
                        c1056g0.f19765r = ((InterfaceC1060i0) u15).c();
                        return;
                    }
                case 15:
                    U u16 = this.f19663b;
                    if (u16 == null) {
                        throw new SVGParseException("Invalid document. Root element must be <svg>");
                    }
                    if (!(u16 instanceof j0)) {
                        throw new SVGParseException("Invalid document. <tref> elements are only valid inside <text> or <tspan> elements.");
                    }
                    C1054f0 c1054f0 = new C1054f0();
                    c1054f0.f19744a = this.f19662a;
                    c1054f0.f19745b = this.f19663b;
                    g(c1054f0, attributes);
                    j(c1054f0, attributes);
                    f(c1054f0, attributes);
                    for (int i18 = 0; i18 < attributes.getLength(); i18++) {
                        String strTrim7 = attributes.getValue(i18).trim();
                        if (A0.f19633b[SVGParser$SVGAttr.fromString(attributes.getLocalName(i18)).ordinal()] == 6 && ("".equals(attributes.getURI(i18)) || "http://www.w3.org/1999/xlink".equals(attributes.getURI(i18)))) {
                            c1054f0.f19762n = strTrim7;
                        }
                    }
                    this.f19663b.g(c1054f0);
                    U u17 = c1054f0.f19745b;
                    if (u17 instanceof C1058h0) {
                        c1054f0.f19763o = (C1058h0) u17;
                        return;
                    } else {
                        c1054f0.f19763o = ((InterfaceC1060i0) u17).c();
                        return;
                    }
                case 16:
                    if (this.f19663b == null) {
                        throw new SVGParseException("Invalid document. Root element must be <svg>");
                    }
                    C1050d0 c1050d0 = new C1050d0();
                    c1050d0.f19744a = this.f19662a;
                    c1050d0.f19745b = this.f19663b;
                    g(c1050d0, attributes);
                    j(c1050d0, attributes);
                    l(c1050d0, attributes);
                    f(c1050d0, attributes);
                    this.f19663b.g(c1050d0);
                    this.f19663b = c1050d0;
                    return;
                case 17:
                    if (this.f19663b == null) {
                        throw new SVGParseException("Invalid document. Root element must be <svg>");
                    }
                    C1052e0 c1052e0 = new C1052e0();
                    c1052e0.f19744a = this.f19662a;
                    c1052e0.f19745b = this.f19663b;
                    g(c1052e0, attributes);
                    j(c1052e0, attributes);
                    f(c1052e0, attributes);
                    m(c1052e0, attributes);
                    this.f19663b.g(c1052e0);
                    this.f19663b = c1052e0;
                    return;
                case 18:
                    if (this.f19663b == null) {
                        throw new SVGParseException("Invalid document. Root element must be <svg>");
                    }
                    D d10 = new D();
                    d10.f19744a = this.f19662a;
                    d10.f19745b = this.f19663b;
                    g(d10, attributes);
                    j(d10, attributes);
                    f(d10, attributes);
                    m(d10, attributes);
                    for (int i19 = 0; i19 < attributes.getLength(); i19++) {
                        String strTrim8 = attributes.getValue(i19).trim();
                        switch (A0.f19633b[SVGParser$SVGAttr.fromString(attributes.getLocalName(i19)).ordinal()]) {
                            case 26:
                                d10.f19643q = s(strTrim8);
                                continue;
                                break;
                            case 27:
                                d10.f19644r = s(strTrim8);
                                continue;
                                break;
                            case 28:
                                B bS12 = s(strTrim8);
                                d10.f19645s = bS12;
                                if (bS12.g()) {
                                    throw new SVGParseException("Invalid <marker> element. markerWidth cannot be negative");
                                }
                                continue;
                                break;
                                break;
                            case 29:
                                B bS13 = s(strTrim8);
                                d10.f19646t = bS13;
                                if (bS13.g()) {
                                    throw new SVGParseException("Invalid <marker> element. markerHeight cannot be negative");
                                }
                                continue;
                                break;
                                break;
                            case 30:
                                if ("strokeWidth".equals(strTrim8)) {
                                    d10.f19642p = false;
                                    continue;
                                } else {
                                    if (!"userSpaceOnUse".equals(strTrim8)) {
                                        throw new SVGParseException("Invalid value for attribute markerUnits");
                                    }
                                    d10.f19642p = true;
                                }
                                break;
                            case 31:
                                if ("auto".equals(strTrim8)) {
                                    d10.f19647u = Float.valueOf(Float.NaN);
                                } else {
                                    d10.f19647u = Float.valueOf(p(strTrim8));
                                }
                                break;
                        }
                    }
                    this.f19663b.g(d10);
                    this.f19663b = d10;
                    return;
                case 19:
                    if (this.f19663b == null) {
                        throw new SVGParseException("Invalid document. Root element must be <svg>");
                    }
                    X x = new X();
                    x.f19744a = this.f19662a;
                    x.f19745b = this.f19663b;
                    g(x, attributes);
                    j(x, attributes);
                    h(x, attributes);
                    for (int i20 = 0; i20 < attributes.getLength(); i20++) {
                        String strTrim9 = attributes.getValue(i20).trim();
                        switch (A0.f19633b[SVGParser$SVGAttr.fromString(attributes.getLocalName(i20)).ordinal()]) {
                            case 15:
                                x.f19740m = s(strTrim9);
                                break;
                            case 16:
                                x.f19741n = s(strTrim9);
                                break;
                            case 17:
                                x.f19742o = s(strTrim9);
                                break;
                            case 18:
                                x.f19743p = s(strTrim9);
                                break;
                        }
                    }
                    this.f19663b.g(x);
                    this.f19663b = x;
                    return;
                case 20:
                    if (this.f19663b == null) {
                        throw new SVGParseException("Invalid document. Root element must be <svg>");
                    }
                    C1046b0 c1046b0 = new C1046b0();
                    c1046b0.f19744a = this.f19662a;
                    c1046b0.f19745b = this.f19663b;
                    g(c1046b0, attributes);
                    j(c1046b0, attributes);
                    h(c1046b0, attributes);
                    for (int i21 = 0; i21 < attributes.getLength(); i21++) {
                        String strTrim10 = attributes.getValue(i21).trim();
                        int i22 = A0.f19633b[SVGParser$SVGAttr.fromString(attributes.getLocalName(i21)).ordinal()];
                        if (i22 == 35) {
                            c1046b0.f19754p = s(strTrim10);
                        } else if (i22 != 36) {
                            switch (i22) {
                                case 12:
                                    c1046b0.f19751m = s(strTrim10);
                                    break;
                                case 13:
                                    c1046b0.f19752n = s(strTrim10);
                                    break;
                                case 14:
                                    B bS14 = s(strTrim10);
                                    c1046b0.f19753o = bS14;
                                    if (bS14.g()) {
                                        throw new SVGParseException("Invalid <radialGradient> element. r cannot be negative");
                                    }
                                    break;
                                    break;
                            }
                        } else {
                            c1046b0.f19755q = s(strTrim10);
                        }
                    }
                    this.f19663b.g(c1046b0);
                    this.f19663b = c1046b0;
                    return;
                case 21:
                    U u18 = this.f19663b;
                    if (u18 == null) {
                        throw new SVGParseException("Invalid document. Root element must be <svg>");
                    }
                    if (!(u18 instanceof AbstractC1073w)) {
                        throw new SVGParseException("Invalid document. <stop> elements are only valid inside <linearGradient> or <radialGradient> elements.");
                    }
                    O o3 = new O();
                    o3.f19744a = this.f19662a;
                    o3.f19745b = u18;
                    g(o3, attributes);
                    j(o3, attributes);
                    for (int i23 = 0; i23 < attributes.getLength(); i23++) {
                        String strTrim11 = attributes.getValue(i23).trim();
                        if (A0.f19633b[SVGParser$SVGAttr.fromString(attributes.getLocalName(i23)).ordinal()] == 37) {
                            if (strTrim11.length() == 0) {
                                throw new SVGParseException("Invalid offset value in <stop> (empty string)");
                            }
                            int length = strTrim11.length();
                            if (strTrim11.charAt(strTrim11.length() - 1) == '%') {
                                length--;
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            try {
                                float fO = o(length, strTrim11);
                                float f10 = 100.0f;
                                if (z10) {
                                    fO /= 100.0f;
                                }
                                if (fO < CropImageView.DEFAULT_ASPECT_RATIO) {
                                    f10 = 0.0f;
                                } else if (fO <= 100.0f) {
                                    f10 = fO;
                                }
                                o3.f19684h = Float.valueOf(f10);
                            } catch (NumberFormatException e10) {
                                throw new SVGParseException("Invalid offset value in <stop>: ".concat(strTrim11), e10);
                            }
                        }
                    }
                    this.f19663b.g(o3);
                    this.f19663b = o3;
                    return;
                case 22:
                case 23:
                    this.f19665e = true;
                    this.f19666f = sVGParser$SVGElemFromString;
                    return;
                case 24:
                    if (this.f19663b == null) {
                        throw new SVGParseException("Invalid document. Root element must be <svg>");
                    }
                    r rVar = new r();
                    rVar.f19744a = this.f19662a;
                    rVar.f19745b = this.f19663b;
                    g(rVar, attributes);
                    j(rVar, attributes);
                    l(rVar, attributes);
                    f(rVar, attributes);
                    for (int i24 = 0; i24 < attributes.getLength(); i24++) {
                        String strTrim12 = attributes.getValue(i24).trim();
                        if (A0.f19633b[SVGParser$SVGAttr.fromString(attributes.getLocalName(i24)).ordinal()] == 38) {
                            if ("objectBoundingBox".equals(strTrim12)) {
                                rVar.f19804o = Boolean.FALSE;
                            } else {
                                if (!"userSpaceOnUse".equals(strTrim12)) {
                                    throw new SVGParseException("Invalid value for attribute clipPathUnits");
                                }
                                rVar.f19804o = Boolean.TRUE;
                            }
                        }
                    }
                    this.f19663b.g(rVar);
                    this.f19663b = rVar;
                    return;
                case 25:
                    if (this.f19663b == null) {
                        throw new SVGParseException("Invalid document. Root element must be <svg>");
                    }
                    k0 k0Var = new k0();
                    k0Var.f19744a = this.f19662a;
                    k0Var.f19745b = this.f19663b;
                    g(k0Var, attributes);
                    j(k0Var, attributes);
                    f(k0Var, attributes);
                    for (int i25 = 0; i25 < attributes.getLength(); i25++) {
                        String strTrim13 = attributes.getValue(i25).trim();
                        int i26 = A0.f19633b[SVGParser$SVGAttr.fromString(attributes.getLocalName(i25)).ordinal()];
                        if (i26 != 6) {
                            if (i26 == 39) {
                                k0Var.f19775o = s(strTrim13);
                            }
                        } else if ("".equals(attributes.getURI(i25)) || "http://www.w3.org/1999/xlink".equals(attributes.getURI(i25))) {
                            k0Var.f19774n = strTrim13;
                        }
                    }
                    this.f19663b.g(k0Var);
                    this.f19663b = k0Var;
                    U u19 = k0Var.f19745b;
                    if (u19 instanceof C1058h0) {
                        k0Var.f19776p = (C1058h0) u19;
                        return;
                    } else {
                        k0Var.f19776p = ((InterfaceC1060i0) u19).c();
                        return;
                    }
                case 26:
                    if (this.f19663b == null) {
                        throw new SVGParseException("Invalid document. Root element must be <svg>");
                    }
                    J j = new J();
                    j.f19744a = this.f19662a;
                    j.f19745b = this.f19663b;
                    g(j, attributes);
                    j(j, attributes);
                    f(j, attributes);
                    m(j, attributes);
                    for (int i27 = 0; i27 < attributes.getLength(); i27++) {
                        String strTrim14 = attributes.getValue(i27).trim();
                        int i28 = A0.f19633b[SVGParser$SVGAttr.fromString(attributes.getLocalName(i27)).ordinal()];
                        if (i28 == 1) {
                            j.f19673s = s(strTrim14);
                        } else if (i28 == 2) {
                            j.f19674t = s(strTrim14);
                        } else if (i28 == 3) {
                            B bS15 = s(strTrim14);
                            j.f19675u = bS15;
                            if (bS15.g()) {
                                throw new SVGParseException("Invalid <pattern> element. width cannot be negative");
                            }
                        } else if (i28 == 4) {
                            B bS16 = s(strTrim14);
                            j.f19676v = bS16;
                            if (bS16.g()) {
                                throw new SVGParseException("Invalid <pattern> element. height cannot be negative");
                            }
                        } else if (i28 != 6) {
                            switch (i28) {
                                case 40:
                                    if (!"objectBoundingBox".equals(strTrim14)) {
                                        if (!"userSpaceOnUse".equals(strTrim14)) {
                                            throw new SVGParseException("Invalid value for attribute patternUnits");
                                        }
                                        j.f19670p = Boolean.TRUE;
                                    } else {
                                        j.f19670p = Boolean.FALSE;
                                    }
                                    break;
                                case 41:
                                    if (!"objectBoundingBox".equals(strTrim14)) {
                                        if (!"userSpaceOnUse".equals(strTrim14)) {
                                            throw new SVGParseException("Invalid value for attribute patternContentUnits");
                                        }
                                        j.f19671q = Boolean.TRUE;
                                    } else {
                                        j.f19671q = Boolean.FALSE;
                                    }
                                    break;
                                case 42:
                                    j.f19672r = z(strTrim14);
                                    break;
                            }
                        } else if ("".equals(attributes.getURI(i27)) || "http://www.w3.org/1999/xlink".equals(attributes.getURI(i27))) {
                            j.w = strTrim14;
                        }
                    }
                    this.f19663b.g(j);
                    this.f19663b = j;
                    return;
                case 27:
                    if (this.f19663b == null) {
                        throw new SVGParseException("Invalid document. Root element must be <svg>");
                    }
                    A a2 = new A();
                    a2.f19744a = this.f19662a;
                    a2.f19745b = this.f19663b;
                    g(a2, attributes);
                    j(a2, attributes);
                    l(a2, attributes);
                    f(a2, attributes);
                    for (int i29 = 0; i29 < attributes.getLength(); i29++) {
                        String strTrim15 = attributes.getValue(i29).trim();
                        int i30 = A0.f19633b[SVGParser$SVGAttr.fromString(attributes.getLocalName(i29)).ordinal()];
                        if (i30 == 1) {
                            a2.f19627p = s(strTrim15);
                        } else if (i30 == 2) {
                            a2.f19628q = s(strTrim15);
                        } else if (i30 == 3) {
                            B bS17 = s(strTrim15);
                            a2.f19629r = bS17;
                            if (bS17.g()) {
                                throw new SVGParseException("Invalid <use> element. width cannot be negative");
                            }
                        } else if (i30 == 4) {
                            B bS18 = s(strTrim15);
                            a2.f19630s = bS18;
                            if (bS18.g()) {
                                throw new SVGParseException("Invalid <use> element. height cannot be negative");
                            }
                        } else if (i30 != 6) {
                            if (i30 == 7) {
                                x(a2, strTrim15);
                            }
                        } else if ("".equals(attributes.getURI(i29)) || "http://www.w3.org/1999/xlink".equals(attributes.getURI(i29))) {
                            a2.f19626o = strTrim15;
                        }
                    }
                    this.f19663b.g(a2);
                    this.f19663b = a2;
                    return;
                case 28:
                    if (this.f19663b == null) {
                        throw new SVGParseException("Invalid document. Root element must be <svg>");
                    }
                    o0 o0Var = new o0();
                    o0Var.f19744a = this.f19662a;
                    o0Var.f19745b = this.f19663b;
                    g(o0Var, attributes);
                    f(o0Var, attributes);
                    m(o0Var, attributes);
                    this.f19663b.g(o0Var);
                    this.f19663b = o0Var;
                    return;
                case 29:
                    if (this.f19663b == null) {
                        throw new SVGParseException("Invalid document. Root element must be <svg>");
                    }
                    E e11 = new E();
                    e11.f19744a = this.f19662a;
                    e11.f19745b = this.f19663b;
                    g(e11, attributes);
                    j(e11, attributes);
                    f(e11, attributes);
                    for (int i31 = 0; i31 < attributes.getLength(); i31++) {
                        String strTrim16 = attributes.getValue(i31).trim();
                        int i32 = A0.f19633b[SVGParser$SVGAttr.fromString(attributes.getLocalName(i31)).ordinal()];
                        if (i32 == 1) {
                            s(strTrim16);
                        } else if (i32 == 2) {
                            s(strTrim16);
                        } else if (i32 == 3) {
                            B bS19 = s(strTrim16);
                            e11.f19651p = bS19;
                            if (bS19.g()) {
                                throw new SVGParseException("Invalid <mask> element. width cannot be negative");
                            }
                        } else if (i32 == 4) {
                            B bS20 = s(strTrim16);
                            e11.f19652q = bS20;
                            if (bS20.g()) {
                                throw new SVGParseException("Invalid <mask> element. height cannot be negative");
                            }
                        } else if (i32 != 43) {
                            if (i32 != 44) {
                                continue;
                            } else if ("objectBoundingBox".equals(strTrim16)) {
                                e11.f19650o = Boolean.FALSE;
                            } else {
                                if (!"userSpaceOnUse".equals(strTrim16)) {
                                    throw new SVGParseException("Invalid value for attribute maskContentUnits");
                                }
                                e11.f19650o = Boolean.TRUE;
                            }
                        } else if ("objectBoundingBox".equals(strTrim16)) {
                            e11.f19649n = Boolean.FALSE;
                        } else {
                            if (!"userSpaceOnUse".equals(strTrim16)) {
                                throw new SVGParseException("Invalid value for attribute maskUnits");
                            }
                            e11.f19649n = Boolean.TRUE;
                        }
                    }
                    this.f19663b.g(e11);
                    this.f19663b = e11;
                    return;
                case 30:
                    if (this.f19663b == null) {
                        throw new SVGParseException("Invalid document. Root element must be <svg>");
                    }
                    String str4 = "all";
                    boolean zEquals = true;
                    for (int i33 = 0; i33 < attributes.getLength(); i33++) {
                        String strTrim17 = attributes.getValue(i33).trim();
                        int i34 = A0.f19633b[SVGParser$SVGAttr.fromString(attributes.getLocalName(i33)).ordinal()];
                        if (i34 == 88) {
                            zEquals = strTrim17.equals("text/css");
                        } else if (i34 == 89) {
                            str4 = strTrim17;
                        }
                    }
                    if (zEquals) {
                        CSSParser$MediaType cSSParser$MediaType = CSSParser$MediaType.screen;
                        C1047c c1047c = new C1047c(str4);
                        c1047c.y();
                        for (CSSParser$MediaType cSSParser$MediaType2 : C1064m.c(c1047c)) {
                            if (cSSParser$MediaType2 == CSSParser$MediaType.all || cSSParser$MediaType2 == cSSParser$MediaType) {
                                this.f19668h = true;
                                return;
                            }
                        }
                    }
                    this.c = true;
                    this.f19664d = 1;
                    return;
                case 31:
                    U u20 = this.f19663b;
                    if (u20 == null) {
                        throw new SVGParseException("Invalid document. Root element must be <svg>");
                    }
                    N n6 = new N();
                    n6.f19744a = this.f19662a;
                    n6.f19745b = u20;
                    g(n6, attributes);
                    j(n6, attributes);
                    this.f19663b.g(n6);
                    this.f19663b = n6;
                    return;
                default:
                    this.c = true;
                    this.f19664d = 1;
                    return;
            }
        }
    }

    public final void G(String str) {
        if (this.c) {
            return;
        }
        if (this.f19665e) {
            if (this.f19667g == null) {
                this.f19667g = new StringBuilder(str.length());
            }
            this.f19667g.append(str);
        } else if (this.f19668h) {
            if (this.f19669i == null) {
                this.f19669i = new StringBuilder(str.length());
            }
            this.f19669i.append(str);
        } else if (this.f19663b instanceof j0) {
            a(str);
        }
    }

    public final void H(char[] cArr, int i3, int i10) {
        if (this.c) {
            return;
        }
        if (this.f19665e) {
            if (this.f19667g == null) {
                this.f19667g = new StringBuilder(i10);
            }
            this.f19667g.append(cArr, i3, i10);
        } else if (this.f19668h) {
            if (this.f19669i == null) {
                this.f19669i = new StringBuilder(i10);
            }
            this.f19669i.append(cArr, i3, i10);
        } else if (this.f19663b instanceof j0) {
            a(new String(cArr, i3, i10));
        }
    }

    public final void a(String str) {
        T t3 = (T) this.f19663b;
        int size = t3.f19732i.size();
        Y y6 = size == 0 ? null : (Y) t3.f19732i.get(size - 1);
        if (y6 instanceof m0) {
            m0 m0Var = (m0) y6;
            m0Var.c = d1.p(m0Var.c, str, new StringBuilder());
        } else {
            U u3 = this.f19663b;
            m0 m0Var2 = new m0();
            m0Var2.c = str;
            u3.g(m0Var2);
        }
    }

    public final void c(String str, String str2, String str3) {
        if (this.c) {
            int i3 = this.f19664d - 1;
            this.f19664d = i3;
            if (i3 == 0) {
                this.c = false;
                return;
            }
        }
        if ("http://www.w3.org/2000/svg".equals(str) || "".equals(str)) {
            if (str2.length() <= 0) {
                str2 = str3;
            }
            int i10 = A0.f19632a[SVGParser$SVGElem.fromString(str2).ordinal()];
            if (i10 != 1 && i10 != 2 && i10 != 4 && i10 != 5 && i10 != 13 && i10 != 14) {
                switch (i10) {
                    case 22:
                    case 23:
                        this.f19665e = false;
                        if (this.f19667g != null) {
                            SVGParser$SVGElem sVGParser$SVGElem = this.f19666f;
                            if (sVGParser$SVGElem == SVGParser$SVGElem.title || sVGParser$SVGElem == SVGParser$SVGElem.desc) {
                                this.f19662a.getClass();
                            }
                            this.f19667g.setLength(0);
                        }
                        break;
                    case 30:
                        StringBuilder sb2 = this.f19669i;
                        if (sb2 != null) {
                            this.f19668h = false;
                            String string = sb2.toString();
                            CSSParser$MediaType cSSParser$MediaType = CSSParser$MediaType.screen;
                            CSSParser$Source cSSParser$Source = CSSParser$Source.Document;
                            C1064m c1064m = new C1064m();
                            c1064m.c = false;
                            c1064m.f19784a = cSSParser$MediaType;
                            c1064m.f19785b = cSSParser$Source;
                            p0 p0Var = this.f19662a;
                            C1047c c1047c = new C1047c(string);
                            c1047c.y();
                            p0Var.f19798b.b(c1064m.e(c1047c));
                            this.f19669i.setLength(0);
                        }
                        break;
                }
                return;
            }
            this.f19663b = ((Y) this.f19663b).f19745b;
        }
    }
}
