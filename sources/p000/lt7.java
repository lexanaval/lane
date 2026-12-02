package p000;

import android.graphics.Point;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class lt7 {

    /* JADX INFO: renamed from: a */
    public final byte f20381a;

    /* JADX INFO: renamed from: b */
    public final int f20382b;

    /* JADX INFO: renamed from: c */
    public final Point f20383c;

    /* JADX WARN: Multi-variable type inference failed */
    public lt7(int i, int i2, Point point) {
        int i3 = point.x;
        int i4 = point.y;
        this.f20381a = i;
        this.f20382b = i2;
        this.f20383c = new Point(i3, i4);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof lt7)) {
            return false;
        }
        lt7 lt7Var = (lt7) obj;
        return this.f20381a == lt7Var.f20381a && this.f20382b == lt7Var.f20382b && this.f20383c.equals(lt7Var.f20383c);
    }

    public final int hashCode() {
        return this.f20383c.hashCode() + (((this.f20381a * 31) + this.f20382b) * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("RoundedCornerCompat{position=");
        byte b = this.f20381a;
        if (b == 0) {
            str = "TopLeft";
        } else if (b == 1) {
            str = "TopRight";
        } else if (b != 2) {
            str = b != 3 ? "Invalid" : "BottomLeft";
        } else {
            str = "BottomRight";
        }
        sb.append(str);
        sb.append(", radius=");
        sb.append(this.f20382b);
        sb.append(", center=");
        sb.append(this.f20383c);
        sb.append('}');
        return sb.toString();
    }
}
