package p000;

/* JADX INFO: renamed from: tp */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0732tp {

    /* JADX INFO: renamed from: a */
    public k78 f34469a;

    /* JADX INFO: renamed from: b */
    public long f34470b;

    /* JADX INFO: renamed from: c */
    public ce4 f34471c;

    /* JADX INFO: renamed from: d */
    public float f34472d;

    /* JADX INFO: renamed from: e */
    public f78 f34473e;

    public C0732tp(k78 k78Var, long j, ce4 ce4Var, float f, f78 f78Var) {
        this.f34469a = k78Var;
        this.f34470b = j;
        this.f34471c = ce4Var;
        this.f34472d = f;
        this.f34473e = f78Var;
    }

    /* JADX INFO: renamed from: a */
    public static C0732tp m10354a(C0732tp c0732tp) {
        return new C0732tp(c0732tp.f34469a, c0732tp.f34470b, c0732tp.f34471c, c0732tp.f34472d, c0732tp.f34473e);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0732tp)) {
            return false;
        }
        C0732tp c0732tp = (C0732tp) obj;
        return z14.m12812k(this.f34469a, c0732tp.f34469a) && ib8.m4952a(this.f34470b, c0732tp.f34470b) && this.f34471c == c0732tp.f34471c && Float.compare(this.f34472d, c0732tp.f34472d) == 0 && z14.m12812k(this.f34473e, c0732tp.f34473e);
    }

    public final int hashCode() {
        int iM7213a = ml1.m7213a(this.f34472d, (this.f34471c.hashCode() + tc5.m10161d(this.f34469a.hashCode() * 31, 31, this.f34470b)) * 31, 31);
        f78 f78Var = this.f34473e;
        return iM7213a + (f78Var == null ? 0 : f78Var.hashCode());
    }

    public final String toString() {
        return "ShadowKey(shape=" + this.f34469a + ", size=" + ib8.m4958g(this.f34470b) + ", layoutDirection=" + this.f34471c + ", density=" + this.f34472d + ", shadow=" + this.f34473e + ")";
    }
}
