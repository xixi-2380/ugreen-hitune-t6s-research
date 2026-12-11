package io.mimi.sdk.profile.personalized;

import android.widget.SeekBar;
import androidx.appcompat.widget.SwitchCompat;
import io.mimi.sdk.profile.processing.u;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.m;
import kotlinx.coroutines.flow.G0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/m;", "<anonymous>", "()V"}, k = 3, mv = {1, 8, 0})
@Wb.c(c = "io.mimi.sdk.profile.personalized.UtilsKt$bindProcessingViewModel$5", f = "Utils.kt", l = {102}, m = "invokeSuspend")
final class UtilsKt$bindProcessingViewModel$5 extends SuspendLambda implements Function1 {
    final /* synthetic */ p060e5.h $errorSnackbar;
    final /* synthetic */ SeekBar $intensitySeekBar;
    final /* synthetic */ SwitchCompat $isEnabledToggleButton;
    final /* synthetic */ Function1 $onIntensityProgressChange;
    final /* synthetic */ Function1 $onIsEnabledChange;
    final /* synthetic */ u $viewModel;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UtilsKt$bindProcessingViewModel$5(u uVar, SwitchCompat switchCompat, SeekBar seekBar, Function1 function1, Function1 function2, p060e5.h hVar, Continuation<? super UtilsKt$bindProcessingViewModel$5> continuation) {
        super(1, continuation);
        this.$viewModel = uVar;
        this.$isEnabledToggleButton = switchCompat;
        this.$intensitySeekBar = seekBar;
        this.$onIsEnabledChange = function1;
        this.$onIntensityProgressChange = function2;
        this.$errorSnackbar = hVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<m> create(Continuation<?> continuation) {
        return new UtilsKt$bindProcessingViewModel$5(this.$viewModel, this.$isEnabledToggleButton, this.$intensitySeekBar, this.$onIsEnabledChange, this.$onIntensityProgressChange, this.$errorSnackbar, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 == 0) {
            kotlin.f.b(obj);
            G0 g3 = this.$viewModel.f31906f;
            i iVar = new i(this.$isEnabledToggleButton, this.$intensitySeekBar, this.$onIsEnabledChange, this.$onIntensityProgressChange, this.$errorSnackbar);
            this.label = 1;
            if (g3.f35163a.c(iVar, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
        }
        throw new KotlinNothingValueException();
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super m> continuation) {
        return ((UtilsKt$bindProcessingViewModel$5) create(continuation)).invokeSuspend(m.f33901a);
    }
}
