package io.mimi.sdk.core.internal.graph;

import io.mimi.sdk.core.securestore.Tokens;
import kotlin.Metadata;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlinx.coroutines.D;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final /* synthetic */ class ApiClientModule$retrofit$2$authInterceptor$4 extends FunctionReferenceImpl implements Function1 {
    final /* synthetic */ k $repositoryModule;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ApiClientModule$retrofit$2$authInterceptor$4(k kVar) {
        super(1, kotlin.jvm.internal.g.class, "blockingWriteTokens", "retrofit_delegate$lambda$6$blockingWriteTokens(Lio/mimi/sdk/core/internal/graph/RepositoryModule;Lio/mimi/sdk/core/securestore/Tokens;)V", 0);
        this.$repositoryModule = kVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) throws Throwable {
        invoke((Tokens) obj);
        return kotlin.m.f33901a;
    }

    public final void invoke(Tokens tokens) throws Throwable {
        D.F(EmptyCoroutineContext.INSTANCE, new ApiClientModule$retrofit$2$blockingWriteTokens$1(this.$repositoryModule, tokens, null));
    }
}
