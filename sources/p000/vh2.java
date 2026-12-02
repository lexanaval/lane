package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class vh2 {
    public static final uh2 Companion = new uh2();

    /* JADX INFO: renamed from: a */
    public final String f37079a;

    /* JADX INFO: renamed from: b */
    public final String f37080b;

    /* JADX INFO: renamed from: c */
    public final Long f37081c;

    /* JADX INFO: renamed from: d */
    public final Long f37082d;

    /* JADX INFO: renamed from: e */
    public final String f37083e;

    public /* synthetic */ vh2(int i, String str, String str2, Long l, Long l2, String str3) {
        if (3 != (i & 3)) {
            s85.m9651F(i, 3, th2.f33944a.mo24e());
            throw null;
        }
        this.f37079a = str;
        this.f37080b = str2;
        if ((i & 4) == 0) {
            this.f37081c = null;
        } else {
            this.f37081c = l;
        }
        if ((i & 8) == 0) {
            this.f37082d = null;
        } else {
            this.f37082d = l2;
        }
        if ((i & 16) == 0) {
            this.f37083e = null;
        } else {
            this.f37083e = str3;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vh2)) {
            return false;
        }
        vh2 vh2Var = (vh2) obj;
        return z14.m12812k(this.f37079a, vh2Var.f37079a) && z14.m12812k(this.f37080b, vh2Var.f37080b) && z14.m12812k(this.f37081c, vh2Var.f37081c) && z14.m12812k(this.f37082d, vh2Var.f37082d) && z14.m12812k(this.f37083e, vh2Var.f37083e);
    }

    public final int hashCode() {
        int iM11684c = wv8.m11684c(this.f37079a.hashCode() * 31, this.f37080b, 31);
        Long l = this.f37081c;
        int iHashCode = (iM11684c + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.f37082d;
        int iHashCode2 = (iHashCode + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str = this.f37083e;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbM7228p = ml1.m7228p("EchoSoundtrackCue(chapterId=", this.f37079a, ", trackId=", this.f37080b, ", highlightStartMs=");
        sbM7228p.append(this.f37081c);
        sbM7228p.append(", durationMs=");
        sbM7228p.append(this.f37082d);
        sbM7228p.append(", audioVersion=");
        return ov6.m8187o(sbM7228p, this.f37083e, ")");
    }

    public vh2(String str, String str2, Long l, Long l2, String str3) {
        str.getClass();
        str2.getClass();
        this.f37079a = str;
        this.f37080b = str2;
        this.f37081c = l;
        this.f37082d = l2;
        this.f37083e = str3;
    }
}
