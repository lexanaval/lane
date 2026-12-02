package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class xf2 {
    public static final wf2 Companion = new wf2();

    /* JADX INFO: renamed from: a */
    public final String f40225a;

    /* JADX INFO: renamed from: b */
    public final int f40226b;

    public /* synthetic */ xf2(int i, String str, int i2) {
        if (3 != (i & 3)) {
            s85.m9651F(i, 3, vf2.f36991a.mo24e());
            throw null;
        }
        this.f40225a = str;
        this.f40226b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xf2)) {
            return false;
        }
        xf2 xf2Var = (xf2) obj;
        return z14.m12812k(this.f40225a, xf2Var.f40225a) && this.f40226b == xf2Var.f40226b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f40226b) + (this.f40225a.hashCode() * 31);
    }

    public final String toString() {
        return "EchoDiscoveryData(artistId=" + this.f40225a + ", firstListenedYear=" + this.f40226b + ")";
    }
}
