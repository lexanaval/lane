package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class ah2 {
    public static final zg2 Companion = new zg2();

    /* JADX INFO: renamed from: a */
    public final int f774a;

    /* JADX INFO: renamed from: b */
    public final String f775b;

    public /* synthetic */ ah2(int i, String str, int i2) {
        if (3 != (i & 3)) {
            s85.m9651F(i, 3, yg2.f41837a.mo24e());
            throw null;
        }
        this.f774a = i2;
        this.f775b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ah2)) {
            return false;
        }
        ah2 ah2Var = (ah2) obj;
        return this.f774a == ah2Var.f774a && z14.m12812k(this.f775b, ah2Var.f775b);
    }

    public final int hashCode() {
        return this.f775b.hashCode() + (Integer.hashCode(this.f774a) * 31);
    }

    public final String toString() {
        return "EchoMonthlyArtist(month=" + this.f774a + ", artistId=" + this.f775b + ")";
    }
}
