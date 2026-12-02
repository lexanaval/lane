package p000;

import android.os.DeadObjectException;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.api.Status;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ry9 extends zy9 {

    /* JADX INFO: renamed from: b */
    public final zz9 f31327b;

    public ry9(zz9 zz9Var) {
        super(1);
        this.f31327b = zz9Var;
    }

    @Override // p000.zy9
    /* JADX INFO: renamed from: a */
    public final void mo9450a(Status status) {
        try {
            this.f31327b.m13203g(status);
        } catch (IllegalStateException e) {
            Log.w("ApiCallRunner", "Exception reporting failure", e);
        }
    }

    @Override // p000.zy9
    /* JADX INFO: renamed from: b */
    public final void mo9451b(RuntimeException runtimeException) {
        String simpleName = runtimeException.getClass().getSimpleName();
        String localizedMessage = runtimeException.getLocalizedMessage();
        try {
            this.f31327b.m13203g(new Status(10, tc5.m10173p(new StringBuilder(simpleName.length() + 2 + String.valueOf(localizedMessage).length()), simpleName, ": ", localizedMessage), null, null));
        } catch (IllegalStateException e) {
            Log.w("ApiCallRunner", "Exception reporting failure", e);
        }
    }

    @Override // p000.zy9
    /* JADX INFO: renamed from: c */
    public final void mo9452c(gm9 gm9Var, boolean z) {
        Boolean boolValueOf = Boolean.valueOf(z);
        Map map = (Map) gm9Var.f11497b;
        zz9 zz9Var = this.f31327b;
        map.put(zz9Var, boolValueOf);
        zz9Var.m1937a(new hz9(gm9Var, zz9Var));
    }

    @Override // p000.zy9
    /* JADX INFO: renamed from: d */
    public final void mo9453d(fy9 fy9Var) throws DeadObjectException {
        try {
            zz9 zz9Var = this.f31327b;
            try {
                try {
                    zz9Var.m13202f(fy9Var.f10241e);
                } catch (RemoteException e) {
                    zz9Var.m13203g(new Status(8, e.getLocalizedMessage(), null, null));
                }
            } catch (DeadObjectException e2) {
                zz9Var.m13203g(new Status(8, e2.getLocalizedMessage(), null, null));
                throw e2;
            }
        } catch (RuntimeException e3) {
            mo9451b(e3);
        }
    }
}
