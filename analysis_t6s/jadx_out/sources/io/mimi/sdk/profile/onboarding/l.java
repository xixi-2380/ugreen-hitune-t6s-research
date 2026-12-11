package io.mimi.sdk.profile.onboarding;

import io.mimi.sdk.core.model.tests.MimiTestResultIssue;
import io.mimi.sdk.core.model.tests.MimiTestResultIssueReason;
import io.mimi.sdk.core.model.tests.MimiTestResults;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.EmptySet;
import kotlin.collections.y;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.flow.InterfaceC2084j;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class l implements InterfaceC2084j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC2084j f31819a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ m f31820b;

    public l(InterfaceC2084j interfaceC2084j, m mVar) {
        this.f31819a = interfaceC2084j;
        this.f31820b = mVar;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0074  */
    /* JADX WARN: Code duplicated, block: B:37:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:53:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:55:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:57:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:58:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:60:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:61:0x0102  */
    /* JADX WARN: Code duplicated, block: B:64:0x0107  */
    /* JADX WARN: Code duplicated, block: B:66:0x010f  */
    /* JADX WARN: Code duplicated, block: B:68:0x011c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.InterfaceC2084j
    public final Object emit(Object obj, Continuation continuation) {
        ResultIssuesCardViewModel$special$$inlined$map$1$2$1 resultIssuesCardViewModel$special$$inlined$map$1$2$1;
        Collection collectionJ1;
        Collection collectionJ2;
        Pair pair;
        MimiTestResults.MimiPTTTestResult ptt;
        MimiTestResults.MimiMTTestResult mt;
        long timestamp;
        long timestamp2;
        List<MimiTestResults.MimiPTTTestResultData> results;
        List<MimiTestResults.MimiMTTestResultData> results2;
        if (continuation instanceof ResultIssuesCardViewModel$special$$inlined$map$1$2$1) {
            resultIssuesCardViewModel$special$$inlined$map$1$2$1 = (ResultIssuesCardViewModel$special$$inlined$map$1$2$1) continuation;
            int i3 = resultIssuesCardViewModel$special$$inlined$map$1$2$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                resultIssuesCardViewModel$special$$inlined$map$1$2$1.label = i3 - Integer.MIN_VALUE;
            } else {
                resultIssuesCardViewModel$special$$inlined$map$1$2$1 = new ResultIssuesCardViewModel$special$$inlined$map$1$2$1(this, continuation);
            }
        } else {
            resultIssuesCardViewModel$special$$inlined$map$1$2$1 = new ResultIssuesCardViewModel$special$$inlined$map$1$2$1(this, continuation);
        }
        Object obj2 = resultIssuesCardViewModel$special$$inlined$map$1$2$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = resultIssuesCardViewModel$special$$inlined$map$1$2$1.label;
        if (i10 == 0) {
            kotlin.f.b(obj2);
            MimiTestResults mimiTestResults = (MimiTestResults) ((Oa.a) obj).f3916a;
            p258ub.a aVar = null;
            if (mimiTestResults != null) {
                ((io.mimi.sdk.profile.usecase.m) this.f31820b.c).getClass();
                MimiTestResults.MimiMTTestResult mt2 = mimiTestResults.getMt();
                if (mt2 == null || (results2 = mt2.getResults()) == null) {
                    collectionJ1 = EmptySet.INSTANCE;
                } else {
                    ArrayList arrayList = new ArrayList();
                    Iterator<T> it = results2.iterator();
                    while (it.hasNext()) {
                        y.l0(kotlin.reflect.full.a.G((MimiTestResults.MimiMTTestResultData) it.next()), arrayList);
                    }
                    collectionJ1 = kotlin.collections.s.j1(arrayList);
                    if (collectionJ1 == null) {
                        collectionJ1 = EmptySet.INSTANCE;
                    }
                }
                MimiTestResults.MimiPTTTestResult ptt2 = mimiTestResults.getPtt();
                if (ptt2 == null || (results = ptt2.getResults()) == null) {
                    collectionJ2 = EmptySet.INSTANCE;
                } else {
                    ArrayList arrayList2 = new ArrayList();
                    Iterator<T> it2 = results.iterator();
                    while (it2.hasNext()) {
                        y.l0(kotlin.reflect.full.a.G((MimiTestResults.MimiPTTTestResultData) it2.next()), arrayList2);
                    }
                    collectionJ2 = kotlin.collections.s.j1(arrayList2);
                    if (collectionJ2 == null) {
                        collectionJ2 = EmptySet.INSTANCE;
                    }
                }
                if (!collectionJ1.isEmpty()) {
                    MimiTestResults.MimiMTTestResult mt3 = mimiTestResults.getMt();
                    MimiTestResults.MimiPTTTestResult ptt3 = mimiTestResults.getPtt();
                    if ((mt3 != null ? mt3.getTimestamp() : -1L) > (ptt3 != null ? ptt3.getTimestamp() : -1L)) {
                        MimiTestResults.MimiMTTestResult mt4 = mimiTestResults.getMt();
                        pair = new Pair(Long.valueOf(mt4 != null ? mt4.getTimestamp() : -1L), collectionJ1);
                    } else if (collectionJ2.isEmpty()) {
                        pair = new Pair(-1L, EmptySet.INSTANCE);
                    } else {
                        ptt = mimiTestResults.getPtt();
                        mt = mimiTestResults.getMt();
                        if (ptt != null) {
                            timestamp = ptt.getTimestamp();
                        } else {
                            timestamp = -1;
                        }
                        if (mt != null) {
                            timestamp2 = mt.getTimestamp();
                        } else {
                            timestamp2 = -1;
                        }
                        if (timestamp > timestamp2) {
                            MimiTestResults.MimiPTTTestResult ptt4 = mimiTestResults.getPtt();
                            pair = new Pair(Long.valueOf(ptt4 != null ? ptt4.getTimestamp() : -1L), collectionJ2);
                        } else {
                            pair = new Pair(-1L, EmptySet.INSTANCE);
                        }
                    }
                } else if (collectionJ2.isEmpty()) {
                    ptt = mimiTestResults.getPtt();
                    mt = mimiTestResults.getMt();
                    if (ptt != null) {
                        timestamp = ptt.getTimestamp();
                    } else {
                        timestamp = -1;
                    }
                    if (mt != null) {
                        timestamp2 = mt.getTimestamp();
                    } else {
                        timestamp2 = -1;
                    }
                    if (timestamp > timestamp2) {
                        MimiTestResults.MimiPTTTestResult ptt5 = mimiTestResults.getPtt();
                        pair = new Pair(Long.valueOf(ptt5 != null ? ptt5.getTimestamp() : -1L), collectionJ2);
                    } else {
                        pair = new Pair(-1L, EmptySet.INSTANCE);
                    }
                } else {
                    pair = new Pair(-1L, EmptySet.INSTANCE);
                }
                if (((Collection) pair.getSecond()).isEmpty()) {
                    pair = null;
                }
                if (pair != null) {
                    Iterable iterable = (Iterable) pair.getSecond();
                    ArrayList arrayList3 = new ArrayList(kotlin.collections.u.h0(iterable));
                    Iterator it3 = iterable.iterator();
                    while (it3.hasNext()) {
                        arrayList3.add(MimiTestResultIssueReason.INSTANCE.forCode(((MimiTestResultIssue) it3.next()).getCode()));
                    }
                    aVar = new p258ub.a(kotlin.collections.s.j1(arrayList3), ((Number) pair.getFirst()).longValue());
                }
            }
            resultIssuesCardViewModel$special$$inlined$map$1$2$1.label = 1;
            if (this.f31819a.emit(aVar, resultIssuesCardViewModel$special$$inlined$map$1$2$1) == coroutineSingletons) {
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
