package p000;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class rp8 implements kf4, Serializable {

    /* JADX INFO: renamed from: i */
    public w73 f30985i;

    /* JADX INFO: renamed from: j */
    public volatile Object f30986j;

    /* JADX INFO: renamed from: k */
    public final Object f30987k;

    public rp8(w73 w73Var) {
        w73Var.getClass();
        this.f30985i = w73Var;
        this.f30986j = fv7.f10103h0;
        this.f30987k = this;
    }

    @Override // p000.kf4
    /* JADX INFO: renamed from: a */
    public final boolean mo3196a() {
        return this.f30986j != fv7.f10103h0;
    }

    @Override // p000.kf4
    public final Object getValue() {
        Object objMo240b;
        Object obj = this.f30986j;
        fv7 fv7Var = fv7.f10103h0;
        if (obj != fv7Var) {
            return obj;
        }
        synchronized (this.f30987k) {
            objMo240b = this.f30986j;
            if (objMo240b == fv7Var) {
                w73 w73Var = this.f30985i;
                w73Var.getClass();
                objMo240b = w73Var.mo240b();
                this.f30986j = objMo240b;
                this.f30985i = null;
            }
        }
        return objMo240b;
    }

    public final String toString() {
        return mo3196a() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
