package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class r56 {

    /* JADX INFO: renamed from: a */
    public final q56 f30028a;

    /* JADX INFO: renamed from: b */
    public final o86 f30029b;

    public r56(q56 q56Var, o86 o86Var) {
        o86Var.getClass();
        this.f30028a = q56Var;
        this.f30029b = o86Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r56)) {
            return false;
        }
        r56 r56Var = (r56) obj;
        return this.f30028a.equals(r56Var.f30028a) && this.f30029b == r56Var.f30029b;
    }

    public final int hashCode() {
        return this.f30029b.hashCode() + (this.f30028a.hashCode() * 31);
    }

    public final String toString() {
        return "FrozenTerminal(checkpoint=" + this.f30028a + ", reason=" + this.f30029b + ")";
    }
}
