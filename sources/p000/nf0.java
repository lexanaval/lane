package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class nf0 extends us2 {

    /* JADX INFO: renamed from: a */
    public final mf0 f23741a;

    public nf0(mf0 mf0Var) {
        this.f23741a = mf0Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof us2)) {
            return false;
        }
        return this.f23741a.equals(((nf0) ((us2) obj)).f23741a);
    }

    public final int hashCode() {
        return 1000003 ^ this.f23741a.hashCode();
    }

    public final String toString() {
        return "ExternalPrivacyContext{prequest=" + this.f23741a + "}";
    }
}
