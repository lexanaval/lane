package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class q94 implements Comparable {

    /* JADX INFO: renamed from: j */
    public static final q94 f28541j = new q94();

    /* JADX INFO: renamed from: i */
    public final int f28542i = 132096;

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        q94 q94Var = (q94) obj;
        q94Var.getClass();
        return this.f28542i - q94Var.f28542i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        q94 q94Var = obj instanceof q94 ? (q94) obj : null;
        return q94Var != null && this.f28542i == q94Var.f28542i;
    }

    public final int hashCode() {
        return this.f28542i;
    }

    public final String toString() {
        return "2.4.0";
    }
}
