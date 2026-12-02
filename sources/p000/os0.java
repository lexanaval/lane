package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class os0 {
    public static final ns0 Companion = new ns0();

    /* JADX INFO: renamed from: a */
    public final String f26161a;

    /* JADX INFO: renamed from: b */
    public final String f26162b;

    /* JADX INFO: renamed from: c */
    public final String f26163c;

    public /* synthetic */ os0(int i, String str, String str2, String str3) {
        if ((i & 1) == 0) {
            this.f26161a = null;
        } else {
            this.f26161a = str;
        }
        if ((i & 2) == 0) {
            this.f26162b = null;
        } else {
            this.f26162b = str2;
        }
        if ((i & 4) == 0) {
            this.f26163c = null;
        } else {
            this.f26163c = str3;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof os0)) {
            return false;
        }
        os0 os0Var = (os0) obj;
        return z14.m12812k(this.f26161a, os0Var.f26161a) && z14.m12812k(this.f26162b, os0Var.f26162b) && z14.m12812k(this.f26163c, os0Var.f26163c);
    }

    public final int hashCode() {
        String str = this.f26161a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f26162b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f26163c;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        return ov6.m8187o(ml1.m7228p("BadgeApiError(code=", this.f26161a, ", message=", this.f26162b, ", requestId="), this.f26163c, ")");
    }

    public os0() {
        this.f26161a = null;
        this.f26162b = null;
        this.f26163c = null;
    }
}
