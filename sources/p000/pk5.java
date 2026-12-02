package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class pk5 implements uk5 {

    /* JADX INFO: renamed from: i */
    public final int f27406i;

    /* JADX INFO: renamed from: j */
    public final String f27407j;

    /* JADX INFO: renamed from: k */
    public final Long f27408k;

    /* JADX INFO: renamed from: l */
    public final String f27409l;

    public pk5(int i, Long l, String str, String str2) {
        str.getClass();
        this.f27406i = i;
        this.f27407j = str;
        this.f27408k = l;
        this.f27409l = str2;
    }

    /* JADX INFO: renamed from: e */
    public static pk5 m8441e(pk5 pk5Var, String str, Long l, String str2, int i) {
        int i2 = pk5Var.f27406i;
        if ((i & 2) != 0) {
            str = pk5Var.f27407j;
        }
        if ((i & 4) != 0) {
            l = pk5Var.f27408k;
        }
        if ((i & 8) != 0) {
            str2 = pk5Var.f27409l;
        }
        pk5Var.getClass();
        str.getClass();
        return new pk5(i2, l, str, str2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pk5)) {
            return false;
        }
        pk5 pk5Var = (pk5) obj;
        return this.f27406i == pk5Var.f27406i && z14.m12812k(this.f27407j, pk5Var.f27407j) && z14.m12812k(this.f27408k, pk5Var.f27408k) && z14.m12812k(this.f27409l, pk5Var.f27409l);
    }

    public final int hashCode() {
        int iM11684c = wv8.m11684c(Integer.hashCode(this.f27406i) * 31, this.f27407j, 31);
        Long l = this.f27408k;
        int iHashCode = (iM11684c + (l == null ? 0 : l.hashCode())) * 31;
        String str = this.f27409l;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbM7226n = ml1.m7226n(this.f27406i, "HttpError(code=", ", message=", this.f27407j, ", retryAfterMs=");
        sbM7226n.append(this.f27408k);
        sbM7226n.append(", apiCode=");
        sbM7226n.append(this.f27409l);
        sbM7226n.append(")");
        return sbM7226n.toString();
    }

    public /* synthetic */ pk5(int i, String str, Long l, String str2, int i2) {
        this(i, (i2 & 4) != 0 ? null : l, str, (i2 & 8) != 0 ? null : str2);
    }
}
