package com.ugreen.iot.mimi.data;

import K9.n;
import android.util.Base64;
import com.realsil.sdk.dfu.DfuException;
import com.ugreen.rnmodule.ear.mimi.MimiRnException;
import com.ugreen.rnmodule.ear.mimi.MimiRnFirmwareOperation;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.E;
import kotlin.collections.p;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.m;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LK9/a;", "<anonymous>", "()LK9/a;"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.iot.mimi.data.AppMimiRnProvider$applyPreset$2", f = "AppMimiRnProvider.kt", l = {250, DfuException.ERROR_WRITE_CHARAC_NOTIFY_ERROR}, m = "invokeSuspend")
final class AppMimiRnProvider$applyPreset$2 extends SuspendLambda implements Function1 {
    final /* synthetic */ n $preset;
    int I$0;
    Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppMimiRnProvider$applyPreset$2(n nVar, Continuation<? super AppMimiRnProvider$applyPreset$2> continuation) {
        super(1, continuation);
        this.$preset = nVar;
    }

    private static final a invokeSuspend$lambda$2(String str, boolean z10, a aVar) {
        return a.a(aVar, null, str, false, false, true, aVar.f28405h || z10, 55);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<m> create(Continuation<?> continuation) {
        return new AppMimiRnProvider$applyPreset$2(this.$preset, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:36:0x0106 A[Catch: all -> 0x0144, TRY_LEAVE, TryCatch #1 {, blocks: (B:34:0x0102, B:36:0x0106, B:46:0x0146, B:47:0x0152), top: B:59:0x0102 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x011c  */
    /* JADX WARN: Code duplicated, block: B:46:0x0146 A[Catch: all -> 0x0144, TRY_ENTER, TryCatch #1 {, blocks: (B:34:0x0102, B:36:0x0106, B:46:0x0146, B:47:0x0152), top: B:59:0x0102 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x0102 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v8 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        byte[] bArrDecode;
        String strD0;
        int i3;
        ?? r8;
        byte[] bArr;
        boolean z10;
        a aVar;
        a aVarInvokeSuspend$lambda$2;
        String str;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.label;
        if (i10 != 0) {
            if (i10 == 1) {
                i3 = this.I$0;
                strD0 = (String) this.L$1;
                bArrDecode = (byte[]) this.L$0;
                kotlin.f.b(obj);
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                String str2 = (String) this.L$1;
                bArr = (byte[]) this.L$0;
                kotlin.f.b(obj);
                str = str2;
            }
            K9.a aVar2 = new K9.a(this.$preset.f3099a, str, System.currentTimeMillis(), new Integer(0));
            d dVar = d.f28412a;
            d.u("preset.apply.success payloadBytes=" + bArr.length);
            return aVar2;
        }
        kotlin.f.b(obj);
        d dVar2 = d.f28412a;
        d.u("preset.apply.start idLength=" + this.$preset.f3099a.length() + ", base64Length=" + this.$preset.f3100b.length());
        try {
            bArrDecode = Base64.decode(this.$preset.f3100b, 0);
            if (bArrDecode.length != 196) {
                throw new IllegalArgumentException("Mimi preset payload must contain exactly 196 bytes");
            }
            byte[] bArrDigest = MessageDigest.getInstance(MessageDigestAlgorithms.SHA_256).digest(bArrDecode);
            kotlin.jvm.internal.h.f(bArrDigest, "digest(...)");
            strD0 = p.D0(bArrDigest, "", new F7.c(2));
            if (!kotlin.jvm.internal.h.b(this.$preset.c, strD0)) {
                throw new IllegalStateException("Mimi preset SHA-256 does not match the decoded payload");
            }
            boolean zB = kotlin.jvm.internal.h.b(d.j().f28401d, strD0);
            boolean z11 = !zB;
            d.u("preset.apply.validated payloadBytes=" + bArrDecode.length + ", needsFirmwareUpdate=" + z11);
            if (zB) {
                d.u("preset.apply.skipFirmware reason=hash_matches");
                r8 = z11;
                bArr = bArrDecode;
                d dVar3 = d.f28412a;
                z10 = r8 != 0;
                synchronized (d.f28413b) {
                    aVar = d.f28419i;
                    if (aVar != null) {
                        throw new MimiRnException(1706, "No active Mimi device session", null, 4, null);
                    }
                    aVarInvokeSuspend$lambda$2 = invokeSuspend$lambda$2(strD0, z10, aVar);
                    d.f28419i = aVarInvokeSuspend$lambda$2;
                }
                this.L$0 = bArr;
                this.L$1 = strD0;
                this.label = 2;
                if (d.r(aVarInvokeSuspend$lambda$2, "presetApplied", this) != coroutineSingletons) {
                    str = strD0;
                    K9.a aVar3 = new K9.a(this.$preset.f3099a, str, System.currentTimeMillis(), new Integer(0));
                    d dVar4 = d.f28412a;
                    d.u("preset.apply.success payloadBytes=" + bArr.length);
                    return aVar3;
                }
            } else {
                MimiRnFirmwareOperation mimiRnFirmwareOperation = MimiRnFirmwareOperation.SET_PRESET;
                ArrayList arrayList = new ArrayList(bArrDecode.length);
                for (byte b10 : bArrDecode) {
                    arrayList.add(new Integer(b10 & 255));
                }
                Map mapN = E.N(new Pair("presetPayload", arrayList));
                this.L$0 = bArrDecode;
                this.L$1 = strD0;
                this.I$0 = z11 ? 1 : 0;
                this.label = 1;
                if (d.k(dVar2, mimiRnFirmwareOperation, mapN, this) != coroutineSingletons) {
                    i3 = z11 ? 1 : 0;
                }
            }
            return coroutineSingletons;
        } catch (IllegalArgumentException e10) {
            throw new IllegalArgumentException("Mimi preset payload is not valid Base64", e10);
        }
        r8 = i3;
        bArr = bArrDecode;
        d dVar5 = d.f28412a;
        if (r8 != 0) {
        }
        synchronized (d.f28413b) {
            aVar = d.f28419i;
            if (aVar != null) {
                throw new MimiRnException(1706, "No active Mimi device session", null, 4, null);
            }
            aVarInvokeSuspend$lambda$2 = invokeSuspend$lambda$2(strD0, z10, aVar);
            d.f28419i = aVarInvokeSuspend$lambda$2;
            this.L$0 = bArr;
            this.L$1 = strD0;
            this.label = 2;
            if (d.r(aVarInvokeSuspend$lambda$2, "presetApplied", this) != coroutineSingletons) {
                str = strD0;
                K9.a aVar4 = new K9.a(this.$preset.f3099a, str, System.currentTimeMillis(), new Integer(0));
                d dVar6 = d.f28412a;
                d.u("preset.apply.success payloadBytes=" + bArr.length);
                return aVar4;
            }
            return coroutineSingletons;
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super K9.a> continuation) {
        return ((AppMimiRnProvider$applyPreset$2) create(continuation)).invokeSuspend(m.f33901a);
    }
}
