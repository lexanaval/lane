package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class e15 {

    /* JADX INFO: renamed from: a */
    public final nc1 f7018a;

    /* JADX INFO: renamed from: b */
    public final fa9 f7019b;

    /* JADX INFO: renamed from: c */
    public final o78 f7020c;

    public e15(nc1 nc1Var, fa9 fa9Var, o78 o78Var) {
        oc5 oc5Var = oc5.f25210a;
        this.f7018a = nc1Var;
        this.f7019b = fa9Var;
        this.f7020c = o78Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || e15.class != obj.getClass()) {
            return false;
        }
        e15 e15Var = (e15) obj;
        if (!z14.m12812k(this.f7018a, e15Var.f7018a) || !z14.m12812k(this.f7019b, e15Var.f7019b) || !z14.m12812k(this.f7020c, e15Var.f7020c)) {
            return false;
        }
        oc5 oc5Var = oc5.f25210a;
        return true;
    }

    public final int hashCode() {
        return oc5.f25210a.hashCode() + ((this.f7020c.hashCode() + ((this.f7019b.hashCode() + (this.f7018a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "Values(colorScheme=" + this.f7018a + ", typography=" + this.f7019b + ", shapes=" + this.f7020c + ", motionScheme=" + oc5.f25210a + ')';
    }
}
