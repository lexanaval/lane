package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class uc3 implements vc3 {

    /* JADX INFO: renamed from: a */
    public final String f35410a;

    public uc3(String str) {
        str.getClass();
        this.f35410a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof uc3) && z14.m12812k(this.f35410a, ((uc3) obj).f35410a);
    }

    public final int hashCode() {
        return this.f35410a.hashCode();
    }

    public final String toString() {
        return ml1.m7224l("Success(idToken=", this.f35410a, ")");
    }
}
