package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class tg0 {
    public static final sg0 Companion = new sg0();

    /* JADX INFO: renamed from: a */
    public final int f33913a;

    /* JADX INFO: renamed from: b */
    public final String f33914b;

    /* JADX INFO: renamed from: c */
    public final String f33915c;

    /* JADX INFO: renamed from: d */
    public final float f33916d;

    public /* synthetic */ tg0(int i, int i2, String str, String str2, float f) {
        if (7 != (i & 7)) {
            s85.m9651F(i, 7, rg0.f30427a.mo24e());
            throw null;
        }
        this.f33913a = i2;
        this.f33914b = str;
        this.f33915c = str2;
        if ((i & 8) == 0) {
            this.f33916d = 0.0f;
        } else {
            this.f33916d = f;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tg0)) {
            return false;
        }
        tg0 tg0Var = (tg0) obj;
        return this.f33913a == tg0Var.f33913a && z14.m12812k(this.f33914b, tg0Var.f33914b) && z14.m12812k(this.f33915c, tg0Var.f33915c) && Float.compare(this.f33916d, tg0Var.f33916d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f33916d) + wv8.m11684c(wv8.m11684c(Integer.hashCode(this.f33913a) * 31, this.f33914b, 31), this.f33915c, 31);
    }

    public final String toString() {
        StringBuilder sbM7226n = ml1.m7226n(this.f33913a, "AvatarBadgePreview(slot=", ", instanceId=", this.f33914b, ", previewImageUrl=");
        sbM7226n.append(this.f33915c);
        sbM7226n.append(", rotationDegrees=");
        sbM7226n.append(this.f33916d);
        sbM7226n.append(")");
        return sbM7226n.toString();
    }

    public tg0(float f, int i, String str, String str2) {
        str.getClass();
        this.f33913a = i;
        this.f33914b = str;
        this.f33915c = str2;
        this.f33916d = f;
    }
}
