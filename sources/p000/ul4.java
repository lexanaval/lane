package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class ul4 {
    public static final tl4 Companion = new tl4();

    /* JADX INFO: renamed from: j */
    public static final kf4[] f35840j = {o99.m7840K(hj4.f12910j, new dc4((byte) 17)), null, null, null, null, null, null, null, null};

    /* JADX INFO: renamed from: a */
    public final fm4 f35841a;

    /* JADX INFO: renamed from: b */
    public final String f35842b;

    /* JADX INFO: renamed from: c */
    public final String f35843c;

    /* JADX INFO: renamed from: d */
    public final String f35844d;

    /* JADX INFO: renamed from: e */
    public final String f35845e;

    /* JADX INFO: renamed from: f */
    public final Long f35846f;

    /* JADX INFO: renamed from: g */
    public final Long f35847g;

    /* JADX INFO: renamed from: h */
    public final String f35848h;

    /* JADX INFO: renamed from: i */
    public final Long f35849i;

    public /* synthetic */ ul4(int i, fm4 fm4Var, String str, String str2, String str3, String str4, Long l, Long l2, String str5, Long l3) {
        if (63 != (i & 63)) {
            s85.m9651F(i, 63, sl4.f32513a.mo24e());
            throw null;
        }
        this.f35841a = fm4Var;
        this.f35842b = str;
        this.f35843c = str2;
        this.f35844d = str3;
        this.f35845e = str4;
        this.f35846f = l;
        if ((i & 64) == 0) {
            this.f35847g = null;
        } else {
            this.f35847g = l2;
        }
        if ((i & 128) == 0) {
            this.f35848h = null;
        } else {
            this.f35848h = str5;
        }
        if ((i & 256) == 0) {
            this.f35849i = null;
        } else {
            this.f35849i = l3;
        }
    }

    /* JADX INFO: renamed from: a */
    public static ul4 m10745a(ul4 ul4Var, String str, String str2, String str3, Long l, String str4, int i) {
        fm4 fm4Var = ul4Var.f35841a;
        String str5 = ul4Var.f35842b;
        if ((i & 4) != 0) {
            str = ul4Var.f35843c;
        }
        String str6 = str;
        if ((i & 8) != 0) {
            str2 = ul4Var.f35844d;
        }
        String str7 = str2;
        if ((i & 16) != 0) {
            str3 = ul4Var.f35845e;
        }
        String str8 = str3;
        if ((i & 32) != 0) {
            l = ul4Var.f35846f;
        }
        Long l2 = l;
        Long l3 = ul4Var.f35847g;
        String str9 = (i & 128) != 0 ? ul4Var.f35848h : str4;
        Long l4 = ul4Var.f35849i;
        fm4Var.getClass();
        str5.getClass();
        str6.getClass();
        str7.getClass();
        str8.getClass();
        return new ul4(fm4Var, str5, str6, str7, str8, l2, l3, str9, l4);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ul4)) {
            return false;
        }
        ul4 ul4Var = (ul4) obj;
        return this.f35841a == ul4Var.f35841a && z14.m12812k(this.f35842b, ul4Var.f35842b) && z14.m12812k(this.f35843c, ul4Var.f35843c) && z14.m12812k(this.f35844d, ul4Var.f35844d) && z14.m12812k(this.f35845e, ul4Var.f35845e) && z14.m12812k(this.f35846f, ul4Var.f35846f) && z14.m12812k(this.f35847g, ul4Var.f35847g) && z14.m12812k(this.f35848h, ul4Var.f35848h) && z14.m12812k(this.f35849i, ul4Var.f35849i);
    }

    public final int hashCode() {
        int iM11684c = wv8.m11684c(wv8.m11684c(wv8.m11684c(wv8.m11684c(this.f35841a.hashCode() * 31, this.f35842b, 31), this.f35843c, 31), this.f35844d, 31), this.f35845e, 31);
        Long l = this.f35846f;
        int iHashCode = (iM11684c + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.f35847g;
        int iHashCode2 = (iHashCode + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str = this.f35848h;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Long l3 = this.f35849i;
        return iHashCode3 + (l3 != null ? l3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LibraryOverviewItem(kind=");
        sb.append(this.f35841a);
        sb.append(", id=");
        sb.append(this.f35842b);
        sb.append(", name=");
        ml1.m7235w(sb, this.f35843c, ", imageUrl=", this.f35844d, ", platform=");
        sb.append(this.f35845e);
        sb.append(", pinnedAt=");
        sb.append(this.f35846f);
        sb.append(", addedAt=");
        sb.append(this.f35847g);
        sb.append(", authorName=");
        sb.append(this.f35848h);
        sb.append(", lastPlayedAt=");
        sb.append(this.f35849i);
        sb.append(")");
        return sb.toString();
    }

    public ul4(fm4 fm4Var, String str, String str2, String str3, String str4, Long l, Long l2, String str5, Long l3) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        this.f35841a = fm4Var;
        this.f35842b = str;
        this.f35843c = str2;
        this.f35844d = str3;
        this.f35845e = str4;
        this.f35846f = l;
        this.f35847g = l2;
        this.f35848h = str5;
        this.f35849i = l3;
    }
}
