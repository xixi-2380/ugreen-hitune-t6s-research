package p037cd;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Iterator;
import org.apache.commons.lang3.event.EventListenerSupport;
import p056e1.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class a implements InvocationHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14196a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f14197b;

    public /* synthetic */ a(Object obj, int i3) {
        this.f14196a = i3;
        this.f14197b = obj;
    }

    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
        switch (this.f14196a) {
            case 0:
                Iterator it = ((EventListenerSupport) this.f14197b).listeners.iterator();
                while (it.hasNext()) {
                    method.invoke(it.next(), objArr);
                }
                return null;
            default:
                try {
                    return Class.forName(method.getDeclaringClass().getName(), true, h.class.getClassLoader()).getDeclaredMethod(method.getName(), method.getParameterTypes()).invoke((h) this.f14197b, objArr);
                } catch (InvocationTargetException e10) {
                    throw e10.getTargetException();
                } catch (ReflectiveOperationException e11) {
                    throw new RuntimeException("Reflection failed for method " + method, e11);
                }
        }
    }
}
