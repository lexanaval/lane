package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class g72 implements i72 {

    /* JADX INFO: renamed from: a */
    public final u62 f10670a;

    /* JADX INFO: renamed from: b */
    public final s62 f10671b;

    /* JADX INFO: renamed from: c */
    public final long f10672c;

    public g72(u62 u62Var, s62 s62Var, long j) {
        u62Var.getClass();
        this.f10670a = u62Var;
        this.f10671b = s62Var;
        this.f10672c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g72)) {
            return false;
        }
        g72 g72Var = (g72) obj;
        return z14.m12812k(this.f10670a, g72Var.f10670a) && this.f10671b.equals(g72Var.f10671b) && this.f10672c == g72Var.f10672c;
    }

    public final int hashCode() {
        return Long.hashCode(this.f10672c) + ((this.f10671b.hashCode() + (this.f10670a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Event(owner=");
        sb.append(this.f10670a);
        sb.append(", event=");
        sb.append(this.f10671b);
        sb.append(", epoch=");
        return ml1.m7223k(this.f10672c, ")", sb);
    }
}
