package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class bg8 implements InterfaceC0181et {

    /* JADX INFO: renamed from: a */
    public final ev2 f2623a;

    /* JADX INFO: renamed from: b */
    public final long f2624b;

    public bg8(ev2 ev2Var, long j) {
        this.f2623a = ev2Var;
        this.f2624b = j;
    }

    @Override // p000.InterfaceC0181et
    /* JADX INFO: renamed from: a */
    public final li9 mo704a(l99 l99Var) {
        return new cg8(this.f2623a.mo704a(l99Var), this.f2624b);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof bg8)) {
            return false;
        }
        bg8 bg8Var = (bg8) obj;
        return bg8Var.f2624b == this.f2624b && z14.m12812k(bg8Var.f2623a, this.f2623a);
    }

    public final int hashCode() {
        return Long.hashCode(this.f2624b) + (this.f2623a.hashCode() * 31);
    }
}
