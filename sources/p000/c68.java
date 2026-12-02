package p000;

import android.media.session.MediaSession;
import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class c68 {

    /* JADX INFO: renamed from: b */
    public static final String f3774b;

    /* JADX INFO: renamed from: c */
    public static final String f3775c;

    /* JADX INFO: renamed from: a */
    public final d68 f3776a;

    static {
        t45.m10069a("media3.session");
        String str = fh9.f9454a;
        f3774b = "0";
        f3775c = "1";
    }

    public c68(int i, int i2, int i3, String str, dq3 dq3Var, Bundle bundle, MediaSession.Token token, String str2) {
        this.f3776a = new d68(i, i2, i3, str, dq3Var, bundle, token, str2);
    }

    /* JADX INFO: renamed from: a */
    public final Bundle m1595a() {
        Bundle bundle = new Bundle();
        bundle.putInt(f3774b, 0);
        Bundle bundle2 = new Bundle();
        String str = d68.f5589i;
        d68 d68Var = this.f3776a;
        bundle2.putInt(str, d68Var.f5600a);
        bundle2.putInt(d68.f5590j, 0);
        bundle2.putInt(d68.f5591k, d68Var.f5601b);
        bundle2.putString(d68.f5592l, d68Var.f5603d);
        bundle2.putString(d68.f5593m, "");
        bundle2.putBinder(d68.f5595o, d68Var.f5605f);
        bundle2.putParcelable(d68.f5594n, null);
        bundle2.putBundle(d68.f5596p, d68Var.f5606g);
        bundle2.putInt(d68.f5597q, d68Var.f5602c);
        MediaSession.Token token = d68Var.f5607h;
        if (token != null) {
            bundle2.putParcelable(d68.f5598r, token);
        }
        String str2 = d68Var.f5604e;
        if (str2 != null) {
            bundle2.putString(d68.f5599s, str2);
        }
        bundle.putBundle(f3775c, bundle2);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof c68) {
            return this.f3776a.equals(((c68) obj).f3776a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f3776a.hashCode();
    }

    public final String toString() {
        return this.f3776a.toString();
    }
}
