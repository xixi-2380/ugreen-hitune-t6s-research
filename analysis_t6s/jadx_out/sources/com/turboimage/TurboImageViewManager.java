package com.turboimage;

import R8.e;
import R8.g;
import U8.a;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.widget.ImageView;
import coil.decode.s;
import coil.decode.u;
import coil.decode.v;
import coil.decode.z;
import coil.f;
import coil.fetch.l;
import coil.i;
import coil.request.m;
import coil.util.k;
import coil.util.n;
import com.facebook.react.bridge.LifecycleEventListener;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.common.MapBuilder;
import com.facebook.react.uimanager.PixelUtil;
import com.facebook.react.uimanager.SimpleViewManager;
import com.facebook.react.uimanager.ThemedReactContext;
import com.facebook.react.uimanager.ViewProps;
import com.facebook.react.uimanager.annotations.ReactProp;
import com.facebook.react.views.textinput.ReactTextInputShadowNode;
import com.turboimage.TurboImageViewManager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.InitializedLazyImpl;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.E;
import kotlin.jvm.internal.h;
import okhttp3.Headers;
import okhttp3.OkHttpClient;
import p191p1.b;
import p191p1.c;
import p228s1.d;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u001c\u0018\u0000 A2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001BB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\n\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\rH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0015\u0010\u0014J\u001f\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016H\u0007¢\u0006\u0004\b\u0018\u0010\u0019J!\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u00022\b\u0010\u001a\u001a\u0004\u0018\u00010\u0016H\u0007¢\u0006\u0004\b\u001b\u0010\u0019J!\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u00022\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ!\u0010!\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u00022\b\u0010 \u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b!\u0010\"J!\u0010$\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u00022\b\u0010#\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b$\u0010\"J!\u0010&\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u00022\b\u0010%\u001a\u0004\u0018\u00010\u0016H\u0007¢\u0006\u0004\b&\u0010\u0019J!\u0010)\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u00022\b\u0010(\u001a\u0004\u0018\u00010'H\u0007¢\u0006\u0004\b)\u0010*J!\u0010,\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u00022\b\u0010+\u001a\u0004\u0018\u00010\u001cH\u0007¢\u0006\u0004\b,\u0010\u001fJ!\u0010.\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u00022\b\u0010-\u001a\u0004\u0018\u00010'H\u0007¢\u0006\u0004\b.\u0010*J!\u00100\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u00022\b\u0010/\u001a\u0004\u0018\u00010'H\u0007¢\u0006\u0004\b0\u0010*J!\u00102\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u00022\b\u00101\u001a\u0004\u0018\u00010'H\u0007¢\u0006\u0004\b2\u0010*J!\u00104\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u00022\b\u00103\u001a\u0004\u0018\u00010'H\u0007¢\u0006\u0004\b4\u0010*J!\u00106\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u00022\b\u00105\u001a\u0004\u0018\u00010\u001cH\u0007¢\u0006\u0004\b6\u0010\u001fJ!\u00108\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u00022\b\u00107\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b8\u0010\"J\u000f\u00109\u001a\u00020\u0012H\u0016¢\u0006\u0004\b9\u0010\u0005J\u000f\u0010:\u001a\u00020\u0012H\u0016¢\u0006\u0004\b:\u0010\u0005J\u000f\u0010;\u001a\u00020\u0012H\u0016¢\u0006\u0004\b;\u0010\u0005J\u0017\u0010<\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0002H\u0002¢\u0006\u0004\b<\u0010\u0014R\u0016\u0010=\u001a\u00020\u00028\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b=\u0010>R\u0016\u0010?\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@¨\u0006C"}, d2 = {"Lcom/turboimage/TurboImageViewManager;", "Lcom/facebook/react/uimanager/SimpleViewManager;", "LR8/e;", "Lcom/facebook/react/bridge/LifecycleEventListener;", "<init>", "()V", "", "getName", "()Ljava/lang/String;", "", "", "getExportedCustomDirectEventTypeConstants", "()Ljava/util/Map;", "Lcom/facebook/react/uimanager/ThemedReactContext;", "reactContext", "createViewInstance", "(Lcom/facebook/react/uimanager/ThemedReactContext;)LR8/e;", "view", "Lkotlin/m;", "onAfterUpdateTransaction", "(LR8/e;)V", "onDropViewInstance", "Lcom/facebook/react/bridge/ReadableMap;", "source", "setSource", "(LR8/e;Lcom/facebook/react/bridge/ReadableMap;)V", ReactTextInputShadowNode.PROP_PLACEHOLDER, "setPlaceholder", "", "showPlaceholderOnFailure", "setShowPlaceholderOnFailure", "(LR8/e;Ljava/lang/Boolean;)V", "cachePolicy", "setCachePolicy", "(LR8/e;Ljava/lang/String;)V", ViewProps.RESIZE_MODE, "setResizeMode", "indicator", "setIndicator", "", "crossfade", "setCrossfade", "(LR8/e;Ljava/lang/Integer;)V", "rounded", "setRounded", "blur", "setBlur", "monochrome", "setMonochrome", "resize", "setResize", "tint", "setTint", "allowHardware", "setAllowHardware", "format", "setFormat", "onHostResume", "onHostPause", "onHostDestroy", "reloadImage", "imageView", "LR8/e;", "isInBackground", "Z", "Companion", "R8/g", "react-native-turbo-image_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TurboImageViewManager extends SimpleViewManager<e> implements LifecycleEventListener {
    private static final String REACT_CLASS = "TurboImageView";
    private e imageView;
    private boolean isInBackground;
    public static final g Companion = new g();
    private static final Map<String, ImageView.ScaleType> RESIZE_MODE = E.O(new Pair("contain", ImageView.ScaleType.FIT_CENTER), new Pair("cover", ImageView.ScaleType.CENTER_CROP), new Pair("stretch", ImageView.ScaleType.FIT_XY), new Pair("center", ImageView.ScaleType.CENTER_INSIDE));

    private final void reloadImage(e view) {
        int iIntValue = 0;
        if (view.getThumbhashDrawable() == null && view.getBlurhashDrawable() == null) {
            iIntValue = 100;
        }
        OkHttpClient okHttpClientBuild = new OkHttpClient.Builder().addInterceptor(new a(new org.bouncycastle.jcajce.util.a(view, 13))).build();
        Context context = view.getContext();
        h.f(context, "getContext(...)");
        f fVar = new f((i) coil.a.a(context));
        boolean zB = h.b(view.getCachePolicy(), "urlCache");
        n nVar = fVar.f14289h;
        fVar.f14289h = new n(nVar.f14470a, nVar.f14471b, zB, nVar.f14472d, nVar.f14473e);
        fVar.f14286e = new InitializedLazyImpl(okHttpClientBuild);
        i iVarA = fVar.a();
        String uri = view.getUri();
        coil.request.h hVar = new coil.request.h(view.getContext());
        hVar.c = uri;
        hVar.b(view);
        Headers headers = view.getHeaders();
        if (headers != null) {
            hVar.k = headers.newBuilder();
        }
        String cacheKey = view.getCacheKey();
        if (cacheKey != null) {
            hVar.f14366f = new b(cacheKey);
            hVar.f14367g = cacheKey;
        }
        Boolean allowHardware = view.getAllowHardware();
        if (allowHardware != null) {
            hVar.f14372n = allowHardware;
        }
        hVar.f14365e = new p056e1.h(view, 10);
        String format = view.getFormat();
        if (format != null) {
            int iHashCode = format.hashCode();
            if (iHashCode != 102340) {
                if (iHashCode != 114276) {
                    if (iHashCode == 3000872 && format.equals("apng")) {
                        final int i3 = 2;
                        hVar.f14368h = new coil.decode.h() { // from class: R8.f
                            @Override // coil.decode.h
                            public final coil.decode.i a(l lVar, m mVar, i iVar) {
                                switch (i3) {
                                    case 0:
                                        return TurboImageViewManager.reloadImage$lambda$11$lambda$6$lambda$3(lVar, mVar, iVar);
                                    case 1:
                                        return TurboImageViewManager.reloadImage$lambda$11$lambda$6$lambda$4(lVar, mVar, iVar);
                                    default:
                                        return TurboImageViewManager.reloadImage$lambda$11$lambda$6$lambda$5(lVar, mVar, iVar);
                                }
                            }
                        };
                    }
                } else if (format.equals("svg")) {
                    final int i10 = 0;
                    hVar.f14368h = new coil.decode.h() { // from class: R8.f
                        @Override // coil.decode.h
                        public final coil.decode.i a(l lVar, m mVar, i iVar) {
                            switch (i10) {
                                case 0:
                                    return TurboImageViewManager.reloadImage$lambda$11$lambda$6$lambda$3(lVar, mVar, iVar);
                                case 1:
                                    return TurboImageViewManager.reloadImage$lambda$11$lambda$6$lambda$4(lVar, mVar, iVar);
                                default:
                                    return TurboImageViewManager.reloadImage$lambda$11$lambda$6$lambda$5(lVar, mVar, iVar);
                            }
                        }
                    };
                }
            } else if (format.equals("gif")) {
                final int i11 = 1;
                hVar.f14368h = new coil.decode.h() { // from class: R8.f
                    @Override // coil.decode.h
                    public final coil.decode.i a(l lVar, m mVar, i iVar) {
                        switch (i11) {
                            case 0:
                                return TurboImageViewManager.reloadImage$lambda$11$lambda$6$lambda$3(lVar, mVar, iVar);
                            case 1:
                                return TurboImageViewManager.reloadImage$lambda$11$lambda$6$lambda$4(lVar, mVar, iVar);
                            default:
                                return TurboImageViewManager.reloadImage$lambda$11$lambda$6$lambda$5(lVar, mVar, iVar);
                        }
                    }
                };
            }
        }
        Drawable thumbhashDrawable = view.getThumbhashDrawable();
        if (thumbhashDrawable == null && (thumbhashDrawable = view.getBlurhashDrawable()) == null) {
            thumbhashDrawable = view.getCircleProgressDrawable();
        }
        hVar.f14377s = thumbhashDrawable;
        hVar.f14376r = 0;
        String memoryCacheKey = view.getMemoryCacheKey();
        if (memoryCacheKey != null) {
            hVar.f14375q = new b(memoryCacheKey);
        }
        hVar.f14369i = coil.util.f.d(view.getTransformations());
        Integer crossfade = view.getCrossfade();
        if (crossfade != null) {
            iIntValue = crossfade.intValue();
        }
        hVar.j = iIntValue > 0 ? new p228s1.a(iIntValue) : d.f37575a;
        if (view.getShowPlaceholderOnFailure() != null) {
            if (view.getMemoryCacheKey() != null) {
                p191p1.d dVar = (p191p1.d) iVarA.c.getValue();
                if (dVar != null) {
                    String memoryCacheKey2 = view.getMemoryCacheKey();
                    h.d(memoryCacheKey2);
                    b bVar = new b(memoryCacheKey2);
                    p191p1.e eVar = (p191p1.e) dVar;
                    c cVarD = eVar.f36960a.d(bVar);
                    if (cVarD == null) {
                        cVarD = eVar.f36961b.d(bVar);
                    }
                    if (cVarD != null) {
                        Bitmap bitmap = cVarD.f36958a;
                        Resources resources = view.getContext().getResources();
                        h.f(resources, "getResources(...)");
                        hVar.f14379u = new BitmapDrawable(resources, bitmap);
                        hVar.f14378t = 0;
                    }
                }
            } else {
                Drawable thumbhashDrawable2 = view.getThumbhashDrawable();
                if (thumbhashDrawable2 == null) {
                    thumbhashDrawable2 = view.getBlurhashDrawable();
                }
                hVar.f14379u = thumbhashDrawable2;
                hVar.f14378t = 0;
            }
        }
        coil.p039size.f resize = view.getResize();
        if (resize != null) {
            hVar.f14380v = new coil.p039size.d(resize);
            hVar.w = null;
            hVar.x = null;
            hVar.f14381y = null;
        }
        iVarA.b(hVar.a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final coil.decode.i reloadImage$lambda$11$lambda$6$lambda$3(l result, m options, coil.g gVar) {
        h.g(result, "result");
        h.g(options, "options");
        h.g(gVar, "<unused var>");
        return new z(result.f14308a, options);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final coil.decode.i reloadImage$lambda$11$lambda$6$lambda$4(l result, m options, coil.g gVar) {
        h.g(result, "result");
        v vVar = result.f14308a;
        h.g(options, "options");
        h.g(gVar, "<unused var>");
        return Build.VERSION.SDK_INT >= 28 ? new u(vVar, options) : new s(vVar, options);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final coil.decode.i reloadImage$lambda$11$lambda$6$lambda$5(l result, m mVar, coil.g gVar) {
        h.g(result, "result");
        h.g(mVar, "<unused var>");
        h.g(gVar, "<unused var>");
        return new S8.b(result.f14308a);
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public Map<String, Object> getExportedCustomDirectEventTypeConstants() {
        return MapBuilder.of("onStart", MapBuilder.of("registrationName", "onStart"), "onProgress", MapBuilder.of("registrationName", "onProgress"), "onSuccess", MapBuilder.of("registrationName", "onSuccess"), "onFailure", MapBuilder.of("registrationName", "onFailure"), "onCompletion", MapBuilder.of("registrationName", "onCompletion"));
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostDestroy() {
        e eVar = this.imageView;
        if (eVar != null) {
            k.c(eVar).a();
        } else {
            h.n("imageView");
            throw null;
        }
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostPause() {
        e eVar = this.imageView;
        if (eVar == null) {
            h.n("imageView");
            throw null;
        }
        k.c(eVar).a();
        this.isInBackground = true;
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostResume() {
        if (this.isInBackground) {
            e eVar = this.imageView;
            if (eVar != null) {
                reloadImage(eVar);
            } else {
                h.n("imageView");
                throw null;
            }
        }
    }

    @ReactProp(name = "allowHardware")
    public final void setAllowHardware(e view, Boolean allowHardware) {
        h.g(view, "view");
        view.setAllowHardware(allowHardware);
    }

    @ReactProp(name = "blur")
    public final void setBlur(e view, Integer blur) {
        h.g(view, "view");
        view.setBlur(blur);
    }

    @ReactProp(name = "cachePolicy")
    public final void setCachePolicy(e view, String cachePolicy) {
        h.g(view, "view");
        view.setCachePolicy(cachePolicy);
    }

    @ReactProp(name = "fadeDuration")
    public final void setCrossfade(e view, Integer crossfade) {
        h.g(view, "view");
        view.setCrossfade(crossfade);
    }

    @ReactProp(name = "format")
    public final void setFormat(e view, String format) {
        h.g(view, "view");
        view.setFormat(format);
    }

    @ReactProp(name = "indicator")
    public final void setIndicator(e view, ReadableMap indicator) {
        h.g(view, "view");
        if (indicator != null) {
            if (indicator.hasKey("style")) {
                HashMap<String, Object> indicator2 = view.getIndicator();
                String string = indicator.getString("style");
                indicator2.put("style", string != null ? string : "medium");
            } else {
                view.getIndicator().put("style", "medium");
            }
            if (indicator.hasKey(ViewProps.COLOR)) {
                view.getIndicator().put(ViewProps.COLOR, Integer.valueOf(indicator.getInt(ViewProps.COLOR)));
            }
        }
    }

    @ReactProp(name = "monochrome")
    public final void setMonochrome(e view, Integer monochrome) {
        h.g(view, "view");
        view.setMonochrome(monochrome);
    }

    @ReactProp(name = ReactTextInputShadowNode.PROP_PLACEHOLDER)
    public final void setPlaceholder(e view, ReadableMap placeholder) {
        h.g(view, "view");
        view.setBlurhash(placeholder != null ? placeholder.getString("blurhash") : null);
        view.setThumbhash(placeholder != null ? placeholder.getString("thumbhash") : null);
        view.setMemoryCacheKey(placeholder != null ? placeholder.getString("memoryCacheKey") : null);
    }

    @ReactProp(name = "resize")
    public final void setResize(e view, Integer resize) {
        h.g(view, "view");
        if (resize != null) {
            view.setResize(new coil.p039size.f(new coil.p039size.a((int) PixelUtil.toPixelFromDIP(resize.intValue())), coil.p039size.b.f14445e));
        }
    }

    @ReactProp(name = ViewProps.RESIZE_MODE)
    public final void setResizeMode(e view, String resizeMode) {
        h.g(view, "view");
        view.setScaleType(RESIZE_MODE.get(resizeMode));
    }

    @ReactProp(name = "rounded")
    public final void setRounded(e view, Boolean rounded) {
        h.g(view, "view");
        view.setRounded(rounded);
    }

    @ReactProp(name = "showPlaceholderOnFailure")
    public final void setShowPlaceholderOnFailure(e view, Boolean showPlaceholderOnFailure) {
        h.g(view, "view");
        view.setShowPlaceholderOnFailure(showPlaceholderOnFailure);
    }

    @ReactProp(name = "source")
    public final void setSource(e view, ReadableMap source) {
        h.g(view, "view");
        h.g(source, "source");
        Object obj = source.toHashMap().get("uri");
        view.setUri(obj instanceof String ? (String) obj : null);
        Object obj2 = source.toHashMap().get("headers");
        HashMap map = obj2 instanceof HashMap ? (HashMap) obj2 : null;
        Headers.Builder builder = new Headers.Builder();
        if (map != null) {
            ArrayList arrayList = new ArrayList(map.size());
            for (Map.Entry entry : map.entrySet()) {
                Object key = entry.getKey();
                Object value = entry.getValue();
                h.e(key, "null cannot be cast to non-null type kotlin.String");
                h.e(value, "null cannot be cast to non-null type kotlin.String");
                arrayList.add(builder.add((String) key, (String) value));
            }
        }
        view.setHeaders(builder.build());
        Object obj3 = source.toHashMap().get("cacheKey");
        view.setCacheKey(obj3 instanceof String ? (String) obj3 : null);
    }

    @ReactProp(name = "tint")
    public final void setTint(e view, Integer tint) {
        h.g(view, "view");
        view.setTint(tint);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public e createViewInstance(ThemedReactContext reactContext) {
        h.g(reactContext, "reactContext");
        reactContext.addLifecycleEventListener(this);
        e eVar = new e(reactContext);
        this.imageView = eVar;
        return eVar;
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void onAfterUpdateTransaction(e view) {
        h.g(view, "view");
        super.onAfterUpdateTransaction(view);
        reloadImage(view);
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void onDropViewInstance(e view) {
        h.g(view, "view");
        super.onDropViewInstance(view);
        k.c(view).a();
    }
}
