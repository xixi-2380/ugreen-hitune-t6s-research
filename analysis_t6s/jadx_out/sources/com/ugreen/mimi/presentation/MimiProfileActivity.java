package com.ugreen.mimi.presentation;

import android.graphics.Rect;
import android.os.Bundle;
import android.os.Handler;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.activity.G;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.AbstractC0872f0;
import androidx.core.view.U;
import androidx.core.view.W;
import androidx.fragment.app.AbstractC0924k0;
import androidx.p011lifecycle.A;
import com.ugreen.iot.R;
import com.ugreen.mimi.api.f;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.internal.h;
import kotlin.m;
import kotlinx.coroutines.D;
import p107i.AbstractActivityC1757j;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/ugreen/mimi/presentation/MimiProfileActivity;", "Li/j;", "<init>", "()V", "mimi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MimiProfileActivity extends AbstractActivityC1757j {
    public static final /* synthetic */ int j = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public View f29335d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public View f29336e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ProgressBar f29337f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public TextView f29338g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public View f29339h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Rect f29334b = new Rect();
    public final Lazy c = kotlin.d.b(new S8.a(this, 16));

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final b f29340i = new b(this);

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent event) {
        View viewFindViewById;
        m mVar;
        h.g(event, "event");
        if (event.getActionMasked() == 1 && (viewFindViewById = findViewById(R.id.mimiPlayPauseBtn)) != null && viewFindViewById.isShown() && viewFindViewById.isEnabled() && viewFindViewById.getGlobalVisibleRect(this.f29334b) && this.f29334b.contains((int) event.getRawX(), (int) event.getRawY())) {
            try {
                p051dc.a aVar = f.c;
                if (aVar != null) {
                    aVar.invoke();
                    mVar = m.f33901a;
                } else {
                    mVar = null;
                }
                Result.m708constructorimpl(mVar);
            } catch (Throwable th) {
                Result.m708constructorimpl(kotlin.f.a(th));
            }
        }
        return super.dispatchTouchEvent(event);
    }

    public final void f() {
        View view = this.f29335d;
        if (view == null) {
            h.n("container");
            throw null;
        }
        view.setVisibility(8);
        View view2 = this.f29336e;
        if (view2 == null) {
            h.n("loadingContainer");
            throw null;
        }
        view2.setVisibility(0);
        ProgressBar progressBar = this.f29337f;
        if (progressBar == null) {
            h.n("loadingProgress");
            throw null;
        }
        progressBar.setVisibility(0);
        TextView textView = this.f29338g;
        if (textView == null) {
            h.n("loadingMessage");
            throw null;
        }
        textView.setText(R.string.mimi_profile_loading);
        View view3 = this.f29339h;
        if (view3 == null) {
            h.n("retryButton");
            throw null;
        }
        view3.setVisibility(8);
        D.A(A.h(this), null, null, new MimiProfileActivity$prepareAndShowProfile$1(this, null), 3);
    }

    @Override // androidx.fragment.app.M, androidx.activity.o, p055e0.h, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Handler handler = c.f29344a;
        c.f29345b = new WeakReference(this);
        e eVar = (e) this.c.getValue();
        eVar.f29348a.registerActivityLifecycleCallbacks(eVar);
        setContentView(R.layout.mimi_activity_profile);
        View viewFindViewById = findViewById(R.id.mimi_profile_root);
        com.facebook.react.views.safeareaview.a aVar = new com.facebook.react.views.safeareaview.a(findViewById(R.id.mimi_profile_status_bar_spacer), 2);
        WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
        W.m(viewFindViewById, aVar);
        U.c(viewFindViewById);
        this.f29335d = findViewById(R.id.mimi_container_fragment);
        this.f29336e = findViewById(R.id.mimi_loading_container);
        this.f29337f = (ProgressBar) findViewById(R.id.mimi_loading_progress);
        this.f29338g = (TextView) findViewById(R.id.mimi_loading_message);
        this.f29339h = findViewById(R.id.mimi_retry_button);
        final int i3 = 0;
        findViewById(R.id.mimi_profile_back).setOnClickListener(new View.OnClickListener(this) { // from class: com.ugreen.mimi.presentation.a

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ MimiProfileActivity f29342b;

            {
                this.f29342b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i10 = i3;
                MimiProfileActivity mimiProfileActivity = this.f29342b;
                switch (i10) {
                    case 0:
                        int i11 = MimiProfileActivity.j;
                        mimiProfileActivity.getOnBackPressedDispatcher().c();
                        break;
                    default:
                        int i12 = MimiProfileActivity.j;
                        mimiProfileActivity.f();
                        break;
                }
            }
        });
        View view = this.f29339h;
        if (view == null) {
            h.n("retryButton");
            throw null;
        }
        final int i10 = 1;
        view.setOnClickListener(new View.OnClickListener(this) { // from class: com.ugreen.mimi.presentation.a

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ MimiProfileActivity f29342b;

            {
                this.f29342b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i11 = i10;
                MimiProfileActivity mimiProfileActivity = this.f29342b;
                switch (i11) {
                    case 0:
                        int i12 = MimiProfileActivity.j;
                        mimiProfileActivity.getOnBackPressedDispatcher().c();
                        break;
                    default:
                        int i13 = MimiProfileActivity.j;
                        mimiProfileActivity.f();
                        break;
                }
            }
        });
        AbstractC0924k0 supportFragmentManager = getSupportFragmentManager();
        supportFragmentManager.f13030o.add(this.f29340i);
        getOnBackPressedDispatcher().a(this, new G(this, 8));
        f();
    }

    @Override // p107i.AbstractActivityC1757j, androidx.fragment.app.M, android.app.Activity
    public final void onDestroy() {
        Handler handler = c.f29344a;
        if (c.f29345b.get() == this) {
            c.f29345b.clear();
        }
        e eVar = (e) this.c.getValue();
        WeakHashMap weakHashMap = eVar.c;
        for (Map.Entry entry : weakHashMap.entrySet()) {
            ((Toolbar) entry.getKey()).removeOnLayoutChangeListener((View.OnLayoutChangeListener) entry.getValue());
        }
        weakHashMap.clear();
        eVar.f29349b.clear();
        eVar.f29348a.unregisterActivityLifecycleCallbacks(eVar);
        AbstractC0924k0 supportFragmentManager = getSupportFragmentManager();
        supportFragmentManager.f13030o.remove(this.f29340i);
        super.onDestroy();
    }
}
