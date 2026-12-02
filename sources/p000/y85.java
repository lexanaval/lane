package p000;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class y85 {

    /* JADX INFO: renamed from: a */
    public final oq3 f41516a;

    /* JADX INFO: renamed from: b */
    public final Map f41517b;

    public y85(oq3 oq3Var, Map map) {
        this.f41516a = oq3Var;
        this.f41517b = fy5.m3807Q(map);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y85)) {
            return false;
        }
        y85 y85Var = (y85) obj;
        return z14.m12812k(this.f41516a, y85Var.f41516a) && z14.m12812k(this.f41517b, y85Var.f41517b);
    }

    public final int hashCode() {
        return this.f41517b.hashCode() + (this.f41516a.hashCode() * 31);
    }

    public final String toString() {
        return "Value(image=" + this.f41516a + ", extras=" + this.f41517b + ")";
    }
}
