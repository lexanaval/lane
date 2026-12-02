package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class s90 {

    /* JADX INFO: renamed from: a */
    public final r90 f31805a;

    /* JADX INFO: renamed from: b */
    public final r90 f31806b;

    /* JADX INFO: renamed from: c */
    public final r90 f31807c;

    /* JADX INFO: renamed from: d */
    public final r90 f31808d;

    /* JADX INFO: renamed from: e */
    public final mc5 f31809e;

    public s90(r90 r90Var, r90 r90Var2, r90 r90Var3, r90 r90Var4, mc5 mc5Var) {
        this.f31805a = r90Var;
        this.f31806b = r90Var2;
        this.f31807c = r90Var3;
        this.f31808d = r90Var4;
        this.f31809e = mc5Var;
    }

    /* JADX INFO: renamed from: a */
    public static s90 m9704a(s90 s90Var, r90 r90Var, r90 r90Var2, r90 r90Var3, r90 r90Var4, mc5 mc5Var, int i) {
        if ((i & 1) != 0) {
            r90Var = s90Var.f31805a;
        }
        r90 r90Var5 = r90Var;
        if ((i & 2) != 0) {
            r90Var2 = s90Var.f31806b;
        }
        r90 r90Var6 = r90Var2;
        if ((i & 4) != 0) {
            r90Var3 = s90Var.f31807c;
        }
        r90 r90Var7 = r90Var3;
        if ((i & 8) != 0) {
            r90Var4 = s90Var.f31808d;
        }
        r90 r90Var8 = r90Var4;
        if ((i & 16) != 0) {
            mc5Var = s90Var.f31809e;
        }
        return new s90(r90Var5, r90Var6, r90Var7, r90Var8, mc5Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s90)) {
            return false;
        }
        s90 s90Var = (s90) obj;
        return this.f31805a == s90Var.f31805a && this.f31806b == s90Var.f31806b && this.f31807c == s90Var.f31807c && this.f31808d == s90Var.f31808d && this.f31809e == s90Var.f31809e;
    }

    public final int hashCode() {
        r90 r90Var = this.f31805a;
        int iHashCode = (r90Var == null ? 0 : r90Var.hashCode()) * 31;
        r90 r90Var2 = this.f31806b;
        int iHashCode2 = (iHashCode + (r90Var2 == null ? 0 : r90Var2.hashCode())) * 31;
        r90 r90Var3 = this.f31807c;
        int iHashCode3 = (iHashCode2 + (r90Var3 == null ? 0 : r90Var3.hashCode())) * 31;
        r90 r90Var4 = this.f31808d;
        return this.f31809e.hashCode() + ((iHashCode3 + (r90Var4 != null ? r90Var4.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "AudioQualitySettings(mobile=" + this.f31805a + ", wifi=" + this.f31806b + ", downloadMobile=" + this.f31807c + ", downloadWifi=" + this.f31808d + ", motion=" + this.f31809e + ")";
    }
}
