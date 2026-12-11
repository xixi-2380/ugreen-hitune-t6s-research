package com.ugreen.net;

import android.util.Base64;
import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import com.google.gson.Gson;
import com.ugreen.data.BaseRequest;
import com.ugreen.data.BaseResponse;
import com.ugreen.data.SidInfo;
import java.security.KeyFactory;
import java.security.PublicKey;
import java.security.spec.X509EncodedKeySpec;
import java.util.Map;
import javax.crypto.Cipher;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.h;
import kotlin.text.x;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class d {
    public static PublicKey b(String str) {
        try {
            return KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode(x.s0(x.s0(x.s0(x.s0(str, "-----BEGIN PUBLIC KEY-----", ""), "-----END PUBLIC KEY-----", ""), ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE, ""), "\r", ""), 0)));
        } catch (Exception unused) {
            return null;
        }
    }

    public abstract Object a(ContinuationImpl continuationImpl);

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0065, code lost:
    
        if (r8 == r1) goto L31;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(java.util.Map r6, kotlin.jvm.functions.Function2 r7, kotlin.coroutines.Continuation r8) throws java.lang.Exception {
        /*
            r5 = this;
            boolean r0 = r8 instanceof com.ugreen.net.BaseApiRequestHandler$safeNetworkCall$1
            if (r0 == 0) goto L13
            r0 = r8
            com.ugreen.net.BaseApiRequestHandler$safeNetworkCall$1 r0 = (com.ugreen.net.BaseApiRequestHandler$safeNetworkCall$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.ugreen.net.BaseApiRequestHandler$safeNetworkCall$1 r0 = new com.ugreen.net.BaseApiRequestHandler$safeNetworkCall$1
            r0.<init>(r5, r8)
        L18:
            java.lang.Object r8 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3d
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            kotlin.f.b(r8)     // Catch: java.lang.Exception -> L2a
            goto L68
        L2a:
            r6 = move-exception
            goto L6b
        L2c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L34:
            java.lang.Object r6 = r0.L$0
            r7 = r6
            kotlin.jvm.functions.Function2 r7 = (kotlin.jvm.functions.Function2) r7
            kotlin.f.b(r8)     // Catch: java.lang.Exception -> L2a
            goto L4b
        L3d:
            kotlin.f.b(r8)
            r0.L$0 = r7     // Catch: java.lang.Exception -> L2a
            r0.label = r4     // Catch: java.lang.Exception -> L2a
            java.lang.Object r8 = r5.d(r6, r0)     // Catch: java.lang.Exception -> L2a
            if (r8 != r1) goto L4b
            goto L67
        L4b:
            com.ugreen.data.BaseRequest r8 = (com.ugreen.data.BaseRequest) r8     // Catch: java.lang.Exception -> L2a
            if (r8 != 0) goto L5c
            com.ugreen.data.HttpResult$Error r6 = new com.ugreen.data.HttpResult$Error     // Catch: java.lang.Exception -> L2a
            java.lang.Exception r7 = new java.lang.Exception     // Catch: java.lang.Exception -> L2a
            java.lang.String r8 = "Error: sidInfo is null"
            r7.<init>(r8)     // Catch: java.lang.Exception -> L2a
            r6.<init>(r7)     // Catch: java.lang.Exception -> L2a
            return r6
        L5c:
            r6 = 0
            r0.L$0 = r6     // Catch: java.lang.Exception -> L2a
            r0.label = r3     // Catch: java.lang.Exception -> L2a
            java.lang.Object r8 = r7.invoke(r8, r0)     // Catch: java.lang.Exception -> L2a
            if (r8 != r1) goto L68
        L67:
            return r1
        L68:
            com.ugreen.data.HttpResult r8 = (com.ugreen.data.HttpResult) r8     // Catch: java.lang.Exception -> L2a
            return r8
        L6b:
            boolean r7 = r6 instanceof java.util.concurrent.CancellationException
            if (r7 != 0) goto L78
            r6.printStackTrace()
            com.ugreen.data.HttpResult$Error r7 = new com.ugreen.data.HttpResult$Error
            r7.<init>(r6)
            return r7
        L78:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ugreen.net.d.c(java.util.Map, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(Map map, ContinuationImpl continuationImpl) {
        BaseApiRequestHandler$setRequestData$1 baseApiRequestHandler$setRequestData$1;
        if (continuationImpl instanceof BaseApiRequestHandler$setRequestData$1) {
            baseApiRequestHandler$setRequestData$1 = (BaseApiRequestHandler$setRequestData$1) continuationImpl;
            int i3 = baseApiRequestHandler$setRequestData$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                baseApiRequestHandler$setRequestData$1.label = i3 - Integer.MIN_VALUE;
            } else {
                baseApiRequestHandler$setRequestData$1 = new BaseApiRequestHandler$setRequestData$1(this, continuationImpl);
            }
        } else {
            baseApiRequestHandler$setRequestData$1 = new BaseApiRequestHandler$setRequestData$1(this, continuationImpl);
        }
        Object objA = baseApiRequestHandler$setRequestData$1.result;
        Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = baseApiRequestHandler$setRequestData$1.label;
        if (i10 == 0) {
            kotlin.f.b(objA);
            baseApiRequestHandler$setRequestData$1.L$0 = map;
            baseApiRequestHandler$setRequestData$1.label = 1;
            objA = a(baseApiRequestHandler$setRequestData$1);
            if (objA == obj) {
                return obj;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            map = (Map) baseApiRequestHandler$setRequestData$1.L$0;
            kotlin.f.b(objA);
        }
        BaseResponse baseResponse = (BaseResponse) objA;
        String strEncodeToString = null;
        if (baseResponse == null) {
            return null;
        }
        String json = new Gson().toJson(map);
        SidInfo sidInfo = (SidInfo) baseResponse.getData();
        String strValueOf = String.valueOf(sidInfo != null ? sidInfo.getSid() : null);
        h.d(json);
        SidInfo sidInfo2 = (SidInfo) baseResponse.getData();
        try {
            PublicKey publicKeyB = b(String.valueOf(sidInfo2 != null ? sidInfo2.getPublicKey() : null));
            Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
            cipher.init(1, publicKeyB);
            byte[] bytes = json.getBytes(kotlin.text.c.f35000a);
            h.f(bytes, "getBytes(...)");
            strEncodeToString = Base64.encodeToString(cipher.doFinal(bytes), 2);
        } catch (Exception unused) {
        }
        return new BaseRequest(strEncodeToString, strValueOf);
    }
}
