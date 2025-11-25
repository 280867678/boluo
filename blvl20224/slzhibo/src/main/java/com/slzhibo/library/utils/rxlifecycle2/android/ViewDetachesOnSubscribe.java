package com.slzhibo.library.utils.rxlifecycle2.android;

import android.view.View;
import f.a.n;
import f.a.o;
import f.a.x.a;

/* loaded from: classes2.dex */
public final class ViewDetachesOnSubscribe implements o<Object> {
    public static final Object SIGNAL = new Object();
    public final View view;

    /* loaded from: classes2.dex */
    public class EmitterListener extends a implements View.OnAttachStateChangeListener {
        public final n<Object> emitter;

        public EmitterListener(n<Object> nVar) {
            this.emitter = nVar;
        }

        @Override // f.a.x.a
        public void onDispose() {
            ViewDetachesOnSubscribe.this.view.removeOnAttachStateChangeListener(this);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            this.emitter.onNext(ViewDetachesOnSubscribe.SIGNAL);
        }
    }

    public ViewDetachesOnSubscribe(View view) {
        this.view = view;
    }

    @Override // f.a.o
    public void subscribe(n<Object> nVar) throws Exception {
        a.verifyMainThread();
        EmitterListener emitterListener = new EmitterListener(nVar);
        nVar.setDisposable(emitterListener);
        this.view.addOnAttachStateChangeListener(emitterListener);
    }
}
