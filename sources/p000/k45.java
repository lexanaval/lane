package p000;

import android.net.Uri;
import java.util.Arrays;
import java.util.Objects;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class k45 {

    /* JADX INFO: renamed from: i */
    public static final String f17277i;

    /* JADX INFO: renamed from: j */
    public static final String f17278j;

    /* JADX INFO: renamed from: k */
    public static final String f17279k;

    /* JADX INFO: renamed from: l */
    public static final String f17280l;

    /* JADX INFO: renamed from: m */
    public static final String f17281m;

    /* JADX INFO: renamed from: n */
    public static final String f17282n;

    /* JADX INFO: renamed from: o */
    public static final String f17283o;

    /* JADX INFO: renamed from: p */
    public static final String f17284p;

    /* JADX INFO: renamed from: a */
    public final UUID f17285a;

    /* JADX INFO: renamed from: b */
    public final Uri f17286b;

    /* JADX INFO: renamed from: c */
    public final os3 f17287c;

    /* JADX INFO: renamed from: d */
    public final boolean f17288d;

    /* JADX INFO: renamed from: e */
    public final boolean f17289e;

    /* JADX INFO: renamed from: f */
    public final boolean f17290f;

    /* JADX INFO: renamed from: g */
    public final ms3 f17291g;

    /* JADX INFO: renamed from: h */
    public final byte[] f17292h;

    static {
        String str = fh9.f9454a;
        f17277i = "0";
        f17278j = "1";
        f17279k = "2";
        f17280l = "3";
        f17281m = "4";
        f17282n = "5";
        f17283o = "6";
        f17284p = "7";
    }

    public k45(j45 j45Var) {
        du4.m2560t((j45Var.f15692c && ((Uri) j45Var.f15694e) == null) ? false : true);
        UUID uuid = (UUID) j45Var.f15693d;
        uuid.getClass();
        this.f17285a = uuid;
        this.f17286b = (Uri) j45Var.f15694e;
        this.f17287c = (os3) j45Var.f15695f;
        this.f17288d = j45Var.f15690a;
        this.f17290f = j45Var.f15692c;
        this.f17289e = j45Var.f15691b;
        this.f17291g = (ms3) j45Var.f15696g;
        byte[] bArr = (byte[]) j45Var.f15697h;
        this.f17292h = bArr != null ? Arrays.copyOf(bArr, bArr.length) : null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k45)) {
            return false;
        }
        k45 k45Var = (k45) obj;
        return this.f17285a.equals(k45Var.f17285a) && Objects.equals(this.f17286b, k45Var.f17286b) && Objects.equals(this.f17287c, k45Var.f17287c) && this.f17288d == k45Var.f17288d && this.f17290f == k45Var.f17290f && this.f17289e == k45Var.f17289e && this.f17291g.equals(k45Var.f17291g) && Arrays.equals(this.f17292h, k45Var.f17292h);
    }

    public final int hashCode() {
        int iHashCode = this.f17285a.hashCode() * 31;
        Uri uri = this.f17286b;
        return Arrays.hashCode(this.f17292h) + ((this.f17291g.hashCode() + ((((((((this.f17287c.hashCode() + ((iHashCode + (uri != null ? uri.hashCode() : 0)) * 31)) * 31) + (this.f17288d ? 1 : 0)) * 31) + (this.f17290f ? 1 : 0)) * 31) + (this.f17289e ? 1 : 0)) * 31)) * 31);
    }
}
