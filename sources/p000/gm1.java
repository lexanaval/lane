package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class gm1 {

    /* JADX INFO: renamed from: a */
    public final f01 f11466a;

    /* JADX INFO: renamed from: b */
    public final t61 f11467b;

    public gm1(f01 f01Var, t61 t61Var) {
        this.f11466a = f01Var;
        this.f11467b = t61Var;
    }

    public final String toString() {
        t61 t61Var = this.f11467b;
        vo1 vo1Var = (vo1) t61Var.f33424m.mo89O(vo1.f37347k);
        String str = vo1Var != null ? vo1Var.f37348j : null;
        int iHashCode = hashCode();
        vv6.m11125k(16);
        String string = Integer.toString(iHashCode, 16);
        string.getClass();
        return "Request@" + string + (str != null ? ml1.m7224l("[", str, "](") : "(") + "currentBounds()=" + this.f11466a.mo240b() + ", continuation=" + t61Var + ")";
    }
}
