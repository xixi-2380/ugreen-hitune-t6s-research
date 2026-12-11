package kotlin.reflect.jvm.internal.impl.storage;

import C4.C0171f;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public class j implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f34811a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap f34812b;
    public final Function1 c;

    public j(k kVar, ConcurrentHashMap concurrentHashMap, Function1 function1) {
        this.f34811a = kVar;
        this.f34812b = concurrentHashMap;
        this.c = function1;
    }

    public static /* synthetic */ void a(int i3) {
        String str = (i3 == 3 || i3 == 4) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i3 == 3 || i3 == 4) ? 2 : 3];
        if (i3 == 1) {
            objArr[0] = "map";
        } else if (i3 == 2) {
            objArr[0] = "compute";
        } else if (i3 == 3 || i3 == 4) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$MapBasedMemoizedFunction";
        } else {
            objArr[0] = "storageManager";
        }
        if (i3 == 3) {
            objArr[1] = "recursionDetected";
        } else if (i3 != 4) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$MapBasedMemoizedFunction";
        } else {
            objArr[1] = "raceCondition";
        }
        if (i3 != 3 && i3 != 4) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i3 != 3 && i3 != 4) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    public final AssertionError b(Object obj, Object obj2) {
        AssertionError assertionError = new AssertionError("Inconsistent key detected. " + LockBasedStorageManager$NotValue.COMPUTING + " is expected, was: " + obj2 + ", most probably race condition detected on input " + obj + " under " + this.f34811a);
        k.f(assertionError);
        return assertionError;
    }

    public final boolean c(kotlin.reflect.jvm.internal.impl.name.c cVar) {
        Object obj = this.f34812b.get(cVar);
        return (obj == null || obj == LockBasedStorageManager$NotValue.COMPUTING) ? false : true;
    }

    public final AssertionError d(Object obj, Object obj2) {
        AssertionError assertionError = new AssertionError("Race condition detected on input " + obj + ". Old value is " + obj2 + " under " + this.f34811a);
        k.f(assertionError);
        return assertionError;
    }

    public final AssertionError e(Object obj, Throwable th) {
        AssertionError assertionError = new AssertionError("Unable to remove " + obj + " under " + this.f34811a, th);
        k.f(assertionError);
        return assertionError;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) throws Throwable {
        k kVar = this.f34811a;
        a aVar = kVar.f34816b;
        m mVar = kVar.f34815a;
        ConcurrentHashMap concurrentHashMap = this.f34812b;
        Object obj2 = concurrentHashMap.get(obj);
        Object obj3 = Vc.k.f5395a;
        AssertionError assertionErrorD = null;
        if (obj2 != null && obj2 != LockBasedStorageManager$NotValue.COMPUTING) {
            Vc.k.l(obj2);
            if (obj2 == obj3) {
                return null;
            }
            return obj2;
        }
        mVar.lock();
        try {
            Object obj4 = concurrentHashMap.get(obj);
            LockBasedStorageManager$NotValue lockBasedStorageManager$NotValue = LockBasedStorageManager$NotValue.COMPUTING;
            if (obj4 == lockBasedStorageManager$NotValue) {
                obj4 = LockBasedStorageManager$NotValue.RECURSION_WAS_DETECTED;
                C0171f c0171fE = kVar.e(obj, "");
                if (c0171fE == null) {
                    a(3);
                    throw null;
                }
                if (!c0171fE.f600b) {
                    Object obj5 = c0171fE.c;
                    mVar.unlock();
                    return obj5;
                }
            }
            if (obj4 == LockBasedStorageManager$NotValue.RECURSION_WAS_DETECTED) {
                C0171f c0171fE2 = kVar.e(obj, "");
                if (c0171fE2 == null) {
                    a(3);
                    throw null;
                }
                if (!c0171fE2.f600b) {
                    Object obj6 = c0171fE2.c;
                    mVar.unlock();
                    return obj6;
                }
            }
            if (obj4 != null) {
                Vc.k.l(obj4);
                Object obj7 = obj4 != obj3 ? obj4 : null;
                mVar.unlock();
                return obj7;
            }
            try {
                concurrentHashMap.put(obj, lockBasedStorageManager$NotValue);
                Object objInvoke = this.c.invoke(obj);
                if (objInvoke != null) {
                    obj3 = objInvoke;
                }
                Object objPut = concurrentHashMap.put(obj, obj3);
                if (objPut == lockBasedStorageManager$NotValue) {
                    mVar.unlock();
                    return objInvoke;
                }
                assertionErrorD = d(obj, objPut);
                throw assertionErrorD;
            } catch (Throwable th) {
                if (Vc.k.j(th)) {
                    try {
                        Object objRemove = concurrentHashMap.remove(obj);
                        if (objRemove != LockBasedStorageManager$NotValue.COMPUTING) {
                            throw b(obj, objRemove);
                        }
                        throw th;
                    } catch (Throwable th2) {
                        throw e(obj, th2);
                    }
                }
                if (th != assertionErrorD) {
                    Object objPut2 = concurrentHashMap.put(obj, new Vc.j(th));
                    if (objPut2 != LockBasedStorageManager$NotValue.COMPUTING) {
                        throw d(obj, objPut2);
                    }
                    aVar.getClass();
                    throw th;
                }
                try {
                    concurrentHashMap.remove(obj);
                    aVar.getClass();
                    throw th;
                } catch (Throwable th3) {
                    throw e(obj, th3);
                }
            }
            mVar.unlock();
            throw th;
        } catch (Throwable th4) {
            mVar.unlock();
            throw th4;
        }
    }
}
