package p000;

import android.content.Context;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a0a {

    /* JADX INFO: renamed from: a */
    public static final C0950zl f24a = new C0950zl("GoogleSignInCommon", new String[0]);

    /* JADX INFO: renamed from: a */
    public static void m20a(Context context) {
        b0a.m793z(context).m794A();
        Set set = hy9.f13506b;
        synchronized (set) {
        }
        Iterator it = set.iterator();
        if (!it.hasNext()) {
            ic3.m4959a();
        } else {
            ((hy9) it.next()).getClass();
            fr2.m3607c();
        }
    }
}
