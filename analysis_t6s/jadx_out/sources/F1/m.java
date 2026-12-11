package F1;

import android.content.res.AssetManager;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.Typeface;
import androidx.compose.foundation.text.o;
import com.airbnb.lottie.AbstractC1025a;
import com.airbnb.lottie.H;
import com.airbnb.lottie.model.content.TextRangeUnits;
import com.airbnb.lottie.w;
import com.airbnb.lottie.z;
import com.facebook.react.views.progressbar.ReactProgressBarViewManager;
import com.facebook.react.views.text.ReactFontManager;
import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import com.google.protobuf.DescriptorProtos;
import com.yalantis.ucrop.view.CropImageView;
import java.text.Bidi;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p298z1.n;
import p298z1.q;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class m extends b {

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final StringBuilder f1651D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final StringBuilder f1652E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final StringBuilder f1653F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public final StringBuilder f1654G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final RectF f1655H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public final Matrix f1656I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public final j f1657J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public final j f1658K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final HashMap f1659L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final androidx.collection.k f1660M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public final ArrayList f1661N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public final ArrayList f1662O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public final p298z1.e f1663P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public final w f1664Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public final com.airbnb.lottie.j f1665R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public final TextRangeUnits f1666S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final p298z1.e f1667T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public q f1668U;
    public final p298z1.e V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public q f1669W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final p298z1.g f1670X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public q f1671Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final p298z1.g f1672Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public q f1673a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final p298z1.e f1674b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public q f1675c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public q f1676d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final p298z1.e f1677e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final p298z1.e f1678f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final p298z1.e f1679g0;

    public m(w wVar, f fVar) {
        D1.e eVar;
        D1.e eVar2;
        D1.a aVar;
        D1.e eVar3;
        D1.a aVar2;
        D1.e eVar4;
        D1.a aVar3;
        I2.b bVar;
        D1.a aVar4;
        I2.b bVar2;
        D1.b bVar3;
        I2.b bVar4;
        D1.b bVar5;
        I2.b bVar6;
        D1.a aVar5;
        I2.b bVar7;
        D1.a aVar6;
        super(wVar, fVar);
        this.f1651D = new StringBuilder(2);
        this.f1652E = new StringBuilder(0);
        this.f1653F = new StringBuilder(0);
        this.f1654G = new StringBuilder(0);
        this.f1655H = new RectF();
        this.f1656I = new Matrix();
        j jVar = new j(1, 0);
        jVar.setStyle(Paint.Style.FILL);
        this.f1657J = jVar;
        j jVar2 = new j(1, 1);
        jVar2.setStyle(Paint.Style.STROKE);
        this.f1658K = jVar2;
        this.f1659L = new HashMap();
        this.f1660M = new androidx.collection.k((Object) null);
        this.f1661N = new ArrayList();
        this.f1662O = new ArrayList();
        this.f1666S = TextRangeUnits.INDEX;
        this.f1664Q = wVar;
        this.f1665R = fVar.f1618b;
        p298z1.e eVar5 = new p298z1.e((List) fVar.f1630q.f158b, 2);
        this.f1663P = eVar5;
        eVar5.a(this);
        g(eVar5);
        A3.a aVar7 = fVar.f1631r;
        if (aVar7 != null && (bVar7 = (I2.b) aVar7.f49b) != null && (aVar6 = (D1.a) bVar7.f2613a) != null) {
            p298z1.d dVarL0 = aVar6.L0();
            this.f1667T = (p298z1.e) dVarL0;
            dVarL0.a(this);
            g(dVarL0);
        }
        if (aVar7 != null && (bVar6 = (I2.b) aVar7.f49b) != null && (aVar5 = (D1.a) bVar6.f2614b) != null) {
            p298z1.d dVarL1 = aVar5.L0();
            this.V = (p298z1.e) dVarL1;
            dVarL1.a(this);
            g(dVarL1);
        }
        if (aVar7 != null && (bVar4 = (I2.b) aVar7.f49b) != null && (bVar5 = (D1.b) bVar4.c) != null) {
            p298z1.g gVarL0 = bVar5.L0();
            this.f1670X = gVarL0;
            gVarL0.a(this);
            g(gVarL0);
        }
        if (aVar7 != null && (bVar2 = (I2.b) aVar7.f49b) != null && (bVar3 = (D1.b) bVar2.f2615d) != null) {
            p298z1.g gVarL1 = bVar3.L0();
            this.f1672Z = gVarL1;
            gVarL1.a(this);
            g(gVarL1);
        }
        if (aVar7 != null && (bVar = (I2.b) aVar7.f49b) != null && (aVar4 = (D1.a) bVar.f2616e) != null) {
            p298z1.d dVarL2 = aVar4.L0();
            this.f1674b0 = (p298z1.e) dVarL2;
            dVarL2.a(this);
            g(dVarL2);
        }
        if (aVar7 != null && (eVar4 = (D1.e) aVar7.c) != null && (aVar3 = (D1.a) eVar4.f801b) != null) {
            p298z1.d dVarL3 = aVar3.L0();
            this.f1677e0 = (p298z1.e) dVarL3;
            dVarL3.a(this);
            g(dVarL3);
        }
        if (aVar7 != null && (eVar3 = (D1.e) aVar7.c) != null && (aVar2 = (D1.a) eVar3.c) != null) {
            p298z1.d dVarL4 = aVar2.L0();
            this.f1678f0 = (p298z1.e) dVarL4;
            dVarL4.a(this);
            g(dVarL4);
        }
        if (aVar7 != null && (eVar2 = (D1.e) aVar7.c) != null && (aVar = (D1.a) eVar2.f802d) != null) {
            p298z1.d dVarL5 = aVar.L0();
            this.f1679g0 = (p298z1.e) dVarL5;
            dVarL5.a(this);
            g(dVarL5);
        }
        if (aVar7 == null || (eVar = (D1.e) aVar7.c) == null) {
            return;
        }
        this.f1666S = (TextRangeUnits) eVar.f803e;
    }

    public static void t(String str, Paint paint, Canvas canvas) {
        if (paint.getColor() == 0) {
            return;
        }
        if (paint.getStyle() == Paint.Style.STROKE && paint.getStrokeWidth() == CropImageView.DEFAULT_ASPECT_RATIO) {
            return;
        }
        canvas.drawText(str, 0, str.length(), CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, paint);
    }

    public static void u(Path path, Paint paint, Canvas canvas) {
        if (paint.getColor() == 0) {
            return;
        }
        if (paint.getStyle() == Paint.Style.STROKE && paint.getStrokeWidth() == CropImageView.DEFAULT_ASPECT_RATIO) {
            return;
        }
        canvas.drawPath(path, paint);
    }

    @Override // F1.b, C1.f
    public final void d(A3.a aVar, Object obj) {
        super.d(aVar, obj);
        PointF pointF = z.f14732a;
        if (obj == 1) {
            q qVar = this.f1668U;
            if (qVar != null) {
                n(qVar);
            }
            q qVar2 = new q(aVar, null);
            this.f1668U = qVar2;
            qVar2.a(this);
            g(this.f1668U);
            return;
        }
        if (obj == 2) {
            q qVar3 = this.f1669W;
            if (qVar3 != null) {
                n(qVar3);
            }
            q qVar4 = new q(aVar, null);
            this.f1669W = qVar4;
            qVar4.a(this);
            g(this.f1669W);
            return;
        }
        if (obj == z.f14745q) {
            q qVar5 = this.f1671Y;
            if (qVar5 != null) {
                n(qVar5);
            }
            q qVar6 = new q(aVar, null);
            this.f1671Y = qVar6;
            qVar6.a(this);
            g(this.f1671Y);
            return;
        }
        if (obj == z.f14746r) {
            q qVar7 = this.f1673a0;
            if (qVar7 != null) {
                n(qVar7);
            }
            q qVar8 = new q(aVar, null);
            this.f1673a0 = qVar8;
            qVar8.a(this);
            g(this.f1673a0);
            return;
        }
        if (obj == z.f14721D) {
            q qVar9 = this.f1675c0;
            if (qVar9 != null) {
                n(qVar9);
            }
            q qVar10 = new q(aVar, null);
            this.f1675c0 = qVar10;
            qVar10.a(this);
            g(this.f1675c0);
            return;
        }
        if (obj != z.f14728K) {
            if (obj == z.f14730M) {
                p298z1.e eVar = this.f1663P;
                eVar.getClass();
                eVar.k(new n(new J1.b(), aVar, new C1.b()));
                return;
            }
            return;
        }
        q qVar11 = this.f1676d0;
        if (qVar11 != null) {
            n(qVar11);
        }
        q qVar12 = new q(aVar, null);
        this.f1676d0 = qVar12;
        qVar12.a(this);
        g(this.f1676d0);
    }

    @Override // F1.b, p287y1.e
    public final void f(RectF rectF, Matrix matrix, boolean z10) {
        super.f(rectF, matrix, z10);
        com.airbnb.lottie.j jVar = this.f1665R;
        rectF.set(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, jVar.k.width(), jVar.k.height());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:100:0x0350  */
    /* JADX WARN: Code duplicated, block: B:101:0x0353  */
    /* JADX WARN: Code duplicated, block: B:103:0x035b  */
    /* JADX WARN: Code duplicated, block: B:104:0x035e  */
    /* JADX WARN: Code duplicated, block: B:107:0x0365  */
    /* JADX WARN: Code duplicated, block: B:108:0x0368  */
    /* JADX WARN: Code duplicated, block: B:111:0x0371  */
    /* JADX WARN: Code duplicated, block: B:114:0x037a  */
    /* JADX WARN: Code duplicated, block: B:115:0x037d  */
    /* JADX WARN: Code duplicated, block: B:117:0x0385  */
    /* JADX WARN: Code duplicated, block: B:118:0x0387  */
    /* JADX WARN: Code duplicated, block: B:121:0x03a9  */
    /* JADX WARN: Code duplicated, block: B:122:0x03c8  */
    /* JADX WARN: Code duplicated, block: B:125:0x03d4  */
    /* JADX WARN: Code duplicated, block: B:126:0x03d6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:127:0x03d8  */
    /* JADX WARN: Code duplicated, block: B:133:0x0409 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:134:0x040b  */
    /* JADX WARN: Code duplicated, block: B:135:0x040e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:136:0x0410  */
    /* JADX WARN: Code duplicated, block: B:137:0x0413  */
    /* JADX WARN: Code duplicated, block: B:141:0x041b  */
    /* JADX WARN: Code duplicated, block: B:143:0x0424  */
    /* JADX WARN: Code duplicated, block: B:171:0x04e0  */
    /* JADX WARN: Code duplicated, block: B:173:0x04eb  */
    /* JADX WARN: Code duplicated, block: B:174:0x04ed  */
    /* JADX WARN: Code duplicated, block: B:178:0x0505  */
    /* JADX WARN: Code duplicated, block: B:180:0x051e  */
    /* JADX WARN: Code duplicated, block: B:182:0x0535  */
    /* JADX WARN: Code duplicated, block: B:184:0x054a A[LOOP:7: B:183:0x0548->B:184:0x054a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:187:0x056c  */
    /* JADX WARN: Code duplicated, block: B:189:0x058a  */
    /* JADX WARN: Code duplicated, block: B:190:0x0590  */
    /* JADX WARN: Code duplicated, block: B:193:0x059e A[LOOP:9: B:191:0x0598->B:193:0x059e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:197:0x05c1  */
    /* JADX WARN: Code duplicated, block: B:201:0x05d3 A[LOOP:10: B:199:0x05cd->B:201:0x05d3, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:205:0x05e7  */
    /* JADX WARN: Code duplicated, block: B:208:0x05fe  */
    /* JADX WARN: Code duplicated, block: B:211:0x060b  */
    /* JADX WARN: Code duplicated, block: B:214:0x0621 A[LOOP:13: B:209:0x0605->B:214:0x0621, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:217:0x0639  */
    /* JADX WARN: Code duplicated, block: B:218:0x0640  */
    /* JADX WARN: Code duplicated, block: B:221:0x065a  */
    /* JADX WARN: Code duplicated, block: B:247:0x0627 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:249:0x0618 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:24:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:26:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:27:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:31:0x0103  */
    /* JADX WARN: Code duplicated, block: B:33:0x011a  */
    /* JADX WARN: Code duplicated, block: B:36:0x0126  */
    /* JADX WARN: Code duplicated, block: B:38:0x013a  */
    /* JADX WARN: Code duplicated, block: B:39:0x014a  */
    /* JADX WARN: Code duplicated, block: B:41:0x0155  */
    /* JADX WARN: Code duplicated, block: B:42:0x0166  */
    /* JADX WARN: Code duplicated, block: B:44:0x017d A[LOOP:4: B:43:0x017b->B:44:0x017d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:49:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:51:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:52:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:57:0x0230  */
    /* JADX WARN: Code duplicated, block: B:80:0x02ce  */
    /* JADX WARN: Code duplicated, block: B:82:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:84:0x02e8  */
    /* JADX WARN: Code duplicated, block: B:85:0x02f9  */
    /* JADX WARN: Code duplicated, block: B:87:0x030b  */
    /* JADX WARN: Code duplicated, block: B:88:0x0318  */
    /* JADX WARN: Code duplicated, block: B:90:0x0320  */
    /* JADX WARN: Code duplicated, block: B:93:0x033b  */
    /* JADX WARN: Code duplicated, block: B:96:0x0344  */
    /* JADX WARN: Code duplicated, block: B:97:0x0347  */
    /* JADX WARN: Instruction removed from duplicated block: B:127:0x03d8, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // F1.b
    public final void j(Canvas canvas, Matrix matrix, int i3, I1.b bVar) {
        int i10;
        He.d dVarI;
        j jVar;
        String str;
        j jVar2;
        String str2;
        int i11;
        Typeface typeface;
        C1.i iVar;
        HashMap map;
        Typeface typeface2;
        HashMap map2;
        Typeface typeface3;
        AbstractC1025a abstractC1025a;
        Typeface typefaceCreateFromAsset;
        Typeface typeface4;
        int i12;
        ReactFontManager.Companion companion;
        boolean zContains;
        boolean zContains2;
        int i13;
        Typeface typeface5;
        float fFloatValue;
        float fC;
        List listAsList;
        int size;
        int i14;
        int length;
        int i15;
        PointF pointF;
        float f10;
        j jVar3;
        int i16;
        List listY;
        int i17;
        l lVar;
        int i18;
        String string;
        ArrayList arrayList;
        int length2;
        int i19;
        StringBuilder sb2;
        int i20;
        String string2;
        String str3;
        int i21;
        ArrayList arrayList2;
        Bidi bidi;
        int runCount;
        byte[] bArr;
        Integer[] numArr;
        int i22;
        StringBuilder sb3;
        int i23;
        int runLevel;
        String strSubstring;
        StringBuilder sb4;
        int length3;
        Canvas canvas2;
        float fFloatValue2;
        float f11;
        int i24;
        int i25;
        PointF pointF2;
        float f12;
        float f13;
        List listY2;
        int i26;
        l lVar2;
        int i27;
        String str4;
        int i28;
        C1.d dVar;
        HashMap map3;
        ArrayList arrayList3;
        int size2;
        ArrayList arrayList4;
        int i29;
        List list;
        int i30;
        j jVar4;
        j jVar5;
        Path path;
        j jVar6;
        j jVar7;
        C1.b bVar2 = (C1.b) this.f1663P.f();
        com.airbnb.lottie.j jVar8 = this.f1665R;
        C1.c cVar = (C1.c) jVar8.f14608f.get(bVar2.f530b);
        if (cVar == null) {
            return;
        }
        String fontName = cVar.f540b;
        String fontStyle = cVar.c;
        String fontFamily = cVar.f539a;
        canvas.save();
        canvas.concat(matrix);
        s(bVar2, i3, 0);
        w wVar = this.f1664Q;
        Map map4 = wVar.k;
        String str5 = ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE;
        String str6 = "\u0003";
        int i31 = 0;
        p298z1.g gVar = this.f1672Z;
        j jVar9 = this.f1657J;
        j jVar10 = this.f1658K;
        if (map4 == null) {
            i10 = 2;
            if (wVar.f14702n == null && wVar.f14692a.f14610h.c > 0) {
                q qVar = this.f1675c0;
                float fFloatValue3 = qVar != null ? ((Float) qVar.f()).floatValue() : bVar2.c;
                float[] fArr = (float[]) I1.l.f2610e.get();
                fArr[0] = 0.0f;
                fArr[1] = 0.0f;
                float f14 = I1.l.f2611f;
                fArr[2] = f14;
                fArr[3] = f14;
                matrix.mapPoints(fArr);
                w wVar2 = wVar;
                float f15 = fFloatValue3 / 100.0f;
                Math.hypot(fArr[2] - fArr[0], fArr[3] - fArr[1]);
                List listAsList2 = Arrays.asList(bVar2.f529a.replaceAll("\r\n", "\r").replaceAll("\u0003", "\r").replaceAll(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE, "\r").split("\r"));
                int size3 = listAsList2.size();
                float f16 = bVar2.f532e / 10.0f;
                q qVar2 = this.f1673a0;
                if (qVar2 != null) {
                    fFloatValue2 = ((Float) qVar2.f()).floatValue();
                } else {
                    if (gVar != null) {
                        fFloatValue2 = ((Float) gVar.f()).floatValue();
                    }
                    f11 = f16;
                    i24 = 0;
                    i25 = -1;
                    while (i24 < size3) {
                        String str7 = (String) listAsList2.get(i24);
                        pointF2 = bVar2.f538m;
                        if (pointF2 == null) {
                            f12 = CropImageView.DEFAULT_ASPECT_RATIO;
                        } else {
                            f12 = pointF2.x;
                        }
                        f13 = f15;
                        listY2 = y(str7, f12, cVar, f13, f11, true);
                        i26 = i31;
                        while (i26 < listY2.size()) {
                            lVar2 = (l) listY2.get(i26);
                            List list2 = listY2;
                            i27 = i25 + 1;
                            canvas.save();
                            int i32 = i26;
                            if (x(canvas, bVar2, i27, lVar2.f1650b)) {
                                str4 = lVar2.f1649a;
                                i28 = i31;
                                while (i28 < str4.length()) {
                                    String str8 = str4;
                                    dVar = (C1.d) jVar8.f14610h.d(C1.d.a(str4.charAt(i28), fontFamily, fontStyle));
                                    if (dVar == null) {
                                        f11 = f11;
                                        i28 = i28;
                                        listAsList2 = listAsList2;
                                        size3 = size3;
                                        jVar4 = jVar9;
                                        jVar5 = jVar10;
                                        wVar2 = wVar2;
                                    } else {
                                        s(bVar2, i3, i28);
                                        map3 = this.f1659L;
                                        if (map3.containsKey(dVar)) {
                                            list = (List) map3.get(dVar);
                                        } else {
                                            arrayList3 = dVar.f542a;
                                            size2 = arrayList3.size();
                                            arrayList4 = new ArrayList(size2);
                                            i29 = i31;
                                            while (i29 < size2) {
                                                arrayList4.add(new p287y1.d(wVar2, this, (E1.n) arrayList3.get(i29), jVar8));
                                                size2 = size2;
                                                i29++;
                                                arrayList3 = arrayList3;
                                            }
                                            map3.put(dVar, arrayList4);
                                            list = arrayList4;
                                        }
                                        i30 = i31;
                                        while (i30 < list.size()) {
                                            path = ((p287y1.d) list.get(i30)).getPath();
                                            List list3 = list;
                                            path.computeBounds(this.f1655H, i31);
                                            Matrix matrix2 = this.f1656I;
                                            matrix2.reset();
                                            int i33 = i30;
                                            matrix2.preTranslate(CropImageView.DEFAULT_ASPECT_RATIO, (-bVar2.f534g) * I1.l.c());
                                            matrix2.preScale(f13, f13);
                                            path.transform(matrix2);
                                            if (bVar2.k) {
                                                jVar6 = jVar9;
                                                u(path, jVar6, canvas);
                                                jVar7 = jVar10;
                                                u(path, jVar7, canvas);
                                            } else {
                                                jVar6 = jVar9;
                                                jVar7 = jVar10;
                                                u(path, jVar7, canvas);
                                                u(path, jVar6, canvas);
                                            }
                                            i30 = i33 + 1;
                                            jVar10 = jVar7;
                                            jVar9 = jVar6;
                                            list = list3;
                                            i31 = 0;
                                        }
                                        jVar4 = jVar9;
                                        jVar5 = jVar10;
                                        canvas.translate((I1.l.c() * ((float) dVar.c) * f13) + f11, CropImageView.DEFAULT_ASPECT_RATIO);
                                    }
                                    i28++;
                                    jVar10 = jVar5;
                                    jVar9 = jVar4;
                                    wVar2 = wVar2;
                                    str4 = str8;
                                    f11 = f11;
                                    listAsList2 = listAsList2;
                                    size3 = size3;
                                    i31 = 0;
                                }
                            }
                            float f17 = f11;
                            List list4 = listAsList2;
                            int i34 = size3;
                            j jVar11 = jVar9;
                            j jVar12 = jVar10;
                            w wVar3 = wVar2;
                            canvas.restore();
                            jVar10 = jVar12;
                            jVar9 = jVar11;
                            wVar2 = wVar3;
                            i25 = i27;
                            f11 = f17;
                            listAsList2 = list4;
                            size3 = i34;
                            i31 = 0;
                            i26 = i32 + 1;
                            listY2 = list2;
                        }
                        i24++;
                        f15 = f13;
                        listAsList2 = listAsList2;
                        size3 = size3;
                        i31 = 0;
                    }
                    canvas2 = canvas;
                }
                f16 += fFloatValue2;
                f11 = f16;
                i24 = 0;
                i25 = -1;
                while (i24 < size3) {
                    String str9 = (String) listAsList2.get(i24);
                    pointF2 = bVar2.f538m;
                    if (pointF2 == null) {
                        f12 = CropImageView.DEFAULT_ASPECT_RATIO;
                    } else {
                        f12 = pointF2.x;
                    }
                    f13 = f15;
                    listY2 = y(str9, f12, cVar, f13, f11, true);
                    i26 = i31;
                    while (i26 < listY2.size()) {
                        lVar2 = (l) listY2.get(i26);
                        List list5 = listY2;
                        i27 = i25 + 1;
                        canvas.save();
                        int i35 = i26;
                        if (x(canvas, bVar2, i27, lVar2.f1650b)) {
                            str4 = lVar2.f1649a;
                            i28 = i31;
                            while (i28 < str4.length()) {
                                String str10 = str4;
                                dVar = (C1.d) jVar8.f14610h.d(C1.d.a(str4.charAt(i28), fontFamily, fontStyle));
                                if (dVar == null) {
                                    f11 = f11;
                                    i28 = i28;
                                    listAsList2 = listAsList2;
                                    size3 = size3;
                                    jVar4 = jVar9;
                                    jVar5 = jVar10;
                                    wVar2 = wVar2;
                                } else {
                                    s(bVar2, i3, i28);
                                    map3 = this.f1659L;
                                    if (map3.containsKey(dVar)) {
                                        list = (List) map3.get(dVar);
                                    } else {
                                        arrayList3 = dVar.f542a;
                                        size2 = arrayList3.size();
                                        arrayList4 = new ArrayList(size2);
                                        i29 = i31;
                                        while (i29 < size2) {
                                            arrayList4.add(new p287y1.d(wVar2, this, (E1.n) arrayList3.get(i29), jVar8));
                                            size2 = size2;
                                            i29++;
                                            arrayList3 = arrayList3;
                                        }
                                        map3.put(dVar, arrayList4);
                                        list = arrayList4;
                                    }
                                    i30 = i31;
                                    while (i30 < list.size()) {
                                        path = ((p287y1.d) list.get(i30)).getPath();
                                        List list6 = list;
                                        path.computeBounds(this.f1655H, i31);
                                        Matrix matrix3 = this.f1656I;
                                        matrix3.reset();
                                        int i36 = i30;
                                        matrix3.preTranslate(CropImageView.DEFAULT_ASPECT_RATIO, (-bVar2.f534g) * I1.l.c());
                                        matrix3.preScale(f13, f13);
                                        path.transform(matrix3);
                                        if (bVar2.k) {
                                            jVar6 = jVar9;
                                            u(path, jVar6, canvas);
                                            jVar7 = jVar10;
                                            u(path, jVar7, canvas);
                                        } else {
                                            jVar6 = jVar9;
                                            jVar7 = jVar10;
                                            u(path, jVar7, canvas);
                                            u(path, jVar6, canvas);
                                        }
                                        i30 = i36 + 1;
                                        jVar10 = jVar7;
                                        jVar9 = jVar6;
                                        list = list6;
                                        i31 = 0;
                                    }
                                    jVar4 = jVar9;
                                    jVar5 = jVar10;
                                    canvas.translate((I1.l.c() * ((float) dVar.c) * f13) + f11, CropImageView.DEFAULT_ASPECT_RATIO);
                                }
                                i28++;
                                jVar10 = jVar5;
                                jVar9 = jVar4;
                                wVar2 = wVar2;
                                str4 = str10;
                                f11 = f11;
                                listAsList2 = listAsList2;
                                size3 = size3;
                                i31 = 0;
                            }
                        }
                        float f18 = f11;
                        List list7 = listAsList2;
                        int i37 = size3;
                        j jVar13 = jVar9;
                        j jVar14 = jVar10;
                        w wVar4 = wVar2;
                        canvas.restore();
                        jVar10 = jVar14;
                        jVar9 = jVar13;
                        wVar2 = wVar4;
                        i25 = i27;
                        f11 = f18;
                        listAsList2 = list7;
                        size3 = i37;
                        i31 = 0;
                        i26 = i35 + 1;
                        listY2 = list5;
                    }
                    i24++;
                    f15 = f13;
                    listAsList2 = listAsList2;
                    size3 = size3;
                    i31 = 0;
                }
                canvas2 = canvas;
            }
            canvas2.restore();
        }
        i10 = 2;
        q qVar3 = this.f1676d0;
        if (qVar3 == null || (typeface = (Typeface) qVar3.f()) == null) {
            Map map5 = wVar.k;
            if (map5 == null) {
                dVarI = wVar.i();
                if (dVarI != null) {
                    iVar = (C1.i) dVarI.f2552a;
                    iVar.f553b = fontFamily;
                    iVar.c = fontStyle;
                    map = (HashMap) dVarI.f2553b;
                    typeface2 = (Typeface) map.get(iVar);
                    if (typeface2 != null) {
                        jVar = jVar10;
                        str = "\r";
                        jVar2 = jVar9;
                        str2 = "\r\n";
                        typeface = typeface2;
                        i11 = -1;
                    } else {
                        map2 = (HashMap) dVarI.c;
                        typeface3 = (Typeface) map2.get(fontFamily);
                        if (typeface3 != null) {
                            jVar = jVar10;
                            jVar2 = jVar9;
                            str2 = "\r\n";
                            typefaceCreateFromAsset = typeface3;
                            i11 = -1;
                            str = "\r";
                        } else {
                            str = "\r";
                            abstractC1025a = (AbstractC1025a) dVarI.f2555e;
                            if (abstractC1025a != null) {
                                w1.g gVar2 = (w1.g) abstractC1025a;
                                str2 = "\r\n";
                                kotlin.jvm.internal.h.g(fontFamily, "fontFamily");
                                kotlin.jvm.internal.h.g(fontStyle, "fontStyle");
                                kotlin.jvm.internal.h.g(fontName, "fontName");
                                switch (fontStyle) {
                                    case "Medium":
                                        i12 = 500;
                                        break;
                                    case "Normal":
                                    case "Regular":
                                        i12 = 400;
                                        break;
                                    case "Bold":
                                        i12 = com.facebook.react.common.assets.ReactFontManager.TypefaceStyle.BOLD;
                                        break;
                                    case "Thin":
                                        i12 = 100;
                                        break;
                                    case "Black":
                                        i12 = DescriptorProtos.Edition.EDITION_LEGACY_VALUE;
                                        break;
                                    case "Light":
                                        i12 = 200;
                                        break;
                                    default:
                                        i12 = -1;
                                        break;
                                }
                                companion = ReactFontManager.INSTANCE;
                                jVar = jVar10;
                                ReactFontManager companion2 = companion.getInstance();
                                AssetManager assets = gVar2.f38055a.getContext().getAssets();
                                jVar2 = jVar9;
                                kotlin.jvm.internal.h.f(assets, "getAssets(...)");
                                i11 = -1;
                                typefaceCreateFromAsset = companion2.getTypeface(fontName, -1, i12, assets);
                                if (typefaceCreateFromAsset == null) {
                                    w1.g gVar3 = (w1.g) ((AbstractC1025a) dVarI.f2555e);
                                    gVar3.getClass();
                                    ReactFontManager companion3 = companion.getInstance();
                                    AssetManager assets2 = gVar3.f38055a.getContext().getAssets();
                                    kotlin.jvm.internal.h.f(assets2, "getAssets(...)");
                                    typefaceCreateFromAsset = companion3.getTypeface(fontFamily, -1, -1, assets2);
                                }
                            } else {
                                jVar = jVar10;
                                jVar2 = jVar9;
                                str2 = "\r\n";
                                i11 = -1;
                                typefaceCreateFromAsset = null;
                            }
                            typeface4 = cVar.f541d;
                            if (typeface4 != null) {
                                typefaceCreateFromAsset = typeface4;
                            } else {
                                if (typefaceCreateFromAsset == null) {
                                    typefaceCreateFromAsset = Typeface.createFromAsset((AssetManager) dVarI.f2554d, "fonts/" + fontFamily + ((String) dVarI.f2556f));
                                }
                                map2.put(fontFamily, typefaceCreateFromAsset);
                            }
                        }
                        zContains = fontStyle.contains("Italic");
                        zContains2 = fontStyle.contains("Bold");
                        if (!zContains && zContains2) {
                            i13 = 3;
                        } else if (zContains) {
                            i13 = i10;
                        } else if (zContains2) {
                            i13 = 1;
                        } else {
                            i13 = 0;
                        }
                        if (typefaceCreateFromAsset.getStyle() != i13) {
                            typefaceCreateFromAsset = Typeface.create(typefaceCreateFromAsset, i13);
                        }
                        map.put(iVar, typefaceCreateFromAsset);
                        typeface = typefaceCreateFromAsset;
                    }
                } else {
                    jVar = jVar10;
                    str = "\r";
                    jVar2 = jVar9;
                    str2 = "\r\n";
                    i11 = -1;
                    typeface = null;
                }
            } else {
                if (map5.containsKey(fontFamily)) {
                    typeface5 = (Typeface) map5.get(fontFamily);
                } else if (map5.containsKey(fontName)) {
                    typeface5 = (Typeface) map5.get(fontName);
                } else {
                    String strO = o.o(fontFamily, "-", fontStyle);
                    if (map5.containsKey(strO)) {
                        typeface5 = (Typeface) map5.get(strO);
                    } else {
                        dVarI = wVar.i();
                        if (dVarI != null) {
                            iVar = (C1.i) dVarI.f2552a;
                            iVar.f553b = fontFamily;
                            iVar.c = fontStyle;
                            map = (HashMap) dVarI.f2553b;
                            typeface2 = (Typeface) map.get(iVar);
                            if (typeface2 != null) {
                                jVar = jVar10;
                                str = "\r";
                                jVar2 = jVar9;
                                str2 = "\r\n";
                                typeface = typeface2;
                                i11 = -1;
                            } else {
                                map2 = (HashMap) dVarI.c;
                                typeface3 = (Typeface) map2.get(fontFamily);
                                if (typeface3 != null) {
                                    jVar = jVar10;
                                    jVar2 = jVar9;
                                    str2 = "\r\n";
                                    typefaceCreateFromAsset = typeface3;
                                    i11 = -1;
                                    str = "\r";
                                } else {
                                    str = "\r";
                                    abstractC1025a = (AbstractC1025a) dVarI.f2555e;
                                    if (abstractC1025a != null) {
                                        w1.g gVar4 = (w1.g) abstractC1025a;
                                        str2 = "\r\n";
                                        kotlin.jvm.internal.h.g(fontFamily, "fontFamily");
                                        kotlin.jvm.internal.h.g(fontStyle, "fontStyle");
                                        kotlin.jvm.internal.h.g(fontName, "fontName");
                                        switch (fontStyle) {
                                            case -1994163307:
                                                if (!fontStyle.equals("Medium")) {
                                                    i12 = -1;
                                                } else {
                                                    i12 = 500;
                                                }
                                                break;
                                            case -1955878649:
                                                if (!fontStyle.equals(ReactProgressBarViewManager.DEFAULT_STYLE)) {
                                                    i12 = -1;
                                                } else {
                                                    i12 = 400;
                                                }
                                                break;
                                            case -1543850116:
                                                if (!fontStyle.equals("Regular")) {
                                                    i12 = -1;
                                                } else {
                                                    i12 = 400;
                                                }
                                                break;
                                            case 2076325:
                                                if (!fontStyle.equals("Bold")) {
                                                    i12 = -1;
                                                } else {
                                                    i12 = com.facebook.react.common.assets.ReactFontManager.TypefaceStyle.BOLD;
                                                }
                                                break;
                                            case 2605753:
                                                if (!fontStyle.equals("Thin")) {
                                                    i12 = 100;
                                                } else {
                                                    i12 = -1;
                                                }
                                                break;
                                            case 64266207:
                                                if (!fontStyle.equals("Black")) {
                                                    i12 = -1;
                                                } else {
                                                    i12 = DescriptorProtos.Edition.EDITION_LEGACY_VALUE;
                                                }
                                                break;
                                            case 73417974:
                                                if (!fontStyle.equals("Light")) {
                                                    i12 = -1;
                                                } else {
                                                    i12 = 200;
                                                }
                                                break;
                                            default:
                                                i12 = -1;
                                                break;
                                        }
                                        companion = ReactFontManager.INSTANCE;
                                        jVar = jVar10;
                                        ReactFontManager companion4 = companion.getInstance();
                                        AssetManager assets3 = gVar4.f38055a.getContext().getAssets();
                                        jVar2 = jVar9;
                                        kotlin.jvm.internal.h.f(assets3, "getAssets(...)");
                                        i11 = -1;
                                        typefaceCreateFromAsset = companion4.getTypeface(fontName, -1, i12, assets3);
                                        if (typefaceCreateFromAsset == null) {
                                            w1.g gVar5 = (w1.g) ((AbstractC1025a) dVarI.f2555e);
                                            gVar5.getClass();
                                            ReactFontManager companion5 = companion.getInstance();
                                            AssetManager assets4 = gVar5.f38055a.getContext().getAssets();
                                            kotlin.jvm.internal.h.f(assets4, "getAssets(...)");
                                            typefaceCreateFromAsset = companion5.getTypeface(fontFamily, -1, -1, assets4);
                                        }
                                    } else {
                                        jVar = jVar10;
                                        jVar2 = jVar9;
                                        str2 = "\r\n";
                                        i11 = -1;
                                        typefaceCreateFromAsset = null;
                                    }
                                    typeface4 = cVar.f541d;
                                    if (typeface4 != null) {
                                        typefaceCreateFromAsset = typeface4;
                                    } else {
                                        if (typefaceCreateFromAsset == null) {
                                            typefaceCreateFromAsset = Typeface.createFromAsset((AssetManager) dVarI.f2554d, "fonts/" + fontFamily + ((String) dVarI.f2556f));
                                        }
                                        map2.put(fontFamily, typefaceCreateFromAsset);
                                    }
                                }
                                zContains = fontStyle.contains("Italic");
                                zContains2 = fontStyle.contains("Bold");
                                if (!zContains) {
                                    if (zContains) {
                                        i13 = i10;
                                    } else if (zContains2) {
                                        i13 = 1;
                                    } else {
                                        i13 = 0;
                                    }
                                } else if (zContains) {
                                    i13 = i10;
                                } else if (zContains2) {
                                    i13 = 1;
                                } else {
                                    i13 = 0;
                                }
                                if (typefaceCreateFromAsset.getStyle() != i13) {
                                    typefaceCreateFromAsset = Typeface.create(typefaceCreateFromAsset, i13);
                                }
                                map.put(iVar, typefaceCreateFromAsset);
                                typeface = typefaceCreateFromAsset;
                            }
                        } else {
                            jVar = jVar10;
                            str = "\r";
                            jVar2 = jVar9;
                            str2 = "\r\n";
                            i11 = -1;
                            typeface = null;
                        }
                    }
                }
                typeface = typeface5;
                jVar = jVar10;
                str = "\r";
                jVar2 = jVar9;
                str2 = "\r\n";
                i11 = -1;
            }
            if (typeface == null) {
                typeface = cVar.f541d;
            }
        } else {
            jVar = jVar10;
            str5 = ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE;
            str6 = "\u0003";
            str = "\r";
            jVar2 = jVar9;
            str2 = "\r\n";
            i11 = -1;
        }
        if (typeface != null) {
            String str11 = bVar2.f529a;
            H h10 = wVar.f14702n;
            m mVar = this;
            if (h10 != null) {
                String str12 = mVar.f1587p.c;
                HashMap map6 = h10.f14574a;
                boolean z10 = h10.c;
                if (z10 && map6.containsKey(str11)) {
                    str11 = (String) map6.get(str11);
                } else if (z10) {
                    map6.put(str11, str11);
                }
            }
            j jVar15 = jVar2;
            jVar15.setTypeface(typeface);
            q qVar4 = mVar.f1675c0;
            float fFloatValue4 = qVar4 != null ? ((Float) qVar4.f()).floatValue() : bVar2.c;
            jVar15.setTextSize(I1.l.c() * fFloatValue4);
            j jVar16 = jVar;
            jVar16.setTypeface(jVar15.getTypeface());
            jVar16.setTextSize(jVar15.getTextSize());
            float f19 = bVar2.f532e / 10.0f;
            q qVar5 = mVar.f1673a0;
            if (qVar5 != null) {
                fFloatValue = ((Float) qVar5.f()).floatValue();
            } else {
                if (gVar != null) {
                    fFloatValue = ((Float) gVar.f()).floatValue();
                }
                fC = ((I1.l.c() * f19) * fFloatValue4) / 100.0f;
                String str13 = str;
                listAsList = Arrays.asList(str11.replaceAll(str2, str13).replaceAll(str6, str13).replaceAll(str5, str13).split(str13));
                size = listAsList.size();
                i14 = i11;
                length = 0;
                i15 = 0;
                while (i15 < size) {
                    String str14 = (String) listAsList.get(i15);
                    pointF = bVar2.f538m;
                    if (pointF == null) {
                        f10 = CropImageView.DEFAULT_ASPECT_RATIO;
                    } else {
                        f10 = pointF.x;
                    }
                    jVar3 = jVar16;
                    i16 = i10;
                    i17 = 0;
                    for (listY = y(str14, f10, cVar, CropImageView.DEFAULT_ASPECT_RATIO, fC, false); i17 < listY.size(); listY = listY) {
                        lVar = (l) listY.get(i17);
                        i14++;
                        canvas.save();
                        if (x(canvas, bVar2, i14, jVar15.measureText(lVar.f1649a))) {
                            string = lVar.f1649a;
                            if (Bidi.requiresBidi(string.toCharArray(), 0, string.length())) {
                                bidi = new Bidi(string, -2);
                                runCount = bidi.getRunCount();
                                bArr = new byte[runCount];
                                numArr = new Integer[runCount];
                                i22 = 0;
                                while (i22 < runCount) {
                                    bArr[i22] = (byte) bidi.getRunLevel(i22);
                                    numArr[i22] = Integer.valueOf(i22);
                                    i22++;
                                    size = size;
                                }
                                i18 = size;
                                Bidi.reorderVisually(bArr, 0, numArr, 0, runCount);
                                sb3 = this.f1653F;
                                sb3.setLength(0);
                                i23 = 0;
                                while (i23 < runCount) {
                                    int iIntValue = numArr[i23].intValue();
                                    int i38 = runCount;
                                    int runStart = bidi.getRunStart(iIntValue);
                                    Integer[] numArr2 = numArr;
                                    int runLimit = bidi.getRunLimit(iIntValue);
                                    runLevel = bidi.getRunLevel(iIntValue);
                                    strSubstring = string.substring(runStart, runLimit);
                                    if ((runLevel & 1) == 0) {
                                        sb3.append(strSubstring);
                                    } else {
                                        sb4 = this.f1654G;
                                        length3 = 0;
                                        sb4.setLength(0);
                                        while (length3 < strSubstring.length()) {
                                            String strR = r(length3, strSubstring);
                                            sb4.insert(0, strR);
                                            length3 += strR.length();
                                            strSubstring = strSubstring;
                                        }
                                        sb3.append((CharSequence) sb4);
                                    }
                                    i23++;
                                    runCount = i38;
                                    numArr = numArr2;
                                    bidi = bidi;
                                }
                                string = sb3.toString();
                            } else {
                                i18 = size;
                            }
                            arrayList = this.f1661N;
                            arrayList.clear();
                            length2 = 0;
                            while (length2 < string.length()) {
                                String strR2 = r(length2, string);
                                arrayList.add(strR2);
                                length2 += strR2.length();
                            }
                            i19 = 0;
                            while (i19 < arrayList.size()) {
                                sb2 = this.f1652E;
                                sb2.setLength(0);
                                sb2.append((String) arrayList.get(i19));
                                i20 = i19 + 1;
                                while (i20 < arrayList.size()) {
                                    str3 = (String) arrayList.get(i20);
                                    i21 = 0;
                                    while (true) {
                                        if (i21 < str3.length()) {
                                            arrayList2 = arrayList;
                                            if (Character.getDirectionality(str3.codePointAt(i21)) == 2) {
                                                sb2.insert(0, str3);
                                                i20++;
                                                arrayList = arrayList2;
                                            } else {
                                                i21++;
                                                arrayList = arrayList2;
                                            }
                                        } else {
                                            ArrayList arrayList5 = arrayList;
                                            string2 = sb2.toString();
                                            s(bVar2, i3, i19 + length);
                                            if (bVar2.k) {
                                                t(string2, jVar15, canvas);
                                                t(string2, jVar3, canvas);
                                            } else {
                                                t(string2, jVar3, canvas);
                                                t(string2, jVar15, canvas);
                                            }
                                            canvas.translate(jVar15.measureText(string2) + fC, CropImageView.DEFAULT_ASPECT_RATIO);
                                            i19 = i20;
                                            arrayList = arrayList5;
                                        }
                                    }
                                }
                                ArrayList arrayList6 = arrayList;
                                string2 = sb2.toString();
                                s(bVar2, i3, i19 + length);
                                if (bVar2.k) {
                                    t(string2, jVar15, canvas);
                                    t(string2, jVar3, canvas);
                                } else {
                                    t(string2, jVar3, canvas);
                                    t(string2, jVar15, canvas);
                                }
                                canvas.translate(jVar15.measureText(string2) + fC, CropImageView.DEFAULT_ASPECT_RATIO);
                                i19 = i20;
                                arrayList = arrayList6;
                            }
                        } else {
                            fC = fC;
                            listAsList = listAsList;
                            i18 = size;
                        }
                        length += lVar.f1649a.length();
                        canvas.restore();
                        i17++;
                        i16 = 2;
                        cVar = cVar;
                        fC = fC;
                        listAsList = listAsList;
                        size = i18;
                    }
                    i15++;
                    mVar = this;
                    i10 = i16;
                    jVar16 = jVar3;
                    cVar = cVar;
                    size = size;
                }
            }
            f19 += fFloatValue;
            fC = ((I1.l.c() * f19) * fFloatValue4) / 100.0f;
            String str15 = str;
            listAsList = Arrays.asList(str11.replaceAll(str2, str15).replaceAll(str6, str15).replaceAll(str5, str15).split(str15));
            size = listAsList.size();
            i14 = i11;
            length = 0;
            i15 = 0;
            while (i15 < size) {
                String str16 = (String) listAsList.get(i15);
                pointF = bVar2.f538m;
                if (pointF == null) {
                    f10 = CropImageView.DEFAULT_ASPECT_RATIO;
                } else {
                    f10 = pointF.x;
                }
                jVar3 = jVar16;
                i16 = i10;
                i17 = 0;
                while (i17 < listY.size()) {
                    lVar = (l) listY.get(i17);
                    i14++;
                    canvas.save();
                    if (x(canvas, bVar2, i14, jVar15.measureText(lVar.f1649a))) {
                        string = lVar.f1649a;
                        if (Bidi.requiresBidi(string.toCharArray(), 0, string.length())) {
                            bidi = new Bidi(string, -2);
                            runCount = bidi.getRunCount();
                            bArr = new byte[runCount];
                            numArr = new Integer[runCount];
                            i22 = 0;
                            while (i22 < runCount) {
                                bArr[i22] = (byte) bidi.getRunLevel(i22);
                                numArr[i22] = Integer.valueOf(i22);
                                i22++;
                                size = size;
                            }
                            i18 = size;
                            Bidi.reorderVisually(bArr, 0, numArr, 0, runCount);
                            sb3 = this.f1653F;
                            sb3.setLength(0);
                            i23 = 0;
                            while (i23 < runCount) {
                                int iIntValue2 = numArr[i23].intValue();
                                int i39 = runCount;
                                int runStart2 = bidi.getRunStart(iIntValue2);
                                Integer[] numArr3 = numArr;
                                int runLimit2 = bidi.getRunLimit(iIntValue2);
                                runLevel = bidi.getRunLevel(iIntValue2);
                                strSubstring = string.substring(runStart2, runLimit2);
                                if ((runLevel & 1) == 0) {
                                    sb3.append(strSubstring);
                                } else {
                                    sb4 = this.f1654G;
                                    length3 = 0;
                                    sb4.setLength(0);
                                    while (length3 < strSubstring.length()) {
                                        String strR3 = r(length3, strSubstring);
                                        sb4.insert(0, strR3);
                                        length3 += strR3.length();
                                        strSubstring = strSubstring;
                                    }
                                    sb3.append((CharSequence) sb4);
                                }
                                i23++;
                                runCount = i39;
                                numArr = numArr3;
                                bidi = bidi;
                            }
                            string = sb3.toString();
                        } else {
                            i18 = size;
                        }
                        arrayList = this.f1661N;
                        arrayList.clear();
                        length2 = 0;
                        while (length2 < string.length()) {
                            String strR4 = r(length2, string);
                            arrayList.add(strR4);
                            length2 += strR4.length();
                        }
                        i19 = 0;
                        while (i19 < arrayList.size()) {
                            sb2 = this.f1652E;
                            sb2.setLength(0);
                            sb2.append((String) arrayList.get(i19));
                            i20 = i19 + 1;
                            while (i20 < arrayList.size()) {
                                str3 = (String) arrayList.get(i20);
                                i21 = 0;
                                while (true) {
                                    if (i21 < str3.length()) {
                                        arrayList2 = arrayList;
                                        if (Character.getDirectionality(str3.codePointAt(i21)) == 2) {
                                            sb2.insert(0, str3);
                                            i20++;
                                            arrayList = arrayList2;
                                        } else {
                                            i21++;
                                            arrayList = arrayList2;
                                        }
                                    } else {
                                        ArrayList arrayList7 = arrayList;
                                        string2 = sb2.toString();
                                        s(bVar2, i3, i19 + length);
                                        if (bVar2.k) {
                                            t(string2, jVar15, canvas);
                                            t(string2, jVar3, canvas);
                                        } else {
                                            t(string2, jVar3, canvas);
                                            t(string2, jVar15, canvas);
                                        }
                                        canvas.translate(jVar15.measureText(string2) + fC, CropImageView.DEFAULT_ASPECT_RATIO);
                                        i19 = i20;
                                        arrayList = arrayList7;
                                    }
                                }
                            }
                            ArrayList arrayList8 = arrayList;
                            string2 = sb2.toString();
                            s(bVar2, i3, i19 + length);
                            if (bVar2.k) {
                                t(string2, jVar15, canvas);
                                t(string2, jVar3, canvas);
                            } else {
                                t(string2, jVar3, canvas);
                                t(string2, jVar15, canvas);
                            }
                            canvas.translate(jVar15.measureText(string2) + fC, CropImageView.DEFAULT_ASPECT_RATIO);
                            i19 = i20;
                            arrayList = arrayList8;
                        }
                    } else {
                        fC = fC;
                        listAsList = listAsList;
                        i18 = size;
                    }
                    length += lVar.f1649a.length();
                    canvas.restore();
                    i17++;
                    i16 = 2;
                    cVar = cVar;
                    fC = fC;
                    listAsList = listAsList;
                    size = i18;
                }
                i15++;
                mVar = this;
                i10 = i16;
                jVar16 = jVar3;
                cVar = cVar;
                size = size;
            }
        }
        canvas2 = canvas;
        canvas2.restore();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final String r(int i3, String str) {
        int iCodePointAt = str.codePointAt(i3);
        int iCharCount = Character.charCount(iCodePointAt) + i3;
        while (iCharCount < str.length()) {
            int iCodePointAt2 = str.codePointAt(iCharCount);
            if (Character.getType(iCodePointAt2) != 16 && Character.getType(iCodePointAt2) != 27 && Character.getType(iCodePointAt2) != 6 && Character.getType(iCodePointAt2) != 28 && Character.getType(iCodePointAt2) != 8 && Character.getType(iCodePointAt2) != 19) {
                break;
            }
            iCharCount += Character.charCount(iCodePointAt2);
            iCodePointAt = (iCodePointAt * 31) + iCodePointAt2;
        }
        long j = iCodePointAt;
        androidx.collection.k kVar = this.f1660M;
        if (kVar.d(j) >= 0) {
            return (String) kVar.c(j);
        }
        StringBuilder sb2 = this.f1651D;
        sb2.setLength(0);
        while (i3 < iCharCount) {
            int iCodePointAt3 = str.codePointAt(i3);
            sb2.appendCodePoint(iCodePointAt3);
            i3 += Character.charCount(iCodePointAt3);
        }
        String string = sb2.toString();
        kVar.g(j, string);
        return string;
    }

    public final void s(C1.b bVar, int i3, int i10) {
        q qVar = this.f1668U;
        j jVar = this.f1657J;
        if (qVar != null) {
            jVar.setColor(((Integer) qVar.f()).intValue());
        } else {
            p298z1.e eVar = this.f1667T;
            if (eVar == null || !w(i10)) {
                jVar.setColor(bVar.f535h);
            } else {
                jVar.setColor(((Integer) eVar.f()).intValue());
            }
        }
        q qVar2 = this.f1669W;
        j jVar2 = this.f1658K;
        if (qVar2 != null) {
            jVar2.setColor(((Integer) qVar2.f()).intValue());
        } else {
            p298z1.e eVar2 = this.V;
            if (eVar2 == null || !w(i10)) {
                jVar2.setColor(bVar.f536i);
            } else {
                jVar2.setColor(((Integer) eVar2.f()).intValue());
            }
        }
        p298z1.d dVar = this.w.f39478p;
        int iIntValue = 100;
        int iIntValue2 = dVar == null ? 100 : ((Integer) dVar.f()).intValue();
        p298z1.e eVar3 = this.f1674b0;
        if (eVar3 != null && w(i10)) {
            iIntValue = ((Integer) eVar3.f()).intValue();
        }
        int iRound = Math.round((((iIntValue / 100.0f) * ((iIntValue2 * 255.0f) / 100.0f)) * i3) / 255.0f);
        jVar.setAlpha(iRound);
        jVar2.setAlpha(iRound);
        q qVar3 = this.f1671Y;
        if (qVar3 != null) {
            jVar2.setStrokeWidth(((Float) qVar3.f()).floatValue());
            return;
        }
        p298z1.g gVar = this.f1670X;
        if (gVar == null || !w(i10)) {
            jVar2.setStrokeWidth(I1.l.c() * bVar.j);
        } else {
            jVar2.setStrokeWidth(((Float) gVar.f()).floatValue());
        }
    }

    public final l v(int i3) {
        ArrayList arrayList = this.f1662O;
        for (int size = arrayList.size(); size < i3; size++) {
            l lVar = new l();
            lVar.f1649a = "";
            lVar.f1650b = CropImageView.DEFAULT_ASPECT_RATIO;
            arrayList.add(lVar);
        }
        return (l) arrayList.get(i3 - 1);
    }

    public final boolean w(int i3) {
        p298z1.e eVar;
        int length = ((C1.b) this.f1663P.f()).f529a.length();
        p298z1.e eVar2 = this.f1677e0;
        if (eVar2 == null || (eVar = this.f1678f0) == null) {
            return true;
        }
        int iMin = Math.min(((Integer) eVar2.f()).intValue(), ((Integer) eVar.f()).intValue());
        int iMax = Math.max(((Integer) eVar2.f()).intValue(), ((Integer) eVar.f()).intValue());
        p298z1.e eVar3 = this.f1679g0;
        if (eVar3 != null) {
            int iIntValue = ((Integer) eVar3.f()).intValue();
            iMin += iIntValue;
            iMax += iIntValue;
        }
        if (this.f1666S == TextRangeUnits.INDEX) {
            return i3 >= iMin && i3 < iMax;
        }
        float f10 = (i3 / length) * 100.0f;
        return f10 >= ((float) iMin) && f10 < ((float) iMax);
    }

    public final boolean x(Canvas canvas, C1.b bVar, int i3, float f10) {
        PointF pointF = bVar.f537l;
        PointF pointF2 = bVar.f538m;
        float fC = I1.l.c();
        float f11 = CropImageView.DEFAULT_ASPECT_RATIO;
        float f12 = (i3 * bVar.f533f * fC) + (pointF == null ? 0.0f : (bVar.f533f * fC) + pointF.y);
        if (this.f1664Q.x && pointF2 != null && pointF != null && f12 >= pointF.y + pointF2.y + bVar.c) {
            return false;
        }
        float f13 = pointF == null ? 0.0f : pointF.x;
        if (pointF2 != null) {
            f11 = pointF2.x;
        }
        int i10 = k.f1648a[bVar.f531d.ordinal()];
        if (i10 == 1) {
            canvas.translate(f13, f12);
            return true;
        }
        if (i10 == 2) {
            canvas.translate((f13 + f11) - f10, f12);
            return true;
        }
        if (i10 != 3) {
            return true;
        }
        canvas.translate(((f11 / 2.0f) + f13) - (f10 / 2.0f), f12);
        return true;
    }

    public final List y(String str, float f10, C1.c cVar, float f11, float f12, boolean z10) {
        float fMeasureText;
        int i3 = 0;
        int i10 = 0;
        boolean z11 = false;
        int i11 = 0;
        float f13 = 0.0f;
        float f14 = 0.0f;
        float f15 = 0.0f;
        for (int i12 = 0; i12 < str.length(); i12++) {
            char cCharAt = str.charAt(i12);
            if (z10) {
                C1.d dVar = (C1.d) this.f1665R.f14610h.d(C1.d.a(cCharAt, cVar.f539a, cVar.c));
                if (dVar != null) {
                    fMeasureText = (I1.l.c() * ((float) dVar.c) * f11) + f12;
                }
            } else {
                fMeasureText = this.f1657J.measureText(str.substring(i12, i12 + 1)) + f12;
            }
            if (cCharAt == ' ') {
                z11 = true;
                f15 = fMeasureText;
            } else if (z11) {
                z11 = false;
                i11 = i12;
                f14 = fMeasureText;
            } else {
                f14 += fMeasureText;
            }
            f13 += fMeasureText;
            if (f10 > CropImageView.DEFAULT_ASPECT_RATIO && f13 >= f10 && cCharAt != ' ') {
                i3++;
                l lVarV = v(i3);
                if (i11 == i10) {
                    String strSubstring = str.substring(i10, i12);
                    String strTrim = strSubstring.trim();
                    float length = (f13 - fMeasureText) - ((strTrim.length() - strSubstring.length()) * f15);
                    lVarV.f1649a = strTrim;
                    lVarV.f1650b = length;
                    i10 = i12;
                    i11 = i10;
                    f13 = fMeasureText;
                    f14 = f13;
                } else {
                    String strSubstring2 = str.substring(i10, i11 - 1);
                    String strTrim2 = strSubstring2.trim();
                    float length2 = ((f13 - f14) - ((strSubstring2.length() - strTrim2.length()) * f15)) - f15;
                    lVarV.f1649a = strTrim2;
                    lVarV.f1650b = length2;
                    f13 = f14;
                    i10 = i11;
                }
            }
        }
        if (f13 > CropImageView.DEFAULT_ASPECT_RATIO) {
            i3++;
            l lVarV2 = v(i3);
            lVarV2.f1649a = str.substring(i10);
            lVarV2.f1650b = f13;
        }
        return this.f1662O.subList(0, i3);
    }
}
