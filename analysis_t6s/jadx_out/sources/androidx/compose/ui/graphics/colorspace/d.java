package androidx.compose.ui.graphics.colorspace;

import androidx.compose.ui.graphics.C0740x;
import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float[] f11172a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float[] f11173b;
    public static final o c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final o f11174d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final o f11175e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final o f11176f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final o f11177g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final o f11178h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final o f11179i;
    public static final o j;
    public static final o k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final o f11180l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final o f11181m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final o f11182n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final o f11183o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final o f11184p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final j f11185q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final j f11186r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final o f11187s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final k f11188t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final c[] f11189u;

    static {
        float[] fArr = {0.64f, 0.33f, 0.3f, 0.6f, 0.15f, 0.06f};
        f11172a = fArr;
        float[] fArr2 = {0.67f, 0.33f, 0.21f, 0.71f, 0.14f, 0.08f};
        f11173b = fArr2;
        p pVar = new p(2.4d, 0.9478672985781991d, 0.05213270142180095d, 0.07739938080495357d, 0.04045d);
        p pVar2 = new p(2.2d, 0.9478672985781991d, 0.05213270142180095d, 0.07739938080495357d, 0.04045d);
        q qVar = i.f11200d;
        o oVar = new o("sRGB IEC61966-2.1", fArr, qVar, pVar, 0);
        c = oVar;
        o oVar2 = new o("sRGB IEC61966-2.1 (Linear)", fArr, qVar, 1.0d, CropImageView.DEFAULT_ASPECT_RATIO, 1.0f, 1);
        f11174d = oVar2;
        o oVar3 = new o("scRGB-nl IEC 61966-2-2:2003", fArr, qVar, null, new C0740x(8), new C0740x(9), -0.799f, 2.399f, pVar, 2);
        f11175e = oVar3;
        o oVar4 = new o("scRGB IEC 61966-2-2:2003", fArr, qVar, 1.0d, -0.5f, 7.499f, 3);
        f11176f = oVar4;
        o oVar5 = new o("Rec. ITU-R BT.709-5", new float[]{0.64f, 0.33f, 0.3f, 0.6f, 0.15f, 0.06f}, qVar, new p(2.2222222222222223d, 0.9099181073703367d, 0.09008189262966333d, 0.2222222222222222d, 0.081d), 4);
        f11177g = oVar5;
        o oVar6 = new o("Rec. ITU-R BT.2020-1", new float[]{0.708f, 0.292f, 0.17f, 0.797f, 0.131f, 0.046f}, qVar, new p(2.2222222222222223d, 0.9096697898662786d, 0.09033021013372146d, 0.2222222222222222d, 0.08145d), 5);
        f11178h = oVar6;
        o oVar7 = new o("SMPTE RP 431-2-2007 DCI (P3)", new float[]{0.68f, 0.32f, 0.265f, 0.69f, 0.15f, 0.06f}, new q(0.314f, 0.351f), 2.6d, CropImageView.DEFAULT_ASPECT_RATIO, 1.0f, 6);
        f11179i = oVar7;
        o oVar8 = new o("Display P3", new float[]{0.68f, 0.32f, 0.265f, 0.69f, 0.15f, 0.06f}, qVar, pVar, 7);
        j = oVar8;
        o oVar9 = new o("NTSC (1953)", fArr2, i.f11198a, new p(2.2222222222222223d, 0.9099181073703367d, 0.09008189262966333d, 0.2222222222222222d, 0.081d), 8);
        k = oVar9;
        o oVar10 = new o("SMPTE-C RGB", new float[]{0.63f, 0.34f, 0.31f, 0.595f, 0.155f, 0.07f}, qVar, new p(2.2222222222222223d, 0.9099181073703367d, 0.09008189262966333d, 0.2222222222222222d, 0.081d), 9);
        f11180l = oVar10;
        o oVar11 = new o("Adobe RGB (1998)", new float[]{0.64f, 0.33f, 0.21f, 0.71f, 0.15f, 0.06f}, qVar, 2.2d, CropImageView.DEFAULT_ASPECT_RATIO, 1.0f, 10);
        f11181m = oVar11;
        o oVar12 = new o("ROMM RGB ISO 22028-2:2013", new float[]{0.7347f, 0.2653f, 0.1596f, 0.8404f, 0.0366f, 1.0E-4f}, i.f11199b, new p(1.8d, 1.0d, 0.0d, 0.0625d, 0.031248d), 11);
        f11182n = oVar12;
        float[] fArr3 = {0.7347f, 0.2653f, CropImageView.DEFAULT_ASPECT_RATIO, 1.0f, 1.0E-4f, -0.077f};
        q qVar2 = i.c;
        o oVar13 = new o("SMPTE ST 2065-1:2012 ACES", fArr3, qVar2, 1.0d, -65504.0f, 65504.0f, 12);
        f11183o = oVar13;
        o oVar14 = new o("Academy S-2014-004 ACEScg", new float[]{0.713f, 0.293f, 0.165f, 0.83f, 0.128f, 0.044f}, qVar2, 1.0d, -65504.0f, 65504.0f, 13);
        f11184p = oVar14;
        j jVar = new j(14, 1, "Generic XYZ", b.f11167b);
        f11185q = jVar;
        long j2 = b.c;
        j jVar2 = new j(15, 0, "Generic L*a*b*", j2);
        f11186r = jVar2;
        o oVar15 = new o("None", fArr, qVar, pVar2, 16);
        f11187s = oVar15;
        k kVar = new k("Oklab", j2, 17);
        f11188t = kVar;
        f11189u = new c[]{oVar, oVar2, oVar3, oVar4, oVar5, oVar6, oVar7, oVar8, oVar9, oVar10, oVar11, oVar12, oVar13, oVar14, jVar, jVar2, oVar15, kVar};
    }
}
