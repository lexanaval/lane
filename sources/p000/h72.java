package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class h72 implements i72 {

    /* JADX INFO: renamed from: a */
    public final u62 f12299a;

    /* JADX INFO: renamed from: b */
    public final String f12300b;

    /* JADX INFO: renamed from: c */
    public final long f12301c;

    public h72(u62 u62Var, String str, long j) {
        u62Var.getClass();
        str.getClass();
        this.f12299a = u62Var;
        this.f12300b = str;
        this.f12301c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h72)) {
            return false;
        }
        h72 h72Var = (h72) obj;
        return z14.m12812k(this.f12299a, h72Var.f12299a) && z14.m12812k(this.f12300b, h72Var.f12300b) && this.f12301c == h72Var.f12301c;
    }

    public final int hashCode() {
        return Long.hashCode(this.f12301c) + wv8.m11684c(this.f12299a.hashCode() * 31, this.f12300b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Native(owner=");
        sb.append(this.f12299a);
        sb.append(", json=");
        sb.append(this.f12300b);
        sb.append(", epoch=");
        return ml1.m7223k(this.f12301c, ")", sb);
    }
}
