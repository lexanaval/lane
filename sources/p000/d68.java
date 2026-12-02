package p000;

import android.media.session.MediaSession;
import android.os.Bundle;
import android.os.IBinder;
import android.text.TextUtils;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class d68 {

    /* JADX INFO: renamed from: i */
    public static final String f5589i;

    /* JADX INFO: renamed from: j */
    public static final String f5590j;

    /* JADX INFO: renamed from: k */
    public static final String f5591k;

    /* JADX INFO: renamed from: l */
    public static final String f5592l;

    /* JADX INFO: renamed from: m */
    public static final String f5593m;

    /* JADX INFO: renamed from: n */
    public static final String f5594n;

    /* JADX INFO: renamed from: o */
    public static final String f5595o;

    /* JADX INFO: renamed from: p */
    public static final String f5596p;

    /* JADX INFO: renamed from: q */
    public static final String f5597q;

    /* JADX INFO: renamed from: r */
    public static final String f5598r;

    /* JADX INFO: renamed from: s */
    public static final String f5599s;

    /* JADX INFO: renamed from: a */
    public final int f5600a;

    /* JADX INFO: renamed from: b */
    public final int f5601b;

    /* JADX INFO: renamed from: c */
    public final int f5602c;

    /* JADX INFO: renamed from: d */
    public final String f5603d;

    /* JADX INFO: renamed from: e */
    public final String f5604e;

    /* JADX INFO: renamed from: f */
    public final IBinder f5605f;

    /* JADX INFO: renamed from: g */
    public final Bundle f5606g;

    /* JADX INFO: renamed from: h */
    public final MediaSession.Token f5607h;

    static {
        String str = fh9.f9454a;
        f5589i = "0";
        f5590j = "1";
        f5591k = "2";
        f5592l = "3";
        f5593m = "4";
        f5594n = "5";
        f5595o = "6";
        f5596p = "7";
        f5597q = "8";
        f5598r = "9";
        f5599s = "a";
    }

    public d68(int i, int i2, int i3, String str, dq3 dq3Var, Bundle bundle, MediaSession.Token token, String str2) {
        str.getClass();
        IBinder iBinderAsBinder = dq3Var.asBinder();
        bundle.getClass();
        this.f5600a = i;
        this.f5601b = i2;
        this.f5602c = i3;
        this.f5603d = str;
        this.f5605f = iBinderAsBinder;
        this.f5606g = bundle;
        this.f5607h = token;
        this.f5604e = str2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof d68)) {
            return false;
        }
        d68 d68Var = (d68) obj;
        return this.f5600a == d68Var.f5600a && this.f5601b == d68Var.f5601b && this.f5602c == d68Var.f5602c && TextUtils.equals(this.f5603d, d68Var.f5603d) && Objects.equals(this.f5605f, d68Var.f5605f) && Objects.equals(this.f5607h, d68Var.f5607h) && Objects.equals(this.f5604e, d68Var.f5604e);
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.f5600a), 0, Integer.valueOf(this.f5601b), Integer.valueOf(this.f5602c), this.f5603d, "", null, this.f5605f, this.f5607h, this.f5604e);
    }

    public final String toString() {
        return "SessionToken {pkg=" + this.f5603d + " type=0 libraryVersion=" + this.f5601b + " interfaceVersion=" + this.f5602c + " service= IMediaSession=" + this.f5605f + " extras=" + this.f5606g + "}";
    }
}
