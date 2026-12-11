package w1;

import android.content.Context;
import android.net.Uri;
import android.util.Log;
import android.widget.ImageView;
import androidx.compose.foundation.text.o;
import com.airbnb.lottie.G;
import com.airbnb.lottie.H;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.RenderMode;
import com.airbnb.lottie.w;
import com.airbnb.lottie.z;
import com.facebook.react.bridge.ColorPropConverter;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.uimanager.ViewProps;
import com.facebook.react.util.RNLog;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.ListIterator;
import java.util.regex.Pattern;
import java.util.zip.ZipInputStream;
import kotlin.Result;
import kotlin.collections.EmptyList;
import kotlin.collections.s;
import kotlin.text.Regex;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference f38056a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f38057b;
    public String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ImageView.ScaleType f38058d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f38059e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Boolean f38060f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Boolean f38061g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ReadableArray f38062h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ReadableArray f38063i;
    public RenderMode j;
    public Integer k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f38064l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f38065m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public String f38066n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Float f38067o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Boolean f38068p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Boolean f38069q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Float f38070r;

    public h(LottieAnimationView view) {
        kotlin.jvm.internal.h.g(view, "view");
        this.f38056a = new WeakReference(view);
        view.setFontAssetDelegate(new g(view));
    }

    public final void a() {
        int iIntValue;
        Collection collectionZ0;
        Object objM708constructorimpl;
        LottieAnimationView lottieAnimationView = (LottieAnimationView) this.f38056a.get();
        if (lottieAnimationView == null) {
            return;
        }
        w wVar = lottieAnimationView.f14580e;
        ReadableArray readableArray = this.f38063i;
        if (readableArray != null && readableArray.size() > 0) {
            H h10 = new H(lottieAnimationView);
            int size = readableArray.size();
            for (int i3 = 0; i3 < size; i3++) {
                ReadableMap map = readableArray.getMap(i3);
                if (map != null) {
                    h10.f14574a.put(map.getString("find"), map.getString("replace"));
                    LottieAnimationView lottieAnimationView2 = h10.f14575b;
                    if (lottieAnimationView2 != null) {
                        lottieAnimationView2.invalidate();
                    }
                }
            }
            lottieAnimationView.setTextDelegate(h10);
        }
        String str = this.f38064l;
        if (str != null) {
            lottieAnimationView.i(new ByteArrayInputStream(str.getBytes()), String.valueOf(str.hashCode()));
            this.f38064l = null;
        }
        String str2 = this.f38065m;
        if (str2 != null) {
            File file = new File(str2);
            if (file.exists()) {
                lottieAnimationView.i(new FileInputStream(file), String.valueOf(str2.hashCode()));
            } else {
                lottieAnimationView.k(str2, String.valueOf(str2.hashCode()));
            }
            this.f38065m = null;
        }
        String str3 = this.f38066n;
        if (str3 != null) {
            File file2 = new File(str3);
            if (file2.exists()) {
                lottieAnimationView.j(new ZipInputStream(new FileInputStream(file2)), String.valueOf(str3.hashCode()));
                this.f38066n = null;
                return;
            }
            try {
                objM708constructorimpl = Result.m708constructorimpl(Uri.parse(str3).getScheme());
            } catch (Throwable th) {
                objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(th));
            }
            if (Result.m714isFailureimpl(objM708constructorimpl)) {
                objM708constructorimpl = null;
            }
            String str4 = (String) objM708constructorimpl;
            if (str4 != null) {
                if (str4.equals("file")) {
                    String path = Uri.parse(str3).getPath();
                    if (path != null) {
                        lottieAnimationView.j(new ZipInputStream(new FileInputStream(new File(path))), String.valueOf(str3.hashCode()));
                    } else {
                        Log.w("lottie-react-native", "URI path is null for asset: ".concat(str3));
                    }
                } else {
                    lottieAnimationView.setAnimationFromUrl(str3);
                }
                this.f38066n = null;
                return;
            }
            int identifier = lottieAnimationView.getResources().getIdentifier(str3, "raw", lottieAnimationView.getContext().getPackageName());
            if (identifier == 0) {
                RNLog.e("Animation for " + str3 + " was not found in raw resources");
                return;
            }
            lottieAnimationView.setAnimation(identifier);
            this.f38057b = false;
            this.f38066n = null;
        }
        if (this.f38057b) {
            lottieAnimationView.setAnimation(this.c);
            this.f38057b = false;
        }
        Float f10 = this.f38067o;
        if (f10 != null) {
            lottieAnimationView.setProgress(f10.floatValue());
            this.f38067o = null;
        }
        Boolean bool = this.f38068p;
        if (bool != null) {
            lottieAnimationView.setRepeatCount(bool.booleanValue() ? -1 : 0);
            this.f38068p = null;
        }
        Boolean bool2 = this.f38069q;
        if (bool2 != null && bool2.booleanValue() && !wVar.j()) {
            lottieAnimationView.g();
        }
        Float f11 = this.f38070r;
        if (f11 != null) {
            lottieAnimationView.setSpeed(f11.floatValue());
            this.f38070r = null;
        }
        ImageView.ScaleType scaleType = this.f38058d;
        if (scaleType != null) {
            lottieAnimationView.setScaleType(scaleType);
            this.f38058d = null;
        }
        RenderMode renderMode = this.j;
        if (renderMode != null) {
            lottieAnimationView.setRenderMode(renderMode);
            this.j = null;
        }
        Integer num = this.k;
        if (num != null) {
            lottieAnimationView.setLayerType(num.intValue(), null);
        }
        String str5 = this.f38059e;
        if (str5 != null) {
            lottieAnimationView.setImageAssetsFolder(str5);
            this.f38059e = null;
        }
        Boolean bool3 = this.f38060f;
        if (bool3 != null) {
            lottieAnimationView.e(bool3.booleanValue());
            this.f38060f = null;
        }
        Boolean bool4 = this.f38061g;
        if (bool4 != null) {
            lottieAnimationView.setSafeMode(bool4.booleanValue());
            this.f38061g = null;
        }
        ReadableArray readableArray2 = this.f38062h;
        if (readableArray2 == null || readableArray2.size() <= 0) {
            return;
        }
        int size2 = readableArray2.size();
        for (int i10 = 0; i10 < size2; i10++) {
            ReadableMap map2 = readableArray2.getMap(i10);
            if (map2 != null) {
                if (map2.getType(ViewProps.COLOR) == ReadableType.Map) {
                    ReadableMap map3 = map2.getMap(ViewProps.COLOR);
                    Context context = lottieAnimationView.getContext();
                    kotlin.jvm.internal.h.f(context, "getContext(...)");
                    Integer color = ColorPropConverter.getColor(map3, context);
                    iIntValue = color != null ? color.intValue() : 0;
                } else {
                    iIntValue = map2.getInt(ViewProps.COLOR);
                }
                String strM = o.m(map2.getString("keypath"), ".**");
                String strQuote = Pattern.quote(".");
                kotlin.jvm.internal.h.f(strQuote, "quote(...)");
                List<String> listSplit = new Regex(strQuote).split(strM, 0);
                if (listSplit.isEmpty()) {
                    collectionZ0 = EmptyList.INSTANCE;
                    break;
                }
                ListIterator<String> listIterator = listSplit.listIterator(listSplit.size());
                while (true) {
                    if (listIterator.hasPrevious()) {
                        if (listIterator.previous().length() != 0) {
                            collectionZ0 = s.Z0(listSplit, listIterator.nextIndex() + 1);
                            break;
                        }
                    } else {
                        collectionZ0 = EmptyList.INSTANCE;
                        break;
                    }
                }
                String[] strArr = (String[]) collectionZ0.toArray(new String[0]);
                wVar.a(new C1.e((String[]) Arrays.copyOf(strArr, strArr.length)), z.f14726I, new A3.a(new G(iIntValue)));
            }
        }
    }
}
