package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class e76 {

    /* JADX INFO: renamed from: a */
    public final kb6 f7276a;

    /* JADX INFO: renamed from: b */
    public final hb6 f7277b;

    /* JADX INFO: renamed from: c */
    public final f76 f7278c;

    public e76(kb6 kb6Var, hb6 hb6Var, f76 f76Var) {
        kb6Var.getClass();
        this.f7276a = kb6Var;
        this.f7277b = hb6Var;
        this.f7278c = f76Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e76)) {
            return false;
        }
        e76 e76Var = (e76) obj;
        return z14.m12812k(this.f7276a, e76Var.f7276a) && this.f7277b.equals(e76Var.f7277b) && z14.m12812k(this.f7278c, e76Var.f7278c);
    }

    public final int hashCode() {
        int iHashCode = (this.f7277b.hashCode() + (this.f7276a.hashCode() * 31)) * 31;
        f76 f76Var = this.f7278c;
        return iHashCode + (f76Var == null ? 0 : f76Var.hashCode());
    }

    public final String toString() {
        return "InitialWave(request=" + this.f7276a + ", batch=" + this.f7277b + ", persisted=" + this.f7278c + ")";
    }
}
