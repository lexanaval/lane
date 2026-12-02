package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class s07 {
    public static final r07 Companion = new r07();

    /* JADX INFO: renamed from: a */
    public final String f31393a;

    /* JADX INFO: renamed from: b */
    public final String f31394b;

    public /* synthetic */ s07(int i, String str, String str2) {
        if ((i & 1) == 0) {
            this.f31393a = null;
        } else {
            this.f31393a = str;
        }
        if ((i & 2) == 0) {
            this.f31394b = null;
        } else {
            this.f31394b = str2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s07)) {
            return false;
        }
        s07 s07Var = (s07) obj;
        return z14.m12812k(this.f31393a, s07Var.f31393a) && z14.m12812k(this.f31394b, s07Var.f31394b);
    }

    public final int hashCode() {
        String str = this.f31393a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f31394b;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return tc5.m10170m("PresenceApiError(code=", this.f31393a, ", message=", this.f31394b, ")");
    }

    public s07() {
        this.f31393a = null;
        this.f31394b = null;
    }
}
