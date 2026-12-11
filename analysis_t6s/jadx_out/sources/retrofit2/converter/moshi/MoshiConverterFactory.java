package retrofit2.converter.moshi;

import Ra.c;
import com.squareup.moshi.i;
import com.squareup.moshi.k;
import com.squareup.moshi.m;
import com.squareup.moshi.z;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Set;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import p016b2.b;
import retrofit2.Converter;
import retrofit2.Retrofit;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class MoshiConverterFactory extends Converter.Factory {
    private final boolean failOnUnknown;
    private final boolean lenient;
    private final z moshi;
    private final boolean serializeNulls;

    private MoshiConverterFactory(z zVar, boolean z10, boolean z11, boolean z12) {
        this.moshi = zVar;
        this.lenient = z10;
        this.failOnUnknown = z11;
        this.serializeNulls = z12;
    }

    public static MoshiConverterFactory create() {
        return create(new z(new b(1, false)));
    }

    private static Set<? extends Annotation> jsonAnnotations(Annotation[] annotationArr) {
        LinkedHashSet linkedHashSet = null;
        for (Annotation annotation : annotationArr) {
            if (annotation.annotationType().isAnnotationPresent(m.class)) {
                if (linkedHashSet == null) {
                    linkedHashSet = new LinkedHashSet();
                }
                linkedHashSet.add(annotation);
            }
        }
        return linkedHashSet != null ? Collections.unmodifiableSet(linkedHashSet) : Collections.EMPTY_SET;
    }

    public MoshiConverterFactory asLenient() {
        return new MoshiConverterFactory(this.moshi, true, this.failOnUnknown, this.serializeNulls);
    }

    public MoshiConverterFactory failOnUnknown() {
        return new MoshiConverterFactory(this.moshi, this.lenient, true, this.serializeNulls);
    }

    @Override // retrofit2.Converter.Factory
    public Converter<?, RequestBody> requestBodyConverter(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, Retrofit retrofit) {
        k kVarB = this.moshi.b(type, jsonAnnotations(annotationArr), null);
        if (this.lenient) {
            kVarB = new i(kVarB);
        }
        if (this.failOnUnknown) {
            kVarB = new c(kVarB, 2);
        }
        if (this.serializeNulls) {
            kVarB = new c(kVarB, 1);
        }
        return new MoshiRequestBodyConverter(kVarB);
    }

    @Override // retrofit2.Converter.Factory
    public Converter<ResponseBody, ?> responseBodyConverter(Type type, Annotation[] annotationArr, Retrofit retrofit) {
        k kVarB = this.moshi.b(type, jsonAnnotations(annotationArr), null);
        if (this.lenient) {
            kVarB = new i(kVarB);
        }
        if (this.failOnUnknown) {
            kVarB = new c(kVarB, 2);
        }
        if (this.serializeNulls) {
            kVarB = new c(kVarB, 1);
        }
        return new MoshiResponseBodyConverter(kVarB);
    }

    public MoshiConverterFactory withNullSerialization() {
        return new MoshiConverterFactory(this.moshi, this.lenient, this.failOnUnknown, true);
    }

    public static MoshiConverterFactory create(z zVar) {
        if (zVar != null) {
            return new MoshiConverterFactory(zVar, false, false, false);
        }
        throw new NullPointerException("moshi == null");
    }
}
