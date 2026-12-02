package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class qr5 extends cr4 {

    /* JADX INFO: renamed from: b */
    public final wh0 f29260b;

    /* JADX INFO: renamed from: c */
    public final mn4 f29261c;

    public qr5(wh0 wh0Var, mn4 mn4Var) {
        wh0Var.getClass();
        this.f29260b = wh0Var;
        this.f29261c = mn4Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qr5)) {
            return false;
        }
        qr5 qr5Var = (qr5) obj;
        return z14.m12812k(this.f29260b, qr5Var.f29260b) && z14.m12812k(this.f29261c, qr5Var.f29261c);
    }

    public final int hashCode() {
        int iHashCode = this.f29260b.hashCode() * 31;
        mn4 mn4Var = this.f29261c;
        return iHashCode + (mn4Var == null ? 0 : mn4Var.hashCode());
    }

    public final String toString() {
        return "OnBackPressedCallbackInfo(callback=" + this.f29260b + ", owner=" + this.f29261c + ')';
    }
}
