package retrofit2.converter.moshi;

import com.squareup.moshi.k;
import com.squareup.moshi.q;
import java.io.IOException;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okio.Buffer;
import retrofit2.Converter;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class MoshiRequestBodyConverter<T> implements Converter<T, RequestBody> {
    private static final MediaType MEDIA_TYPE = MediaType.get("application/json; charset=UTF-8");
    private final k adapter;

    public MoshiRequestBodyConverter(k kVar) {
        this.adapter = kVar;
    }

    @Override // retrofit2.Converter
    public RequestBody convert(T t3) throws IOException {
        Buffer buffer = new Buffer();
        this.adapter.f(new q(buffer), t3);
        return RequestBody.create(MEDIA_TYPE, buffer.readByteString());
    }
}
