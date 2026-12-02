package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class v66 implements z66 {

    /* JADX INFO: renamed from: a */
    public final k66 f36661a;

    public v66(k66 k66Var) {
        this.f36661a = k66Var;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof v66) && this.f36661a.equals(((v66) obj).f36661a);
        }
        return true;
    }

    public final int hashCode() {
        return this.f36661a.hashCode();
    }

    public final String toString() {
        return "Accepted(receipt=" + this.f36661a + ")";
    }
}
