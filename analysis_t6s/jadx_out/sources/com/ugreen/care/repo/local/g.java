package com.ugreen.care.repo.local;

import com.tencent.mmkv.MMKV;
import com.ugreen.common.h;
import java.util.List;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.D;
import kotlinx.coroutines.L;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MMKV f27538a = h.b(h.f27662b.q(), "device_sort");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f27539b = "device_sort_order";

    public final Object a(Continuation continuation) {
        return D.N(L.f35055b, new LocalDeviceSortDataSource$getSortDeviceList$2(this, null), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(List list, ContinuationImpl continuationImpl) {
        LocalDeviceSortDataSource$invoke$1 localDeviceSortDataSource$invoke$1;
        if (continuationImpl instanceof LocalDeviceSortDataSource$invoke$1) {
            localDeviceSortDataSource$invoke$1 = (LocalDeviceSortDataSource$invoke$1) continuationImpl;
            int i3 = localDeviceSortDataSource$invoke$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                localDeviceSortDataSource$invoke$1.label = i3 - Integer.MIN_VALUE;
            } else {
                localDeviceSortDataSource$invoke$1 = new LocalDeviceSortDataSource$invoke$1(this, continuationImpl);
            }
        } else {
            localDeviceSortDataSource$invoke$1 = new LocalDeviceSortDataSource$invoke$1(this, continuationImpl);
        }
        Object objN = localDeviceSortDataSource$invoke$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = localDeviceSortDataSource$invoke$1.label;
        if (i10 == 0) {
            kotlin.f.b(objN);
            Zc.d dVar = L.f35055b;
            LocalDeviceSortDataSource$invoke$2 localDeviceSortDataSource$invoke$2 = new LocalDeviceSortDataSource$invoke$2(this, list, null);
            localDeviceSortDataSource$invoke$1.label = 1;
            objN = D.N(dVar, localDeviceSortDataSource$invoke$2, localDeviceSortDataSource$invoke$1);
            if (objN == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(objN);
        }
        return ((Result) objN).getValue();
    }
}
