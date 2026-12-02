package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class m80 {

    /* JADX INFO: renamed from: a */
    public final Object f21001a;

    /* JADX INFO: renamed from: b */
    public final b80 f21002b;

    /* JADX INFO: renamed from: c */
    public final ff7 f21003c;

    public m80(Object obj, b80 b80Var, ff7 ff7Var) {
        this.f21001a = obj;
        this.f21002b = b80Var;
        this.f21003c = ff7Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m80)) {
            return false;
        }
        m80 m80Var = (m80) obj;
        b80 b80Var = m80Var.f21002b;
        b80 b80Var2 = this.f21002b;
        return z14.m12812k(b80Var2, b80Var) && b80Var2.m930a(this.f21001a, m80Var.f21001a) && z14.m12812k(this.f21003c, m80Var.f21003c);
    }

    public final int hashCode() {
        b80 b80Var = this.f21002b;
        return this.f21003c.hashCode() + ((b80Var.m931b(this.f21001a) + (b80Var.hashCode() * 31)) * 31);
    }
}
