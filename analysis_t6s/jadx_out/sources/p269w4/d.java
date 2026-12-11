package p269w4;

import A3.e;
import C4.AbstractC0166a;
import C4.AbstractC0167b;
import C4.G;
import C4.p;
import I2.b;
import android.text.Layout;
import android.text.TextUtils;
import android.util.Log;
import com.alibaba.sdk.android.oss.common.OSSHeaders;
import com.google.android.exoplayer2.text.SubtitleDecoderException;
import com.google.common.base.y;
import com.google.common.collect.AbstractC1187a2;
import com.google.common.collect.C1307y3;
import com.google.common.collect.I1;
import com.google.common.collect.ImmutableSet;
import com.luck.picture.lib.config.PictureMimeType;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.eclipse.paho.client.mqttv3.MqttTopic;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;
import p182o4.c;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class d extends c {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final Pattern f38091n = Pattern.compile("^([0-9][0-9]+):([0-9][0-9]):([0-9][0-9])(?:(\\.[0-9]+)|:([0-9][0-9])(?:\\.([0-9]+))?)?$");

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final Pattern f38092o = Pattern.compile("^([0-9]+(?:\\.[0-9]+)?)(h|m|s|ms|f|t)$");

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final Pattern f38093p = Pattern.compile("^(([0-9]*.)?[0-9]+)(px|em|%)$");

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final Pattern f38094q = Pattern.compile("^([-+]?\\d+\\.?\\d*?)%$");

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final Pattern f38095r = Pattern.compile("^(\\d+\\.?\\d*?)% (\\d+\\.?\\d*?)%$");

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final Pattern f38096s = Pattern.compile("^(\\d+\\.?\\d*?)px (\\d+\\.?\\d*?)px$");

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final Pattern f38097t = Pattern.compile("^(\\d+) (\\d+)$");

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final c f38098u = new c(1, 30.0f, 1);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final e f38099v = new e(15, 11);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final XmlPullParserFactory f38100m;

    public d() {
        try {
            XmlPullParserFactory xmlPullParserFactoryNewInstance = XmlPullParserFactory.newInstance();
            this.f38100m = xmlPullParserFactoryNewInstance;
            xmlPullParserFactoryNewInstance.setNamespaceAware(true);
        } catch (XmlPullParserException e10) {
            throw new RuntimeException("Couldn't create XmlPullParserFactory instance", e10);
        }
    }

    public static g h(g gVar) {
        return gVar == null ? new g() : gVar;
    }

    public static boolean i(String str) {
        return str.equals("tt") || str.equals("head") || str.equals("body") || str.equals("div") || str.equals("p") || str.equals("span") || str.equals("br") || str.equals("style") || str.equals("styling") || str.equals("layout") || str.equals("region") || str.equals("metadata") || str.equals(PictureMimeType.MIME_TYPE_PREFIX_IMAGE) || str.equals("data") || str.equals("information");
    }

    public static e j(XmlPullParser xmlPullParser, e eVar) throws SubtitleDecoderException {
        String attributeValue = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "cellResolution");
        if (attributeValue == null) {
            return eVar;
        }
        Matcher matcher = f38097t.matcher(attributeValue);
        if (!matcher.matches()) {
            Log.w("TtmlDecoder", attributeValue.length() != 0 ? "Ignoring malformed cell resolution: ".concat(attributeValue) : new String("Ignoring malformed cell resolution: "));
            return eVar;
        }
        try {
            String strGroup = matcher.group(1);
            strGroup.getClass();
            int i3 = Integer.parseInt(strGroup);
            String strGroup2 = matcher.group(2);
            strGroup2.getClass();
            int i10 = Integer.parseInt(strGroup2);
            if (i3 != 0 && i10 != 0) {
                return new e(i10, 11);
            }
            StringBuilder sb2 = new StringBuilder(47);
            sb2.append("Invalid cell resolution ");
            sb2.append(i3);
            sb2.append(" ");
            sb2.append(i10);
            throw new SubtitleDecoderException(sb2.toString());
        } catch (NumberFormatException unused) {
            Log.w("TtmlDecoder", attributeValue.length() != 0 ? "Ignoring malformed cell resolution: ".concat(attributeValue) : new String("Ignoring malformed cell resolution: "));
            return eVar;
        }
    }

    public static void k(String str, g gVar) throws SubtitleDecoderException {
        Matcher matcher;
        int i3 = G.f575a;
        String[] strArrSplit = str.split("\\s+", -1);
        int length = strArrSplit.length;
        Pattern pattern = f38093p;
        if (length == 1) {
            matcher = pattern.matcher(str);
        } else {
            if (strArrSplit.length != 2) {
                int length2 = strArrSplit.length;
                StringBuilder sb2 = new StringBuilder(52);
                sb2.append("Invalid number of entries for fontSize: ");
                sb2.append(length2);
                sb2.append(".");
                throw new SubtitleDecoderException(sb2.toString());
            }
            matcher = pattern.matcher(strArrSplit[1]);
            Log.w("TtmlDecoder", "Multiple values in fontSize attribute. Picking the second value for vertical font size and ignoring the first.");
        }
        if (!matcher.matches()) {
            StringBuilder sb3 = new StringBuilder(str.length() + 36);
            sb3.append("Invalid expression for fontSize: '");
            sb3.append(str);
            sb3.append("'.");
            throw new SubtitleDecoderException(sb3.toString());
        }
        String strGroup = matcher.group(3);
        strGroup.getClass();
        switch (strGroup) {
            case "%":
                gVar.j = 3;
                break;
            case "em":
                gVar.j = 2;
                break;
            case "px":
                gVar.j = 1;
                break;
            default:
                StringBuilder sb4 = new StringBuilder(strGroup.length() + 30);
                sb4.append("Invalid unit for fontSize: '");
                sb4.append(strGroup);
                sb4.append("'.");
                throw new SubtitleDecoderException(sb4.toString());
        }
        String strGroup2 = matcher.group(1);
        strGroup2.getClass();
        gVar.k = Float.parseFloat(strGroup2);
    }

    public static c l(XmlPullParser xmlPullParser) throws SubtitleDecoderException {
        float f10;
        String attributeValue = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "frameRate");
        int i3 = attributeValue != null ? Integer.parseInt(attributeValue) : 30;
        String attributeValue2 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "frameRateMultiplier");
        if (attributeValue2 != null) {
            int i10 = G.f575a;
            String[] strArrSplit = attributeValue2.split(" ", -1);
            if (strArrSplit.length != 2) {
                throw new SubtitleDecoderException("frameRateMultiplier doesn't have 2 parts");
            }
            f10 = Integer.parseInt(strArrSplit[0]) / Integer.parseInt(strArrSplit[1]);
        } else {
            f10 = 1.0f;
        }
        c cVar = f38098u;
        int i11 = cVar.f38090b;
        String attributeValue3 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "subFrameRate");
        if (attributeValue3 != null) {
            i11 = Integer.parseInt(attributeValue3);
        }
        int i12 = cVar.c;
        String attributeValue4 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "tickRate");
        if (attributeValue4 != null) {
            i12 = Integer.parseInt(attributeValue4);
        }
        return new c(i11, i3 * f10, i12);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:100:0x0207  */
    /* JADX WARN: Code duplicated, block: B:107:0x022b  */
    /* JADX WARN: Code duplicated, block: B:109:0x0235  */
    /* JADX WARN: Code duplicated, block: B:110:0x023a  */
    /* JADX WARN: Code duplicated, block: B:112:0x0244  */
    /* JADX WARN: Code duplicated, block: B:139:0x0116 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:141:0x0165 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:49:0x0106  */
    /* JADX WARN: Code duplicated, block: B:59:0x0147  */
    /* JADX WARN: Code duplicated, block: B:61:0x014d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:62:0x014f  */
    /* JADX WARN: Code duplicated, block: B:64:0x0155  */
    /* JADX WARN: Code duplicated, block: B:65:0x015a  */
    /* JADX WARN: Code duplicated, block: B:71:0x018f  */
    /* JADX WARN: Code duplicated, block: B:73:0x019e  */
    /* JADX WARN: Code duplicated, block: B:76:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:77:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:78:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:81:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:83:0x01db  */
    /* JADX WARN: Code duplicated, block: B:84:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:87:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:88:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:91:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:92:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:95:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:98:0x0201  */
    /* JADX WARN: Code duplicated, block: B:99:0x0204 A[PHI: r14
  0x0204: PHI (r14v2 int) = (r14v1 int), (r14v0 int) binds: [B:100:0x0207, B:96:0x01fd] A[DONT_GENERATE, DONT_INLINE]] */
    public static void m(XmlPullParser xmlPullParser, HashMap map, e eVar, p pVar, HashMap map2, HashMap map3) throws XmlPullParserException, IOException {
        String strO;
        float f10;
        float f11;
        String strO2;
        Matcher matcher;
        Matcher matcher2;
        float f12;
        float f13;
        String strO3;
        float f14;
        int i3;
        String strO4;
        int i10;
        f fVar;
        String strB;
        String strB2;
        String str;
        String str2;
        String[] strArrSplit;
        do {
            xmlPullParser.next();
            if (AbstractC0166a.r(xmlPullParser, "style")) {
                String strO5 = AbstractC0166a.o(xmlPullParser, "style");
                g gVarO = o(xmlPullParser, new g());
                if (strO5 != null) {
                    String strTrim = strO5.trim();
                    if (strTrim.isEmpty()) {
                        strArrSplit = new String[0];
                    } else {
                        int i11 = G.f575a;
                        strArrSplit = strTrim.split("\\s+", -1);
                    }
                    for (String str3 : strArrSplit) {
                        gVarO.a((g) map.get(str3));
                    }
                }
                String str4 = gVarO.f38127l;
                if (str4 != null) {
                    map.put(str4, gVarO);
                }
            } else if (AbstractC0166a.r(xmlPullParser, "region")) {
                String strO6 = AbstractC0166a.o(xmlPullParser, "id");
                if (strO6 != null) {
                    String strO7 = AbstractC0166a.o(xmlPullParser, OSSHeaders.ORIGIN);
                    if (strO7 != null) {
                        Pattern pattern = f38095r;
                        Matcher matcher3 = pattern.matcher(strO7);
                        Pattern pattern2 = f38096s;
                        Matcher matcher4 = pattern2.matcher(strO7);
                        int i12 = 2;
                        if (matcher3.matches()) {
                            try {
                                String strGroup = matcher3.group(1);
                                strGroup.getClass();
                                f10 = Float.parseFloat(strGroup) / 100.0f;
                                String strGroup2 = matcher3.group(2);
                                strGroup2.getClass();
                                f11 = Float.parseFloat(strGroup2) / 100.0f;
                                strO2 = AbstractC0166a.o(xmlPullParser, "extent");
                                if (strO2 != null) {
                                    matcher = pattern.matcher(strO2);
                                    matcher2 = pattern2.matcher(strO2);
                                    if (matcher.matches()) {
                                        try {
                                            String strGroup3 = matcher.group(1);
                                            strGroup3.getClass();
                                            f12 = Float.parseFloat(strGroup3) / 100.0f;
                                            String strGroup4 = matcher.group(2);
                                            strGroup4.getClass();
                                            f13 = Float.parseFloat(strGroup4) / 100.0f;
                                        } catch (NumberFormatException unused) {
                                            Log.w("TtmlDecoder", strO7.length() != 0 ? "Ignoring region with malformed extent: ".concat(strO7) : new String("Ignoring region with malformed extent: "));
                                            fVar = null;
                                        }
                                    } else if (matcher2.matches()) {
                                        if (strO7.length() != 0) {
                                            str = "Ignoring region with unsupported extent: ".concat(strO7);
                                        } else {
                                            str = new String("Ignoring region with unsupported extent: ");
                                        }
                                        Log.w("TtmlDecoder", str);
                                    } else if (pVar == null) {
                                        if (strO7.length() != 0) {
                                            str2 = "Ignoring region with missing tts:extent: ".concat(strO7);
                                        } else {
                                            str2 = new String("Ignoring region with missing tts:extent: ");
                                        }
                                        Log.w("TtmlDecoder", str2);
                                    } else {
                                        try {
                                            String strGroup5 = matcher2.group(1);
                                            strGroup5.getClass();
                                            int i13 = Integer.parseInt(strGroup5);
                                            String strGroup6 = matcher2.group(2);
                                            strGroup6.getClass();
                                            int i14 = Integer.parseInt(strGroup6);
                                            f12 = i13 / pVar.f619b;
                                            f13 = i14 / pVar.c;
                                        } catch (NumberFormatException unused2) {
                                            Log.w("TtmlDecoder", strO7.length() != 0 ? "Ignoring region with malformed extent: ".concat(strO7) : new String("Ignoring region with malformed extent: "));
                                            fVar = null;
                                        }
                                    }
                                    float f15 = f12;
                                    strO3 = AbstractC0166a.o(xmlPullParser, "displayAlign");
                                    if (strO3 != null) {
                                        strB2 = y.B(strO3);
                                        strB2.getClass();
                                        if (!strB2.equals("center")) {
                                            f14 = f11 + (f13 / 2.0f);
                                            i3 = 1;
                                        } else if (strB2.equals("after")) {
                                            f14 = f11 + f13;
                                            i3 = 2;
                                        } else {
                                            f14 = f11;
                                            i3 = 0;
                                        }
                                    } else {
                                        f14 = f11;
                                        i3 = 0;
                                    }
                                    float f16 = 1.0f / eVar.f55b;
                                    strO4 = AbstractC0166a.o(xmlPullParser, "writingMode");
                                    if (strO4 != null) {
                                        strB = y.B(strO4);
                                        strB.getClass();
                                        switch (strB) {
                                            case "tb":
                                            case "tblr":
                                                i10 = i12;
                                                break;
                                            case "tbrl":
                                                i10 = 1;
                                                break;
                                            default:
                                                i12 = Integer.MIN_VALUE;
                                                i10 = i12;
                                                break;
                                        }
                                    } else {
                                        i12 = Integer.MIN_VALUE;
                                        i10 = i12;
                                    }
                                    fVar = new f(strO6, f10, f14, 0, i3, f15, f13, 1, f16, i10);
                                } else {
                                    Log.w("TtmlDecoder", "Ignoring region without an extent");
                                }
                            } catch (NumberFormatException unused3) {
                                Log.w("TtmlDecoder", strO7.length() != 0 ? "Ignoring region with malformed origin: ".concat(strO7) : new String("Ignoring region with malformed origin: "));
                            }
                        } else if (!matcher4.matches()) {
                            Log.w("TtmlDecoder", strO7.length() != 0 ? "Ignoring region with unsupported origin: ".concat(strO7) : new String("Ignoring region with unsupported origin: "));
                        } else if (pVar == null) {
                            Log.w("TtmlDecoder", strO7.length() != 0 ? "Ignoring region with missing tts:extent: ".concat(strO7) : new String("Ignoring region with missing tts:extent: "));
                        } else {
                            try {
                                String strGroup7 = matcher4.group(1);
                                strGroup7.getClass();
                                int i15 = Integer.parseInt(strGroup7);
                                String strGroup8 = matcher4.group(2);
                                strGroup8.getClass();
                                int i16 = Integer.parseInt(strGroup8);
                                float f17 = i15 / pVar.f619b;
                                f11 = i16 / pVar.c;
                                f10 = f17;
                                strO2 = AbstractC0166a.o(xmlPullParser, "extent");
                                if (strO2 != null) {
                                    matcher = pattern.matcher(strO2);
                                    matcher2 = pattern2.matcher(strO2);
                                    if (matcher.matches()) {
                                        String strGroup9 = matcher.group(1);
                                        strGroup9.getClass();
                                        f12 = Float.parseFloat(strGroup9) / 100.0f;
                                        String strGroup10 = matcher.group(2);
                                        strGroup10.getClass();
                                        f13 = Float.parseFloat(strGroup10) / 100.0f;
                                    } else if (matcher2.matches()) {
                                        if (strO7.length() != 0) {
                                            str = "Ignoring region with unsupported extent: ".concat(strO7);
                                        } else {
                                            str = new String("Ignoring region with unsupported extent: ");
                                        }
                                        Log.w("TtmlDecoder", str);
                                    } else if (pVar == null) {
                                        if (strO7.length() != 0) {
                                            str2 = "Ignoring region with missing tts:extent: ".concat(strO7);
                                        } else {
                                            str2 = new String("Ignoring region with missing tts:extent: ");
                                        }
                                        Log.w("TtmlDecoder", str2);
                                    } else {
                                        String strGroup11 = matcher2.group(1);
                                        strGroup11.getClass();
                                        int i17 = Integer.parseInt(strGroup11);
                                        String strGroup12 = matcher2.group(2);
                                        strGroup12.getClass();
                                        int i18 = Integer.parseInt(strGroup12);
                                        f12 = i17 / pVar.f619b;
                                        f13 = i18 / pVar.c;
                                    }
                                    float f18 = f12;
                                    strO3 = AbstractC0166a.o(xmlPullParser, "displayAlign");
                                    if (strO3 != null) {
                                        strB2 = y.B(strO3);
                                        strB2.getClass();
                                        if (!strB2.equals("center")) {
                                            f14 = f11 + (f13 / 2.0f);
                                            i3 = 1;
                                        } else if (strB2.equals("after")) {
                                            f14 = f11;
                                            i3 = 0;
                                        } else {
                                            f14 = f11 + f13;
                                            i3 = 2;
                                        }
                                    } else {
                                        f14 = f11;
                                        i3 = 0;
                                    }
                                    float f19 = 1.0f / eVar.f55b;
                                    strO4 = AbstractC0166a.o(xmlPullParser, "writingMode");
                                    if (strO4 != null) {
                                        strB = y.B(strO4);
                                        strB.getClass();
                                        switch (strB) {
                                            case 3694:
                                                if (!strB.equals("tb")) {
                                                }
                                                break;
                                            case 3553396:
                                                if (!strB.equals("tblr")) {
                                                }
                                                break;
                                            case 3553576:
                                                if (!strB.equals("tbrl")) {
                                                }
                                                break;
                                            default:
                                                break;
                                        }
                                        /*  JADX ERROR: Method code generation error
                                            java.lang.NullPointerException: Switch insn not found in header
                                            	at java.base/java.util.Objects.requireNonNull(Objects.java:235)
                                            	at jadx.core.codegen.RegionGen.makeSwitch(RegionGen.java:246)
                                            	at jadx.core.dex.regions.SwitchRegion.generate(SwitchRegion.java:90)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                            	at jadx.core.codegen.RegionGen.makeTryCatch(RegionGen.java:320)
                                            	at jadx.core.dex.regions.TryCatchRegion.generate(TryCatchRegion.java:85)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:140)
                                            	at jadx.core.codegen.RegionGen.connectElseIf(RegionGen.java:157)
                                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:136)
                                            	at jadx.core.codegen.RegionGen.connectElseIf(RegionGen.java:157)
                                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:136)
                                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                            	at jadx.core.codegen.RegionGen.connectElseIf(RegionGen.java:157)
                                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:136)
                                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                            	at jadx.core.codegen.RegionGen.makeLoop(RegionGen.java:216)
                                            	at jadx.core.dex.regions.loops.LoopRegion.generate(LoopRegion.java:173)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                                            	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                                            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                                            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                                            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                                            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
                                            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
                                            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                                            	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:258)
                                            */
                                        /*
                                            Method dump skipped, instruction units count: 738
                                            To view this dump add '--comments-level debug' option
                                        */
                                        throw new UnsupportedOperationException("Method not decompiled: p269w4.d.m(org.xmlpull.v1.XmlPullParser, java.util.HashMap, A3.e, C4.p, java.util.HashMap, java.util.HashMap):void");
                                    }

                                    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                                    /* JADX WARN: Code duplicated, block: B:6:0x003c  */
                                    public static e n(XmlPullParser xmlPullParser, e eVar, HashMap map, c cVar) throws SubtitleDecoderException {
                                        long j;
                                        String[] strArrSplit;
                                        int attributeCount = xmlPullParser.getAttributeCount();
                                        String[] strArr = null;
                                        g gVarO = o(xmlPullParser, null);
                                        String strSubstring = null;
                                        String str = "";
                                        long jP = -9223372036854775807L;
                                        long jP2 = -9223372036854775807L;
                                        long jP3 = -9223372036854775807L;
                                        for (int i3 = 0; i3 < attributeCount; i3++) {
                                            String attributeName = xmlPullParser.getAttributeName(i3);
                                            String attributeValue = xmlPullParser.getAttributeValue(i3);
                                            attributeName.getClass();
                                            switch (attributeName) {
                                                case "region":
                                                    if (map.containsKey(attributeValue)) {
                                                        str = attributeValue;
                                                        continue;
                                                    }
                                                    break;
                                                case "dur":
                                                    jP3 = p(attributeValue, cVar);
                                                    break;
                                                case "end":
                                                    jP2 = p(attributeValue, cVar);
                                                    break;
                                                case "begin":
                                                    jP = p(attributeValue, cVar);
                                                    break;
                                                case "style":
                                                    String strTrim = attributeValue.trim();
                                                    if (strTrim.isEmpty()) {
                                                        strArrSplit = new String[0];
                                                    } else {
                                                        int i10 = G.f575a;
                                                        strArrSplit = strTrim.split("\\s+", -1);
                                                    }
                                                    if (strArrSplit.length > 0) {
                                                        strArr = strArrSplit;
                                                        break;
                                                    }
                                                    break;
                                                case "backgroundImage":
                                                    if (attributeValue.startsWith(MqttTopic.MULTI_LEVEL_WILDCARD)) {
                                                        strSubstring = attributeValue.substring(1);
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                        if (eVar != null) {
                                            long j2 = eVar.f38103d;
                                            if (j2 != -9223372036854775807L) {
                                                if (jP != -9223372036854775807L) {
                                                    jP += j2;
                                                }
                                                if (jP2 != -9223372036854775807L) {
                                                    jP2 += j2;
                                                }
                                            }
                                        }
                                        if (jP2 != -9223372036854775807L) {
                                            j = jP2;
                                        } else {
                                            if (jP3 != -9223372036854775807L) {
                                                jP2 = jP + jP3;
                                            } else if (eVar != null) {
                                                long j3 = eVar.f38104e;
                                                if (j3 != -9223372036854775807L) {
                                                    j = j3;
                                                }
                                            }
                                            j = jP2;
                                        }
                                        return new e(xmlPullParser.getName(), null, jP, j, gVarO, strArr, str, strSubstring, eVar);
                                    }

                                    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                                    /* JADX WARN: Code duplicated, block: B:116:0x019d  */
                                    /* JADX WARN: Code duplicated, block: B:141:0x020a  */
                                    /* JADX WARN: Code duplicated, block: B:143:0x021e  */
                                    /* JADX WARN: Code duplicated, block: B:149:0x022c  */
                                    /* JADX WARN: Code duplicated, block: B:152:0x023a  */
                                    /* JADX WARN: Code duplicated, block: B:157:0x025a  */
                                    /* JADX WARN: Code duplicated, block: B:159:0x0267  */
                                    /* JADX WARN: Code duplicated, block: B:160:0x026c  */
                                    /* JADX WARN: Code duplicated, block: B:163:0x0278  */
                                    /* JADX WARN: Code duplicated, block: B:166:0x027e  */
                                    /* JADX WARN: Code duplicated, block: B:169:0x0288  */
                                    /* JADX WARN: Code duplicated, block: B:173:0x029a  */
                                    /* JADX WARN: Code duplicated, block: B:174:0x029f  */
                                    /* JADX WARN: Code duplicated, block: B:177:0x02ab  */
                                    /* JADX WARN: Code duplicated, block: B:179:0x02b0  */
                                    /* JADX WARN: Code duplicated, block: B:182:0x02b6  */
                                    /* JADX WARN: Code duplicated, block: B:185:0x02c0  */
                                    /* JADX WARN: Code duplicated, block: B:187:0x02c8  */
                                    /* JADX WARN: Code duplicated, block: B:188:0x02ca  */
                                    /* JADX WARN: Code duplicated, block: B:6:0x001e  */
                                    /* JADX WARN: Code duplicated, block: B:72:0x0103  */
                                    public static g o(XmlPullParser xmlPullParser, g gVar) {
                                        byte b10;
                                        int i3;
                                        C1307y3 c1307y3I;
                                        C1307y3 c1307y3I2;
                                        C1307y3 c1307y3I3;
                                        I1 i10;
                                        Object next;
                                        String str;
                                        int iHashCode;
                                        I1 i11;
                                        Object next2;
                                        String str2;
                                        int iHashCode2;
                                        int i12;
                                        b bVar;
                                        String str3;
                                        int iHashCode3;
                                        int attributeCount = xmlPullParser.getAttributeCount();
                                        g gVarH = gVar;
                                        for (int i13 = 0; i13 < attributeCount; i13++) {
                                            String attributeValue = xmlPullParser.getAttributeValue(i13);
                                            String attributeName = xmlPullParser.getAttributeName(i13);
                                            attributeName.getClass();
                                            switch (attributeName) {
                                                case "fontStyle":
                                                    b10 = 0;
                                                    break;
                                                case "fontFamily":
                                                    b10 = 1;
                                                    break;
                                                case "textAlign":
                                                    b10 = 2;
                                                    break;
                                                case "textDecoration":
                                                    b10 = 3;
                                                    break;
                                                case "fontWeight":
                                                    b10 = 4;
                                                    break;
                                                case "id":
                                                    b10 = 5;
                                                    break;
                                                case "ruby":
                                                    b10 = 6;
                                                    break;
                                                case "color":
                                                    b10 = 7;
                                                    break;
                                                case "shear":
                                                    b10 = 8;
                                                    break;
                                                case "textCombine":
                                                    b10 = 9;
                                                    break;
                                                case "fontSize":
                                                    b10 = 10;
                                                    break;
                                                case "textEmphasis":
                                                    b10 = 11;
                                                    break;
                                                case "rubyPosition":
                                                    b10 = 12;
                                                    break;
                                                case "backgroundColor":
                                                    b10 = 13;
                                                    break;
                                                case "multiRowAlign":
                                                    b10 = 14;
                                                    break;
                                                default:
                                                    b10 = -1;
                                                    break;
                                            }
                                            Layout.Alignment alignment = null;
                                            switch (b10) {
                                                case 0:
                                                    gVarH = h(gVarH);
                                                    gVarH.f38126i = "italic".equalsIgnoreCase(attributeValue) ? 1 : 0;
                                                    break;
                                                case 1:
                                                    gVarH = h(gVarH);
                                                    gVarH.f38119a = attributeValue;
                                                    break;
                                                case 2:
                                                    gVarH = h(gVarH);
                                                    String strB = y.B(attributeValue);
                                                    strB.getClass();
                                                    switch (strB) {
                                                        case "center":
                                                            alignment = Layout.Alignment.ALIGN_CENTER;
                                                            break;
                                                        case "end":
                                                        case "right":
                                                            alignment = Layout.Alignment.ALIGN_OPPOSITE;
                                                            break;
                                                        case "left":
                                                        case "start":
                                                            alignment = Layout.Alignment.ALIGN_NORMAL;
                                                            break;
                                                    }
                                                    gVarH.f38130o = alignment;
                                                    break;
                                                case 3:
                                                    String strB2 = y.B(attributeValue);
                                                    strB2.getClass();
                                                    switch (strB2) {
                                                        case "nounderline":
                                                            gVarH = h(gVarH);
                                                            gVarH.f38124g = 0;
                                                            break;
                                                        case "underline":
                                                            gVarH = h(gVarH);
                                                            gVarH.f38124g = 1;
                                                            break;
                                                        case "nolinethrough":
                                                            gVarH = h(gVarH);
                                                            gVarH.f38123f = 0;
                                                            break;
                                                        case "linethrough":
                                                            gVarH = h(gVarH);
                                                            gVarH.f38123f = 1;
                                                            break;
                                                    }
                                                    break;
                                                case 4:
                                                    gVarH = h(gVarH);
                                                    gVarH.f38125h = "bold".equalsIgnoreCase(attributeValue) ? 1 : 0;
                                                    break;
                                                case 5:
                                                    if ("style".equals(xmlPullParser.getName())) {
                                                        gVarH = h(gVarH);
                                                        gVarH.f38127l = attributeValue;
                                                    }
                                                    break;
                                                case 6:
                                                    String strB3 = y.B(attributeValue);
                                                    strB3.getClass();
                                                    switch (strB3) {
                                                        case "baseContainer":
                                                        case "base":
                                                            gVarH = h(gVarH);
                                                            gVarH.f38128m = 2;
                                                            break;
                                                        case "container":
                                                            gVarH = h(gVarH);
                                                            gVarH.f38128m = 1;
                                                            break;
                                                        case "delimiter":
                                                            gVarH = h(gVarH);
                                                            gVarH.f38128m = 4;
                                                            break;
                                                        case "textContainer":
                                                        case "text":
                                                            gVarH = h(gVarH);
                                                            gVarH.f38128m = 3;
                                                            break;
                                                    }
                                                    break;
                                                case 7:
                                                    gVarH = h(gVarH);
                                                    try {
                                                        gVarH.f38120b = AbstractC0167b.a(attributeValue, false);
                                                        gVarH.c = true;
                                                    } catch (IllegalArgumentException unused) {
                                                        String strValueOf = String.valueOf(attributeValue);
                                                        Log.w("TtmlDecoder", strValueOf.length() != 0 ? "Failed parsing color value: ".concat(strValueOf) : new String("Failed parsing color value: "));
                                                    }
                                                    break;
                                                case 8:
                                                    g gVarH2 = h(gVarH);
                                                    Matcher matcher = f38094q.matcher(attributeValue);
                                                    float fMin = Float.MAX_VALUE;
                                                    if (matcher.matches()) {
                                                        try {
                                                            String strGroup = matcher.group(1);
                                                            strGroup.getClass();
                                                            fMin = Math.min(100.0f, Math.max(-100.0f, Float.parseFloat(strGroup)));
                                                        } catch (NumberFormatException e10) {
                                                            String strValueOf2 = String.valueOf(attributeValue);
                                                            AbstractC0166a.w("TtmlDecoder", strValueOf2.length() != 0 ? "Failed to parse shear: ".concat(strValueOf2) : new String("Failed to parse shear: "), e10);
                                                        }
                                                    } else {
                                                        String strValueOf3 = String.valueOf(attributeValue);
                                                        Log.w("TtmlDecoder", strValueOf3.length() != 0 ? "Invalid value for shear: ".concat(strValueOf3) : new String("Invalid value for shear: "));
                                                    }
                                                    gVarH2.f38134s = fMin;
                                                    gVarH = gVarH2;
                                                    break;
                                                case 9:
                                                    String strB4 = y.B(attributeValue);
                                                    strB4.getClass();
                                                    if (strB4.equals("all")) {
                                                        gVarH = h(gVarH);
                                                        gVarH.f38132q = 1;
                                                    } else if (strB4.equals("none")) {
                                                        gVarH = h(gVarH);
                                                        gVarH.f38132q = 0;
                                                    }
                                                    break;
                                                case 10:
                                                    try {
                                                        gVarH = h(gVarH);
                                                        k(attributeValue, gVarH);
                                                    } catch (SubtitleDecoderException unused2) {
                                                        String strValueOf4 = String.valueOf(attributeValue);
                                                        Log.w("TtmlDecoder", strValueOf4.length() != 0 ? "Failed parsing fontSize value: ".concat(strValueOf4) : new String("Failed parsing fontSize value: "));
                                                    }
                                                    break;
                                                case 11:
                                                    gVarH = h(gVarH);
                                                    Pattern pattern = b.f38082d;
                                                    if (attributeValue == null) {
                                                        bVar = null;
                                                    } else {
                                                        String strB5 = y.B(attributeValue.trim());
                                                        if (strB5.isEmpty()) {
                                                            bVar = null;
                                                        } else {
                                                            ImmutableSet immutableSetCopyOf = ImmutableSet.copyOf(TextUtils.split(strB5, b.f38082d));
                                                            I1 i14 = new I1(AbstractC1187a2.I(b.f38086h, immutableSetCopyOf));
                                                            String str4 = (String) (i14.hasNext() ? i14.next() : "outside");
                                                            int iHashCode4 = str4.hashCode();
                                                            if (iHashCode4 != -1392885889) {
                                                                if (iHashCode4 != -1106037339) {
                                                                    if (iHashCode4 == 92734940 && str4.equals("after")) {
                                                                        i3 = 2;
                                                                    }
                                                                } else if (str4.equals("outside")) {
                                                                    i3 = -2;
                                                                }
                                                                c1307y3I = AbstractC1187a2.I(b.f38083e, immutableSetCopyOf);
                                                                if (c1307y3I.isEmpty()) {
                                                                    c1307y3I2 = AbstractC1187a2.I(b.f38085g, immutableSetCopyOf);
                                                                    c1307y3I3 = AbstractC1187a2.I(b.f38084f, immutableSetCopyOf);
                                                                    if (c1307y3I2.isEmpty() || !c1307y3I3.isEmpty()) {
                                                                        i10 = new I1(c1307y3I2);
                                                                        if (i10.hasNext()) {
                                                                            next = i10.next();
                                                                        } else {
                                                                            next = "filled";
                                                                        }
                                                                        str = (String) next;
                                                                        iHashCode = str.hashCode();
                                                                        if (iHashCode != -1274499742) {
                                                                            int i15 = (iHashCode != 3417674 && str.equals("open")) ? 2 : 1;
                                                                            i11 = new I1(c1307y3I3);
                                                                            if (i11.hasNext()) {
                                                                                next2 = i11.next();
                                                                            } else {
                                                                                next2 = "circle";
                                                                            }
                                                                            str2 = (String) next2;
                                                                            iHashCode2 = str2.hashCode();
                                                                            if (iHashCode2 != -1360216880) {
                                                                                if (iHashCode2 != -905816648) {
                                                                                    if (iHashCode2 == 99657 && str2.equals("dot")) {
                                                                                        i12 = 2;
                                                                                    }
                                                                                } else if (str2.equals("sesame")) {
                                                                                    i12 = 3;
                                                                                }
                                                                                bVar = new b(i12, i15, i3);
                                                                            } else {
                                                                                str2.equals("circle");
                                                                            }
                                                                            i12 = 1;
                                                                            bVar = new b(i12, i15, i3);
                                                                        } else {
                                                                            str.equals("filled");
                                                                        }
                                                                        i11 = new I1(c1307y3I3);
                                                                        if (i11.hasNext()) {
                                                                            next2 = i11.next();
                                                                        } else {
                                                                            next2 = "circle";
                                                                        }
                                                                        str2 = (String) next2;
                                                                        iHashCode2 = str2.hashCode();
                                                                        if (iHashCode2 != -1360216880) {
                                                                            if (iHashCode2 != -905816648) {
                                                                                if (iHashCode2 == 99657) {
                                                                                    i12 = 2;
                                                                                }
                                                                            } else if (str2.equals("sesame")) {
                                                                                i12 = 3;
                                                                            }
                                                                            bVar = new b(i12, i15, i3);
                                                                        } else {
                                                                            str2.equals("circle");
                                                                        }
                                                                        i12 = 1;
                                                                        bVar = new b(i12, i15, i3);
                                                                    } else {
                                                                        bVar = new b(-1, 0, i3);
                                                                    }
                                                                } else {
                                                                    str3 = (String) new I1(c1307y3I).next();
                                                                    iHashCode3 = str3.hashCode();
                                                                    if (iHashCode3 != 3005871) {
                                                                        int i16 = (iHashCode3 != 3387192 && str3.equals("none")) ? 0 : -1;
                                                                        bVar = new b(i16, 0, i3);
                                                                    } else {
                                                                        str3.equals("auto");
                                                                    }
                                                                    bVar = new b(i16, 0, i3);
                                                                }
                                                            } else {
                                                                str4.equals("before");
                                                            }
                                                            i3 = 1;
                                                            c1307y3I = AbstractC1187a2.I(b.f38083e, immutableSetCopyOf);
                                                            if (c1307y3I.isEmpty()) {
                                                                str3 = (String) new I1(c1307y3I).next();
                                                                iHashCode3 = str3.hashCode();
                                                                if (iHashCode3 != 3005871) {
                                                                    if (iHashCode3 != 3387192) {
                                                                    }
                                                                    bVar = new b(i16, 0, i3);
                                                                } else {
                                                                    str3.equals("auto");
                                                                }
                                                                bVar = new b(i16, 0, i3);
                                                            } else {
                                                                c1307y3I2 = AbstractC1187a2.I(b.f38085g, immutableSetCopyOf);
                                                                c1307y3I3 = AbstractC1187a2.I(b.f38084f, immutableSetCopyOf);
                                                                if (c1307y3I2.isEmpty()) {
                                                                    i10 = new I1(c1307y3I2);
                                                                    if (i10.hasNext()) {
                                                                        next = i10.next();
                                                                    } else {
                                                                        next = "filled";
                                                                    }
                                                                    str = (String) next;
                                                                    iHashCode = str.hashCode();
                                                                    if (iHashCode != -1274499742) {
                                                                        if (iHashCode != 3417674) {
                                                                        }
                                                                        i11 = new I1(c1307y3I3);
                                                                        if (i11.hasNext()) {
                                                                            next2 = i11.next();
                                                                        } else {
                                                                            next2 = "circle";
                                                                        }
                                                                        str2 = (String) next2;
                                                                        iHashCode2 = str2.hashCode();
                                                                        if (iHashCode2 != -1360216880) {
                                                                            if (iHashCode2 != -905816648) {
                                                                                if (iHashCode2 == 99657) {
                                                                                    i12 = 2;
                                                                                }
                                                                            } else if (str2.equals("sesame")) {
                                                                                i12 = 3;
                                                                            }
                                                                            bVar = new b(i12, i15, i3);
                                                                        } else {
                                                                            str2.equals("circle");
                                                                        }
                                                                        i12 = 1;
                                                                        bVar = new b(i12, i15, i3);
                                                                    } else {
                                                                        str.equals("filled");
                                                                    }
                                                                    i11 = new I1(c1307y3I3);
                                                                    if (i11.hasNext()) {
                                                                        next2 = i11.next();
                                                                    } else {
                                                                        next2 = "circle";
                                                                    }
                                                                    str2 = (String) next2;
                                                                    iHashCode2 = str2.hashCode();
                                                                    if (iHashCode2 != -1360216880) {
                                                                        if (iHashCode2 != -905816648) {
                                                                            if (iHashCode2 == 99657) {
                                                                                i12 = 2;
                                                                            }
                                                                        } else if (str2.equals("sesame")) {
                                                                            i12 = 3;
                                                                        }
                                                                        bVar = new b(i12, i15, i3);
                                                                    } else {
                                                                        str2.equals("circle");
                                                                    }
                                                                    i12 = 1;
                                                                    bVar = new b(i12, i15, i3);
                                                                } else {
                                                                    i10 = new I1(c1307y3I2);
                                                                    if (i10.hasNext()) {
                                                                        next = i10.next();
                                                                    } else {
                                                                        next = "filled";
                                                                    }
                                                                    str = (String) next;
                                                                    iHashCode = str.hashCode();
                                                                    if (iHashCode != -1274499742) {
                                                                        if (iHashCode != 3417674) {
                                                                        }
                                                                        i11 = new I1(c1307y3I3);
                                                                        if (i11.hasNext()) {
                                                                            next2 = i11.next();
                                                                        } else {
                                                                            next2 = "circle";
                                                                        }
                                                                        str2 = (String) next2;
                                                                        iHashCode2 = str2.hashCode();
                                                                        if (iHashCode2 != -1360216880) {
                                                                            if (iHashCode2 != -905816648) {
                                                                                if (iHashCode2 == 99657) {
                                                                                    i12 = 2;
                                                                                }
                                                                            } else if (str2.equals("sesame")) {
                                                                                i12 = 3;
                                                                            }
                                                                            bVar = new b(i12, i15, i3);
                                                                        } else {
                                                                            str2.equals("circle");
                                                                        }
                                                                        i12 = 1;
                                                                        bVar = new b(i12, i15, i3);
                                                                    } else {
                                                                        str.equals("filled");
                                                                    }
                                                                    i11 = new I1(c1307y3I3);
                                                                    if (i11.hasNext()) {
                                                                        next2 = i11.next();
                                                                    } else {
                                                                        next2 = "circle";
                                                                    }
                                                                    str2 = (String) next2;
                                                                    iHashCode2 = str2.hashCode();
                                                                    if (iHashCode2 != -1360216880) {
                                                                        if (iHashCode2 != -905816648) {
                                                                            if (iHashCode2 == 99657) {
                                                                                i12 = 2;
                                                                            }
                                                                        } else if (str2.equals("sesame")) {
                                                                            i12 = 3;
                                                                        }
                                                                        bVar = new b(i12, i15, i3);
                                                                    } else {
                                                                        str2.equals("circle");
                                                                    }
                                                                    i12 = 1;
                                                                    bVar = new b(i12, i15, i3);
                                                                }
                                                            }
                                                        }
                                                    }
                                                    gVarH.f38133r = bVar;
                                                    break;
                                                case 12:
                                                    String strB6 = y.B(attributeValue);
                                                    strB6.getClass();
                                                    if (strB6.equals("before")) {
                                                        gVarH = h(gVarH);
                                                        gVarH.f38129n = 1;
                                                    } else if (strB6.equals("after")) {
                                                        gVarH = h(gVarH);
                                                        gVarH.f38129n = 2;
                                                    }
                                                    break;
                                                case 13:
                                                    gVarH = h(gVarH);
                                                    try {
                                                        gVarH.f38121d = AbstractC0167b.a(attributeValue, false);
                                                        gVarH.f38122e = true;
                                                    } catch (IllegalArgumentException unused3) {
                                                        String strValueOf5 = String.valueOf(attributeValue);
                                                        Log.w("TtmlDecoder", strValueOf5.length() != 0 ? "Failed parsing background value: ".concat(strValueOf5) : new String("Failed parsing background value: "));
                                                    }
                                                    break;
                                                case 14:
                                                    gVarH = h(gVarH);
                                                    String strB7 = y.B(attributeValue);
                                                    strB7.getClass();
                                                    switch (strB7) {
                                                        case "center":
                                                            alignment = Layout.Alignment.ALIGN_CENTER;
                                                            break;
                                                        case "end":
                                                        case "right":
                                                            alignment = Layout.Alignment.ALIGN_OPPOSITE;
                                                            break;
                                                        case "left":
                                                        case "start":
                                                            alignment = Layout.Alignment.ALIGN_NORMAL;
                                                            break;
                                                    }
                                                    gVarH.f38131p = alignment;
                                                    break;
                                            }
                                        }
                                        return gVarH;
                                    }

                                    public static long p(String str, c cVar) throws SubtitleDecoderException {
                                        double d10;
                                        double d11;
                                        Matcher matcher = f38091n.matcher(str);
                                        if (matcher.matches()) {
                                            String strGroup = matcher.group(1);
                                            strGroup.getClass();
                                            double d12 = Long.parseLong(strGroup) * 3600;
                                            String strGroup2 = matcher.group(2);
                                            strGroup2.getClass();
                                            double d13 = d12 + (Long.parseLong(strGroup2) * 60);
                                            String strGroup3 = matcher.group(3);
                                            strGroup3.getClass();
                                            double d14 = d13 + Long.parseLong(strGroup3);
                                            String strGroup4 = matcher.group(4);
                                            double d15 = d14 + (strGroup4 != null ? Double.parseDouble(strGroup4) : 0.0d);
                                            String strGroup5 = matcher.group(5);
                                            double d16 = d15 + (strGroup5 != null ? Long.parseLong(strGroup5) / cVar.f38089a : 0.0d);
                                            String strGroup6 = matcher.group(6);
                                            return (long) ((d16 + (strGroup6 != null ? (Long.parseLong(strGroup6) / ((double) cVar.f38090b)) / ((double) cVar.f38089a) : 0.0d)) * 1000000.0d);
                                        }
                                        Matcher matcher2 = f38092o.matcher(str);
                                        if (!matcher2.matches()) {
                                            String strValueOf = String.valueOf(str);
                                            throw new SubtitleDecoderException(strValueOf.length() != 0 ? "Malformed time expression: ".concat(strValueOf) : new String("Malformed time expression: "));
                                        }
                                        String strGroup7 = matcher2.group(1);
                                        strGroup7.getClass();
                                        double d17 = Double.parseDouble(strGroup7);
                                        String strGroup8 = matcher2.group(2);
                                        strGroup8.getClass();
                                        switch (strGroup8) {
                                            case "f":
                                                d10 = cVar.f38089a;
                                                d17 /= d10;
                                                return (long) (d17 * 1000000.0d);
                                            case "h":
                                                d11 = 3600.0d;
                                                break;
                                            case "m":
                                                d11 = 60.0d;
                                                break;
                                            case "t":
                                                d10 = cVar.c;
                                                d17 /= d10;
                                                return (long) (d17 * 1000000.0d);
                                            case "ms":
                                                d10 = 1000.0d;
                                                d17 /= d10;
                                                return (long) (d17 * 1000000.0d);
                                            default:
                                                return (long) (d17 * 1000000.0d);
                                        }
                                        d17 *= d11;
                                        return (long) (d17 * 1000000.0d);
                                    }

                                    public static p q(XmlPullParser xmlPullParser) {
                                        String strO = AbstractC0166a.o(xmlPullParser, "extent");
                                        if (strO == null) {
                                            return null;
                                        }
                                        Matcher matcher = f38096s.matcher(strO);
                                        if (!matcher.matches()) {
                                            Log.w("TtmlDecoder", strO.length() != 0 ? "Ignoring non-pixel tts extent: ".concat(strO) : new String("Ignoring non-pixel tts extent: "));
                                            return null;
                                        }
                                        try {
                                            String strGroup = matcher.group(1);
                                            strGroup.getClass();
                                            int i3 = Integer.parseInt(strGroup);
                                            String strGroup2 = matcher.group(2);
                                            strGroup2.getClass();
                                            return new p(i3, Integer.parseInt(strGroup2), 9);
                                        } catch (NumberFormatException unused) {
                                            Log.w("TtmlDecoder", strO.length() != 0 ? "Ignoring malformed tts extent: ".concat(strO) : new String("Ignoring malformed tts extent: "));
                                            return null;
                                        }
                                    }

                                    @Override // p182o4.c
                                    public final p182o4.e f(int i3, byte[] bArr, boolean z10) throws SubtitleDecoderException {
                                        try {
                                            XmlPullParser xmlPullParserNewPullParser = this.f38100m.newPullParser();
                                            HashMap map = new HashMap();
                                            HashMap map2 = new HashMap();
                                            HashMap map3 = new HashMap();
                                            map2.put("", new f("", -3.4028235E38f, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, Integer.MIN_VALUE, -3.4028235E38f, Integer.MIN_VALUE));
                                            p pVarQ = null;
                                            xmlPullParserNewPullParser.setInput(new ByteArrayInputStream(bArr, 0, i3), null);
                                            ArrayDeque arrayDeque = new ArrayDeque();
                                            c cVar = f38098u;
                                            e eVar = f38099v;
                                            int i10 = 0;
                                            c cVarL = cVar;
                                            b bVar = null;
                                            e eVarJ = eVar;
                                            for (int eventType = xmlPullParserNewPullParser.getEventType(); eventType != 1; eventType = xmlPullParserNewPullParser.getEventType()) {
                                                e eVar2 = (e) arrayDeque.peek();
                                                if (i10 == 0) {
                                                    String name = xmlPullParserNewPullParser.getName();
                                                    if (eventType == 2) {
                                                        if ("tt".equals(name)) {
                                                            cVarL = l(xmlPullParserNewPullParser);
                                                            eVarJ = j(xmlPullParserNewPullParser, eVar);
                                                            pVarQ = q(xmlPullParserNewPullParser);
                                                        }
                                                        c cVar2 = cVarL;
                                                        e eVar3 = eVarJ;
                                                        if (i(name)) {
                                                            if ("head".equals(name)) {
                                                                m(xmlPullParserNewPullParser, map, eVar3, pVarQ, map2, map3);
                                                            } else {
                                                                try {
                                                                    e eVarN = n(xmlPullParserNewPullParser, eVar2, map2, cVar2);
                                                                    arrayDeque.push(eVarN);
                                                                    if (eVar2 != null) {
                                                                        if (eVar2.f38110m == null) {
                                                                            eVar2.f38110m = new ArrayList();
                                                                        }
                                                                        eVar2.f38110m.add(eVarN);
                                                                    }
                                                                } catch (SubtitleDecoderException e10) {
                                                                    AbstractC0166a.w("TtmlDecoder", "Suppressing parser error", e10);
                                                                    i10++;
                                                                }
                                                            }
                                                            eVarJ = eVar3;
                                                            cVarL = cVar2;
                                                        } else {
                                                            String strValueOf = String.valueOf(xmlPullParserNewPullParser.getName());
                                                            Log.i("TtmlDecoder", strValueOf.length() != 0 ? "Ignoring unsupported tag: ".concat(strValueOf) : new String("Ignoring unsupported tag: "));
                                                        }
                                                        i10++;
                                                        eVarJ = eVar3;
                                                        cVarL = cVar2;
                                                    } else if (eventType == 4) {
                                                        eVar2.getClass();
                                                        e eVarA = e.a(xmlPullParserNewPullParser.getText());
                                                        if (eVar2.f38110m == null) {
                                                            eVar2.f38110m = new ArrayList();
                                                        }
                                                        eVar2.f38110m.add(eVarA);
                                                    } else if (eventType == 3) {
                                                        if (xmlPullParserNewPullParser.getName().equals("tt")) {
                                                            e eVar4 = (e) arrayDeque.peek();
                                                            eVar4.getClass();
                                                            bVar = new b(eVar4, map, map2, map3);
                                                        }
                                                        arrayDeque.pop();
                                                    }
                                                } else if (eventType == 2) {
                                                    i10++;
                                                } else if (eventType == 3) {
                                                    i10--;
                                                }
                                                xmlPullParserNewPullParser.next();
                                            }
                                            if (bVar != null) {
                                                return bVar;
                                            }
                                            throw new SubtitleDecoderException("No TTML subtitles found");
                                        } catch (IOException e11) {
                                            throw new IllegalStateException("Unexpected error when reading input.", e11);
                                        } catch (XmlPullParserException e12) {
                                            throw new SubtitleDecoderException("Unable to decode source", e12);
                                        }
                                    }
                                }
