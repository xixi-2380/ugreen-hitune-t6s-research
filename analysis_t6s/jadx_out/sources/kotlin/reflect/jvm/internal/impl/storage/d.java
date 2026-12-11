package kotlin.reflect.jvm.internal.impl.storage;

import C4.C0171f;
import Gc.o;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import kotlin.reflect.jvm.internal.impl.load.java.z;
import kotlin.reflect.jvm.internal.impl.types.C2021f;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class d extends h implements l {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile z f34804d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o f34805e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(k kVar, Hc.d dVar, o oVar) {
        super(kVar, dVar);
        this.f34805e = oVar;
        if (kVar == null) {
            e(0);
            throw null;
        }
        this.f34804d = null;
    }

    public static /* synthetic */ void a(int i3) {
        String str = i3 != 2 ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[i3 != 2 ? 2 : 3];
        if (i3 != 2) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$5";
        } else {
            objArr[0] = TmpConstant.PROPERTY_VALUE;
        }
        if (i3 != 2) {
            objArr[1] = "recursionDetected";
        } else {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$5";
        }
        if (i3 == 2) {
            objArr[2] = "doPostCompute";
        }
        String str2 = String.format(str, objArr);
        if (i3 == 2) {
            throw new IllegalArgumentException(str2);
        }
    }

    public static /* synthetic */ void e(int i3) {
        String str = i3 != 2 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[i3 != 2 ? 3 : 2];
        if (i3 == 1) {
            objArr[0] = "computable";
        } else if (i3 != 2) {
            objArr[0] = "storageManager";
        } else {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedNotNullLazyValueWithPostCompute";
        }
        if (i3 != 2) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedNotNullLazyValueWithPostCompute";
        } else {
            objArr[1] = "invoke";
        }
        if (i3 != 2) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i3 == 2) {
            throw new IllegalStateException(str2);
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.storage.h
    public final void c(Object obj) {
        this.f34804d = new z(obj);
        try {
            if (obj == null) {
                a(2);
                throw null;
            }
            this.f34805e.invoke(obj);
            this.f34804d = null;
        } catch (Throwable th) {
            this.f34804d = null;
            throw th;
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.storage.h
    public final C0171f d(boolean z10) {
        return new C0171f((Object) new C2021f(kotlin.reflect.full.a.H(Oc.i.f3937d)), false, 13);
    }

    @Override // kotlin.reflect.jvm.internal.impl.storage.h, p051dc.a
    public final Object invoke() throws Throwable {
        Object objInvoke;
        z zVar = this.f34804d;
        if (zVar == null || ((Thread) zVar.c) != Thread.currentThread()) {
            objInvoke = super.invoke();
        } else {
            if (((Thread) zVar.c) != Thread.currentThread()) {
                throw new IllegalStateException("No value in this thread (hasValue should be checked before)");
            }
            objInvoke = zVar.f34331b;
        }
        if (objInvoke != null) {
            return objInvoke;
        }
        e(2);
        throw null;
    }
}
