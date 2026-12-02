package p000;

/* JADX INFO: renamed from: ci */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0095ci {

    /* JADX INFO: renamed from: a */
    public final String f4321a;

    /* JADX INFO: renamed from: b */
    public final ls0 f4322b;

    public C0095ci(String str, ls0 ls0Var) {
        this.f4321a = str;
        this.f4322b = ls0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0095ci)) {
            return false;
        }
        C0095ci c0095ci = (C0095ci) obj;
        return this.f4321a.equals(c0095ci.f4321a) && this.f4322b.equals(c0095ci.f4322b);
    }

    public final int hashCode() {
        return this.f4322b.hashCode() + (this.f4321a.hashCode() * 31);
    }

    public final String toString() {
        return "AndroidBadgePreparationKey(sha256=" + this.f4321a + ", config=" + this.f4322b + ")";
    }
}
