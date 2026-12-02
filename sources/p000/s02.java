package p000;

import android.content.Context;
import android.os.UserManager;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class s02 implements if3, jf3 {

    /* JADX INFO: renamed from: a */
    public final lf4 f31375a;

    /* JADX INFO: renamed from: b */
    public final Context f31376b;

    /* JADX INFO: renamed from: c */
    public final gb7 f31377c;

    /* JADX INFO: renamed from: d */
    public final Set f31378d;

    /* JADX INFO: renamed from: e */
    public final Executor f31379e;

    public s02(Context context, String str, Set set, gb7 gb7Var, Executor executor) {
        this.f31375a = new lf4(new wg1(context, str, (byte) 1));
        this.f31378d = set;
        this.f31379e = executor;
        this.f31377c = gb7Var;
        this.f31376b = context;
    }

    /* JADX INFO: renamed from: a */
    public final z3a m9484a() {
        if (!((UserManager) this.f31376b.getSystemService(UserManager.class)).isUserUnlocked()) {
            return du4.m2562v("");
        }
        return du4.m2553m(this.f31379e, new r02(this, (byte) 0));
    }

    /* JADX INFO: renamed from: b */
    public final void m9485b() {
        if (this.f31378d.size() <= 0) {
            du4.m2562v(null);
        } else if (!((UserManager) this.f31376b.getSystemService(UserManager.class)).isUserUnlocked()) {
            du4.m2562v(null);
        } else {
            du4.m2553m(this.f31379e, new r02(this, (byte) 1));
        }
    }
}
