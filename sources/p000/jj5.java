package p000;

import android.os.Bundle;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class jj5 {

    /* JADX INFO: renamed from: b */
    public static final ky0 f16315b = new ky0((byte) 2, false);

    /* JADX INFO: renamed from: c */
    public static final jy0 f16316c = new jy0((byte) 4, true);

    /* JADX INFO: renamed from: d */
    public static final jy0 f16317d = new jy0((byte) 5, true);

    /* JADX INFO: renamed from: e */
    public static final ky0 f16318e = new ky0((byte) 3, false);

    /* JADX INFO: renamed from: f */
    public static final jy0 f16319f = new jy0((byte) 6, true);

    /* JADX INFO: renamed from: g */
    public static final jy0 f16320g = new jy0((byte) 7, true);

    /* JADX INFO: renamed from: h */
    public static final ky0 f16321h = new ky0((byte) 1, false);

    /* JADX INFO: renamed from: i */
    public static final jy0 f16322i = new jy0((byte) 2, true);

    /* JADX INFO: renamed from: j */
    public static final jy0 f16323j = new jy0((byte) 3, true);

    /* JADX INFO: renamed from: k */
    public static final ky0 f16324k = new ky0((byte) 0, false);

    /* JADX INFO: renamed from: l */
    public static final jy0 f16325l = new jy0((byte) 0, true);

    /* JADX INFO: renamed from: m */
    public static final jy0 f16326m = new jy0((byte) 1, true);

    /* JADX INFO: renamed from: n */
    public static final ky0 f16327n = new ky0((byte) 4, true);

    /* JADX INFO: renamed from: o */
    public static final jy0 f16328o = new jy0((byte) 8, true);

    /* JADX INFO: renamed from: p */
    public static final jy0 f16329p = new jy0((byte) 9, true);

    /* JADX INFO: renamed from: a */
    public final boolean f16330a;

    public jj5(boolean z) {
        this.f16330a = z;
    }

    /* JADX INFO: renamed from: a */
    public Object mo4572a(String str, Bundle bundle) {
        bundle.getClass();
        str.getClass();
        Object obj = bundle.get(str);
        if (obj instanceof List) {
            return (List) obj;
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public abstract String mo4115b();

    /* JADX INFO: renamed from: c */
    public Object mo5432c(Object obj, String str) {
        return mo4116d(str);
    }

    /* JADX INFO: renamed from: d */
    public Object mo4116d(String str) {
        throw new UnsupportedOperationException("Parcelables don't support default values.");
    }

    /* JADX INFO: renamed from: e */
    public abstract void mo4573e(Bundle bundle, String str, Object obj);

    /* JADX INFO: renamed from: f */
    public String mo5720f(Object obj) {
        return String.valueOf(obj);
    }

    public final String toString() {
        return mo4115b();
    }
}
