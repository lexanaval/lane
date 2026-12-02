package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class ub0 {
    public static final tb0 Companion = new tb0();

    /* JADX INFO: renamed from: a */
    public final String f35372a;

    /* JADX INFO: renamed from: b */
    public final String f35373b;

    /* JADX INFO: renamed from: c */
    public final String f35374c;

    /* JADX INFO: renamed from: d */
    public final String f35375d;

    public /* synthetic */ ub0(int i, String str, String str2, String str3, String str4) {
        if (15 != (i & 15)) {
            s85.m9651F(i, 15, sb0.f32049a.mo24e());
            throw null;
        }
        this.f35372a = str;
        this.f35373b = str2;
        this.f35374c = str3;
        this.f35375d = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ub0)) {
            return false;
        }
        ub0 ub0Var = (ub0) obj;
        return z14.m12812k(this.f35372a, ub0Var.f35372a) && z14.m12812k(this.f35373b, ub0Var.f35373b) && z14.m12812k(this.f35374c, ub0Var.f35374c) && z14.m12812k(this.f35375d, ub0Var.f35375d);
    }

    public final int hashCode() {
        return this.f35375d.hashCode() + wv8.m11684c(wv8.m11684c(this.f35372a.hashCode() * 31, this.f35373b, 31), this.f35374c, 31);
    }

    public final String toString() {
        return ml1.m7225m(ml1.m7228p("AuthDeviceInfo(deviceName=", this.f35372a, ", platform=", this.f35373b, ", osVersion="), this.f35374c, ", appVersion=", this.f35375d, ")");
    }

    public ub0(String str, String str2, String str3) {
        str2.getClass();
        this.f35372a = str;
        this.f35373b = "android";
        this.f35374c = str2;
        this.f35375d = str3;
    }
}
