package com.ugreen.fitcloudsdk;

import Nb.AbstractC0241a;
import android.content.Context;
import android.net.Uri;
import android.util.Log;
import com.topstep.fitcloud.sdk.v2.dfu.FcDfuManager$DfuType;
import com.topstep.wearkit.base.connector.ConnectorState;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.m;
import kotlinx.coroutines.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 7, 1})
@Wb.c(c = "com.ugreen.fitcloudsdk.FcPlateManager$doSend$1", f = "FcPlateManager.kt", l = {156}, m = "invokeSuspend")
final class FcPlateManager$doSend$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ byte[] $byteArray;
    final /* synthetic */ Context $context;
    final /* synthetic */ p210q8.i $fcDialManager;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FcPlateManager$doSend$1(Context context, byte[] bArr, p210q8.i iVar, Continuation<? super FcPlateManager$doSend$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$byteArray = bArr;
        this.$fcDialManager = iVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<m> create(Object obj, Continuation<?> continuation) {
        return new FcPlateManager$doSend$1(this.$context, this.$byteArray, this.$fcDialManager, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws IOException {
        p034c8.e eVarB;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        try {
            if (i3 == 0) {
                kotlin.f.b(obj);
                ConnectorState connectorState = ConnectorState.CONNECTED;
                p034c8.f fVar = k.f28224b;
                if (connectorState == ((fVar == null || (eVarB = fVar.b()) == null) ? null : eVarB.f14163f.h())) {
                    kotlinx.coroutines.internal.e eVar = c.f28206a;
                    Context context = this.$context;
                    byte[] byteArray = this.$byteArray;
                    kotlin.jvm.internal.h.g(context, "context");
                    kotlin.jvm.internal.h.g(byteArray, "byteArray");
                    File cacheDir = context.getCacheDir();
                    kotlin.jvm.internal.h.f(cacheDir, "context.cacheDir");
                    File fileCreateTempFile = File.createTempFile("temp_", ".bin", cacheDir);
                    kotlin.jvm.internal.h.f(fileCreateTempFile, "createTempFile(\"temp_\", \".bin\", directory)");
                    try {
                        FileOutputStream fileOutputStream = new FileOutputStream(fileCreateTempFile);
                        try {
                            fileOutputStream.write(byteArray);
                            fileOutputStream.close();
                            Uri uriFromFile = Uri.fromFile(fileCreateTempFile);
                            kotlin.jvm.internal.h.f(uriFromFile, "fromFile(file)");
                            p210q8.i iVar = this.$fcDialManager;
                            if (iVar != null) {
                                AbstractC0241a abstractC0241aB = p210q8.i.b(iVar, FcDfuManager$DfuType.DIAL, uriFromFile, (byte) 0);
                                this.label = 1;
                                if (kotlinx.coroutines.rx3.f.c(abstractC0241aB, this) == coroutineSingletons) {
                                    return coroutineSingletons;
                                }
                            }
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                R5.a.k(fileOutputStream, th);
                                throw th2;
                            }
                        }
                    } catch (IOException e10) {
                        fileCreateTempFile.delete();
                        throw new RuntimeException("Failed to convert byteArray to Uri", e10);
                    }
                }
                return m.f33901a;
            }
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
        } catch (Exception e11) {
            Log.d("FcPlateManager", "传输壁纸错误 " + e11.getMessage());
        }
        return m.f33901a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(B b10, Continuation<? super m> continuation) {
        return ((FcPlateManager$doSend$1) create(b10, continuation)).invokeSuspend(m.f33901a);
    }
}
