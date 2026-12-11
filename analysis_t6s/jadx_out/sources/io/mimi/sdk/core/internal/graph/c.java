package io.mimi.sdk.core.internal.graph;

import android.content.Context;
import com.google.android.exoplayer2.AbstractC1141j;
import io.mimi.sdk.core.Environment;
import io.mimi.sdk.core.api.ClientCredentials;
import io.mimi.sdk.core.api.resolution.ResolutionApi;
import io.mimi.sdk.core.api.resolution.ResolutionApiClient;
import io.mimi.sdk.core.internal.api.resolution.cache.PersistentBaseUrlStorageBroker;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import okhttp3.OkHttpClient;
import retrofit2.Retrofit;
import retrofit2.converter.moshi.MoshiConverterFactory;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f31395a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ClientCredentials f31396b;
    public final Environment c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e f31397d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Lazy f31398e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Lazy f31399f;

    public c(Context context, ClientCredentials clientCredentials, Environment environment, e eVar) {
        kotlin.jvm.internal.h.g(environment, "environment");
        this.f31395a = context;
        this.f31396b = clientCredentials;
        this.c = environment;
        this.f31397d = eVar;
        Za.a aVar = Za.a.f6800a;
        final Qa.b bVarA = aVar.a();
        final String str = null;
        this.f31398e = kotlin.d.b(new p051dc.a() { // from class: io.mimi.sdk.core.internal.graph.ApiResolutionModule$special$$inlined$lazyLogged$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // p051dc.a
            public final Xa.d invoke() {
                Xa.d dVar = new Xa.d();
                Object objValueOf = str;
                Qa.b bVar = bVarA;
                String simpleName = Xa.d.class.getSimpleName();
                if (objValueOf == null) {
                    objValueOf = Integer.valueOf(dVar.hashCode());
                }
                Qa.b.a(bVar, AbstractC1141j.o("Instance created: ", simpleName, " (tag=", objValueOf, ')'));
                return dVar;
            }
        });
        final Qa.b bVarA2 = aVar.a();
        this.f31399f = kotlin.d.b(new p051dc.a() { // from class: io.mimi.sdk.core.internal.graph.ApiResolutionModule$special$$inlined$lazyLogged$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // p051dc.a
            public final Xa.b invoke() {
                c cVar = this;
                Context context2 = cVar.f31395a;
                OkHttpClient.Builder builderCallTimeout = new OkHttpClient.Builder().callTimeout(15L, TimeUnit.SECONDS);
                kotlin.jvm.internal.h.g(builderCallTimeout, "<this>");
                kotlin.jvm.internal.h.f(context2.getApplicationContext(), "context.applicationContext");
                builderCallTimeout.addInterceptor(new p110i2.a());
                f.b(builderCallTimeout);
                f.a(builderCallTimeout);
                Object objCreate = new Retrofit.Builder().baseUrl(cVar.c.getApiResolutionUrl()).client(builderCallTimeout.build()).addConverterFactory(MoshiConverterFactory.create(io.mimi.sdk.core.j.f31635a)).build().create(ResolutionApi.class);
                kotlin.jvm.internal.h.f(objCreate, "Builder()\n            .b…esolutionApi::class.java)");
                Ya.a aVar2 = new Ya.a(new ResolutionApiClient(cVar.f31396b.getId(), (ResolutionApi) objCreate));
                c cVar2 = this;
                cVar2.getClass();
                Xa.b bVar = new Xa.b(aVar2, new io.mimi.sdk.core.internal.api.resolution.cache.b((PersistentBaseUrlStorageBroker) cVar2.f31397d.f31410g.getValue(), (Xa.d) cVar2.f31398e.getValue()), (Xa.d) this.f31398e.getValue());
                Object objValueOf = str;
                Qa.b bVar2 = bVarA2;
                String simpleName = Xa.b.class.getSimpleName();
                if (objValueOf == null) {
                    objValueOf = Integer.valueOf(bVar.hashCode());
                }
                Qa.b.a(bVar2, AbstractC1141j.o("Instance created: ", simpleName, " (tag=", objValueOf, ')'));
                return bVar;
            }
        });
    }
}
