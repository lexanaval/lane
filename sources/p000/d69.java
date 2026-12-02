package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class d69 {

    /* JADX INFO: renamed from: a */
    public final boolean f5608a;

    /* JADX INFO: renamed from: b */
    public final String f5609b;

    public /* synthetic */ d69(int i, String str) {
        this((i & 1) == 0, (i & 2) != 0 ? null : str);
    }

    /* JADX INFO: renamed from: a */
    public static d69 m2271a(d69 d69Var, int i) {
        boolean z = (i & 1) != 0 ? d69Var.f5608a : false;
        String str = (i & 2) != 0 ? d69Var.f5609b : null;
        d69Var.getClass();
        return new d69(z, str);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d69)) {
            return false;
        }
        d69 d69Var = (d69) obj;
        return this.f5608a == d69Var.f5608a && z14.m12812k(this.f5609b, d69Var.f5609b);
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.f5608a) * 31;
        String str = this.f5609b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return "TrackRadioUiState(isGenerating=" + this.f5608a + ", error=" + this.f5609b + ")";
    }

    public d69(boolean z, String str) {
        this.f5608a = z;
        this.f5609b = str;
    }
}
