package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class dd4 {
    public static final cd4 Companion = new cd4();

    /* JADX INFO: renamed from: h */
    public static final int f5915h;

    /* JADX INFO: renamed from: a */
    public final String f5916a;

    /* JADX INFO: renamed from: b */
    public final j39 f5917b;

    /* JADX INFO: renamed from: c */
    public final fb4 f5918c;

    /* JADX INFO: renamed from: d */
    public final String f5919d;

    /* JADX INFO: renamed from: e */
    public final wa4 f5920e;

    /* JADX INFO: renamed from: f */
    public final wc4 f5921f;

    /* JADX INFO: renamed from: g */
    public final boolean f5922g;

    static {
        byte b = wc4.f38511n;
        va4 va4Var = wa4.Companion;
        f5915h = b | fb4.f9148q | j39.f15649n;
    }

    public /* synthetic */ dd4(int i, String str, j39 j39Var, fb4 fb4Var, String str2, wa4 wa4Var, wc4 wc4Var, boolean z) {
        if (1 != (i & 1)) {
            s85.m9651F(i, 1, bd4.f2505a.mo24e());
            throw null;
        }
        this.f5916a = str;
        if ((i & 2) == 0) {
            this.f5917b = null;
        } else {
            this.f5917b = j39Var;
        }
        if ((i & 4) == 0) {
            this.f5918c = null;
        } else {
            this.f5918c = fb4Var;
        }
        if ((i & 8) == 0) {
            this.f5919d = null;
        } else {
            this.f5919d = str2;
        }
        if ((i & 16) == 0) {
            this.f5920e = null;
        } else {
            this.f5920e = wa4Var;
        }
        if ((i & 32) == 0) {
            this.f5921f = null;
        } else {
            this.f5921f = wc4Var;
        }
        if ((i & 64) == 0) {
            this.f5922g = false;
        } else {
            this.f5922g = z;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dd4)) {
            return false;
        }
        dd4 dd4Var = (dd4) obj;
        return z14.m12812k(this.f5916a, dd4Var.f5916a) && z14.m12812k(this.f5917b, dd4Var.f5917b) && z14.m12812k(this.f5918c, dd4Var.f5918c) && z14.m12812k(this.f5919d, dd4Var.f5919d) && z14.m12812k(this.f5920e, dd4Var.f5920e) && z14.m12812k(this.f5921f, dd4Var.f5921f) && this.f5922g == dd4Var.f5922g;
    }

    public final int hashCode() {
        int iHashCode = this.f5916a.hashCode() * 31;
        j39 j39Var = this.f5917b;
        int iHashCode2 = (iHashCode + (j39Var == null ? 0 : j39Var.hashCode())) * 31;
        fb4 fb4Var = this.f5918c;
        int iHashCode3 = (iHashCode2 + (fb4Var == null ? 0 : fb4Var.hashCode())) * 31;
        String str = this.f5919d;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        wa4 wa4Var = this.f5920e;
        int iHashCode5 = (iHashCode4 + (wa4Var == null ? 0 : wa4Var.hashCode())) * 31;
        wc4 wc4Var = this.f5921f;
        return Boolean.hashCode(this.f5922g) + ((iHashCode5 + (wc4Var != null ? wc4Var.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LaneSearchResultItem(type=");
        sb.append(this.f5916a);
        sb.append(", track=");
        sb.append(this.f5917b);
        sb.append(", artist=");
        sb.append(this.f5918c);
        sb.append(", platform=");
        sb.append(this.f5919d);
        sb.append(", album=");
        sb.append(this.f5920e);
        sb.append(", playlist=");
        sb.append(this.f5921f);
        sb.append(", isTopResult=");
        return tc5.m10174q(sb, this.f5922g, ")");
    }
}
