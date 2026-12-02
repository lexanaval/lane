package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class kr6 implements nr6 {

    /* JADX INFO: renamed from: i */
    public final uk5 f18509i;

    /* JADX INFO: renamed from: j */
    public final ul6 f18510j;

    /* JADX INFO: renamed from: k */
    public final List f18511k;

    /* JADX INFO: renamed from: l */
    public final boolean f18512l;

    static {
        tl6 tl6Var = ul6.Companion;
    }

    public kr6(uk5 uk5Var, ul6 ul6Var, List list, boolean z) {
        uk5Var.getClass();
        list.getClass();
        this.f18509i = uk5Var;
        this.f18510j = ul6Var;
        this.f18511k = list;
        this.f18512l = z;
    }

    @Override // p000.nr6
    /* JADX INFO: renamed from: a */
    public final List mo4699a() {
        return this.f18511k;
    }

    @Override // p000.nr6
    /* JADX INFO: renamed from: b */
    public final ul6 mo4700b() {
        return this.f18510j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kr6)) {
            return false;
        }
        kr6 kr6Var = (kr6) obj;
        return z14.m12812k(this.f18509i, kr6Var.f18509i) && z14.m12812k(this.f18510j, kr6Var.f18510j) && z14.m12812k(this.f18511k, kr6Var.f18511k) && this.f18512l == kr6Var.f18512l;
    }

    public final int hashCode() {
        int iHashCode = this.f18509i.hashCode() * 31;
        ul6 ul6Var = this.f18510j;
        return Boolean.hashCode(this.f18512l) + wv8.m11682a((iHashCode + (ul6Var == null ? 0 : ul6Var.hashCode())) * 31, 31, this.f18511k);
    }

    public final String toString() {
        return "Network(error=" + this.f18509i + ", confirmedOrder=" + this.f18510j + ", remainingOperations=" + this.f18511k + ", outcomeUncertain=" + this.f18512l + ")";
    }

    public /* synthetic */ kr6(uk5 uk5Var, ul6 ul6Var, List list) {
        this(uk5Var, ul6Var, list, false);
    }
}
