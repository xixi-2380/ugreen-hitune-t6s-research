package io.mimi.sdk.profile.cards;

import io.mimi.sdk.core.model.tests.MimiTestResults;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.reflect.y;
import kotlinx.coroutines.flow.InterfaceC2084j;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class g implements InterfaceC2084j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC2084j f31751a;

    public g(InterfaceC2084j interfaceC2084j, i iVar) {
        this.f31751a = interfaceC2084j;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.InterfaceC2084j
    public final Object emit(Object obj, Continuation continuation) {
        PttTestResultsCardViewModel$special$$inlined$map$1$2$1 pttTestResultsCardViewModel$special$$inlined$map$1$2$1;
        if (continuation instanceof PttTestResultsCardViewModel$special$$inlined$map$1$2$1) {
            pttTestResultsCardViewModel$special$$inlined$map$1$2$1 = (PttTestResultsCardViewModel$special$$inlined$map$1$2$1) continuation;
            int i3 = pttTestResultsCardViewModel$special$$inlined$map$1$2$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                pttTestResultsCardViewModel$special$$inlined$map$1$2$1.label = i3 - Integer.MIN_VALUE;
            } else {
                pttTestResultsCardViewModel$special$$inlined$map$1$2$1 = new PttTestResultsCardViewModel$special$$inlined$map$1$2$1(this, continuation);
            }
        } else {
            pttTestResultsCardViewModel$special$$inlined$map$1$2$1 = new PttTestResultsCardViewModel$special$$inlined$map$1$2$1(this, continuation);
        }
        Object obj2 = pttTestResultsCardViewModel$special$$inlined$map$1$2$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = pttTestResultsCardViewModel$special$$inlined$map$1$2$1.label;
        if (i10 == 0) {
            kotlin.f.b(obj2);
            MimiTestResults.MimiPTTTestResult mimiPTTTestResult = (MimiTestResults.MimiPTTTestResult) obj;
            y[] yVarArr = i.f31754d;
            Object eVar = mimiPTTTestResult != null ? new e(mimiPTTTestResult) : d.f31749a;
            pttTestResultsCardViewModel$special$$inlined$map$1$2$1.label = 1;
            if (this.f31751a.emit(eVar, pttTestResultsCardViewModel$special$$inlined$map$1$2$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj2);
        }
        return kotlin.m.f33901a;
    }
}
