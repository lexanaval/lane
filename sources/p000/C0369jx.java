package p000;

/* JADX INFO: renamed from: jx */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0369jx {

    /* JADX INFO: renamed from: a */
    public final t07 f16875a;

    /* JADX INFO: renamed from: b */
    public final yy8 f16876b;

    public C0369jx(t07 t07Var, yy8 yy8Var) {
        t07Var.getClass();
        this.f16875a = t07Var;
        this.f16876b = yy8Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0369jx)) {
            return false;
        }
        C0369jx c0369jx = (C0369jx) obj;
        return z14.m12812k(this.f16875a, c0369jx.f16875a) && this.f16876b.equals(c0369jx.f16876b);
    }

    public final int hashCode() {
        return Long.hashCode(this.f16876b.f42536i) + (this.f16875a.hashCode() * 31);
    }

    public final String toString() {
        return "Cooldown(owner=" + this.f16875a + ", until=" + this.f16876b + ")";
    }
}
