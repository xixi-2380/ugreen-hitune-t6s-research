package com.swmansion.rnscreens.utils;

import V7.a;
import V7.b;
import V7.d;
import android.app.Activity;
import android.util.Log;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.bumptech.glide.c;
import com.facebook.jni.annotations.DoNotStrip;
import com.facebook.react.bridge.LifecycleEventListener;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.uimanager.PixelUtil;
import com.facebook.react.uimanager.ViewProps;
import com.google.android.material.appbar.AppBarLayout;
import com.swmansion.rnscreens.K;
import com.yalantis.ucrop.view.CropImageView;
import io.netty.util.internal.shaded.org.jctools.util.Pow2;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.h;
import p026c0.e;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@DoNotStrip
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001:\u0001\tJ\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lcom/swmansion/rnscreens/utils/ScreenDummyLayoutHelper;", "Lcom/facebook/react/bridge/LifecycleEventListener;", "", ViewProps.FONT_SIZE, "", "isTitleEmpty", "", "computeDummyLayout", "(IZ)F", "V7/d", "react-native-screens_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ScreenDummyLayoutHelper implements LifecycleEventListener {
    public static final d j = new d();
    public static WeakReference k = new WeakReference(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public CoordinatorLayout f26208a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public AppBarLayout f26209b;
    public View c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Toolbar f26210d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f26211e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f26212f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public a f26213g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public WeakReference f26214h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public volatile boolean f26215i;

    @DoNotStrip
    private final float computeDummyLayout(int fontSize, boolean isTitleEmpty) {
        if (!this.f26215i && !b(c(new E9.a(6)))) {
            Log.e("ScreenDummyLayoutHelper", "[RNScreens] Failed to late-init layout while computing header height. This is most likely a race-condition-bug in react-native-screens, please file an issue at https://github.com/software-mansion/react-native-screens/issues");
            return CropImageView.DEFAULT_ASPECT_RATIO;
        }
        a aVar = this.f26213g;
        b bVar = new b(fontSize, isTitleEmpty);
        aVar.getClass();
        b bVar2 = aVar.f5349a;
        if (bVar2.f5351a != Integer.MIN_VALUE && bVar2.equals(bVar)) {
            return this.f26213g.f5350b;
        }
        Activity currentActivity = c(null).getCurrentActivity();
        if (currentActivity == null) {
            throw new IllegalArgumentException("[RNScreens] Attempt to use context detached from activity");
        }
        View decorView = currentActivity.getWindow().getDecorView();
        h.f(decorView, "getDecorView(...)");
        int width = decorView.getWidth();
        int height = decorView.getHeight();
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(width, Pow2.MAX_POW2);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(height, Pow2.MAX_POW2);
        if (isTitleEmpty) {
            Toolbar toolbar = this.f26210d;
            if (toolbar == null) {
                h.n("toolbar");
                throw null;
            }
            toolbar.setTitle("");
            Toolbar toolbar2 = this.f26210d;
            if (toolbar2 == null) {
                h.n("toolbar");
                throw null;
            }
            toolbar2.setContentInsetStartWithNavigation(0);
        } else {
            Toolbar toolbar3 = this.f26210d;
            if (toolbar3 == null) {
                h.n("toolbar");
                throw null;
            }
            toolbar3.setTitle("FontSize123!#$");
            Toolbar toolbar4 = this.f26210d;
            if (toolbar4 == null) {
                h.n("toolbar");
                throw null;
            }
            toolbar4.setContentInsetStartWithNavigation(this.f26212f);
        }
        int i3 = K.f26085B;
        Toolbar toolbar5 = this.f26210d;
        if (toolbar5 == null) {
            h.n("toolbar");
            throw null;
        }
        TextView textViewP = c.p(toolbar5);
        if (textViewP != null) {
            textViewP.setTextSize(fontSize != -1 ? fontSize : this.f26211e);
        }
        CoordinatorLayout coordinatorLayout = this.f26208a;
        if (coordinatorLayout == null) {
            h.n("coordinatorLayout");
            throw null;
        }
        coordinatorLayout.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
        CoordinatorLayout coordinatorLayout2 = this.f26208a;
        if (coordinatorLayout2 == null) {
            h.n("coordinatorLayout");
            throw null;
        }
        coordinatorLayout2.layout(0, 0, width, height);
        AppBarLayout appBarLayout = this.f26209b;
        if (appBarLayout == null) {
            h.n("appBarLayout");
            throw null;
        }
        float dIPFromPixel = PixelUtil.toDIPFromPixel(appBarLayout.getHeight());
        this.f26213g = new a(new b(fontSize, isTitleEmpty), dIPFromPixel);
        return dIPFromPixel;
    }

    @DoNotStrip
    public static final ScreenDummyLayoutHelper getInstance() {
        return j.getInstance();
    }

    public final void a(Activity activity) {
        this.f26208a = new CoordinatorLayout(activity, null);
        AppBarLayout appBarLayout = new AppBarLayout(activity, null);
        appBarLayout.setLayoutParams(new e(-1, -2));
        this.f26209b = appBarLayout;
        Toolbar toolbar = new Toolbar(activity, null);
        toolbar.setTitle("FontSize123!#$");
        H4.d dVar = new H4.d();
        dVar.f2424a = 0;
        toolbar.setLayoutParams(dVar);
        this.f26210d = toolbar;
        int i3 = K.f26085B;
        TextView textViewP = c.p(toolbar);
        h.d(textViewP);
        this.f26211e = textViewP.getTextSize();
        Toolbar toolbar2 = this.f26210d;
        if (toolbar2 == null) {
            h.n("toolbar");
            throw null;
        }
        this.f26212f = toolbar2.getContentInsetStartWithNavigation();
        AppBarLayout appBarLayout2 = this.f26209b;
        if (appBarLayout2 == null) {
            h.n("appBarLayout");
            throw null;
        }
        Toolbar toolbar3 = this.f26210d;
        if (toolbar3 == null) {
            h.n("toolbar");
            throw null;
        }
        appBarLayout2.addView(toolbar3);
        View view = new View(activity);
        view.setLayoutParams(new e(-1, -1));
        this.c = view;
        CoordinatorLayout coordinatorLayout = this.f26208a;
        if (coordinatorLayout == null) {
            h.n("coordinatorLayout");
            throw null;
        }
        AppBarLayout appBarLayout3 = this.f26209b;
        if (appBarLayout3 == null) {
            h.n("appBarLayout");
            throw null;
        }
        coordinatorLayout.addView(appBarLayout3);
        View view2 = this.c;
        if (view2 == null) {
            h.n("dummyContentView");
            throw null;
        }
        coordinatorLayout.addView(view2);
        this.f26215i = true;
    }

    public final boolean b(ReactApplicationContext reactApplicationContext) {
        if (this.f26215i) {
            return true;
        }
        if (!reactApplicationContext.hasCurrentActivity()) {
            return false;
        }
        Activity currentActivity = reactApplicationContext.getCurrentActivity();
        if (currentActivity == null) {
            throw new IllegalArgumentException("[RNScreens] Attempt to use context detached from activity. This could happen only due to race-condition.");
        }
        synchronized (this) {
            if (this.f26215i) {
                return true;
            }
            a(currentActivity);
            return true;
        }
    }

    public final ReactApplicationContext c(p051dc.a aVar) {
        Object obj = this.f26214h.get();
        if (aVar == null) {
            aVar = new E9.a(8);
        }
        if (obj != null) {
            return (ReactApplicationContext) obj;
        }
        throw new IllegalArgumentException(aVar.invoke().toString());
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public final void onHostDestroy() {
        ReactApplicationContext reactApplicationContext = (ReactApplicationContext) this.f26214h.get();
        if (reactApplicationContext != null) {
            reactApplicationContext.removeLifecycleEventListener(this);
        }
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public final void onHostResume() {
        ReactApplicationContext reactApplicationContextC = c(new E9.a(7));
        if (b(reactApplicationContextC)) {
            reactApplicationContextC.removeLifecycleEventListener(this);
        } else {
            Log.w("ScreenDummyLayoutHelper", "[RNScreens] Failed to initialise dummy layout in onHostResume.");
        }
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public final void onHostPause() {
    }
}
