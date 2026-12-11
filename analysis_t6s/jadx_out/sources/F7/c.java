package F7;

import G7.e;
import G7.g;
import android.content.Context;
import android.graphics.PointF;
import android.view.View;
import androidx.core.view.C0878i0;
import com.facebook.react.ReactHost;
import com.facebook.react.common.mapbuffer.MapBuffer;
import com.facebook.react.common.mapbuffer.ReadableMapBuffer;
import com.facebook.react.defaults.DefaultReactHost;
import com.facebook.react.defaults.DefaultReactHostDelegate;
import com.google.gson.Gson;
import com.startburst.sdk.req.LanguageType;
import com.swmansion.rnscreens.I;
import com.swmansion.rnscreens.InterfaceC1405y;
import com.swmansion.rnscreens.Screen$ActivityState;
import com.swmansion.rnscreens.ScreenFragment;
import com.ugreen.data.ProductsBean;
import com.yalantis.ucrop.view.CropImageView;
import java.util.Arrays;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.s;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.h;
import kotlin.text.m;
import kotlin.text.n;
import kotlinx.coroutines.sync.d;
import p022b9.f;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class c implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1721a;

    public /* synthetic */ c(int i3) {
        this.f1721a = i3;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object arg) {
        String string;
        boolean z10 = false;
        switch (this.f1721a) {
            case 0:
                View it = (View) arg;
                h.g(it, "it");
                return Integer.valueOf(it.getId());
            case 1:
                e it2 = (e) arg;
                h.g(it2, "it");
                PointF pointF = g.f2191l;
                if (p206q2.a.g(it2.f2173f) && !it2.f2167H) {
                    z10 = true;
                }
                return Boolean.valueOf(z10);
            case 2:
                Byte b10 = (Byte) arg;
                b10.byteValue();
                return String.format("%02x", Arrays.copyOf(new Object[]{b10}, 1));
            case 3:
                Byte b11 = (Byte) arg;
                b11.byteValue();
                return String.format("%02X", Arrays.copyOf(new Object[]{b11}, 1));
            case 4:
                return ReactHost.destroy$lambda$0(((Boolean) arg).booleanValue());
            case 5:
                return ReadableMapBuffer.toString$lambda$5((MapBuffer.Entry) arg);
            case 6:
                return DefaultReactHost.getDefaultReactHost$lambda$0((Exception) arg);
            case 7:
                return DefaultReactHostDelegate._init_$lambda$0((Exception) arg);
            case 8:
                InterfaceC1405y it3 = (InterfaceC1405y) arg;
                h.g(it3, "it");
                return Boolean.valueOf(it3.a());
            case 9:
                InterfaceC1405y it4 = (InterfaceC1405y) arg;
                h.g(it4, "it");
                return (I) it4;
            case 10:
                InterfaceC1405y it5 = (InterfaceC1405y) arg;
                h.g(it5, "it");
                return Boolean.valueOf(((ScreenFragment) it5).n().getActivityState() == Screen$ActivityState.INACTIVE);
            case 11:
                return Float.valueOf(CropImageView.DEFAULT_ASPECT_RATIO);
            case 12:
                Byte b12 = (Byte) arg;
                b12.byteValue();
                return String.format("%02x", Arrays.copyOf(new Object[]{b12}, 1));
            case 13:
                Context checkedContext = (Context) arg;
                h.g(checkedContext, "checkedContext");
                return Boolean.valueOf(T4.c.a(checkedContext, "android.permission.RECORD_AUDIO") == 0);
            case 14:
                float[] it6 = (float[]) arg;
                h.g(it6, "it");
                return it6.length == 0 ? kotlin.sequences.g.f34985a : new C0878i0(it6, 2);
            case 15:
                Map.Entry it7 = (Map.Entry) arg;
                h.g(it7, "it");
                return Boolean.valueOf(!h.b(it7.getKey(), "und"));
            case 16:
                Map.Entry it8 = (Map.Entry) arg;
                h.g(it8, "it");
                return new Pair(it8.getKey(), ((LanguageType) it8.getValue()).name());
            case 17:
                m it9 = (m) arg;
                h.g(it9, "it");
                return ((n) it9).c();
            case 18:
                h.g((String) arg, "it");
                return new d();
            case 19:
                f group = (f) arg;
                h.g(group, "group");
                return kotlin.sequences.m.W(s.u0(group.getSubGroups()), new c(22));
            case 20:
                f group2 = (f) arg;
                h.g(group2, "group");
                return kotlin.sequences.m.W(s.u0(group2.getSubGroups()), new c(23));
            case 21:
                f group3 = (f) arg;
                h.g(group3, "group");
                return kotlin.sequences.m.W(s.u0(group3.getSubGroups()), new c(24));
            case 22:
                p022b9.h it10 = (p022b9.h) arg;
                h.g(it10, "it");
                return s.u0(it10.getItems());
            case 23:
                p022b9.h it11 = (p022b9.h) arg;
                h.g(it11, "it");
                return s.u0(it11.getItems());
            case 24:
                p022b9.h it12 = (p022b9.h) arg;
                h.g(it12, "it");
                return s.u0(it12.getItems());
            case 25:
                Byte b13 = (Byte) arg;
                b13.byteValue();
                return String.format("%02x", Arrays.copyOf(new Object[]{b13}, 1));
            case 26:
                f group4 = (f) arg;
                h.g(group4, "group");
                return kotlin.sequences.m.W(s.u0(group4.getSubGroups()), new c(28));
            case 27:
                p022b9.g it13 = (p022b9.g) arg;
                h.g(it13, "it");
                return new ProductsBean(Integer.valueOf(it13.getId()), it13.getSerialNo(), Integer.valueOf(it13.getCategoryId()), it13.getName(), null, it13.getImage(), it13.getProductType(), it13.getInstructionZhSid(), it13.getInstructionZhName(), it13.getInstructionEnSid(), it13.getInstructionEnName(), null, 2064, null);
            case 28:
                p022b9.h it14 = (p022b9.h) arg;
                h.g(it14, "it");
                return s.u0(it14.getItems());
            default:
                h.g(arg, "arg");
                if (arg instanceof String) {
                    return (CharSequence) arg;
                }
                if (arg instanceof Number) {
                    return arg.toString();
                }
                if (arg instanceof Boolean) {
                    return String.valueOf(((Boolean) arg).booleanValue());
                }
                try {
                    string = new Gson().toJson(arg);
                    break;
                } catch (Exception unused) {
                    string = arg.toString();
                }
                h.d(string);
                return string;
        }
    }
}
