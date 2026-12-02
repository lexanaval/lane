package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class rk5 implements uk5 {

    /* JADX INFO: renamed from: i */
    public final String f30683i;

    public rk5(String str) {
        str.getClass();
        this.f30683i = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof rk5) && z14.m12812k(this.f30683i, ((rk5) obj).f30683i);
    }

    public final int hashCode() {
        return this.f30683i.hashCode();
    }

    public final String toString() {
        return ml1.m7224l("SerializationError(message=", this.f30683i, ")");
    }
}
