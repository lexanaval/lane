package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class iu1 {

    /* JADX INFO: renamed from: a */
    public final String f15216a;

    /* JADX INFO: renamed from: b */
    public final w73 f15217b;

    public iu1(w73 w73Var, String str) {
        this.f15216a = str;
        this.f15217b = w73Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof iu1)) {
            return false;
        }
        iu1 iu1Var = (iu1) obj;
        return z14.m12812k(this.f15216a, iu1Var.f15216a) && this.f15217b == iu1Var.f15217b;
    }

    public final int hashCode() {
        return this.f15217b.hashCode() + (this.f15216a.hashCode() * 31);
    }

    public final String toString() {
        return "CustomAccessibilityAction(label=" + this.f15216a + ", action=" + this.f15217b + ")";
    }
}
