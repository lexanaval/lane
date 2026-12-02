package p000;

/* JADX INFO: renamed from: x4 */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0859x4 {

    /* JADX INFO: renamed from: a */
    public final C0785v4 f39689a;

    /* JADX INFO: renamed from: b */
    public final t06 f39690b;

    /* JADX INFO: renamed from: c */
    public final int f39691c;

    /* JADX INFO: renamed from: d */
    public boolean f39692d;

    public C0859x4(C0785v4 c0785v4, t06 t06Var, int i, boolean z) {
        c0785v4.getClass();
        this.f39689a = c0785v4;
        this.f39690b = t06Var;
        this.f39691c = i;
        this.f39692d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0859x4)) {
            return false;
        }
        C0859x4 c0859x4 = (C0859x4) obj;
        return z14.m12812k(this.f39689a, c0859x4.f39689a) && this.f39690b.equals(c0859x4.f39690b) && this.f39691c == c0859x4.f39691c && this.f39692d == c0859x4.f39692d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f39692d) + tc5.m10160c(this.f39691c, (this.f39690b.hashCode() + (this.f39689a.hashCode() * 31)) * 31, 31);
    }

    public final String toString() {
        return "Request(identity=" + this.f39689a + ", item=" + this.f39690b + ", bytes=" + this.f39691c + ", committed=" + this.f39692d + ")";
    }
}
