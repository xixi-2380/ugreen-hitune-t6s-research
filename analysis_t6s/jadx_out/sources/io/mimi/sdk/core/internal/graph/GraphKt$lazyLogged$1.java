package io.mimi.sdk.core.internal.graph;

import com.alibaba.fastjson.asm.Opcodes;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0000\u001a\u0002H\u0001\"\u0006\b\u0000\u0010\u0001\u0018\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "T", "invoke", "()Ljava/lang/Object;"}, k = 3, mv = {1, 8, 0}, xi = Opcodes.ARETURN)
public final class GraphKt$lazyLogged$1 extends Lambda implements p051dc.a {
    final /* synthetic */ p051dc.a $initializer;
    final /* synthetic */ Qa.b $logger;
    final /* synthetic */ String $tag;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GraphKt$lazyLogged$1(p051dc.a aVar, String str, Qa.b bVar) {
        super(0);
        this.$initializer = aVar;
        this.$tag = str;
        this.$logger = bVar;
    }

    @Override // p051dc.a
    public final Object invoke() {
        this.$initializer.invoke();
        kotlin.jvm.internal.h.m();
        throw null;
    }
}
