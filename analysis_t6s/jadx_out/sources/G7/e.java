package G7;

import D0.c;
import G7.g;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.PointF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.appcompat.widget.d1;
import androidx.core.view.C0878i0;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.fabric.FabricUIManager;
import com.facebook.react.uimanager.PixelUtil;
import com.facebook.react.uimanager.UIManagerHelper;
import com.horcrux.svg.SvgView;
import com.horcrux.svg.VirtualView;
import com.yalantis.ucrop.view.CropImageView;
import java.util.Iterator;
import kotlin.collections.p;
import kotlin.jvm.internal.h;
import kotlin.jvm.internal.k;
import kotlin.text.r;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class e {

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public static MotionEvent.PointerProperties[] f2157J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public static MotionEvent.PointerCoords[] f2158K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public static short f2159L;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public g f2160A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public p f2161B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public H7.g f2162C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public int f2163D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public int f2164E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public int f2165F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public boolean f2166G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public boolean f2167H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public boolean f2168I;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f2169a = new int[12];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2170b;
    public final int[] c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f2171d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public View f2172e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f2173f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f2174g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f2175h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f2176i;
    public boolean j;
    public int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public WritableArray f2177l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public WritableArray f2178m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f2179n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f2180o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final d[] f2181p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f2182q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float[] f2183r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public short f2184s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public float f2185t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public float f2186u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f2187v;
    public float w;
    public float x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f2188y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f2189z;

    public e() {
        int[] iArr = new int[2];
        for (int i3 = 0; i3 < 2; i3++) {
            iArr[i3] = 0;
        }
        this.c = iArr;
        this.j = true;
        d[] dVarArr = new d[12];
        for (int i10 = 0; i10 < 12; i10++) {
            dVarArr[i10] = null;
        }
        this.f2181p = dVarArr;
        this.f2163D = 3;
    }

    public static WritableMap f(d dVar) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putInt("id", dVar.f2153a);
        writableMapCreateMap.putDouble("x", PixelUtil.toDIPFromPixel(dVar.f2154b));
        writableMapCreateMap.putDouble("y", PixelUtil.toDIPFromPixel(dVar.c));
        writableMapCreateMap.putDouble("absoluteX", PixelUtil.toDIPFromPixel(dVar.f2155d));
        writableMapCreateMap.putDouble("absoluteY", PixelUtil.toDIPFromPixel(dVar.f2156e));
        return writableMapCreateMap;
    }

    public static Activity n(Context context) {
        if (context instanceof ReactContext) {
            return ((ReactContext) context).getCurrentActivity();
        }
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextWrapper) {
            return n(((ContextWrapper) context).getBaseContext());
        }
        return null;
    }

    public void A() {
        this.f2182q = false;
        this.f2187v = false;
        this.f2189z = false;
        if (this.f2172e != null && !this.j) {
            UiThreadUtil.runOnUiThread(new c(0, this));
        }
        this.j = true;
        this.f2183r = null;
        this.f2164E = 0;
    }

    public final void C(float f10, float f11, float f12, float f13, float f14, float f15) {
        if (this.f2183r == null) {
            this.f2183r = new float[6];
        }
        float[] fArr = this.f2183r;
        kotlin.jvm.internal.h.d(fArr);
        fArr[0] = f10;
        float[] fArr2 = this.f2183r;
        kotlin.jvm.internal.h.d(fArr2);
        fArr2[1] = f11;
        float[] fArr3 = this.f2183r;
        kotlin.jvm.internal.h.d(fArr3);
        fArr3[2] = f12;
        float[] fArr4 = this.f2183r;
        kotlin.jvm.internal.h.d(fArr4);
        fArr4[3] = f13;
        float[] fArr5 = this.f2183r;
        kotlin.jvm.internal.h.d(fArr5);
        fArr5[4] = f14;
        float[] fArr6 = this.f2183r;
        kotlin.jvm.internal.h.d(fArr6);
        fArr6[5] = f15;
        if (!Float.isNaN(f14) && !Float.isNaN(f10) && !Float.isNaN(f12)) {
            throw new IllegalArgumentException("Cannot have all of left, right and width defined");
        }
        if (!Float.isNaN(f14) && Float.isNaN(f10) && Float.isNaN(f12)) {
            throw new IllegalArgumentException("When width is set one of left or right pads need to be defined");
        }
        if (!Float.isNaN(f15) && !Float.isNaN(f13) && !Float.isNaN(f11)) {
            throw new IllegalArgumentException("Cannot have all of top, bottom and height defined");
        }
        if (!Float.isNaN(f15) && Float.isNaN(f13) && Float.isNaN(f11)) {
            throw new IllegalArgumentException("When height is set one of top or bottom pads need to be defined");
        }
    }

    public final boolean D(MotionEvent sourceEvent) {
        kotlin.jvm.internal.h.g(sourceEvent, "sourceEvent");
        if (sourceEvent.getToolType(0) == 3) {
            if (sourceEvent.getAction() != 0 && sourceEvent.getAction() != 1 && sourceEvent.getAction() != 6 && sourceEvent.getAction() != 5) {
                if (sourceEvent.getAction() != 2) {
                    int actionButton = sourceEvent.getActionButton();
                    int i3 = this.f2164E;
                    if (i3 != 0 ? (actionButton & i3) != 0 : actionButton == 1) {
                    }
                }
                if (sourceEvent.getAction() == 2) {
                    int buttonState = sourceEvent.getButtonState();
                    int i10 = this.f2164E;
                    if (i10 != 0 ? (buttonState & i10) == 0 : buttonState != 1) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public boolean E(e eVar) {
        if (eVar == this || this.f2162C == null) {
            return false;
        }
        if (eVar instanceof o) {
            return ((o) eVar).f2225N;
        }
        return eVar instanceof H7.j;
    }

    public boolean F(e handler) {
        int[] iArr;
        kotlin.jvm.internal.h.g(handler, "handler");
        if (handler == this) {
            return true;
        }
        H7.g gVar = this.f2162C;
        if (gVar != null && (iArr = (int[]) gVar.f2490b.get(this.f2171d)) != null) {
            for (int i3 : iArr) {
                if (i3 == handler.f2171d) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean G(e handler) {
        H7.g gVar;
        int[] iArr;
        kotlin.jvm.internal.h.g(handler, "handler");
        if (handler != this && (gVar = this.f2162C) != null && (iArr = (int[]) gVar.c.get(this.f2171d)) != null) {
            for (int i3 : iArr) {
                if (i3 == handler.f2171d) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void H(int i3) {
        int[] iArr = this.f2169a;
        if (iArr[i3] != -1) {
            return;
        }
        int i10 = 0;
        while (i10 < this.f2170b) {
            int i11 = 0;
            while (i11 < iArr.length && iArr[i11] != i10) {
                i11++;
            }
            if (i11 == iArr.length) {
                break;
            } else {
                i10++;
            }
        }
        iArr[i3] = i10;
        this.f2170b++;
    }

    public final void I(MotionEvent motionEvent, MotionEvent motionEvent2) {
        int actionMasked = motionEvent.getActionMasked();
        int[] iArr = this.c;
        d[] dVarArr = this.f2181p;
        if (actionMasked == 0 || motionEvent.getActionMasked() == 5) {
            this.f2177l = null;
            this.f2179n = 1;
            int pointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
            d dVar = new d(motionEvent.getX(motionEvent.getActionIndex()), motionEvent.getY(motionEvent.getActionIndex()), (motionEvent2.getX(motionEvent.getActionIndex()) + (motionEvent2.getRawX() - motionEvent2.getX())) - iArr[0], (motionEvent2.getY(motionEvent.getActionIndex()) + (motionEvent2.getRawY() - motionEvent2.getY())) - iArr[1], pointerId);
            dVarArr[pointerId] = dVar;
            this.f2180o++;
            c(dVar);
            l();
            i();
            j(motionEvent, motionEvent2);
            return;
        }
        if (motionEvent.getActionMasked() != 1 && motionEvent.getActionMasked() != 6) {
            if (motionEvent.getActionMasked() == 2) {
                j(motionEvent, motionEvent2);
                return;
            }
            return;
        }
        j(motionEvent, motionEvent2);
        l();
        this.f2177l = null;
        this.f2179n = 3;
        int pointerId2 = motionEvent.getPointerId(motionEvent.getActionIndex());
        d dVar2 = new d(motionEvent.getX(motionEvent.getActionIndex()), motionEvent.getY(motionEvent.getActionIndex()), (motionEvent2.getX(motionEvent.getActionIndex()) + (motionEvent2.getRawX() - motionEvent2.getX())) - iArr[0], (motionEvent2.getY(motionEvent.getActionIndex()) + (motionEvent2.getRawY() - motionEvent2.getY())) - iArr[1], pointerId2);
        dVarArr[pointerId2] = dVar2;
        c(dVar2);
        dVarArr[pointerId2] = null;
        this.f2180o--;
        i();
    }

    public void a(boolean z10) {
        if (!this.f2187v || z10) {
            int i3 = this.f2173f;
            if (i3 == 0 || i3 == 2) {
                s(4);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x002e  */
    /* JADX WARN: Code duplicated, block: B:19:0x003a  */
    /* JADX WARN: Code duplicated, block: B:21:0x003e  */
    /* JADX WARN: Code duplicated, block: B:22:0x0040  */
    /* JADX WARN: Code duplicated, block: B:23:0x0042  */
    /* JADX WARN: Code duplicated, block: B:25:0x004e  */
    /* JADX WARN: Code duplicated, block: B:27:0x0052  */
    /* JADX WARN: Code duplicated, block: B:28:0x0054  */
    public final MotionEvent b(final MotionEvent motionEvent) throws Exception {
        int actionIndex;
        int pointerCount = motionEvent.getPointerCount();
        int i3 = this.f2170b;
        int[] iArr = this.f2169a;
        if (pointerCount == i3) {
            int length = iArr.length;
            for (int i10 = 0; i10 < length; i10++) {
                int i11 = iArr[i10];
                if (i11 == -1 || i11 == i10) {
                }
            }
            return motionEvent;
        }
        int actionMasked = motionEvent.getActionMasked();
        int i12 = 2;
        if (actionMasked == 0) {
            actionIndex = motionEvent.getActionIndex();
            if (iArr[motionEvent.getPointerId(actionIndex)] != -1) {
                if (this.f2170b == 1) {
                    i12 = 0;
                } else {
                    i12 = 5;
                }
            }
        } else if (actionMasked == 1) {
            actionIndex = motionEvent.getActionIndex();
            if (iArr[motionEvent.getPointerId(actionIndex)] != -1) {
                if (this.f2170b == 1) {
                    i12 = 1;
                } else {
                    i12 = 6;
                }
            }
        } else if (actionMasked == 5) {
            actionIndex = motionEvent.getActionIndex();
            if (iArr[motionEvent.getPointerId(actionIndex)] != -1) {
                if (this.f2170b == 1) {
                    i12 = 0;
                } else {
                    i12 = 5;
                }
            }
        } else if (actionMasked != 6) {
            i12 = actionMasked;
            actionIndex = -1;
        } else {
            actionIndex = motionEvent.getActionIndex();
            if (iArr[motionEvent.getPointerId(actionIndex)] != -1) {
                if (this.f2170b == 1) {
                    i12 = 1;
                } else {
                    i12 = 6;
                }
            }
        }
        if (f2157J == null) {
            f2157J = new MotionEvent.PointerProperties[12];
            f2158K = new MotionEvent.PointerCoords[12];
        }
        for (int i13 = this.f2170b; i13 > 0; i13--) {
            MotionEvent.PointerProperties[] pointerPropertiesArr = f2157J;
            if (pointerPropertiesArr == null) {
                kotlin.jvm.internal.h.n("pointerProps");
                throw null;
            }
            int i14 = i13 - 1;
            if (pointerPropertiesArr[i14] != null) {
                break;
            }
            pointerPropertiesArr[i14] = new MotionEvent.PointerProperties();
            MotionEvent.PointerCoords[] pointerCoordsArr = f2158K;
            if (pointerCoordsArr == null) {
                kotlin.jvm.internal.h.n("pointerCoords");
                throw null;
            }
            pointerCoordsArr[i14] = new MotionEvent.PointerCoords();
        }
        float rawX = motionEvent.getRawX() - motionEvent.getX();
        float rawY = motionEvent.getRawY() - motionEvent.getY();
        motionEvent.offsetLocation(rawX, rawY);
        int pointerCount2 = motionEvent.getPointerCount();
        int i15 = i12;
        int i16 = 0;
        for (int i17 = 0; i17 < pointerCount2; i17++) {
            int pointerId = motionEvent.getPointerId(i17);
            if (iArr[pointerId] != -1) {
                MotionEvent.PointerProperties[] pointerPropertiesArr2 = f2157J;
                if (pointerPropertiesArr2 == null) {
                    kotlin.jvm.internal.h.n("pointerProps");
                    throw null;
                }
                motionEvent.getPointerProperties(i17, pointerPropertiesArr2[i16]);
                MotionEvent.PointerProperties[] pointerPropertiesArr3 = f2157J;
                if (pointerPropertiesArr3 == null) {
                    kotlin.jvm.internal.h.n("pointerProps");
                    throw null;
                }
                MotionEvent.PointerProperties pointerProperties = pointerPropertiesArr3[i16];
                kotlin.jvm.internal.h.d(pointerProperties);
                pointerProperties.id = iArr[pointerId];
                MotionEvent.PointerCoords[] pointerCoordsArr2 = f2158K;
                if (pointerCoordsArr2 == null) {
                    kotlin.jvm.internal.h.n("pointerCoords");
                    throw null;
                }
                motionEvent.getPointerCoords(i17, pointerCoordsArr2[i16]);
                if (i17 == actionIndex) {
                    i15 |= i16 << 8;
                }
                i16++;
            }
        }
        MotionEvent.PointerProperties[] pointerPropertiesArr4 = f2157J;
        if (pointerPropertiesArr4 == null) {
            kotlin.jvm.internal.h.n("pointerProps");
            throw null;
        }
        if (pointerPropertiesArr4.length != 0) {
            MotionEvent.PointerCoords[] pointerCoordsArr3 = f2158K;
            if (pointerCoordsArr3 == null) {
                kotlin.jvm.internal.h.n("pointerCoords");
                throw null;
            }
            if (pointerCoordsArr3.length != 0) {
                try {
                    long downTime = motionEvent.getDownTime();
                    long eventTime = motionEvent.getEventTime();
                    MotionEvent.PointerProperties[] pointerPropertiesArr5 = f2157J;
                    if (pointerPropertiesArr5 == null) {
                        kotlin.jvm.internal.h.n("pointerProps");
                        throw null;
                    }
                    MotionEvent.PointerCoords[] pointerCoordsArr4 = f2158K;
                    if (pointerCoordsArr4 == null) {
                        kotlin.jvm.internal.h.n("pointerCoords");
                        throw null;
                    }
                    MotionEvent motionEventObtain = MotionEvent.obtain(downTime, eventTime, i15, i16, pointerPropertiesArr5, pointerCoordsArr4, motionEvent.getMetaState(), motionEvent.getButtonState(), motionEvent.getXPrecision(), motionEvent.getYPrecision(), motionEvent.getDeviceId(), motionEvent.getEdgeFlags(), motionEvent.getSource(), motionEvent.getFlags());
                    kotlin.jvm.internal.h.f(motionEventObtain, "obtain(...)");
                    float f10 = -rawX;
                    float f11 = -rawY;
                    motionEvent.offsetLocation(f10, f11);
                    motionEventObtain.offsetLocation(f10, f11);
                    return motionEventObtain;
                } catch (IllegalArgumentException e10) {
                    throw new Exception(this, motionEvent, e10) { // from class: com.swmansion.gesturehandler.core.GestureHandler$AdaptEventException
                        /* JADX WARN: Illegal instructions before constructor call */
                        {
                            h.g(this, "handler");
                            h.g(motionEvent, "event");
                            h.g(e10, "e");
                            String strW = k.f33897a.b(this.getClass()).w();
                            int i18 = this.f2173f;
                            View view = this.f2172e;
                            g gVar = this.f2160A;
                            boolean z10 = this.j;
                            boolean z11 = this.f2166G;
                            boolean z12 = this.f2167H;
                            int i19 = this.f2170b;
                            String strC0 = p.C0(62, this.f2169a);
                            StringBuilder sbQ = c.q("\n    handler: ", i18, strW, "\n    state: ", "\n    view: ");
                            sbQ.append(view);
                            sbQ.append("\n    orchestrator: ");
                            sbQ.append(gVar);
                            sbQ.append("\n    isEnabled: ");
                            sbQ.append(z10);
                            sbQ.append("\n    isActive: ");
                            sbQ.append(z11);
                            sbQ.append("\n    isAwaiting: ");
                            sbQ.append(z12);
                            sbQ.append("\n    trackedPointersCount: ");
                            sbQ.append(i19);
                            sbQ.append("\n    trackedPointers: ");
                            sbQ.append(strC0);
                            sbQ.append("\n    while handling event: ");
                            sbQ.append(motionEvent);
                            sbQ.append("\n      ");
                            super(r.i0(sbQ.toString()), e10);
                        }
                    };
                }
            }
        }
        MotionEvent.PointerCoords[] pointerCoordsArr5 = f2158K;
        if (pointerCoordsArr5 == null) {
            kotlin.jvm.internal.h.n("pointerCoords");
            throw null;
        }
        int length2 = pointerCoordsArr5.length;
        MotionEvent.PointerProperties[] pointerPropertiesArr6 = f2157J;
        if (pointerPropertiesArr6 != null) {
            throw new IllegalStateException(d1.k(length2, pointerPropertiesArr6.length, "pointerCoords.size=", ", pointerProps.size="));
        }
        kotlin.jvm.internal.h.n("pointerProps");
        throw null;
    }

    public final void c(d dVar) {
        if (this.f2177l == null) {
            this.f2177l = Arguments.createArray();
        }
        WritableArray writableArray = this.f2177l;
        kotlin.jvm.internal.h.d(writableArray);
        writableArray.pushMap(f(dVar));
    }

    public final void d() {
        if (this.f2173f == 0) {
            s(2);
        }
    }

    public final void e() {
        int i3 = this.f2173f;
        if (i3 == 4 || i3 == 0 || i3 == 2 || this.f2167H) {
            t();
            s(3);
        }
    }

    public void g(MotionEvent motionEvent) {
        p095h3.d dVar;
        p pVar = this.f2161B;
        if (pVar != null) {
            H7.e eVar = (H7.e) pVar;
            if (this.f2171d < 0 || this.f2173f != 4) {
                return;
            }
            int i3 = 0;
            while (true) {
                if (i3 >= 9) {
                    dVar = null;
                    break;
                }
                dVar = H7.f.f2488a[i3];
                if (dVar.E().equals(getClass())) {
                    break;
                } else {
                    i3++;
                }
            }
            if (dVar == null) {
                return;
            }
            int i10 = this.k;
            if (i10 == 1) {
                androidx.core.util.e eVar2 = H7.d.f2483d;
                eVar.b(H7.f.c(this, dVar.q(this), false));
                return;
            }
            if (i10 == 2) {
                androidx.core.util.e eVar3 = H7.d.f2483d;
                H7.d dVarC = H7.f.c(this, dVar.q(this), true);
                UIManager uIManager = UIManagerHelper.getUIManager(eVar.f2486a, 2);
                kotlin.jvm.internal.h.e(uIManager, "null cannot be cast to non-null type com.facebook.react.fabric.FabricUIManager");
                ((FabricUIManager) uIManager).getEventDispatcher().dispatchEvent(dVarC);
                return;
            }
            if (i10 == 3) {
                androidx.core.util.e eVar4 = H7.d.f2483d;
                I7.b bVarQ = dVar.q(this);
                WritableMap writableMapCreateMap = Arguments.createMap();
                bVarQ.a(writableMapCreateMap);
                eVar.a("onGestureHandlerEvent", writableMapCreateMap);
                return;
            }
            if (i10 != 4) {
                return;
            }
            androidx.core.util.e eVar5 = H7.d.f2483d;
            I7.b bVarQ2 = dVar.q(this);
            WritableMap writableMapCreateMap2 = Arguments.createMap();
            bVarQ2.a(writableMapCreateMap2);
            eVar.a("onGestureHandlerEvent", writableMapCreateMap2);
        }
    }

    public void h(int i3, int i10) {
        p095h3.d dVar;
        p pVar = this.f2161B;
        if (pVar != null) {
            H7.e eVar = (H7.e) pVar;
            if (this.f2171d < 0) {
                return;
            }
            int i11 = 0;
            while (true) {
                if (i11 >= 9) {
                    dVar = null;
                    break;
                }
                dVar = H7.f.f2488a[i11];
                if (dVar.E().equals(getClass())) {
                    break;
                } else {
                    i11++;
                }
            }
            if (dVar == null) {
                return;
            }
            int i12 = this.k;
            if (i12 != 1) {
                if (i12 == 2 || i12 == 3) {
                    androidx.core.util.e eVar2 = H7.n.f2501d;
                    eVar.a("onGestureHandlerStateChange", H7.f.b(dVar.q(this), i3, i10));
                    return;
                } else {
                    if (i12 != 4) {
                        return;
                    }
                    androidx.core.util.e eVar3 = H7.n.f2501d;
                    eVar.a("onGestureHandlerStateChange", H7.f.b(dVar.q(this), i3, i10));
                    return;
                }
            }
            androidx.core.util.e eVar4 = H7.n.f2501d;
            I7.b bVarQ = dVar.q(this);
            H7.n nVar = (H7.n) H7.n.f2501d.acquire();
            if (nVar == null) {
                nVar = new H7.n();
            }
            View view = this.f2172e;
            kotlin.jvm.internal.h.d(view);
            nVar.init(UIManagerHelper.getSurfaceId(view), view.getId());
            nVar.f2502a = bVarQ;
            nVar.f2503b = i3;
            nVar.c = i10;
            eVar.b(nVar);
        }
    }

    public final void i() {
        p pVar;
        if (this.f2177l == null || (pVar = this.f2161B) == null) {
            return;
        }
        H7.e eVar = (H7.e) pVar;
        if (this.f2171d < 0) {
            return;
        }
        int i3 = this.f2173f;
        if (i3 == 2 || i3 == 4 || i3 == 0 || this.f2172e != null) {
            int i10 = this.k;
            if (i10 != 1) {
                if (i10 != 4) {
                    return;
                }
                androidx.core.util.e eVar2 = H7.o.c;
                eVar.a("onGestureHandlerEvent", H7.f.a(this));
                return;
            }
            H7.o oVar = (H7.o) H7.o.c.acquire();
            if (oVar == null) {
                oVar = new H7.o();
            }
            View view = this.f2172e;
            kotlin.jvm.internal.h.d(view);
            oVar.init(UIManagerHelper.getSurfaceId(view), view.getId());
            oVar.f2504a = H7.f.a(this);
            oVar.f2505b = this.f2184s;
            eVar.b(oVar);
        }
    }

    public final void j(MotionEvent motionEvent, MotionEvent motionEvent2) {
        this.f2177l = null;
        this.f2179n = 2;
        float rawX = motionEvent2.getRawX() - motionEvent2.getX();
        float rawY = motionEvent2.getRawY() - motionEvent2.getY();
        int pointerCount = motionEvent.getPointerCount();
        int i3 = 0;
        for (int i10 = 0; i10 < pointerCount; i10++) {
            d dVar = this.f2181p[motionEvent.getPointerId(i10)];
            if (dVar != null && (dVar.f2154b != motionEvent.getX(i10) || dVar.c != motionEvent.getY(i10))) {
                dVar.f2154b = motionEvent.getX(i10);
                dVar.c = motionEvent.getY(i10);
                float x = motionEvent2.getX(i10) + rawX;
                int[] iArr = this.c;
                dVar.f2155d = x - iArr[0];
                dVar.f2156e = (motionEvent2.getY(i10) + rawY) - iArr[1];
                c(dVar);
                i3++;
            }
        }
        if (i3 > 0) {
            l();
            i();
        }
    }

    public final void k() {
        int i3 = this.f2173f;
        if (i3 == 2 || i3 == 4) {
            s(5);
        }
    }

    public final void l() {
        this.f2178m = null;
        for (d dVar : this.f2181p) {
            if (dVar != null) {
                if (this.f2178m == null) {
                    this.f2178m = Arguments.createArray();
                }
                WritableArray writableArray = this.f2178m;
                kotlin.jvm.internal.h.d(writableArray);
                writableArray.pushMap(f(dVar));
            }
        }
    }

    public final void m() {
        int i3 = this.f2173f;
        if (i3 == 4 || i3 == 0 || i3 == 2) {
            u();
            s(1);
        }
    }

    public final float o() {
        return (this.f2185t + this.w) - this.c[0];
    }

    public final float p() {
        return (this.f2186u + this.x) - this.c[1];
    }

    public final boolean q(e other) {
        kotlin.jvm.internal.h.g(other, "other");
        int[] iArr = this.f2169a;
        int length = iArr.length;
        for (int i3 = 0; i3 < length; i3++) {
            if (iArr[i3] != -1 && other.f2169a[i3] != -1) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:70:0x0101  */
    /* JADX WARN: Code duplicated, block: B:94:0x014c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:95:0x014d A[RETURN] */
    public final boolean r(float f10, float f11, View view) {
        SvgView svgView;
        boolean z10;
        float f12;
        kotlin.jvm.internal.h.d(view);
        boolean z11 = view instanceof VirtualView;
        if (!z11 && !(view instanceof SvgView)) {
            float width = view.getWidth();
            float height = view.getHeight();
            float[] fArr = this.f2183r;
            float f13 = CropImageView.DEFAULT_ASPECT_RATIO;
            if (fArr != null) {
                float f14 = fArr[0];
                float f15 = fArr[1];
                float f16 = fArr[2];
                float f17 = fArr[3];
                float f18 = !Float.isNaN(f14) ? CropImageView.DEFAULT_ASPECT_RATIO - f14 : 0.0f;
                if (!Float.isNaN(f15)) {
                    f13 = CropImageView.DEFAULT_ASPECT_RATIO - f15;
                }
                if (!Float.isNaN(f16)) {
                    width += f16;
                }
                if (!Float.isNaN(f17)) {
                    height += f17;
                }
                float f19 = fArr[4];
                float f20 = fArr[5];
                if (!Float.isNaN(f19)) {
                    if (Float.isNaN(f14)) {
                        f18 = width - f19;
                    } else if (Float.isNaN(f16)) {
                        width = f19 + f18;
                    }
                }
                if (!Float.isNaN(f20)) {
                    if (Float.isNaN(f15)) {
                        f13 = height - f20;
                    } else if (Float.isNaN(f17)) {
                        height = f20 + f13;
                    }
                }
                f12 = f13;
                f13 = f18;
            } else {
                f12 = 0.0f;
            }
            if (f13 > f10 || f10 > width || f12 > f11 || f11 > height) {
                return false;
            }
            return true;
        }
        if (z11) {
            svgView = ((VirtualView) view).getSvgView();
            kotlin.jvm.internal.h.d(svgView);
        } else {
            svgView = (SvgView) view;
        }
        while (true) {
            ViewParent parent = svgView.getParent();
            kotlin.jvm.internal.h.f(parent, "getParent(...)");
            if (!(parent instanceof VirtualView) && !(parent instanceof SvgView)) {
                break;
            }
            if (svgView.getParent() instanceof VirtualView) {
                ViewParent parent2 = svgView.getParent();
                kotlin.jvm.internal.h.e(parent2, "null cannot be cast to non-null type com.horcrux.svg.VirtualView");
                svgView = ((VirtualView) parent2).getSvgView();
                kotlin.jvm.internal.h.d(svgView);
            } else {
                ViewParent parent3 = svgView.getParent();
                kotlin.jvm.internal.h.e(parent3, "null cannot be cast to non-null type com.horcrux.svg.SvgView");
                svgView = (SvgView) parent3;
            }
        }
        int[] iArr = {0, 0};
        int[] iArr2 = {0, 0};
        view.getLocationOnScreen(iArr);
        svgView.getLocationOnScreen(iArr2);
        int iReactTagForTouch = svgView.reactTagForTouch((iArr[0] + f10) - iArr2[0], (iArr[1] + f11) - iArr2[1]);
        boolean z12 = view.getId() == iReactTagForTouch;
        double width2 = view.getWidth();
        double d10 = f10;
        if (0.0d > d10 || d10 > width2) {
            z10 = false;
        } else {
            double height2 = view.getHeight();
            double d11 = f11;
            if (0.0d > d11 || d11 > height2) {
                z10 = false;
            } else {
                z10 = true;
            }
        }
        if (!(view instanceof SvgView)) {
            if (z12 && z10) {
                return true;
            }
            return false;
        }
        int i3 = 0;
        kotlin.sequences.q qVarA0 = kotlin.sequences.m.a0(new C0878i0((ViewGroup) view, i3), new F7.c(i3));
        Integer numValueOf = Integer.valueOf(iReactTagForTouch);
        Iterator it = qVarA0.iterator();
        int i10 = 0;
        while (true) {
            if (!it.hasNext()) {
                i10 = -1;
                break;
            }
            Object next = it.next();
            if (i10 < 0) {
                kotlin.collections.t.g0();
                throw null;
            }
            if (numValueOf.equals(next)) {
                break;
            }
            i10++;
        }
        boolean z13 = i10 >= 0;
        if ((z12 || z13) && z10) {
            return true;
        }
        return false;
    }

    public final void s(int i3) {
        UiThreadUtil.assertOnUiThread();
        if (this.f2173f == i3) {
            return;
        }
        if (this.f2180o > 0 && (i3 == 5 || i3 == 3 || i3 == 1)) {
            this.f2179n = 4;
            this.f2177l = null;
            l();
            d[] dVarArr = this.f2181p;
            for (d dVar : dVarArr) {
                if (dVar != null) {
                    c(dVar);
                }
            }
            this.f2180o = 0;
            kotlin.collections.p.p0(0, dVarArr.length, null, dVarArr);
            i();
        }
        int i10 = this.f2173f;
        this.f2173f = i3;
        if (i3 == 4) {
            short s10 = f2159L;
            f2159L = (short) (s10 + 1);
            this.f2184s = s10;
        }
        g gVar = this.f2160A;
        kotlin.jvm.internal.h.d(gVar);
        gVar.f2203i++;
        PointF pointF = g.f2191l;
        if (p206q2.a.g(i3)) {
            for (e eVar : kotlin.collections.s.e1(gVar.f2199e)) {
                if (p206q2.a.i(eVar, this) && gVar.f2201g.contains(Integer.valueOf(eVar.f2171d))) {
                    if (i3 == 5) {
                        eVar.e();
                        if (eVar.f2173f == 5) {
                            eVar.h(3, 2);
                        }
                        eVar.f2167H = false;
                    } else {
                        gVar.i(eVar);
                    }
                }
            }
            gVar.a();
        }
        if (i3 == 4) {
            gVar.i(this);
        } else if (i10 == 4 || i10 == 5) {
            if (this.f2166G) {
                h(i3, i10);
            } else if (i10 == 4 && (i3 == 3 || i3 == 1)) {
                h(i3, 2);
            }
        } else if (i10 != 0 || i3 != 3) {
            h(i3, i10);
        }
        int i11 = gVar.f2203i - 1;
        gVar.f2203i = i11;
        if (gVar.f2202h || i11 != 0) {
            gVar.j = true;
        } else {
            gVar.b();
        }
        z();
    }

    public final String toString() {
        String simpleName;
        View view = this.f2172e;
        if (view == null) {
            simpleName = null;
        } else {
            kotlin.jvm.internal.h.d(view);
            simpleName = view.getClass().getSimpleName();
        }
        return getClass().getSimpleName() + "@[" + this.f2171d + "]:" + simpleName;
    }

    public abstract void v(MotionEvent motionEvent, MotionEvent motionEvent2);

    public void w(MotionEvent motionEvent, MotionEvent sourceEvent) {
        kotlin.jvm.internal.h.g(sourceEvent, "sourceEvent");
    }

    public void B() {
    }

    public void t() {
    }

    public void u() {
    }

    public void x() {
    }

    public void y() {
    }

    public void z() {
    }
}
