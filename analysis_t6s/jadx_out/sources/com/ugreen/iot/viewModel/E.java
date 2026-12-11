package com.ugreen.iot.viewModel;

import com.ugreen.data.DeviceBean;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.flow.InterfaceC2084j;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class E implements InterfaceC2084j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f29114a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ F f29115b;
    public final /* synthetic */ com.ugreen.care.domain.device.setup.repo.a c;

    public E(long j, F f10, com.ugreen.care.domain.device.setup.repo.a aVar) {
        this.f29114a = j;
        this.f29115b = f10;
        this.c = aVar;
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:52:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.InterfaceC2084j
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final Object emit(List list, Continuation continuation) throws Throwable {
        HomeNearbyScanViewModel$collectScanResults$1$1$emit$1 homeNearbyScanViewModel$collectScanResults$1$1$emit$1;
        long j;
        if (continuation instanceof HomeNearbyScanViewModel$collectScanResults$1$1$emit$1) {
            homeNearbyScanViewModel$collectScanResults$1$1$emit$1 = (HomeNearbyScanViewModel$collectScanResults$1$1$emit$1) continuation;
            int i3 = homeNearbyScanViewModel$collectScanResults$1$1$emit$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                homeNearbyScanViewModel$collectScanResults$1$1$emit$1.label = i3 - Integer.MIN_VALUE;
            } else {
                homeNearbyScanViewModel$collectScanResults$1$1$emit$1 = new HomeNearbyScanViewModel$collectScanResults$1$1$emit$1(this, continuation);
            }
        } else {
            homeNearbyScanViewModel$collectScanResults$1$1$emit$1 = new HomeNearbyScanViewModel$collectScanResults$1$1$emit$1(this, continuation);
        }
        Object objN = homeNearbyScanViewModel$collectScanResults$1$1$emit$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = homeNearbyScanViewModel$collectScanResults$1$1$emit$1.label;
        com.ugreen.care.domain.device.setup.repo.a aVar = this.c;
        long j2 = this.f29114a;
        kotlin.m mVar = kotlin.m.f33901a;
        F f10 = this.f29115b;
        if (i10 == 0) {
            kotlin.f.b(objN);
            if (j2 == f10.f29132p && aVar == f10.f29134r && f10.f29128l && list != null && !list.isEmpty()) {
                long j3 = f10.f29129m;
                Zc.e eVar = kotlinx.coroutines.L.f35054a;
                HomeNearbyScanViewModel$collectScanResults$1$1$converted$1 homeNearbyScanViewModel$collectScanResults$1$1$converted$1 = new HomeNearbyScanViewModel$collectScanResults$1$1$converted$1(list, null);
                homeNearbyScanViewModel$collectScanResults$1$1$emit$1.J$0 = j3;
                homeNearbyScanViewModel$collectScanResults$1$1$emit$1.label = 1;
                objN = kotlinx.coroutines.D.N(eVar, homeNearbyScanViewModel$collectScanResults$1$1$converted$1, homeNearbyScanViewModel$collectScanResults$1$1$emit$1);
                if (objN == coroutineSingletons) {
                    return coroutineSingletons;
                }
                j = j3;
            }
            return mVar;
        }
        if (i10 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        j = homeNearbyScanViewModel$collectScanResults$1$1$emit$1.J$0;
        kotlin.f.b(objN);
        List<DeviceBean> list2 = (List) objN;
        long j9 = f10.f29132p;
        LinkedHashMap linkedHashMap = f10.f29127i;
        if (j2 == j9 && aVar == f10.f29134r && f10.f29128l && j == f10.f29129m) {
            for (DeviceBean device : list2) {
                kotlin.jvm.internal.h.g(device, "device");
                String mac = device.getMac();
                if (mac == null) {
                    mac = device.getBleMac();
                    if (mac != null || kotlin.text.q.N0(mac)) {
                        mac = null;
                    }
                    if (mac == null && ((mac = device.getBoxmac()) == null || kotlin.text.q.N0(mac))) {
                        mac = null;
                    }
                } else {
                    if (kotlin.text.q.N0(mac)) {
                        mac = null;
                    }
                    if (mac == null) {
                        mac = device.getBleMac();
                        if (mac != null) {
                            mac = null;
                        } else {
                            mac = null;
                        }
                        if (mac == null) {
                            mac = null;
                        }
                    }
                }
                if (mac != null && !linkedHashMap.containsKey(mac)) {
                    linkedHashMap.put(mac, device);
                }
            }
            f10.k();
        }
        return mVar;
    }
}
