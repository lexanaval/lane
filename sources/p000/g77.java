package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class g77 {

    /* JADX INFO: renamed from: a */
    public final String f10679a;

    /* JADX INFO: renamed from: b */
    public final x67 f10680b;

    public g77(String str, x67 x67Var) {
        str.getClass();
        x67Var.getClass();
        this.f10679a = str;
        this.f10680b = x67Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g77)) {
            return false;
        }
        g77 g77Var = (g77) obj;
        return z14.m12812k(this.f10679a, g77Var.f10679a) && this.f10680b == g77Var.f10680b;
    }

    public final int hashCode() {
        return this.f10680b.hashCode() + (this.f10679a.hashCode() * 31);
    }

    public final String toString() {
        return "Target(laneId=" + this.f10679a + ", kind=" + this.f10680b + ")";
    }
}
