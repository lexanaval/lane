package p000;

import androidx.core.graphics.drawable.IconCompat;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class c26 {

    /* JADX INFO: renamed from: a */
    public CharSequence f3571a;

    /* JADX INFO: renamed from: b */
    public IconCompat f3572b;

    /* JADX INFO: renamed from: c */
    public String f3573c;

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof c26)) {
            return false;
        }
        c26 c26Var = (c26) obj;
        String str = this.f3573c;
        String str2 = c26Var.f3573c;
        if (str != null || str2 != null) {
            return Objects.equals(str, str2);
        }
        if (Objects.equals(Objects.toString(this.f3571a), Objects.toString(c26Var.f3571a))) {
            Object obj2 = Boolean.FALSE;
            if (obj2.equals(obj2) && obj2.equals(obj2)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f3573c;
        if (str != null) {
            return str.hashCode();
        }
        CharSequence charSequence = this.f3571a;
        Boolean bool = Boolean.FALSE;
        return Objects.hash(charSequence, null, bool, bool);
    }
}
