package G7;

import android.content.Context;
import android.graphics.PointF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class r extends e {

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public double f2254M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public double f2255N;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public v f2258Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public float f2259R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public float f2260S;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public float f2256O = Float.NaN;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public float f2257P = Float.NaN;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final G1.b f2261T = new G1.b(this, 4);

    @Override // G7.e
    public final void B() {
        this.f2255N = 0.0d;
        this.f2254M = 1.0d;
    }

    @Override // G7.e
    public final void a(boolean z10) {
        if (this.f2173f != 4) {
            B();
        }
        super.a(z10);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x018a  */
    /* JADX WARN: Code duplicated, block: B:101:0x018c  */
    /* JADX WARN: Code duplicated, block: B:111:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:113:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:115:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:127:0x0202 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:128:0x0204  */
    /* JADX WARN: Code duplicated, block: B:129:0x0206  */
    /* JADX WARN: Code duplicated, block: B:130:0x0208  */
    /* JADX WARN: Code duplicated, block: B:132:0x020e  */
    /* JADX WARN: Code duplicated, block: B:135:0x0228  */
    /* JADX WARN: Code duplicated, block: B:159:0x0142 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:162:0x0112 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:38:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:55:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:57:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:58:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:60:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:61:0x00de  */
    /* JADX WARN: Code duplicated, block: B:63:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:64:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:67:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:69:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:70:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:71:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:73:0x0103 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:75:0x0106  */
    /* JADX WARN: Code duplicated, block: B:80:0x0127 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:82:0x012a  */
    /* JADX WARN: Code duplicated, block: B:87:0x0157  */
    /* JADX WARN: Code duplicated, block: B:97:0x017e  */
    @Override // G7.e
    public final void v(MotionEvent motionEvent, MotionEvent sourceEvent) {
        boolean z10;
        boolean z11;
        int actionIndex;
        int i3;
        int i10;
        float x;
        float y6;
        float f10;
        float f11;
        float fAbs;
        float fAbs2;
        int i11;
        float f12;
        float fHypot;
        int i12;
        r rVar;
        double d10;
        float f13;
        float f14;
        double d11;
        double d12;
        boolean z12;
        float fAbs3;
        kotlin.jvm.internal.h.g(sourceEvent, "sourceEvent");
        if (this.f2173f == 0) {
            View view = this.f2172e;
            kotlin.jvm.internal.h.d(view);
            Context context = view.getContext();
            B();
            this.f2258Q = new v(context, this.f2261T);
            this.f2260S = ViewConfiguration.get(context).getScaledTouchSlop();
            this.f2256O = motionEvent.getX();
            this.f2257P = motionEvent.getY();
            d();
        }
        v vVar = this.f2258Q;
        if (vVar != null) {
            int i13 = vVar.f2286l;
            G1.b bVar = vVar.f2278a;
            vVar.f2285i = sourceEvent.getEventTime();
            int actionMasked = sourceEvent.getActionMasked();
            if (vVar.f2280d) {
                vVar.f2290p.onTouchEvent(sourceEvent);
            }
            int pointerCount = sourceEvent.getPointerCount();
            boolean z13 = (sourceEvent.getButtonState() & 32) != 0;
            boolean z14 = vVar.f2289o == 2 && !z13;
            boolean z15 = actionMasked == 1 || actionMasked == 3 || z14;
            if (actionMasked == 0 || z15) {
                if (vVar.k) {
                    bVar.getClass();
                    vVar.k = false;
                    vVar.f2284h = CropImageView.DEFAULT_ASPECT_RATIO;
                    vVar.f2289o = 0;
                } else if (vVar.a() && z15) {
                    vVar.k = false;
                    vVar.f2284h = CropImageView.DEFAULT_ASPECT_RATIO;
                    vVar.f2289o = 0;
                }
                if (!z15) {
                    if (!vVar.k && vVar.f2281e && !vVar.a() && !z15 && z13) {
                        vVar.f2287m = sourceEvent.getX();
                        vVar.f2288n = sourceEvent.getY();
                        vVar.f2289o = 2;
                        vVar.f2284h = CropImageView.DEFAULT_ASPECT_RATIO;
                    }
                    if (actionMasked != 0 || actionMasked == 6 || actionMasked == 5 || z14) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (actionMasked == 6) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (z11) {
                        actionIndex = sourceEvent.getActionIndex();
                    } else {
                        actionIndex = -1;
                    }
                    if (z11) {
                        i3 = pointerCount - 1;
                    } else {
                        i3 = pointerCount;
                    }
                    if (vVar.a()) {
                        f11 = vVar.f2287m;
                        f10 = vVar.f2288n;
                        if (sourceEvent.getY() < f10) {
                            vVar.f2291q = true;
                        } else {
                            vVar.f2291q = false;
                        }
                    } else {
                        x = 0.0f;
                        y6 = 0.0f;
                        for (i10 = 0; i10 < pointerCount; i10++) {
                            if (actionIndex == i10) {
                                x = sourceEvent.getX(i10) + x;
                                y6 = sourceEvent.getY(i10) + y6;
                            }
                        }
                        float f15 = i3;
                        float f16 = x / f15;
                        f10 = y6 / f15;
                        f11 = f16;
                    }
                    fAbs = 0.0f;
                    fAbs2 = 0.0f;
                    for (i11 = 0; i11 < pointerCount; i11++) {
                        if (actionIndex == i11) {
                            fAbs = Math.abs(sourceEvent.getX(i11) - f11) + fAbs;
                            fAbs2 = Math.abs(sourceEvent.getY(i11) - f10) + fAbs2;
                        }
                    }
                    float f17 = i3;
                    f12 = (fAbs / f17) * 2.0f;
                    fHypot = 2.0f * (fAbs2 / f17);
                    if (!vVar.a()) {
                        fHypot = (float) Math.hypot(f12, fHypot);
                    }
                    boolean z16 = vVar.k;
                    vVar.f2279b = f11;
                    vVar.c = f10;
                    if (!vVar.a() && vVar.k && (fHypot < 0 || z10)) {
                        bVar.getClass();
                        vVar.k = false;
                        vVar.f2284h = fHypot;
                    }
                    if (z10) {
                        vVar.f2282f = fHypot;
                        vVar.f2283g = fHypot;
                        vVar.f2284h = fHypot;
                    }
                    if (vVar.a()) {
                        i12 = i13;
                    } else {
                        i12 = 0;
                    }
                    if (!vVar.k && fHypot >= i12 && (z16 || Math.abs(fHypot - vVar.f2284h) > i13)) {
                        vVar.f2282f = fHypot;
                        vVar.f2283g = fHypot;
                        vVar.j = vVar.f2285i;
                        bVar.getClass();
                        ((r) bVar.f2102b).f2259R = vVar.f2282f;
                        vVar.k = true;
                    }
                    if (actionMasked == 2) {
                        vVar.f2282f = fHypot;
                        if (vVar.k) {
                            bVar.getClass();
                            rVar = (r) bVar.f2102b;
                            d10 = rVar.f2254M;
                            f13 = 1.0f;
                            if (vVar.a()) {
                                boolean z17 = vVar.f2291q;
                                z12 = (!z17 && vVar.f2282f < vVar.f2283g) || (!z17 && vVar.f2282f > vVar.f2283g);
                                fAbs3 = Math.abs(1.0f - (vVar.f2282f / vVar.f2283g)) * 0.5f;
                                if (vVar.f2283g > i13) {
                                    if (z12) {
                                        f13 = 1.0f + fAbs3;
                                    } else {
                                        f13 = 1.0f - fAbs3;
                                    }
                                }
                            } else {
                                f14 = vVar.f2283g;
                                if (f14 > CropImageView.DEFAULT_ASPECT_RATIO) {
                                    f13 = vVar.f2282f / f14;
                                }
                            }
                            d11 = ((double) f13) * d10;
                            rVar.f2254M = d11;
                            d12 = (vVar.f2285i - vVar.j) / 1000.0d;
                            if (d12 > 0.0d) {
                                rVar.f2255N = (d11 - d10) / d12;
                            }
                            if (Math.abs(rVar.f2259R - vVar.f2282f) >= rVar.f2260S && rVar.f2173f == 2) {
                                rVar.a(false);
                            }
                        }
                        vVar.f2283g = vVar.f2282f;
                        vVar.j = vVar.f2285i;
                    }
                }
            } else {
                if (!vVar.k) {
                    vVar.f2287m = sourceEvent.getX();
                    vVar.f2288n = sourceEvent.getY();
                    vVar.f2289o = 2;
                    vVar.f2284h = CropImageView.DEFAULT_ASPECT_RATIO;
                }
                if (actionMasked != 0) {
                    z10 = true;
                } else {
                    z10 = true;
                }
                if (actionMasked == 6) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (z11) {
                    actionIndex = sourceEvent.getActionIndex();
                } else {
                    actionIndex = -1;
                }
                if (z11) {
                    i3 = pointerCount - 1;
                } else {
                    i3 = pointerCount;
                }
                if (vVar.a()) {
                    f11 = vVar.f2287m;
                    f10 = vVar.f2288n;
                    if (sourceEvent.getY() < f10) {
                        vVar.f2291q = true;
                    } else {
                        vVar.f2291q = false;
                    }
                } else {
                    x = 0.0f;
                    y6 = 0.0f;
                    while (i10 < pointerCount) {
                        if (actionIndex == i10) {
                            x = sourceEvent.getX(i10) + x;
                            y6 = sourceEvent.getY(i10) + y6;
                        }
                    }
                    float f18 = i3;
                    float f19 = x / f18;
                    f10 = y6 / f18;
                    f11 = f19;
                }
                fAbs = 0.0f;
                fAbs2 = 0.0f;
                while (i11 < pointerCount) {
                    if (actionIndex == i11) {
                        fAbs = Math.abs(sourceEvent.getX(i11) - f11) + fAbs;
                        fAbs2 = Math.abs(sourceEvent.getY(i11) - f10) + fAbs2;
                    }
                }
                float f110 = i3;
                f12 = (fAbs / f110) * 2.0f;
                fHypot = 2.0f * (fAbs2 / f110);
                if (!vVar.a()) {
                    fHypot = (float) Math.hypot(f12, fHypot);
                }
                boolean z18 = vVar.k;
                vVar.f2279b = f11;
                vVar.c = f10;
                if (!vVar.a()) {
                    bVar.getClass();
                    vVar.k = false;
                    vVar.f2284h = fHypot;
                }
                if (z10) {
                    vVar.f2282f = fHypot;
                    vVar.f2283g = fHypot;
                    vVar.f2284h = fHypot;
                }
                if (vVar.a()) {
                    i12 = i13;
                } else {
                    i12 = 0;
                }
                if (!vVar.k) {
                    vVar.f2282f = fHypot;
                    vVar.f2283g = fHypot;
                    vVar.j = vVar.f2285i;
                    bVar.getClass();
                    ((r) bVar.f2102b).f2259R = vVar.f2282f;
                    vVar.k = true;
                }
                if (actionMasked == 2) {
                    vVar.f2282f = fHypot;
                    if (vVar.k) {
                        bVar.getClass();
                        rVar = (r) bVar.f2102b;
                        d10 = rVar.f2254M;
                        f13 = 1.0f;
                        if (vVar.a()) {
                            boolean z19 = vVar.f2291q;
                            if (z19) {
                            }
                            fAbs3 = Math.abs(1.0f - (vVar.f2282f / vVar.f2283g)) * 0.5f;
                            if (vVar.f2283g > i13) {
                                if (z12) {
                                    f13 = 1.0f + fAbs3;
                                } else {
                                    f13 = 1.0f - fAbs3;
                                }
                            }
                        } else {
                            f14 = vVar.f2283g;
                            if (f14 > CropImageView.DEFAULT_ASPECT_RATIO) {
                                f13 = vVar.f2282f / f14;
                            }
                        }
                        d11 = ((double) f13) * d10;
                        rVar.f2254M = d11;
                        d12 = (vVar.f2285i - vVar.j) / 1000.0d;
                        if (d12 > 0.0d) {
                            rVar.f2255N = (d11 - d10) / d12;
                        }
                        if (Math.abs(rVar.f2259R - vVar.f2282f) >= rVar.f2260S) {
                            rVar.a(false);
                        }
                    }
                    vVar.f2283g = vVar.f2282f;
                    vVar.j = vVar.f2285i;
                }
            }
        }
        v vVar2 = this.f2258Q;
        if (vVar2 != null) {
            PointF pointF = new PointF(vVar2.f2279b, vVar2.c);
            g gVar = this.f2160A;
            if (gVar != null) {
                gVar.g(this.f2172e, pointF);
            } else {
                pointF.x = Float.NaN;
                pointF.y = Float.NaN;
            }
            this.f2256O = pointF.x;
            this.f2257P = pointF.y;
        }
        if (sourceEvent.getActionMasked() == 1) {
            if (this.f2173f == 4) {
                k();
            } else {
                m();
            }
        }
    }

    @Override // G7.e
    public final void y() {
        this.f2258Q = null;
        this.f2256O = Float.NaN;
        this.f2257P = Float.NaN;
        B();
    }
}
