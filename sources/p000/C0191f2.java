package p000;

/* JADX INFO: renamed from: f2 */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0191f2 {

    /* JADX INFO: renamed from: a */
    public final String f8731a;

    /* JADX INFO: renamed from: b */
    public final i83 f8732b;

    public C0191f2(String str, i83 i83Var) {
        this.f8731a = str;
        this.f8732b = i83Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0191f2)) {
            return false;
        }
        C0191f2 c0191f2 = (C0191f2) obj;
        return z14.m12812k(this.f8731a, c0191f2.f8731a) && z14.m12812k(this.f8732b, c0191f2.f8732b);
    }

    public final int hashCode() {
        String str = this.f8731a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        i83 i83Var = this.f8732b;
        return iHashCode + (i83Var != null ? i83Var.hashCode() : 0);
    }

    public final String toString() {
        return "AccessibilityAction(label=" + this.f8731a + ", action=" + this.f8732b + ")";
    }
}
