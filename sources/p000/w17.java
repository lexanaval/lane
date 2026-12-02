package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class w17 implements i27 {

    /* JADX INFO: renamed from: a */
    public final ff1 f37963a;

    public w17(ff1 ff1Var) {
        this.f37963a = ff1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof w17) && this.f37963a == ((w17) obj).f37963a;
    }

    public final int hashCode() {
        return this.f37963a.hashCode();
    }

    public final String toString() {
        return "Close(reply=" + this.f37963a + ")";
    }
}
