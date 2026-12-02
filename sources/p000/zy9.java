package p000;

import android.os.RemoteException;
import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class zy9 {

    /* JADX INFO: renamed from: a */
    public final byte f44120a;

    /* JADX WARN: Multi-variable type inference failed */
    public zy9(int i) {
        this.f44120a = i;
    }

    /* JADX INFO: renamed from: e */
    public static Status m13176e(RemoteException remoteException) {
        return new Status(19, remoteException.getClass().getSimpleName() + ": " + remoteException.getLocalizedMessage(), null, null);
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo9450a(Status status);

    /* JADX INFO: renamed from: b */
    public abstract void mo9451b(RuntimeException runtimeException);

    /* JADX INFO: renamed from: d */
    public abstract void mo9453d(fy9 fy9Var);

    /* JADX INFO: renamed from: c */
    public /* bridge */ /* synthetic */ void mo9452c(gm9 gm9Var, boolean z) {
    }
}
