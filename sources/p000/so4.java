package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class so4 extends uo4 {

    /* JADX INFO: renamed from: a */
    public final String f32632a;

    /* JADX INFO: renamed from: b */
    public final xw8 f32633b;

    public so4(String str, xw8 xw8Var) {
        this.f32632a = str;
        this.f32633b = xw8Var;
    }

    @Override // p000.uo4
    /* JADX INFO: renamed from: a */
    public final xw8 mo9909a() {
        return this.f32633b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof so4)) {
            return false;
        }
        so4 so4Var = (so4) obj;
        return this.f32632a.equals(so4Var.f32632a) && z14.m12812k(this.f32633b, so4Var.f32633b);
    }

    public final int hashCode() {
        int iHashCode = this.f32632a.hashCode() * 31;
        xw8 xw8Var = this.f32633b;
        return (iHashCode + (xw8Var != null ? xw8Var.hashCode() : 0)) * 31;
    }

    public final String toString() {
        return ml1.m7224l("LinkAnnotation.Clickable(tag=", this.f32632a, ")");
    }
}
