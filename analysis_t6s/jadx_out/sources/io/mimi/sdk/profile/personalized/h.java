package io.mimi.sdk.profile.personalized;

import android.widget.SeekBar;
import io.mimi.sdk.profile.processing.u;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class h implements SeekBar.OnSeekBarChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Function1 f31872a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ u f31873b;

    public h(Function1 function1, u uVar) {
        this.f31872a = function1;
        this.f31873b = uVar;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(SeekBar seekBar, int i3, boolean z10) {
        this.f31872a.invoke(Integer.valueOf(i3));
        if (z10) {
            this.f31873b.l(i3);
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(SeekBar seekBar) {
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(SeekBar seekBar) {
    }
}
