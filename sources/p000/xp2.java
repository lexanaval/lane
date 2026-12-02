package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class xp2 implements fe9 {
    public static final wp2 Companion = new wp2();

    /* JADX INFO: renamed from: i */
    public static final kf4[] f40718i = {null, null, null, o99.m7840K(hj4.f12910j, new xj2((byte) 4)), null, null, null, null};

    /* JADX INFO: renamed from: a */
    public final String f40719a;

    /* JADX INFO: renamed from: b */
    public final String f40720b;

    /* JADX INFO: renamed from: c */
    public final long f40721c;

    /* JADX INFO: renamed from: d */
    public final EnumC0527o6 f40722d;

    /* JADX INFO: renamed from: e */
    public final String f40723e;

    /* JADX INFO: renamed from: f */
    public final C0563p5 f40724f;

    /* JADX INFO: renamed from: g */
    public final String f40725g;

    /* JADX INFO: renamed from: h */
    public final String f40726h;

    public /* synthetic */ xp2(int i, String str, String str2, long j, EnumC0527o6 enumC0527o6, String str3, C0563p5 c0563p5, String str4, String str5) {
        if (63 != (i & 63)) {
            s85.m9651F(i, 63, vp2.f37412a.mo24e());
            throw null;
        }
        this.f40719a = str;
        this.f40720b = str2;
        this.f40721c = j;
        this.f40722d = enumC0527o6;
        this.f40723e = str3;
        this.f40724f = c0563p5;
        if ((i & 64) == 0) {
            this.f40725g = null;
        } else {
            this.f40725g = str4;
        }
        if ((i & 128) == 0) {
            this.f40726h = null;
        } else {
            this.f40726h = str5;
        }
    }

    @Override // p000.fe9
    /* JADX INFO: renamed from: a */
    public final long mo3485a() {
        return this.f40721c;
    }

    @Override // p000.fe9
    /* JADX INFO: renamed from: b */
    public final String mo3486b() {
        return this.f40719a;
    }

    @Override // p000.fe9
    /* JADX INFO: renamed from: c */
    public final String mo3487c() {
        return this.f40720b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xp2)) {
            return false;
        }
        xp2 xp2Var = (xp2) obj;
        return z14.m12812k(this.f40719a, xp2Var.f40719a) && z14.m12812k(this.f40720b, xp2Var.f40720b) && this.f40721c == xp2Var.f40721c && this.f40722d == xp2Var.f40722d && z14.m12812k(this.f40723e, xp2Var.f40723e) && z14.m12812k(this.f40724f, xp2Var.f40724f) && z14.m12812k(this.f40725g, xp2Var.f40725g) && z14.m12812k(this.f40726h, xp2Var.f40726h);
    }

    public final int hashCode() {
        int iHashCode = (this.f40724f.hashCode() + wv8.m11684c((this.f40722d.hashCode() + tc5.m10161d(wv8.m11684c(this.f40719a.hashCode() * 31, this.f40720b, 31), 31, this.f40721c)) * 31, this.f40723e, 31)) * 31;
        String str = this.f40725g;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f40726h;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbM7228p = ml1.m7228p("EntityOpenEvent(eventId=", this.f40719a, ", sessionId=", this.f40720b, ", occurredAt=");
        sbM7228p.append(this.f40721c);
        sbM7228p.append(", kind=");
        sbM7228p.append(this.f40722d);
        sbM7228p.append(", entityId=");
        sbM7228p.append(this.f40723e);
        sbM7228p.append(", context=");
        sbM7228p.append(this.f40724f);
        ml1.m7235w(sbM7228p, ", trackingToken=", this.f40725g, ", searchToken=", this.f40726h);
        sbM7228p.append(")");
        return sbM7228p.toString();
    }

    public xp2(String str, String str2, long j, EnumC0527o6 enumC0527o6, String str3, C0563p5 c0563p5, String str4, int i) {
        str4 = (i & 64) != 0 ? null : str4;
        tc5.m10180w(str, str2, str3);
        this.f40719a = str;
        this.f40720b = str2;
        this.f40721c = j;
        this.f40722d = enumC0527o6;
        this.f40723e = str3;
        this.f40724f = c0563p5;
        this.f40725g = str4;
        this.f40726h = null;
    }
}
