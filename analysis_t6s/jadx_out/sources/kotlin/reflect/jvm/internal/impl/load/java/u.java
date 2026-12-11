package kotlin.reflect.jvm.internal.impl.load.java;

import com.aliyun.alink.linkkit.api.LinkKitErrorCode;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.quick.qt.analytics.pro.az;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final kotlin.reflect.jvm.internal.impl.name.c f34297a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final kotlin.reflect.jvm.internal.impl.name.b f34298b;

    static {
        kotlin.reflect.jvm.internal.impl.name.c cVar = new kotlin.reflect.jvm.internal.impl.name.c("kotlin.jvm.JvmField");
        f34297a = cVar;
        kotlin.reflect.jvm.internal.impl.name.g.j(cVar);
        kotlin.reflect.jvm.internal.impl.name.g.j(new kotlin.reflect.jvm.internal.impl.name.c("kotlin.reflect.jvm.internal.ReflectionFactoryImpl"));
        f34298b = kotlin.reflect.jvm.internal.impl.name.g.g("kotlin/jvm/internal/RepeatableContainer", false);
    }

    public static final String a(String propertyName) {
        kotlin.jvm.internal.h.g(propertyName, "propertyName");
        return c(propertyName) ? propertyName : TmpConstant.PROPERTY_IDENTIFIER_GET.concat(com.bumptech.glide.d.k(propertyName));
    }

    public static final String b(String str) {
        String strK;
        if (c(str)) {
            strK = str.substring(2);
            kotlin.jvm.internal.h.f(strK, "substring(...)");
        } else {
            strK = com.bumptech.glide.d.k(str);
        }
        return TmpConstant.PROPERTY_IDENTIFIER_SET.concat(strK);
    }

    public static final boolean c(String name) {
        kotlin.jvm.internal.h.g(name, "name");
        if (kotlin.text.x.v0(name, az.f24049ae, false) && name.length() != 2) {
            char cCharAt = name.charAt(2);
            if (kotlin.jvm.internal.h.i(97, cCharAt) > 0 || kotlin.jvm.internal.h.i(cCharAt, LinkKitErrorCode.ERROR_PARAMS_SECURE_MODE_ITLS_WITH_PS_NULL) > 0) {
                return true;
            }
        }
        return false;
    }
}
