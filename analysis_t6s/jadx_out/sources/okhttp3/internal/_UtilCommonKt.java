package okhttp3.internal;

import androidx.compose.foundation.text.o;
import androidx.core.view.C0896t;
import com.alibaba.sdk.android.oss.common.RequestParameters;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.quick.qt.analytics.pro.az;
import io.netty.handler.codec.http.HttpHeaders;
import java.io.Closeable;
import java.io.EOFException;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.collections.builders.ListBuilder;
import kotlin.collections.s;
import kotlin.d;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.h;
import kotlin.jvm.internal.n;
import kotlin.m;
import kotlin.text.Regex;
import kotlin.text.q;
import okhttp3.Headers;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import okio.Buffer;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.ByteString;
import okio.FileSystem;
import okio.Options;
import okio.Path;
import okio.Sink;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000è\u0001\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\f\n\u0002\b\t\n\u0002\u0010\u0005\n\u0002\b\u0003\n\u0002\u0010\n\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\"\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a%\u0010\u0006\u001a\u0004\u0018\u00010\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001aI\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\t0\b*\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u001a\u0010\r\u001a\u0016\u0012\u0006\b\u0000\u0012\u00020\t0\u000bj\n\u0012\u0006\b\u0000\u0012\u00020\t`\fH\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001aE\u0010\u0011\u001a\u00020\u0010*\b\u0012\u0004\u0012\u00020\t0\b2\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\u001a\u0010\r\u001a\u0016\u0012\u0006\b\u0000\u0012\u00020\t0\u000bj\n\u0012\u0006\b\u0000\u0012\u00020\t`\fH\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a9\u0010\u0014\u001a\u00020\u0003*\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0013\u001a\u00020\t2\u0016\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\t0\u000bj\b\u0012\u0004\u0012\u00020\t`\fH\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001a'\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\t0\b*\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0013\u001a\u00020\tH\u0000¢\u0006\u0004\b\u0016\u0010\u0017\u001a'\u0010\u001a\u001a\u00020\u0003*\u00020\t2\b\b\u0002\u0010\u0018\u001a\u00020\u00032\b\b\u0002\u0010\u0019\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u001a\u0010\u001b\u001a'\u0010\u001c\u001a\u00020\u0003*\u00020\t2\b\b\u0002\u0010\u0018\u001a\u00020\u00032\b\b\u0002\u0010\u0019\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u001c\u0010\u001b\u001a%\u0010\u001d\u001a\u00020\t*\u00020\t2\b\b\u0002\u0010\u0018\u001a\u00020\u00032\b\b\u0002\u0010\u0019\u001a\u00020\u0003¢\u0006\u0004\b\u001d\u0010\u001e\u001a-\u0010 \u001a\u00020\u0003*\u00020\t2\u0006\u0010\u001f\u001a\u00020\t2\b\b\u0002\u0010\u0018\u001a\u00020\u00032\b\b\u0002\u0010\u0019\u001a\u00020\u0003¢\u0006\u0004\b \u0010!\u001a-\u0010 \u001a\u00020\u0003*\u00020\t2\u0006\u0010#\u001a\u00020\"2\b\b\u0002\u0010\u0018\u001a\u00020\u00032\b\b\u0002\u0010\u0019\u001a\u00020\u0003¢\u0006\u0004\b \u0010$\u001a\u0013\u0010%\u001a\u00020\u0003*\u00020\tH\u0000¢\u0006\u0004\b%\u0010&\u001a\u0017\u0010(\u001a\u00020\u00102\u0006\u0010'\u001a\u00020\tH\u0000¢\u0006\u0004\b(\u0010)\u001a\u0013\u0010*\u001a\u00020\u0003*\u00020\"H\u0000¢\u0006\u0004\b*\u0010+\u001a\u001c\u0010.\u001a\u00020\u0003*\u00020,2\u0006\u0010-\u001a\u00020\u0003H\u0080\u0004¢\u0006\u0004\b.\u0010/\u001a\u001c\u0010.\u001a\u00020\u0003*\u0002002\u0006\u0010-\u001a\u00020\u0003H\u0080\u0004¢\u0006\u0004\b.\u00101\u001a\u001c\u0010.\u001a\u000202*\u00020\u00032\u0006\u0010-\u001a\u000202H\u0080\u0004¢\u0006\u0004\b.\u00103\u001a\u001b\u00107\u001a\u000206*\u0002042\u0006\u00105\u001a\u00020\u0003H\u0000¢\u0006\u0004\b7\u00108\u001a\u0013\u0010:\u001a\u00020\u0003*\u000209H\u0000¢\u0006\u0004\b:\u0010;\u001a!\u0010>\u001a\u0002062\f\u0010=\u001a\b\u0012\u0004\u0012\u0002060<H\u0080\bø\u0001\u0000¢\u0006\u0004\b>\u0010?\u001a\u001b\u0010B\u001a\u00020\u0003*\u00020@2\u0006\u0010A\u001a\u00020,H\u0000¢\u0006\u0004\bB\u0010C\u001a\u001d\u0010D\u001a\u00020\u0003*\u00020\t2\b\b\u0002\u0010\u0018\u001a\u00020\u0003H\u0000¢\u0006\u0004\bD\u0010E\u001a\u0019\u0010G\u001a\u000202*\u00020\t2\u0006\u0010F\u001a\u000202¢\u0006\u0004\bG\u0010H\u001a\u001d\u0010I\u001a\u00020\u0003*\u0004\u0018\u00010\t2\u0006\u0010F\u001a\u00020\u0003H\u0000¢\u0006\u0004\bI\u0010E\u001a\u0015\u0010L\u001a\u000206*\u00060Jj\u0002`K¢\u0006\u0004\bL\u0010M\u001a\u001b\u0010Q\u001a\u00020\u0010*\u00020N2\u0006\u0010P\u001a\u00020OH\u0000¢\u0006\u0004\bQ\u0010R\u001a\u001b\u0010T\u001a\u000206*\u00020N2\u0006\u0010S\u001a\u00020OH\u0000¢\u0006\u0004\bT\u0010U\u001a\u001b\u0010W\u001a\u000206*\u00020N2\u0006\u0010V\u001a\u00020OH\u0000¢\u0006\u0004\bW\u0010U\u001a'\u0010[\u001a\u000206\"\u0004\b\u0000\u0010X*\b\u0012\u0004\u0012\u00028\u00000Y2\u0006\u0010Z\u001a\u00028\u0000H\u0000¢\u0006\u0004\b[\u0010\\\u001a)\u0010b\u001a\u00020a*\u00060]j\u0002`^2\u0010\u0010`\u001a\f\u0012\b\u0012\u00060]j\u0002`^0_H\u0000¢\u0006\u0004\bb\u0010c\u001a=\u0010h\u001a\b\u0012\u0004\u0012\u00028\u00000_\"\u0004\b\u0000\u0010d*\b\u0012\u0004\u0012\u00028\u00000e2\u0012\u0010g\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00100fH\u0080\bø\u0001\u0000¢\u0006\u0004\bh\u0010i\u001a'\u0010m\u001a\u0002062\u0006\u0010j\u001a\u0002022\u0006\u0010k\u001a\u0002022\u0006\u0010l\u001a\u000202H\u0000¢\u0006\u0004\bm\u0010n\u001a7\u0010p\u001a\b\u0012\u0004\u0012\u00028\u00000_\"\u0004\b\u0000\u0010d2\f\u0010o\u001a\b\u0012\u0004\u0012\u00028\u00000e2\f\u0010A\u001a\b\u0012\u0004\u0012\u00028\u00000eH\u0000¢\u0006\u0004\bp\u0010q\u001a#\u0010r\u001a\b\u0012\u0004\u0012\u00028\u00000_\"\u0004\b\u0000\u0010d*\b\u0012\u0004\u0012\u00028\u00000_¢\u0006\u0004\br\u0010s\u001a#\u0010r\u001a\b\u0012\u0004\u0012\u00028\u00000t\"\u0004\b\u0000\u0010d*\b\u0012\u0004\u0012\u00028\u00000t¢\u0006\u0004\br\u0010u\"\u0014\u0010w\u001a\u00020v8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bw\u0010x\"\u001a\u0010z\u001a\u00020y8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bz\u0010{\u001a\u0004\b|\u0010}\"\u0014\u0010~\u001a\u00020\t8\u0000X\u0080T¢\u0006\u0006\n\u0004\b~\u0010\u007f\"\u001d\u0010\u0081\u0001\u001a\u00030\u0080\u00018\u0006¢\u0006\u0010\n\u0006\b\u0081\u0001\u0010\u0082\u0001\u001a\u0006\b\u0083\u0001\u0010\u0084\u0001\"\u001d\u0010\u0086\u0001\u001a\u00030\u0085\u00018\u0006¢\u0006\u0010\n\u0006\b\u0086\u0001\u0010\u0087\u0001\u001a\u0006\b\u0088\u0001\u0010\u0089\u0001\"\u001d\u0010\u008b\u0001\u001a\u00030\u008a\u00018\u0006¢\u0006\u0010\n\u0006\b\u008b\u0001\u0010\u008c\u0001\u001a\u0006\b\u008d\u0001\u0010\u008e\u0001\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u008f\u0001"}, d2 = {"Lkotlin/text/Regex;", "", "input", "", MapBundleKey.MapObjKey.OBJ_SL_INDEX, "Lkotlin/text/m;", "matchAtPolyfill", "(Lkotlin/text/Regex;Ljava/lang/CharSequence;I)Lkotlin/text/m;", "", "", "other", "Ljava/util/Comparator;", "Lkotlin/Comparator;", "comparator", "intersect", "([Ljava/lang/String;[Ljava/lang/String;Ljava/util/Comparator;)[Ljava/lang/String;", "", "hasIntersection", "([Ljava/lang/String;[Ljava/lang/String;Ljava/util/Comparator;)Z", TmpConstant.PROPERTY_VALUE, "indexOf", "([Ljava/lang/String;Ljava/lang/String;Ljava/util/Comparator;)I", "concat", "([Ljava/lang/String;Ljava/lang/String;)[Ljava/lang/String;", "startIndex", "endIndex", "indexOfFirstNonAsciiWhitespace", "(Ljava/lang/String;II)I", "indexOfLastNonAsciiWhitespace", "trimSubstring", "(Ljava/lang/String;II)Ljava/lang/String;", "delimiters", "delimiterOffset", "(Ljava/lang/String;Ljava/lang/String;II)I", "", RequestParameters.DELIMITER, "(Ljava/lang/String;CII)I", "indexOfControlOrNonAscii", "(Ljava/lang/String;)I", "name", "isSensitiveHeader", "(Ljava/lang/String;)Z", "parseHexDigit", "(C)I", "", "mask", "and", "(BI)I", "", "(SI)I", "", "(IJ)J", "Lokio/BufferedSink;", "medium", "Lkotlin/m;", "writeMedium", "(Lokio/BufferedSink;I)V", "Lokio/BufferedSource;", "readMedium", "(Lokio/BufferedSource;)I", "Lkotlin/Function0;", "block", "ignoreIoExceptions", "(Ldc/a;)V", "Lokio/Buffer;", "b", "skipAll", "(Lokio/Buffer;B)I", "indexOfNonWhitespace", "(Ljava/lang/String;I)I", "defaultValue", "toLongOrDefault", "(Ljava/lang/String;J)J", "toNonNegativeInt", "Ljava/io/Closeable;", "Lokio/Closeable;", "closeQuietly", "(Ljava/io/Closeable;)V", "Lokio/FileSystem;", "Lokio/Path;", "file", "isCivilized", "(Lokio/FileSystem;Lokio/Path;)Z", "path", "deleteIfExists", "(Lokio/FileSystem;Lokio/Path;)V", "directory", "deleteContents", "E", "", "element", "addIfAbsent", "(Ljava/util/List;Ljava/lang/Object;)V", "Ljava/lang/Exception;", "Lkotlin/Exception;", "", "suppressed", "", "withSuppressed", "(Ljava/lang/Exception;Ljava/util/List;)Ljava/lang/Throwable;", "T", "", "Lkotlin/Function1;", "predicate", "filterList", "(Ljava/lang/Iterable;Lkotlin/jvm/functions/Function1;)Ljava/util/List;", "arrayLength", "offset", "count", "checkOffsetAndCount", "(JJJ)V", az.av, "interleave", "(Ljava/lang/Iterable;Ljava/lang/Iterable;)Ljava/util/List;", "readOnly", "(Ljava/util/List;)Ljava/util/List;", "", "(Ljava/util/Set;)Ljava/util/Set;", "", "EMPTY_BYTE_ARRAY", "[B", "Lokio/Options;", "UNICODE_BOMS", "Lokio/Options;", "getUNICODE_BOMS", "()Lokio/Options;", "userAgent", "Ljava/lang/String;", "Lokhttp3/Headers;", "commonEmptyHeaders", "Lokhttp3/Headers;", "getCommonEmptyHeaders", "()Lokhttp3/Headers;", "Lokhttp3/RequestBody;", "commonEmptyRequestBody", "Lokhttp3/RequestBody;", "getCommonEmptyRequestBody", "()Lokhttp3/RequestBody;", "Lokhttp3/ResponseBody;", "commonEmptyResponse", "Lokhttp3/ResponseBody;", "getCommonEmptyResponse", "()Lokhttp3/ResponseBody;", "okhttp"}, k = 2, mv = {1, 9, 0}, xi = 48)
public final class _UtilCommonKt {
    public static final byte[] EMPTY_BYTE_ARRAY;
    private static final Options UNICODE_BOMS;
    private static final Headers commonEmptyHeaders;
    private static final RequestBody commonEmptyRequestBody;
    private static final ResponseBody commonEmptyResponse;
    public static final String userAgent = "okhttp/5.0.0-alpha.12";

