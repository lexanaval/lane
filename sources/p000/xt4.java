package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class xt4 implements cu4 {

    /* JADX INFO: renamed from: a */
    public final String f40875a;

    public xt4(String str) {
        str.getClass();
        this.f40875a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof xt4) && z14.m12812k(this.f40875a, ((xt4) obj).f40875a);
    }

    public final int hashCode() {
        return this.f40875a.hashCode();
    }

    public final String toString() {
        return ml1.m7224l("Error(message=", this.f40875a, ")");
    }
}
