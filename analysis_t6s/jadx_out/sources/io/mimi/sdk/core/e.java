package io.mimi.sdk.core;

import com.squareup.moshi.k;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Lazy f31339a = kotlin.d.b(new p051dc.a() { // from class: io.mimi.sdk.core.MimiCoreExceptionKt$errorDetailsAdapter$2
        @Override // p051dc.a
        public final k invoke() {
            return j.f31635a.a(ServerError.class);
        }
    });

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Lazy f31340b = kotlin.d.b(new p051dc.a() { // from class: io.mimi.sdk.core.MimiCoreExceptionKt$oAuth2ErrorDetailsAdapter$2
        @Override // p051dc.a
        public final k invoke() {
            return j.f31635a.a(OAuth2Error.class);
        }
    });
}
