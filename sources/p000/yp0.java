package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class yp0 {
    public static final xp0 Companion = new xp0();

    /* JADX INFO: renamed from: a */
    public final vp0 f42175a;

    /* JADX INFO: renamed from: b */
    public final oo0 f42176b;

    public /* synthetic */ yp0(int i, vp0 vp0Var, oo0 oo0Var) {
        if (3 != (i & 3)) {
            s85.m9651F(i, 3, wp0.f39090a.mo24e());
            throw null;
        }
        this.f42175a = vp0Var;
        this.f42176b = oo0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yp0)) {
            return false;
        }
        yp0 yp0Var = (yp0) obj;
        return z14.m12812k(this.f42175a, yp0Var.f42175a) && z14.m12812k(this.f42176b, yp0Var.f42176b);
    }

    public final int hashCode() {
        return this.f42176b.hashCode() + (this.f42175a.hashCode() * 31);
    }

    public final String toString() {
        return "BadgeInstanceDetails(instance=" + this.f42175a + ", drop=" + this.f42176b + ")";
    }
}
