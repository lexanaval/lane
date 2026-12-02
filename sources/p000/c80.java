package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class c80 {

    /* JADX INFO: renamed from: a */
    public final ff7 f3827a;

    /* JADX INFO: renamed from: b */
    public final br3 f3828b;

    /* JADX INFO: renamed from: c */
    public final b80 f3829c;

    public c80(ff7 ff7Var, br3 br3Var, b80 b80Var) {
        this.f3827a = ff7Var;
        this.f3828b = br3Var;
        this.f3829c = b80Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c80)) {
            return false;
        }
        c80 c80Var = (c80) obj;
        if (!z14.m12812k(this.f3827a, c80Var.f3827a)) {
            return false;
        }
        b80 b80Var = c80Var.f3829c;
        b80 b80Var2 = this.f3829c;
        return z14.m12812k(b80Var2, b80Var) && b80Var2.m930a(this.f3828b, c80Var.f3828b);
    }

    public final int hashCode() {
        int iHashCode = this.f3827a.hashCode() * 31;
        b80 b80Var = this.f3829c;
        return b80Var.m931b(this.f3828b) + ((b80Var.hashCode() + iHashCode) * 31);
    }

    public final String toString() {
        return "Input(imageLoader=" + this.f3827a + ", request=" + this.f3828b + ", modelEqualityDelegate=" + this.f3829c + ")";
    }
}
