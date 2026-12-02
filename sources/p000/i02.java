package p000;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class i02 {

    /* JADX INFO: renamed from: a */
    public final List f13570a;

    /* JADX INFO: renamed from: b */
    public final float[] f13571b;

    /* JADX INFO: renamed from: c */
    public final int f13572c;

    public i02(List list, float[] fArr) {
        this.f13570a = list;
        this.f13571b = fArr;
        if (list.size() != fArr.length) {
            vy3.m11157a("DraggableAnchors were constructed with inconsistent key-value sizes. Keys: " + list + " | Anchors: " + r00.m9098l0(fArr));
        }
        this.f13572c = fArr.length;
    }

    /* JADX INFO: renamed from: a */
    public final Object m4808a(float f) {
        float[] fArr = this.f13571b;
        int length = fArr.length;
        float f2 = Float.POSITIVE_INFINITY;
        int i = 0;
        int i2 = -1;
        int i3 = 0;
        while (i < length) {
            int i4 = i3 + 1;
            float fAbs = Math.abs(f - fArr[i]);
            if (fAbs <= f2) {
                i2 = i3;
                f2 = fAbs;
            }
            i++;
            i3 = i4;
        }
        if (i2 == -1) {
            return null;
        }
        return this.f13570a.get(i2);
    }

    /* JADX INFO: renamed from: b */
    public final Object m4809b(float f, boolean z) {
        float[] fArr = this.f13571b;
        int length = fArr.length;
        int i = 0;
        int i2 = -1;
        float f2 = Float.POSITIVE_INFINITY;
        int i3 = 0;
        while (i < length) {
            float f3 = fArr[i];
            int i4 = i3 + 1;
            float f4 = z ? f3 - f : f - f3;
            if (f4 < 0.0f) {
                f4 = Float.POSITIVE_INFINITY;
            }
            if (f4 <= f2) {
                i2 = i3;
                f2 = f4;
            }
            i++;
            i3 = i4;
        }
        if (i2 == -1) {
            return null;
        }
        return this.f13570a.get(i2);
    }

    /* JADX INFO: renamed from: c */
    public final boolean m4810c(Object obj) {
        return this.f13570a.indexOf(obj) != -1;
    }

    /* JADX INFO: renamed from: d */
    public final float m4811d() {
        float[] fArr = this.f13571b;
        if (fArr.length == 0) {
            return Float.NaN;
        }
        float fMax = fArr[0];
        int i = 1;
        int length = fArr.length - 1;
        if (1 <= length) {
            while (true) {
                fMax = Math.max(fMax, fArr[i]);
                if (i == length) {
                    break;
                }
                i++;
            }
        }
        return fMax;
    }

    /* JADX INFO: renamed from: e */
    public final float m4812e() {
        float[] fArr = this.f13571b;
        if (fArr.length == 0) {
            return Float.NaN;
        }
        float fMin = fArr[0];
        int i = 1;
        int length = fArr.length - 1;
        if (1 <= length) {
            while (true) {
                fMin = Math.min(fMin, fArr[i]);
                if (i == length) {
                    break;
                }
                i++;
            }
        }
        return fMin;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i02)) {
            return false;
        }
        i02 i02Var = (i02) obj;
        return z14.m12812k(this.f13570a, i02Var.f13570a) && Arrays.equals(this.f13571b, i02Var.f13571b) && this.f13572c == i02Var.f13572c;
    }

    /* JADX INFO: renamed from: f */
    public final float m4813f(Object obj) {
        int iIndexOf = this.f13570a.indexOf(obj);
        if (iIndexOf < 0) {
            return Float.NaN;
        }
        float[] fArr = this.f13571b;
        if (iIndexOf < fArr.length) {
            return fArr[iIndexOf];
        }
        return Float.NaN;
    }

    public final int hashCode() {
        return ((Arrays.hashCode(this.f13571b) + (this.f13570a.hashCode() * 31)) * 31) + this.f13572c;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001c  */
    public final String toString() {
        float f;
        StringBuilder sb = new StringBuilder("DraggableAnchors(anchors={");
        int i = 0;
        while (true) {
            int i2 = this.f13572c;
            if (i >= i2) {
                sb.append("})");
                return sb.toString();
            }
            Object objM12061l0 = xb1.m12061l0(i, this.f13570a);
            if (i >= 0) {
                float[] fArr = this.f13571b;
                if (i < fArr.length) {
                    f = fArr[i];
                } else {
                    f = Float.NaN;
                }
            } else {
                f = Float.NaN;
            }
            sb.append(objM12061l0 + "=" + f);
            if (i < i2 - 1) {
                sb.append(", ");
            }
            i++;
        }
    }
}