    static {
        byte[] bArr = new byte[0];
        EMPTY_BYTE_ARRAY = bArr;
        Options.Companion companion = Options.INSTANCE;
        ByteString.Companion companion2 = ByteString.INSTANCE;
        UNICODE_BOMS = companion.of(companion2.decodeHex("efbbbf"), companion2.decodeHex("feff"), companion2.decodeHex("fffe"), companion2.decodeHex("0000ffff"), companion2.decodeHex("ffff0000"));
        commonEmptyHeaders = Headers.INSTANCE.of(new String[0]);
        commonEmptyRequestBody = RequestBody.Companion.create$default(RequestBody.INSTANCE, bArr, (MediaType) null, 0, 0, 7, (Object) null);
        commonEmptyResponse = ResponseBody.Companion.create$default(ResponseBody.INSTANCE, bArr, (MediaType) null, 1, (Object) null);
    }

    public static final <E> void addIfAbsent(List<E> list, E e10) {
        h.g(list, "<this>");
        if (list.contains(e10)) {
            return;
        }
        list.add(e10);
    }

    public static final int and(byte b10, int i3) {
        return b10 & i3;
    }

    public static final void checkOffsetAndCount(long j, long j2, long j3) {
        if ((j2 | j3) < 0 || j2 > j || j - j2 < j3) {
            StringBuilder sbV = o.v(j, "length=", ", offset=");
            sbV.append(j2);
            sbV.append(", count=");
            sbV.append(j2);
            throw new ArrayIndexOutOfBoundsException(sbV.toString());
        }
    }

