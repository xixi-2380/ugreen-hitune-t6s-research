package com.ugreen.aiaudio.vendor.sparkchain;

import com.ugreen.aiaudio.contract.C1456m;
import com.ugreen.aiaudio.contract.C1464q;
import com.ugreen.aiaudio.contract.InterfaceC1473v;
import com.ugreen.aiaudio.contract.z0;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.InterfaceC2084j;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class x implements InterfaceC2084j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27449a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ y f27450b;

    public /* synthetic */ x(y yVar, int i3) {
        this.f27449a = i3;
        this.f27450b = yVar;
    }

    @Override // kotlinx.coroutines.flow.InterfaceC2084j
    public final Object emit(Object obj, Continuation continuation) {
        com.ugreen.aiaudio.contract.G e10;
        List<byte[]> list;
        com.ugreen.aiaudio.contract.G gE;
        Object objM708constructorimpl;
        Object objM708constructorimpl2;
        switch (this.f27449a) {
            case 0:
                kotlin.m mVar = kotlin.m.f33901a;
                byte[] input = (byte[]) obj;
                if (this.f27450b.f27453f.f27163G.v() && ((AtomicReference) this.f27450b.c.f27434a).get() == null) {
                    com.ugreen.aiaudio.platform.android.A a2 = this.f27450b.k;
                    if (a2 != null) {
                        kotlin.jvm.internal.h.g(input, "pcm16");
                        P1.c cVar = a2.f27204a;
                        synchronized (cVar) {
                            if (((AtomicBoolean) cVar.c).get() || ((AtomicBoolean) cVar.f3995d).get()) {
                                e10 = new com.ugreen.aiaudio.contract.E(new com.ugreen.aiaudio.contract.r("WAV writer is terminal"));
                            } else if (input.length % 2 != 0) {
                                e10 = new com.ugreen.aiaudio.contract.E(new C1464q("PCM16 frame must align to channel block size"));
                            } else if (cVar.f3994b + ((long) input.length) > 4294967259L) {
                                e10 = new com.ugreen.aiaudio.contract.E(new C1456m("PCM data exceeds RIFF32 size limit"));
                            } else {
                                try {
                                    ((RandomAccessFile) cVar.f3996e).write(input);
                                    cVar.f3994b += (long) input.length;
                                    objM708constructorimpl2 = Result.m708constructorimpl(mVar);
                                } catch (Throwable th) {
                                    objM708constructorimpl2 = Result.m708constructorimpl(kotlin.f.a(th));
                                }
                                Throwable thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(objM708constructorimpl2);
                                if (thM711exceptionOrNullimpl == null) {
                                    e10 = new com.ugreen.aiaudio.contract.F(kotlin.m.f33901a);
                                } else {
                                    String message = thM711exceptionOrNullimpl.getMessage();
                                    if (message == null) {
                                        message = "Unable to write WAV";
                                    }
                                    e10 = new com.ugreen.aiaudio.contract.E(new C1456m(message));
                                }
                            }
                        }
                    } else {
                        e10 = new com.ugreen.aiaudio.contract.E(new C1456m("WAV sink is missing"));
                    }
                    if (e10 instanceof com.ugreen.aiaudio.contract.E) {
                        y yVar = this.f27450b;
                        kotlinx.coroutines.D.A(yVar.f27454g, null, null, new SparkChainRecordingSession$collectPcm$2$1(yVar, e10, null), 3);
                    } else {
                        if (!(e10 instanceof com.ugreen.aiaudio.contract.F)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        q qVar = this.f27450b.f27466u;
                        qVar.getClass();
                        kotlin.jvm.internal.h.g(input, "input");
                        if (input.length == 0) {
                            list = EmptyList.INSTANCE;
                        } else {
                            byte[] bArr = (byte[]) qVar.f27434a;
                            if (bArr.length != 0) {
                                input = kotlin.collections.p.H0(bArr, input);
                            }
                            int length = input.length / 320;
                            ArrayList arrayList = new ArrayList(length);
                            int i3 = 0;
                            while (i3 < length) {
                                int i10 = i3 * 320;
                                i3++;
                                arrayList.add(kotlin.collections.p.m0(i10, i3 * 320, input));
                            }
                            qVar.f27434a = kotlin.collections.p.m0(length * 320, input.length, input);
                            list = arrayList;
                        }
                        for (byte[] pcm : list) {
                            C1487e c1487e = (C1487e) this.f27450b.f27456i.get();
                            if (c1487e != null) {
                                kotlin.jvm.internal.h.g(pcm, "pcm");
                                if (c1487e.f27411b.get()) {
                                    try {
                                        objM708constructorimpl = Result.m708constructorimpl(Integer.valueOf(c1487e.f27410a.write(pcm)));
                                    } catch (Throwable th2) {
                                        objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(th2));
                                    }
                                    Throwable thM711exceptionOrNullimpl2 = Result.m711exceptionOrNullimpl(objM708constructorimpl);
                                    if (thM711exceptionOrNullimpl2 == null) {
                                        int iIntValue = ((Number) objM708constructorimpl).intValue();
                                        gE = iIntValue == 0 ? new com.ugreen.aiaudio.contract.F(kotlin.m.f33901a) : kotlin.reflect.full.a.e(Integer.valueOf(iIntValue), "SparkChain RTASR write failed");
                                    } else {
                                        String message2 = thM711exceptionOrNullimpl2.getMessage();
                                        if (message2 == null) {
                                            message2 = "SparkChain RTASR write threw";
                                        }
                                        gE = kotlin.reflect.full.a.e(null, message2);
                                    }
                                } else {
                                    gE = new com.ugreen.aiaudio.contract.E(new com.ugreen.aiaudio.contract.r("SparkChain RTASR call is detached"));
                                }
                            } else {
                                gE = null;
                            }
                            if (gE instanceof com.ugreen.aiaudio.contract.E) {
                                y yVar2 = this.f27450b;
                                kotlinx.coroutines.D.A(yVar2.f27454g, null, null, new SparkChainRecordingSession$collectPcm$2$2(yVar2, gE, null), 3);
                            }
                        }
                    }
                    break;
                }
                return mVar;
            case 1:
                int iIntValue2 = ((Number) obj).intValue();
                y yVar3 = this.f27450b;
                if (yVar3.d()) {
                    yVar3.f27453f.i(new z0(iIntValue2));
                }
                return kotlin.m.f33901a;
            default:
                InterfaceC1473v interfaceC1473v = (InterfaceC1473v) obj;
                y yVar4 = this.f27450b;
                if (yVar4.d()) {
                    yVar4.m(interfaceC1473v);
                }
                return kotlin.m.f33901a;
        }
    }
}
