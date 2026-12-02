package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class ri7 {
    public static final qi7 Companion = new qi7();

    /* JADX INFO: renamed from: f */
    public static final kf4[] f30600f = {null, null, o99.m7840K(hj4.f12910j, new gf7((byte) 17)), null, null};

    /* JADX INFO: renamed from: a */
    public final String f30601a;

    /* JADX INFO: renamed from: b */
    public final int f30602b;

    /* JADX INFO: renamed from: c */
    public final EnumC0527o6 f30603c;

    /* JADX INFO: renamed from: d */
    public final String f30604d;

    /* JADX INFO: renamed from: e */
    public final String f30605e;

    public /* synthetic */ ri7(int i, String str, int i2, EnumC0527o6 enumC0527o6, String str2, String str3) {
        if (31 != (i & 31)) {
            s85.m9651F(i, 31, pi7.f27352a.mo24e());
            throw null;
        }
        this.f30601a = str;
        this.f30602b = i2;
        this.f30603c = enumC0527o6;
        this.f30604d = str2;
        this.f30605e = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ri7)) {
            return false;
        }
        ri7 ri7Var = (ri7) obj;
        return z14.m12812k(this.f30601a, ri7Var.f30601a) && this.f30602b == ri7Var.f30602b && this.f30603c == ri7Var.f30603c && z14.m12812k(this.f30604d, ri7Var.f30604d) && z14.m12812k(this.f30605e, ri7Var.f30605e);
    }

    public final int hashCode() {
        return this.f30605e.hashCode() + wv8.m11684c((this.f30603c.hashCode() + tc5.m10160c(this.f30602b, this.f30601a.hashCode() * 31, 31)) * 31, this.f30604d, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RecommendationTracking(token=");
        sb.append(this.f30601a);
        sb.append(", position=");
        sb.append(this.f30602b);
        sb.append(", kind=");
        sb.append(this.f30603c);
        sb.append(", entityId=");
        sb.append(this.f30604d);
        sb.append(", modelVersion=");
        return ov6.m8187o(sb, this.f30605e, ")");
    }
}
