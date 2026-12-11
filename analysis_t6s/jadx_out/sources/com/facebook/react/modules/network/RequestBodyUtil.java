package com.facebook.react.modules.network;

import android.content.Context;
import android.net.Uri;
import android.util.Base64;
import com.facebook.react.common.ReactConstants;
import com.quick.qt.analytics.pro.j;
import com.startburst.sdk.common.okhttp.OkHttpUtils;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.nio.channels.Channels;
import java.nio.channels.ReadableByteChannel;
import java.util.Collection;
import java.util.List;
import java.util.ListIterator;
import java.util.zip.GZIPOutputStream;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.collections.s;
import kotlin.jvm.internal.h;
import kotlin.text.Regex;
import kotlin.text.c;
import kotlin.text.x;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okio.BufferedSink;
import okio.ByteString;
import okio.DeprecatedUpgrade;
import okio.Source;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0011\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J#\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0015\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ!\u0010\u001f\u001a\u00020\u00162\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u001e\u001a\u00020\fH\u0007¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010%\u001a\u00020$2\u0006\u0010!\u001a\u00020\u00162\u0006\u0010#\u001a\u00020\"H\u0007¢\u0006\u0004\b%\u0010&J\u0019\u0010(\u001a\u0004\u0018\u00010\u00162\u0006\u0010'\u001a\u00020\u0004H\u0007¢\u0006\u0004\b(\u0010)R\u0014\u0010*\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010,\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b,\u0010+R\u0014\u0010-\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b-\u0010+¨\u0006."}, d2 = {"Lcom/facebook/react/modules/network/RequestBodyUtil;", "", "<init>", "()V", "", "encodingType", "", "isGzipEncoding", "(Ljava/lang/String;)Z", "Landroid/content/Context;", j.al, "fileContentUriStr", "Ljava/io/InputStream;", "getFileInputStream", "(Landroid/content/Context;Ljava/lang/String;)Ljava/io/InputStream;", "Landroid/net/Uri;", "uri", "getDownloadFileInputStream", "(Landroid/content/Context;Landroid/net/Uri;)Ljava/io/InputStream;", "Lokhttp3/MediaType;", "mediaType", "body", "Lokhttp3/RequestBody;", "createGzip", "(Lokhttp3/MediaType;Ljava/lang/String;)Lokhttp3/RequestBody;", "Lokio/Source;", "source", "Lkotlin/m;", "closeQuietly", "(Lokio/Source;)V", "inputStream", "create", "(Lokhttp3/MediaType;Ljava/io/InputStream;)Lokhttp3/RequestBody;", "requestBody", "Lcom/facebook/react/modules/network/ProgressListener;", "listener", "Lcom/facebook/react/modules/network/ProgressRequestBody;", "createProgressRequest", "(Lokhttp3/RequestBody;Lcom/facebook/react/modules/network/ProgressListener;)Lcom/facebook/react/modules/network/ProgressRequestBody;", "method", "getEmptyBody", "(Ljava/lang/String;)Lokhttp3/RequestBody;", "CONTENT_ENCODING_GZIP", "Ljava/lang/String;", "NAME", "TEMP_FILE_SUFFIX", "ReactAndroid_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RequestBodyUtil {
    private static final String CONTENT_ENCODING_GZIP = "gzip";
    public static final RequestBodyUtil INSTANCE = new RequestBodyUtil();
    private static final String NAME = "RequestBodyUtil";
    private static final String TEMP_FILE_SUFFIX = "temp";

    private RequestBodyUtil() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void closeQuietly(Source source) {
        try {
            source.close();
        } catch (RuntimeException e10) {
            throw e10;
        } catch (Exception unused) {
        }
    }

    public static final RequestBody create(final MediaType mediaType, final InputStream inputStream) {
        h.g(inputStream, "inputStream");
        return new RequestBody() { // from class: com.facebook.react.modules.network.RequestBodyUtil.create.1
            @Override // okhttp3.RequestBody
            public long contentLength() {
                try {
                    return inputStream.available();
                } catch (IOException unused) {
                    return 0L;
                }
            }

            @Override // okhttp3.RequestBody
            /* JADX INFO: renamed from: contentType, reason: from getter */
            public MediaType get$mediaType() {
                return mediaType;
            }

            @Override // okhttp3.RequestBody
            public void writeTo(BufferedSink sink) throws IOException {
                h.g(sink, "sink");
                Source source = null;
                try {
                    source = DeprecatedUpgrade.getOkio().source(inputStream);
                    sink.writeAll(source);
                } finally {
                    if (source != null) {
                        RequestBodyUtil.INSTANCE.closeQuietly(source);
                    }
                }
            }
        };
    }

    public static final RequestBody createGzip(MediaType mediaType, String body) {
        h.g(body, "body");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
            byte[] bytes = body.getBytes(c.f35000a);
            h.f(bytes, "getBytes(...)");
            gZIPOutputStream.write(bytes);
            gZIPOutputStream.close();
            RequestBody.Companion companion = RequestBody.INSTANCE;
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            h.f(byteArray, "toByteArray(...)");
            return RequestBody.Companion.create$default(companion, mediaType, byteArray, 0, 0, 12, (Object) null);
        } catch (IOException unused) {
            return null;
        }
    }

    public static final ProgressRequestBody createProgressRequest(RequestBody requestBody, ProgressListener listener) {
        h.g(requestBody, "requestBody");
        h.g(listener, "listener");
        return new ProgressRequestBody(requestBody, listener);
    }

    private final InputStream getDownloadFileInputStream(Context context, Uri uri) throws IOException {
        File fileCreateTempFile = File.createTempFile(NAME, TEMP_FILE_SUFFIX, context.getApplicationContext().getCacheDir());
        fileCreateTempFile.deleteOnExit();
        URL url = new URL(uri.toString());
        FileOutputStream fileOutputStream = new FileOutputStream(fileCreateTempFile);
        try {
            InputStream inputStreamOpenStream = url.openStream();
            try {
                ReadableByteChannel readableByteChannelNewChannel = Channels.newChannel(inputStreamOpenStream);
                try {
                    fileOutputStream.getChannel().transferFrom(readableByteChannelNewChannel, 0L, Long.MAX_VALUE);
                    FileInputStream fileInputStream = new FileInputStream(fileCreateTempFile);
                    R5.a.k(readableByteChannelNewChannel, null);
                    R5.a.k(inputStreamOpenStream, null);
                    fileOutputStream.close();
                    return fileInputStream;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        R5.a.k(readableByteChannelNewChannel, th);
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                try {
                    throw th3;
                } catch (Throwable th4) {
                    R5.a.k(inputStreamOpenStream, th3);
                    throw th4;
                }
            }
        } catch (Throwable th5) {
            try {
                throw th5;
            } catch (Throwable th6) {
                R5.a.k(fileOutputStream, th5);
                throw th6;
            }
        }
    }

    public static final RequestBody getEmptyBody(String method) {
        h.g(method, "method");
        int iHashCode = method.hashCode();
        if (iHashCode == 79599 ? method.equals(OkHttpUtils.METHOD.PUT) : iHashCode == 2461856 ? method.equals("POST") : iHashCode == 75900968 && method.equals(OkHttpUtils.METHOD.PATCH)) {
            return RequestBody.INSTANCE.create((MediaType) null, ByteString.EMPTY);
        }
        return null;
    }

    public static final InputStream getFileInputStream(Context context, String fileContentUriStr) {
        Collection collectionZ0;
        h.g(context, "context");
        h.g(fileContentUriStr, "fileContentUriStr");
        try {
            Uri uri = Uri.parse(fileContentUriStr);
            String scheme = uri.getScheme();
            if (scheme != null && x.v0(scheme, "http", false)) {
                return INSTANCE.getDownloadFileInputStream(context, uri);
            }
            if (!x.v0(fileContentUriStr, "data:", false)) {
                return context.getContentResolver().openInputStream(uri);
            }
            List<String> listSplit = new Regex(",").split(fileContentUriStr, 0);
            if (listSplit.isEmpty()) {
                collectionZ0 = EmptyList.INSTANCE;
            } else {
                ListIterator<String> listIterator = listSplit.listIterator(listSplit.size());
                while (listIterator.hasPrevious()) {
                    if (listIterator.previous().length() != 0) {
                        collectionZ0 = s.Z0(listSplit, listIterator.nextIndex() + 1);
                    }
                }
                collectionZ0 = EmptyList.INSTANCE;
            }
            return new ByteArrayInputStream(Base64.decode(((String[]) collectionZ0.toArray(new String[0]))[1], 0));
        } catch (Exception e10) {
            p252u2.a.g(ReactConstants.TAG, "Could not retrieve file for contentUri ".concat(fileContentUriStr), e10);
            return null;
        }
    }

    public static final boolean isGzipEncoding(String encodingType) {
        return "gzip".equalsIgnoreCase(encodingType);
    }
}
