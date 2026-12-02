package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class w74 {

    /* JADX INFO: renamed from: a */
    public final Float f38328a;

    /* JADX INFO: renamed from: b */
    public ze2 f38329b;

    public w74(Float f, ze2 ze2Var) {
        this.f38328a = f;
        this.f38329b = ze2Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof w74)) {
            return false;
        }
        w74 w74Var = (w74) obj;
        return w74Var.f38328a.equals(this.f38328a) && z14.m12812k(w74Var.f38329b, this.f38329b);
    }

    public final int hashCode() {
        return this.f38329b.hashCode() + (this.f38328a.hashCode() * 961);
    }
}
