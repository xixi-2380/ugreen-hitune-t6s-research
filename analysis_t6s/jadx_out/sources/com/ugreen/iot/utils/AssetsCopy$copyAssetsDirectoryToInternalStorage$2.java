package com.ugreen.iot.utils;

import com.alibaba.fastjson.asm.Opcodes;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/B;", "", "", "<anonymous>", "(Lkotlinx/coroutines/B;)Ljava/util/List;"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.iot.utils.AssetsCopy$copyAssetsDirectoryToInternalStorage$2", f = "AssetsCopy.kt", l = {Opcodes.DUP}, m = "invokeSuspend")
final class AssetsCopy$copyAssetsDirectoryToInternalStorage$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ String $assetDirPath;
    final /* synthetic */ String $destinationDirPath;
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;
    final /* synthetic */ d this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AssetsCopy$copyAssetsDirectoryToInternalStorage$2(d dVar, String str, String str2, Continuation<? super AssetsCopy$copyAssetsDirectoryToInternalStorage$2> continuation) {
        super(2, continuation);
        this.this$0 = dVar;
        this.$assetDirPath = str;
        this.$destinationDirPath = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        return new AssetsCopy$copyAssetsDirectoryToInternalStorage$2(this.this$0, this.$assetDirPath, this.$destinationDirPath, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0069  */
    /* JADX WARN: Code duplicated, block: B:15:0x0098 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:16:0x0099  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0099 -> B:17:0x009a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            r13 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r13.label
            r2 = 1
            if (r1 == 0) goto L32
            if (r1 != r2) goto L2a
            int r1 = r13.I$1
            int r3 = r13.I$0
            java.lang.Object r4 = r13.L$5
            java.util.List r4 = (java.util.List) r4
            java.lang.Object r5 = r13.L$4
            com.ugreen.iot.utils.d r5 = (com.ugreen.iot.utils.d) r5
            java.lang.Object r6 = r13.L$3
            java.lang.String r6 = (java.lang.String) r6
            java.lang.Object r7 = r13.L$2
            java.lang.String r7 = (java.lang.String) r7
            java.lang.Object r8 = r13.L$1
            java.lang.String[] r8 = (java.lang.String[]) r8
            java.lang.Object r9 = r13.L$0
            java.util.List r9 = (java.util.List) r9
            kotlin.f.b(r14)
            goto L9a
        L2a:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r0)
            throw r14
        L32:
            kotlin.f.b(r14)
            com.ugreen.iot.utils.d r14 = r13.this$0
            android.content.Context r14 = r14.f29077a
            android.content.res.AssetManager r14 = r14.getAssets()
            java.lang.String r1 = r13.$assetDirPath
            java.lang.String[] r14 = r14.list(r1)
            r1 = 0
            if (r14 != 0) goto L48
            java.lang.String[] r14 = new java.lang.String[r1]
        L48:
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.io.File r4 = new java.io.File
            java.lang.String r5 = r13.$destinationDirPath
            r4.<init>(r5)
            r4.mkdirs()
            java.lang.String r4 = r13.$assetDirPath
            java.lang.String r5 = r13.$destinationDirPath
            com.ugreen.iot.utils.d r6 = r13.this$0
            int r7 = r14.length
            r8 = r3
            r3 = r1
            r1 = r7
            r7 = r4
            r4 = r8
            r8 = r6
            r6 = r5
            r5 = r8
            r8 = r14
        L67:
            if (r3 >= r1) goto La0
            r14 = r8[r3]
            java.lang.String r9 = "/"
            java.lang.String r10 = androidx.compose.foundation.text.o.o(r7, r9, r14)
            java.lang.String r14 = androidx.compose.foundation.text.o.o(r6, r9, r14)
            r13.L$0 = r4
            r13.L$1 = r8
            r13.L$2 = r7
            r13.L$3 = r6
            r13.L$4 = r5
            r13.L$5 = r4
            r13.I$0 = r3
            r13.I$1 = r1
            r13.label = r2
            r5.getClass()
            Zc.d r9 = kotlinx.coroutines.L.f35055b
            com.ugreen.iot.utils.AssetsCopy$copyAssetToFile$2 r11 = new com.ugreen.iot.utils.AssetsCopy$copyAssetToFile$2
            r12 = 0
            r11.<init>(r5, r14, r10, r12)
            java.lang.Object r14 = kotlinx.coroutines.D.N(r9, r11, r13)
            if (r14 != r0) goto L99
            return r0
        L99:
            r9 = r4
        L9a:
            r4.add(r14)
            int r3 = r3 + r2
            r4 = r9
            goto L67
        La0:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ugreen.iot.utils.AssetsCopy$copyAssetsDirectoryToInternalStorage$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(B b10, Continuation<? super List<String>> continuation) {
        return ((AssetsCopy$copyAssetsDirectoryToInternalStorage$2) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
