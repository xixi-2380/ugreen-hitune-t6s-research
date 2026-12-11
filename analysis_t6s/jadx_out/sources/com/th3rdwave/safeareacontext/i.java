package com.th3rdwave.safeareacontext;

import D4.t;
import android.util.Log;
import android.view.View;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.StateWrapper;
import com.facebook.react.uimanager.UIManagerHelper;
import com.facebook.react.uimanager.UIManagerModule;
import com.facebook.react.views.view.ReactViewGroup;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.Ref$BooleanRef;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class i extends ReactViewGroup implements ViewTreeObserver.OnPreDrawListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public SafeAreaViewMode f26803a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public a f26804b;
    public j c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public View f26805d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public StateWrapper f26806e;

    public final void b() {
        a aVar = this.f26804b;
        if (aVar != null) {
            j jVar = this.c;
            if (jVar == null) {
                SafeAreaViewEdgeModes safeAreaViewEdgeModes = SafeAreaViewEdgeModes.ADDITIVE;
                jVar = new j(safeAreaViewEdgeModes, safeAreaViewEdgeModes, safeAreaViewEdgeModes, safeAreaViewEdgeModes);
            }
            StateWrapper stateWrapper = getStateWrapper();
            if (stateWrapper != null) {
                WritableMap writableMapCreateMap = Arguments.createMap();
                writableMapCreateMap.putMap("insets", com.bumptech.glide.e.r(aVar));
                stateWrapper.updateState(writableMapCreateMap);
                return;
            }
            k kVar = new k(aVar, this.f26803a, jVar);
            ReactContext reactContext = UIManagerHelper.getReactContext(this);
            UIManagerModule uIManagerModule = (UIManagerModule) reactContext.getNativeModule(UIManagerModule.class);
            if (uIManagerModule != null) {
                uIManagerModule.setViewLocalData(getId(), kVar);
                reactContext.runOnNativeModulesQueueThread(new com.facebook.react.packagerconnection.a(uIManagerModule, 20));
                Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
                ReentrantLock reentrantLock = new ReentrantLock();
                Condition conditionNewCondition = reentrantLock.newCondition();
                long jNanoTime = System.nanoTime();
                UIManagerHelper.getReactContext(this).runOnNativeModulesQueueThread(new t(16, reentrantLock, ref$BooleanRef, conditionNewCondition));
                reentrantLock.lock();
                long jNanoTime2 = 0;
                while (!ref$BooleanRef.element && jNanoTime2 < 500000000) {
                    try {
                        try {
                            conditionNewCondition.awaitNanos(500000000L);
                        } catch (InterruptedException unused) {
                            ref$BooleanRef.element = true;
                        }
                        jNanoTime2 += System.nanoTime() - jNanoTime;
                    } catch (Throwable th) {
                        reentrantLock.unlock();
                        throw th;
                    }
                }
                reentrantLock.unlock();
                if (jNanoTime2 >= 500000000) {
                    Log.w("SafeAreaView", "Timed out waiting for layout.");
                }
            }
        }
    }

    public final StateWrapper getStateWrapper() {
        return this.f26806e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.facebook.react.views.view.ReactViewGroup, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        View view;
        a aVarB;
        super.onAttachedToWindow();
        ViewParent parent = getParent();
        while (true) {
            if (parent == 0) {
                view = this;
                break;
            } else {
                if (parent instanceof e) {
                    view = (View) parent;
                    break;
                }
                parent = parent.getParent();
            }
        }
        this.f26805d = view;
        ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
        if (viewTreeObserver != null) {
            viewTreeObserver.addOnPreDrawListener(this);
        }
        View view2 = this.f26805d;
        if (view2 == null || (aVarB = h.b(view2)) == null || kotlin.jvm.internal.h.b(this.f26804b, aVarB)) {
            return;
        }
        this.f26804b = aVarB;
        b();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        ViewTreeObserver viewTreeObserver;
        super.onDetachedFromWindow();
        View view = this.f26805d;
        if (view != null && (viewTreeObserver = view.getViewTreeObserver()) != null) {
            viewTreeObserver.removeOnPreDrawListener(this);
        }
        this.f26805d = null;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        a aVarB;
        View view = this.f26805d;
        boolean z10 = false;
        if (view != null && (aVarB = h.b(view)) != null && !kotlin.jvm.internal.h.b(this.f26804b, aVarB)) {
            this.f26804b = aVarB;
            b();
            z10 = true;
        }
        if (z10) {
            requestLayout();
        }
        return !z10;
    }

    public final void setEdges(j edges) {
        kotlin.jvm.internal.h.g(edges, "edges");
        this.c = edges;
        b();
    }

    public final void setMode(SafeAreaViewMode mode) {
        kotlin.jvm.internal.h.g(mode, "mode");
        this.f26803a = mode;
        b();
    }

    public final void setStateWrapper(StateWrapper stateWrapper) {
        this.f26806e = stateWrapper;
    }
}
