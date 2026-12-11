package androidx.constraintlayout.widget;

import W.c;
import X1.b;
import Y.a;
import Y.f;
import Y.h;
import Y.j;
import Y.k;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.core.widgets.ConstraintAnchor$Type;
import androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour;
import androidx.constraintlayout.core.widgets.analyzer.i;
import androidx.constraintlayout.core.widgets.analyzer.l;
import androidx.constraintlayout.core.widgets.analyzer.o;
import com.google.common.reflect.x;
import com.yalantis.ucrop.view.CropImageView;
import io.netty.handler.codec.http2.Http2CodecUtil;
import io.netty.util.internal.shaded.org.jctools.util.Pow2;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import org.xmlpull.v1.XmlPullParserException;
import p001a0.d;
import p001a0.e;
import p001a0.g;
import p001a0.n;
import p001a0.q;
import p001a0.r;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class ConstraintLayout extends ViewGroup {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static r f12629p;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SparseArray f12630a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f12631b;
    public final f c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f12632d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f12633e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f12634f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f12635g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f12636h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f12637i;
    public n j;
    public b k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f12638l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public HashMap f12639m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final SparseArray f12640n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final p001a0.f f12641o;

    public ConstraintLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f12630a = new SparseArray();
        this.f12631b = new ArrayList(4);
        this.c = new f();
        this.f12632d = 0;
        this.f12633e = 0;
        this.f12634f = Integer.MAX_VALUE;
        this.f12635g = Integer.MAX_VALUE;
        this.f12636h = true;
        this.f12637i = 257;
        this.j = null;
        this.k = null;
        this.f12638l = -1;
        this.f12639m = new HashMap();
        this.f12640n = new SparseArray();
        this.f12641o = new p001a0.f(this, this);
        c(attributeSet, 0);
    }

    public static e a() {
        e eVar = new e(-2, -2);
        eVar.f6941a = -1;
        eVar.f6943b = -1;
        eVar.c = -1.0f;
        eVar.f6946d = true;
        eVar.f6948e = -1;
        eVar.f6950f = -1;
        eVar.f6952g = -1;
        eVar.f6954h = -1;
        eVar.f6956i = -1;
        eVar.j = -1;
        eVar.k = -1;
        eVar.f6959l = -1;
        eVar.f6961m = -1;
        eVar.f6963n = -1;
        eVar.f6965o = -1;
        eVar.f6967p = -1;
        eVar.f6969q = 0;
        eVar.f6970r = CropImageView.DEFAULT_ASPECT_RATIO;
        eVar.f6971s = -1;
        eVar.f6972t = -1;
        eVar.f6973u = -1;
        eVar.f6974v = -1;
        eVar.w = Integer.MIN_VALUE;
        eVar.x = Integer.MIN_VALUE;
        eVar.f6975y = Integer.MIN_VALUE;
        eVar.f6976z = Integer.MIN_VALUE;
        eVar.f6916A = Integer.MIN_VALUE;
        eVar.f6917B = Integer.MIN_VALUE;
        eVar.f6918C = Integer.MIN_VALUE;
        eVar.f6919D = 0;
        eVar.f6920E = 0.5f;
        eVar.f6921F = 0.5f;
        eVar.f6922G = null;
        eVar.f6923H = -1.0f;
        eVar.f6924I = -1.0f;
        eVar.f6925J = 0;
        eVar.f6926K = 0;
        eVar.f6927L = 0;
        eVar.f6928M = 0;
        eVar.f6929N = 0;
        eVar.f6930O = 0;
        eVar.f6931P = 0;
        eVar.f6932Q = 0;
        eVar.f6933R = 1.0f;
        eVar.f6934S = 1.0f;
        eVar.f6935T = -1;
        eVar.f6936U = -1;
        eVar.V = -1;
        eVar.f6937W = false;
        eVar.f6938X = false;
        eVar.f6939Y = null;
        eVar.f6940Z = 0;
        eVar.f6942a0 = true;
        eVar.f6944b0 = true;
        eVar.f6945c0 = false;
        eVar.f6947d0 = false;
        eVar.f6949e0 = false;
        eVar.f6951f0 = -1;
        eVar.f6953g0 = -1;
        eVar.f6955h0 = -1;
        eVar.f6957i0 = -1;
        eVar.f6958j0 = Integer.MIN_VALUE;
        eVar.k0 = Integer.MIN_VALUE;
        eVar.f6960l0 = 0.5f;
        eVar.f6968p0 = new Y.e();
        return eVar;
    }

    private int getPaddingWidth() {
        int iMax = Math.max(0, getPaddingRight()) + Math.max(0, getPaddingLeft());
        int iMax2 = Math.max(0, getPaddingEnd()) + Math.max(0, getPaddingStart());
        return iMax2 > 0 ? iMax2 : iMax;
    }

    public static r getSharedValues() {
        if (f12629p == null) {
            r rVar = new r();
            new SparseIntArray();
            new HashMap();
            f12629p = rVar;
        }
        return f12629p;
    }

    public final Y.e b(View view) {
        if (view == this) {
            return this.c;
        }
        if (view == null) {
            return null;
        }
        if (view.getLayoutParams() instanceof e) {
            return ((e) view.getLayoutParams()).f6968p0;
        }
        view.setLayoutParams(generateLayoutParams(view.getLayoutParams()));
        if (view.getLayoutParams() instanceof e) {
            return ((e) view.getLayoutParams()).f6968p0;
        }
        return null;
    }

    public final void c(AttributeSet attributeSet, int i3) {
        f fVar = this.c;
        fVar.f5839g0 = this;
        p001a0.f fVar2 = this.f12641o;
        fVar.f5879u0 = fVar2;
        fVar.f5877s0.f12580f = fVar2;
        this.f12630a.put(getId(), this);
        this.j = null;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, q.f7091b, i3, 0);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == 16) {
                    this.f12632d = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f12632d);
                } else if (index == 17) {
                    this.f12633e = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f12633e);
                } else if (index == 14) {
                    this.f12634f = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f12634f);
                } else if (index == 15) {
                    this.f12635g = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f12635g);
                } else if (index == 113) {
                    this.f12637i = typedArrayObtainStyledAttributes.getInt(index, this.f12637i);
                } else if (index == 56) {
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                    if (resourceId != 0) {
                        try {
                            d(resourceId);
                        } catch (Resources.NotFoundException unused) {
                            this.k = null;
                        }
                    }
                } else if (index == 34) {
                    int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                    try {
                        n nVar = new n();
                        this.j = nVar;
                        nVar.g(resourceId2, getContext());
                    } catch (Resources.NotFoundException unused2) {
                        this.j = null;
                    }
                    this.f12638l = resourceId2;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        fVar.f5866D0 = this.f12637i;
        c.f5410q = fVar.W(512);
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof e;
    }

    public final void d(int i3) {
        String str;
        Context context = getContext();
        b bVar = new b(5, false);
        bVar.f5600b = new SparseArray();
        bVar.c = new SparseArray();
        XmlResourceParser xml = context.getResources().getXml(i3);
        try {
            B4.r rVar = null;
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 2) {
                    String name = xml.getName();
                    switch (name.hashCode()) {
                        case -1349929691:
                            if (name.equals("ConstraintSet")) {
                                bVar.F(context, xml);
                            }
                            break;
                        case 80204913:
                            if (name.equals("State")) {
                                B4.r rVar2 = new B4.r(context, xml);
                                ((SparseArray) bVar.f5600b).put(rVar2.f286a, rVar2);
                                rVar = rVar2;
                            }
                            break;
                        case 1382829617:
                            str = "StateSet";
                            name.equals(str);
                            break;
                        case 1657696882:
                            str = "layoutDescription";
                            name.equals(str);
                            break;
                        case 1901439077:
                            if (name.equals("Variant")) {
                                g gVar = new g(context, xml);
                                if (rVar != null) {
                                    ((ArrayList) rVar.c).add(gVar);
                                }
                            }
                            break;
                    }
                }
            }
        } catch (IOException e10) {
            Log.e("ConstraintLayoutStates", "Error parsing resource: " + i3, e10);
        } catch (XmlPullParserException e11) {
            Log.e("ConstraintLayoutStates", "Error parsing resource: " + i3, e11);
        }
        this.k = bVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Object tag;
        int size;
        ArrayList arrayList = this.f12631b;
        if (arrayList != null && (size = arrayList.size()) > 0) {
            for (int i3 = 0; i3 < size; i3++) {
                ((p001a0.b) arrayList.get(i3)).getClass();
            }
        }
        super.dispatchDraw(canvas);
        if (isInEditMode()) {
            float width = getWidth();
            float height = getHeight();
            int childCount = getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = getChildAt(i10);
                if (childAt.getVisibility() != 8 && (tag = childAt.getTag()) != null && (tag instanceof String)) {
                    String[] strArrSplit = ((String) tag).split(",");
                    if (strArrSplit.length == 4) {
                        int i11 = Integer.parseInt(strArrSplit[0]);
                        int i12 = Integer.parseInt(strArrSplit[1]);
                        int i13 = Integer.parseInt(strArrSplit[2]);
                        int i14 = (int) ((i11 / 1080.0f) * width);
                        int i15 = (int) ((i12 / 1920.0f) * height);
                        int i16 = (int) ((Integer.parseInt(strArrSplit[3]) / 1920.0f) * height);
                        Paint paint = new Paint();
                        paint.setColor(-65536);
                        float f10 = i14;
                        float f11 = i15;
                        float f12 = i14 + ((int) ((i13 / 1080.0f) * width));
                        canvas.drawLine(f10, f11, f12, f11, paint);
                        float f13 = i15 + i16;
                        canvas.drawLine(f12, f11, f12, f13, paint);
                        canvas.drawLine(f12, f13, f10, f13, paint);
                        canvas.drawLine(f10, f13, f10, f11, paint);
                        paint.setColor(-16711936);
                        canvas.drawLine(f10, f11, f12, f13, paint);
                        canvas.drawLine(f10, f13, f12, f11, paint);
                    }
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00c5 A[PHI: r12
  0x00c5: PHI (r12v43 androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour) = 
  (r12v42 androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour)
  (r12v1 androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour)
 binds: [B:35:0x00d2, B:31:0x00c3] A[DONT_GENERATE, DONT_INLINE]] */
    public final void e(f fVar, int i3, int i10, int i11) {
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2;
        int i12;
        int iMin;
        int iMax;
        int iMax2;
        char c;
        int i13;
        boolean z10;
        boolean z11;
        p001a0.f fVar2;
        boolean zT;
        int i14;
        int i15;
        ArrayList arrayList;
        p001a0.f fVar3;
        int i16;
        boolean z12;
        p001a0.f fVar4;
        boolean z13;
        int i17;
        l lVar;
        o oVar;
        int i18;
        int i19;
        boolean zT2;
        int i20;
        boolean z14;
        int mode = View.MeasureSpec.getMode(i10);
        int size = View.MeasureSpec.getSize(i10);
        int mode2 = View.MeasureSpec.getMode(i11);
        int size2 = View.MeasureSpec.getSize(i11);
        int iMax3 = Math.max(0, getPaddingTop());
        int iMax4 = Math.max(0, getPaddingBottom());
        int i21 = iMax3 + iMax4;
        int paddingWidth = getPaddingWidth();
        p001a0.f fVar5 = this.f12641o;
        fVar5.f6978b = iMax3;
        fVar5.c = iMax4;
        fVar5.f6979d = paddingWidth;
        fVar5.f6980e = i21;
        fVar5.f6981f = i10;
        fVar5.f6982g = i11;
        int iMax5 = Math.max(0, getPaddingStart());
        int iMax6 = Math.max(0, getPaddingEnd());
        if (iMax5 <= 0 && iMax6 <= 0) {
            iMax5 = Math.max(0, getPaddingLeft());
        } else if ((getContext().getApplicationInfo().flags & 4194304) != 0 && 1 == getLayoutDirection()) {
            iMax5 = iMax6;
        }
        int i22 = size - paddingWidth;
        int i23 = size2 - i21;
        int i24 = fVar5.f6980e;
        int i25 = fVar5.f6979d;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour3 = ConstraintWidget$DimensionBehaviour.FIXED;
        int childCount = getChildCount();
        if (mode == Integer.MIN_VALUE) {
            constraintWidget$DimensionBehaviour = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
            if (childCount == 0) {
                iMax = Math.max(0, this.f12632d);
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour4 = constraintWidget$DimensionBehaviour;
                iMin = iMax;
                constraintWidget$DimensionBehaviour2 = constraintWidget$DimensionBehaviour4;
                i12 = Integer.MIN_VALUE;
            } else {
                constraintWidget$DimensionBehaviour2 = constraintWidget$DimensionBehaviour;
                i12 = Integer.MIN_VALUE;
                iMin = i22;
            }
        } else if (mode != 0) {
            iMin = mode != 1073741824 ? 0 : Math.min(this.f12634f - i25, i22);
            i12 = Integer.MIN_VALUE;
            constraintWidget$DimensionBehaviour2 = constraintWidget$DimensionBehaviour3;
        } else {
            constraintWidget$DimensionBehaviour = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
            if (childCount == 0) {
                iMax = Math.max(0, this.f12632d);
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour5 = constraintWidget$DimensionBehaviour;
                iMin = iMax;
                constraintWidget$DimensionBehaviour2 = constraintWidget$DimensionBehaviour5;
                i12 = Integer.MIN_VALUE;
            } else {
                iMin = 0;
                i12 = Integer.MIN_VALUE;
                constraintWidget$DimensionBehaviour2 = constraintWidget$DimensionBehaviour;
            }
        }
        if (mode2 == i12) {
            constraintWidget$DimensionBehaviour3 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
            iMax2 = childCount == 0 ? Math.max(0, this.f12633e) : i23;
        } else if (mode2 == 0) {
            constraintWidget$DimensionBehaviour3 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
            if (childCount == 0) {
                iMax2 = Math.max(0, this.f12633e);
            } else {
                iMax2 = 0;
            }
        } else if (mode2 != 1073741824) {
            iMax2 = 0;
        } else {
            iMax2 = Math.min(this.f12635g - i24, i23);
        }
        int iQ = fVar.q();
        androidx.constraintlayout.core.widgets.analyzer.e eVar = fVar.f5877s0;
        int[] iArr = fVar.f5804C;
        if (iMin == iQ && iMax2 == fVar.k()) {
            c = 1;
        } else {
            eVar.c = true;
            c = 1;
        }
        fVar.f5826Z = 0;
        fVar.f5828a0 = 0;
        iArr[0] = this.f12634f - i25;
        iArr[c] = this.f12635g - i24;
        fVar.f5831c0 = 0;
        fVar.f5833d0 = 0;
        fVar.M(constraintWidget$DimensionBehaviour2);
        fVar.O(iMin);
        fVar.N(constraintWidget$DimensionBehaviour3);
        fVar.L(iMax2);
        int i26 = this.f12632d - i25;
        if (i26 < 0) {
            fVar.f5831c0 = 0;
        } else {
            fVar.f5831c0 = i26;
        }
        int i27 = this.f12633e - i24;
        if (i27 < 0) {
            fVar.f5833d0 = 0;
        } else {
            fVar.f5833d0 = i27;
        }
        fVar.f5882x0 = iMax5;
        fVar.f5883y0 = iMax3;
        x xVar = fVar.f5876r0;
        f fVar6 = (f) xVar.f22066d;
        ArrayList arrayList2 = (ArrayList) xVar.f22065b;
        p001a0.f fVar7 = fVar.f5879u0;
        int size3 = fVar.f5875q0.size();
        int iQ2 = fVar.q();
        int iK = fVar.k();
        boolean zC = Y.l.c(i3, 128);
        boolean z15 = zC || Y.l.c(i3, 64);
        if (z15) {
            int i28 = 0;
            while (true) {
                if (i28 < size3) {
                    boolean z16 = z15;
                    Y.e eVar2 = (Y.e) fVar.f5875q0.get(i28);
                    int i29 = i28;
                    ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr = eVar2.f5821T;
                    ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour6 = constraintWidget$DimensionBehaviourArr[0];
                    i13 = size3;
                    ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour7 = ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                    boolean z17 = (constraintWidget$DimensionBehaviour6 == constraintWidget$DimensionBehaviour7) && (constraintWidget$DimensionBehaviourArr[1] == constraintWidget$DimensionBehaviour7) && eVar2.f5824X > CropImageView.DEFAULT_ASPECT_RATIO;
                    if ((eVar2.x() && z17) || ((eVar2.y() && z17) || (eVar2 instanceof h) || eVar2.x() || eVar2.y())) {
                        z10 = false;
                    } else {
                        i28 = i29 + 1;
                        z15 = z16;
                        size3 = i13;
                    }
                } else {
                    i13 = size3;
                    z10 = z15;
                }
            }
        } else {
            i13 = size3;
            z10 = z15;
        }
        boolean z18 = z10 & ((mode == 1073741824 && mode2 == 1073741824) || zC);
        if (z18) {
            int iMin2 = Math.min(iArr[0], i22);
            int iMin3 = Math.min(iArr[1], i23);
            int i30 = Pow2.MAX_POW2;
            if (mode == 1073741824) {
                if (fVar.q() != iMin2) {
                    fVar.O(iMin2);
                    eVar.f12577b = true;
                }
                i30 = Pow2.MAX_POW2;
            }
            if (mode2 == i30 && fVar.k() != iMin3) {
                fVar.L(iMin3);
                eVar.f12577b = true;
            }
            if (mode == i30 && mode2 == i30) {
                ArrayList<androidx.constraintlayout.core.widgets.analyzer.r> arrayList3 = eVar.f12579e;
                f fVar8 = eVar.f12576a;
                if (eVar.f12577b || eVar.c) {
                    for (Y.e eVar3 : fVar8.f5875q0) {
                        eVar3.h();
                        eVar3.f5827a = false;
                        eVar3.f5832d.n();
                        eVar3.f5834e.m();
                        z18 = z18;
                    }
                    z11 = z18;
                    fVar8.h();
                    i20 = 0;
                    fVar8.f5827a = false;
                    fVar8.f5832d.n();
                    fVar8.f5834e.m();
                    eVar.c = false;
                } else {
                    z11 = z18;
                    i20 = 0;
                }
                eVar.b(eVar.f12578d);
                fVar8.f5826Z = i20;
                ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr2 = fVar8.f5821T;
                fVar8.f5828a0 = i20;
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviourJ = fVar8.j(i20);
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviourJ2 = fVar8.j(1);
                if (eVar.f12577b) {
                    eVar.c();
                }
                int iR = fVar8.r();
                int iS = fVar8.s();
                fVar2 = fVar7;
                fVar8.f5832d.f12611h.d(iR);
                fVar8.f5834e.f12611h.d(iS);
                eVar.g();
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour8 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                if (constraintWidget$DimensionBehaviourJ == constraintWidget$DimensionBehaviour8 || constraintWidget$DimensionBehaviourJ2 == constraintWidget$DimensionBehaviour8) {
                    if (zC) {
                        Iterator it = arrayList3.iterator();
                        while (it.hasNext()) {
                            if (!((androidx.constraintlayout.core.widgets.analyzer.r) it.next()).k()) {
                                zC = false;
                                break;
                            }
                        }
                    }
                    if (zC && constraintWidget$DimensionBehaviourJ == ConstraintWidget$DimensionBehaviour.WRAP_CONTENT) {
                        fVar8.M(ConstraintWidget$DimensionBehaviour.FIXED);
                        fVar8.O(eVar.d(fVar8, 0));
                        fVar8.f5832d.f12608e.d(fVar8.q());
                    }
                    if (zC && constraintWidget$DimensionBehaviourJ2 == ConstraintWidget$DimensionBehaviour.WRAP_CONTENT) {
                        fVar8.N(ConstraintWidget$DimensionBehaviour.FIXED);
                        fVar8.L(eVar.d(fVar8, 1));
                        fVar8.f5834e.f12608e.d(fVar8.k());
                    }
                }
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour9 = constraintWidget$DimensionBehaviourArr2[0];
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour10 = ConstraintWidget$DimensionBehaviour.FIXED;
                if (constraintWidget$DimensionBehaviour9 == constraintWidget$DimensionBehaviour10 || constraintWidget$DimensionBehaviour9 == ConstraintWidget$DimensionBehaviour.MATCH_PARENT) {
                    int iQ3 = fVar8.q() + iR;
                    fVar8.f5832d.f12612i.d(iQ3);
                    fVar8.f5832d.f12608e.d(iQ3 - iR);
                    eVar.g();
                    ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour11 = constraintWidget$DimensionBehaviourArr2[1];
                    if (constraintWidget$DimensionBehaviour11 == constraintWidget$DimensionBehaviour10 || constraintWidget$DimensionBehaviour11 == ConstraintWidget$DimensionBehaviour.MATCH_PARENT) {
                        int iK2 = fVar8.k() + iS;
                        fVar8.f5834e.f12612i.d(iK2);
                        fVar8.f5834e.f12608e.d(iK2 - iS);
                    }
                    eVar.g();
                    z14 = true;
                } else {
                    z14 = false;
                }
                for (androidx.constraintlayout.core.widgets.analyzer.r rVar : arrayList3) {
                    if (rVar.f12606b != fVar8 || rVar.f12610g) {
                        rVar.e();
                    }
                }
                Iterator it2 = arrayList3.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        zT = true;
                        break;
                    }
                    androidx.constraintlayout.core.widgets.analyzer.r rVar2 = (androidx.constraintlayout.core.widgets.analyzer.r) it2.next();
                    if (z14 || rVar2.f12606b != fVar8) {
                        if (!rVar2.f12611h.j || ((!rVar2.f12612i.j && !(rVar2 instanceof i)) || (!rVar2.f12608e.j && !(rVar2 instanceof androidx.constraintlayout.core.widgets.analyzer.c) && !(rVar2 instanceof i)))) {
                            zT = false;
                            break;
                        }
                    }
                }
                fVar8.M(constraintWidget$DimensionBehaviourJ);
                fVar8.N(constraintWidget$DimensionBehaviourJ2);
                i14 = 2;
                i19 = Pow2.MAX_POW2;
            } else {
                z11 = z18;
                fVar2 = fVar7;
                f fVar9 = eVar.f12576a;
                if (eVar.f12577b) {
                    for (Y.e eVar4 : fVar9.f5875q0) {
                        eVar4.h();
                        eVar4.f5827a = false;
                        l lVar2 = eVar4.f5832d;
                        lVar2.f12608e.j = false;
                        lVar2.f12610g = false;
                        lVar2.n();
                        o oVar2 = eVar4.f5834e;
                        oVar2.f12608e.j = false;
                        oVar2.f12610g = false;
                        oVar2.m();
                    }
                    i18 = 0;
                    fVar9.h();
                    fVar9.f5827a = false;
                    l lVar3 = fVar9.f5832d;
                    lVar3.f12608e.j = false;
                    lVar3.f12610g = false;
                    lVar3.n();
                    o oVar3 = fVar9.f5834e;
                    oVar3.f12608e.j = false;
                    oVar3.f12610g = false;
                    oVar3.m();
                    eVar.c();
                } else {
                    i18 = 0;
                }
                eVar.b(eVar.f12578d);
                fVar9.f5826Z = i18;
                fVar9.f5828a0 = i18;
                fVar9.f5832d.f12611h.d(i18);
                fVar9.f5834e.f12611h.d(i18);
                i19 = Pow2.MAX_POW2;
                if (mode == 1073741824) {
                    zT2 = fVar.T(i18, zC);
                    i14 = 1;
                } else {
                    zT2 = true;
                    i14 = 0;
                }
                if (mode2 == 1073741824) {
                    zT = fVar.T(1, zC) & zT2;
                    i14++;
                } else {
                    zT = zT2;
                }
            }
            if (zT) {
                fVar.P(mode == i19, mode2 == i19);
            }
        } else {
            z11 = z18;
            fVar2 = fVar7;
            zT = false;
            i14 = 0;
        }
        if (zT && i14 == 2) {
            return;
        }
        int i31 = fVar.f5866D0;
        if (i13 > 0) {
            int size4 = fVar.f5875q0.size();
            boolean zW = fVar.W(64);
            p001a0.f fVar10 = fVar.f5879u0;
            int i32 = 0;
            while (i32 < size4) {
                Y.e eVar5 = (Y.e) fVar.f5875q0.get(i32);
                if ((eVar5 instanceof j) || (eVar5 instanceof a) || eVar5.f5807F || (zW && (lVar = eVar5.f5832d) != null && (oVar = eVar5.f5834e) != null && lVar.f12608e.j && oVar.f12608e.j)) {
                    i17 = size4;
                } else {
                    ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviourJ3 = eVar5.j(0);
                    ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviourJ4 = eVar5.j(1);
                    ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour12 = ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                    i17 = size4;
                    boolean z19 = constraintWidget$DimensionBehaviourJ3 == constraintWidget$DimensionBehaviour12 && eVar5.f5856r != 1 && constraintWidget$DimensionBehaviourJ4 == constraintWidget$DimensionBehaviour12 && eVar5.f5857s != 1;
                    if (!z19 && fVar.W(1) && !(eVar5 instanceof h)) {
                        if (constraintWidget$DimensionBehaviourJ3 == constraintWidget$DimensionBehaviour12 && eVar5.f5856r == 0 && constraintWidget$DimensionBehaviourJ4 != constraintWidget$DimensionBehaviour12 && !eVar5.x()) {
                            z19 = true;
                        }
                        if (constraintWidget$DimensionBehaviourJ4 == constraintWidget$DimensionBehaviour12 && eVar5.f5857s == 0 && constraintWidget$DimensionBehaviourJ3 != constraintWidget$DimensionBehaviour12 && !eVar5.x()) {
                            z19 = true;
                        }
                        if ((constraintWidget$DimensionBehaviourJ3 == constraintWidget$DimensionBehaviour12 || constraintWidget$DimensionBehaviourJ4 == constraintWidget$DimensionBehaviour12) && eVar5.f5824X > CropImageView.DEFAULT_ASPECT_RATIO) {
                            z19 = true;
                        }
                    }
                    if (!z19) {
                        xVar.v(0, eVar5, fVar10);
                    }
                }
                i32++;
                size4 = i17;
            }
            ConstraintLayout constraintLayout = fVar10.f6977a;
            int childCount2 = constraintLayout.getChildCount();
            ArrayList arrayList4 = constraintLayout.f12631b;
            for (int i33 = 0; i33 < childCount2; i33++) {
                constraintLayout.getChildAt(i33);
            }
            int size5 = arrayList4.size();
            if (size5 > 0) {
                for (int i34 = 0; i34 < size5; i34++) {
                    ((p001a0.b) arrayList4.get(i34)).getClass();
                }
            }
        }
        xVar.J(fVar);
        int size6 = arrayList2.size();
        if (i13 > 0) {
            xVar.F(fVar, 0, iQ2, iK);
        }
        if (size6 > 0) {
            ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr3 = fVar.f5821T;
            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour13 = constraintWidget$DimensionBehaviourArr3[0];
            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour14 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
            boolean z20 = constraintWidget$DimensionBehaviour13 == constraintWidget$DimensionBehaviour14;
            boolean z21 = constraintWidget$DimensionBehaviourArr3[1] == constraintWidget$DimensionBehaviour14;
            int iMax7 = Math.max(fVar.q(), fVar6.f5831c0);
            int iMax8 = Math.max(fVar.k(), fVar6.f5833d0);
            int i35 = 0;
            boolean z22 = false;
            while (i35 < size6) {
                Y.e eVar6 = (Y.e) arrayList2.get(i35);
                if (eVar6 instanceof h) {
                    int iQ4 = eVar6.q();
                    int iK3 = eVar6.k();
                    z12 = z21;
                    fVar4 = fVar2;
                    boolean zV = z22 | xVar.v(1, eVar6, fVar4);
                    int iQ5 = eVar6.q();
                    boolean z23 = zV;
                    int iK4 = eVar6.k();
                    if (iQ5 != iQ4) {
                        eVar6.O(iQ5);
                        if (z20 && eVar6.r() + eVar6.V > iMax7) {
                            iMax7 = Math.max(iMax7, eVar6.i(ConstraintAnchor$Type.RIGHT).e() + eVar6.r() + eVar6.V);
                        }
                        z23 = true;
                    }
                    if (iK4 != iK3) {
                        eVar6.L(iK4);
                        if (z12 && eVar6.s() + eVar6.f5823W > iMax8) {
                            iMax8 = Math.max(iMax8, eVar6.i(ConstraintAnchor$Type.BOTTOM).e() + eVar6.s() + eVar6.f5823W);
                        }
                        z13 = true;
                    } else {
                        z13 = z23;
                    }
                    z22 = ((h) eVar6).f5932y0 | z13;
                } else {
                    z12 = z21;
                    fVar4 = fVar2;
                }
                i35++;
                fVar2 = fVar4;
                z21 = z12;
            }
            boolean z24 = z21;
            int i36 = 0;
            while (true) {
                p001a0.f fVar11 = fVar2;
                if (i36 >= 2) {
                    break;
                }
                int i37 = 0;
                while (i37 < size6) {
                    Y.e eVar7 = (Y.e) arrayList2.get(i37);
                    if ((!(eVar7 instanceof k) || (eVar7 instanceof h)) && !(eVar7 instanceof j)) {
                        i15 = size6;
                        if (eVar7.f5841h0 != 8 && ((!z11 || !eVar7.f5832d.f12608e.j || !eVar7.f5834e.f12608e.j) && !(eVar7 instanceof h))) {
                            int iQ6 = eVar7.q();
                            int iK5 = eVar7.k();
                            boolean z25 = z22;
                            int i38 = eVar7.f5830b0;
                            arrayList = arrayList2;
                            boolean zV2 = z25 | xVar.v(i36 == 1 ? 2 : 1, eVar7, fVar11);
                            fVar3 = fVar11;
                            int iQ7 = eVar7.q();
                            i16 = i36;
                            int iK6 = eVar7.k();
                            if (iQ7 != iQ6) {
                                eVar7.O(iQ7);
                                if (z20 && eVar7.r() + eVar7.V > iMax7) {
                                    iMax7 = Math.max(iMax7, eVar7.i(ConstraintAnchor$Type.RIGHT).e() + eVar7.r() + eVar7.V);
                                }
                                zV2 = true;
                            }
                            if (iK6 != iK5) {
                                eVar7.L(iK6);
                                if (z24 && eVar7.s() + eVar7.f5823W > iMax8) {
                                    iMax8 = Math.max(iMax8, eVar7.i(ConstraintAnchor$Type.BOTTOM).e() + eVar7.s() + eVar7.f5823W);
                                }
                                zV2 = true;
                            }
                            z22 = (!eVar7.f5806E || i38 == eVar7.f5830b0) ? zV2 : true;
                        }
                        i37++;
                        size6 = i15;
                        arrayList2 = arrayList;
                        i36 = i16;
                        fVar11 = fVar3;
                    } else {
                        i15 = size6;
                    }
                    fVar3 = fVar11;
                    i16 = i36;
                    arrayList = arrayList2;
                    i37++;
                    size6 = i15;
                    arrayList2 = arrayList;
                    i36 = i16;
                    fVar11 = fVar3;
                }
                int i39 = size6;
                fVar2 = fVar11;
                int i40 = i36;
                ArrayList arrayList5 = arrayList2;
                if (!z22) {
                    break;
                }
                i36 = i40 + 1;
                xVar.F(fVar, i36, iQ2, iK);
                size6 = i39;
                arrayList2 = arrayList5;
                z22 = false;
            }
        }
        fVar.f5866D0 = i31;
        c.f5410q = fVar.W(512);
    }

    public final void f(Y.e eVar, e eVar2, SparseArray sparseArray, int i3, ConstraintAnchor$Type constraintAnchor$Type) {
        View view = (View) this.f12630a.get(i3);
        Y.e eVar3 = (Y.e) sparseArray.get(i3);
        if (eVar3 == null || view == null || !(view.getLayoutParams() instanceof e)) {
            return;
        }
        eVar2.f6945c0 = true;
        ConstraintAnchor$Type constraintAnchor$Type2 = ConstraintAnchor$Type.BASELINE;
        if (constraintAnchor$Type == constraintAnchor$Type2) {
            e eVar4 = (e) view.getLayoutParams();
            eVar4.f6945c0 = true;
            eVar4.f6968p0.f5806E = true;
        }
        eVar.i(constraintAnchor$Type2).b(eVar3.i(constraintAnchor$Type), eVar2.f6919D, eVar2.f6918C, true);
        eVar.f5806E = true;
        eVar.i(ConstraintAnchor$Type.TOP).j();
        eVar.i(ConstraintAnchor$Type.BOTTOM).j();
    }

    @Override // android.view.View
    public final void forceLayout() {
        this.f12636h = true;
        super.forceLayout();
    }

    @Override // android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return a();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        e eVar = new e(context, attributeSet);
        eVar.f6941a = -1;
        eVar.f6943b = -1;
        eVar.c = -1.0f;
        eVar.f6946d = true;
        eVar.f6948e = -1;
        eVar.f6950f = -1;
        eVar.f6952g = -1;
        eVar.f6954h = -1;
        eVar.f6956i = -1;
        eVar.j = -1;
        eVar.k = -1;
        eVar.f6959l = -1;
        eVar.f6961m = -1;
        eVar.f6963n = -1;
        eVar.f6965o = -1;
        eVar.f6967p = -1;
        eVar.f6969q = 0;
        eVar.f6970r = CropImageView.DEFAULT_ASPECT_RATIO;
        eVar.f6971s = -1;
        eVar.f6972t = -1;
        eVar.f6973u = -1;
        eVar.f6974v = -1;
        eVar.w = Integer.MIN_VALUE;
        eVar.x = Integer.MIN_VALUE;
        eVar.f6975y = Integer.MIN_VALUE;
        eVar.f6976z = Integer.MIN_VALUE;
        eVar.f6916A = Integer.MIN_VALUE;
        eVar.f6917B = Integer.MIN_VALUE;
        eVar.f6918C = Integer.MIN_VALUE;
        eVar.f6919D = 0;
        eVar.f6920E = 0.5f;
        eVar.f6921F = 0.5f;
        eVar.f6922G = null;
        eVar.f6923H = -1.0f;
        eVar.f6924I = -1.0f;
        eVar.f6925J = 0;
        eVar.f6926K = 0;
        eVar.f6927L = 0;
        eVar.f6928M = 0;
        eVar.f6929N = 0;
        eVar.f6930O = 0;
        eVar.f6931P = 0;
        eVar.f6932Q = 0;
        eVar.f6933R = 1.0f;
        eVar.f6934S = 1.0f;
        eVar.f6935T = -1;
        eVar.f6936U = -1;
        eVar.V = -1;
        eVar.f6937W = false;
        eVar.f6938X = false;
        eVar.f6939Y = null;
        eVar.f6940Z = 0;
        eVar.f6942a0 = true;
        eVar.f6944b0 = true;
        eVar.f6945c0 = false;
        eVar.f6947d0 = false;
        eVar.f6949e0 = false;
        eVar.f6951f0 = -1;
        eVar.f6953g0 = -1;
        eVar.f6955h0 = -1;
        eVar.f6957i0 = -1;
        eVar.f6958j0 = Integer.MIN_VALUE;
        eVar.k0 = Integer.MIN_VALUE;
        eVar.f6960l0 = 0.5f;
        eVar.f6968p0 = new Y.e();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, q.f7091b);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i3 = 0; i3 < indexCount; i3++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i3);
            int i10 = d.f6915a.get(index);
            switch (i10) {
                case 1:
                    eVar.V = typedArrayObtainStyledAttributes.getInt(index, eVar.V);
                    break;
                case 2:
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, eVar.f6967p);
                    eVar.f6967p = resourceId;
                    if (resourceId == -1) {
                        eVar.f6967p = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 3:
                    eVar.f6969q = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, eVar.f6969q);
                    break;
                case 4:
                    float f10 = typedArrayObtainStyledAttributes.getFloat(index, eVar.f6970r) % 360.0f;
                    eVar.f6970r = f10;
                    if (f10 < CropImageView.DEFAULT_ASPECT_RATIO) {
                        eVar.f6970r = (360.0f - f10) % 360.0f;
                    }
                    break;
                case 5:
                    eVar.f6941a = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, eVar.f6941a);
                    break;
                case 6:
                    eVar.f6943b = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, eVar.f6943b);
                    break;
                case 7:
                    eVar.c = typedArrayObtainStyledAttributes.getFloat(index, eVar.c);
                    break;
                case 8:
                    int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, eVar.f6948e);
                    eVar.f6948e = resourceId2;
                    if (resourceId2 == -1) {
                        eVar.f6948e = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 9:
                    int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(index, eVar.f6950f);
                    eVar.f6950f = resourceId3;
                    if (resourceId3 == -1) {
                        eVar.f6950f = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 10:
                    int resourceId4 = typedArrayObtainStyledAttributes.getResourceId(index, eVar.f6952g);
                    eVar.f6952g = resourceId4;
                    if (resourceId4 == -1) {
                        eVar.f6952g = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 11:
                    int resourceId5 = typedArrayObtainStyledAttributes.getResourceId(index, eVar.f6954h);
                    eVar.f6954h = resourceId5;
                    if (resourceId5 == -1) {
                        eVar.f6954h = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 12:
                    int resourceId6 = typedArrayObtainStyledAttributes.getResourceId(index, eVar.f6956i);
                    eVar.f6956i = resourceId6;
                    if (resourceId6 == -1) {
                        eVar.f6956i = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 13:
                    int resourceId7 = typedArrayObtainStyledAttributes.getResourceId(index, eVar.j);
                    eVar.j = resourceId7;
                    if (resourceId7 == -1) {
                        eVar.j = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 14:
                    int resourceId8 = typedArrayObtainStyledAttributes.getResourceId(index, eVar.k);
                    eVar.k = resourceId8;
                    if (resourceId8 == -1) {
                        eVar.k = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 15:
                    int resourceId9 = typedArrayObtainStyledAttributes.getResourceId(index, eVar.f6959l);
                    eVar.f6959l = resourceId9;
                    if (resourceId9 == -1) {
                        eVar.f6959l = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 16:
                    int resourceId10 = typedArrayObtainStyledAttributes.getResourceId(index, eVar.f6961m);
                    eVar.f6961m = resourceId10;
                    if (resourceId10 == -1) {
                        eVar.f6961m = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 17:
                    int resourceId11 = typedArrayObtainStyledAttributes.getResourceId(index, eVar.f6971s);
                    eVar.f6971s = resourceId11;
                    if (resourceId11 == -1) {
                        eVar.f6971s = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 18:
                    int resourceId12 = typedArrayObtainStyledAttributes.getResourceId(index, eVar.f6972t);
                    eVar.f6972t = resourceId12;
                    if (resourceId12 == -1) {
                        eVar.f6972t = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 19:
                    int resourceId13 = typedArrayObtainStyledAttributes.getResourceId(index, eVar.f6973u);
                    eVar.f6973u = resourceId13;
                    if (resourceId13 == -1) {
                        eVar.f6973u = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 20:
                    int resourceId14 = typedArrayObtainStyledAttributes.getResourceId(index, eVar.f6974v);
                    eVar.f6974v = resourceId14;
                    if (resourceId14 == -1) {
                        eVar.f6974v = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 21:
                    eVar.w = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, eVar.w);
                    break;
                case 22:
                    eVar.x = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, eVar.x);
                    break;
                case 23:
                    eVar.f6975y = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, eVar.f6975y);
                    break;
                case 24:
                    eVar.f6976z = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, eVar.f6976z);
                    break;
                case 25:
                    eVar.f6916A = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, eVar.f6916A);
                    break;
                case 26:
                    eVar.f6917B = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, eVar.f6917B);
                    break;
                case 27:
                    eVar.f6937W = typedArrayObtainStyledAttributes.getBoolean(index, eVar.f6937W);
                    break;
                case 28:
                    eVar.f6938X = typedArrayObtainStyledAttributes.getBoolean(index, eVar.f6938X);
                    break;
                case 29:
                    eVar.f6920E = typedArrayObtainStyledAttributes.getFloat(index, eVar.f6920E);
                    break;
                case 30:
                    eVar.f6921F = typedArrayObtainStyledAttributes.getFloat(index, eVar.f6921F);
                    break;
                case 31:
                    int i11 = typedArrayObtainStyledAttributes.getInt(index, 0);
                    eVar.f6927L = i11;
                    if (i11 == 1) {
                        Log.e("ConstraintLayout", "layout_constraintWidth_default=\"wrap\" is deprecated.\nUse layout_width=\"WRAP_CONTENT\" and layout_constrainedWidth=\"true\" instead.");
                    }
                    break;
                case 32:
                    int i12 = typedArrayObtainStyledAttributes.getInt(index, 0);
                    eVar.f6928M = i12;
                    if (i12 == 1) {
                        Log.e("ConstraintLayout", "layout_constraintHeight_default=\"wrap\" is deprecated.\nUse layout_height=\"WRAP_CONTENT\" and layout_constrainedHeight=\"true\" instead.");
                    }
                    break;
                case 33:
                    try {
                        eVar.f6929N = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, eVar.f6929N);
                    } catch (Exception unused) {
                        if (typedArrayObtainStyledAttributes.getInt(index, eVar.f6929N) == -2) {
                            eVar.f6929N = -2;
                        }
                    }
                    break;
                case 34:
                    try {
                        eVar.f6931P = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, eVar.f6931P);
                    } catch (Exception unused2) {
                        if (typedArrayObtainStyledAttributes.getInt(index, eVar.f6931P) == -2) {
                            eVar.f6931P = -2;
                        }
                    }
                    break;
                case 35:
                    eVar.f6933R = Math.max(CropImageView.DEFAULT_ASPECT_RATIO, typedArrayObtainStyledAttributes.getFloat(index, eVar.f6933R));
                    eVar.f6927L = 2;
                    break;
                case 36:
                    try {
                        eVar.f6930O = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, eVar.f6930O);
                    } catch (Exception unused3) {
                        if (typedArrayObtainStyledAttributes.getInt(index, eVar.f6930O) == -2) {
                            eVar.f6930O = -2;
                        }
                    }
                    break;
                case 37:
                    try {
                        eVar.f6932Q = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, eVar.f6932Q);
                    } catch (Exception unused4) {
                        if (typedArrayObtainStyledAttributes.getInt(index, eVar.f6932Q) == -2) {
                            eVar.f6932Q = -2;
                        }
                    }
                    break;
                case 38:
                    eVar.f6934S = Math.max(CropImageView.DEFAULT_ASPECT_RATIO, typedArrayObtainStyledAttributes.getFloat(index, eVar.f6934S));
                    eVar.f6928M = 2;
                    break;
                default:
                    switch (i10) {
                        case 44:
                            n.j(eVar, typedArrayObtainStyledAttributes.getString(index));
                            break;
                        case 45:
                            eVar.f6923H = typedArrayObtainStyledAttributes.getFloat(index, eVar.f6923H);
                            break;
                        case 46:
                            eVar.f6924I = typedArrayObtainStyledAttributes.getFloat(index, eVar.f6924I);
                            break;
                        case 47:
                            eVar.f6925J = typedArrayObtainStyledAttributes.getInt(index, 0);
                            break;
                        case 48:
                            eVar.f6926K = typedArrayObtainStyledAttributes.getInt(index, 0);
                            break;
                        case 49:
                            eVar.f6935T = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, eVar.f6935T);
                            break;
                        case 50:
                            eVar.f6936U = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, eVar.f6936U);
                            break;
                        case 51:
                            eVar.f6939Y = typedArrayObtainStyledAttributes.getString(index);
                            break;
                        case 52:
                            int resourceId15 = typedArrayObtainStyledAttributes.getResourceId(index, eVar.f6963n);
                            eVar.f6963n = resourceId15;
                            if (resourceId15 == -1) {
                                eVar.f6963n = typedArrayObtainStyledAttributes.getInt(index, -1);
                            }
                            break;
                        case 53:
                            int resourceId16 = typedArrayObtainStyledAttributes.getResourceId(index, eVar.f6965o);
                            eVar.f6965o = resourceId16;
                            if (resourceId16 == -1) {
                                eVar.f6965o = typedArrayObtainStyledAttributes.getInt(index, -1);
                            }
                            break;
                        case 54:
                            eVar.f6919D = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, eVar.f6919D);
                            break;
                        case 55:
                            eVar.f6918C = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, eVar.f6918C);
                            break;
                        default:
                            switch (i10) {
                                case 64:
                                    n.i(eVar, typedArrayObtainStyledAttributes, index, 0);
                                    break;
                                case 65:
                                    n.i(eVar, typedArrayObtainStyledAttributes, index, 1);
                                    break;
                                case 66:
                                    eVar.f6940Z = typedArrayObtainStyledAttributes.getInt(index, eVar.f6940Z);
                                    break;
                                case 67:
                                    eVar.f6946d = typedArrayObtainStyledAttributes.getBoolean(index, eVar.f6946d);
                                    break;
                            }
                            break;
                    }
                    break;
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        eVar.a();
        return eVar;
    }

    public int getMaxHeight() {
        return this.f12635g;
    }

    public int getMaxWidth() {
        return this.f12634f;
    }

    public int getMinHeight() {
        return this.f12633e;
    }

    public int getMinWidth() {
        return this.f12632d;
    }

    public int getOptimizationLevel() {
        return this.c.f5866D0;
    }

    public String getSceneString() {
        int id2;
        StringBuilder sb2 = new StringBuilder();
        f fVar = this.c;
        if (fVar.j == null) {
            int id3 = getId();
            if (id3 != -1) {
                fVar.j = getContext().getResources().getResourceEntryName(id3);
            } else {
                fVar.j = "parent";
            }
        }
        if (fVar.f5843i0 == null) {
            fVar.f5843i0 = fVar.j;
            Log.v("ConstraintLayout", " setDebugName " + fVar.f5843i0);
        }
        for (Y.e eVar : fVar.f5875q0) {
            View view = eVar.f5839g0;
            if (view != null) {
                if (eVar.j == null && (id2 = view.getId()) != -1) {
                    eVar.j = getContext().getResources().getResourceEntryName(id2);
                }
                if (eVar.f5843i0 == null) {
                    eVar.f5843i0 = eVar.j;
                    Log.v("ConstraintLayout", " setDebugName " + eVar.f5843i0);
                }
            }
        }
        fVar.n(sb2);
        return sb2.toString();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i3, int i10, int i11, int i12) {
        int childCount = getChildCount();
        boolean zIsInEditMode = isInEditMode();
        for (int i13 = 0; i13 < childCount; i13++) {
            View childAt = getChildAt(i13);
            e eVar = (e) childAt.getLayoutParams();
            Y.e eVar2 = eVar.f6968p0;
            if (childAt.getVisibility() != 8 || eVar.f6947d0 || eVar.f6949e0 || zIsInEditMode) {
                int iR = eVar2.r();
                int iS = eVar2.s();
                childAt.layout(iR, iS, eVar2.q() + iR, eVar2.k() + iS);
            }
        }
        ArrayList arrayList = this.f12631b;
        int size = arrayList.size();
        if (size > 0) {
            for (int i14 = 0; i14 < size; i14++) {
                ((p001a0.b) arrayList.get(i14)).j();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:111:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:125:0x0229  */
    /* JADX WARN: Code duplicated, block: B:279:0x0538  */
    @Override // android.view.View
    public void onMeasure(int i3, int i10) {
        boolean z10;
        int i11;
        boolean z11;
        Y.e eVar;
        Y.e eVar2;
        Y.e eVar3;
        Y.e eVar4;
        Y.e eVar5;
        e eVar6;
        Y.e eVar7;
        int i12;
        int i13;
        int i14;
        int i15;
        float fAbs;
        int i16;
        byte b10;
        SparseArray sparseArray;
        ArrayList arrayList;
        String str;
        int iG;
        int i17;
        Y.e eVar8;
        ConstraintLayout constraintLayout = this;
        boolean z12 = constraintLayout.f12636h;
        constraintLayout.f12636h = z12;
        int i18 = 1;
        int i19 = 0;
        if (!z12) {
            int childCount = constraintLayout.getChildCount();
            for (int i20 = 0; i20 < childCount; i20++) {
                if (constraintLayout.getChildAt(i20).isLayoutRequested()) {
                    constraintLayout.f12636h = true;
                    break;
                }
            }
        }
        boolean z13 = (constraintLayout.getContext().getApplicationInfo().flags & 4194304) != 0 && 1 == constraintLayout.getLayoutDirection();
        f fVar = constraintLayout.c;
        fVar.f5880v0 = z13;
        if (constraintLayout.f12636h) {
            constraintLayout.f12636h = false;
            int childCount2 = constraintLayout.getChildCount();
            int i21 = 0;
            while (true) {
                if (i21 >= childCount2) {
                    z10 = false;
                    break;
                } else {
                    if (constraintLayout.getChildAt(i21).isLayoutRequested()) {
                        z10 = true;
                        break;
                    }
                    i21++;
                }
            }
            if (z10) {
                boolean zIsInEditMode = constraintLayout.isInEditMode();
                int childCount3 = constraintLayout.getChildCount();
                for (int i22 = 0; i22 < childCount3; i22++) {
                    Y.e eVarB = constraintLayout.b(constraintLayout.getChildAt(i22));
                    if (eVarB != null) {
                        eVarB.C();
                    }
                }
                SparseArray sparseArray2 = constraintLayout.f12630a;
                if (zIsInEditMode) {
                    int i23 = 0;
                    while (i23 < childCount3) {
                        View childAt = constraintLayout.getChildAt(i23);
                        try {
                            String resourceName = constraintLayout.getResources().getResourceName(childAt.getId());
                            Integer numValueOf = Integer.valueOf(childAt.getId());
                            if (resourceName != null) {
                                i17 = i18;
                                try {
                                    if (constraintLayout.f12639m == null) {
                                        constraintLayout.f12639m = new HashMap();
                                    }
                                    int iIndexOf = resourceName.indexOf("/");
                                    constraintLayout.f12639m.put(iIndexOf != -1 ? resourceName.substring(iIndexOf + 1) : resourceName, numValueOf);
                                } catch (Resources.NotFoundException unused) {
                                }
                            } else {
                                i17 = i18;
                            }
                            int iIndexOf2 = resourceName.indexOf(47);
                            if (iIndexOf2 != -1) {
                                resourceName = resourceName.substring(iIndexOf2 + 1);
                            }
                            int id2 = childAt.getId();
                            if (id2 != 0) {
                                View viewFindViewById = (View) sparseArray2.get(id2);
                                if (viewFindViewById == null && (viewFindViewById = constraintLayout.findViewById(id2)) != null && viewFindViewById != constraintLayout && viewFindViewById.getParent() == constraintLayout) {
                                    constraintLayout.onViewAdded(viewFindViewById);
                                }
                                eVar8 = viewFindViewById == constraintLayout ? fVar : viewFindViewById == null ? null : ((e) viewFindViewById.getLayoutParams()).f6968p0;
                            }
                            eVar8.f5843i0 = resourceName;
                        } catch (Resources.NotFoundException unused2) {
                            i17 = i18;
                        }
                        i23++;
                        i18 = i17;
                    }
                }
                int i24 = i18;
                if (constraintLayout.f12638l != -1) {
                    for (int i25 = 0; i25 < childCount3; i25++) {
                        constraintLayout.getChildAt(i25).getId();
                    }
                }
                n nVar = constraintLayout.j;
                if (nVar != null) {
                    nVar.a(constraintLayout);
                }
                fVar.f5875q0.clear();
                ArrayList arrayList2 = constraintLayout.f12631b;
                int size = arrayList2.size();
                if (size > 0) {
                    int i26 = 0;
                    while (i26 < size) {
                        p001a0.b bVar = (p001a0.b) arrayList2.get(i26);
                        HashMap map = bVar.f6913g;
                        if (bVar.isInEditMode()) {
                            bVar.setIds(bVar.f6911e);
                        }
                        k kVar = bVar.f6910d;
                        if (kVar == null) {
                            sparseArray = sparseArray2;
                            arrayList = arrayList2;
                        } else {
                            kVar.f5942r0 = i19;
                            Arrays.fill(kVar.f5941q0, (Object) null);
                            int i27 = i19;
                            while (i27 < bVar.f6909b) {
                                int i28 = bVar.f6908a[i27];
                                View view = (View) sparseArray2.get(i28);
                                if (view == null && (iG = bVar.g(constraintLayout, (str = (String) map.get(Integer.valueOf(i28))))) != 0) {
                                    bVar.f6908a[i27] = iG;
                                    map.put(Integer.valueOf(iG), str);
                                    view = (View) sparseArray2.get(iG);
                                }
                                View view2 = view;
                                if (view2 != null) {
                                    k kVar2 = bVar.f6910d;
                                    Y.e eVarB2 = constraintLayout.b(view2);
                                    kVar2.getClass();
                                    if (eVarB2 != kVar2 && eVarB2 != null) {
                                        int i29 = kVar2.f5942r0 + 1;
                                        Y.e[] eVarArr = kVar2.f5941q0;
                                        if (i29 > eVarArr.length) {
                                            kVar2.f5941q0 = (Y.e[]) Arrays.copyOf(eVarArr, eVarArr.length * 2);
                                        }
                                        Y.e[] eVarArr2 = kVar2.f5941q0;
                                        int i30 = kVar2.f5942r0;
                                        eVarArr2[i30] = eVarB2;
                                        kVar2.f5942r0 = i30 + 1;
                                    }
                                }
                                i27++;
                                sparseArray2 = sparseArray2;
                                arrayList2 = arrayList2;
                            }
                            sparseArray = sparseArray2;
                            arrayList = arrayList2;
                            bVar.f6910d.S();
                        }
                        i26++;
                        sparseArray2 = sparseArray;
                        arrayList2 = arrayList;
                        i19 = 0;
                    }
                }
                int i31 = 2;
                for (int i32 = 0; i32 < childCount3; i32++) {
                    constraintLayout.getChildAt(i32);
                }
                SparseArray sparseArray3 = constraintLayout.f12640n;
                sparseArray3.clear();
                sparseArray3.put(0, fVar);
                sparseArray3.put(constraintLayout.getId(), fVar);
                for (int i33 = 0; i33 < childCount3; i33++) {
                    View childAt2 = constraintLayout.getChildAt(i33);
                    sparseArray3.put(childAt2.getId(), constraintLayout.b(childAt2));
                }
                int i34 = 0;
                while (i34 < childCount3) {
                    View childAt3 = constraintLayout.getChildAt(i34);
                    Y.e eVarB3 = constraintLayout.b(childAt3);
                    if (eVarB3 == null) {
                        i11 = i34;
                        z11 = z10;
                        i13 = i31;
                    } else {
                        e eVar9 = (e) childAt3.getLayoutParams();
                        fVar.f5875q0.add(eVarB3);
                        Y.e eVar10 = eVarB3.f5822U;
                        if (eVar10 != null) {
                            ((f) eVar10).f5875q0.remove(eVarB3);
                            eVarB3.C();
                        }
                        eVarB3.f5822U = fVar;
                        eVar9.a();
                        eVarB3.f5841h0 = childAt3.getVisibility();
                        eVarB3.f5839g0 = childAt3;
                        if (childAt3 instanceof p001a0.b) {
                            ((p001a0.b) childAt3).i(eVarB3, fVar.f5880v0);
                        }
                        if (eVar9.f6947d0) {
                            j jVar = (j) eVarB3;
                            int i35 = eVar9.f6962m0;
                            int i36 = eVar9.f6964n0;
                            float f10 = eVar9.f6966o0;
                            if (f10 == -1.0f) {
                                b10 = -1;
                                if (i35 != -1) {
                                    if (i35 > -1) {
                                        jVar.f5935q0 = -1.0f;
                                        jVar.f5936r0 = i35;
                                        jVar.f5937s0 = -1;
                                    }
                                } else if (i36 != -1 && i36 > -1) {
                                    jVar.f5935q0 = -1.0f;
                                    jVar.f5936r0 = -1;
                                    jVar.f5937s0 = i36;
                                    i11 = i34;
                                    z11 = z10;
                                    i13 = i31;
                                }
                                i11 = i34;
                                z11 = z10;
                                i13 = i31;
                            } else if (f10 > -1.0f) {
                                jVar.f5935q0 = f10;
                                b10 = -1;
                                jVar.f5936r0 = -1;
                                jVar.f5937s0 = -1;
                                i11 = i34;
                                z11 = z10;
                                i13 = i31;
                            } else {
                                i11 = i34;
                                z11 = z10;
                                i13 = i31;
                            }
                        } else {
                            int i37 = eVar9.f6951f0;
                            int i38 = eVar9.f6953g0;
                            int i39 = eVar9.f6955h0;
                            int i40 = eVar9.f6957i0;
                            int i41 = eVar9.f6958j0;
                            int i42 = eVar9.k0;
                            i11 = i34;
                            float f11 = eVar9.f6960l0;
                            int i43 = eVar9.f6967p;
                            z11 = z10;
                            if (i43 != -1) {
                                Y.e eVar11 = (Y.e) sparseArray3.get(i43);
                                if (eVar11 != null) {
                                    float f12 = eVar9.f6970r;
                                    int i44 = eVar9.f6969q;
                                    ConstraintAnchor$Type constraintAnchor$Type = ConstraintAnchor$Type.CENTER;
                                    eVarB3.v(constraintAnchor$Type, eVar11, constraintAnchor$Type, i44, 0);
                                    eVarB3.f5805D = f12;
                                }
                                constraintLayout = this;
                                eVar7 = eVarB3;
                                eVar6 = eVar9;
                            } else {
                                if (i37 != -1) {
                                    Y.e eVar12 = (Y.e) sparseArray3.get(i37);
                                    if (eVar12 != null) {
                                        ConstraintAnchor$Type constraintAnchor$Type2 = ConstraintAnchor$Type.LEFT;
                                        eVar = eVarB3;
                                        eVar.v(constraintAnchor$Type2, eVar12, constraintAnchor$Type2, ((ViewGroup.MarginLayoutParams) eVar9).leftMargin, i41);
                                    } else {
                                        eVar = eVarB3;
                                    }
                                } else {
                                    eVar = eVarB3;
                                    if (i38 != -1 && (eVar2 = (Y.e) sparseArray3.get(i38)) != null) {
                                        eVar.v(ConstraintAnchor$Type.LEFT, eVar2, ConstraintAnchor$Type.RIGHT, ((ViewGroup.MarginLayoutParams) eVar9).leftMargin, i41);
                                    }
                                }
                                if (i39 != -1) {
                                    Y.e eVar13 = (Y.e) sparseArray3.get(i39);
                                    if (eVar13 != null) {
                                        eVar.v(ConstraintAnchor$Type.RIGHT, eVar13, ConstraintAnchor$Type.LEFT, ((ViewGroup.MarginLayoutParams) eVar9).rightMargin, i42);
                                    }
                                } else if (i40 != -1 && (eVar3 = (Y.e) sparseArray3.get(i40)) != null) {
                                    ConstraintAnchor$Type constraintAnchor$Type3 = ConstraintAnchor$Type.RIGHT;
                                    eVar.v(constraintAnchor$Type3, eVar3, constraintAnchor$Type3, ((ViewGroup.MarginLayoutParams) eVar9).rightMargin, i42);
                                }
                                int i45 = eVar9.f6956i;
                                if (i45 != -1) {
                                    Y.e eVar14 = (Y.e) sparseArray3.get(i45);
                                    if (eVar14 != null) {
                                        ConstraintAnchor$Type constraintAnchor$Type4 = ConstraintAnchor$Type.TOP;
                                        eVar.v(constraintAnchor$Type4, eVar14, constraintAnchor$Type4, ((ViewGroup.MarginLayoutParams) eVar9).topMargin, eVar9.x);
                                    }
                                } else {
                                    int i46 = eVar9.j;
                                    if (i46 != -1 && (eVar4 = (Y.e) sparseArray3.get(i46)) != null) {
                                        eVar.v(ConstraintAnchor$Type.TOP, eVar4, ConstraintAnchor$Type.BOTTOM, ((ViewGroup.MarginLayoutParams) eVar9).topMargin, eVar9.x);
                                    }
                                }
                                int i47 = eVar9.k;
                                if (i47 != -1) {
                                    Y.e eVar15 = (Y.e) sparseArray3.get(i47);
                                    if (eVar15 != null) {
                                        eVar.v(ConstraintAnchor$Type.BOTTOM, eVar15, ConstraintAnchor$Type.TOP, ((ViewGroup.MarginLayoutParams) eVar9).bottomMargin, eVar9.f6976z);
                                    }
                                } else {
                                    int i48 = eVar9.f6959l;
                                    if (i48 != -1 && (eVar5 = (Y.e) sparseArray3.get(i48)) != null) {
                                        ConstraintAnchor$Type constraintAnchor$Type5 = ConstraintAnchor$Type.BOTTOM;
                                        eVar.v(constraintAnchor$Type5, eVar5, constraintAnchor$Type5, ((ViewGroup.MarginLayoutParams) eVar9).bottomMargin, eVar9.f6976z);
                                    }
                                }
                                eVar6 = eVar9;
                                int i49 = eVar6.f6961m;
                                if (i49 != -1) {
                                    constraintLayout = this;
                                    eVar7 = eVar;
                                    constraintLayout.f(eVar7, eVar6, sparseArray3, i49, ConstraintAnchor$Type.BASELINE);
                                } else {
                                    int i50 = eVar6.f6963n;
                                    if (i50 != -1) {
                                        constraintLayout = this;
                                        eVar7 = eVar;
                                        constraintLayout.f(eVar7, eVar6, sparseArray3, i50, ConstraintAnchor$Type.TOP);
                                    } else {
                                        int i51 = eVar6.f6965o;
                                        if (i51 != -1) {
                                            constraintLayout = this;
                                            eVar7 = eVar;
                                            constraintLayout.f(eVar7, eVar6, sparseArray3, i51, ConstraintAnchor$Type.BOTTOM);
                                        } else {
                                            constraintLayout = this;
                                            eVar7 = eVar;
                                        }
                                    }
                                }
                                if (f11 >= CropImageView.DEFAULT_ASPECT_RATIO) {
                                    eVar7.f5835e0 = f11;
                                }
                                float f13 = eVar6.f6921F;
                                if (f13 >= CropImageView.DEFAULT_ASPECT_RATIO) {
                                    eVar7.f5837f0 = f13;
                                }
                            }
                            if (zIsInEditMode && ((i16 = eVar6.f6935T) != -1 || eVar6.f6936U != -1)) {
                                int i52 = eVar6.f6936U;
                                eVar7.f5826Z = i16;
                                eVar7.f5828a0 = i52;
                            }
                            if (eVar6.f6942a0) {
                                eVar7.M(ConstraintWidget$DimensionBehaviour.FIXED);
                                eVar7.O(((ViewGroup.MarginLayoutParams) eVar6).width);
                                if (((ViewGroup.MarginLayoutParams) eVar6).width == -2) {
                                    eVar7.M(ConstraintWidget$DimensionBehaviour.WRAP_CONTENT);
                                }
                            } else if (((ViewGroup.MarginLayoutParams) eVar6).width == -1) {
                                if (eVar6.f6937W) {
                                    eVar7.M(ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT);
                                } else {
                                    eVar7.M(ConstraintWidget$DimensionBehaviour.MATCH_PARENT);
                                }
                                eVar7.i(ConstraintAnchor$Type.LEFT).f5798g = ((ViewGroup.MarginLayoutParams) eVar6).leftMargin;
                                eVar7.i(ConstraintAnchor$Type.RIGHT).f5798g = ((ViewGroup.MarginLayoutParams) eVar6).rightMargin;
                            } else {
                                eVar7.M(ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT);
                                eVar7.O(0);
                            }
                            if (eVar6.f6944b0) {
                                i12 = -1;
                                eVar7.N(ConstraintWidget$DimensionBehaviour.FIXED);
                                eVar7.L(((ViewGroup.MarginLayoutParams) eVar6).height);
                                if (((ViewGroup.MarginLayoutParams) eVar6).height == -2) {
                                    eVar7.N(ConstraintWidget$DimensionBehaviour.WRAP_CONTENT);
                                }
                            } else {
                                i12 = -1;
                                if (((ViewGroup.MarginLayoutParams) eVar6).height == -1) {
                                    if (eVar6.f6938X) {
                                        eVar7.N(ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT);
                                    } else {
                                        eVar7.N(ConstraintWidget$DimensionBehaviour.MATCH_PARENT);
                                    }
                                    eVar7.i(ConstraintAnchor$Type.TOP).f5798g = ((ViewGroup.MarginLayoutParams) eVar6).topMargin;
                                    eVar7.i(ConstraintAnchor$Type.BOTTOM).f5798g = ((ViewGroup.MarginLayoutParams) eVar6).bottomMargin;
                                } else {
                                    eVar7.N(ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT);
                                    eVar7.L(0);
                                }
                            }
                            String str2 = eVar6.f6922G;
                            if (str2 == null || str2.length() == 0) {
                                eVar7.f5824X = CropImageView.DEFAULT_ASPECT_RATIO;
                            } else {
                                int length = str2.length();
                                int iIndexOf3 = str2.indexOf(44);
                                if (iIndexOf3 <= 0 || iIndexOf3 >= length - 1) {
                                    i14 = i12;
                                    i15 = 0;
                                } else {
                                    String strSubstring = str2.substring(0, iIndexOf3);
                                    i14 = strSubstring.equalsIgnoreCase("W") ? 0 : strSubstring.equalsIgnoreCase("H") ? i24 : i12;
                                    i15 = iIndexOf3 + 1;
                                }
                                int iIndexOf4 = str2.indexOf(58);
                                if (iIndexOf4 < 0 || iIndexOf4 >= length - 1) {
                                    String strSubstring2 = str2.substring(i15);
                                    if (strSubstring2.length() > 0) {
                                        fAbs = Float.parseFloat(strSubstring2);
                                    } else {
                                        fAbs = 0.0f;
                                    }
                                } else {
                                    String strSubstring3 = str2.substring(i15, iIndexOf4);
                                    String strSubstring4 = str2.substring(iIndexOf4 + 1);
                                    if (strSubstring3.length() <= 0 || strSubstring4.length() <= 0) {
                                        fAbs = 0.0f;
                                    } else {
                                        try {
                                            float f14 = Float.parseFloat(strSubstring3);
                                            float f15 = Float.parseFloat(strSubstring4);
                                            if (f14 <= CropImageView.DEFAULT_ASPECT_RATIO || f15 <= CropImageView.DEFAULT_ASPECT_RATIO) {
                                                fAbs = 0.0f;
                                            } else {
                                                fAbs = i14 == i24 ? Math.abs(f15 / f14) : Math.abs(f14 / f15);
                                            }
                                        } catch (NumberFormatException unused3) {
                                        }
                                    }
                                }
                                if (fAbs > CropImageView.DEFAULT_ASPECT_RATIO) {
                                    eVar7.f5824X = fAbs;
                                    eVar7.f5825Y = i14;
                                }
                            }
                            float f16 = eVar6.f6923H;
                            float[] fArr = eVar7.f5846l0;
                            fArr[0] = f16;
                            i24 = 1;
                            fArr[1] = eVar6.f6924I;
                            eVar7.f5844j0 = eVar6.f6925J;
                            eVar7.k0 = eVar6.f6926K;
                            int i53 = eVar6.f6940Z;
                            if (i53 >= 0 && i53 <= 3) {
                                eVar7.f5855q = i53;
                            }
                            int i54 = eVar6.f6927L;
                            int i55 = eVar6.f6929N;
                            int i56 = eVar6.f6931P;
                            float f17 = eVar6.f6933R;
                            eVar7.f5856r = i54;
                            eVar7.f5859u = i55;
                            if (i56 == Integer.MAX_VALUE) {
                                i56 = 0;
                            }
                            eVar7.f5860v = i56;
                            eVar7.w = f17;
                            if (f17 > CropImageView.DEFAULT_ASPECT_RATIO && f17 < 1.0f && i54 == 0) {
                                eVar7.f5856r = i31;
                            }
                            int i57 = eVar6.f6928M;
                            int i58 = eVar6.f6930O;
                            int i59 = eVar6.f6932Q;
                            float f18 = eVar6.f6934S;
                            eVar7.f5857s = i57;
                            eVar7.x = i58;
                            if (i59 == Integer.MAX_VALUE) {
                                i59 = 0;
                            }
                            eVar7.f5861y = i59;
                            eVar7.f5862z = f18;
                            if (f18 <= CropImageView.DEFAULT_ASPECT_RATIO || f18 >= 1.0f || i57 != 0) {
                                i13 = 2;
                            } else {
                                i13 = 2;
                                eVar7.f5857s = 2;
                            }
                        }
                    }
                    i34 = i11 + 1;
                    i31 = i13;
                    z10 = z11;
                }
            }
            if (z10) {
                fVar.f5876r0.J(fVar);
            }
        }
        fVar.f5881w0.getClass();
        constraintLayout.e(fVar, constraintLayout.f12637i, i3, i10);
        int iQ = fVar.q();
        int iK = fVar.k();
        boolean z14 = fVar.f5867E0;
        boolean z15 = fVar.f5868F0;
        p001a0.f fVar2 = constraintLayout.f12641o;
        int i60 = fVar2.f6980e;
        int iResolveSizeAndState = View.resolveSizeAndState(iQ + fVar2.f6979d, i3, 0);
        int iResolveSizeAndState2 = View.resolveSizeAndState(iK + i60, i10, 0);
        int i61 = iResolveSizeAndState & Http2CodecUtil.MAX_FRAME_SIZE_UPPER_BOUND;
        int i62 = iResolveSizeAndState2 & Http2CodecUtil.MAX_FRAME_SIZE_UPPER_BOUND;
        int iMin = Math.min(constraintLayout.f12634f, i61);
        int iMin2 = Math.min(constraintLayout.f12635g, i62);
        if (z14) {
            iMin |= 16777216;
        }
        if (z15) {
            iMin2 |= 16777216;
        }
        constraintLayout.setMeasuredDimension(iMin, iMin2);
    }

    @Override // android.view.ViewGroup
    public final void onViewAdded(View view) {
        super.onViewAdded(view);
        Y.e eVarB = b(view);
        if ((view instanceof Guideline) && !(eVarB instanceof j)) {
            e eVar = (e) view.getLayoutParams();
            j jVar = new j();
            eVar.f6968p0 = jVar;
            eVar.f6947d0 = true;
            jVar.S(eVar.V);
        }
        if (view instanceof p001a0.b) {
            p001a0.b bVar = (p001a0.b) view;
            bVar.k();
            ((e) view.getLayoutParams()).f6949e0 = true;
            ArrayList arrayList = this.f12631b;
            if (!arrayList.contains(bVar)) {
                arrayList.add(bVar);
            }
        }
        this.f12630a.put(view.getId(), view);
        this.f12636h = true;
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        this.f12630a.remove(view.getId());
        Y.e eVarB = b(view);
        this.c.f5875q0.remove(eVarB);
        eVarB.C();
        this.f12631b.remove(view);
        this.f12636h = true;
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        this.f12636h = true;
        super.requestLayout();
    }

    public void setConstraintSet(n nVar) {
        this.j = nVar;
    }

    @Override // android.view.View
    public void setId(int i3) {
        int id2 = getId();
        SparseArray sparseArray = this.f12630a;
        sparseArray.remove(id2);
        super.setId(i3);
        sparseArray.put(getId(), this);
    }

    public void setMaxHeight(int i3) {
        if (i3 == this.f12635g) {
            return;
        }
        this.f12635g = i3;
        requestLayout();
    }

    public void setMaxWidth(int i3) {
        if (i3 == this.f12634f) {
            return;
        }
        this.f12634f = i3;
        requestLayout();
    }

    public void setMinHeight(int i3) {
        if (i3 == this.f12633e) {
            return;
        }
        this.f12633e = i3;
        requestLayout();
    }

    public void setMinWidth(int i3) {
        if (i3 == this.f12632d) {
            return;
        }
        this.f12632d = i3;
        requestLayout();
    }

    public void setOnConstraintsChanged(p001a0.o oVar) {
        b bVar = this.k;
        if (bVar != null) {
            bVar.getClass();
        }
    }

    public void setOptimizationLevel(int i3) {
        this.f12637i = i3;
        f fVar = this.c;
        fVar.f5866D0 = i3;
        c.f5410q = fVar.W(512);
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        this.f12630a = new SparseArray();
        this.f12631b = new ArrayList(4);
        this.c = new f();
        this.f12632d = 0;
        this.f12633e = 0;
        this.f12634f = Integer.MAX_VALUE;
        this.f12635g = Integer.MAX_VALUE;
        this.f12636h = true;
        this.f12637i = 257;
        this.j = null;
        this.k = null;
        this.f12638l = -1;
        this.f12639m = new HashMap();
        this.f12640n = new SparseArray();
        this.f12641o = new p001a0.f(this, this);
        c(attributeSet, i3);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        e eVar = new e(layoutParams);
        eVar.f6941a = -1;
        eVar.f6943b = -1;
        eVar.c = -1.0f;
        eVar.f6946d = true;
        eVar.f6948e = -1;
        eVar.f6950f = -1;
        eVar.f6952g = -1;
        eVar.f6954h = -1;
        eVar.f6956i = -1;
        eVar.j = -1;
        eVar.k = -1;
        eVar.f6959l = -1;
        eVar.f6961m = -1;
        eVar.f6963n = -1;
        eVar.f6965o = -1;
        eVar.f6967p = -1;
        eVar.f6969q = 0;
        eVar.f6970r = CropImageView.DEFAULT_ASPECT_RATIO;
        eVar.f6971s = -1;
        eVar.f6972t = -1;
        eVar.f6973u = -1;
        eVar.f6974v = -1;
        eVar.w = Integer.MIN_VALUE;
        eVar.x = Integer.MIN_VALUE;
        eVar.f6975y = Integer.MIN_VALUE;
        eVar.f6976z = Integer.MIN_VALUE;
        eVar.f6916A = Integer.MIN_VALUE;
        eVar.f6917B = Integer.MIN_VALUE;
        eVar.f6918C = Integer.MIN_VALUE;
        eVar.f6919D = 0;
        eVar.f6920E = 0.5f;
        eVar.f6921F = 0.5f;
        eVar.f6922G = null;
        eVar.f6923H = -1.0f;
        eVar.f6924I = -1.0f;
        eVar.f6925J = 0;
        eVar.f6926K = 0;
        eVar.f6927L = 0;
        eVar.f6928M = 0;
        eVar.f6929N = 0;
        eVar.f6930O = 0;
        eVar.f6931P = 0;
        eVar.f6932Q = 0;
        eVar.f6933R = 1.0f;
        eVar.f6934S = 1.0f;
        eVar.f6935T = -1;
        eVar.f6936U = -1;
        eVar.V = -1;
        eVar.f6937W = false;
        eVar.f6938X = false;
        eVar.f6939Y = null;
        eVar.f6940Z = 0;
        eVar.f6942a0 = true;
        eVar.f6944b0 = true;
        eVar.f6945c0 = false;
        eVar.f6947d0 = false;
        eVar.f6949e0 = false;
        eVar.f6951f0 = -1;
        eVar.f6953g0 = -1;
        eVar.f6955h0 = -1;
        eVar.f6957i0 = -1;
        eVar.f6958j0 = Integer.MIN_VALUE;
        eVar.k0 = Integer.MIN_VALUE;
        eVar.f6960l0 = 0.5f;
        eVar.f6968p0 = new Y.e();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            ((ViewGroup.MarginLayoutParams) eVar).leftMargin = marginLayoutParams.leftMargin;
            ((ViewGroup.MarginLayoutParams) eVar).rightMargin = marginLayoutParams.rightMargin;
            ((ViewGroup.MarginLayoutParams) eVar).topMargin = marginLayoutParams.topMargin;
            ((ViewGroup.MarginLayoutParams) eVar).bottomMargin = marginLayoutParams.bottomMargin;
            eVar.setMarginStart(marginLayoutParams.getMarginStart());
            eVar.setMarginEnd(marginLayoutParams.getMarginEnd());
        }
        if (!(layoutParams instanceof e)) {
            return eVar;
        }
        e eVar2 = (e) layoutParams;
        eVar.f6941a = eVar2.f6941a;
        eVar.f6943b = eVar2.f6943b;
        eVar.c = eVar2.c;
        eVar.f6946d = eVar2.f6946d;
        eVar.f6948e = eVar2.f6948e;
        eVar.f6950f = eVar2.f6950f;
        eVar.f6952g = eVar2.f6952g;
        eVar.f6954h = eVar2.f6954h;
        eVar.f6956i = eVar2.f6956i;
        eVar.j = eVar2.j;
        eVar.k = eVar2.k;
        eVar.f6959l = eVar2.f6959l;
        eVar.f6961m = eVar2.f6961m;
        eVar.f6963n = eVar2.f6963n;
        eVar.f6965o = eVar2.f6965o;
        eVar.f6967p = eVar2.f6967p;
        eVar.f6969q = eVar2.f6969q;
        eVar.f6970r = eVar2.f6970r;
        eVar.f6971s = eVar2.f6971s;
        eVar.f6972t = eVar2.f6972t;
        eVar.f6973u = eVar2.f6973u;
        eVar.f6974v = eVar2.f6974v;
        eVar.w = eVar2.w;
        eVar.x = eVar2.x;
        eVar.f6975y = eVar2.f6975y;
        eVar.f6976z = eVar2.f6976z;
        eVar.f6916A = eVar2.f6916A;
        eVar.f6917B = eVar2.f6917B;
        eVar.f6918C = eVar2.f6918C;
        eVar.f6919D = eVar2.f6919D;
        eVar.f6920E = eVar2.f6920E;
        eVar.f6921F = eVar2.f6921F;
        eVar.f6922G = eVar2.f6922G;
        eVar.f6923H = eVar2.f6923H;
        eVar.f6924I = eVar2.f6924I;
        eVar.f6925J = eVar2.f6925J;
        eVar.f6926K = eVar2.f6926K;
        eVar.f6937W = eVar2.f6937W;
        eVar.f6938X = eVar2.f6938X;
        eVar.f6927L = eVar2.f6927L;
        eVar.f6928M = eVar2.f6928M;
        eVar.f6929N = eVar2.f6929N;
        eVar.f6931P = eVar2.f6931P;
        eVar.f6930O = eVar2.f6930O;
        eVar.f6932Q = eVar2.f6932Q;
        eVar.f6933R = eVar2.f6933R;
        eVar.f6934S = eVar2.f6934S;
        eVar.f6935T = eVar2.f6935T;
        eVar.f6936U = eVar2.f6936U;
        eVar.V = eVar2.V;
        eVar.f6942a0 = eVar2.f6942a0;
        eVar.f6944b0 = eVar2.f6944b0;
        eVar.f6945c0 = eVar2.f6945c0;
        eVar.f6947d0 = eVar2.f6947d0;
        eVar.f6951f0 = eVar2.f6951f0;
        eVar.f6953g0 = eVar2.f6953g0;
        eVar.f6955h0 = eVar2.f6955h0;
        eVar.f6957i0 = eVar2.f6957i0;
        eVar.f6958j0 = eVar2.f6958j0;
        eVar.k0 = eVar2.k0;
        eVar.f6960l0 = eVar2.f6960l0;
        eVar.f6939Y = eVar2.f6939Y;
        eVar.f6940Z = eVar2.f6940Z;
        eVar.f6968p0 = eVar2.f6968p0;
        return eVar;
    }
}
