package H7;

import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.compose.runtime.snapshots.B;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.common.ReactConstants;
import com.facebook.react.uimanager.RootView;
import com.facebook.react.uimanager.ThemedReactContext;
import com.swmansion.gesturehandler.core.GestureHandler$AdaptEventException;
import com.swmansion.gesturehandler.react.RNGestureHandlerModule;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.ListIterator;
import kotlin.collections.s;
import kotlin.collections.x;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ReactContext f2494a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final G7.g f2495b;
    public final j c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ViewGroup f2496d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f2497e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f2498f;

    public k(ReactContext reactContext, l lVar) {
        this.f2494a = reactContext;
        UiThreadUtil.assertOnUiThread();
        int id2 = lVar.getId();
        NativeModule nativeModule = reactContext.getNativeModule((Class<NativeModule>) RNGestureHandlerModule.class);
        kotlin.jvm.internal.h.d(nativeModule);
        RNGestureHandlerModule rNGestureHandlerModule = (RNGestureHandlerModule) nativeModule;
        i registry = rNGestureHandlerModule.getRegistry();
        UiThreadUtil.assertOnUiThread();
        ViewParent parent = lVar;
        while (parent != null && !(parent instanceof RootView)) {
            parent = parent.getParent();
        }
        if (parent == null) {
            throw new IllegalStateException(("View " + lVar + " has not been mounted under ReactRootView").toString());
        }
        ViewGroup viewGroup = (ViewGroup) parent;
        this.f2496d = viewGroup;
        Log.i(ReactConstants.TAG, "[GESTURE HANDLER] Initialize gesture handler for root view " + viewGroup);
        G7.g gVar = new G7.g(lVar, registry, new com.facebook.imagepipeline.cache.g(3));
        gVar.c = 0.1f;
        this.f2495b = gVar;
        j jVar = new j(this, -id2);
        this.c = jVar;
        registry.f(jVar);
        registry.a(jVar.f2171d, id2, 3);
        rNGestureHandlerModule.registerRootHelper(this);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:16:0x0068  */
    /* JADX WARN: Code duplicated, block: B:22:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:99:0x01db  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v5, types: [int] */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r14v7 */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r17v1 */
    /* JADX WARN: Type inference failed for: r17v2 */
    /* JADX WARN: Type inference failed for: r8v8, types: [boolean] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final boolean a(MotionEvent motionEvent) {
        char c;
        int i3;
        boolean z10;
        ?? r17;
        this.f2498f = true;
        G7.g gVar = this.f2495b;
        kotlin.jvm.internal.h.d(gVar);
        l lVar = gVar.f2196a;
        ArrayList arrayList = gVar.f2200f;
        ArrayList arrayList2 = gVar.f2198d;
        gVar.f2202h = true;
        int actionMasked = motionEvent.getActionMasked();
        char c10 = 7;
        int i10 = 5;
        int i11 = 3;
        boolean z11 = false;
        if (actionMasked != 0) {
            if (actionMasked == 3) {
                Iterator it = s.e1(s.t0(gVar.f2199e)).iterator();
                while (it.hasNext()) {
                    ((G7.e) it.next()).e();
                }
                arrayList.clear();
                arrayList.addAll(arrayList2);
                Iterator it2 = s.t0(arrayList2).iterator();
                while (true) {
                    ListIterator listIterator = (ListIterator) ((B) it2).f10897b;
                    if (!listIterator.hasPrevious()) {
                        break;
                    }
                    ((G7.e) listIterator.previous()).e();
                }
            } else if (actionMasked == 5 || actionMasked == 7) {
                int actionIndex = motionEvent.getActionIndex();
                int pointerId = motionEvent.getPointerId(actionIndex);
                float[] fArr = G7.g.f2194o;
                fArr[0] = motionEvent.getX(actionIndex);
                fArr[1] = motionEvent.getY(actionIndex);
                gVar.h(lVar, fArr, pointerId, motionEvent);
                gVar.c(lVar, fArr, pointerId, motionEvent);
            }
        } else {
            int actionIndex2 = motionEvent.getActionIndex();
            int pointerId2 = motionEvent.getPointerId(actionIndex2);
            float[] fArr2 = G7.g.f2194o;
            fArr2[0] = motionEvent.getX(actionIndex2);
            fArr2[1] = motionEvent.getY(actionIndex2);
            gVar.h(lVar, fArr2, pointerId2, motionEvent);
            gVar.c(lVar, fArr2, pointerId2, motionEvent);
        }
        arrayList.clear();
        arrayList.addAll(arrayList2);
        x.k0(arrayList, G7.g.f2195p);
        Iterator it3 = arrayList.iterator();
        kotlin.jvm.internal.h.f(it3, "iterator(...)");
        while (it3.hasNext()) {
            G7.e eVar = (G7.e) it3.next();
            View view = eVar.f2172e;
            int[] iArr = eVar.f2169a;
            if (view != null) {
                if (view != lVar) {
                    ViewParent parent = view.getParent();
                    while (parent != null && parent != lVar) {
                        parent = parent.getParent();
                    }
                    if (parent != lVar) {
                        c = c10;
                        eVar.e();
                    }
                }
                if (!eVar.j || (i3 = eVar.f2173f) == 1 || i3 == i11 || i3 == i10 || iArr[motionEvent.getPointerId(motionEvent.getActionIndex())] == -1) {
                    c = c10;
                } else {
                    int actionMasked2 = motionEvent.getActionMasked();
                    View view2 = eVar.f2172e;
                    MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
                    kotlin.jvm.internal.h.f(motionEventObtain, "obtain(...)");
                    gVar.f(view2, motionEventObtain);
                    if (eVar.f2182q && eVar.f2173f != 0) {
                        eVar.I(motionEventObtain, motionEvent);
                    }
                    ?? r14 = 2;
                    if (eVar.f2167H && actionMasked2 == 2) {
                        c = c10;
                    } else {
                        int i12 = eVar.f2173f;
                        if (i12 == 0) {
                            z10 = true;
                            r17 = z11;
                        } else {
                            z10 = z11;
                            r17 = z10;
                        }
                        if (!eVar.j || i12 == i11 || i12 == 1 || i12 == i10 || eVar.f2170b < 1) {
                            c = 7;
                        } else {
                            try {
                                MotionEvent[] motionEventArr = {eVar.b(motionEventObtain), eVar.b(motionEvent)};
                                MotionEvent motionEvent2 = motionEventArr[r17];
                                MotionEvent motionEvent3 = motionEventArr[1];
                                eVar.f2174g = motionEvent2.getX();
                                eVar.f2175h = motionEvent2.getY();
                                eVar.f2188y = motionEvent2.getPointerCount();
                                boolean zR = eVar.r(eVar.f2174g, eVar.f2175h, eVar.f2172e);
                                eVar.f2176i = zR;
                                if (!eVar.f2189z || zR) {
                                    eVar.f2185t = kotlin.reflect.full.a.y(motionEvent2, true);
                                    eVar.f2186u = kotlin.reflect.full.a.z(motionEvent2, true);
                                    eVar.w = motionEvent2.getRawX() - motionEvent2.getX();
                                    eVar.x = motionEvent2.getRawY() - motionEvent2.getY();
                                    if (motionEvent.getAction() == 0 || motionEvent.getAction() == 9 || motionEvent.getAction() == 7) {
                                        int toolType = motionEvent.getToolType(motionEvent.getActionIndex());
                                        if (toolType == 1) {
                                            i11 = 3;
                                            r14 = r17;
                                        } else if (toolType != 2) {
                                            i11 = 3;
                                            if (toolType != 3) {
                                                r14 = 3;
                                            }
                                        } else {
                                            i11 = 3;
                                            r14 = 1;
                                        }
                                        eVar.f2163D = r14;
                                    } else {
                                        i11 = 3;
                                    }
                                    if (motionEvent.getAction() != 9) {
                                        c = 7;
                                        if (motionEvent.getAction() != 7 && motionEvent.getAction() != 10) {
                                            eVar.v(motionEvent2, motionEvent3);
                                        }
                                        if (!motionEvent2.equals(motionEventObtain)) {
                                            motionEvent2.recycle();
                                        }
                                        if (!kotlin.jvm.internal.h.b(motionEvent3, motionEvent)) {
                                            motionEvent3.recycle();
                                        }
                                    } else {
                                        c = 7;
                                    }
                                    eVar.w(motionEvent2, motionEvent3);
                                    if (!motionEvent2.equals(motionEventObtain)) {
                                        motionEvent2.recycle();
                                    }
                                    if (!kotlin.jvm.internal.h.b(motionEvent3, motionEvent)) {
                                        motionEvent3.recycle();
                                    }
                                } else {
                                    int i13 = eVar.f2173f;
                                    if (i13 == 4) {
                                        eVar.e();
                                    } else if (i13 == 2) {
                                        eVar.m();
                                    }
                                    c = 7;
                                    i11 = 3;
                                }
                            } catch (GestureHandler$AdaptEventException unused) {
                                c = 7;
                                eVar.m();
                            }
                        }
                        if (eVar.f2166G) {
                            if (eVar.f2168I) {
                                eVar.f2168I = r17;
                                eVar.B();
                            }
                            eVar.g(motionEventObtain);
                        }
                        if (eVar.f2182q && z10) {
                            eVar.I(motionEventObtain, motionEvent);
                        }
                        if (actionMasked2 == 1 || actionMasked2 == 6 || actionMasked2 == 10) {
                            int pointerId3 = motionEventObtain.getPointerId(motionEventObtain.getActionIndex());
                            if (iArr[pointerId3] != -1) {
                                iArr[pointerId3] = -1;
                                eVar.f2170b--;
                            }
                        }
                    }
                    motionEventObtain.recycle();
                }
            } else {
                c = c10;
                eVar.e();
            }
            c10 = c;
            i10 = 5;
            z11 = false;
        }
        boolean z12 = z11;
        gVar.f2202h = z12;
        if (gVar.j && gVar.f2203i == 0) {
            gVar.b();
        }
        this.f2498f = z12;
        return this.f2497e;
    }

    public final void b() {
        Log.i(ReactConstants.TAG, "[GESTURE HANDLER] Tearing down gesture handler registered for root view " + this.f2496d);
        NativeModule nativeModule = ((ThemedReactContext) this.f2494a).getReactApplicationContext().getNativeModule((Class<NativeModule>) RNGestureHandlerModule.class);
        kotlin.jvm.internal.h.d(nativeModule);
        RNGestureHandlerModule rNGestureHandlerModule = (RNGestureHandlerModule) nativeModule;
        i registry = rNGestureHandlerModule.getRegistry();
        j jVar = this.c;
        kotlin.jvm.internal.h.d(jVar);
        registry.c(jVar.f2171d);
        rNGestureHandlerModule.unregisterRootHelper(this);
    }
}
