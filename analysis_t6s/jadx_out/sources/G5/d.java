package G5;

import com.google.gson.internal.ConstructorConstructor;
import com.google.gson.internal.ObjectConstructor;
import com.jieli.jl_filebrowse.interfaces.lrc.LrcReadObserver;
import com.jieli.jl_rcsp.tool.callback.BaseCallbackManager;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class d implements BaseCallbackManager.CallbackImpl, ObjectConstructor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2139a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f2140b;

    public /* synthetic */ d(String str, int i3) {
        this.f2139a = i3;
        this.f2140b = str;
    }

    @Override // com.google.gson.internal.ObjectConstructor
    public Object construct() {
        switch (this.f2139a) {
            case 1:
                return ConstructorConstructor.lambda$newUnsafeAllocator$20(this.f2140b);
            case 2:
                return ConstructorConstructor.lambda$newDefaultConstructor$7(this.f2140b);
            case 3:
                return ConstructorConstructor.lambda$newDefaultConstructor$8(this.f2140b);
            case 4:
                return ConstructorConstructor.lambda$get$2(this.f2140b);
            case 5:
                return ConstructorConstructor.lambda$get$3(this.f2140b);
            default:
                return ConstructorConstructor.lambda$get$4(this.f2140b);
        }
    }

    @Override // com.jieli.jl_rcsp.tool.callback.BaseCallbackManager.CallbackImpl
    public void onPost(Object obj) {
        ((LrcReadObserver) obj).onLrcReadStop(this.f2140b);
    }
}
