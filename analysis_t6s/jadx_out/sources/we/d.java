package we;

import android.os.Looper;
import androidx.compose.foundation.text.o;
import com.google.android.exoplayer2.AbstractC1141j;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.logging.Level;
import kotlin.reflect.jvm.internal.impl.load.java.z;
import org.greenrobot.eventbus.EventBusException;
import org.greenrobot.eventbus.android.AndroidComponentsImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class d {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static volatile d f38308q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final e f38309r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final HashMap f38310s;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f38311a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f38312b;
    public final ConcurrentHashMap c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final I1.k f38313d = new I1.k(8);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p192p2.d f38314e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final f f38315f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final a f38316g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Ba.m f38317h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final m f38318i;
    public final ExecutorService j;
    public final boolean k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f38319l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f38320m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final boolean f38321n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f38322o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final g f38323p;

    static {
        e eVar = new e();
        eVar.f38325a = e.f38324b;
        f38309r = eVar;
        f38310s = new HashMap();
    }

    public d() {
        e eVar = f38309r;
        eVar.getClass();
        AndroidComponentsImpl androidComponentsImpl = AndroidComponentsImpl.c;
        this.f38323p = androidComponentsImpl != null ? androidComponentsImpl.f36701a : new w2.c(26);
        this.f38311a = new HashMap();
        this.f38312b = new HashMap();
        this.c = new ConcurrentHashMap();
        p192p2.d dVar = androidComponentsImpl != null ? androidComponentsImpl.f36702b : null;
        this.f38314e = dVar;
        this.f38315f = dVar != null ? new f(this, Looper.getMainLooper()) : null;
        this.f38316g = new a(this);
        this.f38317h = new Ba.m(this);
        this.f38318i = new m();
        this.k = true;
        this.f38319l = true;
        this.f38320m = true;
        this.f38321n = true;
        this.f38322o = true;
        this.j = eVar.f38325a;
    }

    public static void a(ArrayList arrayList, Class[] clsArr) {
        for (Class cls : clsArr) {
            if (!arrayList.contains(cls)) {
                arrayList.add(cls);
                a(arrayList, cls.getInterfaces());
            }
        }
    }

    public static d b() {
        d dVar;
        d dVar2 = f38308q;
        if (dVar2 != null) {
            return dVar2;
        }
        synchronized (d.class) {
            try {
                dVar = f38308q;
                if (dVar == null) {
                    dVar = new d();
                    f38308q = dVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return dVar;
    }

    public final void c(i iVar) {
        Object obj = iVar.f38331a;
        n nVar = iVar.f38332b;
        iVar.f38331a = null;
        iVar.f38332b = null;
        iVar.c = null;
        ArrayList arrayList = i.f38330d;
        synchronized (arrayList) {
            try {
                if (arrayList.size() < 10000) {
                    arrayList.add(iVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (nVar.c) {
            d(nVar, obj);
        }
    }

    public final void d(n nVar, Object obj) {
        try {
            nVar.f38343b.f38335a.invoke(nVar.f38342a, obj);
        } catch (IllegalAccessException e10) {
            throw new IllegalStateException("Unexpected exception", e10);
        } catch (InvocationTargetException e11) {
            Throwable cause = e11.getCause();
            boolean z10 = obj instanceof k;
            boolean z11 = this.k;
            g gVar = this.f38323p;
            if (!z10) {
                if (z11) {
                    gVar.i(Level.SEVERE, "Could not dispatch event: " + obj.getClass() + " to subscribing class " + nVar.f38342a.getClass(), cause);
                }
                if (this.f38320m) {
                    e(new k(cause, obj, nVar.f38342a));
                    return;
                }
                return;
            }
            if (z11) {
                Level level = Level.SEVERE;
                gVar.i(level, "SubscriberExceptionEvent subscriber " + nVar.f38342a.getClass() + " threw an exception", cause);
                k kVar = (k) obj;
                gVar.i(level, "Initial event " + kVar.f38334b + " caused exception in " + kVar.c, kVar.f38333a);
            }
        }
    }

    public final void e(Object obj) {
        c cVar = (c) this.f38313d.get();
        ArrayList arrayList = cVar.f38305a;
        arrayList.add(obj);
        if (cVar.f38306b) {
            return;
        }
        cVar.c = this.f38314e == null || Looper.getMainLooper() == Looper.myLooper();
        cVar.f38306b = true;
        while (!arrayList.isEmpty()) {
            try {
                f(arrayList.remove(0), cVar);
            } catch (Throwable th) {
                cVar.f38306b = false;
                cVar.c = false;
                throw th;
            }
        }
        cVar.f38306b = false;
        cVar.c = false;
    }

    public final void f(Object obj, c cVar) {
        boolean zG;
        List list;
        Class<?> cls = obj.getClass();
        if (this.f38322o) {
            HashMap map = f38310s;
            synchronized (map) {
                try {
                    List list2 = (List) map.get(cls);
                    list = list2;
                    if (list2 == null) {
                        ArrayList arrayList = new ArrayList();
                        for (Class<?> superclass = cls; superclass != null; superclass = superclass.getSuperclass()) {
                            arrayList.add(superclass);
                            a(arrayList, superclass.getInterfaces());
                        }
                        f38310s.put(cls, arrayList);
                        list = arrayList;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            int size = list.size();
            zG = false;
            for (int i3 = 0; i3 < size; i3++) {
                zG |= g(obj, cVar, (Class) list.get(i3));
            }
        } else {
            zG = g(obj, cVar, cls);
        }
        if (zG) {
            return;
        }
        if (this.f38319l) {
            this.f38323p.j(Level.FINE, "No subscribers registered for event " + cls);
        }
        if (!this.f38321n || cls == h.class || cls == k.class) {
            return;
        }
        e(new h(obj));
    }

    public final boolean g(Object obj, c cVar, Class cls) {
        CopyOnWriteArrayList<n> copyOnWriteArrayList;
        synchronized (this) {
            copyOnWriteArrayList = (CopyOnWriteArrayList) this.f38311a.get(cls);
        }
        if (copyOnWriteArrayList == null || copyOnWriteArrayList.isEmpty()) {
            return false;
        }
        for (n nVar : copyOnWriteArrayList) {
            cVar.f38307d = obj;
            h(nVar, obj, cVar.c);
        }
        return true;
    }

    public final void h(n nVar, Object obj, boolean z10) {
        f fVar = this.f38315f;
        int i3 = b.f38304a[nVar.f38343b.f38336b.ordinal()];
        if (i3 == 1) {
            d(nVar, obj);
            return;
        }
        if (i3 == 2) {
            if (z10) {
                d(nVar, obj);
                return;
            } else {
                fVar.a(nVar, obj);
                return;
            }
        }
        if (i3 == 3) {
            if (fVar != null) {
                fVar.a(nVar, obj);
                return;
            } else {
                d(nVar, obj);
                return;
            }
        }
        if (i3 != 4) {
            if (i3 != 5) {
                throw new IllegalStateException("Unknown thread mode: " + nVar.f38343b.f38336b);
            }
            Ba.m mVar = this.f38317h;
            mVar.getClass();
            ((z) mVar.f404b).U(i.a(nVar, obj));
            ((d) mVar.c).j.execute(mVar);
            return;
        }
        if (!z10) {
            d(nVar, obj);
            return;
        }
        a aVar = this.f38316g;
        aVar.getClass();
        i iVarA = i.a(nVar, obj);
        synchronized (aVar) {
            try {
                aVar.f38302a.U(iVarA);
                if (!aVar.c) {
                    aVar.c = true;
                    aVar.f38303b.j.execute(aVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void i(Object obj) {
        int i3;
        Oe.b bVar;
        Method[] methods;
        j jVar;
        boolean zC;
        if (com.th3rdwave.safeareacontext.g.E()) {
            try {
                AndroidComponentsImpl androidComponentsImpl = AndroidComponentsImpl.c;
            } catch (ClassNotFoundException unused) {
                throw new RuntimeException("It looks like you are using EventBus on Android, make sure to add the \"eventbus\" Android library to your dependencies.");
            }
        }
        Class<?> cls = obj.getClass();
        this.f38318i.getClass();
        ConcurrentHashMap concurrentHashMap = m.f38340a;
        List list = (List) concurrentHashMap.get(cls);
        List list2 = list;
        if (list == null) {
            synchronized (m.f38341b) {
                int i10 = 0;
                while (true) {
                    if (i10 >= 4) {
                        bVar = new Oe.b();
                        break;
                    }
                    try {
                        Oe.b[] bVarArr = m.f38341b;
                        bVar = bVarArr[i10];
                        if (bVar != null) {
                            bVarArr[i10] = null;
                            break;
                        }
                        i10++;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            bVar.f3958f = cls;
            bVar.f3954a = false;
            while (true) {
                Class cls2 = (Class) bVar.f3958f;
                if (cls2 == null) {
                    ArrayList arrayList = new ArrayList((ArrayList) bVar.c);
                    ((ArrayList) bVar.c).clear();
                    ((HashMap) bVar.f3955b).clear();
                    ((HashMap) bVar.f3956d).clear();
                    ((StringBuilder) bVar.f3957e).setLength(0);
                    bVar.f3958f = null;
                    bVar.f3954a = false;
                    synchronized (m.f38341b) {
                        for (i3 = 0; i3 < 4; i3++) {
                            try {
                                Oe.b[] bVarArr2 = m.f38341b;
                                if (bVarArr2[i3] == null) {
                                    bVarArr2[i3] = bVar;
                                    break;
                                }
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        concurrentHashMap.put(cls, arrayList);
                        list2 = arrayList;
                        break;
                    }
                    throw new EventBusException(o.n("Subscriber ", " and its super classes have no public methods with the @Subscribe annotation", cls));
                }
                int i11 = 1;
                try {
                    try {
                        methods = cls2.getDeclaredMethods();
                    } catch (Throwable unused2) {
                        methods = ((Class) bVar.f3958f).getMethods();
                        bVar.f3954a = true;
                    }
                    int length = methods.length;
                    int i12 = 0;
                    while (i12 < length) {
                        Method method = methods[i12];
                        int modifiers = method.getModifiers();
                        if ((modifiers & 1) != 0 && (modifiers & 5192) == 0) {
                            Class<?>[] parameterTypes = method.getParameterTypes();
                            if (parameterTypes.length == i11 && (jVar = (j) method.getAnnotation(j.class)) != null) {
                                Class<?> cls3 = parameterTypes[0];
                                HashMap map = (HashMap) bVar.f3955b;
                                Object objPut = map.put(cls3, method);
                                if (objPut == null) {
                                    zC = true;
                                } else {
                                    if (objPut instanceof Method) {
                                        if (!bVar.c((Method) objPut, cls3)) {
                                            throw new IllegalStateException();
                                        }
                                        map.put(cls3, bVar);
                                    }
                                    zC = bVar.c(method, cls3);
                                }
                                if (zC) {
                                    ((ArrayList) bVar.c).add(new l(method, cls3, jVar.threadMode(), jVar.priority(), jVar.sticky()));
                                }
                            }
                        }
                        i12++;
                        i11 = 1;
                    }
                    if (bVar.f3954a) {
                        bVar.f3958f = null;
                    } else {
                        Class superclass = ((Class) bVar.f3958f).getSuperclass();
                        bVar.f3958f = superclass;
                        String name = superclass.getName();
                        if (name.startsWith("java.") || name.startsWith("javax.") || name.startsWith("android.") || name.startsWith("androidx.")) {
                            bVar.f3958f = null;
                        }
                    }
                } catch (LinkageError e10) {
                    throw new EventBusException(o.m("Could not inspect methods of ".concat(((Class) bVar.f3958f).getName()), ". Please make this class visible to EventBus annotation processor to avoid reflection."), e10);
                }
            }
        }
        synchronized (this) {
            try {
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    j(obj, (l) it.next());
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    public final void j(Object obj, l lVar) {
        Object value;
        Class cls = lVar.c;
        n nVar = new n(obj, lVar);
        HashMap map = this.f38311a;
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) map.get(cls);
        if (copyOnWriteArrayList == null) {
            copyOnWriteArrayList = new CopyOnWriteArrayList();
            map.put(cls, copyOnWriteArrayList);
        } else if (copyOnWriteArrayList.contains(nVar)) {
            throw new EventBusException("Subscriber " + obj.getClass() + " already registered to event " + cls);
        }
        int size = copyOnWriteArrayList.size();
        for (int i3 = 0; i3 <= size; i3++) {
            if (i3 == size || lVar.f38337d > ((n) copyOnWriteArrayList.get(i3)).f38343b.f38337d) {
                copyOnWriteArrayList.add(i3, nVar);
                break;
            }
        }
        HashMap map2 = this.f38312b;
        List arrayList = (List) map2.get(obj);
        if (arrayList == null) {
            arrayList = new ArrayList();
            map2.put(obj, arrayList);
        }
        arrayList.add(cls);
        if (lVar.f38338e) {
            boolean z10 = this.f38322o;
            p192p2.d dVar = this.f38314e;
            ConcurrentHashMap concurrentHashMap = this.c;
            if (!z10) {
                Object obj2 = concurrentHashMap.get(cls);
                if (obj2 != null) {
                    h(nVar, obj2, dVar == null || Looper.getMainLooper() == Looper.myLooper());
                    return;
                }
                return;
            }
            for (Map.Entry entry : concurrentHashMap.entrySet()) {
                if (cls.isAssignableFrom((Class) entry.getKey()) && (value = entry.getValue()) != null) {
                    h(nVar, value, dVar == null || Looper.getMainLooper() == Looper.myLooper());
                }
            }
        }
    }

    public final synchronized void k(Object obj) {
        try {
            List list = (List) this.f38312b.get(obj);
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    List list2 = (List) this.f38311a.get((Class) it.next());
                    if (list2 != null) {
                        int size = list2.size();
                        int i3 = 0;
                        while (i3 < size) {
                            n nVar = (n) list2.get(i3);
                            if (nVar.f38342a == obj) {
                                nVar.c = false;
                                list2.remove(i3);
                                i3--;
                                size--;
                            }
                            i3++;
                        }
                    }
                }
                this.f38312b.remove(obj);
            } else {
                this.f38323p.j(Level.WARNING, "Subscriber to unregister was not registered before: " + obj.getClass());
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final String toString() {
        return AbstractC1141j.q(new StringBuilder("EventBus[indexCount=0, eventInheritance="), this.f38322o, "]");
    }
}
