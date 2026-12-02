package p000;

import java.util.Arrays;

/* JADX INFO: renamed from: pw */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0590pw {

    /* JADX INFO: renamed from: a */
    public final int f27994a;

    /* JADX INFO: renamed from: b */
    public final ep3 f27995b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC0921yt f27996c;

    /* JADX INFO: renamed from: d */
    public final String f27997d;

    public C0590pw(ep3 ep3Var, InterfaceC0921yt interfaceC0921yt, String str) {
        this.f27995b = ep3Var;
        this.f27996c = interfaceC0921yt;
        this.f27997d = str;
        this.f27994a = Arrays.hashCode(new Object[]{ep3Var, interfaceC0921yt, str});
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0590pw)) {
            return false;
        }
        C0590pw c0590pw = (C0590pw) obj;
        return sd5.m9716B(this.f27995b, c0590pw.f27995b) && sd5.m9716B(this.f27996c, c0590pw.f27996c) && sd5.m9716B(this.f27997d, c0590pw.f27997d);
    }

    public final int hashCode() {
        return this.f27994a;
    }
}
