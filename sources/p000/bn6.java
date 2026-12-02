package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class bn6 {

    /* JADX INFO: renamed from: a */
    public final ul6 f2970a;

    /* JADX INFO: renamed from: b */
    public final List f2971b;

    public bn6(ul6 ul6Var, List list) {
        ul6Var.getClass();
        this.f2970a = ul6Var;
        this.f2971b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bn6)) {
            return false;
        }
        bn6 bn6Var = (bn6) obj;
        return z14.m12812k(this.f2970a, bn6Var.f2970a) && this.f2971b.equals(bn6Var.f2971b);
    }

    public final int hashCode() {
        return this.f2971b.hashCode() + (this.f2970a.hashCode() * 31);
    }

    public final String toString() {
        return "CompletedTrackEdits(initialOrder=" + this.f2970a + ", operations=" + this.f2971b + ")";
    }
}
