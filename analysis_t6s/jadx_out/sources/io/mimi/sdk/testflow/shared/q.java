package io.mimi.sdk.testflow.shared;

import android.widget.SeekBar;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class q implements SeekBar.OnSeekBarChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32226a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f32227b;

    public /* synthetic */ q(Object obj, int i3) {
        this.f32226a = i3;
        this.f32227b = obj;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(SeekBar seekBar, int i3, boolean z10) {
        switch (this.f32226a) {
            case 0:
                VolumeAdjustmentSeekBar volumeAdjustmentSeekBar = (VolumeAdjustmentSeekBar) this.f32227b;
                if (z10) {
                    volumeAdjustmentSeekBar.getAudioManager().setStreamVolume(3, i3, 0);
                }
                SeekBar.OnSeekBarChangeListener onSeekBarChangeListener = volumeAdjustmentSeekBar.f32121d;
                if (onSeekBarChangeListener != null) {
                    onSeekBarChangeListener.onProgressChanged(seekBar, i3, z10);
                }
                break;
            default:
                ((Function2) this.f32227b).invoke(Integer.valueOf(i3), Boolean.valueOf(z10));
                break;
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(SeekBar seekBar) {
        switch (this.f32226a) {
            case 0:
                kotlin.jvm.internal.h.g(seekBar, "seekBar");
                SeekBar.OnSeekBarChangeListener onSeekBarChangeListener = ((VolumeAdjustmentSeekBar) this.f32227b).f32121d;
                if (onSeekBarChangeListener != null) {
                    onSeekBarChangeListener.onStartTrackingTouch(seekBar);
                }
                break;
            default:
                kotlin.jvm.internal.h.g(seekBar, "seekBar");
                break;
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(SeekBar seekBar) {
        switch (this.f32226a) {
            case 0:
                kotlin.jvm.internal.h.g(seekBar, "seekBar");
                SeekBar.OnSeekBarChangeListener onSeekBarChangeListener = ((VolumeAdjustmentSeekBar) this.f32227b).f32121d;
                if (onSeekBarChangeListener != null) {
                    onSeekBarChangeListener.onStopTrackingTouch(seekBar);
                }
                break;
            default:
                kotlin.jvm.internal.h.g(seekBar, "seekBar");
                break;
        }
    }
}
