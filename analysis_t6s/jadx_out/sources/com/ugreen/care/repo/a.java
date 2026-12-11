package com.ugreen.care.repo;

import com.ugreen.care.repo.local.f;
import com.ugreen.care.repo.local.g;
import java.util.ArrayList;
import kotlin.Result;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.D;
import kotlinx.coroutines.L;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f27493a;

    public a(g gVar, f fVar) {
        this.f27493a = gVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(ArrayList arrayList, ContinuationImpl continuationImpl) {
        DeviceSortRepositoryImpl$post$1 deviceSortRepositoryImpl$post$1;
        if (continuationImpl instanceof DeviceSortRepositoryImpl$post$1) {
            deviceSortRepositoryImpl$post$1 = (DeviceSortRepositoryImpl$post$1) continuationImpl;
            int i3 = deviceSortRepositoryImpl$post$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                deviceSortRepositoryImpl$post$1.label = i3 - Integer.MIN_VALUE;
            } else {
                deviceSortRepositoryImpl$post$1 = new DeviceSortRepositoryImpl$post$1(this, continuationImpl);
            }
        } else {
            deviceSortRepositoryImpl$post$1 = new DeviceSortRepositoryImpl$post$1(this, continuationImpl);
        }
        Object objN = deviceSortRepositoryImpl$post$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = deviceSortRepositoryImpl$post$1.label;
        if (i10 == 0) {
            kotlin.f.b(objN);
            Zc.d dVar = L.f35055b;
            DeviceSortRepositoryImpl$post$2 deviceSortRepositoryImpl$post$2 = new DeviceSortRepositoryImpl$post$2(this, arrayList, null);
            deviceSortRepositoryImpl$post$1.label = 1;
            objN = D.N(dVar, deviceSortRepositoryImpl$post$2, deviceSortRepositoryImpl$post$1);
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
