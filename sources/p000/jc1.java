package p000;

import android.graphics.ColorFilter;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class jc1 extends fc1 {

    /* JADX INFO: renamed from: b */
    public float[] f15997b;

    /* JADX INFO: renamed from: a */
    public final float[] m5559a() {
        float[] fArr = this.f15997b;
        if (fArr != null) {
            return fArr;
        }
        ColorFilter colorFilter = this.f9182a;
        if (!(colorFilter instanceof ColorMatrixColorFilter)) {
            fr2.m3618q("Unable to obtain ColorMatrix from Android ColorMatrixColorFilter. This method was invoked on an unsupported Android version");
            return null;
        }
        ColorMatrix colorMatrix = new ColorMatrix();
        ((ColorMatrixColorFilter) colorFilter).getColorMatrix(colorMatrix);
        float[] array = colorMatrix.getArray();
        this.f15997b = array;
        return array;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof jc1) && Arrays.equals(m5559a(), ((jc1) obj).m5559a());
    }

    public final int hashCode() {
        float[] fArr = this.f15997b;
        if (fArr != null) {
            return Arrays.hashCode(fArr);
        }
        return 0;
    }

    public final String toString() {
        float[] fArr = this.f15997b;
        return ml1.m7224l("ColorMatrixColorFilter(colorMatrix=", fArr == null ? "null" : ml1.m7224l("ColorMatrix(values=", Arrays.toString(fArr), ")"), ")");
    }
}
