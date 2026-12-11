package androidx.compose.ui.graphics.colorspace;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class g {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final e f11192e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final g f11193f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final g f11194g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f11195a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f11196b;
    public final c c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float[] f11197d;

    static {
        o oVar = d.c;
        f11192e = new e(oVar, oVar, 1);
        k kVar = d.f11188t;
        f11193f = new g(oVar, kVar, 0);
        f11194g = new g(kVar, oVar, 0);
    }

    public g(c cVar, c cVar2, c cVar3, float[] fArr) {
        this.f11195a = cVar;
        this.f11196b = cVar2;
        this.c = cVar3;
        this.f11197d = fArr;
    }

    public long a(float f10, float f11, float f12, float f13) {
        c cVar = this.f11196b;
        long jD = cVar.d(f10, f11, f12);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jD >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jD & 4294967295L));
        float fE = cVar.e(f10, f11, f12);
        float[] fArr = this.f11197d;
        if (fArr != null) {
            fIntBitsToFloat *= fArr[0];
            fIntBitsToFloat2 *= fArr[1];
            fE *= fArr[2];
        }
        float f14 = fIntBitsToFloat2;
        float f15 = fIntBitsToFloat;
        return this.c.f(f15, f14, fE, f13, this.f11195a);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0069  */
    /* JADX WARN: Illegal instructions before constructor call */
    public g(c cVar, c cVar2, int i3) {
        float[] fArr;
        long j = cVar.f11171b;
        long j2 = b.f11166a;
        c cVarA = b.a(j, j2) ? i.a(cVar) : cVar;
        c cVarA2 = b.a(cVar2.f11171b, j2) ? i.a(cVar2) : cVar2;
        if (i3 == 3) {
            boolean zA = b.a(cVar.f11171b, j2);
            boolean zA2 = b.a(cVar2.f11171b, j2);
            if (!(zA && zA2) && (zA || zA2)) {
                q qVar = ((o) (zA ? cVar : cVar2)).f11214d;
                float[] fArrA = i.f11201e;
                float[] fArrA2 = zA ? qVar.a() : fArrA;
                fArrA = zA2 ? qVar.a() : fArrA;
                fArr = new float[]{fArrA2[0] / fArrA[0], fArrA2[1] / fArrA[1], fArrA2[2] / fArrA[2]};
            } else {
                fArr = null;
            }
        } else {
            fArr = null;
        }
        this(cVar2, cVarA, cVarA2, fArr);
    }
}
