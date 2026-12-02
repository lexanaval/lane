package p000;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class xy9 extends ky9 {

    /* JADX INFO: renamed from: b */
    public final vq8 f41072b;

    public xy9(vq8 vq8Var) {
        super(4);
        this.f41072b = vq8Var;
    }

    @Override // p000.zy9
    /* JADX INFO: renamed from: a */
    public final void mo9450a(Status status) {
        this.f41072b.m11095c(new C0442lw(status));
    }

    @Override // p000.zy9
    /* JADX INFO: renamed from: b */
    public final void mo9451b(RuntimeException runtimeException) {
        this.f41072b.m11095c(runtimeException);
    }

    @Override // p000.zy9
    /* JADX INFO: renamed from: d */
    public final void mo9453d(fy9 fy9Var) throws DeadObjectException {
        try {
            m12351i(fy9Var);
        } catch (DeadObjectException e) {
            mo9450a(zy9.m13176e(e));
            throw e;
        } catch (RemoteException e2) {
            mo9450a(zy9.m13176e(e2));
        } catch (RuntimeException e3) {
            this.f41072b.m11095c(e3);
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m12351i(fy9 fy9Var) {
        if (fy9Var.f10245i.remove(null) == null) {
            this.f41072b.m11096d(Boolean.FALSE);
        } else {
            px7.m8567c();
        }
    }
}
