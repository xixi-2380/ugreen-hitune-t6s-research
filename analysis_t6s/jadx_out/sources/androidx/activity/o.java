package androidx.activity;

import android.annotation.SuppressLint;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Trace;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.window.OnBackInvokedDispatcher;
import androidx.core.view.C0893q;
import androidx.core.view.InterfaceC0889o;
import androidx.core.view.InterfaceC0897u;
import androidx.p011lifecycle.AbstractC0960s;
import androidx.p011lifecycle.InterfaceC0956n;
import androidx.p011lifecycle.InterfaceC0966y;
import androidx.p011lifecycle.Lifecycle$Event;
import androidx.p011lifecycle.Lifecycle$State;
import androidx.p011lifecycle.X;
import androidx.p011lifecycle.Z;
import androidx.p011lifecycle.g0;
import androidx.p011lifecycle.j0;
import androidx.p011lifecycle.k0;
import androidx.p011lifecycle.n0;
import androidx.p011lifecycle.o0;
import com.ugreen.iot.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class o extends p055e0.h implements androidx.activity.contextaware.a, o0, InterfaceC0956n, androidx.p012savedstate.h, H, androidx.activity.result.l, p069f0.c, p069f0.d, p055e0.m, p055e0.n, InterfaceC0889o, x {
    private static final String ACTIVITY_RESULT_TAG = "android:support:activity-result";
    private static final C0305h Companion = new C0305h();
    private n0 _viewModelStore;
    private final androidx.activity.result.k activityResultRegistry;
    private int contentLayoutId;
    private final androidx.activity.contextaware.b contextAwareHelper = new androidx.activity.contextaware.b();
    private final Lazy defaultViewModelProviderFactory$delegate;
    private boolean dispatchingOnMultiWindowModeChanged;
    private boolean dispatchingOnPictureInPictureModeChanged;
    private final Lazy fullyDrawnReporter$delegate;
    private final androidx.core.view.r menuHostHelper;
    private final AtomicInteger nextLocalRequestCode;
    private final Lazy onBackPressedDispatcher$delegate;
    private final CopyOnWriteArrayList<androidx.core.util.a> onConfigurationChangedListeners;
    private final CopyOnWriteArrayList<androidx.core.util.a> onMultiWindowModeChangedListeners;
    private final CopyOnWriteArrayList<androidx.core.util.a> onNewIntentListeners;
    private final CopyOnWriteArrayList<androidx.core.util.a> onPictureInPictureModeChangedListeners;
    private final CopyOnWriteArrayList<androidx.core.util.a> onTrimMemoryListeners;
    private final CopyOnWriteArrayList<Runnable> onUserLeaveHintListeners;
    private final InterfaceExecutorC0307j reportFullyDrawnExecutor;
    private final androidx.p012savedstate.g savedStateRegistryController;

    public o() {
        final androidx.fragment.app.M m2 = (androidx.fragment.app.M) this;
        this.menuHostHelper = new androidx.core.view.r(new RunnableC0310m(m2, 1));
        androidx.p012savedstate.g gVar = new androidx.p012savedstate.g(this);
        this.savedStateRegistryController = gVar;
        this.reportFullyDrawnExecutor = new ViewTreeObserverOnDrawListenerC0308k(m2);
        this.fullyDrawnReporter$delegate = kotlin.d.b(new p051dc.a() { // from class: androidx.activity.ComponentActivity$fullyDrawnReporter$2
            {
                super(0);
            }

            @Override // p051dc.a
            public final w invoke() {
                InterfaceExecutorC0307j interfaceExecutorC0307j = this.this$0.reportFullyDrawnExecutor;
                final o oVar = this.this$0;
                return new w(interfaceExecutorC0307j, new p051dc.a() { // from class: androidx.activity.ComponentActivity$fullyDrawnReporter$2.1
                    {
                        super(0);
                    }

                    @Override // p051dc.a
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m1invoke();
                        return kotlin.m.f33901a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m1invoke() {
                        oVar.reportFullyDrawn();
                    }
                });
            }
        });
        this.nextLocalRequestCode = new AtomicInteger();
        this.activityResultRegistry = new C0309l(m2);
        this.onConfigurationChangedListeners = new CopyOnWriteArrayList<>();
        this.onTrimMemoryListeners = new CopyOnWriteArrayList<>();
        this.onNewIntentListeners = new CopyOnWriteArrayList<>();
        this.onMultiWindowModeChangedListeners = new CopyOnWriteArrayList<>();
        this.onPictureInPictureModeChangedListeners = new CopyOnWriteArrayList<>();
        this.onUserLeaveHintListeners = new CopyOnWriteArrayList<>();
        if (getLifecycle() == null) {
            throw new IllegalStateException("getLifecycle() returned null in ComponentActivity's constructor. Please make sure you are lazily constructing your Lifecycle in the first call to getLifecycle() rather than relying on field initialization.");
        }
        final int i3 = 0;
        getLifecycle().a(new InterfaceC0966y() { // from class: androidx.activity.d
            @Override // androidx.p011lifecycle.InterfaceC0966y
            public final void onStateChanged(androidx.p011lifecycle.C c, Lifecycle$Event lifecycle$Event) {
                Window window;
                View viewPeekDecorView;
                switch (i3) {
                    case 0:
                        if (lifecycle$Event == Lifecycle$Event.ON_STOP && (window = m2.getWindow()) != null && (viewPeekDecorView = window.peekDecorView()) != null) {
                            viewPeekDecorView.cancelPendingInputEvents();
                            break;
                        }
                        break;
                    default:
                        o.b(m2, c, lifecycle$Event);
                        break;
                }
            }
        });
        final int i10 = 1;
        getLifecycle().a(new InterfaceC0966y() { // from class: androidx.activity.d
            @Override // androidx.p011lifecycle.InterfaceC0966y
            public final void onStateChanged(androidx.p011lifecycle.C c, Lifecycle$Event lifecycle$Event) {
                Window window;
                View viewPeekDecorView;
                switch (i10) {
                    case 0:
                        if (lifecycle$Event == Lifecycle$Event.ON_STOP && (window = m2.getWindow()) != null && (viewPeekDecorView = window.peekDecorView()) != null) {
                            viewPeekDecorView.cancelPendingInputEvents();
                            break;
                        }
                        break;
                    default:
                        o.b(m2, c, lifecycle$Event);
                        break;
                }
            }
        });
        getLifecycle().a(new androidx.p012savedstate.b(m2, i10));
        gVar.a();
        androidx.p011lifecycle.A.d(this);
        getSavedStateRegistry().c(ACTIVITY_RESULT_TAG, new androidx.p012savedstate.e() { // from class: androidx.activity.e
            @Override // androidx.p012savedstate.e
            public final Bundle saveState() {
                return o.c(m2);
            }
        });
        addOnContextAvailableListener(new androidx.activity.contextaware.d() { // from class: androidx.activity.f
            @Override // androidx.activity.contextaware.d
            public final void a(o oVar) {
                o.a(m2, oVar);
            }
        });
        this.defaultViewModelProviderFactory$delegate = kotlin.d.b(new p051dc.a() { // from class: androidx.activity.ComponentActivity$defaultViewModelProviderFactory$2
            {
                super(0);
            }

            @Override // p051dc.a
            public final g0 invoke() {
                Application application = this.this$0.getApplication();
                o oVar = this.this$0;
                return new g0(application, oVar, oVar.getIntent() != null ? this.this$0.getIntent().getExtras() : null);
            }
        });
        this.onBackPressedDispatcher$delegate = kotlin.d.b(new ComponentActivity$onBackPressedDispatcher$2(this));
    }

    public static void a(androidx.fragment.app.M m2, Context it) {
        kotlin.jvm.internal.h.g(it, "it");
        Bundle bundleA = m2.getSavedStateRegistry().a(ACTIVITY_RESULT_TAG);
        if (bundleA != null) {
            androidx.activity.result.k kVar = ((o) m2).activityResultRegistry;
            LinkedHashMap linkedHashMap = kVar.f7496b;
            LinkedHashMap linkedHashMap2 = kVar.f7495a;
            Bundle bundle = kVar.f7500g;
            ArrayList<Integer> integerArrayList = bundleA.getIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS");
            ArrayList<String> stringArrayList = bundleA.getStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS");
            if (stringArrayList == null || integerArrayList == null) {
                return;
            }
            ArrayList<String> stringArrayList2 = bundleA.getStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS");
            if (stringArrayList2 != null) {
                kVar.f7497d.addAll(stringArrayList2);
            }
            Bundle bundle2 = bundleA.getBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT");
            if (bundle2 != null) {
                bundle.putAll(bundle2);
            }
            int size = stringArrayList.size();
            for (int i3 = 0; i3 < size; i3++) {
                String str = stringArrayList.get(i3);
                if (linkedHashMap.containsKey(str)) {
                    Integer num = (Integer) linkedHashMap.remove(str);
                    if (!bundle.containsKey(str)) {
                        kotlin.jvm.internal.n.c(linkedHashMap2).remove(num);
                    }
                }
                Integer num2 = integerArrayList.get(i3);
                kotlin.jvm.internal.h.f(num2, "rcs[i]");
                int iIntValue = num2.intValue();
                String str2 = stringArrayList.get(i3);
                kotlin.jvm.internal.h.f(str2, "keys[i]");
                String str3 = str2;
                linkedHashMap2.put(Integer.valueOf(iIntValue), str3);
                kVar.f7496b.put(str3, Integer.valueOf(iIntValue));
            }
        }
    }

    public static final void access$addObserverForBackInvoker(final o oVar, final F f10) {
        oVar.getLifecycle().a(new InterfaceC0966y() { // from class: androidx.activity.g
            @Override // androidx.p011lifecycle.InterfaceC0966y
            public final void onStateChanged(androidx.p011lifecycle.C c, Lifecycle$Event lifecycle$Event) {
                if (lifecycle$Event == Lifecycle$Event.ON_CREATE) {
                    OnBackInvokedDispatcher onBackInvokedDispatcherB = D6.a.b(oVar);
                    F f11 = f10;
                    f11.f7430e = onBackInvokedDispatcherB;
                    f11.d(f11.f7432g);
                }
            }
        });
    }

    public static final void access$ensureViewModelStore(o oVar) {
        if (oVar._viewModelStore == null) {
            C0306i c0306i = (C0306i) oVar.getLastNonConfigurationInstance();
            if (c0306i != null) {
                oVar._viewModelStore = c0306i.f7469b;
            }
            if (oVar._viewModelStore == null) {
                oVar._viewModelStore = new n0();
            }
        }
    }

    public static void b(androidx.fragment.app.M m2, androidx.p011lifecycle.C c, Lifecycle$Event lifecycle$Event) {
        if (lifecycle$Event == Lifecycle$Event.ON_DESTROY) {
            ((o) m2).contextAwareHelper.f7461b = null;
            if (!m2.isChangingConfigurations()) {
                m2.getViewModelStore().a();
            }
            ViewTreeObserverOnDrawListenerC0308k viewTreeObserverOnDrawListenerC0308k = (ViewTreeObserverOnDrawListenerC0308k) ((o) m2).reportFullyDrawnExecutor;
            androidx.fragment.app.M m3 = viewTreeObserverOnDrawListenerC0308k.f7472d;
            m3.getWindow().getDecorView().removeCallbacks(viewTreeObserverOnDrawListenerC0308k);
            m3.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(viewTreeObserverOnDrawListenerC0308k);
        }
    }

    public static Bundle c(androidx.fragment.app.M m2) {
        Bundle bundle = new Bundle();
        androidx.activity.result.k kVar = ((o) m2).activityResultRegistry;
        kVar.getClass();
        LinkedHashMap linkedHashMap = kVar.f7496b;
        bundle.putIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS", new ArrayList<>(linkedHashMap.values()));
        bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS", new ArrayList<>(linkedHashMap.keySet()));
        bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS", new ArrayList<>(kVar.f7497d));
        bundle.putBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT", new Bundle(kVar.f7500g));
        return bundle;
    }

    @Override // android.app.Activity
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        initializeViewTreeOwners();
        InterfaceExecutorC0307j interfaceExecutorC0307j = this.reportFullyDrawnExecutor;
        View decorView = getWindow().getDecorView();
        kotlin.jvm.internal.h.f(decorView, "window.decorView");
        ((ViewTreeObserverOnDrawListenerC0308k) interfaceExecutorC0307j).a(decorView);
        super.addContentView(view, layoutParams);
    }

    @Override // androidx.core.view.InterfaceC0889o
    public void addMenuProvider(InterfaceC0897u provider) {
        kotlin.jvm.internal.h.g(provider, "provider");
        androidx.core.view.r rVar = this.menuHostHelper;
        rVar.f12784b.add(provider);
        rVar.f12783a.run();
    }

    @Override // p069f0.c
    public final void addOnConfigurationChangedListener(androidx.core.util.a listener) {
        kotlin.jvm.internal.h.g(listener, "listener");
        this.onConfigurationChangedListeners.add(listener);
    }

    public final void addOnContextAvailableListener(androidx.activity.contextaware.d listener) {
        kotlin.jvm.internal.h.g(listener, "listener");
        androidx.activity.contextaware.b bVar = this.contextAwareHelper;
        bVar.getClass();
        o oVar = bVar.f7461b;
        if (oVar != null) {
            listener.a(oVar);
        }
        bVar.f7460a.add(listener);
    }

    @Override // p055e0.m
    public final void addOnMultiWindowModeChangedListener(androidx.core.util.a listener) {
        kotlin.jvm.internal.h.g(listener, "listener");
        this.onMultiWindowModeChangedListeners.add(listener);
    }

    public final void addOnNewIntentListener(androidx.core.util.a listener) {
        kotlin.jvm.internal.h.g(listener, "listener");
        this.onNewIntentListeners.add(listener);
    }

    @Override // p055e0.n
    public final void addOnPictureInPictureModeChangedListener(androidx.core.util.a listener) {
        kotlin.jvm.internal.h.g(listener, "listener");
        this.onPictureInPictureModeChangedListeners.add(listener);
    }

    @Override // p069f0.d
    public final void addOnTrimMemoryListener(androidx.core.util.a listener) {
        kotlin.jvm.internal.h.g(listener, "listener");
        this.onTrimMemoryListeners.add(listener);
    }

    public final void addOnUserLeaveHintListener(Runnable listener) {
        kotlin.jvm.internal.h.g(listener, "listener");
        this.onUserLeaveHintListeners.add(listener);
    }

    @Override // androidx.activity.result.l
    public final androidx.activity.result.k getActivityResultRegistry() {
        return this.activityResultRegistry;
    }

    @Override // androidx.p011lifecycle.InterfaceC0956n
    public C0.c getDefaultViewModelCreationExtras() {
        C0.f fVar = new C0.f(0);
        Application application = getApplication();
        LinkedHashMap linkedHashMap = fVar.f522a;
        if (application != null) {
            Application application2 = getApplication();
            kotlin.jvm.internal.h.f(application2, "application");
            linkedHashMap.put(j0.f13212d, application2);
        }
        linkedHashMap.put(androidx.p011lifecycle.A.f13141a, this);
        linkedHashMap.put(androidx.p011lifecycle.A.f13142b, this);
        Intent intent = getIntent();
        Bundle extras = intent != null ? intent.getExtras() : null;
        if (extras != null) {
            linkedHashMap.put(androidx.p011lifecycle.A.c, extras);
        }
        return fVar;
    }

    @Override // androidx.p011lifecycle.InterfaceC0956n
    public k0 getDefaultViewModelProviderFactory() {
        return (k0) this.defaultViewModelProviderFactory$delegate.getValue();
    }

    @Override // androidx.activity.x
    public w getFullyDrawnReporter() {
        return (w) this.fullyDrawnReporter$delegate.getValue();
    }

    public Object getLastCustomNonConfigurationInstance() {
        C0306i c0306i = (C0306i) getLastNonConfigurationInstance();
        if (c0306i != null) {
            return c0306i.f7468a;
        }
        return null;
    }

    @Override // p055e0.h, androidx.p011lifecycle.C
    public AbstractC0960s getLifecycle() {
        return super.getLifecycle();
    }

    @Override // androidx.activity.H
    public final F getOnBackPressedDispatcher() {
        return (F) this.onBackPressedDispatcher$delegate.getValue();
    }

    @Override // androidx.p012savedstate.h
    public final androidx.p012savedstate.f getSavedStateRegistry() {
        return this.savedStateRegistryController.f13664b;
    }

    @Override // androidx.p011lifecycle.o0
    public n0 getViewModelStore() {
        if (getApplication() == null) {
            throw new IllegalStateException("Your activity is not yet attached to the Application instance. You can't request ViewModel before onCreate call.");
        }
        if (this._viewModelStore == null) {
            C0306i c0306i = (C0306i) getLastNonConfigurationInstance();
            if (c0306i != null) {
                this._viewModelStore = c0306i.f7469b;
            }
            if (this._viewModelStore == null) {
                this._viewModelStore = new n0();
            }
        }
        n0 n0Var = this._viewModelStore;
        kotlin.jvm.internal.h.d(n0Var);
        return n0Var;
    }

    public void initializeViewTreeOwners() {
        View decorView = getWindow().getDecorView();
        kotlin.jvm.internal.h.f(decorView, "window.decorView");
        androidx.p011lifecycle.A.m(decorView, this);
        View decorView2 = getWindow().getDecorView();
        kotlin.jvm.internal.h.f(decorView2, "window.decorView");
        androidx.p011lifecycle.A.n(decorView2, this);
        View decorView3 = getWindow().getDecorView();
        kotlin.jvm.internal.h.f(decorView3, "window.decorView");
        androidx.p012savedstate.i.b(decorView3, this);
        View decorView4 = getWindow().getDecorView();
        kotlin.jvm.internal.h.f(decorView4, "window.decorView");
        Q3.l.V(decorView4, this);
        View decorView5 = getWindow().getDecorView();
        kotlin.jvm.internal.h.f(decorView5, "window.decorView");
        decorView5.setTag(R.id.report_drawn, this);
    }

    public void invalidateMenu() {
        invalidateOptionsMenu();
    }

    @Override // android.app.Activity
    public void onActivityResult(int i3, int i10, Intent intent) {
        if (this.activityResultRegistry.a(i3, i10, intent)) {
            return;
        }
        super.onActivityResult(i3, i10, intent);
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        getOnBackPressedDispatcher().c();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        kotlin.jvm.internal.h.g(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        Iterator<androidx.core.util.a> it = this.onConfigurationChangedListeners.iterator();
        while (it.hasNext()) {
            it.next().accept(newConfig);
        }
    }

    @Override // p055e0.h, android.app.Activity
    public void onCreate(Bundle bundle) {
        this.savedStateRegistryController.b(bundle);
        androidx.activity.contextaware.b bVar = this.contextAwareHelper;
        bVar.getClass();
        bVar.f7461b = this;
        Iterator it = bVar.f7460a.iterator();
        while (it.hasNext()) {
            ((androidx.activity.contextaware.d) it.next()).a(this);
        }
        super.onCreate(bundle);
        int i3 = Z.f13183b;
        X.b(this);
        int i10 = this.contentLayoutId;
        if (i10 != 0) {
            setContentView(i10);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onCreatePanelMenu(int i3, Menu menu) {
        kotlin.jvm.internal.h.g(menu, "menu");
        if (i3 != 0) {
            return true;
        }
        super.onCreatePanelMenu(i3, menu);
        androidx.core.view.r rVar = this.menuHostHelper;
        MenuInflater menuInflater = getMenuInflater();
        Iterator it = rVar.f12784b.iterator();
        while (it.hasNext()) {
            ((androidx.fragment.app.Z) ((InterfaceC0897u) it.next())).f12957a.k(menu, menuInflater);
        }
        return true;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i3, MenuItem item) {
        kotlin.jvm.internal.h.g(item, "item");
        if (super.onMenuItemSelected(i3, item)) {
            return true;
        }
        if (i3 == 0) {
            return this.menuHostHelper.a(item);
        }
        return false;
    }

    @Override // android.app.Activity
    public void onMultiWindowModeChanged(boolean z10) {
        if (this.dispatchingOnMultiWindowModeChanged) {
            return;
        }
        Iterator<androidx.core.util.a> it = this.onMultiWindowModeChangedListeners.iterator();
        while (it.hasNext()) {
            it.next().accept(new p055e0.i(z10));
        }
    }

    @Override // android.app.Activity
    public void onNewIntent(Intent intent) {
        kotlin.jvm.internal.h.g(intent, "intent");
        super.onNewIntent(intent);
        Iterator<androidx.core.util.a> it = this.onNewIntentListeners.iterator();
        while (it.hasNext()) {
            it.next().accept(intent);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onPanelClosed(int i3, Menu menu) {
        kotlin.jvm.internal.h.g(menu, "menu");
        Iterator it = this.menuHostHelper.f12784b.iterator();
        while (it.hasNext()) {
            ((androidx.fragment.app.Z) ((InterfaceC0897u) it.next())).f12957a.q(menu);
        }
        super.onPanelClosed(i3, menu);
    }

    @Override // android.app.Activity
    public void onPictureInPictureModeChanged(boolean z10) {
        if (this.dispatchingOnPictureInPictureModeChanged) {
            return;
        }
        Iterator<androidx.core.util.a> it = this.onPictureInPictureModeChangedListeners.iterator();
        while (it.hasNext()) {
            it.next().accept(new p055e0.o(z10));
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onPreparePanel(int i3, View view, Menu menu) {
        kotlin.jvm.internal.h.g(menu, "menu");
        if (i3 != 0) {
            return true;
        }
        super.onPreparePanel(i3, view, menu);
        Iterator it = this.menuHostHelper.f12784b.iterator();
        while (it.hasNext()) {
            ((androidx.fragment.app.Z) ((InterfaceC0897u) it.next())).f12957a.t(menu);
        }
        return true;
    }

    @Override // android.app.Activity
    public void onRequestPermissionsResult(int i3, String[] permissions, int[] grantResults) {
        kotlin.jvm.internal.h.g(permissions, "permissions");
        kotlin.jvm.internal.h.g(grantResults, "grantResults");
        if (this.activityResultRegistry.a(i3, -1, new Intent().putExtra("androidx.activity.result.contract.extra.PERMISSIONS", permissions).putExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS", grantResults))) {
            return;
        }
        super.onRequestPermissionsResult(i3, permissions, grantResults);
    }

    public Object onRetainCustomNonConfigurationInstance() {
        return null;
    }

    @Override // android.app.Activity
    public final Object onRetainNonConfigurationInstance() {
        C0306i c0306i;
        Object objOnRetainCustomNonConfigurationInstance = onRetainCustomNonConfigurationInstance();
        n0 n0Var = this._viewModelStore;
        if (n0Var == null && (c0306i = (C0306i) getLastNonConfigurationInstance()) != null) {
            n0Var = c0306i.f7469b;
        }
        if (n0Var == null && objOnRetainCustomNonConfigurationInstance == null) {
            return null;
        }
        C0306i c0306i2 = new C0306i();
        c0306i2.f7468a = objOnRetainCustomNonConfigurationInstance;
        c0306i2.f7469b = n0Var;
        return c0306i2;
    }

    @Override // p055e0.h, android.app.Activity
    public void onSaveInstanceState(Bundle outState) {
        kotlin.jvm.internal.h.g(outState, "outState");
        if (getLifecycle() instanceof androidx.p011lifecycle.E) {
            AbstractC0960s lifecycle = getLifecycle();
            kotlin.jvm.internal.h.e(lifecycle, "null cannot be cast to non-null type androidx.lifecycle.LifecycleRegistry");
            ((androidx.p011lifecycle.E) lifecycle).h(Lifecycle$State.CREATED);
        }
        super.onSaveInstanceState(outState);
        this.savedStateRegistryController.c(outState);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks2
    public void onTrimMemory(int i3) {
        super.onTrimMemory(i3);
        Iterator<androidx.core.util.a> it = this.onTrimMemoryListeners.iterator();
        while (it.hasNext()) {
            it.next().accept(Integer.valueOf(i3));
        }
    }

    @Override // android.app.Activity
    public void onUserLeaveHint() {
        super.onUserLeaveHint();
        Iterator<Runnable> it = this.onUserLeaveHintListeners.iterator();
        while (it.hasNext()) {
            it.next().run();
        }
    }

    public Context peekAvailableContext() {
        return this.contextAwareHelper.f7461b;
    }

    public final <I, O> androidx.activity.result.f registerForActivityResult(p068f.b contract, androidx.activity.result.k registry, androidx.activity.result.c callback) {
        kotlin.jvm.internal.h.g(contract, "contract");
        kotlin.jvm.internal.h.g(registry, "registry");
        kotlin.jvm.internal.h.g(callback, "callback");
        return registry.c("activity_rq#" + this.nextLocalRequestCode.getAndIncrement(), this, contract, callback);
    }

    @Override // androidx.core.view.InterfaceC0889o
    public void removeMenuProvider(InterfaceC0897u provider) {
        kotlin.jvm.internal.h.g(provider, "provider");
        this.menuHostHelper.b(provider);
    }

    @Override // p069f0.c
    public final void removeOnConfigurationChangedListener(androidx.core.util.a listener) {
        kotlin.jvm.internal.h.g(listener, "listener");
        this.onConfigurationChangedListeners.remove(listener);
    }

    @Override // androidx.activity.contextaware.a
    public final void removeOnContextAvailableListener(androidx.activity.contextaware.d listener) {
        kotlin.jvm.internal.h.g(listener, "listener");
        androidx.activity.contextaware.b bVar = this.contextAwareHelper;
        bVar.getClass();
        bVar.f7460a.remove(listener);
    }

    @Override // p055e0.m
    public final void removeOnMultiWindowModeChangedListener(androidx.core.util.a listener) {
        kotlin.jvm.internal.h.g(listener, "listener");
        this.onMultiWindowModeChangedListeners.remove(listener);
    }

    public final void removeOnNewIntentListener(androidx.core.util.a listener) {
        kotlin.jvm.internal.h.g(listener, "listener");
        this.onNewIntentListeners.remove(listener);
    }

    @Override // p055e0.n
    public final void removeOnPictureInPictureModeChangedListener(androidx.core.util.a listener) {
        kotlin.jvm.internal.h.g(listener, "listener");
        this.onPictureInPictureModeChangedListeners.remove(listener);
    }

    @Override // p069f0.d
    public final void removeOnTrimMemoryListener(androidx.core.util.a listener) {
        kotlin.jvm.internal.h.g(listener, "listener");
        this.onTrimMemoryListeners.remove(listener);
    }

    public final void removeOnUserLeaveHintListener(Runnable listener) {
        kotlin.jvm.internal.h.g(listener, "listener");
        this.onUserLeaveHintListeners.remove(listener);
    }

    @Override // android.app.Activity
    public void reportFullyDrawn() {
        try {
            if (com.bumptech.glide.d.O()) {
                Trace.beginSection(com.bumptech.glide.d.c0("reportFullyDrawn() for ComponentActivity"));
            }
            super.reportFullyDrawn();
            getFullyDrawnReporter().a();
        } finally {
            Trace.endSection();
        }
    }

    @Override // android.app.Activity
    public void setContentView(int i3) {
        initializeViewTreeOwners();
        InterfaceExecutorC0307j interfaceExecutorC0307j = this.reportFullyDrawnExecutor;
        View decorView = getWindow().getDecorView();
        kotlin.jvm.internal.h.f(decorView, "window.decorView");
        ((ViewTreeObserverOnDrawListenerC0308k) interfaceExecutorC0307j).a(decorView);
        super.setContentView(i3);
    }

    @Override // android.app.Activity
    public void startActivityForResult(Intent intent, int i3) {
        kotlin.jvm.internal.h.g(intent, "intent");
        super.startActivityForResult(intent, i3);
    }

    @Override // android.app.Activity
    public void startIntentSenderForResult(IntentSender intent, int i3, Intent intent2, int i10, int i11, int i12) throws IntentSender.SendIntentException {
        kotlin.jvm.internal.h.g(intent, "intent");
        super.startIntentSenderForResult(intent, i3, intent2, i10, i11, i12);
    }

    @Override // android.app.Activity
    public void startActivityForResult(Intent intent, int i3, Bundle bundle) {
        kotlin.jvm.internal.h.g(intent, "intent");
        super.startActivityForResult(intent, i3, bundle);
    }

    @Override // android.app.Activity
    public void startIntentSenderForResult(IntentSender intent, int i3, Intent intent2, int i10, int i11, int i12, Bundle bundle) throws IntentSender.SendIntentException {
        kotlin.jvm.internal.h.g(intent, "intent");
        super.startIntentSenderForResult(intent, i3, intent2, i10, i11, i12, bundle);
    }

    public final <I, O> androidx.activity.result.f registerForActivityResult(p068f.b contract, androidx.activity.result.c callback) {
        kotlin.jvm.internal.h.g(contract, "contract");
        kotlin.jvm.internal.h.g(callback, "callback");
        return registerForActivityResult(contract, this.activityResultRegistry, callback);
    }

    @Override // android.app.Activity
    public void onMultiWindowModeChanged(boolean z10, Configuration newConfig) {
        kotlin.jvm.internal.h.g(newConfig, "newConfig");
        this.dispatchingOnMultiWindowModeChanged = true;
        try {
            super.onMultiWindowModeChanged(z10, newConfig);
            this.dispatchingOnMultiWindowModeChanged = false;
            Iterator<androidx.core.util.a> it = this.onMultiWindowModeChangedListeners.iterator();
            while (it.hasNext()) {
                it.next().accept(new p055e0.i(z10));
            }
        } catch (Throwable th) {
            this.dispatchingOnMultiWindowModeChanged = false;
            throw th;
        }
    }

    @Override // android.app.Activity
    public void onPictureInPictureModeChanged(boolean z10, Configuration newConfig) {
        kotlin.jvm.internal.h.g(newConfig, "newConfig");
        this.dispatchingOnPictureInPictureModeChanged = true;
        try {
            super.onPictureInPictureModeChanged(z10, newConfig);
            this.dispatchingOnPictureInPictureModeChanged = false;
            Iterator<androidx.core.util.a> it = this.onPictureInPictureModeChangedListeners.iterator();
            while (it.hasNext()) {
                it.next().accept(new p055e0.o(z10));
            }
        } catch (Throwable th) {
            this.dispatchingOnPictureInPictureModeChanged = false;
            throw th;
        }
    }

    @Override // android.app.Activity
    public void setContentView(View view) {
        initializeViewTreeOwners();
        InterfaceExecutorC0307j interfaceExecutorC0307j = this.reportFullyDrawnExecutor;
        View decorView = getWindow().getDecorView();
        kotlin.jvm.internal.h.f(decorView, "window.decorView");
        ((ViewTreeObserverOnDrawListenerC0308k) interfaceExecutorC0307j).a(decorView);
        super.setContentView(view);
    }

    public void addMenuProvider(InterfaceC0897u provider, androidx.p011lifecycle.C owner) {
        kotlin.jvm.internal.h.g(provider, "provider");
        kotlin.jvm.internal.h.g(owner, "owner");
        androidx.core.view.r rVar = this.menuHostHelper;
        rVar.f12784b.add(provider);
        rVar.f12783a.run();
        AbstractC0960s lifecycle = owner.getLifecycle();
        HashMap map = rVar.c;
        C0893q c0893q = (C0893q) map.remove(provider);
        if (c0893q != null) {
            c0893q.f12779a.c(c0893q.f12780b);
            c0893q.f12780b = null;
        }
        map.put(provider, new C0893q(lifecycle, new J5.a(1, rVar, provider)));
    }

    @Override // android.app.Activity
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        initializeViewTreeOwners();
        InterfaceExecutorC0307j interfaceExecutorC0307j = this.reportFullyDrawnExecutor;
        View decorView = getWindow().getDecorView();
        kotlin.jvm.internal.h.f(decorView, "window.decorView");
        ((ViewTreeObserverOnDrawListenerC0308k) interfaceExecutorC0307j).a(decorView);
        super.setContentView(view, layoutParams);
    }

    @SuppressLint({"LambdaLast"})
    public void addMenuProvider(final InterfaceC0897u provider, androidx.p011lifecycle.C owner, final Lifecycle$State state) {
        kotlin.jvm.internal.h.g(provider, "provider");
        kotlin.jvm.internal.h.g(owner, "owner");
        kotlin.jvm.internal.h.g(state, "state");
        final androidx.core.view.r rVar = this.menuHostHelper;
        rVar.getClass();
        AbstractC0960s lifecycle = owner.getLifecycle();
        HashMap map = rVar.c;
        C0893q c0893q = (C0893q) map.remove(provider);
        if (c0893q != null) {
            c0893q.f12779a.c(c0893q.f12780b);
            c0893q.f12780b = null;
        }
        map.put(provider, new C0893q(lifecycle, new InterfaceC0966y() { // from class: androidx.core.view.p
            @Override // androidx.p011lifecycle.InterfaceC0966y
            public final void onStateChanged(androidx.p011lifecycle.C c, Lifecycle$Event lifecycle$Event) {
                r rVar2 = rVar;
                rVar2.getClass();
                Runnable runnable = rVar2.f12783a;
                CopyOnWriteArrayList copyOnWriteArrayList = rVar2.f12784b;
                Lifecycle$State lifecycle$State = state;
                Lifecycle$Event lifecycle$EventUpTo = Lifecycle$Event.upTo(lifecycle$State);
                InterfaceC0897u interfaceC0897u = provider;
                if (lifecycle$Event == lifecycle$EventUpTo) {
                    copyOnWriteArrayList.add(interfaceC0897u);
                    runnable.run();
                } else if (lifecycle$Event == Lifecycle$Event.ON_DESTROY) {
                    rVar2.b(interfaceC0897u);
                } else if (lifecycle$Event == Lifecycle$Event.downFrom(lifecycle$State)) {
                    copyOnWriteArrayList.remove(interfaceC0897u);
                    runnable.run();
                }
            }
        }));
    }

    public static /* synthetic */ void getOnBackPressedDispatcher$annotations() {
    }
}
