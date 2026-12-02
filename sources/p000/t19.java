package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class t19 {

    /* JADX INFO: renamed from: a */
    public final String f33257a;

    /* JADX INFO: renamed from: b */
    public final long f33258b;

    public t19(long j, String str) {
        this.f33257a = str;
        this.f33258b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t19)) {
            return false;
        }
        t19 t19Var = (t19) obj;
        return this.f33257a.equals(t19Var.f33257a) && this.f33258b == t19Var.f33258b;
    }

    public final int hashCode() {
        return Long.hashCode(this.f33258b) + (this.f33257a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sbM10177t = tc5.m10177t(this.f33258b, "Owner(sessionKey=", this.f33257a, ", revision=");
        sbM10177t.append(")");
        return sbM10177t.toString();
    }
}
