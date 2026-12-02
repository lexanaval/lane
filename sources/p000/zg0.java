package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class zg0 {
    public static final yg0 Companion = new yg0();

    /* JADX INFO: renamed from: e */
    public static final kf4[] f43329e = {null, o99.m7840K(hj4.f12910j, new u50((byte) 14)), null, null};

    /* JADX INFO: renamed from: a */
    public final int f43330a;

    /* JADX INFO: renamed from: b */
    public final qg0 f43331b;

    /* JADX INFO: renamed from: c */
    public final String f43332c;

    /* JADX INFO: renamed from: d */
    public final float f43333d;

    public /* synthetic */ zg0(int i, int i2, qg0 qg0Var, String str, float f) {
        if (3 != (i & 3)) {
            s85.m9651F(i, 3, xg0.f40260a.mo24e());
            throw null;
        }
        this.f43330a = i2;
        this.f43331b = qg0Var;
        if ((i & 4) == 0) {
            this.f43332c = null;
        } else {
            this.f43332c = str;
        }
        if ((i & 8) == 0) {
            this.f43333d = 0.0f;
        } else {
            this.f43333d = f;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zg0)) {
            return false;
        }
        zg0 zg0Var = (zg0) obj;
        return this.f43330a == zg0Var.f43330a && this.f43331b == zg0Var.f43331b && z14.m12812k(this.f43332c, zg0Var.f43332c) && Float.compare(this.f43333d, zg0Var.f43333d) == 0;
    }

    public final int hashCode() {
        int iHashCode = (this.f43331b.hashCode() + (Integer.hashCode(this.f43330a) * 31)) * 31;
        String str = this.f43332c;
        return Float.hashCode(this.f43333d) + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        return "AvatarBadgeSlotUpdate(slot=" + this.f43330a + ", kind=" + this.f43331b + ", instanceId=" + this.f43332c + ", rotationDegrees=" + this.f43333d + ")";
    }

    public zg0(int i, qg0 qg0Var, String str, float f) {
        qg0Var.getClass();
        this.f43330a = i;
        this.f43331b = qg0Var;
        this.f43332c = str;
        this.f43333d = f;
    }
}
