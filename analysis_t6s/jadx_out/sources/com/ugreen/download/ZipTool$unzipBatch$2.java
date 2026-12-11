package com.ugreen.download;

import java.io.File;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.t;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.m;
import kotlin.text.q;
import kotlinx.coroutines.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/B;", "", "", "", "<anonymous>", "(Lkotlinx/coroutines/B;)Ljava/util/Map;"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.download.ZipTool$unzipBatch$2", f = "ZipTool.kt", l = {}, m = "invokeSuspend")
final class ZipTool$unzipBatch$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ boolean $deleteZipAfterExtract;
    final /* synthetic */ String $destDirPath;
    final /* synthetic */ e $listener;
    final /* synthetic */ List<String> $zipFiles;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ZipTool$unzipBatch$2(List<String> list, e eVar, String str, boolean z10, Continuation<? super ZipTool$unzipBatch$2> continuation) {
        super(2, continuation);
        this.$zipFiles = list;
        this.$destDirPath = str;
        this.$deleteZipAfterExtract = z10;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<m> create(Object obj, Continuation<?> continuation) {
        return new ZipTool$unzipBatch$2(this.$zipFiles, null, this.$destDirPath, this.$deleteZipAfterExtract, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.f.b(obj);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.$zipFiles.size();
        List<String> list = this.$zipFiles;
        String str = this.$destDirPath;
        boolean z10 = this.$deleteZipAfterExtract;
        int i3 = 0;
        int i10 = 0;
        for (Object obj2 : list) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                t.g0();
                throw null;
            }
            String str2 = (String) obj2;
            String name = new File(str2).getName();
            kotlin.jvm.internal.h.f(name, "getName(...)");
            String absolutePath = new File(str, q.i1(name, ".", name)).getAbsolutePath();
            kotlin.jvm.internal.h.f(absolutePath, "getAbsolutePath(...)");
            linkedHashMap.put(str2, Boolean.valueOf(h.g(str2, absolutePath, z10, new p031c5.e())));
            i10 = i11;
        }
        Collection collectionValues = linkedHashMap.values();
        if (!(collectionValues instanceof Collection) || !collectionValues.isEmpty()) {
            Iterator it = collectionValues.iterator();
            while (it.hasNext()) {
                if (((Boolean) it.next()).booleanValue() && (i3 = i3 + 1) < 0) {
                    t.f0();
                    throw null;
                }
            }
        }
        return linkedHashMap;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(B b10, Continuation<? super Map<String, Boolean>> continuation) {
        return ((ZipTool$unzipBatch$2) create(b10, continuation)).invokeSuspend(m.f33901a);
    }
}
