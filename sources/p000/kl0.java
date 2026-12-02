package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class kl0 {
    public static final jl0 Companion = new jl0();

    /* JADX INFO: renamed from: a */
    public final String f18227a;

    /* JADX INFO: renamed from: b */
    public final long f18228b;

    /* JADX INFO: renamed from: c */
    public final nl0 f18229c;

    /* JADX INFO: renamed from: d */
    public final long f18230d;

    /* JADX INFO: renamed from: e */
    public final long f18231e;

    /* JADX INFO: renamed from: f */
    public final long f18232f;

    public /* synthetic */ kl0(int i, String str, long j, nl0 nl0Var, long j2, long j3, long j4) {
        if (63 != (i & 63)) {
            s85.m9651F(i, 63, il0.f14717a.mo24e());
            throw null;
        }
        this.f18227a = str;
        this.f18228b = j;
        this.f18229c = nl0Var;
        this.f18230d = j2;
        this.f18231e = j3;
        this.f18232f = j4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kl0)) {
            return false;
        }
        kl0 kl0Var = (kl0) obj;
        return z14.m12812k(this.f18227a, kl0Var.f18227a) && this.f18228b == kl0Var.f18228b && z14.m12812k(this.f18229c, kl0Var.f18229c) && this.f18230d == kl0Var.f18230d && this.f18231e == kl0Var.f18231e && this.f18232f == kl0Var.f18232f;
    }

    public final int hashCode() {
        return Long.hashCode(this.f18232f) + tc5.m10161d(tc5.m10161d((this.f18229c.hashCode() + tc5.m10161d(this.f18227a.hashCode() * 31, 31, this.f18228b)) * 31, 31, this.f18230d), 31, this.f18231e);
    }

    public final String toString() {
        StringBuilder sbM10177t = tc5.m10177t(this.f18228b, "BadgeCatalogCollection(id=", this.f18227a, ", revision=");
        sbM10177t.append(", definition=");
        sbM10177t.append(this.f18229c);
        sbM10177t.append(", dropCount=");
        sbM10177t.append(this.f18230d);
        tc5.m10182y(sbM10177t, ", createdAt=", this.f18231e, ", updatedAt=");
        return ml1.m7223k(this.f18232f, ")", sbM10177t);
    }
}
