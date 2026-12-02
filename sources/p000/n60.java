package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class n60 {

    /* JADX INFO: renamed from: o */
    public static final int f23307o = fb4.f9148q;

    /* JADX INFO: renamed from: a */
    public final fb4 f23308a;

    /* JADX INFO: renamed from: b */
    public final List f23309b;

    /* JADX INFO: renamed from: c */
    public final s30 f23310c;

    /* JADX INFO: renamed from: d */
    public final boolean f23311d;

    /* JADX INFO: renamed from: e */
    public final boolean f23312e;

    /* JADX INFO: renamed from: f */
    public final String f23313f;

    /* JADX INFO: renamed from: g */
    public final Boolean f23314g;

    /* JADX INFO: renamed from: h */
    public final boolean f23315h;

    /* JADX INFO: renamed from: i */
    public final Boolean f23316i;

    /* JADX INFO: renamed from: j */
    public final boolean f23317j;

    /* JADX INFO: renamed from: k */
    public final boolean f23318k;

    /* JADX INFO: renamed from: l */
    public final String f23319l;

    /* JADX INFO: renamed from: m */
    public final long f23320m;

    /* JADX INFO: renamed from: n */
    public final boolean f23321n;

    public n60(fb4 fb4Var, List list, s30 s30Var, boolean z, boolean z2, String str, Boolean bool, boolean z3, Boolean bool2, boolean z4, boolean z5, String str2, long j, boolean z6) {
        this.f23308a = fb4Var;
        this.f23309b = list;
        this.f23310c = s30Var;
        this.f23311d = z;
        this.f23312e = z2;
        this.f23313f = str;
        this.f23314g = bool;
        this.f23315h = z3;
        this.f23316i = bool2;
        this.f23317j = z4;
        this.f23318k = z5;
        this.f23319l = str2;
        this.f23320m = j;
        this.f23321n = z6;
    }

    /* JADX INFO: renamed from: a */
    public static n60 m7419a(n60 n60Var, fb4 fb4Var, List list, s30 s30Var, boolean z, String str, Boolean bool, boolean z2, Boolean bool2, boolean z3, boolean z4, String str2, long j, boolean z5, int i) {
        fb4 fb4Var2 = (i & 1) != 0 ? n60Var.f23308a : fb4Var;
        List list2 = (i & 2) != 0 ? n60Var.f23309b : list;
        s30 s30Var2 = (i & 4) != 0 ? n60Var.f23310c : s30Var;
        boolean z6 = (i & 8) != 0 ? n60Var.f23311d : false;
        boolean z7 = (i & 16) != 0 ? n60Var.f23312e : z;
        String str3 = (i & 32) != 0 ? n60Var.f23313f : str;
        Boolean bool3 = (i & 64) != 0 ? n60Var.f23314g : bool;
        boolean z8 = (i & 128) != 0 ? n60Var.f23315h : z2;
        Boolean bool4 = (i & 256) != 0 ? n60Var.f23316i : bool2;
        boolean z9 = (i & 512) != 0 ? n60Var.f23317j : z3;
        boolean z10 = (i & 1024) != 0 ? n60Var.f23318k : z4;
        String str4 = (i & 2048) != 0 ? n60Var.f23319l : str2;
        long j2 = (i & 4096) != 0 ? n60Var.f23320m : j;
        boolean z11 = (i & 8192) != 0 ? n60Var.f23321n : z5;
        n60Var.getClass();
        list2.getClass();
        s30Var2.getClass();
        return new n60(fb4Var2, list2, s30Var2, z6, z7, str3, bool3, z8, bool4, z9, z10, str4, j2, z11);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n60)) {
            return false;
        }
        n60 n60Var = (n60) obj;
        return z14.m12812k(this.f23308a, n60Var.f23308a) && z14.m12812k(this.f23309b, n60Var.f23309b) && z14.m12812k(this.f23310c, n60Var.f23310c) && this.f23311d == n60Var.f23311d && this.f23312e == n60Var.f23312e && z14.m12812k(this.f23313f, n60Var.f23313f) && z14.m12812k(this.f23314g, n60Var.f23314g) && this.f23315h == n60Var.f23315h && z14.m12812k(this.f23316i, n60Var.f23316i) && this.f23317j == n60Var.f23317j && this.f23318k == n60Var.f23318k && z14.m12812k(this.f23319l, n60Var.f23319l) && this.f23320m == n60Var.f23320m && this.f23321n == n60Var.f23321n;
    }

    public final int hashCode() {
        fb4 fb4Var = this.f23308a;
        int iM11683b = wv8.m11683b(wv8.m11683b((this.f23310c.hashCode() + wv8.m11682a((fb4Var == null ? 0 : fb4Var.hashCode()) * 31, 31, this.f23309b)) * 31, 31, this.f23311d), 31, this.f23312e);
        String str = this.f23313f;
        int iHashCode = (iM11683b + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool = this.f23314g;
        int iM11683b2 = wv8.m11683b((iHashCode + (bool == null ? 0 : bool.hashCode())) * 31, 31, this.f23315h);
        Boolean bool2 = this.f23316i;
        int iM11683b3 = wv8.m11683b(wv8.m11683b((iM11683b2 + (bool2 == null ? 0 : bool2.hashCode())) * 31, 31, this.f23317j), 31, this.f23318k);
        String str2 = this.f23319l;
        return Boolean.hashCode(this.f23321n) + tc5.m10161d((iM11683b3 + (str2 != null ? str2.hashCode() : 0)) * 31, 31, this.f23320m);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ArtistUiState(artist=");
        sb.append(this.f23308a);
        sb.append(", topTracks=");
        sb.append(this.f23309b);
        sb.append(", recentTracks=");
        sb.append(this.f23310c);
        sb.append(", isLoading=");
        sb.append(this.f23311d);
        sb.append(", isOffline=");
        tc5.m10156A(sb, this.f23312e, ", errorMessage=", this.f23313f, ", isFollowing=");
        sb.append(this.f23314g);
        sb.append(", followInProgress=");
        sb.append(this.f23315h);
        sb.append(", isExcludedFromRecommendations=");
        sb.append(this.f23316i);
        sb.append(", exclusionStatusInProgress=");
        sb.append(this.f23317j);
        sb.append(", exclusionInProgress=");
        tc5.m10156A(sb, this.f23318k, ", exclusionError=", this.f23319l, ", exclusionConfirmation=");
        sb.append(this.f23320m);
        sb.append(", playInProgress=");
        sb.append(this.f23321n);
        sb.append(")");
        return sb.toString();
    }

    public /* synthetic */ n60() {
        this(null, wn2.f38991i, new s30(null, 0 == true ? 1 : 0, 15), true, false, null, null, false, null, false, false, null, 0L, false);
    }
}
