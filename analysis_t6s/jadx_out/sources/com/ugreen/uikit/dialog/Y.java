package com.ugreen.uikit.dialog;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import androidx.viewpager2.widget.ViewPager2;
import com.ugreen.iot.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.collections.EmptyList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\b"}, d2 = {"Lcom/ugreen/uikit/dialog/Y;", "Lcom/ugreen/uikit/dialog/S;", "<init>", "()V", "com/ugreen/uikit/dialog/e0", "com/ugreen/uikit/dialog/V", "com/ugreen/uikit/dialog/F", "com/ugreen/uikit/dialog/W", "uikit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Y extends S {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Eb.b f29709n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public List f29710o = EmptyList.INSTANCE;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f29711p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final Object f29712q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final Object f29713r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public p192p2.d f29714s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public V f29715t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Integer f29716u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final X f29717v;

    public Y() {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        final int i3 = 0;
        this.f29712q = kotlin.d.c(lazyThreadSafetyMode, new p051dc.a(this) { // from class: com.ugreen.uikit.dialog.T

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ Y f29689b;

            {
                this.f29689b = this;
            }

            @Override // p051dc.a
            public final Object invoke() {
                boolean z10;
                switch (i3) {
                    case 0:
                        z10 = this.f29689b.requireArguments().getBoolean("arg_show_close", false);
                        break;
                    default:
                        z10 = this.f29689b.requireArguments().getBoolean("arg_device_found_dialog_show_mac_address", false);
                        break;
                }
                return Boolean.valueOf(z10);
            }
        });
        final int i10 = 1;
        this.f29713r = kotlin.d.c(lazyThreadSafetyMode, new p051dc.a(this) { // from class: com.ugreen.uikit.dialog.T

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ Y f29689b;

            {
                this.f29689b = this;
            }

            @Override // p051dc.a
            public final Object invoke() {
                boolean z10;
                switch (i10) {
                    case 0:
                        z10 = this.f29689b.requireArguments().getBoolean("arg_show_close", false);
                        break;
                    default:
                        z10 = this.f29689b.requireArguments().getBoolean("arg_device_found_dialog_show_mac_address", false);
                        break;
                }
                return Boolean.valueOf(z10);
            }
        });
        this.f29717v = new X(this);
    }

    @Override // com.ugreen.uikit.dialog.S
    public final int B(Bundle bundle) {
        return R.layout.uikit_dialog_device_found;
    }

    @Override // com.ugreen.uikit.dialog.S
    public final int C() {
        Context contextRequireContext = requireContext();
        kotlin.jvm.internal.h.f(contextRequireContext, "requireContext(...)");
        return p195p6.a.m(R.dimen.dp_560, contextRequireContext);
    }

    @Override // com.ugreen.uikit.dialog.S
    public final int D() {
        Context contextRequireContext = requireContext();
        kotlin.jvm.internal.h.f(contextRequireContext, "requireContext(...)");
        return p195p6.a.m(R.dimen.dp_36, contextRequireContext);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0050  */
    /* JADX WARN: Code duplicated, block: B:26:0x0056  */
    /* JADX WARN: Code duplicated, block: B:27:0x005b  */
    /* JADX WARN: Code duplicated, block: B:29:0x0061  */
    /* JADX WARN: Type inference failed for: r2v9, types: [java.lang.Object, kotlin.Lazy] */
    @Override // com.ugreen.uikit.dialog.S
    public final void E(View view, Bundle bundle) {
        List parcelableArrayList;
        List listD;
        Bundle arguments = getArguments();
        if (arguments == null) {
            return;
        }
        int i3 = R.id.ll_indicator;
        LinearLayout linearLayout = (LinearLayout) p095h3.d.t(R.id.ll_indicator, view);
        if (linearLayout != null) {
            i3 = R.id.vp_devices;
            ViewPager2 viewPager2 = (ViewPager2) p095h3.d.t(R.id.vp_devices, view);
            if (viewPager2 != null) {
                final Eb.b bVar = new Eb.b((LinearLayout) view, linearLayout, viewPager2, 10);
                this.f29709n = bVar;
                if (bundle == null) {
                    if (Build.VERSION.SDK_INT >= 34) {
                        parcelableArrayList = D6.a.d(arguments, "arg_device_found_dialog_devices", a0.class);
                    } else {
                        parcelableArrayList = arguments.getParcelableArrayList("arg_device_found_dialog_devices");
                    }
                    if (parcelableArrayList == null) {
                        parcelableArrayList = EmptyList.INSTANCE;
                    }
                    listD = parcelableArrayList;
                } else {
                    listD = Build.VERSION.SDK_INT >= 34 ? D6.a.d(bundle, "state_device_found_dialog_devices", a0.class) : bundle.getParcelableArrayList("state_device_found_dialog_devices");
                    if (listD == null) {
                        listD = EmptyList.INSTANCE;
                    }
                    if (listD == null) {
                        if (Build.VERSION.SDK_INT >= 34) {
                            parcelableArrayList = D6.a.d(arguments, "arg_device_found_dialog_devices", a0.class);
                        } else {
                            parcelableArrayList = arguments.getParcelableArrayList("arg_device_found_dialog_devices");
                        }
                        if (parcelableArrayList == null) {
                            parcelableArrayList = EmptyList.INSTANCE;
                        }
                        listD = parcelableArrayList;
                    } else {
                        if (listD.isEmpty()) {
                            listD = null;
                        }
                        if (listD == null) {
                            if (Build.VERSION.SDK_INT >= 34) {
                                parcelableArrayList = D6.a.d(arguments, "arg_device_found_dialog_devices", a0.class);
                            } else {
                                parcelableArrayList = arguments.getParcelableArrayList("arg_device_found_dialog_devices");
                            }
                            if (parcelableArrayList == null) {
                                parcelableArrayList = EmptyList.INSTANCE;
                            }
                            listD = parcelableArrayList;
                        }
                    }
                }
                this.f29710o = listD;
                this.f29711p = bundle != null ? p000a.a.q(bundle.getInt("state_device_found_dialog_current_position"), kotlin.collections.t.Z(this.f29710o)) : p000a.a.q(arguments.getInt("arg_device_found_dialog_init_position", 0), kotlin.collections.t.Z(this.f29710o));
                final V v3 = new V(this.f29714s, ((Boolean) this.f29713r.getValue()).booleanValue());
                this.f29715t = v3;
                viewPager2.setAdapter(v3);
                viewPager2.registerOnPageChangeCallback(this.f29717v);
                this.f29716u = Integer.valueOf(this.f29711p);
                v3.a(this.f29710o, new Runnable() { // from class: com.ugreen.uikit.dialog.U
                    @Override // java.lang.Runnable
                    public final void run() {
                        Y y6 = this.f29690a;
                        Eb.b bVar2 = y6.f29709n;
                        Eb.b bVar3 = bVar;
                        if (bVar2 == bVar3 && y6.f29715t == v3) {
                            y6.f29711p = p000a.a.q(y6.f29711p, kotlin.collections.t.Z(y6.f29710o));
                            y6.H((LinearLayout) bVar3.c, y6.f29710o.size());
                            y6.I(y6.f29711p);
                            ((ViewPager2) bVar3.f1359d).setCurrentItem(y6.f29711p, false);
                            y6.f29716u = null;
                        }
                    }
                });
                C c = this.f29687m;
                if (c != null) {
                    c.invoke(view);
                    return;
                }
                return;
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
    }

    public final void H(LinearLayout linearLayout, int i3) {
        linearLayout.removeAllViews();
        linearLayout.setVisibility(i3 < 2 ? 4 : 0);
        if (i3 <= 1) {
            return;
        }
        linearLayout.setClipToOutline(true);
        for (int i10 = 0; i10 < i3; i10++) {
            View view = new View(requireContext());
            view.setLayoutParams(new LinearLayout.LayoutParams(p195p6.a.n(R.dimen.dp_15, view), p195p6.a.n(R.dimen.dp_3, view)));
            view.setBackgroundResource(R.drawable.uikit_bg_device_found_cell);
            linearLayout.addView(view);
        }
    }

    public final void I(int i3) {
        LinearLayout linearLayout;
        Eb.b bVar = this.f29709n;
        if (bVar == null || (linearLayout = (LinearLayout) bVar.c) == null) {
            return;
        }
        int childCount = linearLayout.getChildCount();
        int i10 = 0;
        while (i10 < childCount) {
            linearLayout.getChildAt(i10).setSelected(i10 == i3);
            i10++;
        }
    }

    @Override // androidx.fragment.app.H
    public final void onDestroy() {
        this.f29714s = null;
        super.onDestroy();
    }

    @Override // com.ugreen.uikit.dialog.BaseDialogFragment, androidx.fragment.app.DialogInterfaceOnCancelListenerC0938w, androidx.fragment.app.H
    public final void onDestroyView() {
        ViewPager2 viewPager2;
        Eb.b bVar = this.f29709n;
        if (bVar != null && (viewPager2 = (ViewPager2) bVar.f1359d) != null) {
            viewPager2.setAdapter(null);
        }
        this.f29709n = null;
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0938w, androidx.fragment.app.H
    public final void onSaveInstanceState(Bundle outState) {
        kotlin.jvm.internal.h.g(outState, "outState");
        outState.putParcelableArrayList("state_device_found_dialog_devices", new ArrayList<>(this.f29710o));
        outState.putInt("state_device_found_dialog_current_position", this.f29711p);
        super.onSaveInstanceState(outState);
    }
}
