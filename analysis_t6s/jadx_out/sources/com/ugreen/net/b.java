package com.ugreen.net;

import com.aliyun.alink.linksdk.alcs.api.utils.ErrorCode;
import com.ugreen.care.domain.model.file.CompleteMultipartUploadRequest;
import com.ugreen.care.domain.model.file.FileUploadPreInfoRequest;
import com.ugreen.care.domain.model.file.MultipartUploadSignUrlBatchRequest;
import com.ugreen.data.BaseResponse;
import com.ugreen.data.CloudUploadResult;
import com.ugreen.data.PostSignature;
import io.netty.handler.codec.http.multipart.HttpPostBodyUtil;
import io.netty.util.internal.StringUtil;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.collections.p;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.h;
import kotlin.text.q;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import retrofit2.Response;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f29384a = new b();

    public static Object B(Map map, Continuation continuation) {
        return a.f29378a.c(new ApiRequest$getOTAInfo$2(map, null), continuation);
    }

    public static Object C(ContinuationImpl continuationImpl) {
        return a.f29378a.c(new ApiRequest$getPrivateKeySidInfo$2(null), continuationImpl);
    }

    public static Object F(String str, Continuation continuation) {
        return a.f29378a.c(new ApiRequest$getProductResources$2(str, null), continuation);
    }

    public static Object G(Continuation continuation) {
        return a.f29378a.c(new ApiRequest$getProducts$2(null), continuation);
    }

    public static Object H(Map map, ContinuationImpl continuationImpl) {
        return a.f29378a.c(new ApiRequest$getSdkLicenseCode$2(map, null), continuationImpl);
    }

    public static Object I(Map map, Continuation continuation) {
        return a.f29378a.c(new ApiRequest$getSummaryMinutesRecord$2(map, null), continuation);
    }

    public static Object J(String str, Continuation continuation) {
        return a.f29378a.c(new ApiRequest$getSummaryMinutesResult$2(str, null), continuation);
    }

    public static Object K(Continuation continuation) {
        return a.f29378a.c(new ApiRequest$getUploadUrl$2(null, null), continuation);
    }

    public static Object L(Continuation continuation) {
        return a.f29378a.c(new ApiRequest$getUserInfo$2(null), continuation);
    }

    public static Object U(ContinuationImpl continuationImpl) {
        return a.f29378a.c(new ApiRequest$queryMergeExpiry$2(null), continuationImpl);
    }

    public static Object V(String str, SuspendLambda suspendLambda) {
        return a.f29378a.c(new ApiRequest$refreshToken$2(str, null), suspendLambda);
    }

    public static Object Z(Continuation continuation) {
        return a.f29378a.c(new ApiRequest$revokeConsentSendCode$2(null), continuation);
    }

    public static CloudUploadResult b0(Response response) {
        String string;
        String string2;
        boolean zIsSuccessful = response.isSuccessful();
        int iCode = response.code();
        String str = response.headers().get("ETag");
        if (str == null && (str = response.headers().get("eTag")) == null) {
            str = response.headers().get("etag");
        }
        if (str == null || (string2 = q.l1(str).toString()) == null) {
            string = null;
        } else {
            int i3 = 0;
            char[] cArr = {StringUtil.DOUBLE_QUOTE};
            int length = string2.length() - 1;
            boolean z10 = false;
            while (i3 <= length) {
                boolean zD0 = p.d0(cArr, string2.charAt(!z10 ? i3 : length));
                if (z10) {
                    if (!zD0) {
                        break;
                    }
                    length--;
                } else if (zD0) {
                    i3++;
                } else {
                    z10 = true;
                }
            }
            string = string2.subSequence(i3, length + 1).toString();
        }
        if (string == null) {
            string = "";
        }
        return new CloudUploadResult(zIsSuccessful, iCode, string);
    }

    public static Object d0(Continuation continuation) {
        return a.f29378a.c(new ApiRequest$updatePwdSendMailCode$2(null), continuation);
    }

    public static Object e(String str, Continuation continuation) {
        return a.f29378a.c(new ApiRequest$batchProductResources$2(str, null), continuation);
    }

    public static Object e0(Continuation continuation) {
        return a.f29378a.c(new ApiRequest$updatePwdSendMobileCode$2(null), continuation);
    }

    public static Object h(LinkedHashMap linkedHashMap, Continuation continuation) {
        return a.f29378a.c(new ApiRequest$createSummaryMinutesRecord$2(linkedHashMap, null), continuation);
    }

    public static Object j(Continuation continuation) {
        return a.f29378a.c(new ApiRequest$destoryUserSendCode$2(null), continuation);
    }

    public static Object j0(Continuation continuation) {
        return a.f29378a.c(new ApiRequest$userLogout$2(null), continuation);
    }

    public static Object k0(Map map, ContinuationImpl continuationImpl) {
        return a.f29378a.c(new ApiRequest$versionCheckUpgrade$2(map, null), continuationImpl);
    }

    public static Object q(int i3, Integer num, Continuation continuation) {
        return a.f29378a.c(new ApiRequest$getAiLanguageMappings$2(i3, num, null), continuation);
    }

    public static Object r(String str, ContinuationImpl continuationImpl) {
        return a.f29378a.c(new ApiRequest$getBanner$2(str, null), continuationImpl);
    }

    public static Object s(Continuation continuation) {
        return a.f29378a.c(new ApiRequest$getCountryList$2(null), continuation);
    }

    public static Object t(ContinuationImpl continuationImpl) {
        return a.f29378a.c(new ApiRequest$getEnvInfo$2(null), continuationImpl);
    }

    public static Object w(String str, Continuation continuation) {
        return a.f29378a.c(new ApiRequest$getIntor$2(str, null), continuation);
    }

    public static Object x(String str, Continuation continuation) {
        return a.f29378a.c(new ApiRequest$getMeetingMinutesTemplates$2(str, null), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object A(ContinuationImpl continuationImpl) {
        ApiRequest$getNewProductGroups$1 apiRequest$getNewProductGroups$1;
        if (continuationImpl instanceof ApiRequest$getNewProductGroups$1) {
            apiRequest$getNewProductGroups$1 = (ApiRequest$getNewProductGroups$1) continuationImpl;
            int i3 = apiRequest$getNewProductGroups$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                apiRequest$getNewProductGroups$1.label = i3 - Integer.MIN_VALUE;
            } else {
                apiRequest$getNewProductGroups$1 = new ApiRequest$getNewProductGroups$1(this, continuationImpl);
            }
        } else {
            apiRequest$getNewProductGroups$1 = new ApiRequest$getNewProductGroups$1(this, continuationImpl);
        }
        Object obj = apiRequest$getNewProductGroups$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = apiRequest$getNewProductGroups$1.label;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            return ((Result) obj).getValue();
        }
        kotlin.f.b(obj);
        ApiRequest$getNewProductGroups$2 apiRequest$getNewProductGroups$2 = new ApiRequest$getNewProductGroups$2(null);
        apiRequest$getNewProductGroups$1.label = 1;
        Object objB = a.f29378a.b(apiRequest$getNewProductGroups$2, apiRequest$getNewProductGroups$1);
        return objB == coroutineSingletons ? coroutineSingletons : objB;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object D(ContinuationImpl continuationImpl) {
        ApiRequest$getProductGroups$1 apiRequest$getProductGroups$1;
        if (continuationImpl instanceof ApiRequest$getProductGroups$1) {
            apiRequest$getProductGroups$1 = (ApiRequest$getProductGroups$1) continuationImpl;
            int i3 = apiRequest$getProductGroups$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                apiRequest$getProductGroups$1.label = i3 - Integer.MIN_VALUE;
            } else {
                apiRequest$getProductGroups$1 = new ApiRequest$getProductGroups$1(this, continuationImpl);
            }
        } else {
            apiRequest$getProductGroups$1 = new ApiRequest$getProductGroups$1(this, continuationImpl);
        }
        Object obj = apiRequest$getProductGroups$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = apiRequest$getProductGroups$1.label;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            return ((Result) obj).getValue();
        }
        kotlin.f.b(obj);
        ApiRequest$getProductGroups$2 apiRequest$getProductGroups$2 = new ApiRequest$getProductGroups$2(null);
        apiRequest$getProductGroups$1.label = 1;
        Object objB = a.f29378a.b(apiRequest$getProductGroups$2, apiRequest$getProductGroups$1);
        return objB == coroutineSingletons ? coroutineSingletons : objB;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object E(ContinuationImpl continuationImpl) {
        ApiRequest$getProductList$1 apiRequest$getProductList$1;
        if (continuationImpl instanceof ApiRequest$getProductList$1) {
            apiRequest$getProductList$1 = (ApiRequest$getProductList$1) continuationImpl;
            int i3 = apiRequest$getProductList$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                apiRequest$getProductList$1.label = i3 - Integer.MIN_VALUE;
            } else {
                apiRequest$getProductList$1 = new ApiRequest$getProductList$1(this, continuationImpl);
            }
        } else {
            apiRequest$getProductList$1 = new ApiRequest$getProductList$1(this, continuationImpl);
        }
        Object obj = apiRequest$getProductList$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = apiRequest$getProductList$1.label;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            return ((Result) obj).getValue();
        }
        kotlin.f.b(obj);
        ApiRequest$getProductList$2 apiRequest$getProductList$2 = new ApiRequest$getProductList$2(null);
        apiRequest$getProductList$1.label = 1;
        Object objB = a.f29378a.b(apiRequest$getProductList$2, apiRequest$getProductList$1);
        return objB == coroutineSingletons ? coroutineSingletons : objB;
    }

    public final Object M(Map map, Continuation continuation) {
        return c(map, new ApiRequest$loginSendMobileCode$2(null), continuation);
    }

    public final Object N(Map map, Continuation continuation) {
        return c(map, new ApiRequest$mailFindPassword$2(null), continuation);
    }

    public final Object O(Map map, Continuation continuation) {
        return c(map, new ApiRequest$mailUpdatePassword$2(null), continuation);
    }

    public final Object P(Map map, Continuation continuation) {
        return c(map, new ApiRequest$mobileCodeLogin$2(null), continuation);
    }

    public final Object Q(Map map, Continuation continuation) {
        return c(map, new ApiRequest$mobileFindPassword$2(null), continuation);
    }

    public final Object R(Map map, Continuation continuation) {
        return c(map, new ApiRequest$mobilePasswordLogin$2(null), continuation);
    }

    public final Object S(Map map, Continuation continuation) {
        return c(map, new ApiRequest$mobileRegister$2(null), continuation);
    }

    public final Object T(Map map, Continuation continuation) {
        return c(map, new ApiRequest$mobileUpdatePassword$2(null), continuation);
    }

    public final Object W(Map map, Continuation continuation) {
        return c(map, new ApiRequest$registerSendEmailCode$2(null), continuation);
    }

    public final Object X(Map map, Continuation continuation) {
        return c(map, new ApiRequest$registerSendMobileCode$2(null), continuation);
    }

    public final Object Y(Map map, Continuation continuation) {
        return c(map, new ApiRequest$revokeConsent$2(null), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.ugreen.net.d
    public final Object a(ContinuationImpl continuationImpl) {
        ApiRequest$fetchPublicKey$1 apiRequest$fetchPublicKey$1;
        if (continuationImpl instanceof ApiRequest$fetchPublicKey$1) {
            apiRequest$fetchPublicKey$1 = (ApiRequest$fetchPublicKey$1) continuationImpl;
            int i3 = apiRequest$fetchPublicKey$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                apiRequest$fetchPublicKey$1.label = i3 - Integer.MIN_VALUE;
            } else {
                apiRequest$fetchPublicKey$1 = new ApiRequest$fetchPublicKey$1(this, continuationImpl);
            }
        } else {
            apiRequest$fetchPublicKey$1 = new ApiRequest$fetchPublicKey$1(this, continuationImpl);
        }
        Object objD0 = apiRequest$fetchPublicKey$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = apiRequest$fetchPublicKey$1.label;
        if (i10 == 0) {
            kotlin.f.b(objD0);
            c cVar = a.f29379b;
            if (cVar == null) {
                h.n("apiService");
                throw null;
            }
            apiRequest$fetchPublicKey$1.label = 1;
            objD0 = cVar.d0(apiRequest$fetchPublicKey$1);
            if (objD0 == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(objD0);
        }
        Response response = (Response) objD0;
        if (!response.isSuccessful() || response.body() == null) {
            return null;
        }
        return (BaseResponse) response.body();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a0(Map map, ContinuationImpl continuationImpl) {
        ApiRequest$saveLogInfo$1 apiRequest$saveLogInfo$1;
        if (continuationImpl instanceof ApiRequest$saveLogInfo$1) {
            apiRequest$saveLogInfo$1 = (ApiRequest$saveLogInfo$1) continuationImpl;
            int i3 = apiRequest$saveLogInfo$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                apiRequest$saveLogInfo$1.label = i3 - Integer.MIN_VALUE;
            } else {
                apiRequest$saveLogInfo$1 = new ApiRequest$saveLogInfo$1(this, continuationImpl);
            }
        } else {
            apiRequest$saveLogInfo$1 = new ApiRequest$saveLogInfo$1(this, continuationImpl);
        }
        Object obj = apiRequest$saveLogInfo$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = apiRequest$saveLogInfo$1.label;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            return ((Result) obj).getValue();
        }
        kotlin.f.b(obj);
        ApiRequest$saveLogInfo$2 apiRequest$saveLogInfo$2 = new ApiRequest$saveLogInfo$2(map, null);
        apiRequest$saveLogInfo$1.label = 1;
        Object objB = a.f29378a.b(apiRequest$saveLogInfo$2, apiRequest$saveLogInfo$1);
        return objB == coroutineSingletons ? coroutineSingletons : objB;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c0(String str, String str2, ContinuationImpl continuationImpl) {
        ApiRequest$unbindMimiDevice$1 apiRequest$unbindMimiDevice$1;
        if (continuationImpl instanceof ApiRequest$unbindMimiDevice$1) {
            apiRequest$unbindMimiDevice$1 = (ApiRequest$unbindMimiDevice$1) continuationImpl;
            int i3 = apiRequest$unbindMimiDevice$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                apiRequest$unbindMimiDevice$1.label = i3 - Integer.MIN_VALUE;
            } else {
                apiRequest$unbindMimiDevice$1 = new ApiRequest$unbindMimiDevice$1(this, continuationImpl);
            }
        } else {
            apiRequest$unbindMimiDevice$1 = new ApiRequest$unbindMimiDevice$1(this, continuationImpl);
        }
        Object obj = apiRequest$unbindMimiDevice$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = apiRequest$unbindMimiDevice$1.label;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            return ((Result) obj).getValue();
        }
        kotlin.f.b(obj);
        if (q.N0(str)) {
            throw new IllegalArgumentException("Mimi productSerialNo must not be blank");
        }
        if (q.N0(str2)) {
            throw new IllegalArgumentException("Mimi deviceMac must not be blank");
        }
        ApiRequest$unbindMimiDevice$4 apiRequest$unbindMimiDevice$4 = new ApiRequest$unbindMimiDevice$4(str, str2, null);
        apiRequest$unbindMimiDevice$1.label = 1;
        Object objB = a.f29378a.b(apiRequest$unbindMimiDevice$4, apiRequest$unbindMimiDevice$1);
        return objB == coroutineSingletons ? coroutineSingletons : objB;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object f(String str, String str2, String str3, ContinuationImpl continuationImpl) {
        ApiRequest$bindMimiAnonymousId$1 apiRequest$bindMimiAnonymousId$1;
        if (continuationImpl instanceof ApiRequest$bindMimiAnonymousId$1) {
            apiRequest$bindMimiAnonymousId$1 = (ApiRequest$bindMimiAnonymousId$1) continuationImpl;
            int i3 = apiRequest$bindMimiAnonymousId$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                apiRequest$bindMimiAnonymousId$1.label = i3 - Integer.MIN_VALUE;
            } else {
                apiRequest$bindMimiAnonymousId$1 = new ApiRequest$bindMimiAnonymousId$1(this, continuationImpl);
            }
        } else {
            apiRequest$bindMimiAnonymousId$1 = new ApiRequest$bindMimiAnonymousId$1(this, continuationImpl);
        }
        Object obj = apiRequest$bindMimiAnonymousId$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = apiRequest$bindMimiAnonymousId$1.label;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            return ((Result) obj).getValue();
        }
        kotlin.f.b(obj);
        if (q.N0(str)) {
            throw new IllegalArgumentException("Mimi productSerialNo must not be blank");
        }
        if (q.N0(str2)) {
            throw new IllegalArgumentException("Mimi deviceMac must not be blank");
        }
        if (q.N0(str3)) {
            throw new IllegalArgumentException("Mimi anonymousId must not be blank");
        }
        ApiRequest$bindMimiAnonymousId$5 apiRequest$bindMimiAnonymousId$5 = new ApiRequest$bindMimiAnonymousId$5(str, str2, str3, null);
        apiRequest$bindMimiAnonymousId$1.label = 1;
        Object objB = a.f29378a.b(apiRequest$bindMimiAnonymousId$5, apiRequest$bindMimiAnonymousId$1);
        return objB == coroutineSingletons ? coroutineSingletons : objB;
    }

    public final Object f0(Map map, Continuation continuation) {
        return c(map, new ApiRequest$updateUserInfo$2(map, null), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object g(CompleteMultipartUploadRequest completeMultipartUploadRequest, ContinuationImpl continuationImpl) {
        ApiRequest$completeMultipartUpload$1 apiRequest$completeMultipartUpload$1;
        if (continuationImpl instanceof ApiRequest$completeMultipartUpload$1) {
            apiRequest$completeMultipartUpload$1 = (ApiRequest$completeMultipartUpload$1) continuationImpl;
            int i3 = apiRequest$completeMultipartUpload$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                apiRequest$completeMultipartUpload$1.label = i3 - Integer.MIN_VALUE;
            } else {
                apiRequest$completeMultipartUpload$1 = new ApiRequest$completeMultipartUpload$1(this, continuationImpl);
            }
        } else {
            apiRequest$completeMultipartUpload$1 = new ApiRequest$completeMultipartUpload$1(this, continuationImpl);
        }
        Object obj = apiRequest$completeMultipartUpload$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = apiRequest$completeMultipartUpload$1.label;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            return ((Result) obj).getValue();
        }
        kotlin.f.b(obj);
        ApiRequest$completeMultipartUpload$2 apiRequest$completeMultipartUpload$2 = new ApiRequest$completeMultipartUpload$2(completeMultipartUploadRequest, null);
        apiRequest$completeMultipartUpload$1.label = 1;
        Object objB = a.f29378a.b(apiRequest$completeMultipartUpload$2, apiRequest$completeMultipartUpload$1);
        return objB == coroutineSingletons ? coroutineSingletons : objB;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object g0(byte[] bArr, String str, String str2, LinkedHashMap linkedHashMap, ContinuationImpl continuationImpl) {
        ApiRequest$uploadCloudBytes$1 apiRequest$uploadCloudBytes$1;
        b bVar;
        if (continuationImpl instanceof ApiRequest$uploadCloudBytes$1) {
            apiRequest$uploadCloudBytes$1 = (ApiRequest$uploadCloudBytes$1) continuationImpl;
            int i3 = apiRequest$uploadCloudBytes$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                apiRequest$uploadCloudBytes$1.label = i3 - Integer.MIN_VALUE;
            } else {
                apiRequest$uploadCloudBytes$1 = new ApiRequest$uploadCloudBytes$1(this, continuationImpl);
            }
        } else {
            apiRequest$uploadCloudBytes$1 = new ApiRequest$uploadCloudBytes$1(this, continuationImpl);
        }
        Object objE = apiRequest$uploadCloudBytes$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = apiRequest$uploadCloudBytes$1.label;
        if (i10 == 0) {
            kotlin.f.b(objE);
            RequestBody requestBodyCreate$default = RequestBody.Companion.create$default(RequestBody.INSTANCE, bArr, MediaType.INSTANCE.parse(str2), 0, 0, 6, (Object) null);
            c cVar = a.f29379b;
            if (cVar == null) {
                h.n("apiService");
                throw null;
            }
            apiRequest$uploadCloudBytes$1.L$0 = this;
            apiRequest$uploadCloudBytes$1.label = 1;
            objE = cVar.e(str, requestBodyCreate$default, linkedHashMap, apiRequest$uploadCloudBytes$1);
            if (objE == coroutineSingletons) {
                return coroutineSingletons;
            }
            bVar = this;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            bVar = (b) apiRequest$uploadCloudBytes$1.L$0;
            kotlin.f.b(objE);
        }
        bVar.getClass();
        return b0((Response) objE);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object h0(File file, String str, String str2, LinkedHashMap linkedHashMap, ContinuationImpl continuationImpl) {
        ApiRequest$uploadCloudFile$1 apiRequest$uploadCloudFile$1;
        b bVar;
        if (continuationImpl instanceof ApiRequest$uploadCloudFile$1) {
            apiRequest$uploadCloudFile$1 = (ApiRequest$uploadCloudFile$1) continuationImpl;
            int i3 = apiRequest$uploadCloudFile$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                apiRequest$uploadCloudFile$1.label = i3 - Integer.MIN_VALUE;
            } else {
                apiRequest$uploadCloudFile$1 = new ApiRequest$uploadCloudFile$1(this, continuationImpl);
            }
        } else {
            apiRequest$uploadCloudFile$1 = new ApiRequest$uploadCloudFile$1(this, continuationImpl);
        }
        Object objE = apiRequest$uploadCloudFile$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = apiRequest$uploadCloudFile$1.label;
        if (i10 == 0) {
            kotlin.f.b(objE);
            RequestBody requestBodyCreate = RequestBody.INSTANCE.create(file, MediaType.INSTANCE.parse(str2));
            c cVar = a.f29379b;
            if (cVar == null) {
                h.n("apiService");
                throw null;
            }
            apiRequest$uploadCloudFile$1.L$0 = this;
            apiRequest$uploadCloudFile$1.label = 1;
            objE = cVar.e(str, requestBodyCreate, linkedHashMap, apiRequest$uploadCloudFile$1);
            if (objE == coroutineSingletons) {
                return coroutineSingletons;
            }
            bVar = this;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            bVar = (b) apiRequest$uploadCloudFile$1.L$0;
            kotlin.f.b(objE);
        }
        bVar.getClass();
        return b0((Response) objE);
    }

    public final Object i(Map map, Continuation continuation) {
        return c(map, new ApiRequest$destoryUser$2(null), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object i0(File file, PostSignature postSignature, String str, ContinuationImpl continuationImpl) {
        ApiRequest$uploadToOSS$1 apiRequest$uploadToOSS$1;
        PostSignature postSignature2;
        String strString;
        if (continuationImpl instanceof ApiRequest$uploadToOSS$1) {
            apiRequest$uploadToOSS$1 = (ApiRequest$uploadToOSS$1) continuationImpl;
            int i3 = apiRequest$uploadToOSS$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                apiRequest$uploadToOSS$1.label = i3 - Integer.MIN_VALUE;
            } else {
                apiRequest$uploadToOSS$1 = new ApiRequest$uploadToOSS$1(this, continuationImpl);
            }
        } else {
            apiRequest$uploadToOSS$1 = new ApiRequest$uploadToOSS$1(this, continuationImpl);
        }
        Object objL = apiRequest$uploadToOSS$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = apiRequest$uploadToOSS$1.label;
        try {
            if (i10 == 0) {
                kotlin.f.b(objL);
                String host = postSignature.getHost();
                if (host != null && host.length() != 0) {
                    String fileKey = postSignature.getFileKey();
                    if (fileKey != null && fileKey.length() != 0) {
                        MediaType.Companion companion = MediaType.INSTANCE;
                        MediaType mediaType = companion.get(HttpPostBodyUtil.DEFAULT_TEXT_CONTENT_TYPE);
                        RequestBody.Companion companion2 = RequestBody.INSTANCE;
                        RequestBody requestBodyCreate = companion2.create(ErrorCode.UNKNOWN_SUCCESS_CODE, mediaType);
                        RequestBody requestBodyCreate2 = companion2.create(postSignature.getPolicy(), mediaType);
                        RequestBody requestBodyCreate3 = companion2.create(str, mediaType);
                        RequestBody requestBodyCreate4 = companion2.create(postSignature.getSignature(), mediaType);
                        RequestBody requestBodyCreate5 = companion2.create("OSS4-HMAC-SHA256", mediaType);
                        RequestBody requestBodyCreate6 = companion2.create(postSignature.getOssCredential(), mediaType);
                        RequestBody requestBodyCreate7 = companion2.create(postSignature.getOssDate(), mediaType);
                        RequestBody requestBodyCreate8 = companion2.create(postSignature.getFileKey(), mediaType);
                        RequestBody requestBodyCreate9 = companion2.create(postSignature.getSecurityToken(), mediaType);
                        MultipartBody.Part partCreateFormData = MultipartBody.Part.INSTANCE.createFormData("file", file.getName(), companion2.create(file, companion.get("application/zip")));
                        c cVar = a.f29379b;
                        if (cVar == null) {
                            h.n("apiService");
                            throw null;
                        }
                        String host2 = postSignature.getHost();
                        apiRequest$uploadToOSS$1.L$0 = postSignature;
                        apiRequest$uploadToOSS$1.label = 1;
                        objL = cVar.l(host2, requestBodyCreate, requestBodyCreate2, requestBodyCreate3, requestBodyCreate4, requestBodyCreate5, requestBodyCreate6, requestBodyCreate7, requestBodyCreate8, requestBodyCreate9, partCreateFormData, apiRequest$uploadToOSS$1);
                        if (objL == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        postSignature2 = postSignature;
                    }
                    return Result.m708constructorimpl(kotlin.f.a(new IllegalArgumentException("fileKey 不能为空")));
                }
                return Result.m708constructorimpl(kotlin.f.a(new IllegalArgumentException("OSS host 不能为空")));
            }
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            postSignature2 = (PostSignature) apiRequest$uploadToOSS$1.L$0;
            kotlin.f.b(objL);
            Response response = (Response) objL;
            if (response.isSuccessful()) {
                return Result.m708constructorimpl(postSignature2.getFileKey());
            }
            ResponseBody responseBodyErrorBody = response.errorBody();
            if (responseBodyErrorBody == null || (strString = responseBodyErrorBody.string()) == null) {
                strString = "未知错误";
            }
            return Result.m708constructorimpl(kotlin.f.a(new RuntimeException("文件上传失败: " + response.code() + " - " + strString)));
        } catch (Exception e10) {
            return Result.m708constructorimpl(kotlin.f.a(e10));
        }
    }

    public final Object k(Map map, Continuation continuation) {
        return c(map, new ApiRequest$emailCodeLogin$2(null), continuation);
    }

    public final Object l(Map map, Continuation continuation) {
        return c(map, new ApiRequest$emailCodeLoginSendMailCode$2(null), continuation);
    }

    public final Object m(Map map, Continuation continuation) {
        return c(map, new ApiRequest$emailPasswordLogin$2(null), continuation);
    }

    public final Object n(Map map, Continuation continuation) {
        return c(map, new ApiRequest$emailRegister$2(null), continuation);
    }

    public final Object o(Map map, Continuation continuation) {
        return c(map, new ApiRequest$findPwdSendMailCode$2(null), continuation);
    }

    public final Object p(Map map, Continuation continuation) {
        return c(map, new ApiRequest$findPwdSendMobileCode$2(null), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object u(ContinuationImpl continuationImpl) {
        ApiRequest$getEnvList$1 apiRequest$getEnvList$1;
        if (continuationImpl instanceof ApiRequest$getEnvList$1) {
            apiRequest$getEnvList$1 = (ApiRequest$getEnvList$1) continuationImpl;
            int i3 = apiRequest$getEnvList$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                apiRequest$getEnvList$1.label = i3 - Integer.MIN_VALUE;
            } else {
                apiRequest$getEnvList$1 = new ApiRequest$getEnvList$1(this, continuationImpl);
            }
        } else {
            apiRequest$getEnvList$1 = new ApiRequest$getEnvList$1(this, continuationImpl);
        }
        Object obj = apiRequest$getEnvList$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = apiRequest$getEnvList$1.label;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            return ((Result) obj).getValue();
        }
        kotlin.f.b(obj);
        ApiRequest$getEnvList$2 apiRequest$getEnvList$2 = new ApiRequest$getEnvList$2(null);
        apiRequest$getEnvList$1.label = 1;
        Object objB = a.f29378a.b(apiRequest$getEnvList$2, apiRequest$getEnvList$1);
        return objB == coroutineSingletons ? coroutineSingletons : objB;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object v(FileUploadPreInfoRequest fileUploadPreInfoRequest, ContinuationImpl continuationImpl) {
        ApiRequest$getFileUploadPreInfo$1 apiRequest$getFileUploadPreInfo$1;
        if (continuationImpl instanceof ApiRequest$getFileUploadPreInfo$1) {
            apiRequest$getFileUploadPreInfo$1 = (ApiRequest$getFileUploadPreInfo$1) continuationImpl;
            int i3 = apiRequest$getFileUploadPreInfo$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                apiRequest$getFileUploadPreInfo$1.label = i3 - Integer.MIN_VALUE;
            } else {
                apiRequest$getFileUploadPreInfo$1 = new ApiRequest$getFileUploadPreInfo$1(this, continuationImpl);
            }
        } else {
            apiRequest$getFileUploadPreInfo$1 = new ApiRequest$getFileUploadPreInfo$1(this, continuationImpl);
        }
        Object obj = apiRequest$getFileUploadPreInfo$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = apiRequest$getFileUploadPreInfo$1.label;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            return ((Result) obj).getValue();
        }
        kotlin.f.b(obj);
        ApiRequest$getFileUploadPreInfo$2 apiRequest$getFileUploadPreInfo$2 = new ApiRequest$getFileUploadPreInfo$2(fileUploadPreInfoRequest, null);
        apiRequest$getFileUploadPreInfo$1.label = 1;
        Object objB = a.f29378a.b(apiRequest$getFileUploadPreInfo$2, apiRequest$getFileUploadPreInfo$1);
        return objB == coroutineSingletons ? coroutineSingletons : objB;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object y(String str, String str2, ContinuationImpl continuationImpl) {
        ApiRequest$getMimiBindInfo$1 apiRequest$getMimiBindInfo$1;
        if (continuationImpl instanceof ApiRequest$getMimiBindInfo$1) {
            apiRequest$getMimiBindInfo$1 = (ApiRequest$getMimiBindInfo$1) continuationImpl;
            int i3 = apiRequest$getMimiBindInfo$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                apiRequest$getMimiBindInfo$1.label = i3 - Integer.MIN_VALUE;
            } else {
                apiRequest$getMimiBindInfo$1 = new ApiRequest$getMimiBindInfo$1(this, continuationImpl);
            }
        } else {
            apiRequest$getMimiBindInfo$1 = new ApiRequest$getMimiBindInfo$1(this, continuationImpl);
        }
        Object obj = apiRequest$getMimiBindInfo$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = apiRequest$getMimiBindInfo$1.label;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            return ((Result) obj).getValue();
        }
        kotlin.f.b(obj);
        if (q.N0(str)) {
            throw new IllegalArgumentException("Mimi productSerialNo must not be blank");
        }
        if (q.N0(str2)) {
            throw new IllegalArgumentException("Mimi deviceMac must not be blank");
        }
        ApiRequest$getMimiBindInfo$4 apiRequest$getMimiBindInfo$4 = new ApiRequest$getMimiBindInfo$4(str, str2, null);
        apiRequest$getMimiBindInfo$1.label = 1;
        Object objB = a.f29378a.b(apiRequest$getMimiBindInfo$4, apiRequest$getMimiBindInfo$1);
        return objB == coroutineSingletons ? coroutineSingletons : objB;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object z(MultipartUploadSignUrlBatchRequest multipartUploadSignUrlBatchRequest, ContinuationImpl continuationImpl) {
        ApiRequest$getMultipartUploadSignUrls$1 apiRequest$getMultipartUploadSignUrls$1;
        if (continuationImpl instanceof ApiRequest$getMultipartUploadSignUrls$1) {
            apiRequest$getMultipartUploadSignUrls$1 = (ApiRequest$getMultipartUploadSignUrls$1) continuationImpl;
            int i3 = apiRequest$getMultipartUploadSignUrls$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                apiRequest$getMultipartUploadSignUrls$1.label = i3 - Integer.MIN_VALUE;
            } else {
                apiRequest$getMultipartUploadSignUrls$1 = new ApiRequest$getMultipartUploadSignUrls$1(this, continuationImpl);
            }
        } else {
            apiRequest$getMultipartUploadSignUrls$1 = new ApiRequest$getMultipartUploadSignUrls$1(this, continuationImpl);
        }
        Object obj = apiRequest$getMultipartUploadSignUrls$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = apiRequest$getMultipartUploadSignUrls$1.label;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            return ((Result) obj).getValue();
        }
        kotlin.f.b(obj);
        ApiRequest$getMultipartUploadSignUrls$2 apiRequest$getMultipartUploadSignUrls$2 = new ApiRequest$getMultipartUploadSignUrls$2(multipartUploadSignUrlBatchRequest, null);
        apiRequest$getMultipartUploadSignUrls$1.label = 1;
        Object objB = a.f29378a.b(apiRequest$getMultipartUploadSignUrls$2, apiRequest$getMultipartUploadSignUrls$1);
        return objB == coroutineSingletons ? coroutineSingletons : objB;
    }
}
