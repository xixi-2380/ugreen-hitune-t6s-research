package kotlin.reflect.jvm.internal.impl.storage;

import C4.C0171f;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public class h implements p051dc.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f34809a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p051dc.a f34810b;
    public volatile Object c;

    public h(k kVar, p051dc.a aVar) {
        if (kVar == null) {
            a(0);
            throw null;
        }
        this.c = LockBasedStorageManager$NotValue.NOT_COMPUTED;
        this.f34809a = kVar;
        this.f34810b = aVar;
    }

    public static /* synthetic */ void a(int i3) {
        String str = (i3 == 2 || i3 == 3) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i3 == 2 || i3 == 3) ? 2 : 3];
        if (i3 == 1) {
            objArr[0] = "computable";
        } else if (i3 == 2 || i3 == 3) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedLazyValue";
        } else {
            objArr[0] = "storageManager";
        }
        if (i3 == 2) {
            objArr[1] = "recursionDetected";
        } else if (i3 != 3) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedLazyValue";
        } else {
            objArr[1] = "renderDebugInformation";
        }
        if (i3 != 2 && i3 != 3) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i3 != 2 && i3 != 3) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    public final boolean b() {
        return (this.c == LockBasedStorageManager$NotValue.NOT_COMPUTED || this.c == LockBasedStorageManager$NotValue.COMPUTING) ? false : true;
    }

    public C0171f d(boolean z10) {
        C0171f c0171fE = this.f34809a.e(null, "in a lazy value");
        if (c0171fE != null) {
            return c0171fE;
        }
        a(2);
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0038 A[Catch: all -> 0x0022, TryCatch #0 {all -> 0x0022, blocks: (B:7:0x0011, B:9:0x0017, B:14:0x0024, B:16:0x0028, B:18:0x0035, B:19:0x0038, B:21:0x003c, B:23:0x0045, B:24:0x0048, B:28:0x0057, B:30:0x005d, B:32:0x0063, B:33:0x006a, B:34:0x0071, B:35:0x0072, B:36:0x0078, B:25:0x004a), top: B:39:0x0011, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:21:0x003c A[Catch: all -> 0x0022, TryCatch #0 {all -> 0x0022, blocks: (B:7:0x0011, B:9:0x0017, B:14:0x0024, B:16:0x0028, B:18:0x0035, B:19:0x0038, B:21:0x003c, B:23:0x0045, B:24:0x0048, B:28:0x0057, B:30:0x005d, B:32:0x0063, B:33:0x006a, B:34:0x0071, B:35:0x0072, B:36:0x0078, B:25:0x004a), top: B:39:0x0011, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:23:0x0045 A[Catch: all -> 0x0022, TryCatch #0 {all -> 0x0022, blocks: (B:7:0x0011, B:9:0x0017, B:14:0x0024, B:16:0x0028, B:18:0x0035, B:19:0x0038, B:21:0x003c, B:23:0x0045, B:24:0x0048, B:28:0x0057, B:30:0x005d, B:32:0x0063, B:33:0x006a, B:34:0x0071, B:35:0x0072, B:36:0x0078, B:25:0x004a), top: B:39:0x0011, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:24:0x0048 A[Catch: all -> 0x0022, TRY_LEAVE, TryCatch #0 {all -> 0x0022, blocks: (B:7:0x0011, B:9:0x0017, B:14:0x0024, B:16:0x0028, B:18:0x0035, B:19:0x0038, B:21:0x003c, B:23:0x0045, B:24:0x0048, B:28:0x0057, B:30:0x005d, B:32:0x0063, B:33:0x006a, B:34:0x0071, B:35:0x0072, B:36:0x0078, B:25:0x004a), top: B:39:0x0011, inners: #1 }] */
    @Override // p051dc.a
    public Object invoke() throws Throwable {
        C0171f c0171fD;
        Object obj = this.c;
        if (!(obj instanceof LockBasedStorageManager$NotValue)) {
            Vc.k.l(obj);
            return obj;
        }
        this.f34809a.f34815a.lock();
        try {
            Object objInvoke = this.c;
            if (objInvoke instanceof LockBasedStorageManager$NotValue) {
                LockBasedStorageManager$NotValue lockBasedStorageManager$NotValue = LockBasedStorageManager$NotValue.COMPUTING;
                if (objInvoke == lockBasedStorageManager$NotValue) {
                    this.c = LockBasedStorageManager$NotValue.RECURSION_WAS_DETECTED;
                    C0171f c0171fD2 = d(true);
                    if (!c0171fD2.f600b) {
                        objInvoke = c0171fD2.c;
                    } else if (objInvoke == LockBasedStorageManager$NotValue.RECURSION_WAS_DETECTED) {
                        c0171fD = d(false);
                        if (c0171fD.f600b) {
                            this.c = lockBasedStorageManager$NotValue;
                            try {
                                objInvoke = this.f34810b.invoke();
                                c(objInvoke);
                                this.c = objInvoke;
                            } catch (Throwable th) {
                                if (Vc.k.j(th)) {
                                    this.c = LockBasedStorageManager$NotValue.NOT_COMPUTED;
                                    throw th;
                                }
                                if (this.c == LockBasedStorageManager$NotValue.COMPUTING) {
                                    this.c = new Vc.j(th);
                                }
                                this.f34809a.f34816b.getClass();
                                throw th;
                            }
                        } else {
                            objInvoke = c0171fD.c;
                        }
                    } else {
                        this.c = lockBasedStorageManager$NotValue;
                        objInvoke = this.f34810b.invoke();
                        c(objInvoke);
                        this.c = objInvoke;
                    }
                } else if (objInvoke == LockBasedStorageManager$NotValue.RECURSION_WAS_DETECTED) {
                    c0171fD = d(false);
                    if (c0171fD.f600b) {
                        objInvoke = c0171fD.c;
                    } else {
                        this.c = lockBasedStorageManager$NotValue;
                        objInvoke = this.f34810b.invoke();
                        c(objInvoke);
                        this.c = objInvoke;
                    }
                } else {
                    this.c = lockBasedStorageManager$NotValue;
                    objInvoke = this.f34810b.invoke();
                    c(objInvoke);
                    this.c = objInvoke;
                }
            } else {
                Vc.k.l(objInvoke);
            }
            this.f34809a.f34815a.unlock();
            return objInvoke;
        } catch (Throwable th2) {
            this.f34809a.f34815a.unlock();
            throw th2;
        }
    }

    public void c(Object obj) {
    }
}
