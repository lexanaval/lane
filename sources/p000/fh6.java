package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class fh6 {

    /* JADX INFO: renamed from: a */
    public final gh6 f9447a;

    /* JADX INFO: renamed from: b */
    public final gh6 f9448b;

    /* JADX INFO: renamed from: c */
    public final int f9449c;

    public fh6(gh6 gh6Var, gh6 gh6Var2, int i) {
        this.f9447a = gh6Var;
        this.f9448b = gh6Var2;
        this.f9449c = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fh6)) {
            return false;
        }
        fh6 fh6Var = (fh6) obj;
        return this.f9447a.equals(fh6Var.f9447a) && z14.m12812k(this.f9448b, fh6Var.f9448b) && this.f9449c == fh6Var.f9449c;
    }

    public final int hashCode() {
        int iHashCode = this.f9447a.hashCode() * 31;
        gh6 gh6Var = this.f9448b;
        return Integer.hashCode(this.f9449c) + ((iHashCode + (gh6Var == null ? 0 : gh6Var.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DirectionHint(from=");
        sb.append(this.f9447a);
        sb.append(", target=");
        sb.append(this.f9448b);
        sb.append(", direction=");
        return tc5.m10171n(sb, this.f9449c, ")");
    }
}
