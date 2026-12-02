package p000;

import android.text.TextUtils;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public class k75 {

    /* JADX INFO: renamed from: a */
    public final String f17393a;

    /* JADX INFO: renamed from: b */
    public final int f17394b;

    /* JADX INFO: renamed from: c */
    public final int f17395c;

    public k75(int i, String str, int i2) {
        this.f17393a = str;
        this.f17394b = i;
        this.f17395c = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k75)) {
            return false;
        }
        k75 k75Var = (k75) obj;
        int i = k75Var.f17395c;
        String str = k75Var.f17393a;
        int i2 = k75Var.f17394b;
        int i3 = this.f17395c;
        String str2 = this.f17393a;
        int i4 = this.f17394b;
        if (i4 < 0 || i2 < 0) {
            return TextUtils.equals(str2, str) && i3 == i;
        }
        return TextUtils.equals(str2, str) && i4 == i2 && i3 == i;
    }

    public final int hashCode() {
        return Objects.hash(this.f17393a, Integer.valueOf(this.f17395c));
    }
}
