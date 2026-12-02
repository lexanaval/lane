package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ic9 extends r48 {

    /* JADX INFO: renamed from: a */
    public final String f14294a;

    /* JADX INFO: renamed from: b */
    public final u54 f14295b;

    public ic9(u54 u54Var, String str) {
        this.f14294a = str;
        this.f14295b = u54Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ic9)) {
            return false;
        }
        ic9 ic9Var = (ic9) obj;
        return z14.m12812k(this.f14294a, ic9Var.f14294a) && this.f14295b.equals(ic9Var.f14295b);
    }

    public final int hashCode() {
        String str = this.f14294a;
        return this.f14295b.f35127i.hashCode() + ((str == null ? 0 : str.hashCode()) * 31);
    }

    public final String toString() {
        return "UnknownServerEvent(type=" + this.f14294a + ", payload=" + this.f14295b + ")";
    }
}
