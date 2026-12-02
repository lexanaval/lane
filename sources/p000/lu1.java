package p000;

import android.os.Bundle;
import android.text.Spanned;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class lu1 {

    /* JADX INFO: renamed from: a */
    public static final String f20391a;

    /* JADX INFO: renamed from: b */
    public static final String f20392b;

    /* JADX INFO: renamed from: c */
    public static final String f20393c;

    /* JADX INFO: renamed from: d */
    public static final String f20394d;

    /* JADX INFO: renamed from: e */
    public static final String f20395e;

    static {
        String str = fh9.f9454a;
        f20391a = "0";
        f20392b = "1";
        f20393c = "2";
        f20394d = "3";
        f20395e = "4";
    }

    /* JADX INFO: renamed from: a */
    public static Bundle m6993a(Spanned spanned, Object obj, int i, Bundle bundle) {
        Bundle bundle2 = new Bundle();
        bundle2.putInt(f20391a, spanned.getSpanStart(obj));
        bundle2.putInt(f20392b, spanned.getSpanEnd(obj));
        bundle2.putInt(f20393c, spanned.getSpanFlags(obj));
        bundle2.putInt(f20394d, i);
        if (bundle != null) {
            bundle2.putBundle(f20395e, bundle);
        }
        return bundle2;
    }
}
