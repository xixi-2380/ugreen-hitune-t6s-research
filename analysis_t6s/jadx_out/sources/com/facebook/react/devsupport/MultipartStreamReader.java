package com.facebook.react.devsupport;

import io.netty.handler.codec.http.HttpHeaders;
import java.io.IOException;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.E;
import kotlin.collections.EmptyList;
import kotlin.text.Regex;
import okio.Buffer;
import okio.BufferedSource;
import okio.ByteString;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\r\b\u0000\u0018\u0000 !2\u00020\u0001:\u0002\"!B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J?\u0010\u0019\u001a\u00020\u00122\u0014\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\n2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001dR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001eR\u0016\u0010\u001f\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006#"}, d2 = {"Lcom/facebook/react/devsupport/MultipartStreamReader;", "", "Lokio/BufferedSource;", "source", "", HttpHeaders.Values.BOUNDARY, "<init>", "(Lokio/BufferedSource;Ljava/lang/String;)V", "Lokio/Buffer;", "data", "", "parseHeaders", "(Lokio/Buffer;)Ljava/util/Map;", "chunk", "", "done", "Lcom/facebook/react/devsupport/MultipartStreamReader$ChunkListener;", "listener", "Lkotlin/m;", "emitChunk", "(Lokio/Buffer;ZLcom/facebook/react/devsupport/MultipartStreamReader$ChunkListener;)V", "headers", "", "contentLength", "isFinal", "emitProgress", "(Ljava/util/Map;JZLcom/facebook/react/devsupport/MultipartStreamReader$ChunkListener;)V", "readAllParts", "(Lcom/facebook/react/devsupport/MultipartStreamReader$ChunkListener;)Z", "Lokio/BufferedSource;", "Ljava/lang/String;", "lastProgressEvent", "J", "Companion", "ChunkListener", "ReactAndroid_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MultipartStreamReader {
    private static final String CRLF = "\r\n";
    private final String boundary;
    private long lastProgressEvent;
    private final BufferedSource source;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J3\u0010\n\u001a\u00020\t2\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\n\u0010\u000bJ3\u0010\u000f\u001a\u00020\t2\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\fH&¢\u0006\u0004\b\u000f\u0010\u0010ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0011À\u0006\u0001"}, d2 = {"Lcom/facebook/react/devsupport/MultipartStreamReader$ChunkListener;", "", "", "", "headers", "Lokio/Buffer;", "body", "", "isLastChunk", "Lkotlin/m;", "onChunkComplete", "(Ljava/util/Map;Lokio/Buffer;Z)V", "", "loaded", "total", "onChunkProgress", "(Ljava/util/Map;JJ)V", "ReactAndroid_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface ChunkListener {
        void onChunkComplete(Map<String, String> headers, Buffer body, boolean isLastChunk) throws IOException;

        void onChunkProgress(Map<String, String> headers, long loaded, long total) throws IOException;
    }

    public MultipartStreamReader(BufferedSource source, String boundary) {
        kotlin.jvm.internal.h.g(source, "source");
        kotlin.jvm.internal.h.g(boundary, "boundary");
        this.source = source;
        this.boundary = boundary;
    }

    private final void emitChunk(Buffer chunk, boolean done, ChunkListener listener) throws IOException {
        ByteString byteStringM907deprecated_encodeUtf8 = ByteString.INSTANCE.m907deprecated_encodeUtf8("\r\n\r\n");
        long jIndexOf = chunk.indexOf(byteStringM907deprecated_encodeUtf8);
        if (jIndexOf == -1) {
            listener.onChunkComplete(E.J(), chunk, done);
            return;
        }
        Buffer buffer = new Buffer();
        Buffer buffer2 = new Buffer();
        chunk.read(buffer, jIndexOf);
        chunk.skip(byteStringM907deprecated_encodeUtf8.m903deprecated_size());
        chunk.readAll(buffer2);
        listener.onChunkComplete(parseHeaders(buffer), buffer2, done);
    }

    private final void emitProgress(Map<String, String> headers, long contentLength, boolean isFinal, ChunkListener listener) throws IOException {
        if (listener == null || headers == null) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.lastProgressEvent > 16 || isFinal) {
            this.lastProgressEvent = jCurrentTimeMillis;
            listener.onChunkProgress(headers, contentLength, Long.parseLong(headers.getOrDefault("Content-Length", "0")));
        }
    }

    private final Map<String, String> parseHeaders(Buffer data) {
        Collection collectionZ0;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        List<String> listSplit = new Regex(CRLF).split(data.readUtf8(), 0);
        if (listSplit.isEmpty()) {
            collectionZ0 = EmptyList.INSTANCE;
            break;
        }
        ListIterator<String> listIterator = listSplit.listIterator(listSplit.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                collectionZ0 = EmptyList.INSTANCE;
                break;
            }
            if (listIterator.previous().length() != 0) {
                collectionZ0 = kotlin.collections.s.Z0(listSplit, listIterator.nextIndex() + 1);
                break;
            }
        }
        for (String str : (String[]) collectionZ0.toArray(new String[0])) {
            int iL0 = kotlin.text.q.L0(str, ":", 0, false, 6);
            if (iL0 != -1) {
                String strSubstring = str.substring(0, iL0);
                kotlin.jvm.internal.h.f(strSubstring, "substring(...)");
                int length = strSubstring.length() - 1;
                int i3 = 0;
                boolean z10 = false;
                while (i3 <= length) {
                    boolean z11 = kotlin.jvm.internal.h.i(strSubstring.charAt(!z10 ? i3 : length), 32) <= 0;
                    if (z10) {
                        if (!z11) {
                            break;
                        }
                        length--;
                    } else if (z11) {
                        i3++;
                    } else {
                        z10 = true;
                    }
                }
                String string = strSubstring.subSequence(i3, length + 1).toString();
                String strSubstring2 = str.substring(iL0 + 1);
                kotlin.jvm.internal.h.f(strSubstring2, "substring(...)");
                int length2 = strSubstring2.length() - 1;
                int i10 = 0;
                boolean z12 = false;
                while (i10 <= length2) {
                    boolean z13 = kotlin.jvm.internal.h.i(strSubstring2.charAt(!z12 ? i10 : length2), 32) <= 0;
                    if (z12) {
                        if (!z13) {
                            break;
                        }
                        length2--;
                    } else if (z13) {
                        i10++;
                    } else {
                        z12 = true;
                    }
                }
                linkedHashMap.put(string, strSubstring2.subSequence(i10, length2 + 1).toString());
            }
        }
        return linkedHashMap;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:30:0x00c5 A[SYNTHETIC] */
    public final boolean readAllParts(ChunkListener listener) throws IOException {
        boolean z10;
        Map<String, String> map;
        ChunkListener listener2 = listener;
        kotlin.jvm.internal.h.g(listener2, "listener");
        ByteString.Companion companion = ByteString.INSTANCE;
        ByteString byteStringM907deprecated_encodeUtf8 = companion.m907deprecated_encodeUtf8("\r\n--" + this.boundary + CRLF);
        ByteString byteStringM907deprecated_encodeUtf9 = companion.m907deprecated_encodeUtf8("\r\n--" + this.boundary + "--\r\n");
        ByteString byteStringM907deprecated_encodeUtf10 = companion.m907deprecated_encodeUtf8("\r\n\r\n");
        Buffer buffer = new Buffer();
        Map<String, String> headers = null;
        long j = 0;
        long jM903deprecated_size = 0;
        long jM903deprecated_size2 = 0;
        while (true) {
            long jMax = (long) Math.max(j - ((long) byteStringM907deprecated_encodeUtf9.m903deprecated_size()), jM903deprecated_size);
            long jIndexOf = buffer.indexOf(byteStringM907deprecated_encodeUtf8, jMax);
            if (jIndexOf == -1) {
                jIndexOf = buffer.indexOf(byteStringM907deprecated_encodeUtf9, jMax);
                z10 = true;
            } else {
                z10 = false;
            }
            if (jIndexOf == -1) {
                long size = buffer.getSize();
                if (headers == null) {
                    long jIndexOf2 = buffer.indexOf(byteStringM907deprecated_encodeUtf10, jMax);
                    if (jIndexOf2 >= 0) {
                        this.source.read(buffer, jIndexOf2);
                        Buffer buffer2 = new Buffer();
                        buffer.copyTo(buffer2, jMax, jIndexOf2 - jMax);
                        jM903deprecated_size2 = ((long) byteStringM907deprecated_encodeUtf10.m903deprecated_size()) + buffer2.getSize();
                        headers = parseHeaders(buffer2);
                        jM903deprecated_size = jM903deprecated_size;
                    } else {
                        map = headers;
                    }
                    if (this.source.read(buffer, 4096) <= 0) {
                        return false;
                    }
                    listener2 = listener;
                    jM903deprecated_size = jM903deprecated_size;
                    j = size;
                } else {
                    map = headers;
                    emitProgress(map, buffer.getSize() - jM903deprecated_size2, false, listener2);
                }
                headers = map;
                if (this.source.read(buffer, 4096) <= 0) {
                    return false;
                }
                listener2 = listener;
                jM903deprecated_size = jM903deprecated_size;
                j = size;
            } else {
                long j2 = jM903deprecated_size;
                Map<String, String> map2 = headers;
                long j3 = jIndexOf - j2;
                if (j2 > 0) {
                    Buffer buffer3 = new Buffer();
                    buffer.skip(j2);
                    buffer.read(buffer3, j3);
                    listener2 = listener;
                    emitProgress(map2, buffer3.getSize() - jM903deprecated_size2, true, listener2);
                    emitChunk(buffer3, z10, listener2);
                    headers = null;
                    jM903deprecated_size2 = 0;
                } else {
                    listener2 = listener;
                    buffer.skip(jIndexOf);
                    headers = map2;
                }
                if (z10) {
                    return true;
                }
                jM903deprecated_size = byteStringM907deprecated_encodeUtf8.m903deprecated_size();
                j = jM903deprecated_size;
            }
        }
    }
}
