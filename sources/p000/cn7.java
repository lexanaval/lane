package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class cn7 implements ev2 {

    /* JADX INFO: renamed from: a */
    public final int f4676a;

    /* JADX INFO: renamed from: b */
    public final k99 f4677b;

    /* JADX INFO: renamed from: c */
    public final long f4678c;

    public cn7(int i, k99 k99Var, long j) {
        this.f4676a = i;
        this.f4677b = k99Var;
        this.f4678c = j;
    }

    @Override // p000.InterfaceC0181et
    /* JADX INFO: renamed from: a */
    public final li9 mo704a(l99 l99Var) {
        return new si9(this.f4676a, this.f4677b.mo704a(l99Var), this.f4678c);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof cn7) {
            cn7 cn7Var = (cn7) obj;
            if (cn7Var.f4676a == this.f4676a && cn7Var.f4677b.equals(this.f4677b) && cn7Var.f4678c == this.f4678c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f4678c) + ((an7.f1112i.hashCode() + ((this.f4677b.hashCode() + (this.f4676a * 31)) * 31)) * 31);
    }
}
