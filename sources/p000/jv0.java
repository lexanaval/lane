package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class jv0 implements tn7 {

    /* JADX INFO: renamed from: i */
    public final p34 f16809i;

    public /* synthetic */ jv0(p34 p34Var) {
        this.f16809i = p34Var;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof jv0) {
            return this.f16809i.equals(((jv0) obj).f16809i);
        }
        return false;
    }

    public final int hashCode() {
        return this.f16809i.hashCode();
    }

    public final String toString() {
        return "BaseRequestDelegate(job=" + this.f16809i + ")";
    }
}
