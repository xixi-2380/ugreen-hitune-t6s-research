package com.ugreen.net;

import com.alibaba.sdk.android.oss.common.OSSHeaders;
import com.aliyun.alink.linksdk.alcs.coap.resources.LinkFormat;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.quick.qt.analytics.pro.az;
import com.ugreen.care.domain.model.file.CompleteMultipartUploadRequest;
import com.ugreen.care.domain.model.file.FileUploadPartInfo;
import com.ugreen.care.domain.model.file.FileUploadPreInfo;
import com.ugreen.care.domain.model.file.FileUploadPreInfoRequest;
import com.ugreen.care.domain.model.file.MultipartUploadSignUrlBatchRequest;
import com.ugreen.common.aiutils.SummaryCreateResult;
import com.ugreen.common.aiutils.SummaryInfo;
import com.ugreen.common.aiutils.SummaryResultInfo;
import com.ugreen.data.AiLanguageMappingGroupData;
import com.ugreen.data.AppVersionBean;
import com.ugreen.data.BaseRequest;
import com.ugreen.data.BaseResponse;
import com.ugreen.data.BaseUserData;
import com.ugreen.data.BatchResources;
import com.ugreen.data.CountryInfo;
import com.ugreen.data.EnvInfo;
import com.ugreen.data.GetUserInfo;
import com.ugreen.data.MeetingMinutesTemplateGroupData;
import com.ugreen.data.MergeExpiryQueryResult;
import com.ugreen.data.MimiBindInfo;
import com.ugreen.data.MimiBindRequest;
import com.ugreen.data.MimiUnbindRequest;
import com.ugreen.data.NewProductsGroup;
import com.ugreen.data.OtaInfo;
import com.ugreen.data.PostSignature;
import com.ugreen.data.PrivateKeySidInfo;
import com.ugreen.data.ProductGroupDto;
import com.ugreen.data.Products;
import com.ugreen.data.RefreshTokenResult;
import com.ugreen.data.Resources;
import com.ugreen.data.SidInfo;
import com.ugreen.data.SignedUrl;
import com.ugreen.data.UpdateUserInfo;
import com.ugreen.data.User;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import retrofit2.Response;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.GET;
import retrofit2.http.HeaderMap;
import retrofit2.http.Multipart;
import retrofit2.http.POST;
import retrofit2.http.PUT;
import retrofit2.http.Part;
import retrofit2.http.Path;
import retrofit2.http.Query;
import retrofit2.http.QueryMap;
import retrofit2.http.Streaming;
import retrofit2.http.Url;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000²\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\n\bf\u0018\u00002\u00020\u0001J&\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0007\u0010\bJ&\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\t\u0010\bJ&\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\n\u0010\bJ&\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u000b\u0010\bJ\u001c\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u00050\u0004H§@¢\u0006\u0004\b\r\u0010\u000eJ\u001c\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u00050\u0004H§@¢\u0006\u0004\b\u0010\u0010\u000eJ,\u0010\u0014\u001a\u001e\u0012\u001a\u0012\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00120\u0011j\b\u0012\u0004\u0012\u00020\u0012`\u00130\u00050\u0004H§@¢\u0006\u0004\b\u0014\u0010\u000eJ,\u0010\u0016\u001a\u001e\u0012\u001a\u0012\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00150\u0011j\b\u0012\u0004\u0012\u00020\u0015`\u00130\u00050\u0004H§@¢\u0006\u0004\b\u0016\u0010\u000eJ\"\u0010\u0019\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u00170\u00050\u0004H§@¢\u0006\u0004\b\u0019\u0010\u000eJ\u001c\u0010\u001b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\u00050\u0004H§@¢\u0006\u0004\b\u001b\u0010\u000eJ&\u0010\u001f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\u00050\u00042\b\b\u0001\u0010\u001d\u001a\u00020\u001cH§@¢\u0006\u0004\b\u001f\u0010 J2\u0010$\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0\u00050\u00042\u0014\b\u0001\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u00010!H§@¢\u0006\u0004\b$\u0010%J&\u0010&\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\u00050\u00042\b\b\u0001\u0010\u001d\u001a\u00020\u001cH§@¢\u0006\u0004\b&\u0010 J.\u0010)\u001a\u0016\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020(\u0018\u00010\u00170\u00050\u00042\b\b\u0001\u0010'\u001a\u00020\u001cH§@¢\u0006\u0004\b)\u0010 J&\u0010+\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\u00050\u00042\b\b\u0001\u0010*\u001a\u00020\u001cH§@¢\u0006\u0004\b+\u0010 J \u0010.\u001a\b\u0012\u0004\u0012\u00020-0\u00042\b\b\u0001\u0010,\u001a\u00020\u001cH§@¢\u0006\u0004\b.\u0010 J\u001c\u00100\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020/0\u00050\u0004H§@¢\u0006\u0004\b0\u0010\u000eJ2\u00101\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u00050\u00042\u0014\b\u0001\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u00010!H§@¢\u0006\u0004\b1\u0010%J(\u00103\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u000202H§@¢\u0006\u0004\b3\u00104J2\u00108\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u0001070\u00050\u00042\b\b\u0001\u00105\u001a\u00020\u001c2\b\b\u0001\u00106\u001a\u00020\u001cH§@¢\u0006\u0004\b8\u00109J(\u0010;\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020:H§@¢\u0006\u0004\b;\u0010<J2\u0010>\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020=0\u00050\u00042\u0014\b\u0001\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u00010!H§@¢\u0006\u0004\b>\u0010%J2\u0010@\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020?0\u00050\u00042\u0014\b\u0001\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u00010!H§@¢\u0006\u0004\b@\u0010%J&\u0010C\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020B0\u00050\u00042\b\b\u0001\u0010A\u001a\u00020\u001cH§@¢\u0006\u0004\bC\u0010 J:\u0010H\u001a\u0016\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020G\u0018\u00010\u00170\u00050\u00042\b\b\u0001\u0010E\u001a\u00020D2\n\b\u0001\u0010F\u001a\u0004\u0018\u00010DH§@¢\u0006\u0004\bH\u0010IJ.\u0010K\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020J0\u00170\u00050\u00042\n\b\u0001\u00105\u001a\u0004\u0018\u00010\u001cH§@¢\u0006\u0004\bK\u0010 J\u001c\u0010M\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020L0\u00050\u0004H§@¢\u0006\u0004\bM\u0010\u000eJ&\u0010N\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020L0\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\bN\u0010\bJ&\u0010O\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020L0\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\bO\u0010\bJ&\u0010P\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020L0\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\bP\u0010\bJ&\u0010Q\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020L0\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\bQ\u0010\bJ&\u0010R\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\bR\u0010\bJ&\u0010S\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\bS\u0010\bJ&\u0010T\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020L0\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\bT\u0010\bJ&\u0010U\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020L0\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\bU\u0010\bJ&\u0010V\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020L0\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\bV\u0010\bJ&\u0010W\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020L0\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\bW\u0010\bJ\u001c\u0010X\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020L0\u00050\u0004H§@¢\u0006\u0004\bX\u0010\u000eJ\u001c\u0010Y\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020L0\u00050\u0004H§@¢\u0006\u0004\bY\u0010\u000eJ&\u0010Z\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\bZ\u0010\bJ&\u0010[\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b[\u0010\bJ\u001c\u0010\\\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020L0\u00050\u0004H§@¢\u0006\u0004\b\\\u0010\u000eJ&\u0010]\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020L0\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b]\u0010\bJ\u001c\u0010^\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020L0\u00050\u0004H§@¢\u0006\u0004\b^\u0010\u000eJ&\u0010_\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020L0\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b_\u0010\bJ&\u0010a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020L0\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020`H§@¢\u0006\u0004\ba\u0010bJ\u001c\u0010d\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020c0\u00050\u0004H§@¢\u0006\u0004\bd\u0010\u000eJ2\u0010f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020e0\u00050\u00042\u0014\b\u0001\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u00010!H§@¢\u0006\u0004\bf\u0010%J&\u0010i\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020h0\u00050\u00042\b\b\u0001\u0010g\u001a\u00020\u001cH§@¢\u0006\u0004\bi\u0010 J&\u0010m\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020l0\u00050\u00042\b\b\u0001\u0010k\u001a\u00020jH§@¢\u0006\u0004\bm\u0010nJ,\u0010q\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020p0\u00170\u00050\u00042\b\b\u0001\u0010k\u001a\u00020oH§@¢\u0006\u0004\bq\u0010rJ&\u0010u\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020t0\u00050\u00042\b\b\u0001\u0010k\u001a\u00020sH§@¢\u0006\u0004\bu\u0010vJ@\u0010z\u001a\b\u0012\u0004\u0012\u00020-0\u00042\b\b\u0001\u0010w\u001a\u00020\u001c2\b\b\u0001\u0010k\u001a\u00020x2\u0014\b\u0003\u0010y\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001c0!H§@¢\u0006\u0004\bz\u0010{J&\u0010~\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020}0\u00050\u00042\b\b\u0001\u0010|\u001a\u00020\u001cH§@¢\u0006\u0004\b~\u0010 J\u001e\u0010\u0080\u0001\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u007f0\u00050\u0004H§@¢\u0006\u0005\b\u0080\u0001\u0010\u000eJ5\u0010\u0082\u0001\u001a\u000f\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030\u0081\u00010\u00050\u00042\u0014\b\u0001\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u00010!H§@¢\u0006\u0005\b\u0082\u0001\u0010%J4\u0010\u0083\u0001\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u00050\u00042\u0014\b\u0001\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u00010!H§@¢\u0006\u0005\b\u0083\u0001\u0010%J\u0092\u0001\u0010\u008f\u0001\u001a\b\u0012\u0004\u0012\u00020-0\u00042\b\b\u0001\u0010w\u001a\u00020\u001c2\t\b\u0001\u0010\u0084\u0001\u001a\u00020x2\t\b\u0001\u0010\u0085\u0001\u001a\u00020x2\t\b\u0001\u0010\u0086\u0001\u001a\u00020x2\t\b\u0001\u0010\u0087\u0001\u001a\u00020x2\t\b\u0001\u0010\u0088\u0001\u001a\u00020x2\t\b\u0001\u0010\u0089\u0001\u001a\u00020x2\t\b\u0001\u0010\u008a\u0001\u001a\u00020x2\t\b\u0001\u0010\u008b\u0001\u001a\u00020x2\t\b\u0001\u0010\u008c\u0001\u001a\u00020x2\n\b\u0001\u0010\u008e\u0001\u001a\u00030\u008d\u0001H§@¢\u0006\u0006\b\u008f\u0001\u0010\u0090\u0001JP\u0010\u0092\u0001\u001a\b\u0012\u0004\u0012\u00020-0\u00042\b\b\u0001\u0010w\u001a\u00020\u001c2\u0015\b\u0003\u0010\u0091\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001c0!2\u0014\b\u0003\u0010y\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001c0!H§@¢\u0006\u0006\b\u0092\u0001\u0010\u0093\u0001JB\u0010\u0094\u0001\u001a\b\u0012\u0004\u0012\u00020-0\u00042\b\b\u0001\u0010w\u001a\u00020\u001c2\b\b\u0001\u0010k\u001a\u00020x2\u0014\b\u0003\u0010y\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001c0!H§@¢\u0006\u0005\b\u0094\u0001\u0010{JB\u0010\u0095\u0001\u001a\b\u0012\u0004\u0012\u00020-0\u00042\b\b\u0001\u0010w\u001a\u00020\u001c2\b\b\u0001\u0010k\u001a\u00020x2\u0014\b\u0003\u0010y\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001c0!H§@¢\u0006\u0005\b\u0095\u0001\u0010{JP\u0010\u0096\u0001\u001a\b\u0012\u0004\u0012\u00020-0\u00042\b\b\u0001\u0010w\u001a\u00020\u001c2\u0015\b\u0003\u0010\u0091\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001c0!2\u0014\b\u0003\u0010y\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001c0!H§@¢\u0006\u0006\b\u0096\u0001\u0010\u0093\u0001¨\u0006\u0097\u0001"}, d2 = {"Lcom/ugreen/net/c;", "", "Lcom/ugreen/data/BaseRequest;", "request", "Lretrofit2/Response;", "Lcom/ugreen/data/BaseResponse;", "Lcom/ugreen/data/User;", "B", "(Lcom/ugreen/data/BaseRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "R", "Q", az.aC, "Lcom/ugreen/data/SidInfo;", "d0", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/ugreen/data/EnvInfo;", "I", "Ljava/util/ArrayList;", "Lcom/ugreen/data/CountryInfo;", "Lkotlin/collections/ArrayList;", "E", "Lcom/ugreen/data/Products;", "s", "", "Lcom/ugreen/data/ProductGroupDto;", "f", "Lcom/ugreen/data/NewProductsGroup;", "z", "", "resorseId", "Lcom/ugreen/data/Resources;", "U", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "map", "Lcom/ugreen/data/OtaInfo;", "k", "(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "j0", "serialNos", "Lcom/ugreen/data/BatchResources;", "o", "serialNo", "X", "fileUrl", "Lokhttp3/ResponseBody;", "O", "Lcom/ugreen/data/PrivateKeySidInfo;", "g0", "f0", "Lcom/ugreen/data/MimiBindRequest;", LinkFormat.HOST, "(Lcom/ugreen/data/MimiBindRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "productSerialNo", "deviceMac", "Lcom/ugreen/data/MimiBindInfo;", "W", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/ugreen/data/MimiUnbindRequest;", "q", "(Lcom/ugreen/data/MimiUnbindRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/ugreen/common/aiutils/SummaryInfo;", "p", "Lcom/ugreen/common/aiutils/SummaryCreateResult;", "V", "taskId", "Lcom/ugreen/common/aiutils/SummaryResultInfo;", "H", "", "platform", "aiFunction", "Lcom/ugreen/data/AiLanguageMappingGroupData;", "h0", "(ILjava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/ugreen/data/MeetingMinutesTemplateGroupData;", az.av, "Lcom/ugreen/data/BaseUserData;", "C", "r", LinkFormat.DOMAIN, "g", "N", "b0", "i0", "T", "x", "w", "n", "j", "K", "S", "y", "F", "Y", "G", "M", "Lcom/ugreen/data/UpdateUserInfo;", "P", "(Lcom/ugreen/data/UpdateUserInfo;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/ugreen/data/MergeExpiryQueryResult;", "D", "Lcom/ugreen/data/AppVersionBean;", "a0", "fileName", "Lcom/ugreen/data/SignedUrl;", az.aE, "Lcom/ugreen/care/domain/model/file/FileUploadPreInfoRequest;", "body", "Lcom/ugreen/care/domain/model/file/FileUploadPreInfo;", "Z", "(Lcom/ugreen/care/domain/model/file/FileUploadPreInfoRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/ugreen/care/domain/model/file/MultipartUploadSignUrlBatchRequest;", "Lcom/ugreen/care/domain/model/file/FileUploadPartInfo;", "e0", "(Lcom/ugreen/care/domain/model/file/MultipartUploadSignUrlBatchRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/ugreen/care/domain/model/file/CompleteMultipartUploadRequest;", "Ljava/util/Objects;", "A", "(Lcom/ugreen/care/domain/model/file/CompleteMultipartUploadRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "url", "Lokhttp3/RequestBody;", "headers", "e", "(Ljava/lang/String;Lokhttp3/RequestBody;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "refreshToken", "Lcom/ugreen/data/RefreshTokenResult;", az.aG, "Lcom/ugreen/data/GetUserInfo;", "m", "Lcom/ugreen/data/PostSignature;", az.aH, az.aF, "successActionStatus", "policy", "contentMD5", "signature", "signatureVersion", "credential", TmpConstant.TYPE_VALUE_DATE, "key", "securityToken", "Lokhttp3/MultipartBody$Part;", "file", "l", "(Ljava/lang/String;Lokhttp3/RequestBody;Lokhttp3/RequestBody;Lokhttp3/RequestBody;Lokhttp3/RequestBody;Lokhttp3/RequestBody;Lokhttp3/RequestBody;Lokhttp3/RequestBody;Lokhttp3/RequestBody;Lokhttp3/RequestBody;Lokhttp3/MultipartBody$Part;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "queryParams", "L", "(Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "c0", "J", "b", "net_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface c {
    @POST("/app/v1/system/file/multipart/complete-shard-file")
    Object A(@Body CompleteMultipartUploadRequest completeMultipartUploadRequest, Continuation<? super Response<BaseResponse<Objects>>> continuation);

    @POST("/app/v1/user/login/mobilePasswordLogin")
    Object B(@Body BaseRequest baseRequest, Continuation<? super Response<BaseResponse<User>>> continuation);

    @POST("/app/v1/user/login/logout")
    Object C(Continuation<? super Response<BaseResponse<BaseUserData>>> continuation);

    @POST("/app/v1/user/account/merge/expiry/query")
    Object D(Continuation<? super Response<BaseResponse<MergeExpiryQueryResult>>> continuation);

    @GET("/app/v1/system/country/list")
    Object E(Continuation<? super Response<BaseResponse<ArrayList<CountryInfo>>>> continuation);

    @POST("/app/v1/user/safe/destoryUserSendCode")
    Object F(Continuation<? super Response<BaseResponse<BaseUserData>>> continuation);

    @POST("/app/v1/user/safe/revokeConsentSendCode")
    Object G(Continuation<? super Response<BaseResponse<BaseUserData>>> continuation);

    @GET("/app/v1/variety/ai-chat/summaryMinutesRecord/result")
    Object H(@Query("taskId") String str, Continuation<? super Response<BaseResponse<SummaryResultInfo>>> continuation);

    @GET("/app/v1/product/model/ugreen_home?serialNo=ugreen_home_app")
    Object I(Continuation<? super Response<BaseResponse<EnvInfo>>> continuation);

    @PUT
    Object J(@Url String str, @Body RequestBody requestBody, @HeaderMap Map<String, String> map, Continuation<? super Response<ResponseBody>> continuation);

    @POST("/app/v1/user/safe/updatePwdSendMobileCode")
    Object K(Continuation<? super Response<BaseResponse<BaseUserData>>> continuation);

    @GET
    Object L(@Url String str, @QueryMap Map<String, String> map, @HeaderMap Map<String, String> map2, Continuation<? super Response<ResponseBody>> continuation);

    @POST("/app/v1/user/safe/revokeConsent")
    Object M(@Body BaseRequest baseRequest, Continuation<? super Response<BaseResponse<BaseUserData>>> continuation);

    @POST("/app/v1/user/register/sendEmailCode")
    Object N(@Body BaseRequest baseRequest, Continuation<? super Response<BaseResponse<BaseUserData>>> continuation);

    @Streaming
    @GET
    Object O(@Url String str, Continuation<? super Response<ResponseBody>> continuation);

    @POST("/app/v1/user/updateUserInfo")
    Object P(@Body UpdateUserInfo updateUserInfo, Continuation<? super Response<BaseResponse<BaseUserData>>> continuation);

    @POST("/app/v1/user/login/emailPasswordLogin")
    Object Q(@Body BaseRequest baseRequest, Continuation<? super Response<BaseResponse<User>>> continuation);

    @POST("/app/v1/user/login/mobileCodeLogin")
    Object R(@Body BaseRequest baseRequest, Continuation<? super Response<BaseResponse<User>>> continuation);

    @POST("/app/v1/user/safe/mailUpdatePassword")
    Object S(@Body BaseRequest baseRequest, Continuation<? super Response<BaseResponse<User>>> continuation);

    @POST("/app/v1/user/safe/findPwdSendMailCode")
    Object T(@Body BaseRequest baseRequest, Continuation<? super Response<BaseResponse<BaseUserData>>> continuation);

    @GET("/app/v1/content/detail/{resorseId}")
    Object U(@Path("resorseId") String str, Continuation<? super Response<BaseResponse<Resources>>> continuation);

    @POST("/app/v1/variety/ai-chat/summaryMinutesRecord/create")
    Object V(@Body Map<String, Object> map, Continuation<? super Response<BaseResponse<SummaryCreateResult>>> continuation);

    @GET("/app/v1/variety/mimi/bind_info")
    Object W(@Query("productSerialNo") String str, @Query("deviceMac") String str2, Continuation<? super Response<BaseResponse<MimiBindInfo>>> continuation);

    @GET("/app/v1/product/model/latest_issued")
    Object X(@Query("serialNo") String str, Continuation<? super Response<BaseResponse<Resources>>> continuation);

    @POST("/app/v1/user/safe/destoryUser")
    Object Y(@Body BaseRequest baseRequest, Continuation<? super Response<BaseResponse<BaseUserData>>> continuation);

    @POST("/app/v1/system/file/upload-pre-info")
    Object Z(@Body FileUploadPreInfoRequest fileUploadPreInfoRequest, Continuation<? super Response<BaseResponse<FileUploadPreInfo>>> continuation);

    @GET("/app/v1/variety/ai/meetingMinutesTemplate/list")
    Object a(@Query("productSerialNo") String str, Continuation<? super Response<BaseResponse<List<MeetingMinutesTemplateGroupData>>>> continuation);

    @POST("/app/v1/software/version/check_upgrade")
    Object a0(@Body Map<String, Object> map, Continuation<? super Response<BaseResponse<AppVersionBean>>> continuation);

    @DELETE
    Object b(@Url String str, @QueryMap Map<String, String> map, @HeaderMap Map<String, String> map2, Continuation<? super Response<ResponseBody>> continuation);

    @POST("/app/v1/user/register/mobileRegister")
    Object b0(@Body BaseRequest baseRequest, Continuation<? super Response<BaseResponse<User>>> continuation);

    @POST("/app/v1/system/file/appLogFile/save")
    Object c(@Body Map<String, Object> map, Continuation<? super Response<BaseResponse<String>>> continuation);

    @POST
    Object c0(@Url String str, @Body RequestBody requestBody, @HeaderMap Map<String, String> map, Continuation<? super Response<ResponseBody>> continuation);

    @POST("/app/v1/user/login/emailCodeLoginSendMailCode")
    Object d(@Body BaseRequest baseRequest, Continuation<? super Response<BaseResponse<BaseUserData>>> continuation);

    @POST("/app/v1/user/security/getSidInfo")
    Object d0(Continuation<? super Response<BaseResponse<SidInfo>>> continuation);

    @PUT
    Object e(@Url String str, @Body RequestBody requestBody, @HeaderMap Map<String, String> map, Continuation<? super Response<ResponseBody>> continuation);

    @POST("/app/v1/system/file/multipart/upload-sign-url/batch")
    Object e0(@Body MultipartUploadSignUrlBatchRequest multipartUploadSignUrlBatchRequest, Continuation<? super Response<BaseResponse<List<FileUploadPartInfo>>>> continuation);

    @GET("/app/v1/product/model/list_issued/v2")
    Object f(Continuation<? super Response<BaseResponse<List<ProductGroupDto>>>> continuation);

    @POST("/app/v1/variety/sdk/sdkLicenseCode/allocationSdkLicenseCode/v2")
    Object f0(@Body Map<String, Object> map, Continuation<? super Response<BaseResponse<String>>> continuation);

    @POST("/app/v1/user/register/sendMobileCode")
    Object g(@Body BaseRequest baseRequest, Continuation<? super Response<BaseResponse<BaseUserData>>> continuation);

    @GET("/app/v1/variety/sdk/sdkLicenseCode/getPrivateKeySidInfo")
    Object g0(Continuation<? super Response<BaseResponse<PrivateKeySidInfo>>> continuation);

    @POST("/app/v1/variety/mimi/bind")
    Object h(@Body MimiBindRequest mimiBindRequest, Continuation<? super Response<BaseResponse<Object>>> continuation);

    @GET("/app/v1/variety/language-mapping/getByPlatform")
    Object h0(@Query("platform") int i3, @Query("aiFunction") Integer num, Continuation<? super Response<BaseResponse<List<AiLanguageMappingGroupData>>>> continuation);

    @POST("/app/v1/user/login/emailCodeLogin")
    Object i(@Body BaseRequest baseRequest, Continuation<? super Response<BaseResponse<User>>> continuation);

    @POST("/app/v1/user/register/emailRegister")
    Object i0(@Body BaseRequest baseRequest, Continuation<? super Response<BaseResponse<User>>> continuation);

    @POST("/app/v1/user/safe/updatePwdSendMailCode")
    Object j(Continuation<? super Response<BaseResponse<BaseUserData>>> continuation);

    @GET("/app/v1/content/detail/{resorseId}")
    Object j0(@Path("resorseId") String str, Continuation<? super Response<BaseResponse<Resources>>> continuation);

    @POST("/app/v1/software/version/check_upgrade")
    Object k(@Body Map<String, Object> map, Continuation<? super Response<BaseResponse<OtaInfo>>> continuation);

    @POST
    @Multipart
    Object l(@Url String str, @Part("success_action_status") RequestBody requestBody, @Part("policy") RequestBody requestBody2, @Part("Content-MD5") RequestBody requestBody3, @Part("x-oss-signature") RequestBody requestBody4, @Part("x-oss-signature-version") RequestBody requestBody5, @Part("x-oss-credential") RequestBody requestBody6, @Part("x-oss-date") RequestBody requestBody7, @Part("key") RequestBody requestBody8, @Part(OSSHeaders.OSS_SECURITY_TOKEN) RequestBody requestBody9, @Part MultipartBody.Part part, Continuation<? super Response<ResponseBody>> continuation);

    @POST("/app/v1/user/getUserInfo")
    Object m(Continuation<? super Response<BaseResponse<GetUserInfo>>> continuation);

    @POST("/app/v1/user/safe/mobileFindPassword")
    Object n(@Body BaseRequest baseRequest, Continuation<? super Response<BaseResponse<BaseUserData>>> continuation);

    @GET("/app/v1/content/detail/batch")
    Object o(@Query("serialNos") String str, Continuation<? super Response<BaseResponse<List<BatchResources>>>> continuation);

    @POST("/app/v1/variety/ai-chat/summaryMinutesRecord/generate")
    Object p(@Body Map<String, Object> map, Continuation<? super Response<BaseResponse<SummaryInfo>>> continuation);

    @POST("/app/v1/variety/mimi/unbind")
    Object q(@Body MimiUnbindRequest mimiUnbindRequest, Continuation<? super Response<BaseResponse<Object>>> continuation);

    @POST("/app/v1/user/login/loginSendMobileCode")
    Object r(@Body BaseRequest baseRequest, Continuation<? super Response<BaseResponse<BaseUserData>>> continuation);

    @GET("/app/v1/product/model/list_issued")
    Object s(Continuation<? super Response<BaseResponse<ArrayList<Products>>>> continuation);

    @POST("/app/v1/system/file/open/upload/post_signature")
    Object t(@Body Map<String, Object> map, Continuation<? super Response<BaseResponse<PostSignature>>> continuation);

    @GET("/app/v1/user/security/refreshToken")
    Object u(@Query("refreshToken") String str, Continuation<? super Response<BaseResponse<RefreshTokenResult>>> continuation);

    @GET("/app/v1/system/file/upload_signed_url")
    Object v(@Query("fileName") String str, Continuation<? super Response<BaseResponse<SignedUrl>>> continuation);

    @POST("/app/v1/user/safe/mailFindPassword")
    Object w(@Body BaseRequest baseRequest, Continuation<? super Response<BaseResponse<BaseUserData>>> continuation);

    @POST("/app/v1/user/safe/findPwdSendMobileCode")
    Object x(@Body BaseRequest baseRequest, Continuation<? super Response<BaseResponse<BaseUserData>>> continuation);

    @POST("/app/v1/user/safe/mobileUpdatePassword")
    Object y(@Body BaseRequest baseRequest, Continuation<? super Response<BaseResponse<User>>> continuation);

    @GET("/app/v1/product/model/list_issued_v2")
    Object z(Continuation<? super Response<BaseResponse<NewProductsGroup>>> continuation);
}
