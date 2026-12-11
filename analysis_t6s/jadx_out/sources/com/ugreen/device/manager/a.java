package com.ugreen.device.manager;

import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.D;
import kotlinx.coroutines.H;
import kotlinx.coroutines.L;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f28177a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ConcurrentHashMap f28178b = new ConcurrentHashMap();
    public static final kotlinx.coroutines.sync.d c = new kotlinx.coroutines.sync.d();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final kotlinx.coroutines.internal.e f28179d = D.c(G2.a.H(L.f35055b, D.e()));

    public static void b(String mac) {
        kotlin.jvm.internal.h.g(mac, "mac");
        D.f(f28179d, null, new BleDeviceConnectionManager$disconnectDevice$1(mac, null), 3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(String str, long j, ContinuationImpl continuationImpl) {
        BleDeviceConnectionManager$connectDevice$1 bleDeviceConnectionManager$connectDevice$1;
        if (continuationImpl instanceof BleDeviceConnectionManager$connectDevice$1) {
            bleDeviceConnectionManager$connectDevice$1 = (BleDeviceConnectionManager$connectDevice$1) continuationImpl;
            int i3 = bleDeviceConnectionManager$connectDevice$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                bleDeviceConnectionManager$connectDevice$1.label = i3 - Integer.MIN_VALUE;
            } else {
                bleDeviceConnectionManager$connectDevice$1 = new BleDeviceConnectionManager$connectDevice$1(this, continuationImpl);
            }
        } else {
            bleDeviceConnectionManager$connectDevice$1 = new BleDeviceConnectionManager$connectDevice$1(this, continuationImpl);
        }
        Object objA = bleDeviceConnectionManager$connectDevice$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = bleDeviceConnectionManager$connectDevice$1.label;
        if (i10 == 0) {
            kotlin.f.b(objA);
            H hF = D.f(f28179d, null, new BleDeviceConnectionManager$connectDevice$deferred$1(str, j, null), 3);
            bleDeviceConnectionManager$connectDevice$1.label = 1;
            objA = hF.A(bleDeviceConnectionManager$connectDevice$1);
            if (objA == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(objA);
        }
        return ((Result) objA).getValue();
    }
}
