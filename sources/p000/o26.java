package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class o26 {
    public static final n26 Companion = new n26();

    /* JADX INFO: renamed from: a */
    public final j39 f24733a;

    /* JADX INFO: renamed from: b */
    public final String f24734b;

    /* JADX INFO: renamed from: c */
    public final C0563p5 f24735c;

    /* JADX INFO: renamed from: d */
    public final String f24736d;

    /* JADX INFO: renamed from: e */
    public final String f24737e;

    /* JADX INFO: renamed from: f */
    public final Integer f24738f;

    static {
        C0526o5 c0526o5 = C0563p5.Companion;
        i39 i39Var = j39.Companion;
    }

    public /* synthetic */ o26(int i, j39 j39Var, String str, C0563p5 c0563p5, String str2, String str3, Integer num) {
        if (15 != (i & 15)) {
            s85.m9651F(i, 15, m26.f20723a.mo24e());
            throw null;
        }
        this.f24733a = j39Var;
        this.f24734b = str;
        this.f24735c = c0563p5;
        this.f24736d = str2;
        if ((i & 16) == 0) {
            this.f24737e = null;
        } else {
            this.f24737e = str3;
        }
        if ((i & 32) == 0) {
            this.f24738f = null;
        } else {
            this.f24738f = num;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o26)) {
            return false;
        }
        o26 o26Var = (o26) obj;
        return z14.m12812k(this.f24733a, o26Var.f24733a) && z14.m12812k(this.f24734b, o26Var.f24734b) && z14.m12812k(this.f24735c, o26Var.f24735c) && z14.m12812k(this.f24736d, o26Var.f24736d) && z14.m12812k(this.f24737e, o26Var.f24737e) && z14.m12812k(this.f24738f, o26Var.f24738f);
    }

    public final int hashCode() {
        int iHashCode = this.f24733a.hashCode() * 31;
        String str = this.f24734b;
        int iHashCode2 = (this.f24735c.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31)) * 31;
        String str2 = this.f24736d;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f24737e;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.f24738f;
        return iHashCode4 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        return "PersonalWaveQueueItem(track=" + this.f24733a + ", refId=" + this.f24734b + ", activityContext=" + this.f24735c + ", trackingToken=" + this.f24736d + ", batchCursor=" + this.f24737e + ", trackingPosition=" + this.f24738f + ")";
    }

    public o26(j39 j39Var, String str, C0563p5 c0563p5, String str2, String str3, Integer num) {
        j39Var.getClass();
        c0563p5.getClass();
        this.f24733a = j39Var;
        this.f24734b = str;
        this.f24735c = c0563p5;
        this.f24736d = str2;
        this.f24737e = str3;
        this.f24738f = num;
    }
}
