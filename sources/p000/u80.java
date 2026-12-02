package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class u80 {

    /* JADX INFO: renamed from: a */
    public final String f35266a;

    /* JADX INFO: renamed from: b */
    public final C0765ul f35267b;

    public u80(String str, C0765ul c0765ul) {
        str.getClass();
        this.f35266a = str;
        this.f35267b = c0765ul;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof u80) {
            u80 u80Var = (u80) obj;
            return z14.m12812k(this.f35266a, u80Var.f35266a) && this.f35267b == u80Var.f35267b;
        }
        return false;
    }

    public final int hashCode() {
        return this.f35267b.hashCode() + (this.f35266a.hashCode() * 31);
    }

    public final String toString() {
        return "AtmosphereArtwork(id=" + this.f35266a + ", bitmap=" + this.f35267b + ")";
    }
}
