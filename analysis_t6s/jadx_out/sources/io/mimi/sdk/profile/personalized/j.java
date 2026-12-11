package io.mimi.sdk.profile.personalized;

import android.view.View;
import androidx.appcompat.widget.SwitchCompat;
import androidx.p011lifecycle.C;
import androidx.p011lifecycle.Lifecycle$State;
import io.mimi.sdk.profile.o;
import io.mimi.sdk.profile.processing.u;
import io.mimi.sdk.testflow.shared.ThumbColorableSeekBar;
import java.util.regex.Pattern;
import kotlin.jvm.functions.Function1;
import kotlin.m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class j {
    public static final void a(View view, boolean z10) {
        view.setEnabled(z10);
        view.setAlpha(view.isEnabled() ? 1.0f : 0.3f);
    }

    public static final void b(C owner, final u viewModel, final SwitchCompat switchCompat, final ThumbColorableSeekBar thumbColorableSeekBar, p060e5.h errorSnackbar, final Function1 function1, Function1 function2) {
        kotlin.jvm.internal.h.g(owner, "owner");
        kotlin.jvm.internal.h.g(viewModel, "viewModel");
        kotlin.jvm.internal.h.g(errorSnackbar, "errorSnackbar");
        thumbColorableSeekBar.setOnSeekBarChangeListener(new h(function2, viewModel));
        Pattern pattern = io.mimi.sdk.ux.util.e.f32615a;
        io.mimi.sdk.ux.util.e.a(switchCompat, new p051dc.a() { // from class: io.mimi.sdk.profile.personalized.UtilsKt$bindProcessingViewModel$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // p051dc.a
            public /* bridge */ /* synthetic */ Object invoke() {
                m599invoke();
                return m.f33901a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m599invoke() {
                boolean zIsChecked = switchCompat.isChecked();
                function1.invoke(Boolean.valueOf(zIsChecked));
                thumbColorableSeekBar.setEnabled(zIsChecked);
                viewModel.k(zIsChecked);
            }
        });
        o.d(owner, Lifecycle$State.CREATED, new UtilsKt$bindProcessingViewModel$5(viewModel, switchCompat, thumbColorableSeekBar, function1, function2, errorSnackbar, null));
    }
}
