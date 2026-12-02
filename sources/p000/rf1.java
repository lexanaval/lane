package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class rf1 {
    public static final qf1 Companion = new qf1();

    /* JADX INFO: renamed from: a */
    public final String f30400a;

    /* JADX INFO: renamed from: b */
    public final String f30401b;

    public /* synthetic */ rf1(int i, String str, String str2) {
        if (3 != (i & 3)) {
            s85.m9651F(i, 3, pf1.f27215a.mo24e());
            throw null;
        }
        this.f30400a = str;
        this.f30401b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rf1)) {
            return false;
        }
        rf1 rf1Var = (rf1) obj;
        return z14.m12812k(this.f30400a, rf1Var.f30400a) && z14.m12812k(this.f30401b, rf1Var.f30401b);
    }

    public final int hashCode() {
        return this.f30401b.hashCode() + (this.f30400a.hashCode() * 31);
    }

    public final String toString() {
        return tc5.m10170m("CompletedResourceMarker(url=", this.f30400a, ", fingerprint=", this.f30401b, ")");
    }

    public rf1(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.f30400a = str;
        this.f30401b = str2;
    }
}
