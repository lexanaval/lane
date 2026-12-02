package p000;

import android.util.Base64;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class fg0 {

    /* JADX INFO: renamed from: a */
    public final String f9339a;

    /* JADX INFO: renamed from: b */
    public final byte[] f9340b;

    /* JADX INFO: renamed from: c */
    public final u37 f9341c;

    public fg0(String str, byte[] bArr, u37 u37Var) {
        this.f9339a = str;
        this.f9340b = bArr;
        this.f9341c = u37Var;
    }

    /* JADX INFO: renamed from: a */
    public static oa1 m3501a() {
        oa1 oa1Var = new oa1((byte) 12, false);
        oa1Var.f25078l = u37.f35054i;
        return oa1Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof fg0) {
            fg0 fg0Var = (fg0) obj;
            if (this.f9339a.equals(fg0Var.f9339a) && Arrays.equals(this.f9340b, fg0Var.f9340b) && this.f9341c.equals(fg0Var.f9341c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.f9339a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f9340b)) * 1000003) ^ this.f9341c.hashCode();
    }

    public final String toString() {
        byte[] bArr = this.f9340b;
        String strEncodeToString = bArr == null ? "" : Base64.encodeToString(bArr, 2);
        StringBuilder sb = new StringBuilder("TransportContext(");
        sb.append(this.f9339a);
        sb.append(", ");
        sb.append(this.f9341c);
        sb.append(", ");
        return ov6.m8187o(sb, strEncodeToString, ")");
    }
}
