package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class kc6 {

    /* JADX INFO: renamed from: a */
    public final jc6 f17607a;

    /* JADX INFO: renamed from: b */
    public final jc6 f17608b;

    /* JADX INFO: renamed from: c */
    public final int f17609c;

    public kc6(jc6 jc6Var, jc6 jc6Var2, int i) {
        this.f17607a = jc6Var;
        this.f17608b = jc6Var2;
        this.f17609c = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kc6)) {
            return false;
        }
        kc6 kc6Var = (kc6) obj;
        return z14.m12812k(this.f17607a, kc6Var.f17607a) && z14.m12812k(this.f17608b, kc6Var.f17608b) && this.f17609c == kc6Var.f17609c;
    }

    public final int hashCode() {
        jc6 jc6Var = this.f17607a;
        int iHashCode = (jc6Var == null ? 0 : jc6Var.hashCode()) * 31;
        jc6 jc6Var2 = this.f17608b;
        return Integer.hashCode(this.f17609c) + ((iHashCode + (jc6Var2 != null ? jc6Var2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PlayerArtworkNeighbors(previous=");
        sb.append(this.f17607a);
        sb.append(", next=");
        sb.append(this.f17608b);
        sb.append(", currentIndex=");
        return tc5.m10171n(sb, this.f17609c, ")");
    }
}
