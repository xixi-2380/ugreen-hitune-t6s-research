package io.mimi.sdk.core.internal.analytics;

import com.baidu.mapapi.SDKInitializer;
import io.mimi.sdk.core.MimiCoreException;
import io.mimi.sdk.core.OAuth2Error;
import io.mimi.sdk.core.ServerError;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.regex.Pattern;
import kotlin.collections.E;
import kotlin.text.Regex;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final OAuth2Error f31363a = new OAuth2Error("OAuth2Error", "OAuth2Error is null");

    public static final LinkedHashMap a(Map map, Exception exception) {
        String error;
        String message;
        Integer numValueOf;
        kotlin.jvm.internal.h.g(exception, "exception");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (exception instanceof MimiCoreException.OAuth2Response) {
            MimiCoreException.OAuth2Response oAuth2Response = (MimiCoreException.OAuth2Response) exception;
            OAuth2Error errorDetails = oAuth2Response.getErrorDetails();
            if (errorDetails == null) {
                errorDetails = f31363a;
            }
            error = errorDetails.getError();
            numValueOf = Integer.valueOf(oAuth2Response.getStatus());
            message = errorDetails.getError_description();
        } else if (exception instanceof MimiCoreException.MimiErrorResponse) {
            MimiCoreException.MimiErrorResponse mimiErrorResponse = (MimiCoreException.MimiErrorResponse) exception;
            ServerError errorDetails2 = mimiErrorResponse.getErrorDetails();
            if (errorDetails2 == null) {
                errorDetails2 = new ServerError(mimiErrorResponse.getStatus(), "ServerError", "ServerError is null");
            }
            error = errorDetails2.getError();
            numValueOf = Integer.valueOf(errorDetails2.getStatusCode());
            message = errorDetails2.getMessage();
        } else {
            error = null;
            if (exception instanceof MimiCoreException.ServerResponse) {
                Integer numValueOf2 = Integer.valueOf(((MimiCoreException.ServerResponse) exception).getStatus());
                message = exception.getMessage();
                numValueOf = numValueOf2;
            } else {
                message = exception.getMessage();
                numValueOf = null;
            }
        }
        if (numValueOf != null) {
            linkedHashMap.put(SDKInitializer.SDK_BROADTCAST_INTENT_EXTRA_INFO_KEY_ERROR_CODE, numValueOf);
        }
        if (error != null) {
            linkedHashMap.put(com.quick.qt.analytics.pro.j.ai, error);
        }
        if (message != null) {
            Pattern EMAIL_ADDRESS = androidx.core.util.c.f12684a;
            kotlin.jvm.internal.h.f(EMAIL_ADDRESS, "EMAIL_ADDRESS");
            linkedHashMap.put(SDKInitializer.SDK_BROADTCAST_INTENT_EXTRA_INFO_KEY_ERROR_MESSAGE, new Regex(EMAIL_ADDRESS).replace(message, "{OBFUSCATED}"));
        }
        return E.Q(map, linkedHashMap);
    }
}
