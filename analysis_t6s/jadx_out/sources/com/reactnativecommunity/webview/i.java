package com.reactnativecommunity.webview;

import android.content.Intent;
import android.window.OnBackInvokedDispatcher;
import com.facebook.react.bridge.queue.QueueThreadExceptionHandler;
import com.swmansion.worklets.WorkletsMessageQueueThreadBase;
import com.ugreen.aiaudio.contract.AiAudioSource;
import com.ugreen.aiaudio.contract.AiRecordingKeepAliveType;
import com.ugreen.aiaudio.contract.B0;
import com.ugreen.aiaudio.contract.C1469t;
import com.ugreen.aiaudio.contract.E;
import com.ugreen.aiaudio.contract.G;
import com.ugreen.iot.ui.dev.ManualScanDeviceOldActivity;
import com.ugreen.iot.ui.dev.ScanDeviceActivity;
import java.nio.channels.MembershipKey;
import java.nio.file.Path;
import kotlin.NoWhenBranchMatchedException;
import okhttp3.logging.HttpLoggingInterceptor;
import p085g5.y;
import p146l4.F;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class i implements QueueThreadExceptionHandler, androidx.activity.result.c, F6.a, HttpLoggingInterceptor.Logger, y, p111i4.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25182a;

    public /* synthetic */ i(int i3) {
        this.f25182a = i3;
    }

    public static /* bridge */ /* synthetic */ OnBackInvokedDispatcher d(Object obj) {
        return (OnBackInvokedDispatcher) obj;
    }

    public static /* bridge */ /* synthetic */ MembershipKey e(Object obj) {
        return (MembershipKey) obj;
    }

    public static /* bridge */ /* synthetic */ Path f(Object obj) {
        return (Path) obj;
    }

    public void a(Object obj) {
        ((F) obj).f35522b.getClass();
    }

    @Override // p111i4.g
    public boolean b(int i3, int i10, int i11, int i12, int i13) {
        return false;
    }

    public G h(B0 b10) {
        switch (this.f25182a) {
            case 2:
                AiAudioSource aiAudioSource = b10.f26966b;
                int i3 = com.ugreen.aiaudio.vendor.joygem.h.f27302a[aiAudioSource.ordinal()];
                if (i3 == 1) {
                    return new com.ugreen.aiaudio.contract.F(AiRecordingKeepAliveType.CONNECTED_DEVICE);
                }
                if (i3 == 2) {
                    return new com.ugreen.aiaudio.contract.F(AiRecordingKeepAliveType.MICROPHONE);
                }
                if (i3 != 3 && i3 != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                return new E(new C1469t("joygemAudioSource:" + aiAudioSource));
            default:
                AiAudioSource aiAudioSource2 = b10.f26966b;
                int i10 = com.ugreen.aiaudio.vendor.sparkchain.l.f27425a[aiAudioSource2.ordinal()];
                if (i10 == 1 || i10 == 2) {
                    return new com.ugreen.aiaudio.contract.F(AiRecordingKeepAliveType.MICROPHONE);
                }
                if (i10 == 3) {
                    return new com.ugreen.aiaudio.contract.F(AiRecordingKeepAliveType.CONNECTED_DEVICE);
                }
                if (i10 != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                return new E(new C1469t("sparkChainAudioSource:" + aiAudioSource2));
        }
    }

    @Override // com.facebook.react.bridge.queue.QueueThreadExceptionHandler
    public void handleException(Exception exc) {
        WorkletsMessageQueueThreadBase.lambda$new$0(exc);
    }

    @Override // okhttp3.logging.HttpLoggingInterceptor.Logger
    public void log(String str) {
        p169n2.a.b(p082g1.e.j, str);
    }

    @Override // androidx.activity.result.c
    public void onActivityResult(Object obj) {
        Intent intent;
        androidx.activity.result.b result = (androidx.activity.result.b) obj;
        switch (this.f25182a) {
            case 4:
                int i3 = ManualScanDeviceOldActivity.f28493A;
                kotlin.jvm.internal.h.g(result, "result");
                if (result.f7483a == -1 && (intent = result.f7484b) != null) {
                    intent.getStringExtra("localDeviceName");
                    break;
                }
                break;
            default:
                int i10 = ScanDeviceActivity.w;
                kotlin.jvm.internal.h.g(result, "result");
                break;
        }
    }

    @Override // F6.a
    public void log(int i3, String tag, String str) {
        Ne.b bVar = Ne.d.f3853a;
        kotlin.jvm.internal.h.f(tag, "tag");
        bVar.o(tag);
        bVar.h(i3 + 1, str, new Object[0]);
    }
}
