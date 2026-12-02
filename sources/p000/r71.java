package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class r71 {

    /* JADX INFO: renamed from: a */
    public final mx0 f30069a;

    /* JADX INFO: renamed from: b */
    public final y73 f30070b;

    /* JADX INFO: renamed from: c */
    public final ev2 f30071c;

    public r71(mx0 mx0Var, ev2 ev2Var, y73 y73Var) {
        this.f30069a = mx0Var;
        this.f30070b = y73Var;
        this.f30071c = ev2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r71)) {
            return false;
        }
        r71 r71Var = (r71) obj;
        return this.f30069a.equals(r71Var.f30069a) && z14.m12812k(this.f30070b, r71Var.f30070b) && this.f30071c.equals(r71Var.f30071c);
    }

    public final int hashCode() {
        return ((this.f30071c.hashCode() + ((this.f30070b.hashCode() + (this.f30069a.hashCode() * 31)) * 31)) * 31) + 1231;
    }

    public final String toString() {
        return "ChangeSize(alignment=" + this.f30069a + ", size=" + this.f30070b + ", animationSpec=" + this.f30071c + ", clip=true)";
    }
}
