package io.mimi.sdk.core.internal.user;

import io.mimi.sdk.common.observable.c;
import io.mimi.sdk.core.model.MimiUser;
import io.mimi.sdk.core.securestore.Tokens;
import kotlin.Lazy;
import kotlin.d;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.h;
import kotlin.m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final io.mimi.sdk.core.securestore.a f31630a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Lazy f31631b;
    public final c c;

    /* JADX WARN: Type inference failed for: r3v2, types: [io.mimi.sdk.core.internal.user.UserRepositoryImpl$userTokens$1, kotlin.jvm.internal.Lambda] */
    public b(io.mimi.sdk.core.securestore.a authStore) {
        h.g(authStore, "authStore");
        this.f31630a = authStore;
        this.f31631b = d.b(new p051dc.a() { // from class: io.mimi.sdk.core.internal.user.UserRepositoryImpl$mimiUser$2
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r1v1, types: [io.mimi.sdk.core.internal.user.UserRepositoryImpl$mimiUser$2$1, kotlin.jvm.internal.Lambda] */
            @Override // p051dc.a
            public final c invoke() {
                c cVar = new c(new Oa.a(this.this$0.f31630a.getUserProfile()), "mimiUser");
                final b bVar = this.this$0;
                cVar.f31324d = new Function1() { // from class: io.mimi.sdk.core.internal.user.UserRepositoryImpl$mimiUser$2.1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((Oa.a) obj);
                        return m.f33901a;
                    }

                    public final void invoke(Oa.a it) {
                        h.g(it, "it");
                        bVar.f31630a.setUserProfile((MimiUser) it.f3916a);
                    }
                };
                return cVar;
            }
        });
        c cVar = new c(authStore.getTokens(), "userTokens");
        cVar.f31324d = new Function1() { // from class: io.mimi.sdk.core.internal.user.UserRepositoryImpl$userTokens$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Tokens) obj);
                return m.f33901a;
            }

            public final void invoke(Tokens tokens) {
                this.this$0.f31630a.setTokens(tokens);
            }
        };
        this.c = cVar;
    }

    public final c a() {
        return (c) this.f31631b.getValue();
    }
}
