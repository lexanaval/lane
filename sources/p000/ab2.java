package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ab2 {

    /* JADX INFO: renamed from: a */
    public final int f452a;

    /* JADX INFO: renamed from: b */
    public final int f453b;

    /* JADX INFO: renamed from: c */
    public final boolean f454c;

    public ab2(int i, int i2, boolean z) {
        this.f452a = i;
        this.f453b = i2;
        this.f454c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ab2)) {
            return false;
        }
        ab2 ab2Var = (ab2) obj;
        return this.f452a == ab2Var.f452a && this.f453b == ab2Var.f453b && this.f454c == ab2Var.f454c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f454c) + tc5.m10160c(this.f453b, Integer.hashCode(this.f452a) * 31, 31);
    }

    public final String toString() {
        return tc5.m10174q(tc5.m10178u("DownloadReadout(count=", this.f452a, ", speedTenths=", this.f453b, ", complete="), this.f454c, ")");
    }
}