    public static final void closeQuietly(Closeable closeable) {
        h.g(closeable, "<this>");
        try {
            closeable.close();
        } catch (RuntimeException e10) {
            throw e10;
        } catch (Exception unused) {
        }
    }

    public static final String[] concat(String[] strArr, String value) {
        h.g(strArr, "<this>");
        h.g(value, "value");
        Object[] objArrCopyOf = Arrays.copyOf(strArr, strArr.length + 1);
        h.f(objArrCopyOf, "copyOf(...)");
        String[] strArr2 = (String[]) objArrCopyOf;
        strArr2[strArr2.length - 1] = value;
        return strArr2;
    }

    public static final void deleteContents(FileSystem fileSystem, Path directory) throws IOException {
        h.g(fileSystem, "<this>");
        h.g(directory, "directory");
        try {
            IOException iOException = null;
            for (Path path : fileSystem.list(directory)) {
                try {
                    if (fileSystem.metadata(path).getIsDirectory()) {
                        deleteContents(fileSystem, path);
                    }
                    fileSystem.delete(path);
                } catch (IOException e10) {
                    if (iOException == null) {
                        iOException = e10;
                    }
                }
            }
            if (iOException != null) {
                throw iOException;
            }
        } catch (FileNotFoundException unused) {
        }
    }

