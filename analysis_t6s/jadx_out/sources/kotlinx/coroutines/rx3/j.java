package kotlinx.coroutines.rx3;

import android.content.Context;
import android.graphics.Typeface;
import android.os.Trace;
import com.facebook.react.bridge.queue.MessageQueueThreadImpl;
import com.facebook.react.common.futures.SimpleSettableFuture;
import com.facebook.react.modules.devloading.DevLoadingModule;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.startburst.sdk.common.okhttp.OkHttpUtils;
import java.lang.reflect.Method;
import java.nio.MappedByteBuffer;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.N;
import p268w0.o;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class j implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35363a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f35364b;

    public /* synthetic */ j(Object obj, int i3) {
        this.f35363a = i3;
        this.f35364b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte[] bArr;
        com.ugreen.unisdk.h6magic.utlis.c cVarA;
        InterruptedException e10;
        int i3 = 0;
        switch (this.f35363a) {
            case 0:
                N n6 = (N) ((Ref$ObjectRef) this.f35364b).element;
                if (n6 != null) {
                    n6.dispose();
                    return;
                }
                return;
            case 1:
                MessageQueueThreadImpl.Companion.startNewBackgroundThread$lambda$0((SimpleSettableFuture) this.f35364b);
                return;
            case 2:
                p159m6.d dVar = (p159m6.d) this.f35364b;
                dVar.getClass();
                try {
                    dVar.f35884l = dVar.f35876a.getNetworkCapabilities(dVar.k);
                    dVar.e();
                    return;
                } catch (SecurityException unused) {
                    return;
                }
            case 3:
                p161m8.d dVar2 = (p161m8.d) this.f35364b;
                while (dVar2.f35903f) {
                    try {
                        dVar2.j.lock();
                        boolean z10 = dVar2.f35906i.f35651a;
                        dVar2.j.unlock();
                        if (z10) {
                            try {
                                bArr = (byte[]) dVar2.f35909n.poll(OkHttpUtils.DEFAULT_MILLISECONDS, TimeUnit.MILLISECONDS);
                                if (bArr == null) {
                                    try {
                                        Ne.b bVar = Ne.d.f3853a;
                                        bVar.o("Fc#ProtocolQueue");
                                        bVar.l("continue receive timeout", new Object[0]);
                                        try {
                                            dVar2.j.lock();
                                            dVar2.f35906i.f35651a = false;
                                            dVar2.j.unlock();
                                            dVar2.a(true, dVar2.f35906i.f35653d);
                                        } catch (Throwable th) {
                                            dVar2.j.unlock();
                                            throw th;
                                        }
                                    } catch (InterruptedException e11) {
                                        e10 = e11;
                                        Ne.b bVar2 = Ne.d.f3853a;
                                        bVar2.o("Fc#ProtocolQueue");
                                        bVar2.n(e10, "receiveTask Interrupted", new Object[0]);
                                        if (bArr == null) {
                                        }
                                    }
                                }
                            } catch (InterruptedException e12) {
                                e10 = e12;
                                bArr = null;
                            }
                        } else {
                            bArr = (byte[]) dVar2.f35909n.take();
                        }
                        if (bArr == null && bArr.length != 0) {
                            dVar2.j.lock();
                            try {
                                try {
                                    p149l8.b bVarA = p149l8.d.a(bArr);
                                    if (bVarA == null) {
                                        int iE = dVar2.f35906i.e(bArr);
                                        if (iE == 1) {
                                            byte[] bArrD = dVar2.f35906i.d();
                                            dVar2.a(false, dVar2.f35906i.f35653d);
                                            if (bArrD != null && bArrD.length != 0 && (cVarA = com.ugreen.unisdk.h6magic.utlis.c.a(bArrD)) != null) {
                                                for (p149l8.c cVar : (ArrayList) cVarA.f29941b) {
                                                    dVar2.f35901d.onNext(new p149l8.a(cVarA.f29940a, cVar.f35648a, cVar.f35649b));
                                                }
                                            }
                                        } else if (iE == 2) {
                                            dVar2.a(true, dVar2.f35906i.f35653d);
                                        }
                                    } else if (!dVar2.f35905h) {
                                        Ne.b bVar3 = Ne.d.f3853a;
                                        bVar3.o("Fc#ProtocolQueue");
                                        bVar3.l("receive ack error:not isSending", new Object[0]);
                                    } else if (dVar2.f35908m.get() == bVarA.f35647b) {
                                        dVar2.f35907l = !bVarA.f35646a;
                                        dVar2.k.signalAll();
                                    } else {
                                        Ne.b bVar4 = Ne.d.f3853a;
                                        bVar4.o("Fc#ProtocolQueue");
                                        bVar4.l("receive ack error:sequenceId except %d but %d", Integer.valueOf(dVar2.f35908m.get()), Integer.valueOf(bVarA.f35647b));
                                    }
                                } catch (Exception e13) {
                                    Ne.b bVar5 = Ne.d.f3853a;
                                    bVar5.o("Fc#ProtocolQueue");
                                    bVar5.m(e13);
                                }
                                dVar2.j.unlock();
                            } catch (Throwable th2) {
                                dVar2.j.unlock();
                                throw th2;
                            }
                        }
                    } catch (Throwable th3) {
                        dVar2.j.unlock();
                        throw th3;
                    }
                }
                Ne.b bVar6 = Ne.d.f3853a;
                bVar6.o("Fc#ProtocolQueue");
                bVar6.b("Terminated (%s)", dVar2.f35899a);
                return;
            case 4:
                DevLoadingModule.hide$lambda$1((DevLoadingModule) this.f35364b);
                return;
            case 5:
                SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) this.f35364b;
                com.ugreen.iot.ui.fragment.datamanager.a aVar = smartRefreshLayout.f25914a0;
                if (aVar != null) {
                    aVar.b(smartRefreshLayout);
                    return;
                } else {
                    smartRefreshLayout.i(2000, true, false);
                    return;
                }
            case 6:
                ((p265va.b) this.f35364b).f37963f.registerOnRcspEventListener(new p265va.a(i3));
                return;
            default:
                o oVar = (o) this.f35364b;
                synchronized (oVar.f38025d) {
                    try {
                        if (oVar.f38029h == null) {
                            return;
                        }
                        try {
                            p143l0.h hVarC = oVar.c();
                            int i10 = hVarC.f35443e;
                            if (i10 == 2) {
                                synchronized (oVar.f38025d) {
                                }
                            }
                            if (i10 != 0) {
                                throw new RuntimeException("fetchFonts result is not OK. (" + i10 + ")");
                            }
                            try {
                                Method method = androidx.core.os.h.f12681b;
                                Trace.beginSection("EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface");
                                p192p2.d dVar3 = oVar.c;
                                Context context = oVar.f38023a;
                                dVar3.getClass();
                                p143l0.h[] hVarArr = {hVarC};
                                com.facebook.imagepipeline.nativecode.b bVar7 = p093h0.f.f30721a;
                                Trace.beginSection(com.bumptech.glide.d.c0("TypefaceCompat.createFromFontInfo"));
                                try {
                                    Typeface typefaceQ = p093h0.f.f30721a.q(context, hVarArr, 0);
                                    Trace.endSection();
                                    MappedByteBuffer mappedByteBufferF = com.th3rdwave.safeareacontext.g.F(oVar.f38023a, hVarC.f35440a);
                                    if (mappedByteBufferF == null || typefaceQ == null) {
                                        throw new RuntimeException("Unable to open file.");
                                    }
                                    try {
                                        Trace.beginSection("EmojiCompat.MetadataRepo.create");
                                        kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.i iVar = new kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.i(typefaceQ, kotlin.reflect.full.a.O(mappedByteBufferF));
                                        Trace.endSection();
                                        Trace.endSection();
                                        synchronized (oVar.f38025d) {
                                            try {
                                                p078fc.b bVar8 = oVar.f38029h;
                                                if (bVar8 != null) {
                                                    bVar8.P(iVar);
                                                }
                                            } catch (Throwable th4) {
                                                throw th4;
                                            }
                                            break;
                                        }
                                        oVar.b();
                                        return;
                                    } catch (Throwable th5) {
                                        Method method2 = androidx.core.os.h.f12681b;
                                        Trace.endSection();
                                        throw th5;
                                    }
                                } catch (Throwable th6) {
                                    Trace.endSection();
                                    throw th6;
                                }
                            } catch (Throwable th7) {
                                Method method3 = androidx.core.os.h.f12681b;
                                Trace.endSection();
                                throw th7;
                            }
                            break;
                        } catch (Throwable th8) {
                            synchronized (oVar.f38025d) {
                                try {
                                    p078fc.b bVar9 = oVar.f38029h;
                                    if (bVar9 != null) {
                                        bVar9.O(th8);
                                    }
                                    oVar.b();
                                    return;
                                } catch (Throwable th9) {
                                    throw th9;
                                }
                            }
                        }
                    } catch (Throwable th10) {
                        throw th10;
                    }
                }
        }
    }
}
