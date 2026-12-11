package com.ugreen.iot.ui.fragment.datamanager;

import java.util.List;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlinx.coroutines.flow.InterfaceC2084j;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class n implements InterfaceC2084j, kotlin.jvm.internal.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LanguagePackFragment f28713a;

    public n(LanguagePackFragment languagePackFragment) {
        this.f28713a = languagePackFragment;
    }

    @Override // kotlinx.coroutines.flow.InterfaceC2084j
    public final Object emit(Object obj, Continuation continuation) {
        Object objInvokeSuspend$updateLanguagePacksList = LanguagePackFragment$initObserver$1.invokeSuspend$updateLanguagePacksList(this.f28713a, (List) obj, continuation);
        return objInvokeSuspend$updateLanguagePacksList == CoroutineSingletons.COROUTINE_SUSPENDED ? objInvokeSuspend$updateLanguagePacksList : kotlin.m.f33901a;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof InterfaceC2084j) && (obj instanceof kotlin.jvm.internal.e)) {
            return getFunctionDelegate().equals(((kotlin.jvm.internal.e) obj).getFunctionDelegate());
        }
        return false;
    }

    @Override // kotlin.jvm.internal.e
    public final kotlin.a getFunctionDelegate() {
        return new AdaptedFunctionReference(2, this.f28713a, LanguagePackFragment.class, "updateLanguagePacksList", "updateLanguagePacksList(Ljava/util/List;)V", 4);
    }

    public final int hashCode() {
        return getFunctionDelegate().hashCode();
    }
}
