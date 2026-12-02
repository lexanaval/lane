package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class y05 {

    /* JADX INFO: renamed from: a */
    public final String f41106a;

    /* JADX INFO: renamed from: b */
    public final s04 f41107b;

    public y05(String str, s04 s04Var) {
        this.f41106a = str;
        this.f41107b = s04Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y05)) {
            return false;
        }
        y05 y05Var = (y05) obj;
        return this.f41106a.equals(y05Var.f41106a) && this.f41107b.equals(y05Var.f41107b);
    }

    public final int hashCode() {
        return this.f41107b.hashCode() + (this.f41106a.hashCode() * 31);
    }

    public final String toString() {
        return "MatchGroup(value=" + this.f41106a + ", range=" + this.f41107b + ')';
    }
}
