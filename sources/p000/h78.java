package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class h78 extends tb5 {

    /* JADX INFO: renamed from: i */
    public final float f12339i;

    /* JADX INFO: renamed from: j */
    public final k78 f12340j;

    /* JADX INFO: renamed from: k */
    public final boolean f12341k;

    /* JADX INFO: renamed from: l */
    public final long f12342l;

    /* JADX INFO: renamed from: m */
    public final long f12343m;

    public h78(float f, k78 k78Var, boolean z, long j, long j2) {
        this.f12339i = f;
        this.f12340j = k78Var;
        this.f12341k = z;
        this.f12342l = j;
        this.f12343m = j2;
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: a */
    public final nb5 mo8a() {
        return new by0(new j17(this, (byte) 22));
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: b */
    public final void mo9b(nb5 nb5Var) {
        by0 by0Var = (by0) nb5Var;
        j17 j17Var = new j17(this, (byte) 22);
        by0Var.f3426w = j17Var;
        yb4.m12569C(by0Var, j17Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h78)) {
            return false;
        }
        h78 h78Var = (h78) obj;
        if (!gb2.m3991c(this.f12339i, h78Var.f12339i) || !this.f12340j.equals(h78Var.f12340j) || this.f12341k != h78Var.f12341k) {
            return false;
        }
        long j = h78Var.f12342l;
        int i = bc1.f2456j;
        return ua9.m10669a(this.f12342l, j) && ua9.m10669a(this.f12343m, h78Var.f12343m);
    }

    public final int hashCode() {
        int iM11683b = wv8.m11683b((this.f12340j.hashCode() + (Float.hashCode(this.f12339i) * 31)) * 31, 31, this.f12341k);
        int i = bc1.f2456j;
        return Long.hashCode(this.f12343m) + tc5.m10161d(iM11683b, 31, this.f12342l);
    }

    public final String toString() {
        String strM3992d = gb2.m3992d(this.f12339i);
        String strM1011i = bc1.m1011i(this.f12342l);
        String strM1011i2 = bc1.m1011i(this.f12343m);
        StringBuilder sb = new StringBuilder("ShadowGraphicsLayerElement(elevation=");
        sb.append(strM3992d);
        sb.append(", shape=");
        sb.append(this.f12340j);
        sb.append(", clip=");
        tc5.m10156A(sb, this.f12341k, ", ambientColor=", strM1011i, ", spotColor=");
        return ov6.m8187o(sb, strM1011i2, ")");
    }
}
