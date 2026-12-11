package io.mimi.sdk.testflow.shared;

import android.content.Context;
import android.media.AudioManager;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.SeekBar;
import com.quick.qt.analytics.pro.az;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006R\u001b\u0010\f\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001b\u0010\u0011\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\t\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lio/mimi/sdk/testflow/shared/VolumeAdjustmentSeekBar;", "Lio/mimi/sdk/testflow/shared/ThumbColorableSeekBar;", "Landroid/widget/SeekBar$OnSeekBarChangeListener;", "l", "Lkotlin/m;", "setOnSeekBarChangeListener", "(Landroid/widget/SeekBar$OnSeekBarChangeListener;)V", "Lio/mimi/sdk/testflow/util/k;", "b", "Lkotlin/Lazy;", "getMediaVolumeObserver", "()Lio/mimi/sdk/testflow/util/k;", "mediaVolumeObserver", "Landroid/media/AudioManager;", az.aF, "getAudioManager", "()Landroid/media/AudioManager;", "audioManager", "libtestflow_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class VolumeAdjustmentSeekBar extends ThumbColorableSeekBar {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public final Lazy mediaVolumeObserver;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Lazy audioManager;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public SeekBar.OnSeekBarChangeListener f32121d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VolumeAdjustmentSeekBar(final Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        kotlin.jvm.internal.h.g(context, "context");
        this.mediaVolumeObserver = kotlin.d.b(new p051dc.a() { // from class: io.mimi.sdk.testflow.shared.VolumeAdjustmentSeekBar$mediaVolumeObserver$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // p051dc.a
            public final io.mimi.sdk.testflow.util.k invoke() {
                return new io.mimi.sdk.testflow.util.k(context);
            }
        });
        this.audioManager = kotlin.d.b(new p051dc.a() { // from class: io.mimi.sdk.testflow.shared.VolumeAdjustmentSeekBar$audioManager$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // p051dc.a
            public final AudioManager invoke() {
                Object systemService = context.getSystemService("audio");
                kotlin.jvm.internal.h.e(systemService, "null cannot be cast to non-null type android.media.AudioManager");
                return (AudioManager) systemService;
            }
        });
        super.setOnSeekBarChangeListener(new q(this, 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AudioManager getAudioManager() {
        return (AudioManager) this.audioManager.getValue();
    }

    private final io.mimi.sdk.testflow.util.k getMediaVolumeObserver() {
        return (io.mimi.sdk.testflow.util.k) this.mediaVolumeObserver.getValue();
    }

    public final void c() {
        getMediaVolumeObserver().a();
    }

    @Override // android.widget.ProgressBar, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        getMediaVolumeObserver().b(new Function2() { // from class: io.mimi.sdk.testflow.shared.VolumeAdjustmentSeekBar.onAttachedToWindow.1
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke(((Number) obj).intValue(), ((Number) obj2).intValue());
                return kotlin.m.f33901a;
            }

            public final void invoke(int i3, int i10) {
                VolumeAdjustmentSeekBar.this.setMax(i10);
                VolumeAdjustmentSeekBar.this.setProgress(i3);
                VolumeAdjustmentSeekBar.this.setKeyProgressIncrement(1);
            }
        });
    }

    @Override // android.widget.ProgressBar, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getMediaVolumeObserver().c();
    }

    @Override // android.widget.AbsSeekBar, android.view.View
    public final boolean onTouchEvent(MotionEvent event) {
        kotlin.jvm.internal.h.g(event, "event");
        int pointerId = event.getPointerId(event.getActionIndex());
        boolean z10 = event.getActionMasked() == 1 || event.getActionMasked() == 6;
        boolean z11 = event.getPointerCount() > 1;
        if (pointerId > 0) {
            return false;
        }
        if (pointerId != 0 || !z10 || !z11) {
            return super.onTouchEvent(event);
        }
        event.setAction(3);
        return super.onTouchEvent(event);
    }

    @Override // android.widget.SeekBar
    public void setOnSeekBarChangeListener(SeekBar.OnSeekBarChangeListener l3) {
        this.f32121d = l3;
    }
}
