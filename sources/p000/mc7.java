package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class mc7 {
    public static final lc7 Companion = new lc7();

    /* JADX INFO: renamed from: h */
    public static final kf4[] f22003h;

    /* JADX INFO: renamed from: a */
    public final int f22004a;

    /* JADX INFO: renamed from: b */
    public final int f22005b;

    /* JADX INFO: renamed from: c */
    public final List f22006c;

    /* JADX INFO: renamed from: d */
    public final List f22007d;

    /* JADX INFO: renamed from: e */
    public final boolean f22008e;

    /* JADX INFO: renamed from: f */
    public final boolean f22009f;

    /* JADX INFO: renamed from: g */
    public final boolean f22010g;

    static {
        ct6 ct6Var = new ct6((byte) 28);
        hj4 hj4Var = hj4.f12910j;
        f22003h = new kf4[]{null, null, o99.m7840K(hj4Var, ct6Var), o99.m7840K(hj4Var, new ct6((byte) 29)), null, null, null};
    }

    public /* synthetic */ mc7(int i, int i2, int i3, List list, List list2, boolean z, boolean z2, boolean z3) {
        if (127 != (i & 127)) {
            s85.m9651F(i, 127, kc7.f17610a.mo24e());
            throw null;
        }
        this.f22004a = i2;
        this.f22005b = i3;
        this.f22006c = list;
        this.f22007d = list2;
        this.f22008e = z;
        this.f22009f = z2;
        this.f22010g = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mc7)) {
            return false;
        }
        mc7 mc7Var = (mc7) obj;
        return this.f22004a == mc7Var.f22004a && this.f22005b == mc7Var.f22005b && z14.m12812k(this.f22006c, mc7Var.f22006c) && z14.m12812k(this.f22007d, mc7Var.f22007d) && this.f22008e == mc7Var.f22008e && this.f22009f == mc7Var.f22009f && this.f22010g == mc7Var.f22010g;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f22010g) + wv8.m11683b(wv8.m11683b(wv8.m11682a(wv8.m11682a(tc5.m10160c(this.f22005b, Integer.hashCode(this.f22004a) * 31, 31), 31, this.f22006c), 31, this.f22007d), 31, this.f22008e), 31, this.f22009f);
    }

    public final String toString() {
        StringBuilder sbM10178u = tc5.m10178u("PushCapabilitiesResponse(registrationVersion=", this.f22004a, ", payloadVersion=", this.f22005b, ", providers=");
        sbM10178u.append(this.f22006c);
        sbM10178u.append(", platforms=");
        sbM10178u.append(this.f22007d);
        sbM10178u.append(", deviceScoped=");
        tc5.m10157B(sbM10178u, this.f22008e, ", sessionBound=", this.f22009f, ", unregisterSupported=");
        return tc5.m10174q(sbM10178u, this.f22010g, ")");
    }
}
