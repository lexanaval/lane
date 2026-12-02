package p000;

import android.os.Binder;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class n75 extends Binder implements IInterface {

    /* JADX INFO: renamed from: d */
    public final WeakReference f23386d;

    /* JADX INFO: renamed from: e */
    public final Handler f23387e;

    /* JADX INFO: renamed from: f */
    public final Set f23388f;

    public n75(o75 o75Var) {
        attachInterface(this, "androidx.media3.session.IMediaSessionService");
        this.f23386d = new WeakReference(o75Var);
        this.f23387e = new Handler(o75Var.getApplicationContext().getMainLooper());
        this.f23388f = Collections.synchronizedSet(new HashSet());
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i >= 1 && i <= 16777215) {
            parcel.enforceInterface("androidx.media3.session.IMediaSessionService");
        }
        if (i == 1598968902) {
            parcel2.writeString("androidx.media3.session.IMediaSessionService");
            return true;
        }
        if (i != 3001) {
            return super.onTransact(i, parcel, parcel2, i2);
        }
        xp3 xp3VarM106k = a45.m106k(parcel.readStrongBinder());
        Bundle bundle = (Bundle) (parcel.readInt() != 0 ? Bundle.CREATOR.createFromParcel(parcel) : null);
        if (xp3VarM106k == null || bundle == null) {
            s05.m9514m(xp3VarM106k);
        } else {
            try {
                nk1 nk1VarM7594a = nk1.m7594a(bundle);
                String str = nk1VarM7594a.f23977c;
                o75 o75Var = (o75) this.f23386d.get();
                if (o75Var == null) {
                    s05.m9514m(xp3VarM106k);
                } else {
                    int callingPid = Binder.getCallingPid();
                    int callingUid = Binder.getCallingUid();
                    long jClearCallingIdentity = Binder.clearCallingIdentity();
                    if (callingPid == 0) {
                        callingPid = nk1VarM7594a.f23978d;
                    }
                    if (s05.m9510i(callingUid, o75Var, str) != 0) {
                        C0863x8.m11952a0("MSessionService", "Ignoring connection from invalid package name " + str + " (uid=" + callingUid + ")");
                        s05.m9514m(xp3VarM106k);
                    } else {
                        i75 i75Var = new i75(callingPid, str, callingUid);
                        boolean zM811t = b0a.m791r(o75Var.getApplicationContext()).m811t(i75Var);
                        this.f23388f.add(xp3VarM106k);
                        try {
                            this.f23387e.post(new b55(this, xp3VarM106k, i75Var, nk1VarM7594a, zM811t));
                        } finally {
                            Binder.restoreCallingIdentity(jClearCallingIdentity);
                        }
                    }
                }
            } catch (RuntimeException e) {
                C0863x8.m11954b0("MSessionService", "Ignoring malformed Bundle for ConnectionRequest", e);
                s05.m9514m(xp3VarM106k);
            }
        }
        return true;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }
}
