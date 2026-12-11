package org.apache.commons.lang3.event;

import androidx.compose.foundation.text.o;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.apache.commons.lang3.b;
import p037cd.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public class EventListenerSupport<L> implements Serializable {
    private static final long serialVersionUID = 3593265990380473632L;
    private List<L> listeners;
    private transient L[] prototypeArray;
    private transient L proxy;

    public EventListenerSupport(Class<L> cls) {
        this(cls, Thread.currentThread().getContextClassLoader());
    }

    public static <T> EventListenerSupport<T> create(Class<T> cls) {
        return new EventListenerSupport<>(cls);
    }

    private void createProxy(Class<L> cls, ClassLoader classLoader) {
        this.proxy = cls.cast(Proxy.newProxyInstance(classLoader, new Class[]{cls}, createInvocationHandler()));
    }

    private void initializeTransientFields(Class<L> cls, ClassLoader classLoader) {
        this.prototypeArray = (L[]) ((Object[]) Array.newInstance((Class<?>) cls, 0));
        createProxy(cls, classLoader);
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        Object[] objArr = (Object[]) objectInputStream.readObject();
        this.listeners = new CopyOnWriteArrayList(objArr);
        initializeTransientFields(objArr.getClass().getComponentType(), Thread.currentThread().getContextClassLoader());
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        ArrayList arrayList = new ArrayList();
        ObjectOutputStream objectOutputStream2 = new ObjectOutputStream(new ByteArrayOutputStream());
        for (L l3 : this.listeners) {
            try {
                objectOutputStream2.writeObject(l3);
                arrayList.add(l3);
            } catch (IOException unused) {
                objectOutputStream2 = new ObjectOutputStream(new ByteArrayOutputStream());
            }
        }
        objectOutputStream.writeObject(arrayList.toArray(this.prototypeArray));
    }

    public void addListener(L l3) {
        addListener(l3, true);
    }

    public InvocationHandler createInvocationHandler() {
        return new a(this, 0);
    }

    public L fire() {
        return this.proxy;
    }

    public int getListenerCount() {
        return this.listeners.size();
    }

    public L[] getListeners() {
        return (L[]) this.listeners.toArray(this.prototypeArray);
    }

    public void removeListener(L l3) {
        b.a(l3, "listener", new Object[0]);
        this.listeners.remove(l3);
    }

    public EventListenerSupport(Class<L> cls, ClassLoader classLoader) {
        this();
        b.a(cls, "listenerInterface", new Object[0]);
        b.a(classLoader, "classLoader", new Object[0]);
        boolean zIsInterface = cls.isInterface();
        String name = cls.getName();
        if (!zIsInterface) {
            throw new IllegalArgumentException(o.C("Class ", name, " is not an interface"));
        }
        initializeTransientFields(cls, classLoader);
    }

    public void addListener(L l3, boolean z10) {
        b.a(l3, "listener", new Object[0]);
        if (z10 || !this.listeners.contains(l3)) {
            this.listeners.add(l3);
        }
    }

    private EventListenerSupport() {
        this.listeners = new CopyOnWriteArrayList();
    }
}
