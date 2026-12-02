package p000;

import android.net.Uri;
import android.os.Bundle;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class o45 {

    /* JADX INFO: renamed from: d */
    public static final o45 f24819d = new o45(new j05((byte) 1, false));

    /* JADX INFO: renamed from: e */
    public static final String f24820e;

    /* JADX INFO: renamed from: f */
    public static final String f24821f;

    /* JADX INFO: renamed from: g */
    public static final String f24822g;

    /* JADX INFO: renamed from: a */
    public final Uri f24823a;

    /* JADX INFO: renamed from: b */
    public final String f24824b;

    /* JADX INFO: renamed from: c */
    public final Bundle f24825c;

    static {
        String str = fh9.f9454a;
        f24820e = "0";
        f24821f = "1";
        f24822g = "2";
    }

    public o45(j05 j05Var) {
        this.f24823a = (Uri) j05Var.f15462j;
        this.f24824b = (String) j05Var.f15463k;
        this.f24825c = (Bundle) j05Var.f15464l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o45)) {
            return false;
        }
        o45 o45Var = (o45) obj;
        if (Objects.equals(this.f24823a, o45Var.f24823a) && Objects.equals(this.f24824b, o45Var.f24824b)) {
            if ((this.f24825c == null) == (o45Var.f24825c == null)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        Uri uri = this.f24823a;
        int iHashCode = (uri == null ? 0 : uri.hashCode()) * 31;
        String str = this.f24824b;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + (this.f24825c != null ? 1 : 0);
    }
}
