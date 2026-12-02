package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class wg0 {
    public static final vg0 Companion = new vg0();

    /* JADX INFO: renamed from: f */
    public static final kf4[] f38649f = {null, o99.m7840K(hj4.f12910j, new u50((byte) 13)), null, null, null};

    /* JADX INFO: renamed from: a */
    public final int f38650a;

    /* JADX INFO: renamed from: b */
    public final qg0 f38651b;

    /* JADX INFO: renamed from: c */
    public final yp0 f38652c;

    /* JADX INFO: renamed from: d */
    public final float f38653d;

    /* JADX INFO: renamed from: e */
    public final String f38654e;

    public /* synthetic */ wg0(int i, int i2, qg0 qg0Var, yp0 yp0Var, float f, String str) {
        if (3 != (i & 3)) {
            s85.m9651F(i, 3, ug0.f35628a.mo24e());
            throw null;
        }
        this.f38650a = i2;
        this.f38651b = qg0Var;
        if ((i & 4) == 0) {
            this.f38652c = null;
        } else {
            this.f38652c = yp0Var;
        }
        if ((i & 8) == 0) {
            this.f38653d = 0.0f;
        } else {
            this.f38653d = f;
        }
        if ((i & 16) == 0) {
            this.f38654e = null;
        } else {
            this.f38654e = str;
        }
    }

    /* JADX INFO: renamed from: a */
    public static wg0 m11493a(wg0 wg0Var, int i, float f, int i2) {
        if ((i2 & 1) != 0) {
            i = wg0Var.f38650a;
        }
        int i3 = i;
        qg0 qg0Var = wg0Var.f38651b;
        yp0 yp0Var = wg0Var.f38652c;
        if ((i2 & 8) != 0) {
            f = wg0Var.f38653d;
        }
        String str = wg0Var.f38654e;
        qg0Var.getClass();
        return new wg0(i3, qg0Var, yp0Var, f, str);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wg0)) {
            return false;
        }
        wg0 wg0Var = (wg0) obj;
        return this.f38650a == wg0Var.f38650a && this.f38651b == wg0Var.f38651b && z14.m12812k(this.f38652c, wg0Var.f38652c) && Float.compare(this.f38653d, wg0Var.f38653d) == 0 && z14.m12812k(this.f38654e, wg0Var.f38654e);
    }

    public final int hashCode() {
        int iHashCode = (this.f38651b.hashCode() + (Integer.hashCode(this.f38650a) * 31)) * 31;
        yp0 yp0Var = this.f38652c;
        int iM7213a = ml1.m7213a(this.f38653d, (iHashCode + (yp0Var == null ? 0 : yp0Var.hashCode())) * 31, 31);
        String str = this.f38654e;
        return iM7213a + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AvatarBadgeSlot(slot=");
        sb.append(this.f38650a);
        sb.append(", kind=");
        sb.append(this.f38651b);
        sb.append(", badge=");
        sb.append(this.f38652c);
        sb.append(", rotationDegrees=");
        sb.append(this.f38653d);
        sb.append(", previewImageUrl=");
        return ov6.m8187o(sb, this.f38654e, ")");
    }

    public wg0(int i, qg0 qg0Var, yp0 yp0Var, float f, String str) {
        qg0Var.getClass();
        this.f38650a = i;
        this.f38651b = qg0Var;
        this.f38652c = yp0Var;
        this.f38653d = f;
        this.f38654e = str;
    }
}
