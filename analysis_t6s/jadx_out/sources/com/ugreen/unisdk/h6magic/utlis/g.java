package com.ugreen.unisdk.h6magic.utlis;

import Nb.A;
import Nb.InterfaceC0243c;
import Ne.d;
import Q8.l;
import Qd.m;
import android.animation.ValueAnimator;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGattCharacteristic;
import android.content.Context;
import android.graphics.Paint;
import android.media.AudioManager;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.InterfaceC0333j0;
import androidx.appcompat.widget.d1;
import com.aliyun.alink.linkkit.api.LinkKitErrorCode;
import com.doubaosdk.doubaoagentsdk.AiAgentSdk;
import com.doubaosdk.doubaoagentsdk.api.IAliBt;
import com.doubaosdk.doubaoagentsdk.callback.IBtDataUploadCallback;
import com.doubaosdk.doubaoagentsdk.callback.ISend2BtCallback;
import com.jieli.jl_rcsp.model.base.BaseError;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.constant.RefreshState;
import com.swmansion.rnscreens.Y;
import com.tencent.mars.xlog.Log;
import com.topstep.fitcloud.sdk.v2.features.builtin.ai.ChatApiHelper;
import com.topstep.fitcloud.sdk.v2.features.builtin.ai.SpeechAigcFeature;
import com.topstep.fitcloud.sdk.v2.features.builtin.ai.SpeechAigcFeature$f$a;
import com.topstep.fitcloud.sdk.v2.features.builtin.ai.SpeechAigcFeature$f$b;
import com.topstep.fitcloud.sdk.v2.features.builtin.ai.SpeechAigcFeature$f$d;
import com.topstep.wearkit.base.connector.ConnectorState;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import io.netty.util.internal.shaded.org.jctools.util.Pow2;
import io.reactivex.rxjava3.internal.observers.LambdaObserver;
import io.reactivex.rxjava3.internal.operators.observable.C1875i;
import io.reactivex.rxjava3.internal.operators.observable.C1891z;
import io.reactivex.rxjava3.internal.operators.observable.a0;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Stack;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.collections.p;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.h;
import kotlin.reflect.jvm.internal.impl.protobuf.AbstractC1998d;
import kotlin.reflect.jvm.internal.impl.protobuf.D;
import p235s8.k;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class g implements p212qa.d, Ob.g, InterfaceC0333j0, bleshadow.dagger.internal.b, A, IAliBt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29947a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f29948b;

    public /* synthetic */ g(Object obj, int i3) {
        this.f29947a = i3;
        this.f29948b = obj;
    }

    public ValueAnimator a(int i3) {
        SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) this.f29948b;
        return smartRefreshLayout.g(i3, 0, smartRefreshLayout.f25959z, smartRefreshLayout.f25923f);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x009b  */
    @Override // Ob.g
    public void accept(Object obj) throws IOException {
        String str;
        int i3 = 1;
        switch (this.f29947a) {
            case 4:
                ConnectorState it = (ConnectorState) obj;
                p076f8.c cVar = (p076f8.c) this.f29948b;
                kotlin.jvm.internal.h.g(it, "it");
                if (it == ConnectorState.DISCONNECTED && cVar.f30389a.f14163f.g() == null) {
                    cVar.f30390b.disconnect();
                    return;
                } else {
                    ConnectorState connectorState = ConnectorState.DISCONNECTED;
                    return;
                }
            case 16:
                kotlin.jvm.internal.h.g((A8.a) obj, "it");
                k kVar = (k) this.f29948b;
                LambdaObserver lambdaObserver = kVar.f37672i;
                if (lambdaObserver != null) {
                    lambdaObserver.dispose();
                }
                kVar.f37672i = new a0(kVar.f37665a.a(kVar), new O8.b(3000L, new o0.c(), i3)).n(p235s8.d.f37640e, p235s8.d.f37641f, io.reactivex.rxjava3.internal.functions.c.c);
                return;
            case 17:
                A8.a it2 = (A8.a) obj;
                Y y6 = (Y) this.f29948b;
                kotlin.jvm.internal.h.g(it2, "it");
                int i10 = it2.f135a;
                if (31 > i10 || i10 >= 37) {
                    if (i10 == 52) {
                        Ne.b bVar = Ne.d.f3853a;
                        bVar.o("Fc#MediaMusic");
                        bVar.e("music_info", new Object[0]);
                        return;
                    } else {
                        if (i10 == 51) {
                            Ne.b bVar2 = Ne.d.f3853a;
                            bVar2.o("Fc#MediaMusic");
                            bVar2.e("music_state", new Object[0]);
                            return;
                        }
                        return;
                    }
                }
                m mVar = (m) y6.f26121b;
                if (mVar != null) {
                    switch (i10) {
                        case 31:
                            Ne.b bVar3 = Ne.d.f3853a;
                            bVar3.o("Fc#MediaMusic");
                            bVar3.e("play_pause", new Object[0]);
                            bVar3.o("Fc#Media");
                            bVar3.e("controller is null", new Object[0]);
                            mVar.a(85);
                            return;
                        case 32:
                            Ne.b bVar4 = Ne.d.f3853a;
                            bVar4.o("Fc#MediaMusic");
                            bVar4.e("next", new Object[0]);
                            mVar.a(87);
                            return;
                        case 33:
                            Ne.b bVar5 = Ne.d.f3853a;
                            bVar5.o("Fc#MediaMusic");
                            bVar5.e("previous", new Object[0]);
                            mVar.a(88);
                            return;
                        case 34:
                            Ne.b bVar6 = Ne.d.f3853a;
                            bVar6.o("Fc#MediaMusic");
                            bVar6.e("volume_up", new Object[0]);
                            ((AudioManager) mVar.c).adjustVolume(1, 1);
                            return;
                        case 35:
                            Ne.b bVar7 = Ne.d.f3853a;
                            bVar7.o("Fc#MediaMusic");
                            bVar7.e("volume_down", new Object[0]);
                            ((AudioManager) mVar.c).adjustVolume(-1, 1);
                            return;
                        case 36:
                            Ne.b bVar8 = Ne.d.f3853a;
                            bVar8.o("Fc#MediaMusic");
                            bVar8.e("enter silent_mode", new Object[0]);
                            AudioManager audioManager = (AudioManager) mVar.c;
                            int ringerMode = audioManager.getRingerMode();
                            bVar8.o("Fc#Media");
                            bVar8.e("currentMode:%d", Integer.valueOf(ringerMode));
                            if (ringerMode == 0) {
                                return;
                            }
                            mVar.f4347a = audioManager.isStreamMute(2);
                            mVar.f4348b = audioManager.isStreamMute(3);
                            bVar8.o("Fc#Media");
                            bVar8.e("ringIsMute:%b musicIsMute:%b", Boolean.valueOf(mVar.f4347a), Boolean.valueOf(mVar.f4348b));
                            if (mVar.f4347a && mVar.f4348b && ringerMode == 1) {
                                return;
                            }
                            audioManager.adjustStreamVolume(2, -100, 0);
                            audioManager.adjustStreamVolume(3, -100, 0);
                            audioManager.setRingerMode(1);
                            return;
                        default:
                            return;
                    }
                }
                return;
            case 18:
                A8.a it3 = (A8.a) obj;
                final SpeechAigcFeature speechAigcFeature = (SpeechAigcFeature) this.f29948b;
                kotlin.jvm.internal.h.g(it3, "it");
                Ne.b bVar9 = Ne.d.f3853a;
                StringBuilder sbM = androidx.media3.common.d.m(bVar9, "SpeechAigcFeature", "message type == ");
                int i11 = it3.f135a;
                sbM.append(i11);
                bVar9.e(sbM.toString(), new Object[0]);
                if (i11 == 100) {
                    SpeechAigcFeature.access$getAiCallback$p(speechAigcFeature);
                    return;
                }
                if (i11 == 103) {
                    speechAigcFeature.startRecordAudio();
                    return;
                }
                if (i11 == 104) {
                    bVar9.o("SpeechAigcFeature");
                    bVar9.e("CHAT_TRANSFER_STOP", new Object[0]);
                    speechAigcFeature.fcOpusFeature.b();
                    speechAigcFeature.setOpusFile();
                    speechAigcFeature.setPcmFile(new SpeechAigcFeature$f$d(speechAigcFeature), new Function2() { // from class: com.topstep.fitcloud.sdk.v2.features.builtin.ai.SpeechAigcFeature$f$e
                        {
                            super(2);
                        }

                        public final void a(int i12, String msg) {
                            FcAICommonErrorCode fcAICommonErrorCode;
                            h.g(msg, "msg");
                            if (i12 == 9) {
                                fcAICommonErrorCode = FcAICommonErrorCode.TASK_TIMEOUT;
                            } else if (i12 == 9999) {
                                fcAICommonErrorCode = FcAICommonErrorCode.INTERNET_CONNECTION_OFFLINE;
                            } else if (i12 == 1) {
                                fcAICommonErrorCode = FcAICommonErrorCode.SDK_NOT_INITIALIZED;
                            } else if (i12 == 2) {
                                fcAICommonErrorCode = FcAICommonErrorCode.INVALID_PARAMETER;
                            } else if (i12 != 3) {
                                fcAICommonErrorCode = i12 != 4 ? FcAICommonErrorCode.UNKNOWN : FcAICommonErrorCode.RECOGNIZE_FAILED;
                            } else {
                                fcAICommonErrorCode = FcAICommonErrorCode.BAD_SERVER_RESPONSE;
                            }
                            Ne.b bVar10 = d.f3853a;
                            bVar10.o("SpeechAigcFeature");
                            bVar10.e("asrResult fail code=" + i12 + " error=" + fcAICommonErrorCode + " msg=" + msg, new Object[0]);
                            SpeechAigcFeature.access$getAiCallback$p(speechAigcFeature);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                            a(((Number) obj2).intValue(), (String) obj3);
                            return kotlin.m.f33901a;
                        }
                    });
                    return;
                }
                switch (i11) {
                    case 118:
                        bVar9.o("SpeechAigcFeature");
                        SpeechAigcFeature.access$getAiCallback$p(speechAigcFeature);
                        bVar9.e("SPEECH_AIGC_ASR_RECORD_START received; aiCallback=false", new Object[0]);
                        speechAigcFeature.startRecordAudio();
                        return;
                    case 119:
                        bVar9.o("SpeechAigcFeature");
                        StringBuilder sb2 = new StringBuilder("SPEECH_AIGC_ASR_RECORD_STOP received; aiCallback=false; autoSendDevice=");
                        SpeechAigcFeature.access$getAiCallback$p(speechAigcFeature);
                        sb2.append(speechAigcFeature.autoSendDevice);
                        bVar9.e(sb2.toString(), new Object[0]);
                        speechAigcFeature.stopTransfer();
                        return;
                    case 120:
                        Object obj2 = it3.f136b;
                        kotlin.jvm.internal.h.e(obj2, "null cannot be cast to non-null type kotlin.ByteArray");
                        byte[] bArr = (byte[]) obj2;
                        if (bArr.length >= 6) {
                            int iD = l.d(bArr, 0, 2, true);
                            int iD2 = l.d(bArr, 2, 2, true);
                            int iD3 = l.d(bArr, 4, 2, true);
                            byte[] bArrM0 = p.m0(6, bArr.length, bArr);
                            speechAigcFeature.aigcWidth = iD;
                            speechAigcFeature.aigcHeight = iD2;
                            bVar9.o("SpeechAigcFeature");
                            StringBuilder sb3 = new StringBuilder("SPEECH_AIGC_TEXT_RESULT width=");
                            androidx.media3.common.d.B(sb3, iD, " height=", iD2, " textLength=");
                            sb3.append(iD3);
                            sb3.append(" bytes=");
                            sb3.append(bArrM0.length);
                            bVar9.e(sb3.toString(), new Object[0]);
                            String str2 = new String(bArrM0, kotlin.text.c.f35000a);
                            bVar9.o("SpeechAigcFeature");
                            bVar9.e("SPEECH_AIGC_TEXT_RESULT text=".concat(str2), new Object[0]);
                            ArrayList arrayList = ChatApiHelper.f26861a;
                            ChatApiHelper.e(str2, new SpeechAigcFeature$f$a(speechAigcFeature, iD, iD2), new SpeechAigcFeature$f$b(speechAigcFeature));
                            return;
                        }
                        return;
                    case 121:
                        if (!speechAigcFeature.autoSendDevice) {
                            SpeechAigcFeature.access$getAiCallback$p(speechAigcFeature);
                            return;
                        }
                        C8.e eVar = speechAigcFeature.currentShape;
                        if (eVar == null) {
                            kotlin.jvm.internal.h.n("currentShape");
                            throw null;
                        }
                        if (eVar.f707b != 368) {
                            str = "gui_dial.bin";
                        } else {
                            C8.e eVar2 = speechAigcFeature.currentShape;
                            if (eVar2 == null) {
                                kotlin.jvm.internal.h.n("currentShape");
                                throw null;
                            }
                            if (448 == eVar2.c) {
                                str = "gui_dial_368_448.bin";
                            } else {
                                str = "gui_dial.bin";
                            }
                        }
                        File fileCopyAssetToInternalStorage = speechAigcFeature.copyAssetToInternalStorage(speechAigcFeature.context, str);
                        if (fileCopyAssetToInternalStorage != null) {
                            StringBuilder sbM2 = androidx.media3.common.d.m(bVar9, "SpeechAigcFeature", "copyAssetToInternalStorage binFile == ");
                            sbM2.append(fileCopyAssetToInternalStorage.getName());
                            bVar9.e(sbM2.toString(), new Object[0]);
                            speechAigcFeature.generateDial(fileCopyAssetToInternalStorage, new Function1() { // from class: com.topstep.fitcloud.sdk.v2.features.builtin.ai.SpeechAigcFeature$f$c
                                {
                                    super(1);
                                }

                                public final void a(File it4) {
                                    h.g(it4, "it");
                                    Ne.b bVar10 = d.f3853a;
                                    StringBuilder sbM3 = androidx.media3.common.d.m(bVar10, "SpeechAigcFeature", "generateDial binFile == it == ");
                                    sbM3.append(it4.getName());
                                    bVar10.e(sbM3.toString(), new Object[0]);
                                    speechAigcFeature.startOta(it4, false);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj3) {
                                    a((File) obj3);
                                    return kotlin.m.f33901a;
                                }
                            });
                            return;
                        }
                        return;
                    case LinkKitErrorCode.ERROR_PARAMS_SECURE_MODE_ITLS_WITH_PS_NULL /* 122 */:
                        File file = speechAigcFeature.targetBitmapFile;
                        if (file != null) {
                            file.delete();
                            return;
                        }
                        return;
                    default:
                        return;
                }
            default:
                Throwable it4 = (Throwable) obj;
                kotlin.jvm.internal.h.g(it4, "it");
                Ne.b bVar10 = Ne.d.f3853a;
                bVar10.o("Fc#PreviewImpl feat");
                bVar10.l("Throwable = " + it4 + " ,result.notify = " + ((BluetoothGattCharacteristic) this.f29948b), new Object[0]);
                return;
        }
    }

    public String b(BluetoothGattCharacteristic bluetoothGattCharacteristic, int i3) {
        Locale locale = Locale.getDefault();
        String strD = e6.b.d(bluetoothGattCharacteristic.getUuid());
        f fVar = (f) this.f29948b;
        return String.format(locale, "Characteristic %s supports properties: %s (%d) does not have any property matching %s (%d)", strD, fVar.q(bluetoothGattCharacteristic.getProperties()), Integer.valueOf(bluetoothGattCharacteristic.getProperties()), fVar.q(i3), Integer.valueOf(i3));
    }

    public void c(AbstractC1998d abstractC1998d) {
        if (!abstractC1998d.g()) {
            if (!(abstractC1998d instanceof D)) {
                String strValueOf = String.valueOf(abstractC1998d.getClass());
                throw new IllegalArgumentException(d1.p("Has a new type of ByteString been created? Found ", strValueOf, new StringBuilder(strValueOf.length() + 49)));
            }
            D d10 = (D) abstractC1998d;
            c(d10.c);
            c(d10.f34487d);
            return;
        }
        int size = abstractC1998d.size();
        int[] iArr = D.f34485h;
        int iBinarySearch = Arrays.binarySearch(iArr, size);
        if (iBinarySearch < 0) {
            iBinarySearch = (-(iBinarySearch + 1)) - 1;
        }
        int i3 = iArr[iBinarySearch + 1];
        Stack stack = (Stack) this.f29948b;
        if (stack.isEmpty() || ((AbstractC1998d) stack.peek()).size() >= i3) {
            stack.push(abstractC1998d);
            return;
        }
        int i10 = iArr[iBinarySearch];
        AbstractC1998d d11 = (AbstractC1998d) stack.pop();
        while (!stack.isEmpty() && ((AbstractC1998d) stack.peek()).size() < i10) {
            d11 = new D((AbstractC1998d) stack.pop(), d11);
        }
        D d12 = new D(d11, abstractC1998d);
        while (!stack.isEmpty()) {
            int[] iArr2 = D.f34485h;
            int iBinarySearch2 = Arrays.binarySearch(iArr2, d12.f34486b);
            if (iBinarySearch2 < 0) {
                iBinarySearch2 = (-(iBinarySearch2 + 1)) - 1;
            }
            if (((AbstractC1998d) stack.peek()).size() >= iArr2[iBinarySearch2 + 1]) {
                break;
            } else {
                d12 = new D((AbstractC1998d) stack.pop(), d12);
            }
        }
        stack.push(d12);
    }

    /* JADX WARN: Code duplicated, block: B:52:0x00a2  */
    public void d(int i3, boolean z10) {
        float f10;
        float f11;
        int i10;
        boolean z11;
        p245t7.b bVar;
        p245t7.a aVar;
        p245t7.b bVar2;
        p245t7.a aVar2;
        p245t7.a aVar3;
        SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) this.f29948b;
        boolean z12 = smartRefreshLayout.f25890G;
        boolean z13 = smartRefreshLayout.f25889F;
        float f12 = smartRefreshLayout.f25943p0;
        float f13 = smartRefreshLayout.f25941o0;
        g gVar = smartRefreshLayout.f25917b1;
        if (smartRefreshLayout.f25915b != i3 || (((aVar2 = smartRefreshLayout.f25948r0) != null && ((x7.a) aVar2).g()) || ((aVar3 = smartRefreshLayout.f25950s0) != null && ((x7.a) aVar3).g()))) {
            int i11 = smartRefreshLayout.f25915b;
            smartRefreshLayout.f25915b = i3;
            if (z10) {
                RefreshState refreshState = smartRefreshLayout.f25933k1;
                if (refreshState.isDragging || refreshState.isOpening) {
                    if (i3 <= (f13 < 10.0f ? smartRefreshLayout.f25926g0 * f13 : f13)) {
                        if ((-i3) > (f12 < 10.0f ? smartRefreshLayout.f25930i0 * f12 : f12) && !smartRefreshLayout.f25910T) {
                            gVar.g(RefreshState.ReleaseToLoad);
                        } else if (i3 < 0 && !smartRefreshLayout.f25910T) {
                            gVar.g(RefreshState.PullUpToLoad);
                        } else if (i3 > 0) {
                            gVar.g(RefreshState.PullDownToRefresh);
                        }
                    } else if (smartRefreshLayout.f25931i1 != RefreshState.ReleaseToTwoLevel) {
                        gVar.g(RefreshState.ReleaseToRefresh);
                    }
                }
            }
            z7.a aVar4 = smartRefreshLayout.f25952t0;
            p255u7.b bVar3 = p255u7.b.f37817d;
            if (aVar4 != null) {
                if (i3 < 0) {
                    i10 = 0;
                    z11 = false;
                } else {
                    if (smartRefreshLayout.o(z13, smartRefreshLayout.f25948r0)) {
                        i10 = i3;
                    } else if (i11 < 0) {
                        i10 = 0;
                    } else {
                        i10 = 0;
                        z11 = false;
                    }
                    z11 = true;
                }
                if (i3 <= 0) {
                    if (smartRefreshLayout.o(z12, smartRefreshLayout.f25950s0)) {
                        i10 = i3;
                    } else if (i11 > 0) {
                    }
                    z11 = true;
                }
                if (z11) {
                    smartRefreshLayout.f25952t0.d(i10, smartRefreshLayout.f25949s, smartRefreshLayout.f25951t);
                    if (smartRefreshLayout.f25910T && smartRefreshLayout.f25911U && smartRefreshLayout.f25892H && (bVar2 = smartRefreshLayout.f25950s0) != null && bVar2.getSpinnerStyle() == bVar3 && smartRefreshLayout.n(smartRefreshLayout.f25885C)) {
                        smartRefreshLayout.f25950s0.getView().setTranslationY(Math.max(0, i10));
                    }
                    boolean z14 = smartRefreshLayout.f25887D;
                    p255u7.b bVar4 = p255u7.b.f37818e;
                    boolean z15 = (z14 && (aVar = smartRefreshLayout.f25948r0) != null && ((x7.a) aVar).getSpinnerStyle() == bVar4) || smartRefreshLayout.v1 != 0;
                    boolean z16 = (smartRefreshLayout.f25888E && (bVar = smartRefreshLayout.f25950s0) != null && bVar.getSpinnerStyle() == bVar4) || smartRefreshLayout.x1 != 0;
                    if ((z15 && (i10 >= 0 || i11 > 0)) || (z16 && (i10 <= 0 || i11 < 0))) {
                        smartRefreshLayout.invalidate();
                    }
                }
            }
            if ((i3 >= 0 || i11 > 0) && smartRefreshLayout.f25948r0 != null) {
                int iMax = Math.max(i3, 0);
                int i12 = smartRefreshLayout.f25926g0;
                f10 = 1.0f;
                float f14 = smartRefreshLayout.f25937m0;
                f11 = 10.0f;
                if (f14 < 10.0f) {
                    f14 *= i12;
                }
                int i13 = (int) f14;
                float f15 = iMax * 1.0f;
                if (f13 < 10.0f) {
                    f13 *= i12;
                }
                float f16 = f15 / f13;
                if (smartRefreshLayout.n(smartRefreshLayout.f25884B) || (smartRefreshLayout.f25931i1 == RefreshState.RefreshFinish && !z10)) {
                    if (i11 != smartRefreshLayout.f25915b) {
                        if (((x7.a) smartRefreshLayout.f25948r0).getSpinnerStyle() == bVar3) {
                            ((x7.a) smartRefreshLayout.f25948r0).getView().setTranslationY(smartRefreshLayout.f25915b);
                            if (smartRefreshLayout.v1 != 0 && smartRefreshLayout.f25954u0 != null && !smartRefreshLayout.o(z13, smartRefreshLayout.f25948r0)) {
                                smartRefreshLayout.invalidate();
                            }
                        } else if (((x7.a) smartRefreshLayout.f25948r0).getSpinnerStyle().c) {
                            View view = ((x7.a) smartRefreshLayout.f25948r0).getView();
                            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : SmartRefreshLayout.f25882N1;
                            view.measure(View.MeasureSpec.makeMeasureSpec(view.getMeasuredWidth(), Pow2.MAX_POW2), View.MeasureSpec.makeMeasureSpec(Math.max((smartRefreshLayout.f25915b - marginLayoutParams.bottomMargin) - marginLayoutParams.topMargin, 0), Pow2.MAX_POW2));
                            int i14 = marginLayoutParams.leftMargin;
                            int i15 = marginLayoutParams.topMargin + smartRefreshLayout.k0;
                            view.layout(i14, i15, view.getMeasuredWidth() + i14, view.getMeasuredHeight() + i15);
                        }
                        ((x7.a) smartRefreshLayout.f25948r0).i(z10, f16, iMax, i12, i13);
                    }
                    if (z10 && ((x7.a) smartRefreshLayout.f25948r0).g()) {
                        int i16 = (int) smartRefreshLayout.j;
                        int width = smartRefreshLayout.getWidth();
                        ((x7.a) smartRefreshLayout.f25948r0).h(i16, smartRefreshLayout.j / (width == 0 ? 1 : width), width);
                    }
                }
            } else {
                f11 = 10.0f;
                f10 = 1.0f;
            }
            if ((i3 <= 0 || i11 < 0) && smartRefreshLayout.f25950s0 != null) {
                int i17 = -Math.min(i3, 0);
                int i18 = smartRefreshLayout.f25930i0;
                float f17 = smartRefreshLayout.f25939n0;
                if (f17 < f11) {
                    f17 *= i18;
                }
                int i19 = (int) f17;
                float f18 = i17 * f10;
                if (f12 < f11) {
                    f12 *= i18;
                }
                float f19 = f18 / f12;
                if (smartRefreshLayout.n(smartRefreshLayout.f25885C) || (smartRefreshLayout.f25931i1 == RefreshState.LoadFinish && !z10)) {
                    if (i11 != smartRefreshLayout.f25915b) {
                        if (smartRefreshLayout.f25950s0.getSpinnerStyle() == bVar3) {
                            smartRefreshLayout.f25950s0.getView().setTranslationY(smartRefreshLayout.f25915b);
                            if (smartRefreshLayout.x1 != 0 && smartRefreshLayout.f25954u0 != null && !smartRefreshLayout.o(z12, smartRefreshLayout.f25950s0)) {
                                smartRefreshLayout.invalidate();
                            }
                        } else if (smartRefreshLayout.f25950s0.getSpinnerStyle().c) {
                            View view2 = smartRefreshLayout.f25950s0.getView();
                            ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
                            ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : SmartRefreshLayout.f25882N1;
                            view2.measure(View.MeasureSpec.makeMeasureSpec(view2.getMeasuredWidth(), Pow2.MAX_POW2), View.MeasureSpec.makeMeasureSpec(Math.max(((-smartRefreshLayout.f25915b) - marginLayoutParams2.bottomMargin) - marginLayoutParams2.topMargin, 0), Pow2.MAX_POW2));
                            int i20 = marginLayoutParams2.leftMargin;
                            int measuredHeight = (smartRefreshLayout.getMeasuredHeight() + marginLayoutParams2.topMargin) - smartRefreshLayout.f25935l0;
                            view2.layout(i20, measuredHeight - view2.getMeasuredHeight(), view2.getMeasuredWidth() + i20, measuredHeight);
                        }
                        ((x7.a) smartRefreshLayout.f25950s0).i(z10, f19, i17, i18, i19);
                    }
                    if (z10 && ((x7.a) smartRefreshLayout.f25950s0).g()) {
                        int i21 = (int) smartRefreshLayout.j;
                        int width2 = smartRefreshLayout.getWidth();
                        ((x7.a) smartRefreshLayout.f25950s0).h(i21, smartRefreshLayout.j / (width2 == 0 ? 1 : width2), width2);
                    }
                }
            }
        }
    }

    public io.reactivex.rxjava3.internal.operators.single.d e() {
        return R5.a.a((p034c8.e) this.f29948b, new p149l8.a((byte) 2, (byte) 27, null), new p149l8.a((byte) 2, BinaryMemcacheOpcodes.TOUCH, null)).d(p047d8.d.f30112e);
    }

    public void f(x7.a aVar, int i3) {
        SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) this.f29948b;
        if (smartRefreshLayout.f25954u0 == null && i3 != 0) {
            smartRefreshLayout.f25954u0 = new Paint();
        }
        if (aVar.equals(smartRefreshLayout.f25948r0)) {
            smartRefreshLayout.v1 = i3;
        } else if (aVar.equals(smartRefreshLayout.f25950s0)) {
            smartRefreshLayout.x1 = i3;
        }
    }

    public void g(RefreshState refreshState) {
        SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) this.f29948b;
        boolean z10 = smartRefreshLayout.f25892H;
        switch (p234s7.h.f37625a[refreshState.ordinal()]) {
            case 1:
                RefreshState refreshState2 = smartRefreshLayout.f25931i1;
                RefreshState refreshState3 = RefreshState.None;
                if (refreshState2 != refreshState3 && smartRefreshLayout.f25915b == 0) {
                    smartRefreshLayout.q(refreshState3);
                } else if (smartRefreshLayout.f25915b != 0) {
                    a(0);
                }
                break;
            case 2:
                if (!smartRefreshLayout.f25931i1.isOpening && smartRefreshLayout.n(smartRefreshLayout.f25884B)) {
                    smartRefreshLayout.q(RefreshState.PullDownToRefresh);
                } else {
                    smartRefreshLayout.setViceState(RefreshState.PullDownToRefresh);
                }
                break;
            case 3:
                if (smartRefreshLayout.n(smartRefreshLayout.f25885C)) {
                    RefreshState refreshState4 = smartRefreshLayout.f25931i1;
                    if (!refreshState4.isOpening && !refreshState4.isFinishing && (!smartRefreshLayout.f25910T || !z10 || !smartRefreshLayout.f25911U)) {
                        smartRefreshLayout.q(RefreshState.PullUpToLoad);
                    }
                }
                smartRefreshLayout.setViceState(RefreshState.PullUpToLoad);
                break;
            case 4:
                if (!smartRefreshLayout.f25931i1.isOpening && smartRefreshLayout.n(smartRefreshLayout.f25884B)) {
                    smartRefreshLayout.q(RefreshState.PullDownCanceled);
                    g(RefreshState.None);
                } else {
                    smartRefreshLayout.setViceState(RefreshState.PullDownCanceled);
                }
                break;
            case 5:
                if (!smartRefreshLayout.n(smartRefreshLayout.f25885C) || smartRefreshLayout.f25931i1.isOpening || (smartRefreshLayout.f25910T && z10 && smartRefreshLayout.f25911U)) {
                    smartRefreshLayout.setViceState(RefreshState.PullUpCanceled);
                } else {
                    smartRefreshLayout.q(RefreshState.PullUpCanceled);
                    g(RefreshState.None);
                }
                break;
            case 6:
                if (!smartRefreshLayout.f25931i1.isOpening && smartRefreshLayout.n(smartRefreshLayout.f25884B)) {
                    smartRefreshLayout.q(RefreshState.ReleaseToRefresh);
                } else {
                    smartRefreshLayout.setViceState(RefreshState.ReleaseToRefresh);
                }
                break;
            case 7:
                if (smartRefreshLayout.n(smartRefreshLayout.f25885C)) {
                    RefreshState refreshState5 = smartRefreshLayout.f25931i1;
                    if (!refreshState5.isOpening && !refreshState5.isFinishing && (!smartRefreshLayout.f25910T || !z10 || !smartRefreshLayout.f25911U)) {
                        smartRefreshLayout.q(RefreshState.ReleaseToLoad);
                    }
                }
                smartRefreshLayout.setViceState(RefreshState.ReleaseToLoad);
                break;
            case 8:
                if (!smartRefreshLayout.f25931i1.isOpening && smartRefreshLayout.n(smartRefreshLayout.f25884B)) {
                    smartRefreshLayout.q(RefreshState.ReleaseToTwoLevel);
                } else {
                    smartRefreshLayout.setViceState(RefreshState.ReleaseToTwoLevel);
                }
                break;
            case 9:
                if (!smartRefreshLayout.f25931i1.isOpening && smartRefreshLayout.n(smartRefreshLayout.f25884B)) {
                    smartRefreshLayout.q(RefreshState.RefreshReleased);
                } else {
                    smartRefreshLayout.setViceState(RefreshState.RefreshReleased);
                }
                break;
            case 10:
                if (!smartRefreshLayout.f25931i1.isOpening && smartRefreshLayout.n(smartRefreshLayout.f25885C)) {
                    smartRefreshLayout.q(RefreshState.LoadReleased);
                } else {
                    smartRefreshLayout.setViceState(RefreshState.LoadReleased);
                }
                break;
            case 11:
                smartRefreshLayout.setStateRefreshing(true);
                break;
            case 12:
                smartRefreshLayout.setStateLoading(true);
                break;
            default:
                smartRefreshLayout.q(refreshState);
                break;
        }
    }

    @Override // p123j1.a
    public Object get() {
        return new p113i6.h((Context) ((bleshadow.dagger.internal.c) this.f29948b).f13949a);
    }

    @Override // p212qa.d
    public void k(BluetoothDevice bluetoothDevice, byte[] bArr) {
        com.ugreen.webview.refactor.g gVar = (com.ugreen.webview.refactor.g) this.f29948b;
        if (bArr == null || bArr.length == 0) {
            boolean z10 = com.ugreen.common.l.f27667a;
            Log.e("FatFileHelper", "查询壁纸序号:返回数据为空");
            gVar.invoke(-1, -1);
            return;
        }
        p212qa.c cVarY = p195p6.a.y(bArr);
        Byte b10 = cVarY.f37476e;
        Byte b11 = cVarY.c;
        if ((b11 != null ? b11.byteValue() : (byte) 1) != 1) {
            int iA = a.a(b10);
            String log = "当前壁纸序号：" + iA;
            kotlin.jvm.internal.h.g(log, "log");
            boolean z11 = com.ugreen.common.l.f27667a;
            Log.e("FatFileHelper", log);
            gVar.invoke(0, Integer.valueOf(iA));
            return;
        }
        String log2 = "默认壁纸序号：" + b10;
        kotlin.jvm.internal.h.g(log2, "log");
        boolean z12 = com.ugreen.common.l.f27667a;
        Log.e("FatFileHelper", log2);
        if (b10 != null) {
            gVar.invoke(1, Integer.valueOf(b10.byteValue() + 30000));
        }
    }

    @Override // Nb.A
    public void onError(Throwable th) {
        ((InterfaceC0243c) this.f29948b).onError(th);
    }

    @Override // Nb.A
    public void onSubscribe(io.reactivex.rxjava3.disposables.b bVar) {
        ((InterfaceC0243c) this.f29948b).onSubscribe(bVar);
    }

    @Override // Nb.A
    public void onSuccess(Object obj) {
        ((InterfaceC0243c) this.f29948b).onComplete();
    }

    @Override // com.doubaosdk.doubaoagentsdk.api.IAliBtSender
    public void sendData(byte[] bArr, ISend2BtCallback iSend2BtCallback) {
        AiAgentSdk aiAgentSdk = (AiAgentSdk) this.f29948b;
        if (bArr != null && bArr.length != 0) {
            p169n2.a.b(aiAgentSdk.TAG, "setBtDataUploadCallback---data==> ".concat(new String(bArr)));
            aiAgentSdk.btVtransfersendData(bArr);
        } else {
            p169n2.a.b(aiAgentSdk.TAG, "sendData ignored empty data");
            if (iSend2BtCallback != null) {
                iSend2BtCallback.onSendFailed("empty data", -1);
            }
        }
    }

    @Override // com.doubaosdk.doubaoagentsdk.api.IAliBt
    public void setBtDataUploadCallback(IBtDataUploadCallback iBtDataUploadCallback) {
        AiAgentSdk aiAgentSdk = (AiAgentSdk) this.f29948b;
        p169n2.a.b(aiAgentSdk.TAG, "setBtDataUploadCallback---data==> ");
        aiAgentSdk.mBtDataUpload = iBtDataUploadCallback;
    }

    public g(p034c8.e eVar, k kVar) {
        this.f29947a = 2;
        this.f29948b = eVar;
        io.reactivex.rxjava3.subjects.f fVar = kVar.f37671h;
        p235s8.d dVar = new p235s8.d(8);
        fVar.getClass();
        new C1875i(new C1891z(fVar, dVar, 0).k(new p235s8.j(kVar, 0)), 1).m(kVar.f37667d).q(new p047d8.b(this, 0));
        new AtomicReference();
        TimeUnit timeUnit = TimeUnit.NANOSECONDS;
    }

    @Override // p212qa.d
    public void onError(BluetoothDevice bluetoothDevice, BaseError baseError) {
        String log = "查询壁纸序号失败：" + (baseError != null ? baseError.getMessage() : null);
        kotlin.jvm.internal.h.g(log, "log");
        boolean z10 = com.ugreen.common.l.f27667a;
        Log.e("FatFileHelper", log);
        ((com.ugreen.webview.refactor.g) this.f29948b).invoke(-1, -1);
    }

    public g(fb.b testsRepository) {
        this.f29947a = 9;
        kotlin.jvm.internal.h.g(testsRepository, "testsRepository");
        this.f29948b = testsRepository;
    }

    public g(Sa.f userController) {
        this.f29947a = 10;
        kotlin.jvm.internal.h.g(userController, "userController");
        this.f29948b = userController;
    }

    public g(io.mimi.sdk.core.internal.processing.datasource.usecase.b bVar, io.mimi.sdk.core.internal.processing.datasource.usecase.a aVar, p095h3.c cVar) {
        this.f29947a = 8;
        this.f29948b = cVar;
    }

    public g(int i3) {
        this.f29947a = i3;
        switch (i3) {
            case 13:
                this.f29948b = new Stack();
                break;
            case 21:
                this.f29948b = new LinkedHashMap();
                break;
        }
    }
}
