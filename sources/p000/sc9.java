package p000;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class sc9 implements kf4, Serializable {

    /* JADX INFO: renamed from: i */
    public w73 f32117i;

    /* JADX INFO: renamed from: j */
    public Object f32118j;

    @Override // p000.kf4
    /* JADX INFO: renamed from: a */
    public final boolean mo3196a() {
        return this.f32118j != fv7.f10103h0;
    }

    @Override // p000.kf4
    public final Object getValue() {
        Object obj = this.f32118j;
        if (obj != fv7.f10103h0) {
            return obj;
        }
        w73 w73Var = this.f32117i;
        w73Var.getClass();
        Object objMo240b = w73Var.mo240b();
        this.f32118j = objMo240b;
        this.f32117i = null;
        return objMo240b;
    }

    public final String toString() {
        return mo3196a() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
