package com.google.common.reflect;

import com.google.common.collect.C1196c1;
import com.google.common.collect.C1216g1;
import com.google.common.collect.C1290v1;
import com.google.common.collect.D0;
import com.google.common.collect.E1;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.M0;
import com.google.common.collect.Y0;
import com.google.common.collect.n4;
import java.io.Serializable;
import java.lang.reflect.Constructor;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class TypeToken<T> extends b implements Serializable {
    private static final long serialVersionUID = 3637540370352322684L;
    private transient j covariantTypeResolver;
    private transient j invariantTypeResolver;
    private final Type runtimeType;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public final class ClassSet extends TypeToken<T>.TypeSet {
        private static final long serialVersionUID = 0;
        private transient ImmutableSet<TypeToken<? super T>> classes;

        private ClassSet() {
            super();
        }

        private Object readResolve() {
            return TypeToken.this.getTypes().classes();
        }

        @Override // com.google.common.reflect.TypeToken.TypeSet
        public TypeToken<T>.TypeSet interfaces() {
            throw new UnsupportedOperationException("classes().interfaces() not supported.");
        }

        @Override // com.google.common.reflect.TypeToken.TypeSet
        public Set<Class<? super T>> rawTypes() {
            return ImmutableSet.copyOf((Collection) new p(r.f22061b).b(TypeToken.this.getRawTypes()));
        }

        public /* synthetic */ ClassSet(TypeToken typeToken, k kVar) {
            this();
        }

        @Override // com.google.common.reflect.TypeToken.TypeSet, com.google.common.collect.M0, com.google.common.collect.E0, com.google.common.collect.K0
        public Set<TypeToken<? super T>> delegate() {
            ImmutableSet<TypeToken<? super T>> immutableSet = this.classes;
            if (immutableSet != null) {
                return immutableSet;
            }
            D0 d0A = D0.a(new p(r.f22060a).b(ImmutableList.of(TypeToken.this)));
            TypeFilter typeFilter = TypeFilter.IGNORE_TYPE_VARIABLE_OR_WILDCARD;
            Iterable iterable = (Iterable) d0A.f21653a.or(d0A);
            iterable.getClass();
            typeFilter.getClass();
            D0 d0A2 = D0.a(new E1(iterable, typeFilter, 0));
            ImmutableSet<TypeToken<? super T>> immutableSetCopyOf = ImmutableSet.copyOf((Iterable) d0A2.f21653a.or(d0A2));
            this.classes = immutableSetCopyOf;
            return immutableSetCopyOf;
        }

        @Override // com.google.common.reflect.TypeToken.TypeSet
        public TypeToken<T>.TypeSet classes() {
            return this;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static final class SimpleTypeToken<T> extends TypeToken<T> {
        private static final long serialVersionUID = 0;

        public SimpleTypeToken(Type type) {
            super(type, null);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public enum TypeFilter implements com.google.common.base.w {
        IGNORE_TYPE_VARIABLE_OR_WILDCARD { // from class: com.google.common.reflect.TypeToken.TypeFilter.1
            @Override // com.google.common.reflect.TypeToken.TypeFilter, com.google.common.base.w
            public boolean apply(TypeToken<?> typeToken) {
                return ((((TypeToken) typeToken).runtimeType instanceof TypeVariable) || (((TypeToken) typeToken).runtimeType instanceof WildcardType)) ? false : true;
            }
        },
        INTERFACE_ONLY { // from class: com.google.common.reflect.TypeToken.TypeFilter.2
            @Override // com.google.common.reflect.TypeToken.TypeFilter, com.google.common.base.w
            public boolean apply(TypeToken<?> typeToken) {
                return typeToken.getRawType().isInterface();
            }
        };

        @Override // com.google.common.base.w
        public abstract /* synthetic */ boolean apply(Object obj);

        /* synthetic */ TypeFilter(k kVar) {
            this();
        }
    }

    public TypeToken() {
        Type typeCapture = capture();
        this.runtimeType = typeCapture;
        com.google.common.base.y.p(typeCapture, "Cannot construct a TypeToken for a type variable.\nYou probably meant to call new TypeToken<%s>(getClass()) that can resolve the type variable for you.\nIf you do need to create a TypeToken of a type variable, please use TypeToken.of() instead.", !(typeCapture instanceof TypeVariable));
    }

    private static m any(Type[] typeArr) {
        return new m(typeArr, true);
    }

    private TypeToken<? super T> boundAsSuperclass(Type type) {
        TypeToken<? super T> typeToken = (TypeToken<? super T>) of(type);
        if (typeToken.getRawType().isInterface()) {
            return null;
        }
        return typeToken;
    }

    private ImmutableList<TypeToken<? super T>> boundsAsInterfaces(Type[] typeArr) {
        Y0 y0Builder = ImmutableList.builder();
        for (Type type : typeArr) {
            TypeToken<?> typeTokenOf = of(type);
            if (typeTokenOf.getRawType().isInterface()) {
                y0Builder.d(typeTokenOf);
            }
        }
        return y0Builder.b();
    }

    private static Type canonicalizeTypeArg(TypeVariable<?> typeVariable, Type type) {
        return type instanceof WildcardType ? canonicalizeWildcardType(typeVariable, (WildcardType) type) : canonicalizeWildcardsInType(type);
    }

    private static WildcardType canonicalizeWildcardType(TypeVariable<?> typeVariable, WildcardType wildcardType) {
        Type[] bounds = typeVariable.getBounds();
        ArrayList arrayList = new ArrayList();
        for (Type type : wildcardType.getUpperBounds()) {
            if (!any(bounds).a(type)) {
                arrayList.add(canonicalizeWildcardsInType(type));
            }
        }
        return new Types$WildcardTypeImpl(wildcardType.getLowerBounds(), (Type[]) arrayList.toArray(new Type[0]));
    }

    private static ParameterizedType canonicalizeWildcardsInParameterizedType(ParameterizedType parameterizedType) {
        Class cls = (Class) parameterizedType.getRawType();
        TypeVariable<Class<T>>[] typeParameters = cls.getTypeParameters();
        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
        for (int i3 = 0; i3 < actualTypeArguments.length; i3++) {
            actualTypeArguments[i3] = canonicalizeTypeArg(typeParameters[i3], actualTypeArguments[i3]);
        }
        return z.f(parameterizedType.getOwnerType(), cls, actualTypeArguments);
    }

    private static Type canonicalizeWildcardsInType(Type type) {
        if (type instanceof ParameterizedType) {
            return canonicalizeWildcardsInParameterizedType((ParameterizedType) type);
        }
        return type instanceof GenericArrayType ? z.d(canonicalizeWildcardsInType(((GenericArrayType) type).getGenericComponentType())) : type;
    }

    private static m every(Type[] typeArr) {
        return new m(typeArr, false);
    }

    private TypeToken<? extends T> getArraySubtype(Class<?> cls) {
        Class<?> componentType = cls.getComponentType();
        if (componentType != null) {
            TypeToken<?> componentType2 = getComponentType();
            Objects.requireNonNull(componentType2);
            return (TypeToken<? extends T>) of(newArrayClassOrGenericArrayType(componentType2.getSubtype(componentType).runtimeType));
        }
        throw new IllegalArgumentException(cls + " does not appear to be a subtype of " + this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private TypeToken<? super T> getArraySupertype(Class<? super T> cls) {
        TypeToken<?> componentType = getComponentType();
        if (componentType != 0) {
            Class<?> componentType2 = cls.getComponentType();
            Objects.requireNonNull(componentType2);
            return (TypeToken<? super T>) of(newArrayClassOrGenericArrayType(componentType.getSupertype(componentType2).runtimeType));
        }
        throw new IllegalArgumentException(cls + " isn't a super type of " + this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public j getCovariantTypeResolver() {
        boolean zA;
        j jVar = this.covariantTypeResolver;
        if (jVar != null) {
            return jVar;
        }
        Type type = this.runtimeType;
        int i3 = 29;
        G1.d dVar = new G1.d(29);
        type.getClass();
        e eVar = new e();
        eVar.x1(type);
        ImmutableMap immutableMapCopyOf = ImmutableMap.copyOf((Map) eVar.f22049d);
        C1216g1 c1216g1Builder = ImmutableMap.builder();
        c1216g1Builder.i((ImmutableMap) dVar.f2105b);
        Iterator it = immutableMapCopyOf.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            g gVar = (g) entry.getKey();
            Type type2 = (Type) entry.getValue();
            if (type2 instanceof TypeVariable) {
                zA = gVar.a((TypeVariable) type2);
            } else {
                gVar.getClass();
                zA = false;
            }
            com.google.common.base.y.i(!zA, "Type variable %s bound to itself", gVar);
            c1216g1Builder.g(gVar, type2);
        }
        j jVar2 = new j(new G1.d(c1216g1Builder.d(), i3));
        this.covariantTypeResolver = jVar2;
        return jVar2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public j getInvariantTypeResolver() {
        boolean zA;
        j jVar = this.invariantTypeResolver;
        if (jVar != null) {
            return jVar;
        }
        Type typeA = i.f22052b.a(this.runtimeType);
        ImmutableMap immutableMapOf = ImmutableMap.of();
        typeA.getClass();
        e eVar = new e();
        eVar.x1(typeA);
        ImmutableMap immutableMapCopyOf = ImmutableMap.copyOf((Map) eVar.f22049d);
        C1216g1 c1216g1Builder = ImmutableMap.builder();
        c1216g1Builder.i(immutableMapOf);
        Iterator it = immutableMapCopyOf.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            g gVar = (g) entry.getKey();
            Type type = (Type) entry.getValue();
            if (type instanceof TypeVariable) {
                zA = gVar.a((TypeVariable) type);
            } else {
                gVar.getClass();
                zA = false;
            }
            com.google.common.base.y.i(!zA, "Type variable %s bound to itself", gVar);
            c1216g1Builder.g(gVar, type);
        }
        j jVar2 = new j(new G1.d(c1216g1Builder.d(), 29));
        this.invariantTypeResolver = jVar2;
        return jVar2;
    }

    private Type getOwnerTypeIfPresent() {
        Type type = this.runtimeType;
        if (type instanceof ParameterizedType) {
            return ((ParameterizedType) type).getOwnerType();
        }
        if (type instanceof Class) {
            return ((Class) type).getEnclosingClass();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ImmutableSet<Class<? super T>> getRawTypes() {
        C1290v1 c1290v1Builder = ImmutableSet.builder();
        new e(c1290v1Builder, 2).x1(this.runtimeType);
        return c1290v1Builder.b();
    }

    private TypeToken<? extends T> getSubtypeFromLowerBounds(Class<?> cls, Type[] typeArr) {
        if (typeArr.length > 0) {
            return (TypeToken<? extends T>) of(typeArr[0]).getSubtype(cls);
        }
        throw new IllegalArgumentException(cls + " isn't a subclass of " + this);
    }

    private TypeToken<? super T> getSupertypeFromUpperBounds(Class<? super T> cls, Type[] typeArr) {
        for (Type type : typeArr) {
            TypeToken<?> typeTokenOf = of(type);
            if (typeTokenOf.isSubtypeOf(cls)) {
                return (TypeToken<? super T>) typeTokenOf.getSupertype(cls);
            }
        }
        throw new IllegalArgumentException(cls + " isn't a super type of " + this);
    }

    private boolean is(Type type, TypeVariable<?> typeVariable) {
        if (this.runtimeType.equals(type)) {
            return true;
        }
        if (!(type instanceof WildcardType)) {
            return canonicalizeWildcardsInType(this.runtimeType).equals(canonicalizeWildcardsInType(type));
        }
        WildcardType wildcardTypeCanonicalizeWildcardType = canonicalizeWildcardType(typeVariable, (WildcardType) type);
        m mVarEvery = every(wildcardTypeCanonicalizeWildcardType.getUpperBounds());
        Type type2 = this.runtimeType;
        boolean z10 = mVarEvery.f22057b;
        TypeToken<?> typeTokenOf = of(type2);
        Type[] typeArr = mVarEvery.f22056a;
        int length = typeArr.length;
        int i3 = 0;
        while (true) {
            if (i3 >= length) {
                z10 = !z10;
                break;
            }
            if (typeTokenOf.isSubtypeOf(typeArr[i3]) == z10) {
                break;
            }
            i3++;
        }
        return z10 && every(wildcardTypeCanonicalizeWildcardType.getLowerBounds()).a(this.runtimeType);
    }

    private boolean isOwnedBySubtypeOf(Type type) {
        Iterator<Object> it = getTypes().iterator();
        while (it.hasNext()) {
            Type ownerTypeIfPresent = ((TypeToken) it.next()).getOwnerTypeIfPresent();
            if (ownerTypeIfPresent != null && of(ownerTypeIfPresent).isSubtypeOf(type)) {
                return true;
            }
        }
        return false;
    }

    private boolean isSubtypeOfArrayType(GenericArrayType genericArrayType) {
        Type type = this.runtimeType;
        if (!(type instanceof Class)) {
            if (type instanceof GenericArrayType) {
                return of(((GenericArrayType) type).getGenericComponentType()).isSubtypeOf(genericArrayType.getGenericComponentType());
            }
            return false;
        }
        Class cls = (Class) type;
        if (cls.isArray()) {
            return of((Class) cls.getComponentType()).isSubtypeOf(genericArrayType.getGenericComponentType());
        }
        return false;
    }

    private boolean isSubtypeOfParameterizedType(ParameterizedType parameterizedType) {
        Class<? super Object> rawType = of(parameterizedType).getRawType();
        if (!someRawTypeIsSubclassOf(rawType)) {
            return false;
        }
        TypeVariable<Class<? super Object>>[] typeParameters = rawType.getTypeParameters();
        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
        for (int i3 = 0; i3 < typeParameters.length; i3++) {
            if (!of(getCovariantTypeResolver().b(typeParameters[i3])).is(actualTypeArguments[i3], typeParameters[i3])) {
                return false;
            }
        }
        return Modifier.isStatic(((Class) parameterizedType.getRawType()).getModifiers()) || parameterizedType.getOwnerType() == null || isOwnedBySubtypeOf(parameterizedType.getOwnerType());
    }

    private boolean isSupertypeOfArray(GenericArrayType genericArrayType) {
        Type type = this.runtimeType;
        if (type instanceof Class) {
            Class cls = (Class) type;
            return !cls.isArray() ? cls.isAssignableFrom(Object[].class) : of(genericArrayType.getGenericComponentType()).isSubtypeOf(cls.getComponentType());
        }
        if (type instanceof GenericArrayType) {
            return of(genericArrayType.getGenericComponentType()).isSubtypeOf(((GenericArrayType) this.runtimeType).getGenericComponentType());
        }
        return false;
    }

    private boolean isWrapper() {
        return com.google.common.primitives.i.f22043b.keySet().contains(this.runtimeType);
    }

    private static Type newArrayClassOrGenericArrayType(Type type) {
        return Types$JavaVersion.JAVA7.newArrayType(type);
    }

    public static <T> TypeToken<T> of(Class<T> cls) {
        return new SimpleTypeToken(cls);
    }

    private TypeToken<?> resolveSupertype(Type type) {
        TypeToken<?> typeTokenOf = of(getCovariantTypeResolver().b(type));
        typeTokenOf.covariantTypeResolver = this.covariantTypeResolver;
        typeTokenOf.invariantTypeResolver = this.invariantTypeResolver;
        return typeTokenOf;
    }

    private Type resolveTypeArgsForSubclass(Class<?> cls) {
        boolean zA;
        if ((this.runtimeType instanceof Class) && (cls.getTypeParameters().length == 0 || getRawType().getTypeParameters().length != 0)) {
            return cls;
        }
        TypeToken genericType = toGenericType(cls);
        Type type = genericType.getSupertype(getRawType()).runtimeType;
        ImmutableMap immutableMapOf = ImmutableMap.of();
        Type type2 = this.runtimeType;
        HashMap map = new HashMap();
        type.getClass();
        type2.getClass();
        j.a(map, type, type2);
        C1216g1 c1216g1Builder = ImmutableMap.builder();
        c1216g1Builder.i(immutableMapOf);
        for (Map.Entry entry : map.entrySet()) {
            g gVar = (g) entry.getKey();
            Type type3 = (Type) entry.getValue();
            if (type3 instanceof TypeVariable) {
                zA = gVar.a((TypeVariable) type3);
            } else {
                gVar.getClass();
                zA = false;
            }
            com.google.common.base.y.i(!zA, "Type variable %s bound to itself", gVar);
            c1216g1Builder.g(gVar, type3);
        }
        return new j(new G1.d(c1216g1Builder.d(), 29)).b(genericType.runtimeType);
    }

    private boolean someRawTypeIsSubclassOf(Class<?> cls) {
        n4 it = getRawTypes().iterator();
        while (it.hasNext()) {
            if (cls.isAssignableFrom((Class) it.next())) {
                return true;
            }
        }
        return false;
    }

    public static <T> TypeToken<? extends T> toGenericType(Class<T> cls) {
        if (cls.isArray()) {
            return (TypeToken<? extends T>) of(z.d(toGenericType(cls.getComponentType()).runtimeType));
        }
        TypeVariable<Class<T>>[] typeParameters = cls.getTypeParameters();
        Type type = (!cls.isMemberClass() || Modifier.isStatic(cls.getModifiers())) ? null : toGenericType(cls.getEnclosingClass()).runtimeType;
        return (typeParameters.length > 0 || !(type == null || type == cls.getEnclosingClass())) ? (TypeToken<? extends T>) of(z.f(type, cls, typeParameters)) : of((Class) cls);
    }

    public final a constructor(Constructor<?> constructor) {
        com.google.common.base.y.j(constructor.getDeclaringClass() == getRawType(), "%s not declared by %s", constructor, getRawType());
        return new l(this, constructor);
    }

    public boolean equals(Object obj) {
        if (obj instanceof TypeToken) {
            return this.runtimeType.equals(((TypeToken) obj).runtimeType);
        }
        return false;
    }

    public final TypeToken<?> getComponentType() {
        Type typeC = z.c(this.runtimeType);
        if (typeC == null) {
            return null;
        }
        return of(typeC);
    }

    public final ImmutableList<TypeToken<? super T>> getGenericInterfaces() {
        Type type = this.runtimeType;
        if (type instanceof TypeVariable) {
            return boundsAsInterfaces(((TypeVariable) type).getBounds());
        }
        if (type instanceof WildcardType) {
            return boundsAsInterfaces(((WildcardType) type).getUpperBounds());
        }
        C1196c1 c1196c1Builder = ImmutableList.builder();
        for (Type type2 : getRawType().getGenericInterfaces()) {
            c1196c1Builder.d(resolveSupertype(type2));
        }
        return c1196c1Builder.b();
    }

    public final TypeToken<? super T> getGenericSuperclass() {
        Type type = this.runtimeType;
        if (type instanceof TypeVariable) {
            return boundAsSuperclass(((TypeVariable) type).getBounds()[0]);
        }
        if (type instanceof WildcardType) {
            return boundAsSuperclass(((WildcardType) type).getUpperBounds()[0]);
        }
        Type genericSuperclass = getRawType().getGenericSuperclass();
        if (genericSuperclass == null) {
            return null;
        }
        return (TypeToken<? super T>) resolveSupertype(genericSuperclass);
    }

    public final Class<? super T> getRawType() {
        return (Class) getRawTypes().iterator().next();
    }

    public final TypeToken<? extends T> getSubtype(Class<?> cls) {
        com.google.common.base.y.i(!(this.runtimeType instanceof TypeVariable), "Cannot get subtype of type variable <%s>", this);
        Type type = this.runtimeType;
        if (type instanceof WildcardType) {
            return getSubtypeFromLowerBounds(cls, ((WildcardType) type).getLowerBounds());
        }
        if (isArray()) {
            return getArraySubtype(cls);
        }
        com.google.common.base.y.j(getRawType().isAssignableFrom(cls), "%s isn't a subclass of %s", cls, this);
        TypeToken<? extends T> typeToken = (TypeToken<? extends T>) of(resolveTypeArgsForSubclass(cls));
        com.google.common.base.y.j(typeToken.isSubtypeOf((TypeToken<?>) this), "%s does not appear to be a subtype of %s", typeToken, this);
        return typeToken;
    }

    public final TypeToken<? super T> getSupertype(Class<? super T> cls) {
        com.google.common.base.y.j(someRawTypeIsSubclassOf(cls), "%s is not a super class of %s", cls, this);
        Type type = this.runtimeType;
        if (type instanceof TypeVariable) {
            return getSupertypeFromUpperBounds(cls, ((TypeVariable) type).getBounds());
        }
        if (type instanceof WildcardType) {
            return getSupertypeFromUpperBounds(cls, ((WildcardType) type).getUpperBounds());
        }
        return cls.isArray() ? getArraySupertype(cls) : (TypeToken<? super T>) resolveSupertype(toGenericType(cls).runtimeType);
    }

    public final Type getType() {
        return this.runtimeType;
    }

    public final TypeToken<T>.TypeSet getTypes() {
        return new TypeSet();
    }

    public int hashCode() {
        return this.runtimeType.hashCode();
    }

    public final boolean isArray() {
        return getComponentType() != null;
    }

    public final boolean isPrimitive() {
        Type type = this.runtimeType;
        return (type instanceof Class) && ((Class) type).isPrimitive();
    }

    public final boolean isSubtypeOf(TypeToken<?> typeToken) {
        return isSubtypeOf(typeToken.getType());
    }

    public final boolean isSupertypeOf(TypeToken<?> typeToken) {
        return typeToken.isSubtypeOf(getType());
    }

    public final a method(Method method) {
        com.google.common.base.y.j(someRawTypeIsSubclassOf(method.getDeclaringClass()), "%s not declared by %s", method, this);
        return new k(this, method);
    }

    public final TypeToken<T> rejectTypeVariables() {
        new e(this, 1).x1(this.runtimeType);
        return this;
    }

    public final TypeToken<?> resolveType(Type type) {
        type.getClass();
        return of(getInvariantTypeResolver().b(type));
    }

    public String toString() {
        Type type = this.runtimeType;
        com.google.common.base.s sVar = z.f22069a;
        return type instanceof Class ? ((Class) type).getName() : type.toString();
    }

    public final TypeToken<T> unwrap() {
        if (!isWrapper()) {
            return this;
        }
        Class cls = (Class) this.runtimeType;
        Map map = com.google.common.primitives.i.f22042a;
        cls.getClass();
        Class cls2 = (Class) com.google.common.primitives.i.f22043b.get(cls);
        if (cls2 != null) {
            cls = cls2;
        }
        return of(cls);
    }

    public final <X> TypeToken<T> where(c cVar, TypeToken<X> typeToken) {
        new G1.d(29);
        throw null;
    }

    public final TypeToken<T> wrap() {
        if (!isPrimitive()) {
            return this;
        }
        Class cls = (Class) this.runtimeType;
        Map map = com.google.common.primitives.i.f22042a;
        cls.getClass();
        Class cls2 = (Class) com.google.common.primitives.i.f22042a.get(cls);
        if (cls2 != null) {
            cls = cls2;
        }
        return of(cls);
    }

    public Object writeReplace() {
        return of(new j().b(this.runtimeType));
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public final class InterfaceSet extends TypeToken<T>.TypeSet {
        private static final long serialVersionUID = 0;
        private final transient TypeToken<T>.TypeSet allTypes;
        private transient ImmutableSet<TypeToken<? super T>> interfaces;

        public InterfaceSet(TypeToken<T>.TypeSet typeSet) {
            super();
            this.allTypes = typeSet;
        }

        private Object readResolve() {
            return TypeToken.this.getTypes().interfaces();
        }

        @Override // com.google.common.reflect.TypeToken.TypeSet
        public TypeToken<T>.TypeSet classes() {
            throw new UnsupportedOperationException("interfaces().classes() not supported.");
        }

        @Override // com.google.common.reflect.TypeToken.TypeSet
        public Set<Class<? super T>> rawTypes() {
            D0 d0A = D0.a(r.f22061b.b(TypeToken.this.getRawTypes()));
            n nVar = new n();
            Iterable iterable = (Iterable) d0A.f21653a.or(d0A);
            iterable.getClass();
            D0 d0A2 = D0.a(new E1(iterable, nVar, 0));
            return ImmutableSet.copyOf((Iterable) d0A2.f21653a.or(d0A2));
        }

        @Override // com.google.common.reflect.TypeToken.TypeSet, com.google.common.collect.M0, com.google.common.collect.E0, com.google.common.collect.K0
        public Set<TypeToken<? super T>> delegate() {
            ImmutableSet<TypeToken<? super T>> immutableSet = this.interfaces;
            if (immutableSet != null) {
                return immutableSet;
            }
            D0 d0A = D0.a(this.allTypes);
            TypeFilter typeFilter = TypeFilter.INTERFACE_ONLY;
            Iterable iterable = (Iterable) d0A.f21653a.or(d0A);
            iterable.getClass();
            typeFilter.getClass();
            D0 d0A2 = D0.a(new E1(iterable, typeFilter, 0));
            ImmutableSet<TypeToken<? super T>> immutableSetCopyOf = ImmutableSet.copyOf((Iterable) d0A2.f21653a.or(d0A2));
            this.interfaces = immutableSetCopyOf;
            return immutableSetCopyOf;
        }

        @Override // com.google.common.reflect.TypeToken.TypeSet
        public TypeToken<T>.TypeSet interfaces() {
            return this;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public class TypeSet extends M0 implements Serializable {
        private static final long serialVersionUID = 0;
        private transient ImmutableSet<TypeToken<? super T>> types;

        public TypeSet() {
        }

        public TypeToken<T>.TypeSet classes() {
            return new ClassSet(TypeToken.this, null);
        }

        public TypeToken<T>.TypeSet interfaces() {
            return new InterfaceSet(this);
        }

        public Set<Class<? super T>> rawTypes() {
            return ImmutableSet.copyOf((Collection) r.f22061b.b(TypeToken.this.getRawTypes()));
        }

        @Override // com.google.common.collect.M0, com.google.common.collect.E0, com.google.common.collect.K0
        public Set<TypeToken<? super T>> delegate() {
            ImmutableSet<TypeToken<? super T>> immutableSet = this.types;
            if (immutableSet != null) {
                return immutableSet;
            }
            D0 d0A = D0.a(r.f22060a.b(ImmutableList.of(TypeToken.this)));
            TypeFilter typeFilter = TypeFilter.IGNORE_TYPE_VARIABLE_OR_WILDCARD;
            Iterable iterable = (Iterable) d0A.f21653a.or(d0A);
            iterable.getClass();
            typeFilter.getClass();
            D0 d0A2 = D0.a(new E1(iterable, typeFilter, 0));
            ImmutableSet<TypeToken<? super T>> immutableSetCopyOf = ImmutableSet.copyOf((Iterable) d0A2.f21653a.or(d0A2));
            this.types = immutableSetCopyOf;
            return immutableSetCopyOf;
        }
    }

    public static TypeToken<?> of(Type type) {
        return new SimpleTypeToken(type);
    }

    public final boolean isSubtypeOf(Type type) {
        type.getClass();
        if (type instanceof WildcardType) {
            m mVarAny = any(((WildcardType) type).getLowerBounds());
            Type type2 = this.runtimeType;
            boolean z10 = mVarAny.f22057b;
            TypeToken<?> typeTokenOf = of(type2);
            for (Type type3 : mVarAny.f22056a) {
                if (typeTokenOf.isSubtypeOf(type3) == z10) {
                    return z10;
                }
            }
            return !z10;
        }
        Type type4 = this.runtimeType;
        if (type4 instanceof WildcardType) {
            return any(((WildcardType) type4).getUpperBounds()).a(type);
        }
        if (!(type4 instanceof TypeVariable)) {
            if (type4 instanceof GenericArrayType) {
                return of(type).isSupertypeOfArray((GenericArrayType) this.runtimeType);
            }
            if (type instanceof Class) {
                return someRawTypeIsSubclassOf((Class) type);
            }
            if (type instanceof ParameterizedType) {
                return isSubtypeOfParameterizedType((ParameterizedType) type);
            }
            if (type instanceof GenericArrayType) {
                return isSubtypeOfArrayType((GenericArrayType) type);
            }
        } else if (type4.equals(type) || any(((TypeVariable) this.runtimeType).getBounds()).a(type)) {
            return true;
        }
        return false;
    }

    public final boolean isSupertypeOf(Type type) {
        return of(type).isSubtypeOf(getType());
    }

    public final <X> TypeToken<T> where(c cVar, Class<X> cls) {
        return where(cVar, of((Class) cls));
    }

    public TypeToken(Class<?> cls) {
        boolean zA;
        Type typeCapture = capture();
        if (typeCapture instanceof Class) {
            this.runtimeType = typeCapture;
            return;
        }
        int i3 = 29;
        G1.d dVar = new G1.d(29);
        cls.getClass();
        e eVar = new e();
        eVar.x1(cls);
        ImmutableMap immutableMapCopyOf = ImmutableMap.copyOf((Map) eVar.f22049d);
        C1216g1 c1216g1Builder = ImmutableMap.builder();
        c1216g1Builder.i((ImmutableMap) dVar.f2105b);
        Iterator it = immutableMapCopyOf.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            g gVar = (g) entry.getKey();
            Type type = (Type) entry.getValue();
            if (type instanceof TypeVariable) {
                zA = gVar.a((TypeVariable) type);
            } else {
                gVar.getClass();
                zA = false;
            }
            com.google.common.base.y.i(!zA, "Type variable %s bound to itself", gVar);
            c1216g1Builder.g(gVar, type);
        }
        this.runtimeType = new j(new G1.d(c1216g1Builder.d(), i3)).b(typeCapture);
    }

    private TypeToken(Type type) {
        type.getClass();
        this.runtimeType = type;
    }

    public /* synthetic */ TypeToken(Type type, k kVar) {
        this(type);
    }
}
