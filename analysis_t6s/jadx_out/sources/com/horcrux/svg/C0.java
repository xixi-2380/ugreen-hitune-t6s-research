package com.horcrux.svg;

import android.content.res.AssetManager;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Typeface;
import android.os.Build;
import android.text.Layout;
import android.text.SpannableString;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.View;
import android.view.ViewParent;
import com.aliyun.linksdk.alcs.AlcsConstant;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.ThemedReactContext;
import com.facebook.react.views.text.ReactFontManager;
import com.yalantis.ucrop.view.CropImageView;
import java.text.Bidi;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class C0 extends E0 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Path f22325q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public String f22326r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public D0 f22327s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final ArrayList f22328t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final ArrayList f22329u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final AssetManager f22330v;

    public C0(ThemedReactContext themedReactContext) {
        super(themedReactContext);
        this.f22328t = new ArrayList();
        this.f22329u = new ArrayList();
        this.f22330v = this.mContext.getResources().getAssets();
    }

    @Override // com.horcrux.svg.E0, com.horcrux.svg.VirtualView
    public final void clearCache() {
        this.f22325q = null;
        super.clearCache();
    }

    @Override // com.horcrux.svg.E0, com.horcrux.svg.C1366x, com.horcrux.svg.RenderableView, com.horcrux.svg.VirtualView
    public final void draw(Canvas canvas, Paint paint, float f10) {
        if (this.f22326r == null) {
            clip(canvas, paint);
            b(canvas, paint, f10);
            return;
        }
        S s10 = this.f22341f;
        if (s10 != null && s10.f22408a != 0.0d) {
            if (setupFillPaint(paint, this.fillOpacity * f10)) {
                n(canvas, paint);
            }
            if (setupStrokePaint(paint, f10 * this.strokeOpacity)) {
                n(canvas, paint);
                return;
            }
            return;
        }
        ArrayList arrayList = this.f22328t;
        int size = arrayList.size();
        if (size > 0) {
            m(paint, e().f22495r);
            for (int i3 = 0; i3 < size; i3++) {
                String str = (String) arrayList.get(i3);
                Matrix matrix = (Matrix) this.f22329u.get(i3);
                canvas.save();
                canvas.concat(matrix);
                canvas.drawText(str, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, paint);
                canvas.restore();
            }
        }
        c(canvas, paint, f10);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:101:0x0223  */
    /* JADX WARN: Code duplicated, block: B:103:0x022d  */
    /* JADX WARN: Code duplicated, block: B:104:0x022f  */
    /* JADX WARN: Code duplicated, block: B:107:0x023b  */
    /* JADX WARN: Code duplicated, block: B:108:0x0242  */
    /* JADX WARN: Code duplicated, block: B:111:0x0253  */
    /* JADX WARN: Code duplicated, block: B:113:0x026d  */
    /* JADX WARN: Code duplicated, block: B:115:0x027c  */
    /* JADX WARN: Code duplicated, block: B:116:0x028a  */
    /* JADX WARN: Code duplicated, block: B:117:0x028d  */
    /* JADX WARN: Code duplicated, block: B:119:0x0295  */
    /* JADX WARN: Code duplicated, block: B:122:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:124:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:126:0x02cd  */
    /* JADX WARN: Code duplicated, block: B:130:0x02dc A[EDGE_INSN: B:130:0x02dc->B:131:0x02de BREAK  A[LOOP:5: B:123:0x02c7->B:129:0x02d7]] */
    /* JADX WARN: Code duplicated, block: B:133:0x02e2  */
    /* JADX WARN: Code duplicated, block: B:135:0x02e8  */
    /* JADX WARN: Code duplicated, block: B:137:0x02ee  */
    /* JADX WARN: Code duplicated, block: B:141:0x02ff A[PHI: r14
  0x02ff: PHI (r14v21 double) = (r14v20 double), (r14v39 double) binds: [B:132:0x02e0, B:309:0x02ff] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:143:0x0305  */
    /* JADX WARN: Code duplicated, block: B:146:0x030d  */
    /* JADX WARN: Code duplicated, block: B:148:0x0318  */
    /* JADX WARN: Code duplicated, block: B:150:0x031c  */
    /* JADX WARN: Code duplicated, block: B:151:0x031f  */
    /* JADX WARN: Code duplicated, block: B:152:0x0322  */
    /* JADX WARN: Code duplicated, block: B:153:0x0325  */
    /* JADX WARN: Code duplicated, block: B:154:0x0328  */
    /* JADX WARN: Code duplicated, block: B:156:0x0330  */
    /* JADX WARN: Code duplicated, block: B:157:0x0333  */
    /* JADX WARN: Code duplicated, block: B:158:0x0338  */
    /* JADX WARN: Code duplicated, block: B:159:0x034d  */
    /* JADX WARN: Code duplicated, block: B:160:0x0350  */
    /* JADX WARN: Code duplicated, block: B:162:0x0355  */
    /* JADX WARN: Code duplicated, block: B:170:0x0372  */
    /* JADX WARN: Code duplicated, block: B:196:0x03ec A[ADDED_TO_REGION, REMOVE] */
    /* JADX WARN: Code duplicated, block: B:211:0x0444  */
    /* JADX WARN: Code duplicated, block: B:213:0x0450  */
    /* JADX WARN: Code duplicated, block: B:215:0x045b  */
    /* JADX WARN: Code duplicated, block: B:218:0x0467  */
    /* JADX WARN: Code duplicated, block: B:224:0x0495  */
    /* JADX WARN: Code duplicated, block: B:225:0x04a1  */
    /* JADX WARN: Code duplicated, block: B:228:0x04a7  */
    /* JADX WARN: Code duplicated, block: B:229:0x04a9  */
    /* JADX WARN: Code duplicated, block: B:231:0x04ac  */
    /* JADX WARN: Code duplicated, block: B:232:0x04af  */
    /* JADX WARN: Code duplicated, block: B:235:0x04b7  */
    /* JADX WARN: Code duplicated, block: B:236:0x04bb  */
    /* JADX WARN: Code duplicated, block: B:239:0x04e0  */
    /* JADX WARN: Code duplicated, block: B:240:0x04fe  */
    /* JADX WARN: Code duplicated, block: B:243:0x0515  */
    /* JADX WARN: Code duplicated, block: B:246:0x0555 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:247:0x0557  */
    /* JADX WARN: Code duplicated, block: B:305:0x02dc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:307:0x02d7 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:309:0x02ff A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:311:0x02f8 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:317:0x046d A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:41:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:66:0x0148  */
    /* JADX WARN: Code duplicated, block: B:67:0x015c  */
    /* JADX WARN: Code duplicated, block: B:70:0x0173  */
    /* JADX WARN: Code duplicated, block: B:84:0x01e0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:85:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:86:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:88:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:91:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:93:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:94:0x0202  */
    /* JADX WARN: Code duplicated, block: B:97:0x0209  */
    /* JADX WARN: Code duplicated, block: B:98:0x020b  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Instruction removed from duplicated block: B:66:0x0148, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:67:0x015c, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:70:0x0173, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r25v10 */
    /* JADX WARN: Type inference failed for: r25v11 */
    /* JADX WARN: Type inference failed for: r25v12 */
    /* JADX WARN: Type inference failed for: r25v13 */
    /* JADX WARN: Type inference failed for: r25v14 */
    @Override // com.horcrux.svg.E0, com.horcrux.svg.C1366x, com.horcrux.svg.RenderableView, com.horcrux.svg.VirtualView
    public final Path getPath(Canvas canvas, Paint paint) {
        PathMeasure pathMeasure;
        boolean zIsClosed;
        double d10;
        boolean z10;
        boolean z11;
        int i3;
        float[] fArr;
        TextProperties$TextAnchor textProperties$TextAnchor;
        ArrayList arrayList;
        ViewParent parent;
        int size;
        E0 e10;
        float[] fArr2;
        double dJ;
        int i10;
        double d11;
        double d12;
        double d13;
        double d14;
        double d15;
        double d16;
        int i11;
        boolean z12;
        S s10;
        double d17;
        boolean z13;
        ArrayList arrayList2;
        double d18;
        double d19;
        double d20;
        double d21;
        double d22;
        double d23;
        String str;
        double d24;
        TextProperties$AlignmentBaseline textProperties$AlignmentBaseline;
        boolean z14;
        double dHeight;
        double d25;
        double dC;
        Matrix matrix;
        float[] fArr3;
        float[] fArr4;
        int i12;
        Path path;
        char c;
        String strValueOf;
        boolean z15;
        int i13;
        int i14;
        boolean z16;
        float f10;
        int i15;
        int i16;
        double dMeasureText;
        double d26;
        boolean z17;
        double d27;
        double d28;
        double d29;
        int i17;
        S[] sArr;
        int i18;
        S[] sArr2;
        float[] fArr5;
        float[] fArr6;
        PathMeasure pathMeasure2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        Path path2;
        double d30;
        String str2;
        Path path3;
        Path path4;
        int i19;
        int i20;
        ?? r25;
        double d31;
        ViewParent parent2;
        ViewParent parent3;
        double d32;
        D0 d33;
        boolean z18;
        int i21;
        double d34;
        double d35;
        double d36;
        ArrayList arrayList5;
        C0 c10 = this;
        paint = paint;
        Path path5 = c10.f22325q;
        if (path5 != null) {
            return path5;
        }
        if (c10.f22326r == null) {
            Path pathI = i(canvas, paint);
            c10.f22325q = pathI;
            return pathI;
        }
        for (ViewParent parent4 = c10.getParent(); parent4 != null; parent4 = parent4.getParent()) {
            if (parent4.getClass() == D0.class) {
                c10.f22327s = (D0) parent4;
                break;
            }
            if (!(parent4 instanceof E0)) {
                break;
            }
        }
        c10.g();
        String string = c10.f22326r;
        if (string != null && string.length() != 0) {
            Bidi bidi = new Bidi(string, -2);
            if (!bidi.isLeftToRight()) {
                int runCount = bidi.getRunCount();
                byte[] bArr = new byte[runCount];
                Integer[] numArr = new Integer[runCount];
                for (int i22 = 0; i22 < runCount; i22++) {
                    bArr[i22] = (byte) bidi.getRunLevel(i22);
                    numArr[i22] = Integer.valueOf(i22);
                }
                Bidi.reorderVisually(bArr, 0, numArr, 0, runCount);
                StringBuilder sb2 = new StringBuilder();
                for (int i23 = 0; i23 < runCount; i23++) {
                    int iIntValue = numArr[i23].intValue();
                    int runStart = bidi.getRunStart(iIntValue);
                    int runLimit = bidi.getRunLimit(iIntValue);
                    if ((bArr[iIntValue] & 1) != 0) {
                        while (true) {
                            runLimit--;
                            if (runLimit >= runStart) {
                                sb2.append(string.charAt(runLimit));
                            }
                        }
                    } else {
                        sb2.append((CharSequence) string, runStart, runLimit);
                    }
                }
                string = sb2.toString();
            }
        }
        int length = string.length();
        Path path6 = new Path();
        ArrayList arrayList6 = c10.f22328t;
        arrayList6.clear();
        ArrayList arrayList7 = c10.f22329u;
        arrayList7.clear();
        if (length != 0) {
            boolean z19 = c10.f22327s != null;
            if (z19) {
                D0 d37 = c10.f22327s;
                VirtualView definedTemplate = d37.getSvgView().getDefinedTemplate(d37.f22335q);
                pathMeasure = new PathMeasure(definedTemplate instanceof RenderableView ? ((RenderableView) definedTemplate).getPath(canvas, paint) : null, false);
                double length2 = pathMeasure.getLength();
                zIsClosed = pathMeasure.isClosed();
                if (length2 == 0.0d) {
                    path = path6;
                } else {
                    d10 = length2;
                }
            } else {
                pathMeasure = null;
                zIsClosed = false;
                d10 = 0.0d;
            }
            C1365w c1365wE = c10.e();
            C1363u c1363u = c1365wE.f22495r;
            float f11 = c1365wE.f22478M;
            c10.m(paint, c1363u);
            String str3 = c1363u.f22455g;
            ArrayList arrayList8 = new ArrayList();
            boolean z20 = z19;
            Path path7 = path6;
            int[][] iArr = new int[256][];
            arrayList8.add(new Path());
            boolean[] zArr = new boolean[length];
            char[] charArray = string.toCharArray();
            ArrayList arrayList9 = arrayList7;
            double d38 = c1363u.f22458l;
            double d39 = c1363u.f22459m;
            double d40 = c1363u.f22460n;
            boolean z21 = c1363u.f22461o;
            boolean z22 = zIsClosed;
            if (d40 == 0.0d) {
                z10 = z21;
                z11 = c1363u.f22457i == TextProperties$FontVariantLigatures.normal;
                i3 = Build.VERSION.SDK_INT;
                if (z11) {
                    paint.setFontFeatureSettings("'rlig', 'liga', 'clig', 'calt', 'locl', 'ccmp', 'mark', 'mkmk','kern', 'hlig', 'cala', " + str3);
                } else {
                    paint.setFontFeatureSettings("'rlig', 'liga', 'clig', 'calt', 'locl', 'ccmp', 'mark', 'mkmk','kern', 'liga' 0, 'clig' 0, 'dlig' 0, 'hlig' 0, 'cala' 0, " + str3);
                }
                if (i3 >= 26) {
                    paint.setFontVariationSettings("'wght' " + c1363u.f22454f + c1363u.f22456h);
                }
                ReadableMap readableMap = c1363u.f22452d;
                fArr = new float[length];
                paint.getTextWidths(string, fArr);
                textProperties$TextAnchor = c1363u.j;
                arrayList = c10.e().f22481a;
                parent = c10.getParent();
                size = arrayList.size() - 1;
                e10 = c10;
                while (true) {
                    fArr2 = fArr;
                    if (size < 0 || !(parent instanceof E0)) {
                        break;
                    }
                    arrayList5 = arrayList;
                    if (((C1363u) arrayList.get(size)).j == TextProperties$TextAnchor.start || e10.k != null) {
                        break;
                    }
                    e10 = (E0) parent;
                    parent = e10.getParent();
                    size--;
                    arrayList = arrayList5;
                    fArr = fArr2;
                }
                dJ = e10.j(paint);
                i10 = B0.f22312a[textProperties$TextAnchor.ordinal()];
                if (i10 != 2) {
                    if (i10 != 3) {
                        d11 = 0.0d;
                    } else {
                        d11 = -dJ;
                    }
                    d12 = c1365wE.f22494q;
                    if (z20) {
                        d33 = c10.f22327s;
                        d13 = d12;
                        if (d33.f22337s == TextProperties$TextPathMidLine.sharp) {
                            z18 = true;
                        } else {
                            z18 = false;
                        }
                        if (d33.f22336r == TextProperties$TextPathSide.right) {
                            i21 = -1;
                        } else {
                            i21 = 1;
                        }
                        boolean z23 = z18;
                        d34 = F.d(d33.f22338t, d10, c10.mScale, d13);
                        int i24 = i21;
                        d14 = d10;
                        d15 = d11 + d34;
                        if (z22) {
                            d35 = d14 / 2.0d;
                            if (textProperties$TextAnchor == TextProperties$TextAnchor.middle) {
                                d36 = -d35;
                            } else {
                                d36 = 0.0d;
                            }
                            double d41 = d34 + d36;
                            d10 = d41 + d14;
                            d16 = d41;
                        } else {
                            d10 = d14;
                            d16 = 0.0d;
                        }
                        i11 = i24;
                        z12 = z23;
                    } else {
                        d13 = d12;
                        d14 = d10;
                        d15 = d11;
                        d16 = 0.0d;
                        i11 = 1;
                        z12 = false;
                    }
                    s10 = c10.f22342g;
                    d17 = 1.0d;
                    if (s10 != null) {
                        z13 = z12;
                        d32 = F.d(s10, canvas.getWidth(), c10.mScale, d13);
                        if (d32 >= 0.0d) {
                            throw new IllegalArgumentException("Negative textLength value");
                        }
                        if (B0.f22313b[c10.f22344i.ordinal()] != 2) {
                            d40 = ((d32 - dJ) / ((double) (length - 1))) + d40;
                        } else {
                            d17 = d32 / dJ;
                        }
                    } else {
                        z13 = z12;
                    }
                    double d42 = i11;
                    double d43 = d16;
                    double d44 = d17 * d42;
                    Paint.FontMetrics fontMetrics = paint.getFontMetrics();
                    arrayList2 = arrayList8;
                    d18 = fontMetrics.descent;
                    float f12 = fontMetrics.leading;
                    d19 = d44;
                    d20 = ((double) f12) + d18;
                    d21 = (-fontMetrics.ascent) + f12;
                    d22 = -fontMetrics.top;
                    d23 = d22 + d20;
                    if (c10.f22343h == null) {
                        str = c10.f22343h;
                        break;
                    }
                    parent3 = c10.getParent();
                    while (true) {
                        if (parent3 != null) {
                            str = c10.f22343h;
                            break;
                        }
                        if (!(parent3 instanceof E0) && (str = ((E0) parent3).f22343h) != null) {
                            c10.f22343h = str;
                            break;
                        }
                        parent3 = parent3.getParent();
                    }
                    if (c10.j == null) {
                        parent2 = c10.getParent();
                        while (true) {
                            if (parent2 != null) {
                                d24 = d22;
                                if ((parent2 instanceof E0) || (textProperties$AlignmentBaseline = ((E0) parent2).j) == null) {
                                    parent2 = parent2.getParent();
                                    d22 = d24;
                                } else {
                                    c10.j = textProperties$AlignmentBaseline;
                                }
                            } else {
                                d24 = d22;
                                if (c10.j == null) {
                                    c10.j = TextProperties$AlignmentBaseline.baseline;
                                }
                                textProperties$AlignmentBaseline = c10.j;
                            }
                        }
                    } else {
                        d24 = d22;
                        if (c10.j == null) {
                            c10.j = TextProperties$AlignmentBaseline.baseline;
                        }
                        textProperties$AlignmentBaseline = c10.j;
                    }
                    if (textProperties$AlignmentBaseline != null) {
                        switch (B0.c[textProperties$AlignmentBaseline.ordinal()]) {
                            case 2:
                            case 3:
                            case 4:
                            case 6:
                                z14 = false;
                                dHeight = -d18;
                                break;
                            case 5:
                            default:
                                dHeight = 0.0d;
                                z14 = false;
                                break;
                            case 7:
                                Rect rect = new Rect();
                                z14 = false;
                                paint.getTextBounds("x", 0, 1, rect);
                                dHeight = ((double) rect.height()) / 2.0d;
                                break;
                            case 8:
                                dHeight = (d21 - d18) / 2.0d;
                                z14 = false;
                                break;
                            case 9:
                                d31 = 0.5d;
                                dHeight = d31 * d21;
                                z14 = false;
                                break;
                            case 10:
                                d31 = 0.8d;
                                dHeight = d31 * d21;
                                z14 = false;
                                break;
                            case 11:
                            case 12:
                            case 13:
                                dHeight = d21;
                                z14 = false;
                                break;
                            case 14:
                                dHeight = d20;
                                z14 = false;
                                break;
                            case 15:
                                dHeight = d23 / 2.0d;
                                z14 = false;
                                break;
                            case 16:
                                dHeight = d24;
                                z14 = false;
                                break;
                        }
                    } else {
                        z14 = false;
                        dHeight = 0.0d;
                    }
                    if (str != null || str.isEmpty() || (i20 = B0.c[textProperties$AlignmentBaseline.ordinal()]) == 14 || i20 == 16) {
                        d25 = dHeight;
                    } else {
                        switch (str.hashCode()) {
                            case -1720785339:
                                if (str.equals("baseline")) {
                                    r25 = z14;
                                } else {
                                    r25 = -1;
                                }
                                break;
                            case 114240:
                                if (str.equals(AlcsConstant.EVENT_SUB)) {
                                    r25 = 1;
                                } else {
                                    r25 = -1;
                                }
                                break;
                            case 109801339:
                                if (str.equals("super")) {
                                    r25 = 2;
                                } else {
                                    r25 = -1;
                                }
                                break;
                            default:
                                r25 = -1;
                                break;
                        }
                        switch (r25) {
                            case 0:
                                d25 = dHeight;
                                break;
                            case 1:
                                d25 = dHeight;
                                if (readableMap != null && readableMap.hasKey("tables") && readableMap.hasKey("unitsPerEm")) {
                                    int i25 = readableMap.getInt("unitsPerEm");
                                    ReadableMap map = readableMap.getMap("tables");
                                    if (map.hasKey("os2")) {
                                        ReadableMap map2 = map.getMap("os2");
                                        if (map2.hasKey("ySubscriptYOffset")) {
                                            dC = (((((double) c10.mScale) * d13) * map2.getDouble("ySubscriptYOffset")) / ((double) i25)) + d25;
                                        }
                                    }
                                    break;
                                }
                                break;
                            case 2:
                                if (readableMap != null && readableMap.hasKey("tables") && readableMap.hasKey("unitsPerEm")) {
                                    int i26 = readableMap.getInt("unitsPerEm");
                                    ReadableMap map3 = readableMap.getMap("tables");
                                    if (map3.hasKey("os2")) {
                                        ReadableMap map4 = map3.getMap("os2");
                                        if (map4.hasKey("ySuperscriptYOffset")) {
                                            dC = dHeight - (((((double) c10.mScale) * d13) * map4.getDouble("ySuperscriptYOffset")) / ((double) i26));
                                        } else {
                                            d25 = dHeight;
                                        }
                                    } else {
                                        d25 = dHeight;
                                    }
                                } else {
                                    d25 = dHeight;
                                }
                                break;
                            default:
                                double d45 = c10.mScale;
                                dC = dHeight - F.c(d45 * d13, d45, d13, str);
                                break;
                        }
                        matrix = new Matrix();
                        Matrix matrix2 = new Matrix();
                        Matrix matrix3 = new Matrix();
                        fArr3 = new float[9];
                        fArr4 = new float[9];
                        double d46 = dC;
                        i12 = 0;
                        while (i12 < length) {
                            c = charArray[i12];
                            strValueOf = String.valueOf(c);
                            z15 = zArr[i12];
                            i13 = i12;
                            if (z15) {
                                strValueOf = "";
                                i16 = length;
                                z16 = false;
                                f10 = CropImageView.DEFAULT_ASPECT_RATIO;
                            } else {
                                i14 = i13;
                                z16 = false;
                                f10 = CropImageView.DEFAULT_ASPECT_RATIO;
                                while (true) {
                                    i15 = i14 + 1;
                                    if (i15 >= length && fArr2[i15] <= CropImageView.DEFAULT_ASPECT_RATIO) {
                                        StringBuilder sbW = androidx.compose.foundation.text.o.w(strValueOf);
                                        sbW.append(charArray[i15]);
                                        strValueOf = sbW.toString();
                                        zArr[i15] = true;
                                        i14 = i15;
                                        length = length;
                                        z16 = true;
                                    }
                                }
                                i16 = length;
                            }
                            String str4 = strValueOf;
                            int i27 = i11;
                            dMeasureText = ((double) paint.measureText(str4)) * d17;
                            if (z10) {
                                d26 = dMeasureText;
                            } else {
                                d26 = dMeasureText;
                                d38 = (((double) fArr2[i13]) * d17) - d26;
                            }
                            if (c == ' ') {
                                z17 = true;
                            } else {
                                z17 = false;
                            }
                            if (z17) {
                                d27 = d39;
                            } else {
                                d27 = 0.0d;
                            }
                            d28 = d27 + d40 + d26;
                            if (z15) {
                                d29 = 0.0d;
                            } else {
                                d29 = d38 + d28;
                            }
                            double dC2 = c1365wE.c(d29);
                            double d47 = c1365wE.d();
                            boolean z24 = z17;
                            C1365w.b(c1365wE.f22469D, c1365wE.f22488i);
                            i17 = c1365wE.f22474I + 1;
                            sArr = c1365wE.f22500y;
                            if (i17 < sArr.length) {
                                c1365wE.f22474I = i17;
                                c1365wE.f22498u += F.d(sArr[i17], c1365wE.f22479N, f11, c1365wE.f22494q);
                            }
                            double d48 = c1365wE.f22498u;
                            C1365w.b(c1365wE.f22470E, c1365wE.j);
                            i18 = c1365wE.f22475J + 1;
                            sArr2 = c1365wE.f22501z;
                            if (i18 < sArr2.length) {
                                c1365wE.f22475J = i18;
                                c1365wE.f22499v += F.d(sArr2[i18], c1365wE.f22480O, f11, c1365wE.f22494q);
                            }
                            double d49 = c1365wE.f22499v;
                            float f13 = f11;
                            C1365w.b(c1365wE.f22471F, c1365wE.k);
                            int iMin = Math.min(c1365wE.f22476K + 1, c1365wE.f22466A.length - 1);
                            c1365wE.f22476K = iMin;
                            double d50 = c1365wE.f22466A[iMin];
                            if (!z15 || z24) {
                                fArr5 = fArr4;
                            } else {
                                double d51 = d26 * d42;
                                double d52 = (((dC2 + d48) * d42) + d15) - (d28 * d42);
                                if (z20) {
                                    double d53 = d52 + d51;
                                    float[] fArr7 = fArr4;
                                    double d54 = d51 / 2.0d;
                                    double d55 = d52 + d54;
                                    if (d55 <= d10 && d55 >= d43) {
                                        if (z13) {
                                            pathMeasure.getMatrix((float) d55, matrix2, 3);
                                            fArr5 = fArr7;
                                            c1365wE = c1365wE;
                                        } else {
                                            if (d52 < 0.0d) {
                                                float f14 = f10;
                                                pathMeasure.getMatrix(f14, matrix, 3);
                                                matrix.preTranslate((float) d52, f14);
                                                i19 = 1;
                                            } else {
                                                i19 = 1;
                                                pathMeasure.getMatrix((float) d52, matrix, 1);
                                            }
                                            pathMeasure.getMatrix((float) d55, matrix2, i19);
                                            if (d53 > d14) {
                                                pathMeasure.getMatrix((float) d14, matrix3, 3);
                                                matrix3.preTranslate((float) (d53 - d14), CropImageView.DEFAULT_ASPECT_RATIO);
                                            } else {
                                                pathMeasure.getMatrix((float) d53, matrix3, i19);
                                            }
                                            matrix.getValues(fArr3);
                                            matrix3.getValues(fArr7);
                                            fArr5 = fArr7;
                                            matrix2.preRotate((float) (Math.atan2(((double) fArr7[5]) - ((double) fArr3[5]), ((double) fArr7[2]) - ((double) fArr3[2])) * 57.29577951308232d * d42));
                                        }
                                        matrix2.preTranslate((float) (-d54), (float) (d49 + d46));
                                        d30 = d19;
                                        i27 = i27;
                                        matrix2.preScale((float) d30, i27);
                                        matrix2.postTranslate(CropImageView.DEFAULT_ASPECT_RATIO, (float) d47);
                                    } else {
                                        fArr5 = fArr7;
                                    }
                                } else {
                                    matrix = matrix;
                                    fArr5 = fArr4;
                                    c1365wE = c1365wE;
                                    d30 = d19;
                                    i27 = i27;
                                    matrix2.setTranslate((float) d52, (float) (d47 + d49 + d46));
                                }
                                matrix2.preRotate((float) d50);
                                if (z16) {
                                    float[] fArr8 = fArr3;
                                    path4 = new Path();
                                    int length3 = str4.length();
                                    pathMeasure2 = pathMeasure;
                                    fArr6 = fArr8;
                                    str2 = str4;
                                    paint = paint;
                                    paint.getTextPath(str2, 0, length3, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, path4);
                                    arrayList4 = arrayList2;
                                } else {
                                    pathMeasure2 = pathMeasure;
                                    fArr6 = fArr3;
                                    str2 = str4;
                                    int i28 = c >> 8;
                                    int[] iArr2 = iArr[i28];
                                    int i29 = iArr2 == null ? 0 : iArr2[c & 255];
                                    if (i29 != 0) {
                                        arrayList4 = arrayList2;
                                        path3 = (Path) arrayList4.get(i29);
                                        paint = paint;
                                    } else {
                                        path3 = new Path();
                                        paint = paint;
                                        ArrayList arrayList10 = arrayList2;
                                        paint.getTextPath(str2, 0, 1, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, path3);
                                        int[] iArr3 = iArr[i28];
                                        if (iArr3 == null) {
                                            iArr3 = new int[256];
                                            iArr[i28] = iArr3;
                                        }
                                        iArr3[c & 255] = arrayList10.size();
                                        arrayList4 = arrayList10;
                                        arrayList4.add(path3);
                                    }
                                    Path path8 = new Path();
                                    path8.addPath(path3);
                                    path4 = path8;
                                }
                                RectF rectF = new RectF();
                                path4.computeBounds(rectF, true);
                                if (rectF.width() == CropImageView.DEFAULT_ASPECT_RATIO) {
                                    canvas.save();
                                    canvas.concat(matrix2);
                                    arrayList6.add(str2);
                                    arrayList3 = arrayList9;
                                    arrayList3.add(new Matrix(matrix2));
                                    canvas.drawText(str2, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, paint);
                                    canvas.restore();
                                    path2 = path7;
                                } else {
                                    arrayList3 = arrayList9;
                                    path4.transform(matrix2);
                                    path2 = path7;
                                    path2.addPath(path4);
                                }
                                d19 = d30;
                                path7 = path2;
                                arrayList2 = arrayList4;
                                arrayList9 = arrayList3;
                                pathMeasure = pathMeasure2;
                                fArr3 = fArr6;
                                i11 = i27;
                                matrix = matrix;
                                c1365wE = c1365wE;
                                length = i16;
                                f11 = f13;
                                i12 = i13 + 1;
                                fArr4 = fArr5;
                            }
                            pathMeasure2 = pathMeasure;
                            c1365wE = c1365wE;
                            fArr6 = fArr3;
                            path2 = path7;
                            arrayList3 = arrayList9;
                            arrayList4 = arrayList2;
                            d30 = d19;
                            d19 = d30;
                            path7 = path2;
                            arrayList2 = arrayList4;
                            arrayList9 = arrayList3;
                            pathMeasure = pathMeasure2;
                            fArr3 = fArr6;
                            i11 = i27;
                            matrix = matrix;
                            c1365wE = c1365wE;
                            length = i16;
                            f11 = f13;
                            i12 = i13 + 1;
                            fArr4 = fArr5;
                        }
                        path = path7;
                        c10 = this;
                    }
                    dC = d25;
                    matrix = new Matrix();
                    Matrix matrix4 = new Matrix();
                    Matrix matrix5 = new Matrix();
                    fArr3 = new float[9];
                    fArr4 = new float[9];
                    double d410 = dC;
                    i12 = 0;
                    while (i12 < length) {
                        c = charArray[i12];
                        strValueOf = String.valueOf(c);
                        z15 = zArr[i12];
                        i13 = i12;
                        if (z15) {
                            strValueOf = "";
                            i16 = length;
                            z16 = false;
                            f10 = CropImageView.DEFAULT_ASPECT_RATIO;
                        } else {
                            i14 = i13;
                            z16 = false;
                            f10 = CropImageView.DEFAULT_ASPECT_RATIO;
                            while (true) {
                                i15 = i14 + 1;
                                if (i15 >= length) {
                                }
                                i16 = length;
                                StringBuilder sbW2 = androidx.compose.foundation.text.o.w(strValueOf);
                                sbW2.append(charArray[i15]);
                                strValueOf = sbW2.toString();
                                zArr[i15] = true;
                                i14 = i15;
                                length = length;
                                z16 = true;
                            }
                        }
                        String str5 = strValueOf;
                        int i210 = i11;
                        dMeasureText = ((double) paint.measureText(str5)) * d17;
                        if (z10) {
                            d26 = dMeasureText;
                            d38 = (((double) fArr2[i13]) * d17) - d26;
                        } else {
                            d26 = dMeasureText;
                        }
                        if (c == ' ') {
                            z17 = true;
                        } else {
                            z17 = false;
                        }
                        if (z17) {
                            d27 = d39;
                        } else {
                            d27 = 0.0d;
                        }
                        d28 = d27 + d40 + d26;
                        if (z15) {
                            d29 = 0.0d;
                        } else {
                            d29 = d38 + d28;
                        }
                        double dC3 = c1365wE.c(d29);
                        double d411 = c1365wE.d();
                        boolean z25 = z17;
                        C1365w.b(c1365wE.f22469D, c1365wE.f22488i);
                        i17 = c1365wE.f22474I + 1;
                        sArr = c1365wE.f22500y;
                        if (i17 < sArr.length) {
                            c1365wE.f22474I = i17;
                            c1365wE.f22498u += F.d(sArr[i17], c1365wE.f22479N, f11, c1365wE.f22494q);
                        }
                        double d412 = c1365wE.f22498u;
                        C1365w.b(c1365wE.f22470E, c1365wE.j);
                        i18 = c1365wE.f22475J + 1;
                        sArr2 = c1365wE.f22501z;
                        if (i18 < sArr2.length) {
                            c1365wE.f22475J = i18;
                            c1365wE.f22499v += F.d(sArr2[i18], c1365wE.f22480O, f11, c1365wE.f22494q);
                        }
                        double d413 = c1365wE.f22499v;
                        float f15 = f11;
                        C1365w.b(c1365wE.f22471F, c1365wE.k);
                        int iMin2 = Math.min(c1365wE.f22476K + 1, c1365wE.f22466A.length - 1);
                        c1365wE.f22476K = iMin2;
                        double d56 = c1365wE.f22466A[iMin2];
                        if (z15) {
                            fArr5 = fArr4;
                            pathMeasure2 = pathMeasure;
                            c1365wE = c1365wE;
                            fArr6 = fArr3;
                            path2 = path7;
                            arrayList3 = arrayList9;
                            arrayList4 = arrayList2;
                            d30 = d19;
                        } else {
                            fArr5 = fArr4;
                            pathMeasure2 = pathMeasure;
                            c1365wE = c1365wE;
                            fArr6 = fArr3;
                            path2 = path7;
                            arrayList3 = arrayList9;
                            arrayList4 = arrayList2;
                            d30 = d19;
                        }
                        d19 = d30;
                        path7 = path2;
                        arrayList2 = arrayList4;
                        arrayList9 = arrayList3;
                        pathMeasure = pathMeasure2;
                        fArr3 = fArr6;
                        i11 = i210;
                        matrix = matrix;
                        c1365wE = c1365wE;
                        length = i16;
                        f11 = f15;
                        i12 = i13 + 1;
                        fArr4 = fArr5;
                    }
                    path = path7;
                    c10 = this;
                } else {
                    d11 = (-dJ) / 2.0d;
                }
                d12 = c1365wE.f22494q;
                if (z20) {
                    d33 = c10.f22327s;
                    d13 = d12;
                    if (d33.f22337s == TextProperties$TextPathMidLine.sharp) {
                        z18 = true;
                    } else {
                        z18 = false;
                    }
                    if (d33.f22336r == TextProperties$TextPathSide.right) {
                        i21 = -1;
                    } else {
                        i21 = 1;
                    }
                    boolean z26 = z18;
                    d34 = F.d(d33.f22338t, d10, c10.mScale, d13);
                    int i211 = i21;
                    d14 = d10;
                    d15 = d11 + d34;
                    if (z22) {
                        d35 = d14 / 2.0d;
                        if (textProperties$TextAnchor == TextProperties$TextAnchor.middle) {
                            d36 = -d35;
                        } else {
                            d36 = 0.0d;
                        }
                        double d414 = d34 + d36;
                        d10 = d414 + d14;
                        d16 = d414;
                    } else {
                        d10 = d14;
                        d16 = 0.0d;
                    }
                    i11 = i211;
                    z12 = z26;
                } else {
                    d13 = d12;
                    d14 = d10;
                    d15 = d11;
                    d16 = 0.0d;
                    i11 = 1;
                    z12 = false;
                }
                s10 = c10.f22342g;
                d17 = 1.0d;
                if (s10 != null) {
                    z13 = z12;
                    d32 = F.d(s10, canvas.getWidth(), c10.mScale, d13);
                    if (d32 >= 0.0d) {
                        throw new IllegalArgumentException("Negative textLength value");
                    }
                    if (B0.f22313b[c10.f22344i.ordinal()] != 2) {
                        d40 = ((d32 - dJ) / ((double) (length - 1))) + d40;
                    } else {
                        d17 = d32 / dJ;
                    }
                } else {
                    z13 = z12;
                }
                double d415 = i11;
                double d416 = d16;
                double d417 = d17 * d415;
                Paint.FontMetrics fontMetrics2 = paint.getFontMetrics();
                arrayList2 = arrayList8;
                d18 = fontMetrics2.descent;
                float f16 = fontMetrics2.leading;
                d19 = d417;
                d20 = ((double) f16) + d18;
                d21 = (-fontMetrics2.ascent) + f16;
                d22 = -fontMetrics2.top;
                d23 = d22 + d20;
                if (c10.f22343h == null) {
                    str = c10.f22343h;
                    break;
                }
                parent3 = c10.getParent();
                while (true) {
                    if (parent3 != null) {
                        str = c10.f22343h;
                        break;
                    }
                    if (!(parent3 instanceof E0)) {
                    }
                    parent3 = parent3.getParent();
                }
                if (c10.j == null) {
                    parent2 = c10.getParent();
                    while (true) {
                        if (parent2 != null) {
                            d24 = d22;
                            if (parent2 instanceof E0) {
                            }
                            parent2 = parent2.getParent();
                            d22 = d24;
                        } else {
                            d24 = d22;
                            if (c10.j == null) {
                                c10.j = TextProperties$AlignmentBaseline.baseline;
                            }
                            textProperties$AlignmentBaseline = c10.j;
                        }
                    }
                } else {
                    d24 = d22;
                    if (c10.j == null) {
                        c10.j = TextProperties$AlignmentBaseline.baseline;
                    }
                    textProperties$AlignmentBaseline = c10.j;
                }
                if (textProperties$AlignmentBaseline != null) {
                    switch (B0.c[textProperties$AlignmentBaseline.ordinal()]) {
                        case 2:
                        case 3:
                        case 4:
                        case 6:
                            z14 = false;
                            dHeight = -d18;
                            break;
                        case 5:
                        default:
                            dHeight = 0.0d;
                            z14 = false;
                            break;
                        case 7:
                            Rect rect2 = new Rect();
                            z14 = false;
                            paint.getTextBounds("x", 0, 1, rect2);
                            dHeight = ((double) rect2.height()) / 2.0d;
                            break;
                        case 8:
                            dHeight = (d21 - d18) / 2.0d;
                            z14 = false;
                            break;
                        case 9:
                            d31 = 0.5d;
                            dHeight = d31 * d21;
                            z14 = false;
                            break;
                        case 10:
                            d31 = 0.8d;
                            dHeight = d31 * d21;
                            z14 = false;
                            break;
                        case 11:
                        case 12:
                        case 13:
                            dHeight = d21;
                            z14 = false;
                            break;
                        case 14:
                            dHeight = d20;
                            z14 = false;
                            break;
                        case 15:
                            dHeight = d23 / 2.0d;
                            z14 = false;
                            break;
                        case 16:
                            dHeight = d24;
                            z14 = false;
                            break;
                    }
                } else {
                    z14 = false;
                    dHeight = 0.0d;
                }
                if (str != null) {
                    d25 = dHeight;
                } else {
                    d25 = dHeight;
                }
                dC = d25;
                matrix = new Matrix();
                Matrix matrix6 = new Matrix();
                Matrix matrix7 = new Matrix();
                fArr3 = new float[9];
                fArr4 = new float[9];
                double d418 = dC;
                i12 = 0;
                while (i12 < length) {
                    c = charArray[i12];
                    strValueOf = String.valueOf(c);
                    z15 = zArr[i12];
                    i13 = i12;
                    if (z15) {
                        strValueOf = "";
                        i16 = length;
                        z16 = false;
                        f10 = CropImageView.DEFAULT_ASPECT_RATIO;
                    } else {
                        i14 = i13;
                        z16 = false;
                        f10 = CropImageView.DEFAULT_ASPECT_RATIO;
                        while (true) {
                            i15 = i14 + 1;
                            if (i15 >= length) {
                            }
                            i16 = length;
                            StringBuilder sbW3 = androidx.compose.foundation.text.o.w(strValueOf);
                            sbW3.append(charArray[i15]);
                            strValueOf = sbW3.toString();
                            zArr[i15] = true;
                            i14 = i15;
                            length = length;
                            z16 = true;
                        }
                    }
                    String str6 = strValueOf;
                    int i212 = i11;
                    dMeasureText = ((double) paint.measureText(str6)) * d17;
                    if (z10) {
                        d26 = dMeasureText;
                        d38 = (((double) fArr2[i13]) * d17) - d26;
                    } else {
                        d26 = dMeasureText;
                    }
                    if (c == ' ') {
                        z17 = true;
                    } else {
                        z17 = false;
                    }
                    if (z17) {
                        d27 = d39;
                    } else {
                        d27 = 0.0d;
                    }
                    d28 = d27 + d40 + d26;
                    if (z15) {
                        d29 = 0.0d;
                    } else {
                        d29 = d38 + d28;
                    }
                    double dC4 = c1365wE.c(d29);
                    double d419 = c1365wE.d();
                    boolean z27 = z17;
                    C1365w.b(c1365wE.f22469D, c1365wE.f22488i);
                    i17 = c1365wE.f22474I + 1;
                    sArr = c1365wE.f22500y;
                    if (i17 < sArr.length) {
                        c1365wE.f22474I = i17;
                        c1365wE.f22498u += F.d(sArr[i17], c1365wE.f22479N, f11, c1365wE.f22494q);
                    }
                    double d4110 = c1365wE.f22498u;
                    C1365w.b(c1365wE.f22470E, c1365wE.j);
                    i18 = c1365wE.f22475J + 1;
                    sArr2 = c1365wE.f22501z;
                    if (i18 < sArr2.length) {
                        c1365wE.f22475J = i18;
                        c1365wE.f22499v += F.d(sArr2[i18], c1365wE.f22480O, f11, c1365wE.f22494q);
                    }
                    double d4111 = c1365wE.f22499v;
                    float f17 = f11;
                    C1365w.b(c1365wE.f22471F, c1365wE.k);
                    int iMin3 = Math.min(c1365wE.f22476K + 1, c1365wE.f22466A.length - 1);
                    c1365wE.f22476K = iMin3;
                    double d57 = c1365wE.f22466A[iMin3];
                    if (z15) {
                        fArr5 = fArr4;
                        pathMeasure2 = pathMeasure;
                        c1365wE = c1365wE;
                        fArr6 = fArr3;
                        path2 = path7;
                        arrayList3 = arrayList9;
                        arrayList4 = arrayList2;
                        d30 = d19;
                    } else {
                        fArr5 = fArr4;
                        pathMeasure2 = pathMeasure;
                        c1365wE = c1365wE;
                        fArr6 = fArr3;
                        path2 = path7;
                        arrayList3 = arrayList9;
                        arrayList4 = arrayList2;
                        d30 = d19;
                    }
                    d19 = d30;
                    path7 = path2;
                    arrayList2 = arrayList4;
                    arrayList9 = arrayList3;
                    pathMeasure = pathMeasure2;
                    fArr3 = fArr6;
                    i11 = i212;
                    matrix = matrix;
                    c1365wE = c1365wE;
                    length = i16;
                    f11 = f17;
                    i12 = i13 + 1;
                    fArr4 = fArr5;
                }
                path = path7;
                c10 = this;
            } else {
                z10 = z21;
            }
            i3 = Build.VERSION.SDK_INT;
            if (z11) {
                paint.setFontFeatureSettings("'rlig', 'liga', 'clig', 'calt', 'locl', 'ccmp', 'mark', 'mkmk','kern', 'hlig', 'cala', " + str3);
            } else {
                paint.setFontFeatureSettings("'rlig', 'liga', 'clig', 'calt', 'locl', 'ccmp', 'mark', 'mkmk','kern', 'liga' 0, 'clig' 0, 'dlig' 0, 'hlig' 0, 'cala' 0, " + str3);
            }
            if (i3 >= 26) {
                paint.setFontVariationSettings("'wght' " + c1363u.f22454f + c1363u.f22456h);
            }
            ReadableMap readableMap2 = c1363u.f22452d;
            fArr = new float[length];
            paint.getTextWidths(string, fArr);
            textProperties$TextAnchor = c1363u.j;
            arrayList = c10.e().f22481a;
            parent = c10.getParent();
            size = arrayList.size() - 1;
            e10 = c10;
            while (true) {
                fArr2 = fArr;
                if (size < 0) {
                    break;
                }
                break;
                break;
                e10 = (E0) parent;
                parent = e10.getParent();
                size--;
                arrayList = arrayList5;
                fArr = fArr2;
            }
            dJ = e10.j(paint);
            i10 = B0.f22312a[textProperties$TextAnchor.ordinal()];
            if (i10 != 2) {
                if (i10 != 3) {
                    d11 = 0.0d;
                } else {
                    d11 = -dJ;
                }
                d12 = c1365wE.f22494q;
                if (z20) {
                    d33 = c10.f22327s;
                    d13 = d12;
                    if (d33.f22337s == TextProperties$TextPathMidLine.sharp) {
                        z18 = true;
                    } else {
                        z18 = false;
                    }
                    if (d33.f22336r == TextProperties$TextPathSide.right) {
                        i21 = -1;
                    } else {
                        i21 = 1;
                    }
                    boolean z28 = z18;
                    d34 = F.d(d33.f22338t, d10, c10.mScale, d13);
                    int i213 = i21;
                    d14 = d10;
                    d15 = d11 + d34;
                    if (z22) {
                        d35 = d14 / 2.0d;
                        if (textProperties$TextAnchor == TextProperties$TextAnchor.middle) {
                            d36 = -d35;
                        } else {
                            d36 = 0.0d;
                        }
                        double d4112 = d34 + d36;
                        d10 = d4112 + d14;
                        d16 = d4112;
                    } else {
                        d10 = d14;
                        d16 = 0.0d;
                    }
                    i11 = i213;
                    z12 = z28;
                } else {
                    d13 = d12;
                    d14 = d10;
                    d15 = d11;
                    d16 = 0.0d;
                    i11 = 1;
                    z12 = false;
                }
                s10 = c10.f22342g;
                d17 = 1.0d;
                if (s10 != null) {
                    z13 = z12;
                    d32 = F.d(s10, canvas.getWidth(), c10.mScale, d13);
                    if (d32 >= 0.0d) {
                        throw new IllegalArgumentException("Negative textLength value");
                    }
                    if (B0.f22313b[c10.f22344i.ordinal()] != 2) {
                        d40 = ((d32 - dJ) / ((double) (length - 1))) + d40;
                    } else {
                        d17 = d32 / dJ;
                    }
                } else {
                    z13 = z12;
                }
                double d4113 = i11;
                double d4114 = d16;
                double d4115 = d17 * d4113;
                Paint.FontMetrics fontMetrics3 = paint.getFontMetrics();
                arrayList2 = arrayList8;
                d18 = fontMetrics3.descent;
                float f18 = fontMetrics3.leading;
                d19 = d4115;
                d20 = ((double) f18) + d18;
                d21 = (-fontMetrics3.ascent) + f18;
                d22 = -fontMetrics3.top;
                d23 = d22 + d20;
                if (c10.f22343h == null) {
                    str = c10.f22343h;
                    break;
                }
                parent3 = c10.getParent();
                while (true) {
                    if (parent3 != null) {
                        str = c10.f22343h;
                        break;
                    }
                    if (!(parent3 instanceof E0)) {
                    }
                    parent3 = parent3.getParent();
                }
                if (c10.j == null) {
                    parent2 = c10.getParent();
                    while (true) {
                        if (parent2 != null) {
                            d24 = d22;
                            if (parent2 instanceof E0) {
                            }
                            parent2 = parent2.getParent();
                            d22 = d24;
                        } else {
                            d24 = d22;
                            if (c10.j == null) {
                                c10.j = TextProperties$AlignmentBaseline.baseline;
                            }
                            textProperties$AlignmentBaseline = c10.j;
                        }
                    }
                } else {
                    d24 = d22;
                    if (c10.j == null) {
                        c10.j = TextProperties$AlignmentBaseline.baseline;
                    }
                    textProperties$AlignmentBaseline = c10.j;
                }
                if (textProperties$AlignmentBaseline != null) {
                    switch (B0.c[textProperties$AlignmentBaseline.ordinal()]) {
                        case 2:
                        case 3:
                        case 4:
                        case 6:
                            z14 = false;
                            dHeight = -d18;
                            break;
                        case 5:
                        default:
                            dHeight = 0.0d;
                            z14 = false;
                            break;
                        case 7:
                            Rect rect3 = new Rect();
                            z14 = false;
                            paint.getTextBounds("x", 0, 1, rect3);
                            dHeight = ((double) rect3.height()) / 2.0d;
                            break;
                        case 8:
                            dHeight = (d21 - d18) / 2.0d;
                            z14 = false;
                            break;
                        case 9:
                            d31 = 0.5d;
                            dHeight = d31 * d21;
                            z14 = false;
                            break;
                        case 10:
                            d31 = 0.8d;
                            dHeight = d31 * d21;
                            z14 = false;
                            break;
                        case 11:
                        case 12:
                        case 13:
                            dHeight = d21;
                            z14 = false;
                            break;
                        case 14:
                            dHeight = d20;
                            z14 = false;
                            break;
                        case 15:
                            dHeight = d23 / 2.0d;
                            z14 = false;
                            break;
                        case 16:
                            dHeight = d24;
                            z14 = false;
                            break;
                    }
                } else {
                    z14 = false;
                    dHeight = 0.0d;
                }
                if (str != null) {
                    d25 = dHeight;
                } else {
                    d25 = dHeight;
                }
                dC = d25;
                matrix = new Matrix();
                Matrix matrix8 = new Matrix();
                Matrix matrix9 = new Matrix();
                fArr3 = new float[9];
                fArr4 = new float[9];
                double d4116 = dC;
                i12 = 0;
                while (i12 < length) {
                    c = charArray[i12];
                    strValueOf = String.valueOf(c);
                    z15 = zArr[i12];
                    i13 = i12;
                    if (z15) {
                        strValueOf = "";
                        i16 = length;
                        z16 = false;
                        f10 = CropImageView.DEFAULT_ASPECT_RATIO;
                    } else {
                        i14 = i13;
                        z16 = false;
                        f10 = CropImageView.DEFAULT_ASPECT_RATIO;
                        while (true) {
                            i15 = i14 + 1;
                            if (i15 >= length) {
                            }
                            i16 = length;
                            StringBuilder sbW4 = androidx.compose.foundation.text.o.w(strValueOf);
                            sbW4.append(charArray[i15]);
                            strValueOf = sbW4.toString();
                            zArr[i15] = true;
                            i14 = i15;
                            length = length;
                            z16 = true;
                        }
                    }
                    String str7 = strValueOf;
                    int i214 = i11;
                    dMeasureText = ((double) paint.measureText(str7)) * d17;
                    if (z10) {
                        d26 = dMeasureText;
                        d38 = (((double) fArr2[i13]) * d17) - d26;
                    } else {
                        d26 = dMeasureText;
                    }
                    if (c == ' ') {
                        z17 = true;
                    } else {
                        z17 = false;
                    }
                    if (z17) {
                        d27 = d39;
                    } else {
                        d27 = 0.0d;
                    }
                    d28 = d27 + d40 + d26;
                    if (z15) {
                        d29 = 0.0d;
                    } else {
                        d29 = d38 + d28;
                    }
                    double dC5 = c1365wE.c(d29);
                    double d4117 = c1365wE.d();
                    boolean z29 = z17;
                    C1365w.b(c1365wE.f22469D, c1365wE.f22488i);
                    i17 = c1365wE.f22474I + 1;
                    sArr = c1365wE.f22500y;
                    if (i17 < sArr.length) {
                        c1365wE.f22474I = i17;
                        c1365wE.f22498u += F.d(sArr[i17], c1365wE.f22479N, f11, c1365wE.f22494q);
                    }
                    double d4118 = c1365wE.f22498u;
                    C1365w.b(c1365wE.f22470E, c1365wE.j);
                    i18 = c1365wE.f22475J + 1;
                    sArr2 = c1365wE.f22501z;
                    if (i18 < sArr2.length) {
                        c1365wE.f22475J = i18;
                        c1365wE.f22499v += F.d(sArr2[i18], c1365wE.f22480O, f11, c1365wE.f22494q);
                    }
                    double d4119 = c1365wE.f22499v;
                    float f19 = f11;
                    C1365w.b(c1365wE.f22471F, c1365wE.k);
                    int iMin4 = Math.min(c1365wE.f22476K + 1, c1365wE.f22466A.length - 1);
                    c1365wE.f22476K = iMin4;
                    double d58 = c1365wE.f22466A[iMin4];
                    if (z15) {
                        fArr5 = fArr4;
                        pathMeasure2 = pathMeasure;
                        c1365wE = c1365wE;
                        fArr6 = fArr3;
                        path2 = path7;
                        arrayList3 = arrayList9;
                        arrayList4 = arrayList2;
                        d30 = d19;
                    } else {
                        fArr5 = fArr4;
                        pathMeasure2 = pathMeasure;
                        c1365wE = c1365wE;
                        fArr6 = fArr3;
                        path2 = path7;
                        arrayList3 = arrayList9;
                        arrayList4 = arrayList2;
                        d30 = d19;
                    }
                    d19 = d30;
                    path7 = path2;
                    arrayList2 = arrayList4;
                    arrayList9 = arrayList3;
                    pathMeasure = pathMeasure2;
                    fArr3 = fArr6;
                    i11 = i214;
                    matrix = matrix;
                    c1365wE = c1365wE;
                    length = i16;
                    f11 = f19;
                    i12 = i13 + 1;
                    fArr4 = fArr5;
                }
                path = path7;
                c10 = this;
            } else {
                d11 = (-dJ) / 2.0d;
            }
            d12 = c1365wE.f22494q;
            if (z20) {
                d33 = c10.f22327s;
                d13 = d12;
                if (d33.f22337s == TextProperties$TextPathMidLine.sharp) {
                    z18 = true;
                } else {
                    z18 = false;
                }
                if (d33.f22336r == TextProperties$TextPathSide.right) {
                    i21 = -1;
                } else {
                    i21 = 1;
                }
                boolean z210 = z18;
                d34 = F.d(d33.f22338t, d10, c10.mScale, d13);
                int i215 = i21;
                d14 = d10;
                d15 = d11 + d34;
                if (z22) {
                    d35 = d14 / 2.0d;
                    if (textProperties$TextAnchor == TextProperties$TextAnchor.middle) {
                        d36 = -d35;
                    } else {
                        d36 = 0.0d;
                    }
                    double d41110 = d34 + d36;
                    d10 = d41110 + d14;
                    d16 = d41110;
                } else {
                    d10 = d14;
                    d16 = 0.0d;
                }
                i11 = i215;
                z12 = z210;
            } else {
                d13 = d12;
                d14 = d10;
                d15 = d11;
                d16 = 0.0d;
                i11 = 1;
                z12 = false;
            }
            s10 = c10.f22342g;
            d17 = 1.0d;
            if (s10 != null) {
                z13 = z12;
                d32 = F.d(s10, canvas.getWidth(), c10.mScale, d13);
                if (d32 >= 0.0d) {
                    throw new IllegalArgumentException("Negative textLength value");
                }
                if (B0.f22313b[c10.f22344i.ordinal()] != 2) {
                    d40 = ((d32 - dJ) / ((double) (length - 1))) + d40;
                } else {
                    d17 = d32 / dJ;
                }
            } else {
                z13 = z12;
            }
            double d41111 = i11;
            double d41112 = d16;
            double d41113 = d17 * d41111;
            Paint.FontMetrics fontMetrics4 = paint.getFontMetrics();
            arrayList2 = arrayList8;
            d18 = fontMetrics4.descent;
            float f110 = fontMetrics4.leading;
            d19 = d41113;
            d20 = ((double) f110) + d18;
            d21 = (-fontMetrics4.ascent) + f110;
            d22 = -fontMetrics4.top;
            d23 = d22 + d20;
            if (c10.f22343h == null) {
                str = c10.f22343h;
                break;
            }
            parent3 = c10.getParent();
            while (true) {
                if (parent3 != null) {
                    str = c10.f22343h;
                    break;
                }
                if (!(parent3 instanceof E0)) {
                }
                parent3 = parent3.getParent();
            }
            if (c10.j == null) {
                parent2 = c10.getParent();
                while (true) {
                    if (parent2 != null) {
                        d24 = d22;
                        if (parent2 instanceof E0) {
                        }
                        parent2 = parent2.getParent();
                        d22 = d24;
                    } else {
                        d24 = d22;
                        if (c10.j == null) {
                            c10.j = TextProperties$AlignmentBaseline.baseline;
                        }
                        textProperties$AlignmentBaseline = c10.j;
                    }
                }
            } else {
                d24 = d22;
                if (c10.j == null) {
                    c10.j = TextProperties$AlignmentBaseline.baseline;
                }
                textProperties$AlignmentBaseline = c10.j;
            }
            if (textProperties$AlignmentBaseline != null) {
                switch (B0.c[textProperties$AlignmentBaseline.ordinal()]) {
                    case 2:
                    case 3:
                    case 4:
                    case 6:
                        z14 = false;
                        dHeight = -d18;
                        break;
                    case 5:
                    default:
                        dHeight = 0.0d;
                        z14 = false;
                        break;
                    case 7:
                        Rect rect4 = new Rect();
                        z14 = false;
                        paint.getTextBounds("x", 0, 1, rect4);
                        dHeight = ((double) rect4.height()) / 2.0d;
                        break;
                    case 8:
                        dHeight = (d21 - d18) / 2.0d;
                        z14 = false;
                        break;
                    case 9:
                        d31 = 0.5d;
                        dHeight = d31 * d21;
                        z14 = false;
                        break;
                    case 10:
                        d31 = 0.8d;
                        dHeight = d31 * d21;
                        z14 = false;
                        break;
                    case 11:
                    case 12:
                    case 13:
                        dHeight = d21;
                        z14 = false;
                        break;
                    case 14:
                        dHeight = d20;
                        z14 = false;
                        break;
                    case 15:
                        dHeight = d23 / 2.0d;
                        z14 = false;
                        break;
                    case 16:
                        dHeight = d24;
                        z14 = false;
                        break;
                }
            } else {
                z14 = false;
                dHeight = 0.0d;
            }
            if (str != null) {
                d25 = dHeight;
            } else {
                d25 = dHeight;
            }
            dC = d25;
            matrix = new Matrix();
            Matrix matrix10 = new Matrix();
            Matrix matrix11 = new Matrix();
            fArr3 = new float[9];
            fArr4 = new float[9];
            double d41114 = dC;
            i12 = 0;
            while (i12 < length) {
                c = charArray[i12];
                strValueOf = String.valueOf(c);
                z15 = zArr[i12];
                i13 = i12;
                if (z15) {
                    strValueOf = "";
                    i16 = length;
                    z16 = false;
                    f10 = CropImageView.DEFAULT_ASPECT_RATIO;
                } else {
                    i14 = i13;
                    z16 = false;
                    f10 = CropImageView.DEFAULT_ASPECT_RATIO;
                    while (true) {
                        i15 = i14 + 1;
                        if (i15 >= length) {
                        }
                        i16 = length;
                        StringBuilder sbW5 = androidx.compose.foundation.text.o.w(strValueOf);
                        sbW5.append(charArray[i15]);
                        strValueOf = sbW5.toString();
                        zArr[i15] = true;
                        i14 = i15;
                        length = length;
                        z16 = true;
                    }
                }
                String str8 = strValueOf;
                int i216 = i11;
                dMeasureText = ((double) paint.measureText(str8)) * d17;
                if (z10) {
                    d26 = dMeasureText;
                    d38 = (((double) fArr2[i13]) * d17) - d26;
                } else {
                    d26 = dMeasureText;
                }
                if (c == ' ') {
                    z17 = true;
                } else {
                    z17 = false;
                }
                if (z17) {
                    d27 = d39;
                } else {
                    d27 = 0.0d;
                }
                d28 = d27 + d40 + d26;
                if (z15) {
                    d29 = 0.0d;
                } else {
                    d29 = d38 + d28;
                }
                double dC6 = c1365wE.c(d29);
                double d41115 = c1365wE.d();
                boolean z211 = z17;
                C1365w.b(c1365wE.f22469D, c1365wE.f22488i);
                i17 = c1365wE.f22474I + 1;
                sArr = c1365wE.f22500y;
                if (i17 < sArr.length) {
                    c1365wE.f22474I = i17;
                    c1365wE.f22498u += F.d(sArr[i17], c1365wE.f22479N, f11, c1365wE.f22494q);
                }
                double d41116 = c1365wE.f22498u;
                C1365w.b(c1365wE.f22470E, c1365wE.j);
                i18 = c1365wE.f22475J + 1;
                sArr2 = c1365wE.f22501z;
                if (i18 < sArr2.length) {
                    c1365wE.f22475J = i18;
                    c1365wE.f22499v += F.d(sArr2[i18], c1365wE.f22480O, f11, c1365wE.f22494q);
                }
                double d41117 = c1365wE.f22499v;
                float f111 = f11;
                C1365w.b(c1365wE.f22471F, c1365wE.k);
                int iMin5 = Math.min(c1365wE.f22476K + 1, c1365wE.f22466A.length - 1);
                c1365wE.f22476K = iMin5;
                double d59 = c1365wE.f22466A[iMin5];
                if (z15) {
                    fArr5 = fArr4;
                    pathMeasure2 = pathMeasure;
                    c1365wE = c1365wE;
                    fArr6 = fArr3;
                    path2 = path7;
                    arrayList3 = arrayList9;
                    arrayList4 = arrayList2;
                    d30 = d19;
                } else {
                    fArr5 = fArr4;
                    pathMeasure2 = pathMeasure;
                    c1365wE = c1365wE;
                    fArr6 = fArr3;
                    path2 = path7;
                    arrayList3 = arrayList9;
                    arrayList4 = arrayList2;
                    d30 = d19;
                }
                d19 = d30;
                path7 = path2;
                arrayList2 = arrayList4;
                arrayList9 = arrayList3;
                pathMeasure = pathMeasure2;
                fArr3 = fArr6;
                i11 = i216;
                matrix = matrix;
                c1365wE = c1365wE;
                length = i16;
                f11 = f111;
                i12 = i13 + 1;
                fArr4 = fArr5;
            }
            path = path7;
            c10 = this;
        } else {
            path = path6;
        }
        c10.f22325q = path;
        c10.f();
        return c10.f22325q;
    }

    @Override // com.horcrux.svg.C1366x, com.horcrux.svg.RenderableView, com.horcrux.svg.VirtualView
    public final int hitTest(float[] fArr) {
        Region region;
        if (this.f22326r == null) {
            return super.hitTest(fArr);
        }
        if (this.mPath != null && this.mInvertible) {
            float[] fArr2 = new float[2];
            this.mInvMatrix.mapPoints(fArr2, fArr);
            int iRound = Math.round(fArr2[0]);
            int iRound2 = Math.round(fArr2[1]);
            initBounds();
            Region region2 = this.mRegion;
            if ((region2 != null && region2.contains(iRound, iRound2)) || ((region = this.mStrokeRegion) != null && region.contains(iRound, iRound2))) {
                if (getClipPath() == null || this.mClipRegion.contains(iRound, iRound2)) {
                    return getId();
                }
                return -1;
            }
        }
        return -1;
    }

    @Override // com.horcrux.svg.E0, com.horcrux.svg.VirtualView, android.view.View
    public final void invalidate() {
        this.f22325q = null;
        super.invalidate();
    }

    @Override // com.horcrux.svg.E0
    public final double j(Paint paint) {
        if (!Double.isNaN(this.f22349p)) {
            return this.f22349p;
        }
        String str = this.f22326r;
        double dJ = 0.0d;
        if (str == null) {
            for (int i3 = 0; i3 < getChildCount(); i3++) {
                View childAt = getChildAt(i3);
                if (childAt instanceof E0) {
                    dJ = ((E0) childAt).j(paint) + dJ;
                }
            }
            this.f22349p = dJ;
            return dJ;
        }
        if (str.length() == 0) {
            this.f22349p = 0.0d;
            return 0.0d;
        }
        C1363u c1363u = e().f22495r;
        m(paint, c1363u);
        l(paint, c1363u);
        double dMeasureText = paint.measureText(str);
        this.f22349p = dMeasureText;
        return dMeasureText;
    }

    public final void l(Paint paint, C1363u c1363u) {
        int i3 = Build.VERSION.SDK_INT;
        double d10 = c1363u.f22460n;
        String str = c1363u.f22455g;
        paint.setLetterSpacing((float) (d10 / (c1363u.f22450a * ((double) this.mScale))));
        if (d10 == 0.0d && c1363u.f22457i == TextProperties$FontVariantLigatures.normal) {
            paint.setFontFeatureSettings("'rlig', 'liga', 'clig', 'calt', 'locl', 'ccmp', 'mark', 'mkmk','kern', 'hlig', 'cala', " + str);
        } else {
            paint.setFontFeatureSettings("'rlig', 'liga', 'clig', 'calt', 'locl', 'ccmp', 'mark', 'mkmk','kern', 'liga' 0, 'clig' 0, 'dlig' 0, 'hlig' 0, 'cala' 0, " + str);
        }
        if (i3 >= 26) {
            paint.setFontVariationSettings("'wght' " + c1363u.f22454f + c1363u.f22456h);
        }
    }

    public final void m(Paint paint, C1363u c1363u) {
        Typeface typefaceCreateFromAsset;
        TextProperties$FontWeight textProperties$FontWeight = c1363u.f22453e;
        String str = c1363u.f22456h;
        int i3 = 0;
        boolean z10 = textProperties$FontWeight == TextProperties$FontWeight.Bold || c1363u.f22454f >= 550;
        boolean z11 = c1363u.c == TextProperties$FontStyle.italic;
        if (z10 && z11) {
            i3 = 3;
        } else if (z10) {
            i3 = 1;
        } else if (z11) {
            i3 = 2;
        }
        int i10 = c1363u.f22454f;
        String str2 = c1363u.f22451b;
        AssetManager assetManager = this.f22330v;
        Typeface typeface = null;
        if (str2 != null && str2.length() > 0) {
            String strC = androidx.compose.foundation.text.o.C("fonts/", str2, ".otf");
            String strC2 = androidx.compose.foundation.text.o.C("fonts/", str2, ".ttf");
            if (Build.VERSION.SDK_INT >= 26) {
                Typeface.Builder builder = new Typeface.Builder(assetManager, strC);
                builder.setFontVariationSettings("'wght' " + i10 + str);
                builder.setWeight(i10);
                builder.setItalic(z11);
                typeface = builder.build();
                if (typeface == null) {
                    Typeface.Builder builder2 = new Typeface.Builder(assetManager, strC2);
                    builder2.setFontVariationSettings("'wght' " + i10 + str);
                    builder2.setWeight(i10);
                    builder2.setItalic(z11);
                    typefaceCreateFromAsset = builder2.build();
                    typeface = typefaceCreateFromAsset;
                }
            } else {
                try {
                    try {
                        typeface = Typeface.create(Typeface.createFromAsset(assetManager, strC), i3);
                    } catch (Exception unused) {
                    }
                } catch (Exception unused2) {
                    typefaceCreateFromAsset = Typeface.createFromAsset(assetManager, strC2);
                    try {
                        typeface = Typeface.create(typefaceCreateFromAsset, i3);
                    } catch (Exception unused3) {
                        typeface = typefaceCreateFromAsset;
                    }
                }
            }
        }
        if (typeface == null) {
            try {
                typeface = ReactFontManager.getInstance().getTypeface(str2, i3, assetManager);
            } catch (Exception unused4) {
            }
        }
        if (Build.VERSION.SDK_INT >= 28) {
            typeface = Typeface.create(typeface, i10, z11);
        }
        paint.setLinearText(true);
        paint.setSubpixelText(true);
        paint.setTypeface(typeface);
        paint.setTextSize((float) (c1363u.f22450a * ((double) this.mScale)));
        paint.setLetterSpacing(CropImageView.DEFAULT_ASPECT_RATIO);
    }

    public final void n(Canvas canvas, Paint paint) {
        Layout.Alignment alignment;
        C1365w c1365wE = e();
        g();
        C1363u c1363u = c1365wE.f22495r;
        TextPaint textPaint = new TextPaint(paint);
        m(textPaint, c1363u);
        l(textPaint, c1363u);
        double d10 = c1365wE.f22494q;
        int i3 = B0.f22312a[c1363u.j.ordinal()];
        if (i3 != 2) {
            alignment = i3 != 3 ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_OPPOSITE;
        } else {
            alignment = Layout.Alignment.ALIGN_CENTER;
        }
        SpannableString spannableString = new SpannableString(this.f22326r);
        StaticLayout staticLayoutBuild = StaticLayout.Builder.obtain(spannableString, 0, spannableString.length(), textPaint, (int) F.d(this.f22341f, canvas.getWidth(), this.mScale, d10)).setAlignment(alignment).setLineSpacing(CropImageView.DEFAULT_ASPECT_RATIO, 1.0f).setIncludePad(true).setBreakStrategy(1).setHyphenationFrequency(1).build();
        int lineAscent = staticLayoutBuild.getLineAscent(0);
        float fC = (float) c1365wE.c(0.0d);
        float fD = (float) (c1365wE.d() + ((double) lineAscent));
        f();
        canvas.save();
        canvas.translate(fC, fD);
        staticLayoutBuild.draw(canvas);
        canvas.restore();
    }
}
