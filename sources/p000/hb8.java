package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class hb8 {

    /* JADX INFO: renamed from: c */
    public static final hb8 f12501c;

    /* JADX INFO: renamed from: a */
    public final w82 f12502a;

    /* JADX INFO: renamed from: b */
    public final w82 f12503b;

    static {
        v82 v82Var = v82.f36747a;
        f12501c = new hb8(v82Var, v82Var);
    }

    public hb8(w82 w82Var, w82 w82Var2) {
        this.f12502a = w82Var;
        this.f12503b = w82Var2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hb8)) {
            return false;
        }
        hb8 hb8Var = (hb8) obj;
        return this.f12502a.equals(hb8Var.f12502a) && this.f12503b.equals(hb8Var.f12503b);
    }

    public final int hashCode() {
        return this.f12503b.hashCode() + (this.f12502a.hashCode() * 31);
    }

    public final String toString() {
        return "Size(width=" + this.f12502a + ", height=" + this.f12503b + ")";
    }
}
