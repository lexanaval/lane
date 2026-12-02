package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class rq1 {
    public static final qq1 Companion = new qq1();

    /* JADX INFO: renamed from: a */
    public final String f31002a;

    /* JADX INFO: renamed from: b */
    public final String f31003b;

    public /* synthetic */ rq1(int i, String str, String str2) {
        if (3 != (i & 3)) {
            s85.m9651F(i, 3, pq1.f27669a.mo24e());
            throw null;
        }
        this.f31002a = str;
        this.f31003b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rq1)) {
            return false;
        }
        rq1 rq1Var = (rq1) obj;
        return z14.m12812k(this.f31002a, rq1Var.f31002a) && z14.m12812k(this.f31003b, rq1Var.f31003b);
    }

    public final int hashCode() {
        return this.f31003b.hashCode() + (this.f31002a.hashCode() * 31);
    }

    public final String toString() {
        return tc5.m10170m("CreateShareRequest(type=", this.f31002a, ", id=", this.f31003b, ")");
    }

    public rq1(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.f31002a = str;
        this.f31003b = str2;
    }
}
