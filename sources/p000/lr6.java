package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class lr6 implements nr6 {

    /* JADX INFO: renamed from: i */
    public final String f20272i;

    /* JADX INFO: renamed from: j */
    public final ul6 f20273j;

    /* JADX INFO: renamed from: k */
    public final List f20274k;

    static {
        tl6 tl6Var = ul6.Companion;
    }

    public lr6(String str, ul6 ul6Var, List list) {
        str.getClass();
        ul6Var.getClass();
        this.f20272i = str;
        this.f20273j = ul6Var;
        this.f20274k = list;
    }

    @Override // p000.nr6
    /* JADX INFO: renamed from: a */
    public final List mo4699a() {
        return this.f20274k;
    }

    @Override // p000.nr6
    /* JADX INFO: renamed from: b */
    public final ul6 mo4700b() {
        return this.f20273j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lr6)) {
            return false;
        }
        lr6 lr6Var = (lr6) obj;
        return z14.m12812k(this.f20272i, lr6Var.f20272i) && z14.m12812k(this.f20273j, lr6Var.f20273j) && this.f20274k.equals(lr6Var.f20274k);
    }

    public final int hashCode() {
        return this.f20274k.hashCode() + ((this.f20273j.hashCode() + (this.f20272i.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "RequestIdReused(requestId=" + this.f20272i + ", confirmedOrder=" + this.f20273j + ", remainingOperations=" + this.f20274k + ")";
    }
}
