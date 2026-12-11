package okhttp3.internal;

import androidx.compose.foundation.text.o;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.d;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.h;
import okhttp3.MediaType;
import okhttp3.ResponseBody;
import okio.Buffer;
import okio.BufferedSource;
import okio.ByteString;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0004\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0005\u001a\u00020\u0004*\u00020\u0000H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001aI\u0010\u000e\u001a\u00028\u0000\"\b\b\u0000\u0010\b*\u00020\u0007*\u00020\u00002\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00028\u00000\t2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\f0\tH\u0080\bø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0013\u0010\u0011\u001a\u00020\u0010*\u00020\u0000H\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u001d\u0010\u0015\u001a\u00020\u0000*\u00020\u00012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u001d\u0010\u0015\u001a\u00020\u0000*\u00020\u00042\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0000¢\u0006\u0004\b\u0015\u0010\u0017\u001a%\u0010\u001a\u001a\u00020\u0000*\u00020\n2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0019\u001a\u00020\u0018H\u0000¢\u0006\u0004\b\u001a\u0010\u001b\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u001c"}, d2 = {"Lokhttp3/ResponseBody;", "", "commonBytes", "(Lokhttp3/ResponseBody;)[B", "Lokio/ByteString;", "commonByteString", "(Lokhttp3/ResponseBody;)Lokio/ByteString;", "", "T", "Lkotlin/Function1;", "Lokio/BufferedSource;", "consumer", "", "sizeMapper", "commonConsumeSource", "(Lokhttp3/ResponseBody;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "Lkotlin/m;", "commonClose", "(Lokhttp3/ResponseBody;)V", "Lokhttp3/MediaType;", "contentType", "commonToResponseBody", "([BLokhttp3/MediaType;)Lokhttp3/ResponseBody;", "(Lokio/ByteString;Lokhttp3/MediaType;)Lokhttp3/ResponseBody;", "", "contentLength", "commonAsResponseBody", "(Lokio/BufferedSource;Lokhttp3/MediaType;J)Lokhttp3/ResponseBody;", "okhttp"}, k = 2, mv = {1, 9, 0}, xi = 48)
public final class _ResponseBodyCommonKt {
    public static final ResponseBody commonAsResponseBody(final BufferedSource bufferedSource, final MediaType mediaType, final long j) {
        h.g(bufferedSource, "<this>");
        return new ResponseBody() { // from class: okhttp3.internal._ResponseBodyCommonKt.commonAsResponseBody.1
            @Override // okhttp3.ResponseBody
            /* JADX INFO: renamed from: contentLength, reason: from getter */
            public long getContentLength() {
                return j;
            }

            @Override // okhttp3.ResponseBody
            /* JADX INFO: renamed from: contentType, reason: from getter */
            public MediaType getMediaType() {
                return mediaType;
            }

            @Override // okhttp3.ResponseBody
            /* JADX INFO: renamed from: source, reason: from getter */
            public BufferedSource getSource() {
                return bufferedSource;
            }
        };
    }

    public static final ByteString commonByteString(ResponseBody responseBody) throws Throwable {
        ByteString byteString;
        h.g(responseBody, "<this>");
        long j = responseBody.getContentLength();
        if (j > 2147483647L) {
            throw new IOException(o.i(j, "Cannot buffer entire body for content length: "));
        }
        BufferedSource bufferedSource = responseBody.getSource();
        Throwable th = null;
        try {
            byteString = bufferedSource.readByteString();
            if (bufferedSource != null) {
                try {
                    bufferedSource.close();
                } catch (Throwable th2) {
                    th = th2;
                }
            }
        } catch (Throwable th3) {
            if (bufferedSource != null) {
                try {
                    bufferedSource.close();
                } catch (Throwable th4) {
                    d.a(th3, th4);
                }
            }
            byteString = null;
            th = th3;
        }
        if (th != null) {
            throw th;
        }
        h.d(byteString);
        int size = byteString.size();
        if (j == -1 || j == size) {
            return byteString;
        }
        throw new IOException("Content-Length (" + j + ") and stream length (" + size + ") disagree");
    }

    public static final byte[] commonBytes(ResponseBody responseBody) throws Throwable {
        byte[] byteArray;
        h.g(responseBody, "<this>");
        long j = responseBody.getContentLength();
        if (j > 2147483647L) {
            throw new IOException(o.i(j, "Cannot buffer entire body for content length: "));
        }
        BufferedSource bufferedSource = responseBody.getSource();
        Throwable th = null;
        try {
            byteArray = bufferedSource.readByteArray();
            if (bufferedSource != null) {
                try {
                    bufferedSource.close();
                } catch (Throwable th2) {
                    th = th2;
                }
            }
        } catch (Throwable th3) {
            if (bufferedSource != null) {
                try {
                    bufferedSource.close();
                } catch (Throwable th4) {
                    d.a(th3, th4);
                }
            }
            byteArray = null;
            th = th3;
        }
        if (th != null) {
            throw th;
        }
        h.d(byteArray);
        int length = byteArray.length;
        if (j == -1 || j == length) {
            return byteArray;
        }
        throw new IOException("Content-Length (" + j + ") and stream length (" + length + ") disagree");
    }

    public static final void commonClose(ResponseBody responseBody) {
        h.g(responseBody, "<this>");
        _UtilCommonKt.closeQuietly(responseBody.getSource());
    }

    public static final <T> T commonConsumeSource(ResponseBody responseBody, Function1 consumer, Function1 sizeMapper) throws Throwable {
        T t3;
        h.g(responseBody, "<this>");
        h.g(consumer, "consumer");
        h.g(sizeMapper, "sizeMapper");
        long j = responseBody.getContentLength();
        if (j > 2147483647L) {
            throw new IOException(o.i(j, "Cannot buffer entire body for content length: "));
        }
        BufferedSource bufferedSource = responseBody.getSource();
        Throwable th = null;
        try {
            t3 = (T) consumer.invoke(bufferedSource);
            if (bufferedSource != null) {
                try {
                    bufferedSource.close();
                } catch (Throwable th2) {
                    th = th2;
                }
            }
        } catch (Throwable th3) {
            if (bufferedSource != null) {
                try {
                    bufferedSource.close();
                } catch (Throwable th4) {
                    d.a(th3, th4);
                }
            }
            th = th3;
            t3 = null;
        }
        if (th != null) {
            throw th;
        }
        h.d(t3);
        int iIntValue = ((Number) sizeMapper.invoke(t3)).intValue();
        if (j == -1 || j == iIntValue) {
            return t3;
        }
        throw new IOException("Content-Length (" + j + ") and stream length (" + iIntValue + ") disagree");
    }

    public static final ResponseBody commonToResponseBody(byte[] bArr, MediaType mediaType) {
        h.g(bArr, "<this>");
        return ResponseBody.INSTANCE.create(new Buffer().write(bArr), mediaType, bArr.length);
    }

    public static final ResponseBody commonToResponseBody(ByteString byteString, MediaType mediaType) {
        h.g(byteString, "<this>");
        return ResponseBody.INSTANCE.create(new Buffer().write(byteString), mediaType, byteString.size());
    }
}
