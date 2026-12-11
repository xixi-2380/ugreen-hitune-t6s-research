package com.ugreen.db.room.base;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public interface b {
    Object exists(Object obj, Continuation continuation);

    Object getItemId(Object obj, Continuation continuation);

    Object insert(Object obj, Continuation continuation);

    Object update(Object obj, Continuation continuation);
}
