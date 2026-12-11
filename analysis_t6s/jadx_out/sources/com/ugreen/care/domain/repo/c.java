package com.ugreen.care.domain.repo;

import kotlin.Result;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class c {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static Object a(f fVar, boolean z10, ContinuationImpl continuationImpl) {
        IRefreshingRepository$init$1 iRefreshingRepository$init$1;
        if (continuationImpl instanceof IRefreshingRepository$init$1) {
            iRefreshingRepository$init$1 = (IRefreshingRepository$init$1) continuationImpl;
            int i3 = iRefreshingRepository$init$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                iRefreshingRepository$init$1.label = i3 - Integer.MIN_VALUE;
            } else {
                iRefreshingRepository$init$1 = new IRefreshingRepository$init$1(continuationImpl);
            }
        } else {
            iRefreshingRepository$init$1 = new IRefreshingRepository$init$1(continuationImpl);
        }
        Object obj = iRefreshingRepository$init$1.result;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = iRefreshingRepository$init$1.label;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            return ((Result) obj).getValue();
        }
        kotlin.f.b(obj);
        iRefreshingRepository$init$1.label = 1;
        Object objG = fVar.g(z10, iRefreshingRepository$init$1);
        return objG == obj2 ? obj2 : objG;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static Object b(p087g9.a aVar, boolean z10, ContinuationImpl continuationImpl) {
        EnvRepository$initgIAlus envRepository$initgIAlus;
        if (continuationImpl instanceof EnvRepository$initgIAlus) {
            envRepository$initgIAlus = (EnvRepository$initgIAlus) continuationImpl;
            int i3 = envRepository$initgIAlus.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                envRepository$initgIAlus.label = i3 - Integer.MIN_VALUE;
            } else {
                envRepository$initgIAlus = new EnvRepository$initgIAlus(continuationImpl);
            }
        } else {
            envRepository$initgIAlus = new EnvRepository$initgIAlus(continuationImpl);
        }
        Object obj = envRepository$initgIAlus.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = envRepository$initgIAlus.label;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            return ((Result) obj).getValue();
        }
        kotlin.f.b(obj);
        envRepository$initgIAlus.label = 1;
        Object objA = a(aVar, z10, envRepository$initgIAlus);
        return objA == coroutineSingletons ? coroutineSingletons : objA;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static Object c(p087g9.d dVar, boolean z10, ContinuationImpl continuationImpl) {
        DeviceRepository$initgIAlus deviceRepository$initgIAlus;
        if (continuationImpl instanceof DeviceRepository$initgIAlus) {
            deviceRepository$initgIAlus = (DeviceRepository$initgIAlus) continuationImpl;
            int i3 = deviceRepository$initgIAlus.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                deviceRepository$initgIAlus.label = i3 - Integer.MIN_VALUE;
            } else {
                deviceRepository$initgIAlus = new DeviceRepository$initgIAlus(continuationImpl);
            }
        } else {
            deviceRepository$initgIAlus = new DeviceRepository$initgIAlus(continuationImpl);
        }
        Object obj = deviceRepository$initgIAlus.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = deviceRepository$initgIAlus.label;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            return ((Result) obj).getValue();
        }
        kotlin.f.b(obj);
        deviceRepository$initgIAlus.label = 1;
        Object objA = a(dVar, z10, deviceRepository$initgIAlus);
        return objA == coroutineSingletons ? coroutineSingletons : objA;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static Object d(p087g9.g gVar, boolean z10, ContinuationImpl continuationImpl) {
        ProductRepository$initgIAlus productRepository$initgIAlus;
        if (continuationImpl instanceof ProductRepository$initgIAlus) {
            productRepository$initgIAlus = (ProductRepository$initgIAlus) continuationImpl;
            int i3 = productRepository$initgIAlus.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                productRepository$initgIAlus.label = i3 - Integer.MIN_VALUE;
            } else {
                productRepository$initgIAlus = new ProductRepository$initgIAlus(continuationImpl);
            }
        } else {
            productRepository$initgIAlus = new ProductRepository$initgIAlus(continuationImpl);
        }
        Object obj = productRepository$initgIAlus.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = productRepository$initgIAlus.label;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            return ((Result) obj).getValue();
        }
        kotlin.f.b(obj);
        productRepository$initgIAlus.label = 1;
        Object objA = a(gVar, z10, productRepository$initgIAlus);
        return objA == coroutineSingletons ? coroutineSingletons : objA;
    }
}
