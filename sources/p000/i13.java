package p000;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class i13 implements g13 {

    /* JADX INFO: renamed from: a */
    public final float[] f13603a;

    /* JADX INFO: renamed from: b */
    public final float[] f13604b;

    public i13(float[] fArr, float[] fArr2) {
        if (fArr.length != fArr2.length || fArr.length == 0) {
            fr2.m3618q("Array lengths must match and be nonzero");
            throw null;
        }
        this.f13603a = fArr;
        this.f13604b = fArr2;
    }

    @Override // p000.g13
    /* JADX INFO: renamed from: a */
    public final float mo3897a(float f) {
        return b04.m746J(f, this.f13604b, this.f13603a);
    }

    @Override // p000.g13
    /* JADX INFO: renamed from: b */
    public final float mo3898b(float f) {
        return b04.m746J(f, this.f13603a, this.f13604b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof i13)) {
            return false;
        }
        i13 i13Var = (i13) obj;
        return Arrays.equals(this.f13603a, i13Var.f13603a) && Arrays.equals(this.f13604b, i13Var.f13604b);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f13604b) + (Arrays.hashCode(this.f13603a) * 31);
    }

    public final String toString() {
        String string = Arrays.toString(this.f13603a);
        string.getClass();
        String string2 = Arrays.toString(this.f13604b);
        string2.getClass();
        return "FontScaleConverter{fromSpValues=" + string + ", toDpValues=" + string2 + "}";
    }
}
