package p000;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class wy9 extends ky9 {

    /* JADX INFO: renamed from: b */
    public final uq8 f39459b;

    /* JADX INFO: renamed from: c */
    public final vq8 f39460c;

    /* JADX INFO: renamed from: d */
    public final C0769up f39461d;

    public wy9(int i, uq8 uq8Var, vq8 vq8Var, C0769up c0769up) {
        super(i);
        this.f39460c = vq8Var;
        this.f39459b = uq8Var;
        this.f39461d = c0769up;
        if (i == 2 && uq8Var.f36031b) {
            fr2.m3618q("Best-effort write calls cannot pass methods that should auto-resolve missing features.");
            throw null;
        }
    }

    @Override // p000.zy9
    /* JADX INFO: renamed from: a */
    public final void mo9450a(Status status) {
        this.f39461d.getClass();
        this.f39460c.m11095c(status.f4793k != null ? new yn7(status) : new C0442lw(status));
    }

    @Override // p000.zy9
    /* JADX INFO: renamed from: b */
    public final void mo9451b(RuntimeException runtimeException) {
        this.f39460c.m11095c(runtimeException);
    }

    @Override // p000.zy9
    /* JADX INFO: renamed from: c */
    public final void mo9452c(gm9 gm9Var, boolean z) {
        Boolean boolValueOf = Boolean.valueOf(z);
        Map map = (Map) gm9Var.f11498c;
        vq8 vq8Var = this.f39460c;
        map.put(vq8Var, boolValueOf);
        z3a z3aVar = vq8Var.f37466a;
        z3aVar.f42806b.m4351l(new s2a(wq8.f39155a, new gl9(gm9Var, vq8Var)));
        z3aVar.m12886n();
    }

    @Override // p000.zy9
    /* JADX INFO: renamed from: d */
    public final void mo9453d(fy9 fy9Var) throws DeadObjectException {
        vq8 vq8Var = this.f39460c;
        try {
            uq8 uq8Var = this.f39459b;
            ((fm7) ((uq8) uq8Var.f36033d).f36033d).accept(fy9Var.f10241e, vq8Var);
        } catch (DeadObjectException e) {
            throw e;
        } catch (RemoteException e2) {
            mo9450a(zy9.m13176e(e2));
        } catch (RuntimeException e3) {
            vq8Var.m11095c(e3);
        }
    }

    @Override // p000.ky9
    /* JADX INFO: renamed from: f */
    public final kt2[] mo6426f(fy9 fy9Var) {
        return this.f39459b.f36030a;
    }

    @Override // p000.ky9
    /* JADX INFO: renamed from: g */
    public final boolean mo6427g(fy9 fy9Var) {
        return this.f39459b.f36031b;
    }

    @Override // p000.ky9
    /* JADX INFO: renamed from: h */
    public final int mo6428h(fy9 fy9Var) {
        return this.f39459b.f36032c;
    }
}
