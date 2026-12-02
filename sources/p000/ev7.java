package p000;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ev7 implements kf4, Serializable {

    /* JADX INFO: renamed from: k */
    public static final /* synthetic */ long f8469k = t00.f33165a.objectFieldOffset(ev7.class.getDeclaredField("j"));

    /* JADX INFO: renamed from: i */
    public volatile w73 f8470i;

    /* JADX INFO: renamed from: j */
    public volatile Object f8471j;

    @Override // p000.kf4
    /* JADX INFO: renamed from: a */
    public final boolean mo3196a() {
        return this.f8471j != fv7.f10103h0;
    }

    @Override // p000.kf4
    public final Object getValue() {
        ev7 ev7Var;
        Object obj = this.f8471j;
        fv7 fv7Var = fv7.f10103h0;
        if (obj != fv7Var) {
            return obj;
        }
        w73 w73Var = this.f8470i;
        if (w73Var != null) {
            Object objMo240b = w73Var.mo240b();
            while (true) {
                ev7Var = this;
                if (t00.f33165a.compareAndSwapObject(ev7Var, f8469k, fv7Var, objMo240b)) {
                    ev7Var.f8470i = null;
                    return objMo240b;
                }
                if (t00.f33165a.getObjectVolatile(ev7Var, f8469k) == fv7Var) {
                    this = ev7Var;
                }
            }
        } else {
            ev7Var = this;
        }
        return ev7Var.f8471j;
    }

    public final String toString() {
        return mo3196a() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
