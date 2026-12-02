package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class bj9 implements InterfaceC0550ot {

    /* JADX INFO: renamed from: a */
    public final String f2769a;

    public bj9(String str) {
        this.f2769a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof bj9) {
            return this.f2769a.equals(((bj9) obj).f2769a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f2769a.hashCode();
    }

    public final String toString() {
        return ml1.m7224l("VerbatimTtsAnnotation(verbatim=", this.f2769a, ")");
    }
}
