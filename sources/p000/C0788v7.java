package p000;

/* JADX INFO: renamed from: v7 */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0788v7 implements InterfaceC0825w7 {

    /* JADX INFO: renamed from: a */
    public final q56 f36673a;

    /* JADX INFO: renamed from: b */
    public final gb6 f36674b;

    /* JADX INFO: renamed from: c */
    public final ff1 f36675c;

    /* JADX INFO: renamed from: d */
    public final int f36676d;

    static {
        fb6 fb6Var = gb6.Companion;
        p56 p56Var = q56.Companion;
    }

    public C0788v7(q56 q56Var, gb6 gb6Var) {
        ff1 ff1VarM11369d = C0823w5.m11369d();
        l54 l54Var = AbstractC0454m7.f20948a;
        l54Var.getClass();
        int length = ul8.m10753Q(l54Var.m2764d(q56.Companion.serializer(), q56Var)).length + ul8.m10753Q(l54Var.m2764d(gb6.Companion.serializer(), gb6Var)).length;
        this.f36673a = q56Var;
        this.f36674b = gb6Var;
        this.f36675c = ff1VarM11369d;
        this.f36676d = length;
    }

    @Override // p000.InterfaceC0825w7
    /* JADX INFO: renamed from: a */
    public final String mo10093a() {
        return this.f36673a.f28382a;
    }

    @Override // p000.InterfaceC0825w7
    /* JADX INFO: renamed from: b */
    public final int mo10094b() {
        return this.f36676d;
    }

    @Override // p000.InterfaceC0825w7
    /* JADX INFO: renamed from: c */
    public final String mo10095c() {
        return this.f36673a.f28384c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0788v7) {
            C0788v7 c0788v7 = (C0788v7) obj;
            if (this.f36673a.equals(c0788v7.f36673a) && this.f36674b.equals(c0788v7.f36674b) && this.f36675c == c0788v7.f36675c && this.f36676d == c0788v7.f36676d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f36676d) + ((this.f36675c.hashCode() + ((this.f36674b.hashCode() + (this.f36673a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "Terminal(checkpoint=" + this.f36673a + ", event=" + this.f36674b + ", done=" + this.f36675c + ", bytes=" + this.f36676d + ")";
    }
}
