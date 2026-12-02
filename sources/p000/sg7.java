package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class sg7 {
    public static final rg7 Companion = new rg7();

    /* JADX INFO: renamed from: e */
    public static final kf4[] f32254e;

    /* JADX INFO: renamed from: a */
    public final EnumC0527o6 f32255a;

    /* JADX INFO: renamed from: b */
    public final String f32256b;

    /* JADX INFO: renamed from: c */
    public final nh7 f32257c;

    /* JADX INFO: renamed from: d */
    public final long f32258d;

    static {
        gf7 gf7Var = new gf7((byte) 7);
        hj4 hj4Var = hj4.f12910j;
        f32254e = new kf4[]{o99.m7840K(hj4Var, gf7Var), null, o99.m7840K(hj4Var, new gf7((byte) 8)), null};
    }

    public /* synthetic */ sg7(int i, EnumC0527o6 enumC0527o6, String str, nh7 nh7Var, long j) {
        if (15 != (i & 15)) {
            s85.m9651F(i, 15, qg7.f28798a.mo24e());
            throw null;
        }
        this.f32255a = enumC0527o6;
        this.f32256b = str;
        this.f32257c = nh7Var;
        this.f32258d = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sg7)) {
            return false;
        }
        sg7 sg7Var = (sg7) obj;
        return this.f32255a == sg7Var.f32255a && z14.m12812k(this.f32256b, sg7Var.f32256b) && this.f32257c == sg7Var.f32257c && this.f32258d == sg7Var.f32258d;
    }

    public final int hashCode() {
        return Long.hashCode(this.f32258d) + ((this.f32257c.hashCode() + wv8.m11684c(this.f32255a.hashCode() * 31, this.f32256b, 31)) * 31);
    }

    public final String toString() {
        return "RecommendationFeedback(kind=" + this.f32255a + ", id=" + this.f32256b + ", value=" + this.f32257c + ", updatedAt=" + this.f32258d + ")";
    }
}
