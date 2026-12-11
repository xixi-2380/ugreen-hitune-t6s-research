package com.facebook.react.devsupport;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.AbstractC0872f0;
import androidx.core.view.B;
import androidx.core.view.L0;
import androidx.core.view.W;
import com.facebook.react.R;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.devsupport.interfaces.PerfMonitorOverlayManager;
import com.facebook.react.devsupport.interfaces.TracingState;
import com.facebook.react.devsupport.perfmonitor.PerfMonitorInspectorTargetBinding;
import com.facebook.react.devsupport.perfmonitor.PerfMonitorUpdateListener;
import com.facebook.react.uimanager.DisplayMetricsHolder;
import com.facebook.react.uimanager.PixelUtil;
import com.facebook.react.uimanager.ViewProps;
import com.luck.picture.lib.config.CustomIntentKey;
import com.yalantis.ucrop.view.CropImageView;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.util.Arrays;
import java.util.Locale;
import java.util.WeakHashMap;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 A2\u00020\u00012\u00020\u0002:\u0001AB!\u0012\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000e\u0010\fJ\u0017\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0012\u0010\u0011J'\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u000f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020\u00132\u0006\u0010 \u001a\u00020\u0013H\u0002¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\nH\u0016¢\u0006\u0004\b#\u0010\fJ\u000f\u0010$\u001a\u00020\nH\u0016¢\u0006\u0004\b$\u0010\fJ\u000f\u0010%\u001a\u00020\nH\u0016¢\u0006\u0004\b%\u0010\fJ\u0017\u0010(\u001a\u00020\n2\u0006\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b(\u0010)J\u0017\u0010,\u001a\u00020\n2\u0006\u0010+\u001a\u00020*H\u0016¢\u0006\u0004\b,\u0010-J\u0015\u0010.\u001a\u00020\n2\u0006\u0010'\u001a\u00020&¢\u0006\u0004\b.\u0010)R\u001c\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010/R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u00100R\u0016\u00102\u001a\u0002018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u00104\u001a\u0002018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00103R\u0016\u00105\u001a\u0002018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00103R\u0018\u00106\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0018\u00108\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00107R\u0018\u0010:\u001a\u0004\u0018\u0001098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0016\u0010<\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u0018\u0010?\u001a\u0004\u0018\u00010>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@¨\u0006B"}, d2 = {"Lcom/facebook/react/devsupport/PerfMonitorOverlayViewManager;", "Lcom/facebook/react/devsupport/interfaces/PerfMonitorOverlayManager;", "Lcom/facebook/react/devsupport/perfmonitor/PerfMonitorUpdateListener;", "Landroidx/core/util/g;", "Landroid/content/Context;", "contextSupplier", "Lcom/facebook/react/devsupport/perfmonitor/PerfMonitorInspectorTargetBinding;", "inspectorTarget", "<init>", "(Landroidx/core/util/g;Lcom/facebook/react/devsupport/perfmonitor/PerfMonitorInspectorTargetBinding;)V", "Lkotlin/m;", "ensureInitialized", "()V", "showOverlay", "hideOverlay", com.quick.qt.analytics.pro.j.al, "createDialog", "(Landroid/content/Context;)V", "createButton", "", CustomIntentKey.EXTRA_OFFSET_X, CustomIntentKey.EXTRA_OFFSET_Y, "Landroid/app/Dialog;", "createAnchoredDialog", "(Landroid/content/Context;FF)Landroid/app/Dialog;", "Landroid/widget/LinearLayout;", "createInnerLayout", "(Landroid/content/Context;)Landroid/widget/LinearLayout;", "", "responsivenessScore", "getDurationHighlightColor", "(I)I", "dp", "dpToPx", "(F)F", "enable", "disable", "reset", "Lcom/facebook/react/devsupport/interfaces/TracingState;", "state", "onRecordingStateChanged", "(Lcom/facebook/react/devsupport/interfaces/TracingState;)V", "Lcom/facebook/react/devsupport/perfmonitor/PerfMonitorUpdateListener$LongTaskEventData;", "data", "onNewFocusedEvent", "(Lcom/facebook/react/devsupport/perfmonitor/PerfMonitorUpdateListener$LongTaskEventData;)V", "updateRecordingState", "Landroidx/core/util/g;", "Lcom/facebook/react/devsupport/perfmonitor/PerfMonitorInspectorTargetBinding;", "", "initialized", "Z", ViewProps.ENABLED, "hasInteractionData", "interactionDialog", "Landroid/app/Dialog;", "buttonDialog", "Landroid/widget/TextView;", "durationLabel", "Landroid/widget/TextView;", RtspHeaders.Values.TTL, "I", "Landroid/os/Handler;", "hideAfterTimeoutHandler", "Landroid/os/Handler;", "Companion", "ReactAndroid_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PerfMonitorOverlayViewManager implements PerfMonitorOverlayManager, PerfMonitorUpdateListener {
    private Dialog buttonDialog;
    private final androidx.core.util.g contextSupplier;
    private TextView durationLabel;
    private boolean enabled;
    private boolean hasInteractionData;
    private Handler hideAfterTimeoutHandler;
    private boolean initialized;
    private final PerfMonitorInspectorTargetBinding inspectorTarget;
    private Dialog interactionDialog;
    private int ttl;
    private static final int COLOR_TEXT_GREEN = Color.parseColor("#4AEB2F");
    private static final int COLOR_TEXT_YELLOW = Color.parseColor("#FFAA00");
    private static final int COLOR_TEXT_RED = Color.parseColor("#FF0000");
    private static final int COLOR_OVERLAY_BORDER = Color.parseColor("#6C6C6C");
    private static final float TEXT_SIZE_PRIMARY = 13.0f;
    private static final float TEXT_SIZE_ACCESSORY = 9.0f;
    private static final Typeface TYPEFACE_BOLD = Typeface.create("sans-serif", 1);

    public PerfMonitorOverlayViewManager(androidx.core.util.g contextSupplier, PerfMonitorInspectorTargetBinding perfMonitorInspectorTargetBinding) {
        kotlin.jvm.internal.h.g(contextSupplier, "contextSupplier");
        this.contextSupplier = contextSupplier;
        this.inspectorTarget = perfMonitorInspectorTargetBinding;
    }

    private final Dialog createAnchoredDialog(Context context, float offsetX, final float offsetY) {
        View decorView;
        final Dialog dialog = new Dialog(context, R.style.NoAnimationDialog);
        dialog.requestWindowFeature(1);
        Window window = dialog.getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
        Window window2 = dialog.getWindow();
        if (window2 != null) {
            window2.setDimAmount(CropImageView.DEFAULT_ASPECT_RATIO);
        }
        dialog.setCancelable(false);
        Window window3 = dialog.getWindow();
        if (window3 != null) {
            WindowManager.LayoutParams attributes = window3.getAttributes();
            if (attributes != null) {
                attributes.width = -2;
                attributes.height = -2;
                attributes.gravity = 8388661;
                attributes.x = (int) offsetX;
                attributes.y = (int) offsetY;
            } else {
                attributes = null;
            }
            window3.setAttributes(attributes);
        }
        Window window4 = dialog.getWindow();
        if (window4 != null && (decorView = window4.getDecorView()) != null) {
            B b10 = new B() { // from class: com.facebook.react.devsupport.r
                @Override // androidx.core.view.B
                public final L0 onApplyWindowInsets(View view, L0 l3) {
                    return PerfMonitorOverlayViewManager.createAnchoredDialog$lambda$21$lambda$20(offsetY, dialog, view, l3);
                }
            };
            WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
            W.m(decorView, b10);
        }
        return dialog;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final L0 createAnchoredDialog$lambda$21$lambda$20(float f10, Dialog dialog, View view, L0 windowInsets) {
        kotlin.jvm.internal.h.g(view, "view");
        kotlin.jvm.internal.h.g(windowInsets, "windowInsets");
        p093h0.c cVarG = windowInsets.f12715a.g(519);
        kotlin.jvm.internal.h.f(cVarG, "getInsets(...)");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        kotlin.jvm.internal.h.e(layoutParams, "null cannot be cast to non-null type android.view.WindowManager.LayoutParams");
        WindowManager.LayoutParams layoutParams2 = (WindowManager.LayoutParams) layoutParams;
        layoutParams2.y = cVarG.f30716b + ((int) f10);
        Window window = dialog.getWindow();
        if (window != null) {
            window.setAttributes(layoutParams2);
        }
        return L0.f12714b;
    }

    private final void createButton(Context context) {
        LinearLayout linearLayoutCreateInnerLayout = createInnerLayout(context);
        TextView textView = new TextView(context);
        textView.setText("Analyze");
        textView.setTextSize(TEXT_SIZE_PRIMARY);
        textView.setTextColor(-1);
        Typeface typeface = TYPEFACE_BOLD;
        textView.setTypeface(typeface);
        linearLayoutCreateInnerLayout.addView(textView);
        TextView textView2 = new TextView(context);
        textView2.setText("cmd + A");
        textView2.setTextSize(TEXT_SIZE_ACCESSORY);
        textView2.setTextColor(-1);
        textView2.setAlpha(0.7f);
        textView2.setTypeface(typeface);
        linearLayoutCreateInnerLayout.addView(textView2);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setPadding((int) dpToPx(8.0f), (int) dpToPx(16.0f), (int) dpToPx(16.0f), (int) dpToPx(8.0f));
        linearLayout.addView(linearLayoutCreateInnerLayout);
        linearLayout.setOnClickListener(new c(this, 2));
        Dialog dialogCreateAnchoredDialog = createAnchoredDialog(context, dpToPx(CropImageView.DEFAULT_ASPECT_RATIO), dpToPx(CropImageView.DEFAULT_ASPECT_RATIO));
        dialogCreateAnchoredDialog.setContentView(linearLayout);
        Window window = dialogCreateAnchoredDialog.getWindow();
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            if (attributes != null) {
                attributes.flags |= 8;
            } else {
                attributes = null;
            }
            window.setAttributes(attributes);
        }
        this.buttonDialog = dialogCreateAnchoredDialog;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createButton$lambda$13$lambda$12(PerfMonitorOverlayViewManager perfMonitorOverlayViewManager, View view) {
        PerfMonitorInspectorTargetBinding perfMonitorInspectorTargetBinding = perfMonitorOverlayViewManager.inspectorTarget;
        if (perfMonitorInspectorTargetBinding != null) {
            perfMonitorInspectorTargetBinding.pauseAndAnalyzeBackgroundTrace();
        }
    }

    private final void createDialog(Context context) {
        LinearLayout linearLayoutCreateInnerLayout = createInnerLayout(context);
        TextView textView = new TextView(context);
        float f10 = TEXT_SIZE_PRIMARY;
        textView.setTextSize(f10);
        textView.setText("Long Task");
        textView.setTextColor(-1);
        Typeface typeface = TYPEFACE_BOLD;
        textView.setTypeface(typeface);
        TextView textView2 = new TextView(context);
        textView2.setTextSize(f10);
        textView2.setTextColor(COLOR_TEXT_GREEN);
        textView2.setTypeface(typeface);
        this.durationLabel = textView2;
        linearLayoutCreateInnerLayout.addView(textView);
        linearLayoutCreateInnerLayout.addView(this.durationLabel);
        Dialog dialogCreateAnchoredDialog = createAnchoredDialog(context, dpToPx(140.0f), dpToPx(16.0f));
        dialogCreateAnchoredDialog.setContentView(linearLayoutCreateInnerLayout);
        Window window = dialogCreateAnchoredDialog.getWindow();
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            if (attributes != null) {
                attributes.flags |= 24;
            } else {
                attributes = null;
            }
            window.setAttributes(attributes);
        }
        this.interactionDialog = dialogCreateAnchoredDialog;
    }

    private final LinearLayout createInnerLayout(Context context) {
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        int iDpToPx = (int) dpToPx(14.0f);
        int iDpToPx2 = (int) dpToPx(8.0f);
        linearLayout.setPadding(iDpToPx, iDpToPx2, iDpToPx, iDpToPx2);
        linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(-16777216);
        gradientDrawable.setCornerRadius(dpToPx(14.5f));
        gradientDrawable.setAlpha(204);
        gradientDrawable.setStroke((int) dpToPx(1.0f), COLOR_OVERLAY_BORDER);
        linearLayout.setBackground(gradientDrawable);
        linearLayout.setShowDividers(2);
        linearLayout.setDividerDrawable(new ColorDrawable() { // from class: com.facebook.react.devsupport.PerfMonitorOverlayViewManager$createInnerLayout$1$2
            {
                super(0);
            }

            @Override // android.graphics.drawable.Drawable
            public int getIntrinsicWidth() {
                return (int) this.this$0.dpToPx(8.0f);
            }
        });
        return linearLayout;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void disable$lambda$1(PerfMonitorOverlayViewManager perfMonitorOverlayViewManager) {
        perfMonitorOverlayViewManager.enabled = false;
        perfMonitorOverlayViewManager.hideOverlay();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final float dpToPx(float dp) {
        return PixelUtil.toPixelFromDIP(dp);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void enable$lambda$0(PerfMonitorOverlayViewManager perfMonitorOverlayViewManager) {
        perfMonitorOverlayViewManager.enabled = true;
        if (perfMonitorOverlayViewManager.hasInteractionData) {
            perfMonitorOverlayViewManager.showOverlay();
        }
    }

    private final void ensureInitialized() {
        Context context;
        if (this.initialized || (context = (Context) this.contextSupplier.get()) == null) {
            return;
        }
        DisplayMetricsHolder.initDisplayMetricsIfNotInitialized(context);
        createDialog(context);
        createButton(context);
        this.initialized = true;
    }

    private final int getDurationHighlightColor(int responsivenessScore) {
        if (responsivenessScore != 2) {
            return responsivenessScore != 3 ? COLOR_TEXT_GREEN : COLOR_TEXT_RED;
        }
        return COLOR_TEXT_YELLOW;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void hideOverlay() {
        Dialog dialog = this.interactionDialog;
        if (dialog != null) {
            dialog.hide();
        }
        Dialog dialog2 = this.buttonDialog;
        if (dialog2 != null) {
            dialog2.hide();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onNewFocusedEvent$lambda$4(PerfMonitorOverlayViewManager perfMonitorOverlayViewManager, PerfMonitorUpdateListener.LongTaskEventData longTaskEventData) {
        perfMonitorOverlayViewManager.ensureInitialized();
        TextView textView = perfMonitorOverlayViewManager.durationLabel;
        if (textView != null) {
            textView.setText(String.format(Locale.US, "%d ms", Arrays.copyOf(new Object[]{Integer.valueOf(longTaskEventData.getDurationMs())}, 1)));
        }
        TextView textView2 = perfMonitorOverlayViewManager.durationLabel;
        if (textView2 != null) {
            textView2.setTextColor(perfMonitorOverlayViewManager.getDurationHighlightColor(longTaskEventData.getResponsivenessScore()));
        }
        perfMonitorOverlayViewManager.hasInteractionData = true;
        perfMonitorOverlayViewManager.ttl = longTaskEventData.getTtl();
        Handler handler = perfMonitorOverlayViewManager.hideAfterTimeoutHandler;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        if (perfMonitorOverlayViewManager.enabled) {
            perfMonitorOverlayViewManager.showOverlay();
            if (perfMonitorOverlayViewManager.ttl > 0) {
                if (perfMonitorOverlayViewManager.hideAfterTimeoutHandler == null) {
                    perfMonitorOverlayViewManager.hideAfterTimeoutHandler = new Handler(Looper.getMainLooper());
                }
                Handler handler2 = perfMonitorOverlayViewManager.hideAfterTimeoutHandler;
                if (handler2 != null) {
                    handler2.postDelayed(new q(perfMonitorOverlayViewManager, 2), perfMonitorOverlayViewManager.ttl);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void reset$lambda$2(PerfMonitorOverlayViewManager perfMonitorOverlayViewManager) {
        perfMonitorOverlayViewManager.hasInteractionData = false;
        perfMonitorOverlayViewManager.hideOverlay();
    }

    private final void showOverlay() {
        Dialog dialog = this.interactionDialog;
        if (dialog != null) {
            dialog.show();
        }
        Dialog dialog2 = this.buttonDialog;
        if (dialog2 != null) {
            dialog2.show();
        }
    }

    @Override // com.facebook.react.devsupport.interfaces.PerfMonitorOverlayManager
    public void disable() {
        UiThreadUtil.runOnUiThread(new q(this, 1));
    }

    @Override // com.facebook.react.devsupport.interfaces.PerfMonitorOverlayManager
    public void enable() {
        UiThreadUtil.runOnUiThread(new q(this, 0));
    }

    @Override // com.facebook.react.devsupport.perfmonitor.PerfMonitorUpdateListener
    public void onNewFocusedEvent(PerfMonitorUpdateListener.LongTaskEventData data) {
        kotlin.jvm.internal.h.g(data, "data");
        UiThreadUtil.runOnUiThread(new d(5, this, data));
    }

    @Override // com.facebook.react.devsupport.perfmonitor.PerfMonitorUpdateListener
    public void onRecordingStateChanged(TracingState state) {
        kotlin.jvm.internal.h.g(state, "state");
    }

    @Override // com.facebook.react.devsupport.interfaces.PerfMonitorOverlayManager
    public void reset() {
        UiThreadUtil.runOnUiThread(new q(this, 3));
    }

    public final void updateRecordingState(TracingState state) {
        kotlin.jvm.internal.h.g(state, "state");
    }
}
