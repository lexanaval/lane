package p000;

import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class x86 {

    /* JADX INFO: renamed from: c */
    public static final x86 f39956c = new x86(1.0f, 1.0f);

    /* JADX INFO: renamed from: d */
    public static final String f39957d;

    /* JADX INFO: renamed from: e */
    public static final String f39958e;

    /* JADX INFO: renamed from: a */
    public final float f39959a;

    /* JADX INFO: renamed from: b */
    public final float f39960b;

    static {
        String str = fh9.f9454a;
        f39957d = "0";
        f39958e = "1";
    }

    public x86(float f, float f2) {
        du4.m2555o(f > 0.0f);
        du4.m2555o(f2 > 0.0f);
        this.f39959a = f;
        this.f39960b = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && x86.class == obj.getClass()) {
            x86 x86Var = (x86) obj;
            if (this.f39959a == x86Var.f39959a && this.f39960b == x86Var.f39960b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.floatToRawIntBits(this.f39960b) + ((Float.floatToRawIntBits(this.f39959a) + 527) * 31);
    }

    public final String toString() {
        Object[] objArr = {Float.valueOf(this.f39959a), Float.valueOf(this.f39960b)};
        String str = fh9.f9454a;
        return String.format(Locale.US, "PlaybackParameters(speed=%.2f, pitch=%.2f)", objArr);
    }
}
