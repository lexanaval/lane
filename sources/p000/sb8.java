package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class sb8 {

    /* JADX INFO: renamed from: a */
    public final y73 f32062a;

    /* JADX INFO: renamed from: b */
    public final ev2 f32063b;

    public sb8(ev2 ev2Var, y73 y73Var) {
        this.f32062a = y73Var;
        this.f32063b = ev2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sb8)) {
            return false;
        }
        sb8 sb8Var = (sb8) obj;
        return z14.m12812k(this.f32062a, sb8Var.f32062a) && this.f32063b.equals(sb8Var.f32063b);
    }

    public final int hashCode() {
        return this.f32063b.hashCode() + (this.f32062a.hashCode() * 31);
    }

    public final String toString() {
        return "Slide(slideOffset=" + this.f32062a + ", animationSpec=" + this.f32063b + ")";
    }
}
