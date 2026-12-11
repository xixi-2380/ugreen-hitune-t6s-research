package androidx.fragment.app;

/* JADX INFO: renamed from: androidx.fragment.app.a0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0904a0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final androidx.collection.D f12961b = new androidx.collection.D(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AbstractC0924k0 f12962a;

    public C0904a0(AbstractC0924k0 abstractC0924k0) {
        this.f12962a = abstractC0924k0;
    }

    public static Class b(ClassLoader classLoader, String str) throws ClassNotFoundException {
        androidx.collection.D d10 = f12961b;
        androidx.collection.D d11 = (androidx.collection.D) d10.get(classLoader);
        if (d11 == null) {
            d11 = new androidx.collection.D(0);
            d10.put(classLoader, d11);
        }
        Class cls = (Class) d11.get(str);
        if (cls != null) {
            return cls;
        }
        Class<?> cls2 = Class.forName(str, false, classLoader);
        d11.put(str, cls2);
        return cls2;
    }

    public static Class c(ClassLoader classLoader, String str) {
        try {
            return b(classLoader, str);
        } catch (ClassCastException e10) {
            throw new Fragment$InstantiationException(androidx.compose.foundation.text.o.C("Unable to instantiate fragment ", str, ": make sure class is a valid subclass of Fragment"), e10);
        } catch (ClassNotFoundException e11) {
            throw new Fragment$InstantiationException(androidx.compose.foundation.text.o.C("Unable to instantiate fragment ", str, ": make sure class name exists"), e11);
        }
    }

    public final H a(String str) {
        return H.instantiate(this.f12962a.x.f12946b, str, null);
    }
}
