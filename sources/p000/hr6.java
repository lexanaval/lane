package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class hr6 implements nr6 {

    /* JADX INFO: renamed from: i */
    public final ul6 f13260i;

    /* JADX INFO: renamed from: j */
    public final List f13261j;

    static {
        tl6 tl6Var = ul6.Companion;
    }

    public hr6(ul6 ul6Var, List list) {
        ul6Var.getClass();
        this.f13260i = ul6Var;
        this.f13261j = list;
    }

    @Override // p000.nr6
    /* JADX INFO: renamed from: a */
    public final List mo4699a() {
        return this.f13261j;
    }

    @Override // p000.nr6
    /* JADX INFO: renamed from: b */
    public final ul6 mo4700b() {
        return this.f13260i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hr6)) {
            return false;
        }
        hr6 hr6Var = (hr6) obj;
        return z14.m12812k(this.f13260i, hr6Var.f13260i) && this.f13261j.equals(hr6Var.f13261j);
    }

    public final int hashCode() {
        return this.f13261j.hashCode() + (this.f13260i.hashCode() * 31);
    }

    public final String toString() {
        return "ConflictLimit(confirmedOrder=" + this.f13260i + ", remainingOperations=" + this.f13261j + ")";
    }
}
