package p000;

import android.net.Uri;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class f45 {

    /* JADX INFO: renamed from: b */
    public static final String f8798b;

    /* JADX INFO: renamed from: a */
    public final Uri f8799a;

    static {
        String str = fh9.f9454a;
        f8798b = "0";
    }

    public f45(rg2 rg2Var) {
        this.f8799a = (Uri) rg2Var.f30433j;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof f45) && this.f8799a.equals(((f45) obj).f8799a);
        }
        return true;
    }

    public final int hashCode() {
        return this.f8799a.hashCode() * 31;
    }
}