    public static final void deleteIfExists(FileSystem fileSystem, Path path) throws IOException {
        h.g(fileSystem, "<this>");
        h.g(path, "path");
        try {
            fileSystem.delete(path);
        } catch (FileNotFoundException unused) {
        }
    }

    public static final int delimiterOffset(String str, String delimiters, int i3, int i10) {
        h.g(str, "<this>");
        h.g(delimiters, "delimiters");
        while (i3 < i10) {
            if (q.A0(delimiters, str.charAt(i3))) {
                return i3;
            }
            i3++;
        }
        return i10;
    }

    public static /* synthetic */ int delimiterOffset$default(String str, String str2, int i3, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i3 = 0;
        }
        if ((i11 & 4) != 0) {
            i10 = str.length();
        }
        return delimiterOffset(str, str2, i3, i10);
    }

    public static final <T> List<T> filterList(Iterable<? extends T> iterable, Function1 predicate) {
        h.g(iterable, "<this>");
        h.g(predicate, "predicate");
        ArrayList arrayList = EmptyList.INSTANCE;
        for (T t3 : iterable) {
            if (((Boolean) predicate.invoke(t3)).booleanValue()) {
                if (arrayList.isEmpty()) {
                    arrayList = new ArrayList();
                }
                n.b(arrayList).add(t3);
            }
        }
        return arrayList;
    }

    public static final Headers getCommonEmptyHeaders() {
        return commonEmptyHeaders;
    }

    public static final RequestBody getCommonEmptyRequestBody() {
        return commonEmptyRequestBody;
    }

    public static final ResponseBody getCommonEmptyResponse() {
        return commonEmptyResponse;
    }

    public static final Options getUNICODE_BOMS() {
        return UNICODE_BOMS;
    }

    public static final boolean hasIntersection(String[] strArr, String[] strArr2, Comparator<? super String> comparator) {
        h.g(strArr, "<this>");
        h.g(comparator, "comparator");
        if (strArr.length != 0 && strArr2 != null && strArr2.length != 0) {
            for (String str : strArr) {
                C0896t c0896tK = h.k(strArr2);
                while (c0896tK.hasNext()) {
                    if (comparator.compare(str, (String) c0896tK.next()) == 0) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static final void ignoreIoExceptions(p051dc.a block) {
        h.g(block, "block");
        try {
            block.invoke();
        } catch (IOException unused) {
        }
    }

    public static final int indexOf(String[] strArr, String value, Comparator<String> comparator) {
        h.g(strArr, "<this>");
        h.g(value, "value");
        h.g(comparator, "comparator");
        int length = strArr.length;
        for (int i3 = 0; i3 < length; i3++) {
            if (comparator.compare(strArr[i3], value) == 0) {
                return i3;
            }
        }
        return -1;
    }

    public static final int indexOfControlOrNonAscii(String str) {
        h.g(str, "<this>");
        int length = str.length();
        for (int i3 = 0; i3 < length; i3++) {
            char cCharAt = str.charAt(i3);
            if (h.i(cCharAt, 31) <= 0 || h.i(cCharAt, 127) >= 0) {
                return i3;
            }
        }
        return -1;
    }

    public static final int indexOfFirstNonAsciiWhitespace(String str, int i3, int i10) {
        h.g(str, "<this>");
        while (i3 < i10) {
            char cCharAt = str.charAt(i3);
            if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\f' && cCharAt != '\r' && cCharAt != ' ') {
                return i3;
            }
            i3++;
        }
        return i10;
    }

    public static /* synthetic */ int indexOfFirstNonAsciiWhitespace$default(String str, int i3, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i3 = 0;
        }
        if ((i11 & 2) != 0) {
            i10 = str.length();
        }
        return indexOfFirstNonAsciiWhitespace(str, i3, i10);
    }

    public static final int indexOfLastNonAsciiWhitespace(String str, int i3, int i10) {
        h.g(str, "<this>");
        int i11 = i10 - 1;
        if (i3 <= i11) {
            while (true) {
                char cCharAt = str.charAt(i11);
                if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\f' && cCharAt != '\r' && cCharAt != ' ') {
                    return i11 + 1;
                }
                if (i11 != i3) {
                    i11--;
                }
            }
        }
        return i3;
    }

    public static /* synthetic */ int indexOfLastNonAsciiWhitespace$default(String str, int i3, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i3 = 0;
        }
        if ((i11 & 2) != 0) {
            i10 = str.length();
        }
        return indexOfLastNonAsciiWhitespace(str, i3, i10);
    }

    public static final int indexOfNonWhitespace(String str, int i3) {
        h.g(str, "<this>");
        int length = str.length();
        while (i3 < length) {
            char cCharAt = str.charAt(i3);
            if (cCharAt != ' ' && cCharAt != '\t') {
                return i3;
            }
            i3++;
        }
        return str.length();
    }

    public static /* synthetic */ int indexOfNonWhitespace$default(String str, int i3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            i3 = 0;
        }
        return indexOfNonWhitespace(str, i3);
    }

    public static final <T> List<T> interleave(Iterable<? extends T> a2, Iterable<? extends T> b10) {
        h.g(a2, "a");
        h.g(b10, "b");
        Iterator<? extends T> it = a2.iterator();
        Iterator<? extends T> it2 = b10.iterator();
        ListBuilder listBuilderP = kotlin.reflect.full.a.p();
        while (true) {
            if (!it.hasNext() && !it2.hasNext()) {
                return listBuilderP.build();
            }
            if (it.hasNext()) {
                listBuilderP.add(it.next());
            }
            if (it2.hasNext()) {
                listBuilderP.add(it2.next());
            }
        }
    }

    public static final String[] intersect(String[] strArr, String[] other, Comparator<? super String> comparator) {
        h.g(strArr, "<this>");
        h.g(other, "other");
        h.g(comparator, "comparator");
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            for (String str2 : other) {
                if (comparator.compare(str, str2) == 0) {
                    arrayList.add(str);
                    break;
                }
            }
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0034  */
    /* JADX WARN: Code duplicated, block: B:25:0x003c  */
    public static final boolean isCivilized(FileSystem fileSystem, Path file) throws Throwable {
        m mVar;
        h.g(fileSystem, "<this>");
        h.g(file, "file");
        Sink sink = fileSystem.sink(file);
        Throwable th = null;
        try {
            try {
                fileSystem.delete(file);
                if (sink != null) {
                    try {
                        sink.close();
                    } catch (Throwable unused) {
                    }
                }
                return true;
            } catch (Throwable th2) {
                if (sink != null) {
                    try {
                        sink.close();
                    } catch (Throwable th3) {
                        d.a(th2, th3);
                    }
                }
                mVar = null;
                th = th2;
                if (th == null) {
                    throw th;
                }
                h.d(mVar);
                fileSystem.delete(file);
                return false;
            }
        } catch (IOException unused2) {
            mVar = m.f33901a;
            if (sink != null) {
                try {
                    sink.close();
                } catch (Throwable th4) {
                    th = th4;
                }
            }
            if (th == null) {
                throw th;
            }
            h.d(mVar);
            fileSystem.delete(file);
            return false;
        }
    }

    public static final boolean isSensitiveHeader(String name) {
        h.g(name, "name");
        return name.equalsIgnoreCase("Authorization") || name.equalsIgnoreCase(HttpHeaders.Names.COOKIE) || name.equalsIgnoreCase(HttpHeaders.Names.PROXY_AUTHORIZATION) || name.equalsIgnoreCase(HttpHeaders.Names.SET_COOKIE);
    }

    public static final kotlin.text.m matchAtPolyfill(Regex regex, CharSequence input, int i3) {
        h.g(regex, "<this>");
        h.g(input, "input");
        kotlin.text.m mVarFind = regex.find(input, i3);
        if (mVarFind != null && ((kotlin.text.n) mVarFind).b().f31153a == i3) {
            return mVarFind;
        }
        return null;
    }

    public static final int parseHexDigit(char c) {
        if ('0' <= c && c < ':') {
            return c - '0';
        }
        if ('a' <= c && c < 'g') {
            return c - 'W';
        }
        if ('A' > c || c >= 'G') {
            return -1;
        }
        return c - '7';
    }

    public static final int readMedium(BufferedSource bufferedSource) throws IOException {
        h.g(bufferedSource, "<this>");
        return and(bufferedSource.readByte(), 255) | (and(bufferedSource.readByte(), 255) << 16) | (and(bufferedSource.readByte(), 255) << 8);
    }

    public static final <T> List<T> readOnly(List<? extends T> list) {
        h.g(list, "<this>");
        return s.e1(list);
    }

    public static final int skipAll(Buffer buffer, byte b10) throws EOFException {
        h.g(buffer, "<this>");
        int i3 = 0;
        while (!buffer.exhausted() && buffer.getByte(0L) == b10) {
            i3++;
            buffer.readByte();
        }
        return i3;
    }

    public static final long toLongOrDefault(String str, long j) {
        h.g(str, "<this>");
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException unused) {
            return j;
        }
    }

    public static final int toNonNegativeInt(String str, int i3) {
        if (str != null) {
            try {
                long j = Long.parseLong(str);
                if (j > 2147483647L) {
                    return Integer.MAX_VALUE;
                }
                if (j < 0) {
                    return 0;
                }
                return (int) j;
            } catch (NumberFormatException unused) {
            }
        }
        return i3;
    }

    public static final String trimSubstring(String str, int i3, int i10) {
        h.g(str, "<this>");
        int iIndexOfFirstNonAsciiWhitespace = indexOfFirstNonAsciiWhitespace(str, i3, i10);
        String strSubstring = str.substring(iIndexOfFirstNonAsciiWhitespace, indexOfLastNonAsciiWhitespace(str, iIndexOfFirstNonAsciiWhitespace, i10));
        h.f(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static /* synthetic */ String trimSubstring$default(String str, int i3, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i3 = 0;
        }
        if ((i11 & 2) != 0) {
            i10 = str.length();
        }
        return trimSubstring(str, i3, i10);
    }

    public static final Throwable withSuppressed(Exception exc, List<? extends Exception> suppressed) {
        h.g(exc, "<this>");
        h.g(suppressed, "suppressed");
        Iterator<? extends Exception> it = suppressed.iterator();
        while (it.hasNext()) {
            d.a(exc, it.next());
        }
        return exc;
    }

    public static final void writeMedium(BufferedSink bufferedSink, int i3) throws IOException {
        h.g(bufferedSink, "<this>");
        bufferedSink.writeByte((i3 >>> 16) & 255);
        bufferedSink.writeByte((i3 >>> 8) & 255);
        bufferedSink.writeByte(i3 & 255);
    }

    public static final int and(short s10, int i3) {
        return s10 & i3;
    }

    public static final int delimiterOffset(String str, char c, int i3, int i10) {
        h.g(str, "<this>");
        while (i3 < i10) {
            if (str.charAt(i3) == c) {
                return i3;
            }
            i3++;
        }
        return i10;
    }

    public static final <T> Set<T> readOnly(Set<? extends T> set) {
        h.g(set, "<this>");
        return s.j1(set);
    }

    public static final long and(int i3, long j) {
        return ((long) i3) & j;
    }

    public static /* synthetic */ int delimiterOffset$default(String str, char c, int i3, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i3 = 0;
        }
        if ((i11 & 4) != 0) {
            i10 = str.length();
        }
        return delimiterOffset(str, c, i3, i10);
    }
}
