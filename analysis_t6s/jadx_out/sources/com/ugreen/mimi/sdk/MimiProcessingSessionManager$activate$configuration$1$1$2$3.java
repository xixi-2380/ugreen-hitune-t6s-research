package com.ugreen.mimi.sdk;

import K9.n;
import com.alibaba.fastjson.asm.Opcodes;
import io.mimi.sdk.processing.model.Personalization;
import java.security.MessageDigest;
import java.util.Base64;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.collections.p;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.f;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.h;
import kotlin.m;
import kotlin.text.q;
import kotlinx.coroutines.D;
import kotlinx.coroutines.flow.U0;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lio/mimi/sdk/processing/model/Personalization$PersonalizationPreset;", "sdkPreset", "Lio/mimi/sdk/processing/c;", "<anonymous>", "(Lio/mimi/sdk/processing/model/Personalization$PersonalizationPreset;)Lio/mimi/sdk/processing/c;"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.mimi.sdk.MimiProcessingSessionManager$activate$configuration$1$1$2$3", f = "MimiProcessingSessionManager.kt", l = {Opcodes.DCMPL, Opcodes.INVOKESTATIC}, m = "invokeSuspend")
final class MimiProcessingSessionManager$activate$configuration$1$1$2$3 extends SuspendLambda implements Function2 {
    final /* synthetic */ MimiProcessingSessionMode $mode;
    final /* synthetic */ long $token;
    /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ b this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MimiProcessingSessionManager$activate$configuration$1$1$2$3(b bVar, long j, MimiProcessingSessionMode mimiProcessingSessionMode, Continuation<? super MimiProcessingSessionManager$activate$configuration$1$1$2$3> continuation) {
        super(2, continuation);
        this.this$0 = bVar;
        this.$token = j;
        this.$mode = mimiProcessingSessionMode;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<m> create(Object obj, Continuation<?> continuation) {
        MimiProcessingSessionManager$activate$configuration$1$1$2$3 mimiProcessingSessionManager$activate$configuration$1$1$2$3 = new MimiProcessingSessionManager$activate$configuration$1$1$2$3(this.this$0, this.$token, this.$mode, continuation);
        mimiProcessingSessionManager$activate$configuration$1$1$2$3.L$0 = obj;
        return mimiProcessingSessionManager$activate$configuration$1$1$2$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Personalization.PersonalizationPreset personalizationPreset, Continuation<? super io.mimi.sdk.processing.c> continuation) {
        return ((MimiProcessingSessionManager$activate$configuration$1$1$2$3) create(personalizationPreset, continuation)).invokeSuspend(m.f33901a);
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0109  */
    /* JADX WARN: Code duplicated, block: B:42:0x0119  */
    /* JADX WARN: Code duplicated, block: B:55:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:57:0x01df  */
    /* JADX WARN: Code duplicated, block: B:60:0x0206  */
    /* JADX WARN: Instruction removed from duplicated block: B:42:0x0119, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:60:0x0206, please report this as an issue */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        b bVar;
        Object value;
        b bVar2;
        b bVar3;
        Object value2;
        b bVar4;
        String payload;
        String id2;
        b bVar5;
        b bVar6;
        Throwable thM711exceptionOrNullimpl;
        b bVar7;
        long j;
        b bVar8;
        Throwable thM711exceptionOrNullimpl2;
        K9.a aVar;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 != 0) {
            if (i3 == 1) {
                bVar3 = (b) this.L$1;
                bVar4 = (b) this.L$0;
                f.b(obj);
                value2 = ((Result) obj).getValue();
                bVar5 = this.this$0;
                if (Result.m715isSuccessimpl(value2)) {
                    b.c(bVar5, "applicators preset clear success");
                }
                bVar6 = this.this$0;
                thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(value2);
                if (thM711exceptionOrNullimpl != null) {
                    String simpleName = thM711exceptionOrNullimpl.getClass().getSimpleName();
                    bVar6.getClass();
                    b.b(bVar6, "applicators preset clear failed: " + simpleName + ": " + b.j(thM711exceptionOrNullimpl));
                }
                b.a(bVar3, value2, this.$token);
                return b.d(bVar4, value2);
            }
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            bVar = (b) this.L$1;
            bVar2 = (b) this.L$0;
            f.b(obj);
            value = ((Result) obj).getValue();
            bVar7 = this.this$0;
            j = this.$token;
            if (Result.m715isSuccessimpl(value)) {
                aVar = (K9.a) value;
                b.c(bVar7, "applicators preset transport success");
                if (bVar7.g(j)) {
                    bVar7.f29364h.k(aVar);
                    bVar7.f29365i.incrementAndGet();
                    bVar7.f29359b.invoke(new K9.c(aVar));
                    D.A(bVar7.f29361e, null, null, new MimiProcessingSessionManager$synchronizeIntensityAfterPreset$1(bVar7, j, null), 3);
                }
            }
            bVar8 = this.this$0;
            thM711exceptionOrNullimpl2 = Result.m711exceptionOrNullimpl(value);
            if (thM711exceptionOrNullimpl2 != null) {
                String simpleName2 = thM711exceptionOrNullimpl2.getClass().getSimpleName();
                bVar8.getClass();
                b.b(bVar8, "applicators preset transport failed: " + simpleName2 + ": " + b.j(thM711exceptionOrNullimpl2));
            }
            b.a(bVar, value, this.$token);
            return b.d(bVar2, value);
        }
        f.b(obj);
        Personalization.PersonalizationPreset personalizationPreset = (Personalization.PersonalizationPreset) this.L$0;
        b bVar9 = this.this$0;
        boolean z10 = personalizationPreset != null;
        Integer num = (personalizationPreset == null || (id2 = personalizationPreset.getId()) == null) ? null : new Integer(id2.length());
        Integer num2 = (personalizationPreset == null || (payload = personalizationPreset.getPayload()) == null) ? null : new Integer(payload.length());
        b.c(bVar9, "applicators preset: present=" + z10 + ", idLength=" + num + ", base64Length=" + num2 + ", sessionCurrent=" + this.this$0.g(this.$token) + ", mode=" + this.$mode);
        if (!this.this$0.g(this.$token)) {
            b.b(this.this$0, "applicators preset rejected: stale session");
            return new io.mimi.sdk.processing.a("The Mimi processing session is no longer active");
        }
        if (this.$mode == MimiProcessingSessionMode.PREPARING) {
            b.c(this.this$0, "applicators preset ignored by identity preparation session");
            return io.mimi.sdk.processing.b.f31664a;
        }
        if (personalizationPreset == null) {
            b.c(this.this$0, "applicators preset clear requested");
            this.this$0.f29363g.k(null);
            this.this$0.f29364h.k(null);
            b bVar10 = this.this$0;
            J9.a aVar2 = bVar10.f29358a;
            this.L$0 = bVar10;
            this.L$1 = bVar10;
            this.label = 1;
            Object objI = aVar2.i(this);
            if (objI != coroutineSingletons) {
                bVar3 = bVar10;
                value2 = objI;
                bVar4 = bVar3;
                bVar5 = this.this$0;
                if (Result.m715isSuccessimpl(value2)) {
                    b.c(bVar5, "applicators preset clear success");
                }
                bVar6 = this.this$0;
                thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(value2);
                if (thM711exceptionOrNullimpl != null) {
                    String simpleName3 = thM711exceptionOrNullimpl.getClass().getSimpleName();
                    bVar6.getClass();
                    b.b(bVar6, "applicators preset clear failed: " + simpleName3 + ": " + b.j(thM711exceptionOrNullimpl));
                }
                b.a(bVar3, value2, this.$token);
                return b.d(bVar4, value2);
            }
        } else {
            if (q.N0(personalizationPreset.getId())) {
                throw new IllegalArgumentException("Mimi returned a preset without an id");
            }
            if (q.N0(personalizationPreset.getPayload())) {
                throw new IllegalArgumentException("Mimi returned an empty preset payload");
            }
            String id3 = personalizationPreset.getId();
            String payload2 = personalizationPreset.getPayload();
            byte[] bArrDecode = Base64.getDecoder().decode(personalizationPreset.getPayload());
            h.f(bArrDecode, "decode(...)");
            byte[] bArrDigest = MessageDigest.getInstance(MessageDigestAlgorithms.SHA_256).digest(bArrDecode);
            h.f(bArrDigest, "digest(...)");
            n nVar = new n(id3, payload2, p.D0(bArrDigest, "", new F7.c(2)));
            U0 u3 = this.this$0.f29363g;
            u3.getClass();
            u3.l(null, nVar);
            this.this$0.f29359b.invoke(new K9.d(id3));
            b.c(this.this$0, "applicators preset transport start");
            b bVar11 = this.this$0;
            J9.a aVar3 = bVar11.f29358a;
            this.L$0 = bVar11;
            this.L$1 = bVar11;
            this.label = 2;
            Object objE = aVar3.e(nVar, this);
            if (objE != coroutineSingletons) {
                bVar = bVar11;
                value = objE;
                bVar2 = bVar;
                bVar7 = this.this$0;
                j = this.$token;
                if (Result.m715isSuccessimpl(value)) {
                    aVar = (K9.a) value;
                    b.c(bVar7, "applicators preset transport success");
                    if (bVar7.g(j)) {
                        bVar7.f29364h.k(aVar);
                        bVar7.f29365i.incrementAndGet();
                        bVar7.f29359b.invoke(new K9.c(aVar));
                        D.A(bVar7.f29361e, null, null, new MimiProcessingSessionManager$synchronizeIntensityAfterPreset$1(bVar7, j, null), 3);
                    }
                }
                bVar8 = this.this$0;
                thM711exceptionOrNullimpl2 = Result.m711exceptionOrNullimpl(value);
                if (thM711exceptionOrNullimpl2 != null) {
                    String simpleName4 = thM711exceptionOrNullimpl2.getClass().getSimpleName();
                    bVar8.getClass();
                    b.b(bVar8, "applicators preset transport failed: " + simpleName4 + ": " + b.j(thM711exceptionOrNullimpl2));
                }
                b.a(bVar, value, this.$token);
                return b.d(bVar2, value);
            }
        }
        return coroutineSingletons;
    }
}
