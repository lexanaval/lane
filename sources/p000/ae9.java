package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class ae9 {
    public static final zd9 Companion = new zd9();

    /* JADX INFO: renamed from: p */
    public static final kf4[] f653p;

    /* JADX INFO: renamed from: a */
    public final long f654a;

    /* JADX INFO: renamed from: b */
    public final String f655b;

    /* JADX INFO: renamed from: c */
    public final String f656c;

    /* JADX INFO: renamed from: d */
    public final String f657d;

    /* JADX INFO: renamed from: e */
    public final String f658e;

    /* JADX INFO: renamed from: f */
    public final long f659f;

    /* JADX INFO: renamed from: g */
    public final String f660g;

    /* JADX INFO: renamed from: h */
    public final String f661h;

    /* JADX INFO: renamed from: i */
    public final List f662i;

    /* JADX INFO: renamed from: j */
    public final List f663j;

    /* JADX INFO: renamed from: k */
    public final List f664k;

    /* JADX INFO: renamed from: l */
    public final String f665l;

    /* JADX INFO: renamed from: m */
    public final boolean f666m;

    /* JADX INFO: renamed from: n */
    public final String f667n;

    /* JADX INFO: renamed from: o */
    public final af9 f668o;

    static {
        ze9 ze9Var = af9.Companion;
        w39 w39Var = new w39((byte) 17);
        hj4 hj4Var = hj4.f12910j;
        f653p = new kf4[]{null, null, null, null, null, null, null, null, o99.m7840K(hj4Var, w39Var), o99.m7840K(hj4Var, new w39((byte) 18)), o99.m7840K(hj4Var, new w39((byte) 19)), null, null, null, null};
    }

    public /* synthetic */ ae9(int i, long j, String str, String str2, String str3, String str4, long j2, String str5, String str6, List list, List list2, List list3, String str7, boolean z, String str8, af9 af9Var) {
        if (1870 != (i & 1870)) {
            s85.m9651F(i, 1870, yd9.f41724a.mo24e());
            throw null;
        }
        if ((i & 1) == 0) {
            this.f654a = 0L;
        } else {
            this.f654a = j;
        }
        this.f655b = str;
        this.f656c = str2;
        this.f657d = str3;
        if ((i & 16) == 0) {
            this.f658e = "";
        } else {
            this.f658e = str4;
        }
        if ((i & 32) == 0) {
            this.f659f = 0L;
        } else {
            this.f659f = j2;
        }
        this.f660g = str5;
        if ((i & 128) == 0) {
            this.f661h = null;
        } else {
            this.f661h = str6;
        }
        this.f662i = list;
        this.f663j = list2;
        this.f664k = list3;
        this.f665l = (i & 2048) == 0 ? "XX" : str7;
        this.f666m = (i & 4096) == 0 ? true : z;
        if ((i & 8192) == 0) {
            this.f667n = null;
        } else {
            this.f667n = str8;
        }
        this.f668o = (i & 16384) == 0 ? new af9() : af9Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ae9)) {
            return false;
        }
        ae9 ae9Var = (ae9) obj;
        return this.f654a == ae9Var.f654a && z14.m12812k(this.f655b, ae9Var.f655b) && z14.m12812k(this.f656c, ae9Var.f656c) && z14.m12812k(this.f657d, ae9Var.f657d) && z14.m12812k(this.f658e, ae9Var.f658e) && this.f659f == ae9Var.f659f && z14.m12812k(this.f660g, ae9Var.f660g) && z14.m12812k(this.f661h, ae9Var.f661h) && z14.m12812k(this.f662i, ae9Var.f662i) && z14.m12812k(this.f663j, ae9Var.f663j) && z14.m12812k(this.f664k, ae9Var.f664k) && z14.m12812k(this.f665l, ae9Var.f665l) && this.f666m == ae9Var.f666m && z14.m12812k(this.f667n, ae9Var.f667n) && z14.m12812k(this.f668o, ae9Var.f668o);
    }

    public final int hashCode() {
        int iM11684c = wv8.m11684c(tc5.m10161d(wv8.m11684c(wv8.m11684c(wv8.m11684c(wv8.m11684c(Long.hashCode(this.f654a) * 31, this.f655b, 31), this.f656c, 31), this.f657d, 31), this.f658e, 31), 31, this.f659f), this.f660g, 31);
        String str = this.f661h;
        int iM11683b = wv8.m11683b(wv8.m11684c(wv8.m11682a(wv8.m11682a(wv8.m11682a((iM11684c + (str == null ? 0 : str.hashCode())) * 31, 31, this.f662i), 31, this.f663j), 31, this.f664k), this.f665l, 31), 31, this.f666m);
        String str2 = this.f667n;
        return this.f668o.hashCode() + ((iM11683b + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("User(telegramId=");
        sb.append(this.f654a);
        sb.append(", displayedName=");
        sb.append(this.f655b);
        ml1.m7235w(sb, ", userName=", this.f656c, ", laneId=", this.f657d);
        sb.append(", email=");
        sb.append(this.f658e);
        sb.append(", premiumExpiresIn=");
        tc5.m10181x(sb, this.f659f, ", avatarUrl=", this.f660g);
        sb.append(", headerUrl=");
        sb.append(this.f661h);
        sb.append(", userPlaylists=");
        sb.append(this.f662i);
        sb.append(", deviceIds=");
        sb.append(this.f663j);
        sb.append(", searchHistory=");
        sb.append(this.f664k);
        sb.append(", countryCode=");
        sb.append(this.f665l);
        sb.append(", isAutoRenewalActive=");
        sb.append(this.f666m);
        sb.append(", statusText=");
        sb.append(this.f667n);
        sb.append(", privacySettings=");
        sb.append(this.f668o);
        sb.append(")");
        return sb.toString();
    }
}
