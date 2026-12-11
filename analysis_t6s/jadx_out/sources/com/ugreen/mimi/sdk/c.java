package com.ugreen.mimi.sdk;

import io.mimi.sdk.core.model.MimiUser;
import io.mimi.sdk.core.model.tests.MimiTestResults;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function2;
import kotlin.m;
import kotlin.text.q;
import kotlinx.coroutines.flow.InterfaceC2084j;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c implements InterfaceC2084j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29366a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Function2 f29367b;
    public final /* synthetic */ d c;

    public /* synthetic */ c(Function2 function2, d dVar, int i3) {
        this.f29366a = i3;
        this.f29367b = function2;
        this.c = dVar;
    }

    @Override // kotlinx.coroutines.flow.InterfaceC2084j
    public final Object emit(Object obj, Continuation continuation) {
        String anonymousId;
        switch (this.f29366a) {
            case 0:
                MimiUser mimiUser = (MimiUser) ((Oa.a) obj).f3916a;
                String str = null;
                if (mimiUser != null && (anonymousId = mimiUser.getAnonymousId()) != null) {
                    this.c.getClass();
                    String string = q.l1(anonymousId).toString();
                    if (string.length() == 36) {
                        str = string;
                    }
                }
                Object objInvoke = this.f29367b.invoke(str, continuation);
                return objInvoke == CoroutineSingletons.COROUTINE_SUSPENDED ? objInvoke : m.f33901a;
            default:
                MimiTestResults mimiTestResults = (MimiTestResults) ((Oa.a) obj).f3916a;
                this.c.getClass();
                Object objInvoke2 = this.f29367b.invoke(d.n(mimiTestResults), continuation);
                return objInvoke2 == CoroutineSingletons.COROUTINE_SUSPENDED ? objInvoke2 : m.f33901a;
        }
    }
}
