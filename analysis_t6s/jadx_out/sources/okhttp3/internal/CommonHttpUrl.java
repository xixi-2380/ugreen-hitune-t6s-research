package okhttp3.internal;

import D0.c;
import com.aliyun.alink.h2.api.Profile;
import com.aliyun.alink.linkkit.api.LinkKitErrorCode;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.facebook.hermes.intl.Constants;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import io.netty.handler.codec.rtsp.RtspHeaders;
import io.netty.util.internal.StringUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptySet;
import kotlin.collections.u;
import kotlin.jvm.internal.h;
import kotlin.text.q;
import kotlin.text.x;
import okhttp3.HttpUrl;
import okio.Buffer;
import okio.Utf8;
import p119ic.g;
import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\bP\n\u0002\u0010!\n\u0002\b$\n\u0002\u0010\u0019\n\u0002\b \n\u0002\u0010\"\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u0004\u0018\u00010\u0005*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\t*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000e\u001a\u00020\u0005*\u00020\u00042\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u001b\u0010\u0010\u001a\u0004\u0018\u00010\u0005*\u00020\u00042\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0010\u0010\u000fJ'\u0010\u0017\u001a\u00020\u0014*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\t2\n\u0010\u0013\u001a\u00060\u0011j\u0002`\u0012H\u0000¢\u0006\u0004\b\u0015\u0010\u0016J\u0013\u0010\u001a\u001a\u00020\u0005*\u00020\u0004H\u0000¢\u0006\u0004\b\u0018\u0010\u0019J\u001b\u0010\u001c\u001a\u0004\u0018\u00010\u0004*\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u0005¢\u0006\u0004\b\u001c\u0010\u001dJ\u0011\u0010\u001f\u001a\u00020\u001e*\u00020\u0004¢\u0006\u0004\b\u001f\u0010 J\u001b\u0010\u001f\u001a\u0004\u0018\u00010\u001e*\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u0005¢\u0006\u0004\b\u001f\u0010!J\u001b\u0010$\u001a\u00020#*\u00020\u00042\b\u0010\"\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b$\u0010%J\u0011\u0010&\u001a\u00020\f*\u00020\u0004¢\u0006\u0004\b&\u0010'J\u0011\u0010(\u001a\u00020\u0005*\u00020\u0004¢\u0006\u0004\b(\u0010\u0019J\u0019\u0010*\u001a\u00020\u001e*\u00020\u001e2\u0006\u0010)\u001a\u00020\u0005¢\u0006\u0004\b*\u0010+J\u0019\u0010-\u001a\u00020\u001e*\u00020\u001e2\u0006\u0010,\u001a\u00020\u0005¢\u0006\u0004\b-\u0010+J\u0019\u0010/\u001a\u00020\u001e*\u00020\u001e2\u0006\u0010.\u001a\u00020\u0005¢\u0006\u0004\b/\u0010+J\u0019\u00101\u001a\u00020\u001e*\u00020\u001e2\u0006\u00100\u001a\u00020\u0005¢\u0006\u0004\b1\u0010+J\u0019\u00103\u001a\u00020\u001e*\u00020\u001e2\u0006\u00102\u001a\u00020\u0005¢\u0006\u0004\b3\u0010+J\u0019\u00105\u001a\u00020\u001e*\u00020\u001e2\u0006\u00104\u001a\u00020\u0005¢\u0006\u0004\b5\u0010+J1\u0010;\u001a\u00020\u0005*\u00020\u00052\b\b\u0002\u00106\u001a\u00020\f2\b\b\u0002\u00107\u001a\u00020\f2\b\b\u0002\u00108\u001a\u00020#H\u0000¢\u0006\u0004\b9\u0010:J\u0019\u0010=\u001a\u00020\u001e*\u00020\u001e2\u0006\u0010<\u001a\u00020\f¢\u0006\u0004\b=\u0010>J\u0019\u0010@\u001a\u00020\u001e*\u00020\u001e2\u0006\u0010?\u001a\u00020\u0005¢\u0006\u0004\b@\u0010+J\u0019\u0010B\u001a\u00020\u001e*\u00020\u001e2\u0006\u0010A\u001a\u00020\u0005¢\u0006\u0004\bB\u0010+J\u0019\u0010D\u001a\u00020\u001e*\u00020\u001e2\u0006\u0010C\u001a\u00020\u0005¢\u0006\u0004\bD\u0010+J\u0019\u0010F\u001a\u00020\u001e*\u00020\u001e2\u0006\u0010E\u001a\u00020\u0005¢\u0006\u0004\bF\u0010+J!\u0010G\u001a\u00020\u001e*\u00020\u001e2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010?\u001a\u00020\u0005¢\u0006\u0004\bG\u0010HJ!\u0010I\u001a\u00020\u001e*\u00020\u001e2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010C\u001a\u00020\u0005¢\u0006\u0004\bI\u0010HJ\u0019\u0010J\u001a\u00020\u001e*\u00020\u001e2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\bJ\u0010>J\u0019\u0010L\u001a\u00020\u001e*\u00020\u001e2\u0006\u0010K\u001a\u00020\u0005¢\u0006\u0004\bL\u0010+J\u001b\u0010N\u001a\u00020\u001e*\u00020\u001e2\b\u0010M\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\bN\u0010+J\u001b\u0010P\u001a\u00020\u001e*\u00020\u001e2\b\u0010O\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\bP\u0010+J#\u0010R\u001a\u00020\u001e*\u00020\u001e2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010Q\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\bR\u0010SJ#\u0010V\u001a\u00020\u001e*\u00020\u001e2\u0006\u0010T\u001a\u00020\u00052\b\u0010U\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\bV\u0010SJ#\u0010W\u001a\u00020\u001e*\u00020\u001e2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010Q\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\bW\u0010SJ#\u0010X\u001a\u00020\u001e*\u00020\u001e2\u0006\u0010T\u001a\u00020\u00052\b\u0010U\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\bX\u0010SJ\u0019\u0010Y\u001a\u00020\u001e*\u00020\u001e2\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\bY\u0010+J\u0019\u0010Z\u001a\u00020\u001e*\u00020\u001e2\u0006\u0010T\u001a\u00020\u0005¢\u0006\u0004\bZ\u0010+J\u0019\u0010\\\u001a\u00020\u0014*\u00020\u001e2\u0006\u0010[\u001a\u00020\u0005¢\u0006\u0004\b\\\u0010]J\u001b\u0010_\u001a\u00020\u001e*\u00020\u001e2\b\u0010^\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b_\u0010+J\u001b\u0010a\u001a\u00020\u001e*\u00020\u001e2\b\u0010`\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\ba\u0010+J;\u0010g\u001a\u00020\u0014*\u00020\u001e2\u0006\u0010b\u001a\u00020\u00052\u0006\u00106\u001a\u00020\f2\u0006\u00107\u001a\u00020\f2\u0006\u0010c\u001a\u00020#2\u0006\u0010d\u001a\u00020#H\u0000¢\u0006\u0004\be\u0010fJ\u001b\u0010j\u001a\u00020#*\u00020\u001e2\u0006\u0010b\u001a\u00020\u0005H\u0000¢\u0006\u0004\bh\u0010iJ\u001b\u0010l\u001a\u00020#*\u00020\u001e2\u0006\u0010b\u001a\u00020\u0005H\u0000¢\u0006\u0004\bk\u0010iJ\u0013\u0010o\u001a\u00020\u0014*\u00020\u001eH\u0000¢\u0006\u0004\bm\u0010nJ+\u0010s\u001a\u00020\u0014*\u00020\u001e2\u0006\u0010b\u001a\u00020\u00052\u0006\u0010p\u001a\u00020\f2\u0006\u00107\u001a\u00020\fH\u0000¢\u0006\u0004\bq\u0010rJ\u001b\u0010w\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050t*\u00020\u0005H\u0000¢\u0006\u0004\bu\u0010vJ\u0011\u0010x\u001a\u00020\u0004*\u00020\u001e¢\u0006\u0004\bx\u0010yJ\u0013\u0010|\u001a\u00020\f*\u00020\u001eH\u0000¢\u0006\u0004\bz\u0010{J\u0013\u0010(\u001a\u00020\u0005*\u00020\u001eH\u0000¢\u0006\u0004\b}\u0010~J&\u0010\u0080\u0001\u001a\u00020\u0014*\b\u0012\u0004\u0012\u00020\u00050\t2\n\u0010\u0013\u001a\u00060\u0011j\u0002`\u0012H\u0000¢\u0006\u0004\b\u007f\u0010\u0016J)\u0010\u0084\u0001\u001a\u00020\u001e*\u00020\u001e2\t\u0010\u0081\u0001\u001a\u0004\u0018\u00010\u00042\u0006\u0010b\u001a\u00020\u0005H\u0000¢\u0006\u0006\b\u0082\u0001\u0010\u0083\u0001J*\u0010\u0087\u0001\u001a\u00020\f2\u0006\u0010b\u001a\u00020\u00052\u0006\u00106\u001a\u00020\f2\u0006\u00107\u001a\u00020\fH\u0000¢\u0006\u0006\b\u0085\u0001\u0010\u0086\u0001J&\u0010\u0089\u0001\u001a\u00020\f*\u00020\u00052\u0006\u00106\u001a\u00020\f2\u0006\u00107\u001a\u00020\fH\u0000¢\u0006\u0006\b\u0088\u0001\u0010\u0086\u0001J*\u0010\u008b\u0001\u001a\u00020\f2\u0006\u0010b\u001a\u00020\u00052\u0006\u00106\u001a\u00020\f2\u0006\u00107\u001a\u00020\fH\u0000¢\u0006\u0006\b\u008a\u0001\u0010\u0086\u0001J*\u0010\u008d\u0001\u001a\u00020\f2\u0006\u0010b\u001a\u00020\u00052\u0006\u00106\u001a\u00020\f2\u0006\u00107\u001a\u00020\fH\u0000¢\u0006\u0006\b\u008c\u0001\u0010\u0086\u0001J&\u0010\u0090\u0001\u001a\u00020#*\u00020\u00052\u0006\u00106\u001a\u00020\f2\u0006\u00107\u001a\u00020\fH\u0000¢\u0006\u0006\b\u008e\u0001\u0010\u008f\u0001J\u0016\u0010\u0093\u0001\u001a\u00020\u0004*\u00020\u0005H\u0000¢\u0006\u0006\b\u0091\u0001\u0010\u0092\u0001J\u0018\u0010\u0095\u0001\u001a\u0004\u0018\u00010\u0004*\u00020\u0005H\u0000¢\u0006\u0006\b\u0094\u0001\u0010\u0092\u0001J\u001a\u0010\u0096\u0001\u001a\u00020\f2\u0006\u0010)\u001a\u00020\u0005H\u0007¢\u0006\u0006\b\u0096\u0001\u0010\u0097\u0001J$\u0010B\u001a\u00020\u001e*\u00020\u001e2\u0006\u0010A\u001a\u00020\u00052\u0006\u0010d\u001a\u00020#H\u0002¢\u0006\u0005\bB\u0010\u0098\u0001R \u0010\u009a\u0001\u001a\u00030\u0099\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b\u009a\u0001\u0010\u009b\u0001\u001a\u0006\b\u009c\u0001\u0010\u009d\u0001R\u0017\u0010\u009e\u0001\u001a\u00020\u00058\u0002X\u0082T¢\u0006\b\n\u0006\b\u009e\u0001\u0010\u009f\u0001R\u0017\u0010 \u0001\u001a\u00020\u00058\u0002X\u0082T¢\u0006\b\n\u0006\b \u0001\u0010\u009f\u0001R\u0017\u0010¡\u0001\u001a\u00020\u00058\u0002X\u0082T¢\u0006\b\n\u0006\b¡\u0001\u0010\u009f\u0001R\u0017\u0010¢\u0001\u001a\u00020\u00058\u0000X\u0080T¢\u0006\b\n\u0006\b¢\u0001\u0010\u009f\u0001R\u0017\u0010£\u0001\u001a\u00020\u00058\u0002X\u0082T¢\u0006\b\n\u0006\b£\u0001\u0010\u009f\u0001R\u0017\u0010¤\u0001\u001a\u00020\u00058\u0002X\u0082T¢\u0006\b\n\u0006\b¤\u0001\u0010\u009f\u0001R\u0017\u0010¥\u0001\u001a\u00020\u00058\u0002X\u0082T¢\u0006\b\n\u0006\b¥\u0001\u0010\u009f\u0001R\u0017\u0010¦\u0001\u001a\u00020\u00058\u0000X\u0080T¢\u0006\b\n\u0006\b¦\u0001\u0010\u009f\u0001R\u0017\u0010§\u0001\u001a\u00020\u00058\u0000X\u0080T¢\u0006\b\n\u0006\b§\u0001\u0010\u009f\u0001R\u0017\u0010¨\u0001\u001a\u00020\u00058\u0002X\u0082T¢\u0006\b\n\u0006\b¨\u0001\u0010\u009f\u0001R\u0017\u0010©\u0001\u001a\u00020\u00058\u0000X\u0080T¢\u0006\b\n\u0006\b©\u0001\u0010\u009f\u0001R\u0017\u0010ª\u0001\u001a\u00020\u00058\u0000X\u0080T¢\u0006\b\n\u0006\bª\u0001\u0010\u009f\u0001R\u0018\u0010\u00ad\u0001\u001a\u00020#*\u00020\u00048F¢\u0006\b\u001a\u0006\b«\u0001\u0010¬\u0001R\u0016\u0010/\u001a\u00020\u0005*\u00020\u00048F¢\u0006\u0007\u001a\u0005\b®\u0001\u0010\u0019R\u0016\u00103\u001a\u00020\u0005*\u00020\u00048F¢\u0006\u0007\u001a\u0005\b¯\u0001\u0010\u0019R\u0017\u0010±\u0001\u001a\u00020\f*\u00020\u00048F¢\u0006\u0007\u001a\u0005\b°\u0001\u0010'R\u0016\u0010L\u001a\u00020\u0005*\u00020\u00048F¢\u0006\u0007\u001a\u0005\b²\u0001\u0010\u0019R\u001e\u0010µ\u0001\u001a\b\u0012\u0004\u0012\u00020\u00050\t*\u00020\u00048F¢\u0006\b\u001a\u0006\b³\u0001\u0010´\u0001R\u0018\u0010P\u001a\u0004\u0018\u00010\u0005*\u00020\u00048F¢\u0006\u0007\u001a\u0005\b¶\u0001\u0010\u0019R\u0018\u0010N\u001a\u0004\u0018\u00010\u0005*\u00020\u00048F¢\u0006\u0007\u001a\u0005\b·\u0001\u0010\u0019R\u0017\u0010¹\u0001\u001a\u00020\f*\u00020\u00048F¢\u0006\u0007\u001a\u0005\b¸\u0001\u0010'R\u001f\u0010½\u0001\u001a\t\u0012\u0004\u0012\u00020\u00050º\u0001*\u00020\u00048F¢\u0006\b\u001a\u0006\b»\u0001\u0010¼\u0001R\u0018\u0010a\u001a\u0004\u0018\u00010\u0005*\u00020\u00048F¢\u0006\u0007\u001a\u0005\b¾\u0001\u0010\u0019¨\u0006¿\u0001"}, d2 = {"Lokhttp3/internal/CommonHttpUrl;", "", "<init>", "()V", "Lokhttp3/HttpUrl;", "", "name", "commonQueryParameter", "(Lokhttp3/HttpUrl;Ljava/lang/String;)Ljava/lang/String;", "", "commonQueryParameterValues", "(Lokhttp3/HttpUrl;Ljava/lang/String;)Ljava/util/List;", "", MapBundleKey.MapObjKey.OBJ_SL_INDEX, "commonQueryParameterName", "(Lokhttp3/HttpUrl;I)Ljava/lang/String;", "commonQueryParameterValue", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "out", "Lkotlin/m;", "toQueryString$okhttp", "(Ljava/util/List;Ljava/lang/StringBuilder;)V", "toQueryString", "commonRedact$okhttp", "(Lokhttp3/HttpUrl;)Ljava/lang/String;", "commonRedact", "link", "commonResolve", "(Lokhttp3/HttpUrl;Ljava/lang/String;)Lokhttp3/HttpUrl;", "Lokhttp3/HttpUrl$Builder;", "commonNewBuilder", "(Lokhttp3/HttpUrl;)Lokhttp3/HttpUrl$Builder;", "(Lokhttp3/HttpUrl;Ljava/lang/String;)Lokhttp3/HttpUrl$Builder;", "other", "", "commonEquals", "(Lokhttp3/HttpUrl;Ljava/lang/Object;)Z", "commonHashCode", "(Lokhttp3/HttpUrl;)I", "commonToString", "scheme", "commonScheme", "(Lokhttp3/HttpUrl$Builder;Ljava/lang/String;)Lokhttp3/HttpUrl$Builder;", "username", "commonUsername", "encodedUsername", "commonEncodedUsername", "password", "commonPassword", "encodedPassword", "commonEncodedPassword", "host", "commonHost", "pos", "limit", "plusIsSpace", "percentDecode$okhttp", "(Ljava/lang/String;IIZ)Ljava/lang/String;", "percentDecode", RtspHeaders.Values.PORT, "commonPort", "(Lokhttp3/HttpUrl$Builder;I)Lokhttp3/HttpUrl$Builder;", "pathSegment", "commonAddPathSegment", "pathSegments", "commonAddPathSegments", "encodedPathSegment", "commonAddEncodedPathSegment", "encodedPathSegments", "commonAddEncodedPathSegments", "commonSetPathSegment", "(Lokhttp3/HttpUrl$Builder;ILjava/lang/String;)Lokhttp3/HttpUrl$Builder;", "commonSetEncodedPathSegment", "commonRemovePathSegment", "encodedPath", "commonEncodedPath", "query", "commonQuery", "encodedQuery", "commonEncodedQuery", TmpConstant.PROPERTY_VALUE, "commonAddQueryParameter", "(Lokhttp3/HttpUrl$Builder;Ljava/lang/String;Ljava/lang/String;)Lokhttp3/HttpUrl$Builder;", "encodedName", "encodedValue", "commonAddEncodedQueryParameter", "commonSetQueryParameter", "commonSetEncodedQueryParameter", "commonRemoveAllQueryParameters", "commonRemoveAllEncodedQueryParameters", "canonicalName", "commonRemoveAllCanonicalQueryParameters", "(Lokhttp3/HttpUrl$Builder;Ljava/lang/String;)V", "fragment", "commonFragment", "encodedFragment", "commonEncodedFragment", "input", "addTrailingSlash", "alreadyEncoded", "push$okhttp", "(Lokhttp3/HttpUrl$Builder;Ljava/lang/String;IIZZ)V", "push", "isDot$okhttp", "(Lokhttp3/HttpUrl$Builder;Ljava/lang/String;)Z", "isDot", "isDotDot$okhttp", "isDotDot", "pop$okhttp", "(Lokhttp3/HttpUrl$Builder;)V", "pop", "startPos", "resolvePath$okhttp", "(Lokhttp3/HttpUrl$Builder;Ljava/lang/String;II)V", "resolvePath", "", "toQueryNamesAndValues$okhttp", "(Ljava/lang/String;)Ljava/util/List;", "toQueryNamesAndValues", "commonBuild", "(Lokhttp3/HttpUrl$Builder;)Lokhttp3/HttpUrl;", "effectivePort$okhttp", "(Lokhttp3/HttpUrl$Builder;)I", "effectivePort", "commonToString$okhttp", "(Lokhttp3/HttpUrl$Builder;)Ljava/lang/String;", "toPathString$okhttp", "toPathString", Constants.SENSITIVITY_BASE, "commonParse$okhttp", "(Lokhttp3/HttpUrl$Builder;Lokhttp3/HttpUrl;Ljava/lang/String;)Lokhttp3/HttpUrl$Builder;", "commonParse", "schemeDelimiterOffset$okhttp", "(Ljava/lang/String;II)I", "schemeDelimiterOffset", "slashCount$okhttp", "slashCount", "portColonOffset$okhttp", "portColonOffset", "parsePort$okhttp", "parsePort", "isPercentEncoded$okhttp", "(Ljava/lang/String;II)Z", "isPercentEncoded", "commonToHttpUrl$okhttp", "(Ljava/lang/String;)Lokhttp3/HttpUrl;", "commonToHttpUrl", "commonToHttpUrlOrNull$okhttp", "commonToHttpUrlOrNull", "commonDefaultPort", "(Ljava/lang/String;)I", "(Lokhttp3/HttpUrl$Builder;Ljava/lang/String;Z)Lokhttp3/HttpUrl$Builder;", "", "HEX_DIGITS", "[C", "getHEX_DIGITS$okhttp", "()[C", "USERNAME_ENCODE_SET", "Ljava/lang/String;", "PASSWORD_ENCODE_SET", "PATH_SEGMENT_ENCODE_SET", "PATH_SEGMENT_ENCODE_SET_URI", "QUERY_ENCODE_SET", "QUERY_COMPONENT_REENCODE_SET", "QUERY_COMPONENT_ENCODE_SET", "QUERY_COMPONENT_ENCODE_SET_URI", "FORM_ENCODE_SET", "FRAGMENT_ENCODE_SET", "FRAGMENT_ENCODE_SET_URI", "INVALID_HOST", "getCommonIsHttps", "(Lokhttp3/HttpUrl;)Z", "commonIsHttps", "getCommonEncodedUsername", "getCommonEncodedPassword", "getCommonPathSize", "commonPathSize", "getCommonEncodedPath", "getCommonEncodedPathSegments", "(Lokhttp3/HttpUrl;)Ljava/util/List;", "commonEncodedPathSegments", "getCommonEncodedQuery", "getCommonQuery", "getCommonQuerySize", "commonQuerySize", "", "getCommonQueryParameterNames", "(Lokhttp3/HttpUrl;)Ljava/util/Set;", "commonQueryParameterNames", "getCommonEncodedFragment", "okhttp"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class CommonHttpUrl {
    public static final String FORM_ENCODE_SET = " !\"#$&'()+,/:;<=>?@[\\]^`{|}~";
    private static final String FRAGMENT_ENCODE_SET = "";
    public static final String FRAGMENT_ENCODE_SET_URI = " \"#<>\\^`{|}";
    public static final String INVALID_HOST = "Invalid URL host";
    private static final String PASSWORD_ENCODE_SET = " \"':;<=>@[]^`{}|/\\?#";
    private static final String PATH_SEGMENT_ENCODE_SET = " \"<>^`{}|/\\?#";
    public static final String PATH_SEGMENT_ENCODE_SET_URI = "[]";
    private static final String QUERY_COMPONENT_ENCODE_SET = " !\"#$&'(),/:;<=>?@[]\\^`{|}~";
    public static final String QUERY_COMPONENT_ENCODE_SET_URI = "\\^`{|}";
    private static final String QUERY_COMPONENT_REENCODE_SET = " \"'<>#&=";
    private static final String QUERY_ENCODE_SET = " \"'<>#";
    private static final String USERNAME_ENCODE_SET = " \"':;<=>@[]^`{}|/\\?#";
    public static final CommonHttpUrl INSTANCE = new CommonHttpUrl();
    private static final char[] HEX_DIGITS = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    private CommonHttpUrl() {
    }

    public static final int commonDefaultPort(String scheme) {
        h.g(scheme, "scheme");
        if (scheme.equals("http")) {
            return 80;
        }
        if (scheme.equals("https")) {
            return Profile.DEFAULT_PORT;
        }
        return -1;
    }

    public static /* synthetic */ String percentDecode$okhttp$default(CommonHttpUrl commonHttpUrl, String str, int i3, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i3 = 0;
        }
        if ((i11 & 2) != 0) {
            i10 = str.length();
        }
        if ((i11 & 4) != 0) {
            z10 = false;
        }
        return commonHttpUrl.percentDecode$okhttp(str, i3, i10, z10);
    }

    public final HttpUrl.Builder commonAddEncodedPathSegment(HttpUrl.Builder builder, String encodedPathSegment) {
        h.g(builder, "<this>");
        h.g(encodedPathSegment, "encodedPathSegment");
        INSTANCE.push$okhttp(builder, encodedPathSegment, 0, encodedPathSegment.length(), false, true);
        return builder;
    }

    public final HttpUrl.Builder commonAddEncodedPathSegments(HttpUrl.Builder builder, String encodedPathSegments) {
        h.g(builder, "<this>");
        h.g(encodedPathSegments, "encodedPathSegments");
        return commonAddPathSegments(builder, encodedPathSegments, true);
    }

    public final HttpUrl.Builder commonAddEncodedQueryParameter(HttpUrl.Builder builder, String encodedName, String str) {
        h.g(builder, "<this>");
        h.g(encodedName, "encodedName");
        if (builder.getEncodedQueryNamesAndValues$okhttp() == null) {
            builder.setEncodedQueryNamesAndValues$okhttp(new ArrayList());
        }
        List<String> encodedQueryNamesAndValues$okhttp = builder.getEncodedQueryNamesAndValues$okhttp();
        h.d(encodedQueryNamesAndValues$okhttp);
        HttpUrlCommon httpUrlCommon = HttpUrlCommon.INSTANCE;
        encodedQueryNamesAndValues$okhttp.add(HttpUrlCommon.canonicalize$okhttp$default(httpUrlCommon, encodedName, 0, 0, QUERY_COMPONENT_REENCODE_SET, true, false, true, false, 83, null));
        List<String> encodedQueryNamesAndValues$okhttp2 = builder.getEncodedQueryNamesAndValues$okhttp();
        h.d(encodedQueryNamesAndValues$okhttp2);
        encodedQueryNamesAndValues$okhttp2.add(str != null ? HttpUrlCommon.canonicalize$okhttp$default(httpUrlCommon, str, 0, 0, QUERY_COMPONENT_REENCODE_SET, true, false, true, false, 83, null) : null);
        return builder;
    }

    public final HttpUrl.Builder commonAddPathSegment(HttpUrl.Builder builder, String pathSegment) {
        h.g(builder, "<this>");
        h.g(pathSegment, "pathSegment");
        INSTANCE.push$okhttp(builder, pathSegment, 0, pathSegment.length(), false, false);
        return builder;
    }

    public final HttpUrl.Builder commonAddPathSegments(HttpUrl.Builder builder, String pathSegments) {
        h.g(builder, "<this>");
        h.g(pathSegments, "pathSegments");
        return commonAddPathSegments(builder, pathSegments, false);
    }

    public final HttpUrl.Builder commonAddQueryParameter(HttpUrl.Builder builder, String name, String str) {
        h.g(builder, "<this>");
        h.g(name, "name");
        if (builder.getEncodedQueryNamesAndValues$okhttp() == null) {
            builder.setEncodedQueryNamesAndValues$okhttp(new ArrayList());
        }
        List<String> encodedQueryNamesAndValues$okhttp = builder.getEncodedQueryNamesAndValues$okhttp();
        h.d(encodedQueryNamesAndValues$okhttp);
        HttpUrlCommon httpUrlCommon = HttpUrlCommon.INSTANCE;
        encodedQueryNamesAndValues$okhttp.add(HttpUrlCommon.canonicalize$okhttp$default(httpUrlCommon, name, 0, 0, QUERY_COMPONENT_ENCODE_SET, false, false, true, false, 91, null));
        List<String> encodedQueryNamesAndValues$okhttp2 = builder.getEncodedQueryNamesAndValues$okhttp();
        h.d(encodedQueryNamesAndValues$okhttp2);
        encodedQueryNamesAndValues$okhttp2.add(str != null ? HttpUrlCommon.canonicalize$okhttp$default(httpUrlCommon, str, 0, 0, QUERY_COMPONENT_ENCODE_SET, false, false, true, false, 91, null) : null);
        return builder;
    }

    public final HttpUrl commonBuild(HttpUrl.Builder builder) {
        String str;
        ArrayList arrayList;
        h.g(builder, "<this>");
        String scheme = builder.getScheme();
        if (scheme == null) {
            throw new IllegalStateException("scheme == null");
        }
        String strPercentDecode$okhttp$default = percentDecode$okhttp$default(this, builder.getEncodedUsername(), 0, 0, false, 7, null);
        String strPercentDecode$okhttp$default2 = percentDecode$okhttp$default(this, builder.getEncodedPassword(), 0, 0, false, 7, null);
        String host = builder.getHost();
        if (host == null) {
            throw new IllegalStateException("host == null");
        }
        int iEffectivePort$okhttp = effectivePort$okhttp(builder);
        List<String> encodedPathSegments$okhttp = builder.getEncodedPathSegments$okhttp();
        ArrayList arrayList2 = new ArrayList(u.h0(encodedPathSegments$okhttp));
        Iterator<T> it = encodedPathSegments$okhttp.iterator();
        while (it.hasNext()) {
            arrayList2.add(percentDecode$okhttp$default(INSTANCE, (String) it.next(), 0, 0, false, 7, null));
        }
        List<String> encodedQueryNamesAndValues$okhttp = builder.getEncodedQueryNamesAndValues$okhttp();
        if (encodedQueryNamesAndValues$okhttp != null) {
            ArrayList arrayList3 = new ArrayList(u.h0(encodedQueryNamesAndValues$okhttp));
            for (String str2 : encodedQueryNamesAndValues$okhttp) {
                arrayList3.add(str2 != null ? percentDecode$okhttp$default(INSTANCE, str2, 0, 0, true, 3, null) : null);
            }
            str = null;
            arrayList = arrayList3;
        } else {
            str = null;
            arrayList = null;
        }
        String encodedFragment = builder.getEncodedFragment();
        return new HttpUrl(scheme, strPercentDecode$okhttp$default, strPercentDecode$okhttp$default2, host, iEffectivePort$okhttp, arrayList2, arrayList, encodedFragment != null ? percentDecode$okhttp$default(this, encodedFragment, 0, 0, false, 7, null) : str, builder.toString());
    }

    public final HttpUrl.Builder commonEncodedFragment(HttpUrl.Builder builder, String str) {
        h.g(builder, "<this>");
        builder.setEncodedFragment$okhttp(str != null ? HttpUrlCommon.canonicalize$okhttp$default(HttpUrlCommon.INSTANCE, str, 0, 0, "", true, false, false, true, 51, null) : null);
        return builder;
    }

    public final HttpUrl.Builder commonEncodedPassword(HttpUrl.Builder builder, String encodedPassword) {
        h.g(builder, "<this>");
        h.g(encodedPassword, "encodedPassword");
        builder.setEncodedPassword$okhttp(HttpUrlCommon.canonicalize$okhttp$default(HttpUrlCommon.INSTANCE, encodedPassword, 0, 0, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, 115, null));
        return builder;
    }

    public final HttpUrl.Builder commonEncodedPath(HttpUrl.Builder builder, String encodedPath) {
        h.g(builder, "<this>");
        h.g(encodedPath, "encodedPath");
        if (!x.v0(encodedPath, "/", false)) {
            throw new IllegalArgumentException("unexpected encodedPath: ".concat(encodedPath).toString());
        }
        INSTANCE.resolvePath$okhttp(builder, encodedPath, 0, encodedPath.length());
        return builder;
    }

    public final HttpUrl.Builder commonEncodedQuery(HttpUrl.Builder builder, String str) {
        String strCanonicalize$okhttp$default;
        h.g(builder, "<this>");
        builder.setEncodedQueryNamesAndValues$okhttp((str == null || (strCanonicalize$okhttp$default = HttpUrlCommon.canonicalize$okhttp$default(HttpUrlCommon.INSTANCE, str, 0, 0, QUERY_ENCODE_SET, true, false, true, false, 83, null)) == null) ? null : INSTANCE.toQueryNamesAndValues$okhttp(strCanonicalize$okhttp$default));
        return builder;
    }

    public final HttpUrl.Builder commonEncodedUsername(HttpUrl.Builder builder, String encodedUsername) {
        h.g(builder, "<this>");
        h.g(encodedUsername, "encodedUsername");
        builder.setEncodedUsername$okhttp(HttpUrlCommon.canonicalize$okhttp$default(HttpUrlCommon.INSTANCE, encodedUsername, 0, 0, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, 115, null));
        return builder;
    }

    public final boolean commonEquals(HttpUrl httpUrl, Object obj) {
        h.g(httpUrl, "<this>");
        return (obj instanceof HttpUrl) && h.b(((HttpUrl) obj).getUrl(), httpUrl.getUrl());
    }

    public final HttpUrl.Builder commonFragment(HttpUrl.Builder builder, String str) {
        h.g(builder, "<this>");
        builder.setEncodedFragment$okhttp(str != null ? HttpUrlCommon.canonicalize$okhttp$default(HttpUrlCommon.INSTANCE, str, 0, 0, "", false, false, false, true, 59, null) : null);
        return builder;
    }

    public final int commonHashCode(HttpUrl httpUrl) {
        h.g(httpUrl, "<this>");
        return httpUrl.getUrl().hashCode();
    }

    public final HttpUrl.Builder commonHost(HttpUrl.Builder builder, String host) {
        h.g(builder, "<this>");
        h.g(host, "host");
        String canonicalHost = _HostnamesCommonKt.toCanonicalHost(percentDecode$okhttp$default(INSTANCE, host, 0, 0, false, 7, null));
        if (canonicalHost == null) {
            throw new IllegalArgumentException("unexpected host: ".concat(host));
        }
        builder.setHost$okhttp(canonicalHost);
        return builder;
    }

    public final HttpUrl.Builder commonNewBuilder(HttpUrl httpUrl) {
        h.g(httpUrl, "<this>");
        HttpUrl.Builder builder = new HttpUrl.Builder();
        builder.setScheme$okhttp(httpUrl.scheme());
        builder.setEncodedUsername$okhttp(httpUrl.encodedUsername());
        builder.setEncodedPassword$okhttp(httpUrl.encodedPassword());
        builder.setHost$okhttp(httpUrl.host());
        builder.setPort$okhttp(httpUrl.port() != commonDefaultPort(httpUrl.scheme()) ? httpUrl.port() : -1);
        builder.getEncodedPathSegments$okhttp().clear();
        builder.getEncodedPathSegments$okhttp().addAll(httpUrl.encodedPathSegments());
        builder.encodedQuery(httpUrl.encodedQuery());
        builder.setEncodedFragment$okhttp(httpUrl.encodedFragment());
        return builder;
    }

    public final HttpUrl.Builder commonParse$okhttp(HttpUrl.Builder builder, HttpUrl httpUrl, String str) {
        int iDelimiterOffset;
        String str2;
        int i3;
        String str3;
        int i10;
        boolean z10;
        boolean z11;
        String str4;
        int i11;
        char c;
        String input = str;
        h.g(builder, "<this>");
        h.g(input, "input");
        boolean z12 = false;
        int iIndexOfFirstNonAsciiWhitespace$default = _UtilCommonKt.indexOfFirstNonAsciiWhitespace$default(input, 0, 0, 3, null);
        int iIndexOfLastNonAsciiWhitespace$default = _UtilCommonKt.indexOfLastNonAsciiWhitespace$default(input, iIndexOfFirstNonAsciiWhitespace$default, 0, 2, null);
        int iSchemeDelimiterOffset$okhttp = schemeDelimiterOffset$okhttp(input, iIndexOfFirstNonAsciiWhitespace$default, iIndexOfLastNonAsciiWhitespace$default);
        boolean z13 = true;
        byte b10 = -1;
        if (iSchemeDelimiterOffset$okhttp != -1) {
            if (x.u0(iIndexOfFirstNonAsciiWhitespace$default, input, "https:", true)) {
                builder.setScheme$okhttp("https");
                iIndexOfFirstNonAsciiWhitespace$default += 6;
            } else {
                if (!x.u0(iIndexOfFirstNonAsciiWhitespace$default, input, "http:", true)) {
                    StringBuilder sb2 = new StringBuilder("Expected URL scheme 'http' or 'https' but was '");
                    String strSubstring = input.substring(0, iSchemeDelimiterOffset$okhttp);
                    h.f(strSubstring, "substring(...)");
                    sb2.append(strSubstring);
                    sb2.append('\'');
                    throw new IllegalArgumentException(sb2.toString());
                }
                builder.setScheme$okhttp("http");
                iIndexOfFirstNonAsciiWhitespace$default += 5;
            }
        } else {
            if (httpUrl == null) {
                throw new IllegalArgumentException(c.k("Expected URL scheme 'http' or 'https' but no scheme was found for ", input.length() > 6 ? q.k1(6, input).concat("...") : input));
            }
            builder.setScheme$okhttp(httpUrl.scheme());
        }
        int iSlashCount$okhttp = slashCount$okhttp(input, iIndexOfFirstNonAsciiWhitespace$default, iIndexOfLastNonAsciiWhitespace$default);
        byte b11 = Utf8.REPLACEMENT_BYTE;
        byte b12 = BinaryMemcacheOpcodes.GATK;
        if (iSlashCount$okhttp >= 2 || httpUrl == null || !h.b(httpUrl.scheme(), builder.getScheme())) {
            int i12 = iIndexOfFirstNonAsciiWhitespace$default + iSlashCount$okhttp;
            boolean z14 = false;
            while (true) {
                iDelimiterOffset = _UtilCommonKt.delimiterOffset(input, "@/\\?#", i12, iIndexOfLastNonAsciiWhitespace$default);
                byte bCharAt = iDelimiterOffset != iIndexOfLastNonAsciiWhitespace$default ? input.charAt(iDelimiterOffset) : b10;
                if (bCharAt == b10 || bCharAt == b12 || bCharAt == 47 || bCharAt == 92 || bCharAt == b11) {
                    break;
                }
                if (bCharAt == 64) {
                    if (z12) {
                        i10 = iDelimiterOffset;
                        z10 = z13;
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(builder.getEncodedPassword());
                        sb3.append("%40");
                        input = str;
                        sb3.append(HttpUrlCommon.canonicalize$okhttp$default(HttpUrlCommon.INSTANCE, input, i12, i10, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, 112, null));
                        builder.setEncodedPassword$okhttp(sb3.toString());
                    } else {
                        int iDelimiterOffset2 = _UtilCommonKt.delimiterOffset(input, ':', i12, iDelimiterOffset);
                        boolean z15 = z13;
                        HttpUrlCommon httpUrlCommon = HttpUrlCommon.INSTANCE;
                        z10 = z15;
                        String strCanonicalize$okhttp$default = HttpUrlCommon.canonicalize$okhttp$default(httpUrlCommon, input, i12, iDelimiterOffset2, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, 112, null);
                        if (z14) {
                            strCanonicalize$okhttp$default = builder.getEncodedUsername() + "%40" + strCanonicalize$okhttp$default;
                        }
                        builder.setEncodedUsername$okhttp(strCanonicalize$okhttp$default);
                        if (iDelimiterOffset2 != iDelimiterOffset) {
                            i10 = iDelimiterOffset;
                            builder.setEncodedPassword$okhttp(HttpUrlCommon.canonicalize$okhttp$default(httpUrlCommon, str, iDelimiterOffset2 + 1, i10, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, 112, null));
                            z11 = z10;
                        } else {
                            i10 = iDelimiterOffset;
                            z11 = z12;
                        }
                        input = str;
                        z12 = z11;
                        z14 = z10;
                    }
                    i12 = i10 + 1;
                    z13 = z10;
                    b10 = -1;
                    b11 = Utf8.REPLACEMENT_BYTE;
                    b12 = BinaryMemcacheOpcodes.GATK;
                }
            }
            int i13 = i12;
            int iPortColonOffset$okhttp = portColonOffset$okhttp(input, i13, iDelimiterOffset);
            int i14 = iPortColonOffset$okhttp + 1;
            if (i14 < iDelimiterOffset) {
                str2 = input;
                str3 = "substring(...)";
                i3 = i13;
                builder.setHost$okhttp(_HostnamesCommonKt.toCanonicalHost(percentDecode$okhttp$default(this, str2, i3, iPortColonOffset$okhttp, false, 4, null)));
                builder.setPort$okhttp(parsePort$okhttp(str2, i14, iDelimiterOffset));
                if (builder.getPort() == -1) {
                    StringBuilder sb4 = new StringBuilder("Invalid URL port: \"");
                    String strSubstring2 = str2.substring(i14, iDelimiterOffset);
                    h.f(strSubstring2, str3);
                    sb4.append(strSubstring2);
                    sb4.append(StringUtil.DOUBLE_QUOTE);
                    throw new IllegalArgumentException(sb4.toString().toString());
                }
            } else {
                str2 = input;
                i3 = i13;
                str3 = "substring(...)";
                builder.setHost$okhttp(_HostnamesCommonKt.toCanonicalHost(percentDecode$okhttp$default(this, str2, i3, iPortColonOffset$okhttp, false, 4, null)));
                HttpUrl.Companion companion = HttpUrl.INSTANCE;
                String scheme = builder.getScheme();
                h.d(scheme);
                builder.setPort$okhttp(companion.defaultPort(scheme));
            }
            if (builder.getHost() == null) {
                String str5 = str2;
                StringBuilder sb5 = new StringBuilder("Invalid URL host: \"");
                String strSubstring3 = str5.substring(i3, iPortColonOffset$okhttp);
                h.f(strSubstring3, str3);
                sb5.append(strSubstring3);
                sb5.append(StringUtil.DOUBLE_QUOTE);
                throw new IllegalArgumentException(sb5.toString().toString());
            }
            iIndexOfFirstNonAsciiWhitespace$default = iDelimiterOffset;
        } else {
            builder.setEncodedUsername$okhttp(httpUrl.encodedUsername());
            builder.setEncodedPassword$okhttp(httpUrl.encodedPassword());
            builder.setHost$okhttp(httpUrl.host());
            builder.setPort$okhttp(httpUrl.port());
            builder.getEncodedPathSegments$okhttp().clear();
            builder.getEncodedPathSegments$okhttp().addAll(httpUrl.encodedPathSegments());
            if (iIndexOfFirstNonAsciiWhitespace$default == iIndexOfLastNonAsciiWhitespace$default || input.charAt(iIndexOfFirstNonAsciiWhitespace$default) == '#') {
                builder.encodedQuery(httpUrl.encodedQuery());
            }
            str2 = input;
        }
        int iDelimiterOffset3 = _UtilCommonKt.delimiterOffset(str2, "?#", iIndexOfFirstNonAsciiWhitespace$default, iIndexOfLastNonAsciiWhitespace$default);
        resolvePath$okhttp(builder, str2, iIndexOfFirstNonAsciiWhitespace$default, iDelimiterOffset3);
        if (iDelimiterOffset3 >= iIndexOfLastNonAsciiWhitespace$default || str2.charAt(iDelimiterOffset3) != '?') {
            str4 = str2;
            i11 = iIndexOfLastNonAsciiWhitespace$default;
            c = '#';
        } else {
            c = '#';
            int iDelimiterOffset4 = _UtilCommonKt.delimiterOffset(str2, '#', iDelimiterOffset3, iIndexOfLastNonAsciiWhitespace$default);
            str4 = str2;
            i11 = iIndexOfLastNonAsciiWhitespace$default;
            builder.setEncodedQueryNamesAndValues$okhttp(toQueryNamesAndValues$okhttp(HttpUrlCommon.canonicalize$okhttp$default(HttpUrlCommon.INSTANCE, str4, iDelimiterOffset3 + 1, iDelimiterOffset4, QUERY_ENCODE_SET, true, false, true, false, 80, null)));
            iDelimiterOffset3 = iDelimiterOffset4;
        }
        if (iDelimiterOffset3 < i11 && str4.charAt(iDelimiterOffset3) == c) {
            builder.setEncodedFragment$okhttp(HttpUrlCommon.canonicalize$okhttp$default(HttpUrlCommon.INSTANCE, str4, iDelimiterOffset3 + 1, i11, "", true, false, false, true, 48, null));
        }
        return builder;
    }

    public final HttpUrl.Builder commonPassword(HttpUrl.Builder builder, String password) {
        h.g(builder, "<this>");
        h.g(password, "password");
        builder.setEncodedPassword$okhttp(HttpUrlCommon.canonicalize$okhttp$default(HttpUrlCommon.INSTANCE, password, 0, 0, " \"':;<=>@[]^`{}|/\\?#", false, false, false, false, LinkKitErrorCode.ERROR_STATE_LINKKIT_DEINITING, null));
        return builder;
    }

    public final HttpUrl.Builder commonPort(HttpUrl.Builder builder, int i3) {
        h.g(builder, "<this>");
        if (1 > i3 || i3 >= 65536) {
            throw new IllegalArgumentException(B.b(i3, "unexpected port: ").toString());
        }
        builder.setPort$okhttp(i3);
        return builder;
    }

    public final HttpUrl.Builder commonQuery(HttpUrl.Builder builder, String str) {
        String strCanonicalize$okhttp$default;
        h.g(builder, "<this>");
        builder.setEncodedQueryNamesAndValues$okhttp((str == null || (strCanonicalize$okhttp$default = HttpUrlCommon.canonicalize$okhttp$default(HttpUrlCommon.INSTANCE, str, 0, 0, QUERY_ENCODE_SET, false, false, true, false, 91, null)) == null) ? null : INSTANCE.toQueryNamesAndValues$okhttp(strCanonicalize$okhttp$default));
        return builder;
    }

    public final String commonQueryParameter(HttpUrl httpUrl, String name) {
        h.g(httpUrl, "<this>");
        h.g(name, "name");
        if (httpUrl.getQueryNamesAndValues$okhttp() == null) {
            return null;
        }
        g gVarV0 = p000a.a.v0(2, p000a.a.D0(0, httpUrl.getQueryNamesAndValues$okhttp().size()));
        int i3 = gVarV0.f31153a;
        int i10 = gVarV0.f31154b;
        int i11 = gVarV0.c;
        if ((i11 <= 0 || i3 > i10) && (i11 >= 0 || i10 > i3)) {
            return null;
        }
        while (!name.equals(httpUrl.getQueryNamesAndValues$okhttp().get(i3))) {
            if (i3 == i10) {
                return null;
            }
            i3 += i11;
        }
        return httpUrl.getQueryNamesAndValues$okhttp().get(i3 + 1);
    }

    public final String commonQueryParameterName(HttpUrl httpUrl, int i3) {
        h.g(httpUrl, "<this>");
        if (httpUrl.getQueryNamesAndValues$okhttp() == null) {
            throw new IndexOutOfBoundsException();
        }
        String str = httpUrl.getQueryNamesAndValues$okhttp().get(i3 * 2);
        h.d(str);
        return str;
    }

    public final String commonQueryParameterValue(HttpUrl httpUrl, int i3) {
        h.g(httpUrl, "<this>");
        if (httpUrl.getQueryNamesAndValues$okhttp() != null) {
            return httpUrl.getQueryNamesAndValues$okhttp().get((i3 * 2) + 1);
        }
        throw new IndexOutOfBoundsException();
    }

    public final List<String> commonQueryParameterValues(HttpUrl httpUrl, String name) {
        h.g(httpUrl, "<this>");
        h.g(name, "name");
        if (httpUrl.getQueryNamesAndValues$okhttp() == null) {
            return EmptyList.INSTANCE;
        }
        ArrayList arrayList = new ArrayList();
        g gVarV0 = p000a.a.v0(2, p000a.a.D0(0, httpUrl.getQueryNamesAndValues$okhttp().size()));
        int i3 = gVarV0.f31153a;
        int i10 = gVarV0.f31154b;
        int i11 = gVarV0.c;
        if ((i11 > 0 && i3 <= i10) || (i11 < 0 && i10 <= i3)) {
            while (true) {
                if (name.equals(httpUrl.getQueryNamesAndValues$okhttp().get(i3))) {
                    arrayList.add(httpUrl.getQueryNamesAndValues$okhttp().get(i3 + 1));
                }
                if (i3 == i10) {
                    break;
                }
                i3 += i11;
            }
        }
        return _UtilCommonKt.readOnly(arrayList);
    }

    public final String commonRedact$okhttp(HttpUrl httpUrl) {
        h.g(httpUrl, "<this>");
        HttpUrl.Builder builderNewBuilder = httpUrl.newBuilder("/...");
        h.d(builderNewBuilder);
        return builderNewBuilder.username("").password("").build().toString();
    }

    public final void commonRemoveAllCanonicalQueryParameters(HttpUrl.Builder builder, String canonicalName) {
        h.g(builder, "<this>");
        h.g(canonicalName, "canonicalName");
        List<String> encodedQueryNamesAndValues$okhttp = builder.getEncodedQueryNamesAndValues$okhttp();
        h.d(encodedQueryNamesAndValues$okhttp);
        int size = encodedQueryNamesAndValues$okhttp.size() - 2;
        int I10 = com.ugreen.unisdk.h6magic.custom.ota.a.I(size, 0, -2);
        if (I10 > size) {
            return;
        }
        while (true) {
            List<String> encodedQueryNamesAndValues$okhttp2 = builder.getEncodedQueryNamesAndValues$okhttp();
            h.d(encodedQueryNamesAndValues$okhttp2);
            if (canonicalName.equals(encodedQueryNamesAndValues$okhttp2.get(size))) {
                List<String> encodedQueryNamesAndValues$okhttp3 = builder.getEncodedQueryNamesAndValues$okhttp();
                h.d(encodedQueryNamesAndValues$okhttp3);
                encodedQueryNamesAndValues$okhttp3.remove(size + 1);
                List<String> encodedQueryNamesAndValues$okhttp4 = builder.getEncodedQueryNamesAndValues$okhttp();
                h.d(encodedQueryNamesAndValues$okhttp4);
                encodedQueryNamesAndValues$okhttp4.remove(size);
                List<String> encodedQueryNamesAndValues$okhttp5 = builder.getEncodedQueryNamesAndValues$okhttp();
                h.d(encodedQueryNamesAndValues$okhttp5);
                if (encodedQueryNamesAndValues$okhttp5.isEmpty()) {
                    builder.setEncodedQueryNamesAndValues$okhttp(null);
                    return;
                }
            }
            if (size == I10) {
                return;
            } else {
                size -= 2;
            }
        }
    }

    public final HttpUrl.Builder commonRemoveAllEncodedQueryParameters(HttpUrl.Builder builder, String encodedName) {
        h.g(builder, "<this>");
        h.g(encodedName, "encodedName");
        if (builder.getEncodedQueryNamesAndValues$okhttp() == null) {
            return builder;
        }
        INSTANCE.commonRemoveAllCanonicalQueryParameters(builder, HttpUrlCommon.canonicalize$okhttp$default(HttpUrlCommon.INSTANCE, encodedName, 0, 0, QUERY_COMPONENT_REENCODE_SET, true, false, true, false, 83, null));
        return builder;
    }

    public final HttpUrl.Builder commonRemoveAllQueryParameters(HttpUrl.Builder builder, String name) {
        h.g(builder, "<this>");
        h.g(name, "name");
        if (builder.getEncodedQueryNamesAndValues$okhttp() == null) {
            return builder;
        }
        INSTANCE.commonRemoveAllCanonicalQueryParameters(builder, HttpUrlCommon.canonicalize$okhttp$default(HttpUrlCommon.INSTANCE, name, 0, 0, QUERY_COMPONENT_ENCODE_SET, false, false, true, false, 91, null));
        return builder;
    }

    public final HttpUrl.Builder commonRemovePathSegment(HttpUrl.Builder builder, int i3) {
        h.g(builder, "<this>");
        builder.getEncodedPathSegments$okhttp().remove(i3);
        if (builder.getEncodedPathSegments$okhttp().isEmpty()) {
            builder.getEncodedPathSegments$okhttp().add("");
        }
        return builder;
    }

    public final HttpUrl commonResolve(HttpUrl httpUrl, String link) {
        h.g(httpUrl, "<this>");
        h.g(link, "link");
        HttpUrl.Builder builderNewBuilder = httpUrl.newBuilder(link);
        if (builderNewBuilder != null) {
            return builderNewBuilder.build();
        }
        return null;
    }

    public final HttpUrl.Builder commonScheme(HttpUrl.Builder builder, String scheme) {
        h.g(builder, "<this>");
        h.g(scheme, "scheme");
        if (scheme.equalsIgnoreCase("http")) {
            builder.setScheme$okhttp("http");
            return builder;
        }
        if (!scheme.equalsIgnoreCase("https")) {
            throw new IllegalArgumentException("unexpected scheme: ".concat(scheme));
        }
        builder.setScheme$okhttp("https");
        return builder;
    }

    public final HttpUrl.Builder commonSetEncodedPathSegment(HttpUrl.Builder builder, int i3, String encodedPathSegment) {
        h.g(builder, "<this>");
        h.g(encodedPathSegment, "encodedPathSegment");
        String strCanonicalize$okhttp$default = HttpUrlCommon.canonicalize$okhttp$default(HttpUrlCommon.INSTANCE, encodedPathSegment, 0, 0, PATH_SEGMENT_ENCODE_SET, true, false, false, false, 115, null);
        builder.getEncodedPathSegments$okhttp().set(i3, strCanonicalize$okhttp$default);
        CommonHttpUrl commonHttpUrl = INSTANCE;
        if (commonHttpUrl.isDot$okhttp(builder, strCanonicalize$okhttp$default) || commonHttpUrl.isDotDot$okhttp(builder, strCanonicalize$okhttp$default)) {
            throw new IllegalArgumentException("unexpected path segment: ".concat(encodedPathSegment).toString());
        }
        return builder;
    }

    public final HttpUrl.Builder commonSetEncodedQueryParameter(HttpUrl.Builder builder, String encodedName, String str) {
        h.g(builder, "<this>");
        h.g(encodedName, "encodedName");
        builder.removeAllEncodedQueryParameters(encodedName);
        builder.addEncodedQueryParameter(encodedName, str);
        return builder;
    }

    public final HttpUrl.Builder commonSetPathSegment(HttpUrl.Builder builder, int i3, String pathSegment) {
        h.g(builder, "<this>");
        h.g(pathSegment, "pathSegment");
        String strCanonicalize$okhttp$default = HttpUrlCommon.canonicalize$okhttp$default(HttpUrlCommon.INSTANCE, pathSegment, 0, 0, PATH_SEGMENT_ENCODE_SET, false, false, false, false, LinkKitErrorCode.ERROR_STATE_LINKKIT_DEINITING, null);
        CommonHttpUrl commonHttpUrl = INSTANCE;
        if (commonHttpUrl.isDot$okhttp(builder, strCanonicalize$okhttp$default) || commonHttpUrl.isDotDot$okhttp(builder, strCanonicalize$okhttp$default)) {
            throw new IllegalArgumentException("unexpected path segment: ".concat(pathSegment).toString());
        }
        builder.getEncodedPathSegments$okhttp().set(i3, strCanonicalize$okhttp$default);
        return builder;
    }

    public final HttpUrl.Builder commonSetQueryParameter(HttpUrl.Builder builder, String name, String str) {
        h.g(builder, "<this>");
        h.g(name, "name");
        builder.removeAllQueryParameters(name);
        builder.addQueryParameter(name, str);
        return builder;
    }

    public final HttpUrl commonToHttpUrl$okhttp(String str) {
        h.g(str, "<this>");
        return new HttpUrl.Builder().parse$okhttp(null, str).build();
    }

    public final HttpUrl commonToHttpUrlOrNull$okhttp(String str) {
        h.g(str, "<this>");
        try {
            return commonToHttpUrl$okhttp(str);
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    public final String commonToString(HttpUrl httpUrl) {
        h.g(httpUrl, "<this>");
        return httpUrl.getUrl();
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00ad  */
    public final String commonToString$okhttp(HttpUrl.Builder builder) {
        h.g(builder, "<this>");
        StringBuilder sb2 = new StringBuilder();
        if (builder.getScheme() != null) {
            sb2.append(builder.getScheme());
            sb2.append("://");
        } else {
            sb2.append("//");
        }
        if (builder.getEncodedUsername().length() > 0 || builder.getEncodedPassword().length() > 0) {
            sb2.append(builder.getEncodedUsername());
            if (builder.getEncodedPassword().length() > 0) {
                sb2.append(':');
                sb2.append(builder.getEncodedPassword());
            }
            sb2.append('@');
        }
        if (builder.getHost() != null) {
            String host = builder.getHost();
            h.d(host);
            if (q.A0(host, ':')) {
                sb2.append('[');
                sb2.append(builder.getHost());
                sb2.append(']');
            } else {
                sb2.append(builder.getHost());
            }
        }
        if (builder.getPort() != -1 || builder.getScheme() != null) {
            int iEffectivePort$okhttp = INSTANCE.effectivePort$okhttp(builder);
            if (builder.getScheme() != null) {
                HttpUrl.Companion companion = HttpUrl.INSTANCE;
                String scheme = builder.getScheme();
                h.d(scheme);
                if (iEffectivePort$okhttp != companion.defaultPort(scheme)) {
                    sb2.append(':');
                    sb2.append(iEffectivePort$okhttp);
                }
            } else {
                sb2.append(':');
                sb2.append(iEffectivePort$okhttp);
            }
        }
        CommonHttpUrl commonHttpUrl = INSTANCE;
        commonHttpUrl.toPathString$okhttp(builder.getEncodedPathSegments$okhttp(), sb2);
        if (builder.getEncodedQueryNamesAndValues$okhttp() != null) {
            sb2.append('?');
            List<String> encodedQueryNamesAndValues$okhttp = builder.getEncodedQueryNamesAndValues$okhttp();
            h.d(encodedQueryNamesAndValues$okhttp);
            commonHttpUrl.toQueryString$okhttp(encodedQueryNamesAndValues$okhttp, sb2);
        }
        if (builder.getEncodedFragment() != null) {
            sb2.append('#');
            sb2.append(builder.getEncodedFragment());
        }
        String string = sb2.toString();
        h.f(string, "toString(...)");
        return string;
    }

    public final HttpUrl.Builder commonUsername(HttpUrl.Builder builder, String username) {
        h.g(builder, "<this>");
        h.g(username, "username");
        builder.setEncodedUsername$okhttp(HttpUrlCommon.canonicalize$okhttp$default(HttpUrlCommon.INSTANCE, username, 0, 0, " \"':;<=>@[]^`{}|/\\?#", false, false, false, false, LinkKitErrorCode.ERROR_STATE_LINKKIT_DEINITING, null));
        return builder;
    }

    public final int effectivePort$okhttp(HttpUrl.Builder builder) {
        h.g(builder, "<this>");
        if (builder.getPort() != -1) {
            return builder.getPort();
        }
        HttpUrl.Companion companion = HttpUrl.INSTANCE;
        String scheme = builder.getScheme();
        h.d(scheme);
        return companion.defaultPort(scheme);
    }

    public final String getCommonEncodedFragment(HttpUrl httpUrl) {
        h.g(httpUrl, "<this>");
        if (httpUrl.fragment() == null) {
            return null;
        }
        String strSubstring = httpUrl.getUrl().substring(q.K0(httpUrl.getUrl(), '#', 0, 6) + 1);
        h.f(strSubstring, "substring(...)");
        return strSubstring;
    }

    public final String getCommonEncodedPassword(HttpUrl httpUrl) {
        h.g(httpUrl, "<this>");
        if (httpUrl.password().length() == 0) {
            return "";
        }
        String strSubstring = httpUrl.getUrl().substring(q.K0(httpUrl.getUrl(), ':', httpUrl.scheme().length() + 3, 4) + 1, q.K0(httpUrl.getUrl(), '@', 0, 6));
        h.f(strSubstring, "substring(...)");
        return strSubstring;
    }

    public final String getCommonEncodedPath(HttpUrl httpUrl) {
        h.g(httpUrl, "<this>");
        int iK0 = q.K0(httpUrl.getUrl(), '/', httpUrl.scheme().length() + 3, 4);
        String strSubstring = httpUrl.getUrl().substring(iK0, _UtilCommonKt.delimiterOffset(httpUrl.getUrl(), "?#", iK0, httpUrl.getUrl().length()));
        h.f(strSubstring, "substring(...)");
        return strSubstring;
    }

    public final List<String> getCommonEncodedPathSegments(HttpUrl httpUrl) {
        h.g(httpUrl, "<this>");
        int iK0 = q.K0(httpUrl.getUrl(), '/', httpUrl.scheme().length() + 3, 4);
        int iDelimiterOffset = _UtilCommonKt.delimiterOffset(httpUrl.getUrl(), "?#", iK0, httpUrl.getUrl().length());
        ArrayList arrayList = new ArrayList();
        while (iK0 < iDelimiterOffset) {
            int i3 = iK0 + 1;
            int iDelimiterOffset2 = _UtilCommonKt.delimiterOffset(httpUrl.getUrl(), '/', i3, iDelimiterOffset);
            String strSubstring = httpUrl.getUrl().substring(i3, iDelimiterOffset2);
            h.f(strSubstring, "substring(...)");
            arrayList.add(strSubstring);
            iK0 = iDelimiterOffset2;
        }
        return arrayList;
    }

    public final String getCommonEncodedQuery(HttpUrl httpUrl) {
        h.g(httpUrl, "<this>");
        if (httpUrl.getQueryNamesAndValues$okhttp() == null) {
            return null;
        }
        int iK0 = q.K0(httpUrl.getUrl(), '?', 0, 6) + 1;
        String strSubstring = httpUrl.getUrl().substring(iK0, _UtilCommonKt.delimiterOffset(httpUrl.getUrl(), '#', iK0, httpUrl.getUrl().length()));
        h.f(strSubstring, "substring(...)");
        return strSubstring;
    }

    public final String getCommonEncodedUsername(HttpUrl httpUrl) {
        h.g(httpUrl, "<this>");
        if (httpUrl.username().length() == 0) {
            return "";
        }
        int length = httpUrl.scheme().length() + 3;
        String strSubstring = httpUrl.getUrl().substring(length, _UtilCommonKt.delimiterOffset(httpUrl.getUrl(), ":@", length, httpUrl.getUrl().length()));
        h.f(strSubstring, "substring(...)");
        return strSubstring;
    }

    public final boolean getCommonIsHttps(HttpUrl httpUrl) {
        h.g(httpUrl, "<this>");
        return h.b(httpUrl.scheme(), "https");
    }

    public final int getCommonPathSize(HttpUrl httpUrl) {
        h.g(httpUrl, "<this>");
        return httpUrl.pathSegments().size();
    }

    public final String getCommonQuery(HttpUrl httpUrl) {
        h.g(httpUrl, "<this>");
        if (httpUrl.getQueryNamesAndValues$okhttp() == null) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        toQueryString$okhttp(httpUrl.getQueryNamesAndValues$okhttp(), sb2);
        return sb2.toString();
    }

    public final Set<String> getCommonQueryParameterNames(HttpUrl httpUrl) {
        h.g(httpUrl, "<this>");
        if (httpUrl.getQueryNamesAndValues$okhttp() == null) {
            return EmptySet.INSTANCE;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        g gVarV0 = p000a.a.v0(2, p000a.a.D0(0, httpUrl.getQueryNamesAndValues$okhttp().size()));
        int i3 = gVarV0.f31153a;
        int i10 = gVarV0.f31154b;
        int i11 = gVarV0.c;
        if ((i11 > 0 && i3 <= i10) || (i11 < 0 && i10 <= i3)) {
            while (true) {
                String str = httpUrl.getQueryNamesAndValues$okhttp().get(i3);
                h.d(str);
                linkedHashSet.add(str);
                if (i3 == i10) {
                    break;
                }
                i3 += i11;
            }
        }
        return _UtilCommonKt.readOnly(linkedHashSet);
    }

    public final int getCommonQuerySize(HttpUrl httpUrl) {
        h.g(httpUrl, "<this>");
        if (httpUrl.getQueryNamesAndValues$okhttp() != null) {
            return httpUrl.getQueryNamesAndValues$okhttp().size() / 2;
        }
        return 0;
    }

    public final char[] getHEX_DIGITS$okhttp() {
        return HEX_DIGITS;
    }

    public final boolean isDot$okhttp(HttpUrl.Builder builder, String input) {
        h.g(builder, "<this>");
        h.g(input, "input");
        return input.equals(".") || input.equalsIgnoreCase("%2e");
    }

    public final boolean isDotDot$okhttp(HttpUrl.Builder builder, String input) {
        h.g(builder, "<this>");
        h.g(input, "input");
        return input.equals("..") || input.equalsIgnoreCase("%2e.") || input.equalsIgnoreCase(".%2e") || input.equalsIgnoreCase("%2e%2e");
    }

    public final boolean isPercentEncoded$okhttp(String str, int i3, int i10) {
        h.g(str, "<this>");
        int i11 = i3 + 2;
        return i11 < i10 && str.charAt(i3) == '%' && _UtilCommonKt.parseHexDigit(str.charAt(i3 + 1)) != -1 && _UtilCommonKt.parseHexDigit(str.charAt(i11)) != -1;
    }

    public final int parsePort$okhttp(String input, int pos, int limit) {
        h.g(input, "input");
        try {
            int i3 = Integer.parseInt(HttpUrlCommon.canonicalize$okhttp$default(HttpUrlCommon.INSTANCE, input, pos, limit, "", false, false, false, false, 120, null));
            if (1 > i3 || i3 >= 65536) {
                return -1;
            }
            return i3;
        } catch (NumberFormatException unused) {
        }
    }

    public final String percentDecode$okhttp(String str, int i3, int i10, boolean z10) {
        h.g(str, "<this>");
        for (int i11 = i3; i11 < i10; i11++) {
            char cCharAt = str.charAt(i11);
            if (cCharAt == '%' || (cCharAt == '+' && z10)) {
                Buffer buffer = new Buffer();
                buffer.writeUtf8(str, i3, i11);
                HttpUrlCommon.INSTANCE.writePercentDecoded$okhttp(buffer, str, i11, i10, z10);
                return buffer.readUtf8();
            }
        }
        String strSubstring = str.substring(i3, i10);
        h.f(strSubstring, "substring(...)");
        return strSubstring;
    }

    public final void pop$okhttp(HttpUrl.Builder builder) {
        h.g(builder, "<this>");
        if (builder.getEncodedPathSegments$okhttp().remove(builder.getEncodedPathSegments$okhttp().size() - 1).length() != 0 || builder.getEncodedPathSegments$okhttp().isEmpty()) {
            builder.getEncodedPathSegments$okhttp().add("");
        } else {
            builder.getEncodedPathSegments$okhttp().set(builder.getEncodedPathSegments$okhttp().size() - 1, "");
        }
    }

    public final int portColonOffset$okhttp(String input, int pos, int limit) {
        h.g(input, "input");
        while (pos < limit) {
            char cCharAt = input.charAt(pos);
            if (cCharAt == '[') {
                do {
                    pos++;
                    if (pos >= limit) {
                        break;
                    }
                } while (input.charAt(pos) != ']');
            } else if (cCharAt == ':') {
                return pos;
            }
            pos++;
        }
        return limit;
    }

    public final void push$okhttp(HttpUrl.Builder builder, String input, int i3, int i10, boolean z10, boolean z11) {
        h.g(builder, "<this>");
        h.g(input, "input");
        String strCanonicalize$okhttp$default = HttpUrlCommon.canonicalize$okhttp$default(HttpUrlCommon.INSTANCE, input, i3, i10, PATH_SEGMENT_ENCODE_SET, z11, false, false, false, 112, null);
        if (isDot$okhttp(builder, strCanonicalize$okhttp$default)) {
            return;
        }
        if (isDotDot$okhttp(builder, strCanonicalize$okhttp$default)) {
            pop$okhttp(builder);
            return;
        }
        if (builder.getEncodedPathSegments$okhttp().get(builder.getEncodedPathSegments$okhttp().size() - 1).length() == 0) {
            builder.getEncodedPathSegments$okhttp().set(builder.getEncodedPathSegments$okhttp().size() - 1, strCanonicalize$okhttp$default);
        } else {
            builder.getEncodedPathSegments$okhttp().add(strCanonicalize$okhttp$default);
        }
        if (z10) {
            builder.getEncodedPathSegments$okhttp().add("");
        }
    }

    public final void resolvePath$okhttp(HttpUrl.Builder builder, String input, int i3, int i10) {
        h.g(builder, "<this>");
        h.g(input, "input");
        if (i3 == i10) {
            return;
        }
        char cCharAt = input.charAt(i3);
        if (cCharAt == '/' || cCharAt == '\\') {
            builder.getEncodedPathSegments$okhttp().clear();
            builder.getEncodedPathSegments$okhttp().add("");
            i3++;
        } else {
            builder.getEncodedPathSegments$okhttp().set(builder.getEncodedPathSegments$okhttp().size() - 1, "");
        }
        int i11 = i3;
        while (i11 < i10) {
            int iDelimiterOffset = _UtilCommonKt.delimiterOffset(input, "/\\", i11, i10);
            boolean z10 = iDelimiterOffset < i10;
            builder = builder;
            input = input;
            push$okhttp(builder, input, i11, iDelimiterOffset, z10, true);
            i11 = z10 ? iDelimiterOffset + 1 : iDelimiterOffset;
        }
    }

    public final int schemeDelimiterOffset$okhttp(String input, int pos, int limit) {
        h.g(input, "input");
        if (limit - pos < 2) {
            return -1;
        }
        char cCharAt = input.charAt(pos);
        if ((h.i(cCharAt, 97) >= 0 && h.i(cCharAt, LinkKitErrorCode.ERROR_PARAMS_SECURE_MODE_ITLS_WITH_PS_NULL) <= 0) || (h.i(cCharAt, 65) >= 0 && h.i(cCharAt, 90) <= 0)) {
            while (true) {
                pos++;
                if (pos >= limit) {
                    break;
                }
                char cCharAt2 = input.charAt(pos);
                if ('a' > cCharAt2 || cCharAt2 >= '{') {
                    if ('A' > cCharAt2 || cCharAt2 >= '[') {
                        if ('0' > cCharAt2 || cCharAt2 >= ':') {
                            if (cCharAt2 != '+' && cCharAt2 != '-' && cCharAt2 != '.') {
                                if (cCharAt2 == ':') {
                                    return pos;
                                }
                            }
                        }
                    }
                }
            }
        }
        return -1;
    }

    public final int slashCount$okhttp(String str, int i3, int i10) {
        h.g(str, "<this>");
        int i11 = 0;
        while (i3 < i10) {
            char cCharAt = str.charAt(i3);
            if (cCharAt != '\\' && cCharAt != '/') {
                break;
            }
            i11++;
            i3++;
        }
        return i11;
    }

    public final void toPathString$okhttp(List<String> list, StringBuilder out) {
        h.g(list, "<this>");
        h.g(out, "out");
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            out.append('/');
            out.append(list.get(i3));
        }
    }

    public final List<String> toQueryNamesAndValues$okhttp(String str) {
        h.g(str, "<this>");
        ArrayList arrayList = new ArrayList();
        int i3 = 0;
        while (i3 <= str.length()) {
            int iK0 = q.K0(str, '&', i3, 4);
            if (iK0 == -1) {
                iK0 = str.length();
            }
            int iK1 = q.K0(str, '=', i3, 4);
            if (iK1 == -1 || iK1 > iK0) {
                String strSubstring = str.substring(i3, iK0);
                h.f(strSubstring, "substring(...)");
                arrayList.add(strSubstring);
                arrayList.add(null);
            } else {
                String strSubstring2 = str.substring(i3, iK1);
                h.f(strSubstring2, "substring(...)");
                arrayList.add(strSubstring2);
                String strSubstring3 = str.substring(iK1 + 1, iK0);
                h.f(strSubstring3, "substring(...)");
                arrayList.add(strSubstring3);
            }
            i3 = iK0 + 1;
        }
        return arrayList;
    }

    public final void toQueryString$okhttp(List<String> list, StringBuilder out) {
        h.g(list, "<this>");
        h.g(out, "out");
        g gVarV0 = p000a.a.v0(2, p000a.a.D0(0, list.size()));
        int i3 = gVarV0.f31153a;
        int i10 = gVarV0.f31154b;
        int i11 = gVarV0.c;
        if ((i11 <= 0 || i3 > i10) && (i11 >= 0 || i10 > i3)) {
            return;
        }
        while (true) {
            String str = list.get(i3);
            String str2 = list.get(i3 + 1);
            if (i3 > 0) {
                out.append('&');
            }
            out.append(str);
            if (str2 != null) {
                out.append('=');
                out.append(str2);
            }
            if (i3 == i10) {
                return;
            } else {
                i3 += i11;
            }
        }
    }

    private final HttpUrl.Builder commonAddPathSegments(HttpUrl.Builder builder, String str, boolean z10) {
        int i3 = 0;
        while (true) {
            int iDelimiterOffset = _UtilCommonKt.delimiterOffset(str, "/\\", i3, str.length());
            HttpUrl.Builder builder2 = builder;
            String str2 = str;
            boolean z11 = z10;
            INSTANCE.push$okhttp(builder2, str2, i3, iDelimiterOffset, iDelimiterOffset < str.length(), z11);
            i3 = iDelimiterOffset + 1;
            if (i3 > str2.length()) {
                return builder2;
            }
            builder = builder2;
            str = str2;
            z10 = z11;
        }
    }

    public final HttpUrl.Builder commonNewBuilder(HttpUrl httpUrl, String link) {
        h.g(httpUrl, "<this>");
        h.g(link, "link");
        try {
            return new HttpUrl.Builder().parse$okhttp(httpUrl, link);
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }
}
