package p000;

/* JADX INFO: renamed from: wf */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0833wf {

    /* JADX INFO: renamed from: a */
    public final ik3 f38625a;

    public C0833wf(ik3 ik3Var) {
        this.f38625a = ik3Var;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof C0833wf) && z14.m12812k(this.f38625a, ((C0833wf) obj).f38625a);
        }
        return true;
    }

    public final int hashCode() {
        return this.f38625a.hashCode();
    }

    public final String toString() {
        return "Value(alignmentLine=" + this.f38625a + ")";
    }
}
