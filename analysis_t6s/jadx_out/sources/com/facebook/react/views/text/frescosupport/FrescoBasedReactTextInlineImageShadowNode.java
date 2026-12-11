package com.facebook.react.views.text.frescosupport;

import J2.f;
import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.common.ReactConstants;
import com.facebook.react.common.annotations.internal.LegacyArchitectureLogLevel;
import com.facebook.react.common.annotations.internal.LegacyArchitectureLogger;
import com.facebook.react.uimanager.ThemedReactContext;
import com.facebook.react.uimanager.ViewProps;
import com.facebook.react.uimanager.annotations.ReactProp;
import com.facebook.react.views.text.internal.ReactTextInlineImageShadowNode;
import com.facebook.react.views.text.internal.span.TextInlineImageSpan;
import com.quick.qt.analytics.pro.j;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.h;
import kotlin.text.x;
import p252u2.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0007\n\u0002\b\t\b\u0001\u0018\u0000 =2\u00020\u0001:\u0001=B+\u0012\u0018\u0010\u0004\u001a\u0014\u0012\u0002\b\u0003\u0012\u0004\u0012\u00020\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0007¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0010\u001a\u00020\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u0012H\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001b\u0010\u0019J\u0019\u0010\u001e\u001a\u00020\u000b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010!\u001a\u0004\u0018\u00010 ¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b#\u0010$J\u000f\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b&\u0010'J\u000f\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b)\u0010*J\u001f\u0010+\u001a\u0014\u0012\u0002\b\u0003\u0012\u0004\u0012\u00020\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0002¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b-\u0010.R&\u0010\u0004\u001a\u0014\u0012\u0002\b\u0003\u0012\u0004\u0012\u00020\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010/R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u00100R\u0018\u00101\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0018\u00103\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0016\u00106\u001a\u0002058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0018\u00108\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0016\u0010:\u001a\u0002058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u00107R\u0016\u0010;\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<¨\u0006>"}, d2 = {"Lcom/facebook/react/views/text/frescosupport/FrescoBasedReactTextInlineImageShadowNode;", "Lcom/facebook/react/views/text/internal/ReactTextInlineImageShadowNode;", "LJ2/f;", "Lcom/facebook/imagepipeline/request/b;", "draweeControllerBuilder", "", "callerContext", "<init>", "(LJ2/f;Ljava/lang/Object;)V", "Lcom/facebook/react/bridge/ReadableArray;", "sources", "Lkotlin/m;", "setSource", "(Lcom/facebook/react/bridge/ReadableArray;)V", "Lcom/facebook/react/bridge/ReadableMap;", "newHeaders", "setHeaders", "(Lcom/facebook/react/bridge/ReadableMap;)V", "", "newTintColor", "setTintColor", "(I)V", "Lcom/facebook/react/bridge/Dynamic;", "newWidth", "setWidth", "(Lcom/facebook/react/bridge/Dynamic;)V", "newHeight", "setHeight", "", "newResizeMode", "setResizeMode", "(Ljava/lang/String;)V", "Landroid/net/Uri;", "getUri", "()Landroid/net/Uri;", "getHeaders", "()Lcom/facebook/react/bridge/ReadableMap;", "", "isVirtual", "()Z", "Lcom/facebook/react/views/text/internal/span/TextInlineImageSpan;", "buildInlineImageSpan", "()Lcom/facebook/react/views/text/internal/span/TextInlineImageSpan;", "getDraweeControllerBuilder", "()LJ2/f;", "getCallerContext", "()Ljava/lang/Object;", "LJ2/f;", "Ljava/lang/Object;", "uri", "Landroid/net/Uri;", "headers", "Lcom/facebook/react/bridge/ReadableMap;", "", "width", "F", ViewProps.RESIZE_MODE, "Ljava/lang/String;", "height", "tintColor", "I", "Companion", "ReactAndroid_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FrescoBasedReactTextInlineImageShadowNode extends ReactTextInlineImageShadowNode {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Object callerContext;
    private final f draweeControllerBuilder;
    private ReadableMap headers;
    private float height;
    private String resizeMode;
    private int tintColor;
    private Uri uri;
    private float width;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t¨\u0006\n"}, d2 = {"Lcom/facebook/react/views/text/frescosupport/FrescoBasedReactTextInlineImageShadowNode$Companion;", "", "<init>", "()V", "getResourceDrawableUri", "Landroid/net/Uri;", j.al, "Landroid/content/Context;", "name", "", "ReactAndroid_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Uri getResourceDrawableUri(Context context, String name) {
            h.g(context, "context");
            if (name == null || name.length() == 0) {
                return null;
            }
            Locale locale = Locale.getDefault();
            h.f(locale, "getDefault(...)");
            String lowerCase = name.toLowerCase(locale);
            h.f(lowerCase, "toLowerCase(...)");
            return new Uri.Builder().scheme(TmpConstant.KEY_IOT_PERFORMANCE_EVENT_RES).path(String.valueOf(context.getResources().getIdentifier(x.s0(lowerCase, "-", "_"), "drawable", context.getPackageName()))).build();
        }

        private Companion() {
        }
    }

    static {
        LegacyArchitectureLogger.assertLegacyArchitecture("FrescoBasedReactTextInlineImageShadowNode", LegacyArchitectureLogLevel.ERROR);
    }

    public FrescoBasedReactTextInlineImageShadowNode(f draweeControllerBuilder, Object obj) {
        h.g(draweeControllerBuilder, "draweeControllerBuilder");
        this.draweeControllerBuilder = draweeControllerBuilder;
        this.callerContext = obj;
        this.width = Float.NaN;
        this.height = Float.NaN;
    }

    @Override // com.facebook.react.views.text.internal.ReactTextInlineImageShadowNode
    public TextInlineImageSpan buildInlineImageSpan() {
        Resources resources = getThemedContext().getResources();
        int iCeil = (int) Math.ceil(this.width);
        int iCeil2 = (int) Math.ceil(this.height);
        h.d(resources);
        return new FrescoBasedReactTextInlineImageSpan(resources, iCeil2, iCeil, this.tintColor, getUri(), getHeaders(), getDraweeControllerBuilder(), getCallerContext(), this.resizeMode);
    }

    public final Object getCallerContext() {
        return this.callerContext;
    }

    public final f getDraweeControllerBuilder() {
        return this.draweeControllerBuilder;
    }

    public final ReadableMap getHeaders() {
        return this.headers;
    }

    public final Uri getUri() {
        return this.uri;
    }

    @Override // com.facebook.react.uimanager.ReactShadowNodeImpl, com.facebook.react.uimanager.ReactShadowNode
    public boolean isVirtual() {
        return true;
    }

    @ReactProp(name = "headers")
    public final void setHeaders(ReadableMap newHeaders) {
        this.headers = newHeaders;
    }

    @Override // com.facebook.react.uimanager.LayoutShadowNode
    public void setHeight(Dynamic newHeight) {
        h.g(newHeight, "newHeight");
        if (newHeight.getType() == ReadableType.Number) {
            this.height = (float) newHeight.asDouble();
        } else {
            a.t(ReactConstants.TAG, "Inline images must not have percentage based height");
            this.height = Float.NaN;
        }
    }

    @ReactProp(name = ViewProps.RESIZE_MODE)
    public final void setResizeMode(String newResizeMode) {
        this.resizeMode = newResizeMode;
    }

    @ReactProp(name = MapBundleKey.MapObjKey.OBJ_SRC)
    public final void setSource(ReadableArray sources) {
        String string;
        Uri resourceDrawableUri = null;
        if (sources == null || sources.size() == 0 || sources.getType(0) != ReadableType.Map) {
            string = null;
        } else {
            ReadableMap map = sources.getMap(0);
            if (map == null) {
                throw new IllegalStateException("Required value was null.");
            }
            string = map.getString("uri");
        }
        if (string != null) {
            try {
                Uri uri = Uri.parse(string);
                try {
                    if (uri.getScheme() != null) {
                        resourceDrawableUri = uri;
                    }
                } catch (Exception unused) {
                }
            } catch (Exception unused2) {
            }
            if (resourceDrawableUri == null) {
                Companion companion = INSTANCE;
                ThemedReactContext themedContext = getThemedContext();
                h.f(themedContext, "getThemedContext(...)");
                resourceDrawableUri = companion.getResourceDrawableUri(themedContext, string);
            }
        }
        if (!h.b(resourceDrawableUri, this.uri)) {
            markUpdated();
        }
        this.uri = resourceDrawableUri;
    }

    @ReactProp(customType = "Color", name = "tintColor")
    public final void setTintColor(int newTintColor) {
        this.tintColor = newTintColor;
    }

    @Override // com.facebook.react.uimanager.LayoutShadowNode
    public void setWidth(Dynamic newWidth) {
        h.g(newWidth, "newWidth");
        if (newWidth.getType() == ReadableType.Number) {
            this.width = (float) newWidth.asDouble();
        } else {
            a.t(ReactConstants.TAG, "Inline images must not have percentage based width");
            this.width = Float.NaN;
        }
    }
}
