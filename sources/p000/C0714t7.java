package p000;

/* JADX INFO: renamed from: t7 */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0714t7 implements InterfaceC0825w7 {

    /* JADX INFO: renamed from: a */
    public final q56 f33460a;

    /* JADX INFO: renamed from: b */
    public final int f33461b;

    static {
        p56 p56Var = q56.Companion;
    }

    public C0714t7(q56 q56Var) {
        l54 l54Var = AbstractC0454m7.f20948a;
        l54Var.getClass();
        int length = ul8.m10753Q(l54Var.m2764d(q56.Companion.serializer(), q56Var)).length;
        this.f33460a = q56Var;
        this.f33461b = length;
    }

    @Override // p000.InterfaceC0825w7
    /* JADX INFO: renamed from: a */
    public final String mo10093a() {
        return this.f33460a.f28382a;
    }

    @Override // p000.InterfaceC0825w7
    /* JADX INFO: renamed from: b */
    public final int mo10094b() {
        return this.f33461b;
    }

    @Override // p000.InterfaceC0825w7
    /* JADX INFO: renamed from: c */
    public final String mo10095c() {
        return this.f33460a.f28384c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0714t7)) {
            return false;
        }
        C0714t7 c0714t7 = (C0714t7) obj;
        return this.f33460a.equals(c0714t7.f33460a) && this.f33461b == c0714t7.f33461b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f33461b) + (this.f33460a.hashCode() * 31);
    }

    public final String toString() {
        return "Checkpoint(value=" + this.f33460a + ", bytes=" + this.f33461b + ")";
    }
}
