package com.google.common.base;

import com.google.j2objc.annotations.RetainedWith;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class m implements p {
    private final boolean handleNullAutomatically = true;

    @RetainedWith
    private transient m reverse;

    public static <A, B> m from(p pVar, p pVar2) {
        return new Converter$FunctionBasedConverter(pVar, pVar2, null);
    }

    public static <T> m identity() {
        return (Converter$IdentityConverter) Converter$IdentityConverter.INSTANCE;
    }

    public final <C> m andThen(m mVar) {
        return doAndThen(mVar);
    }

    @Override // com.google.common.base.p
    @Deprecated
    public final Object apply(Object obj) {
        return convert(obj);
    }

    public final Object convert(Object obj) {
        return correctedDoForward(obj);
    }

    public Iterable<Object> convertAll(Iterable<Object> iterable) {
        y.l(iterable, "fromIterable");
        return new l(this, iterable);
    }

    public Object correctedDoBackward(Object obj) {
        if (!this.handleNullAutomatically) {
            return doBackward(obj);
        }
        if (obj == null) {
            return null;
        }
        Object objDoBackward = doBackward(obj);
        objDoBackward.getClass();
        return objDoBackward;
    }

    public Object correctedDoForward(Object obj) {
        if (!this.handleNullAutomatically) {
            return doForward(obj);
        }
        if (obj == null) {
            return null;
        }
        Object objDoForward = doForward(obj);
        objDoForward.getClass();
        return objDoForward;
    }

    public <C> m doAndThen(m mVar) {
        mVar.getClass();
        return new Converter$ConverterComposition(this, mVar);
    }

    public abstract Object doBackward(Object obj);

    public abstract Object doForward(Object obj);

    @Override // com.google.common.base.p
    public boolean equals(Object obj) {
        return super.equals(obj);
    }

    public m reverse() {
        m mVar = this.reverse;
        if (mVar != null) {
            return mVar;
        }
        Converter$ReverseConverter converter$ReverseConverter = new Converter$ReverseConverter(this);
        this.reverse = converter$ReverseConverter;
        return converter$ReverseConverter;
    }
}
