package Q7;

import N7.m;
import android.os.Build;
import android.view.View;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import androidx.core.view.A0;
import androidx.core.view.B;
import androidx.core.view.B0;
import androidx.core.view.I0;
import androidx.core.view.L0;
import androidx.core.view.x0;
import androidx.core.view.y0;
import androidx.core.view.z0;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.PixelUtil;
import com.facebook.react.uimanager.StateWrapper;
import com.facebook.react.uimanager.ViewProps;
import com.facebook.react.views.view.ReactViewGroup;
import com.swmansion.rnscreens.safearea.InsetType;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c extends ReactViewGroup implements B, ViewTreeObserver.OnPreDrawListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public WeakReference f4286a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public a f4287b;
    public a c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f4288d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public StateWrapper f4289e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public R7.a f4290f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public InsetType f4291g;

    public final p093h0.c b(p093h0.c cVar) {
        R7.a aVar = this.f4290f;
        return p093h0.c.b(aVar != null ? aVar.f4553a : false ? 0 : cVar.f30715a, aVar != null ? aVar.f4554b : false ? 0 : cVar.f30716b, aVar != null ? aVar.c : false ? 0 : cVar.c, aVar != null ? aVar.f4555d : false ? 0 : cVar.f30717d);
    }

    public final void c() {
        boolean zContainsInterface = this.f4291g.containsInterface();
        a i3 = a.f4282e;
        a i10 = zContainsInterface ? this.f4287b : i3;
        if (this.f4291g.containsSystem()) {
            i3 = this.c;
        }
        h.g(i10, "i1");
        h.g(i3, "i2");
        float fMax = Math.max(i10.f4283a, i3.f4283a);
        float fMax2 = Math.max(i10.f4284b, i3.f4284b);
        float fMax3 = Math.max(i10.c, i3.c);
        float fMax4 = Math.max(i10.f4285d, i3.f4285d);
        StateWrapper stateWrapper = getStateWrapper();
        if (stateWrapper != null) {
            WritableMap writableMapCreateMap = Arguments.createMap();
            writableMapCreateMap.putDouble(ViewProps.LEFT, PixelUtil.toDIPFromPixel(fMax));
            writableMapCreateMap.putDouble(ViewProps.TOP, PixelUtil.toDIPFromPixel(fMax2));
            writableMapCreateMap.putDouble(ViewProps.RIGHT, PixelUtil.toDIPFromPixel(fMax3));
            writableMapCreateMap.putDouble(ViewProps.BOTTOM, PixelUtil.toDIPFromPixel(fMax4));
            WritableMap writableMapCreateMap2 = Arguments.createMap();
            writableMapCreateMap2.putMap("insets", writableMapCreateMap);
            stateWrapper.updateState(writableMapCreateMap2);
        }
    }

    public final StateWrapper getStateWrapper() {
        return this.f4289e;
    }

    @Override // androidx.core.view.B
    public final L0 onApplyWindowInsets(View view, L0 l3) {
        B0 y0Var;
        h.g(view, "view");
        I0 i3 = l3.f12715a;
        p093h0.c cVarG = i3.g(647);
        h.f(cVarG, "getInsets(...)");
        if (!cVarG.equals(this.c)) {
            this.c = new a(cVarG.f30715a, cVarG.f30716b, cVarG.c, cVarG.f30717d);
            if (this.f4291g.containsSystem()) {
                this.f4288d = true;
            }
        }
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 34) {
            y0Var = new A0(l3);
        } else if (i10 >= 30) {
            y0Var = new z0(l3);
        } else {
            y0Var = i10 >= 29 ? new y0(l3) : new x0(l3);
        }
        if (this.f4291g.containsSystem()) {
            p093h0.c cVarG2 = i3.g(519);
            h.f(cVarG2, "getInsets(...)");
            y0Var.c(519, b(cVarG2));
            p093h0.c cVarG3 = i3.g(128);
            h.f(cVarG3, "getInsets(...)");
            y0Var.c(128, b(cVarG3));
        }
        L0 l0B = y0Var.b();
        h.f(l0B, "build(...)");
        return l0B;
    }

    @Override // com.facebook.react.views.view.ReactViewGroup, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        getViewTreeObserver().addOnPreDrawListener(this);
        ViewParent parent = getParent();
        while (parent != null && !(parent instanceof b)) {
            parent = parent.getParent();
        }
        b bVar = parent instanceof b ? (b) parent : null;
        if (bVar == null) {
            super.onAttachedToWindow();
            return;
        }
        m mVar = (m) bVar;
        mVar.setOnInterfaceInsetsChangeListener(this);
        this.f4286a = new WeakReference(bVar);
        this.f4287b = mVar.getInterfaceInsets();
        c();
        super.onAttachedToWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        b bVar = (b) this.f4286a.get();
        if (bVar != null) {
            m mVar = (m) bVar;
            if (h.b(mVar.k, this)) {
                mVar.k = null;
                mVar.f3782d.removeOnLayoutChangeListener(mVar);
            }
        }
        getViewTreeObserver().removeOnPreDrawListener(this);
        super.onDetachedFromWindow();
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        boolean z10 = false;
        if (this.f4288d) {
            this.f4288d = false;
            c();
            z10 = true;
        }
        if (z10) {
            requestLayout();
        }
        return !z10;
    }

    public final void setEdges(R7.a edges) {
        h.g(edges, "edges");
        this.f4290f = edges;
        requestApplyInsets();
        this.f4288d = true;
    }

    public final void setInsetType(InsetType insetType) {
        h.g(insetType, "insetType");
        this.f4291g = insetType;
        requestApplyInsets();
        this.f4288d = true;
    }

    public final void setStateWrapper(StateWrapper stateWrapper) {
        this.f4289e = stateWrapper;
    }
}
