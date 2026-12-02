package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ob3 {

    /* JADX INFO: renamed from: a */
    public final uj7 f25138a;

    /* JADX INFO: renamed from: b */
    public final cr4 f25139b;

    /* JADX INFO: renamed from: c */
    public final w73 f25140c;

    public ob3(uj7 uj7Var, cr4 cr4Var, w73 w73Var) {
        cr4Var.getClass();
        w73Var.getClass();
        this.f25138a = uj7Var;
        this.f25139b = cr4Var;
        this.f25140c = w73Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ob3)) {
            return false;
        }
        ob3 ob3Var = (ob3) obj;
        return this.f25138a.equals(ob3Var.f25138a) && z14.m12812k(this.f25139b, ob3Var.f25139b) && z14.m12812k(this.f25140c, ob3Var.f25140c);
    }

    public final int hashCode() {
        return this.f25140c.hashCode() + ((this.f25139b.hashCode() + (this.f25138a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "GlassBackdropSurface(bounds=" + this.f25138a + ", outline=" + this.f25139b + ", opacity=" + this.f25140c + ")";
    }
}
