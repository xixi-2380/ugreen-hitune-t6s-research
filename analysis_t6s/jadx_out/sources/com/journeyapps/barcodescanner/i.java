package com.journeyapps.barcodescanner;

import android.content.DialogInterface;
import io.mimi.sdk.authflow.step.signup.result.SignUpResultContentSection;
import io.mimi.sdk.testflow.steps.completed.sidecompleted.TestSideCompletedContentSection;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class i implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23652a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f23653b;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ i(p051dc.a aVar) {
        this.f23652a = 5;
        this.f23653b = (Lambda) aVar;
    }

    /* JADX WARN: Type inference failed for: r2v8, types: [dc.a, kotlin.jvm.internal.Lambda] */
    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i3) {
        switch (this.f23652a) {
            case 0:
                ((k) this.f23653b).f23657a.finish();
                return;
            case 1:
                io.mimi.sdk.authflow.fragment.connectdevice.j this$0 = (io.mimi.sdk.authflow.fragment.connectdevice.j) this.f23653b;
                kotlin.jvm.internal.h.g(this$0, "this$0");
                this$0.l();
                return;
            case 2:
                io.mimi.sdk.authflow.fragment.connectdevice.k this$1 = (io.mimi.sdk.authflow.fragment.connectdevice.k) this.f23653b;
                kotlin.jvm.internal.h.g(this$1, "this$0");
                this$1.l();
                return;
            case 3:
                SignUpResultContentSection this$2 = (SignUpResultContentSection) this.f23653b;
                kotlin.jvm.internal.h.g(this$2, "this$0");
                Function1 function1 = this$2.f31286d;
                if (function1 != null) {
                    function1.invoke(null);
                    return;
                } else {
                    kotlin.jvm.internal.h.n("close");
                    throw null;
                }
            case 4:
                TestSideCompletedContentSection this$3 = (TestSideCompletedContentSection) this.f23653b;
                kotlin.jvm.internal.h.g(this$3, "this$0");
                p051dc.a aVar = this$3.c;
                if (aVar != null) {
                    aVar.invoke();
                    return;
                } else {
                    kotlin.jvm.internal.h.n("dialogPositiveButtonClicked");
                    throw null;
                }
            default:
                ?? r3 = (Lambda) this.f23653b;
                dialogInterface.dismiss();
                r3.invoke();
                return;
        }
    }

    public /* synthetic */ i(Object obj, int i3) {
        this.f23652a = i3;
        this.f23653b = obj;
    }
}
