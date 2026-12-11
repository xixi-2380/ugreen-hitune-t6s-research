package io.mimi.sdk.core.internal.graph;

import android.content.Context;
import com.squareup.moshi.z;
import io.mimi.sdk.core.api.AuthInterceptor;
import io.mimi.sdk.core.api.ClientCredentials;
import io.mimi.sdk.core.api.VersionInterceptor;
import io.mimi.sdk.core.api.auth.AuthApi;
import io.mimi.sdk.core.api.auth.AuthApiClient;
import io.mimi.sdk.core.api.auth.AuthApiClientKt;
import io.mimi.sdk.core.api.config.RemoteConfigApi;
import io.mimi.sdk.core.api.config.RemoteConfigApiClient;
import io.mimi.sdk.core.api.group.GroupApiClient;
import io.mimi.sdk.core.api.group.GroupsApi;
import io.mimi.sdk.core.api.interceptor.BaseUrlRewriter;
import io.mimi.sdk.core.api.interceptor.DynamicBaseUrlInterceptor;
import io.mimi.sdk.core.api.personalization.PersonalizationApi;
import io.mimi.sdk.core.api.personalization.PersonalizationApiClient;
import io.mimi.sdk.core.api.tests.TestsApi;
import io.mimi.sdk.core.api.tests.TestsApiClient;
import io.mimi.sdk.core.api.users.UsersApi;
import io.mimi.sdk.core.api.users.UsersApiClient;
import io.mimi.sdk.core.model.MimiUser;
import io.mimi.sdk.core.securestore.Tokens;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import retrofit2.Retrofit;
import retrofit2.converter.moshi.MoshiConverterFactory;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f31388a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Lazy f31389b;
    public final Lazy c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Lazy f31390d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Lazy f31391e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Lazy f31392f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Lazy f31393g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Lazy f31394h;

    public b(final ClientCredentials clientCredentials, final Context context, c cVar, final k kVar, final p103hb.a aVar) {
        this.f31388a = cVar;
        Za.a aVar2 = Za.a.f6800a;
        final Qa.b bVarA = aVar2.a();
        final String str = null;
        this.f31389b = kotlin.d.b(new p051dc.a() { // from class: io.mimi.sdk.core.internal.graph.ApiClientModule$special$$inlined$lazyLogged$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // p051dc.a
            public final AuthApiClient invoke() {
                Object objCreate = b.a(this).create(AuthApi.class);
                kotlin.jvm.internal.h.f(objCreate, "createApi()");
                AuthApiClient authApiClient = new AuthApiClient((AuthApi) objCreate, clientCredentials);
                Object objValueOf = str;
                Qa.b bVar = bVarA;
                if (objValueOf == null) {
                    objValueOf = Integer.valueOf(authApiClient.hashCode());
                }
                Qa.b.a(bVar, "Instance created: AuthApiClient (tag=" + objValueOf + ')');
                return authApiClient;
            }
        });
        final Qa.b bVarA2 = aVar2.a();
        this.c = kotlin.d.b(new p051dc.a() { // from class: io.mimi.sdk.core.internal.graph.ApiClientModule$special$$inlined$lazyLogged$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // p051dc.a
            public final UsersApiClient invoke() {
                Object objCreate = b.a(this).create(UsersApi.class);
                kotlin.jvm.internal.h.f(objCreate, "createApi()");
                UsersApiClient usersApiClient = new UsersApiClient((UsersApi) objCreate);
                Object objValueOf = str;
                Qa.b bVar = bVarA2;
                if (objValueOf == null) {
                    objValueOf = Integer.valueOf(usersApiClient.hashCode());
                }
                Qa.b.a(bVar, "Instance created: UsersApiClient (tag=" + objValueOf + ')');
                return usersApiClient;
            }
        });
        final Qa.b bVarA3 = aVar2.a();
        this.f31390d = kotlin.d.b(new p051dc.a() { // from class: io.mimi.sdk.core.internal.graph.ApiClientModule$special$$inlined$lazyLogged$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // p051dc.a
            public final TestsApiClient invoke() {
                Object objCreate = b.a(this).create(TestsApi.class);
                kotlin.jvm.internal.h.f(objCreate, "createApi()");
                TestsApiClient testsApiClient = new TestsApiClient((TestsApi) objCreate);
                Object objValueOf = str;
                Qa.b bVar = bVarA3;
                if (objValueOf == null) {
                    objValueOf = Integer.valueOf(testsApiClient.hashCode());
                }
                Qa.b.a(bVar, "Instance created: TestsApiClient (tag=" + objValueOf + ')');
                return testsApiClient;
            }
        });
        final Qa.b bVarA4 = aVar2.a();
        this.f31391e = kotlin.d.b(new p051dc.a() { // from class: io.mimi.sdk.core.internal.graph.ApiClientModule$special$$inlined$lazyLogged$default$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // p051dc.a
            public final PersonalizationApiClient invoke() {
                Object objCreate = b.a(this).create(PersonalizationApi.class);
                kotlin.jvm.internal.h.f(objCreate, "createApi()");
                PersonalizationApiClient personalizationApiClient = new PersonalizationApiClient((PersonalizationApi) objCreate, aVar);
                Object objValueOf = str;
                Qa.b bVar = bVarA4;
                if (objValueOf == null) {
                    objValueOf = Integer.valueOf(personalizationApiClient.hashCode());
                }
                Qa.b.a(bVar, "Instance created: PersonalizationApiClient (tag=" + objValueOf + ')');
                return personalizationApiClient;
            }
        });
        final Qa.b bVarA5 = aVar2.a();
        this.f31392f = kotlin.d.b(new p051dc.a() { // from class: io.mimi.sdk.core.internal.graph.ApiClientModule$special$$inlined$lazyLogged$default$5
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // p051dc.a
            public final GroupApiClient invoke() {
                Object objCreate = b.a(this).create(GroupsApi.class);
                kotlin.jvm.internal.h.f(objCreate, "createApi()");
                GroupApiClient groupApiClient = new GroupApiClient((GroupsApi) objCreate);
                Object objValueOf = str;
                Qa.b bVar = bVarA5;
                if (objValueOf == null) {
                    objValueOf = Integer.valueOf(groupApiClient.hashCode());
                }
                Qa.b.a(bVar, "Instance created: GroupApiClient (tag=" + objValueOf + ')');
                return groupApiClient;
            }
        });
        final Qa.b bVarA6 = aVar2.a();
        this.f31393g = kotlin.d.b(new p051dc.a() { // from class: io.mimi.sdk.core.internal.graph.ApiClientModule$special$$inlined$lazyLogged$default$6
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // p051dc.a
            public final RemoteConfigApiClient invoke() {
                Object objCreate = b.a(this).create(RemoteConfigApi.class);
                kotlin.jvm.internal.h.f(objCreate, "createApi()");
                RemoteConfigApiClient remoteConfigApiClient = new RemoteConfigApiClient((RemoteConfigApi) objCreate);
                Object objValueOf = str;
                Qa.b bVar = bVarA6;
                if (objValueOf == null) {
                    objValueOf = Integer.valueOf(remoteConfigApiClient.hashCode());
                }
                Qa.b.a(bVar, "Instance created: RemoteConfigApiClient (tag=" + objValueOf + ')');
                return remoteConfigApiClient;
            }
        });
        final Qa.b bVarA7 = aVar2.a();
        final String str2 = null;
        this.f31394h = kotlin.d.b(new p051dc.a() { // from class: io.mimi.sdk.core.internal.graph.ApiClientModule$special$$inlined$lazyLogged$default$7
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // p051dc.a
            public final Retrofit invoke() {
                DynamicBaseUrlInterceptor dynamicBaseUrlInterceptor = new DynamicBaseUrlInterceptor(new BaseUrlRewriter(), (Xa.a) this.f31388a.f31399f.getValue());
                final b bVar = this;
                p051dc.a aVar3 = new p051dc.a() { // from class: io.mimi.sdk.core.internal.graph.ApiClientModule$retrofit$2$authInterceptor$1
                    {
                        super(0);
                    }

                    @Override // p051dc.a
                    public final HttpUrl invoke() {
                        return ((Xa.b) ((Xa.a) bVar.f31388a.f31399f.getValue())).a().newBuilder().addPathSegments(AuthApiClientKt.TOKEN_PATH).build();
                    }
                };
                ClientCredentials clientCredentials2 = clientCredentials;
                final k kVar2 = kVar;
                p051dc.a aVar4 = new p051dc.a() { // from class: io.mimi.sdk.core.internal.graph.ApiClientModule$retrofit$2$authInterceptor$2
                    {
                        super(0);
                    }

                    @Override // p051dc.a
                    public final MimiUser invoke() {
                        return (MimiUser) ((Oa.a) kVar2.b().a().f31322a.getValue()).f3916a;
                    }
                };
                final k kVar3 = kVar;
                p051dc.a aVar5 = new p051dc.a() { // from class: io.mimi.sdk.core.internal.graph.ApiClientModule$retrofit$2$authInterceptor$3
                    {
                        super(0);
                    }

                    @Override // p051dc.a
                    public final Tokens invoke() {
                        return (Tokens) kVar3.b().c.f31322a.getValue();
                    }
                };
                ApiClientModule$retrofit$2$authInterceptor$4 apiClientModule$retrofit$2$authInterceptor$4 = new ApiClientModule$retrofit$2$authInterceptor$4(kVar);
                z zVar = io.mimi.sdk.core.j.f31635a;
                OkHttpClient.Builder builderAddInterceptor = new OkHttpClient.Builder().callTimeout(15L, TimeUnit.SECONDS).addInterceptor(dynamicBaseUrlInterceptor).addInterceptor(new VersionInterceptor(null, 1, 0 == true ? 1 : 0)).addInterceptor(new AuthInterceptor(aVar3, clientCredentials2, aVar4, aVar5, apiClientModule$retrofit$2$authInterceptor$4, zVar));
                Context context2 = context;
                kotlin.jvm.internal.h.g(builderAddInterceptor, "<this>");
                kotlin.jvm.internal.h.g(context2, "context");
                kotlin.jvm.internal.h.f(context2.getApplicationContext(), "context.applicationContext");
                builderAddInterceptor.addInterceptor(new p110i2.a());
                f.b(builderAddInterceptor);
                f.a(builderAddInterceptor);
                Retrofit retrofitBuild = new Retrofit.Builder().baseUrl("https://undefined/").client(builderAddInterceptor.build()).addConverterFactory(MoshiConverterFactory.create(zVar)).build();
                Object objValueOf = str2;
                Qa.b bVar2 = bVarA7;
                if (objValueOf == null) {
                    objValueOf = Integer.valueOf(retrofitBuild != null ? retrofitBuild.hashCode() : 0);
                }
                Qa.b.a(bVar2, "Instance created: Retrofit (tag=" + objValueOf + ')');
                return retrofitBuild;
            }
        });
    }

    public static final Retrofit a(b bVar) {
        Object value = bVar.f31394h.getValue();
        kotlin.jvm.internal.h.f(value, "<get-retrofit>(...)");
        return (Retrofit) value;
    }
}
