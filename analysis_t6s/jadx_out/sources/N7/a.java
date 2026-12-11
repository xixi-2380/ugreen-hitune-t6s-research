package N7;

import android.graphics.drawable.Drawable;
import android.util.Log;
import com.facebook.react.uimanager.ThemedReactContext;
import kotlin.reflect.y;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends p089gc.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3755a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f3756b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(b bVar, int i3) {
        super(null);
        this.f3755a = i3;
        this.f3756b = bVar;
    }

    @Override // p089gc.a
    public void afterChange(y yVar, Object obj, Object obj2) {
        switch (this.f3755a) {
            case 0:
                b bVar = (b) this.f3756b;
                b.a(bVar, (String) obj, (String) obj2);
                break;
            case 1:
                b bVar2 = (b) this.f3756b;
                b.a(bVar2, (String) obj, (String) obj2);
                break;
            case 2:
                b bVar3 = (b) this.f3756b;
                b.a(bVar3, (Integer) obj, (Integer) obj2);
                break;
            case 3:
                b bVar4 = (b) this.f3756b;
                b.a(bVar4, (Integer) obj, (Integer) obj2);
                break;
            case 4:
                String str = (String) obj2;
                if (!kotlin.jvm.internal.h.b(str, (String) obj)) {
                    b bVar5 = (b) this.f3756b;
                    ThemedReactContext context = bVar5.getReactContext();
                    kotlin.jvm.internal.h.g(context, "context");
                    Drawable drawableV = null;
                    if (str != null) {
                        int identifier = context.getResources().getIdentifier(str, "drawable", context.getPackageName());
                        if (identifier > 0) {
                            drawableV = kotlin.reflect.full.a.v(identifier, context);
                        } else {
                            int identifier2 = context.getResources().getIdentifier(str, "drawable", "android");
                            if (identifier2 > 0) {
                                drawableV = kotlin.reflect.full.a.v(identifier2, context);
                            } else {
                                Log.w("TabScreen", "TabScreen could not resolve drawable resource with the name ".concat(str));
                            }
                        }
                    }
                    bVar5.setIcon(drawableV);
                }
                break;
            case 5:
                b bVar6 = (b) this.f3756b;
                b.a(bVar6, (Drawable) obj, (Drawable) obj2);
                break;
        }
    }

    @Override // p089gc.a
    public boolean beforeChange(y property, Object obj, Object obj2) {
        switch (this.f3755a) {
            case 6:
                kotlin.jvm.internal.h.g(property, "property");
                if (((kotlin.reflect.jvm.internal.impl.renderer.l) this.f3756b).f34601a) {
                    throw new IllegalStateException("Cannot modify readonly DescriptorRendererOptions");
                }
                return true;
            default:
                return super.beforeChange(property, obj, obj2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(Object obj, kotlin.reflect.jvm.internal.impl.renderer.l lVar) {
        super(obj);
        this.f3755a = 6;
        this.f3756b = lVar;
    }
}
