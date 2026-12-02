package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class zt8 implements yw2, v83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ w73 f43929i;

    public zt8(w73 w73Var) {
        this.f43929i = w73Var;
    }

    @Override // p000.v83
    /* JADX INFO: renamed from: a */
    public final i83 mo2293a() {
        return this.f43929i;
    }

    @Override // p000.yw2
    /* JADX INFO: renamed from: b */
    public final /* synthetic */ float mo10983b() {
        return ((Number) this.f43929i.mo240b()).floatValue();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof yw2) || !(obj instanceof v83)) {
            return false;
        }
        return z14.m12812k(this.f43929i, ((v83) obj).mo2293a());
    }

    public final int hashCode() {
        return this.f43929i.hashCode();
    }
}
