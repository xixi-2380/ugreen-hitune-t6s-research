package io.mimi.sdk.core.internal.user.usecase;

import android.net.Uri;
import io.mimi.sdk.core.MimiCoreException;
import io.mimi.sdk.core.securestore.Tokens;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.f;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f31632a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final io.mimi.sdk.core.internal.user.b f31633b;

    public a(b bVar, io.mimi.sdk.core.internal.user.b userRepository) {
        h.g(userRepository, "userRepository");
        this.f31632a = bVar;
        this.f31633b = userRepository;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Comparable a(ContinuationImpl continuationImpl) throws Exception {
        LoadUserAccountPortalAndroidUriUseCaseImpl$invoke$1 loadUserAccountPortalAndroidUriUseCaseImpl$invoke$1;
        a aVar;
        String accessToken$libcore_release;
        if (continuationImpl instanceof LoadUserAccountPortalAndroidUriUseCaseImpl$invoke$1) {
            loadUserAccountPortalAndroidUriUseCaseImpl$invoke$1 = (LoadUserAccountPortalAndroidUriUseCaseImpl$invoke$1) continuationImpl;
            int i3 = loadUserAccountPortalAndroidUriUseCaseImpl$invoke$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                loadUserAccountPortalAndroidUriUseCaseImpl$invoke$1.label = i3 - Integer.MIN_VALUE;
            } else {
                loadUserAccountPortalAndroidUriUseCaseImpl$invoke$1 = new LoadUserAccountPortalAndroidUriUseCaseImpl$invoke$1(this, continuationImpl);
            }
        } else {
            loadUserAccountPortalAndroidUriUseCaseImpl$invoke$1 = new LoadUserAccountPortalAndroidUriUseCaseImpl$invoke$1(this, continuationImpl);
        }
        Object objA = loadUserAccountPortalAndroidUriUseCaseImpl$invoke$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = loadUserAccountPortalAndroidUriUseCaseImpl$invoke$1.label;
        if (i10 == 0) {
            f.b(objA);
            loadUserAccountPortalAndroidUriUseCaseImpl$invoke$1.L$0 = this;
            loadUserAccountPortalAndroidUriUseCaseImpl$invoke$1.label = 1;
            objA = this.f31632a.a(loadUserAccountPortalAndroidUriUseCaseImpl$invoke$1);
            if (objA == coroutineSingletons) {
                return coroutineSingletons;
            }
            aVar = this;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            aVar = (a) loadUserAccountPortalAndroidUriUseCaseImpl$invoke$1.L$0;
            f.b(objA);
        }
        String str = (String) objA;
        Tokens tokens = (Tokens) aVar.f31633b.c.f31322a.getValue();
        if (tokens == null || (accessToken$libcore_release = tokens.getAccessToken$libcore_release()) == null) {
            throw new MimiCoreException.Generic("No access token was found", null, 2, 0 == true ? 1 : 0);
        }
        Uri uriBuild = Uri.parse(str).buildUpon().appendQueryParameter("token", accessToken$libcore_release).build();
        h.f(uriBuild, "userRepository.userToken…   .build()\n            }");
        return uriBuild;
    }
}
