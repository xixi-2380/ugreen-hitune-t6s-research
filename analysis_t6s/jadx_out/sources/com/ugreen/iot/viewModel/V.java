package com.ugreen.iot.viewModel;

import android.content.Context;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class V extends C1620h {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final androidx.p011lifecycle.b0 f29183e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Lazy f29184f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Lazy f29185g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Lazy f29186h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Lazy f29187i;

    public V(androidx.p011lifecycle.b0 savedStateHandle) {
        kotlin.jvm.internal.h.g(savedStateHandle, "savedStateHandle");
        this.f29183e = savedStateHandle;
        this.f29184f = kotlin.d.b(new C(1));
        final int i3 = 0;
        this.f29185g = kotlin.d.b(new p051dc.a(this) { // from class: com.ugreen.iot.viewModel.U

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ V f29182b;

            {
                this.f29182b = this;
            }

            @Override // p051dc.a
            public final Object invoke() {
                switch (i3) {
                    case 0:
                        return this.f29182b.f29183e.c("languagePacksFlow", EmptyList.INSTANCE);
                    case 1:
                        return this.f29182b.f29183e.c("selectCountFlow", 0);
                    default:
                        return this.f29182b.f29183e.c("pageTypeFlow", 1);
                }
            }
        });
        final int i10 = 1;
        this.f29186h = kotlin.d.b(new p051dc.a(this) { // from class: com.ugreen.iot.viewModel.U

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ V f29182b;

            {
                this.f29182b = this;
            }

            @Override // p051dc.a
            public final Object invoke() {
                switch (i10) {
                    case 0:
                        return this.f29182b.f29183e.c("languagePacksFlow", EmptyList.INSTANCE);
                    case 1:
                        return this.f29182b.f29183e.c("selectCountFlow", 0);
                    default:
                        return this.f29182b.f29183e.c("pageTypeFlow", 1);
                }
            }
        });
        final int i11 = 2;
        this.f29187i = kotlin.d.b(new p051dc.a(this) { // from class: com.ugreen.iot.viewModel.U

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ V f29182b;

            {
                this.f29182b = this;
            }

            @Override // p051dc.a
            public final Object invoke() {
                switch (i11) {
                    case 0:
                        return this.f29182b.f29183e.c("languagePacksFlow", EmptyList.INSTANCE);
                    case 1:
                        return this.f29182b.f29183e.c("selectCountFlow", 0);
                    default:
                        return this.f29182b.f29183e.c("pageTypeFlow", 1);
                }
            }
        });
    }

    public final Object l(Context context, List list, String str, Continuation continuation) throws Throwable {
        Object objN = kotlinx.coroutines.D.N(kotlinx.coroutines.L.f35055b, new LanguagePacksVM$deleteLanguagePacks$2(list, this, context, str, null), continuation);
        return objN == CoroutineSingletons.COROUTINE_SUSPENDED ? objN : kotlin.m.f33901a;
    }

    public final Object m(SuspendLambda suspendLambda) throws Throwable {
        Object objN = kotlinx.coroutines.D.N(kotlinx.coroutines.L.f35055b, new LanguagePacksVM$loadLanguagePacks$2(this, null), suspendLambda);
        return objN == CoroutineSingletons.COROUTINE_SUSPENDED ? objN : kotlin.m.f33901a;
    }

    public final void n(int i3) {
        this.f29183e.d(Integer.valueOf(i3), "selectCountFlow");
    }
}
