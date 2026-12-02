package p000;

import android.content.Context;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class l34 {

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ z64[] f19037d = {new qa7(x51.f39749i, l34.class, "dataStore", "getDataStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;", 0)};

    /* JADX INFO: renamed from: a */
    public final String f19038a;

    /* JADX INFO: renamed from: b */
    public final ThreadLocal f19039b;

    /* JADX INFO: renamed from: c */
    public final ev6 f19040c;

    public l34(Context context, String str) {
        ev6 ev6Var;
        context.getClass();
        this.f19038a = str;
        this.f19039b = new ThreadLocal();
        jl9 jl9Var = new jl9(new j34(this, (byte) 0), (byte) 20);
        j34 j34Var = new j34(this, (byte) 1);
        f22 f22Var = p92.f26968a;
        b12 b12Var = b12.f1947k;
        co8 co8VarM6133c = ka5.m6133c();
        b12Var.getClass();
        q41 q41VarM5358e = iz1.m5358e(x11.m11770E(b12Var, co8VarM6133c));
        bj4 bj4Var = new bj4(str, jl9Var, j34Var, q41VarM5358e);
        f19037d[0].getClass();
        ev6 ev6Var2 = (ev6) bj4Var.f2718c;
        if (ev6Var2 == null) {
            synchronized (bj4Var.f2717b) {
                if (((ev6) bj4Var.f2718c) == null) {
                    Context applicationContext = context.getApplicationContext();
                    applicationContext.getClass();
                    bj4Var.f2718c = new ev6(new ev6(new sw1(new fu2(new C0346jb(new qh5(applicationContext, bj4Var, (byte) 28), (byte) 29)), zl5.m13004D(new eo1((List) j34Var.mo37c(applicationContext), (nn1) null, (byte) 4)), jl9Var, q41VarM5358e)));
                }
                ev6Var = (ev6) bj4Var.f2718c;
                ev6Var.getClass();
            }
            ev6Var2 = ev6Var;
        }
        this.f19040c = ev6Var2;
    }

    /* JADX INFO: renamed from: a */
    public final void m6523a(y73 y73Var) {
    }

    /* JADX INFO: renamed from: b */
    public final Object m6524b(fv6 fv6Var, Long l) {
        fv6Var.getClass();
        return zl5.m13016P(tn2.f34412i, new k34(this, fv6Var, l, null, (byte) 0));
    }
}
