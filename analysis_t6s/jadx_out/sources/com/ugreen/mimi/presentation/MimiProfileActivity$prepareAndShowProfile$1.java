package com.ugreen.mimi.presentation;

import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.fragment.app.AbstractC0924k0;
import androidx.fragment.app.C0903a;
import androidx.fragment.app.C0904a0;
import com.ugreen.iot.R;
import com.ugreen.mimi.api.h;
import io.mimi.sdk.profile.MimiProfileFragment;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.f;
import kotlin.jvm.functions.Function2;
import kotlin.m;
import kotlinx.coroutines.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.mimi.presentation.MimiProfileActivity$prepareAndShowProfile$1", f = "MimiProfileActivity.kt", l = {119}, m = "invokeSuspend")
final class MimiProfileActivity$prepareAndShowProfile$1 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ MimiProfileActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MimiProfileActivity$prepareAndShowProfile$1(MimiProfileActivity mimiProfileActivity, Continuation<? super MimiProfileActivity$prepareAndShowProfile$1> continuation) {
        super(2, continuation);
        this.this$0 = mimiProfileActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<m> create(Object obj, Continuation<?> continuation) {
        return new MimiProfileActivity$prepareAndShowProfile$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objE;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 == 0) {
            f.b(obj);
            h hVar = h.f29332a;
            this.label = 1;
            objE = hVar.e(this);
            if (objE == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f.b(obj);
            objE = ((Result) obj).getValue();
        }
        MimiProfileActivity mimiProfileActivity = this.this$0;
        if (Result.m715isSuccessimpl(objE)) {
            int i10 = MimiProfileActivity.j;
            if (!mimiProfileActivity.isFinishing()) {
                View view = mimiProfileActivity.f29336e;
                if (view == null) {
                    kotlin.jvm.internal.h.n("loadingContainer");
                    throw null;
                }
                view.setVisibility(8);
                View view2 = mimiProfileActivity.f29335d;
                if (view2 == null) {
                    kotlin.jvm.internal.h.n("container");
                    throw null;
                }
                view2.setVisibility(0);
                if (mimiProfileActivity.getSupportFragmentManager().D(R.id.mimi_container_fragment) == null) {
                    AbstractC0924k0 supportFragmentManager = mimiProfileActivity.getSupportFragmentManager();
                    kotlin.jvm.internal.h.f(supportFragmentManager, "getSupportFragmentManager(...)");
                    C0903a c0903a = new C0903a(supportFragmentManager);
                    c0903a.f13129r = true;
                    C0904a0 c0904a0 = c0903a.f13115a;
                    if (c0904a0 == null) {
                        throw new IllegalStateException("Creating a Fragment requires that this FragmentTransaction was built with FragmentManager.beginTransaction()");
                    }
                    if (c0903a.f13116b == null) {
                        throw new IllegalStateException("The FragmentManager must be attached to itshost to create a Fragment");
                    }
                    c0903a.e(R.id.mimi_container_fragment, c0904a0.a(MimiProfileFragment.class.getName()), null);
                    c0903a.i();
                }
            }
        }
        MimiProfileActivity mimiProfileActivity2 = this.this$0;
        if (Result.m711exceptionOrNullimpl(objE) != null) {
            ProgressBar progressBar = mimiProfileActivity2.f29337f;
            if (progressBar == null) {
                kotlin.jvm.internal.h.n("loadingProgress");
                throw null;
            }
            progressBar.setVisibility(8);
            TextView textView = mimiProfileActivity2.f29338g;
            if (textView == null) {
                kotlin.jvm.internal.h.n("loadingMessage");
                throw null;
            }
            textView.setText(R.string.mimi_profile_retry_message);
            View view3 = mimiProfileActivity2.f29339h;
            if (view3 == null) {
                kotlin.jvm.internal.h.n("retryButton");
                throw null;
            }
            view3.setVisibility(0);
        }
        return m.f33901a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(B b10, Continuation<? super m> continuation) {
        return ((MimiProfileActivity$prepareAndShowProfile$1) create(b10, continuation)).invokeSuspend(m.f33901a);
    }
}
