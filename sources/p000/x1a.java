package p000;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.util.Log;
import com.google.android.gms.common.internal.AbstractC0102a;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class x1a extends cy9 {

    /* JADX INFO: renamed from: e */
    public AbstractC0102a f39601e;

    /* JADX INFO: renamed from: f */
    public final int f39602f;

    public x1a(AbstractC0102a abstractC0102a, int i) {
        super("com.google.android.gms.common.internal.IGmsCallbacks", (byte) 2);
        this.f39601e = abstractC0102a;
        this.f39602f = i;
    }

    @Override // p000.cy9
    /* JADX INFO: renamed from: C0 */
    public final boolean mo2178C0(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            int i2 = parcel.readInt();
            IBinder strongBinder = parcel.readStrongBinder();
            Bundle bundle = (Bundle) a1a.m39a(parcel, Bundle.CREATOR);
            a1a.m40b(parcel);
            tt4.m10388n(this.f39601e, "onPostInitComplete can be called only once per call to getRemoteService");
            AbstractC0102a abstractC0102a = this.f39601e;
            int i3 = this.f39602f;
            abstractC0102a.getClass();
            d2a d2aVar = new d2a(abstractC0102a, i2, strongBinder, bundle);
            s0a s0aVar = abstractC0102a.f4810e;
            s0aVar.sendMessage(s0aVar.obtainMessage(1, i3, -1, d2aVar));
            this.f39601e = null;
        } else if (i == 2) {
            parcel.readInt();
            a1a.m40b(parcel);
            Log.wtf("GmsClient", "received deprecated onAccountValidationComplete callback, ignoring", new Exception());
        } else {
            if (i != 3) {
                return false;
            }
            int i4 = parcel.readInt();
            IBinder strongBinder2 = parcel.readStrongBinder();
            j3a j3aVar = (j3a) a1a.m39a(parcel, j3a.CREATOR);
            a1a.m40b(parcel);
            AbstractC0102a abstractC0102a2 = this.f39601e;
            tt4.m10388n(abstractC0102a2, "onPostInitCompleteWithConnectionInfo can be called only once per call togetRemoteService");
            tt4.m10387m(j3aVar);
            abstractC0102a2.f4827v = j3aVar;
            if (abstractC0102a2.mo1950o()) {
                uk1 uk1Var = j3aVar.f15667l;
                ct7 ct7VarM2110o = ct7.m2110o();
                dt7 dt7Var = uk1Var == null ? null : uk1Var.f35807i;
                synchronized (ct7VarM2110o) {
                    try {
                        if (dt7Var == null) {
                            dt7Var = ct7.f5080l;
                        } else {
                            dt7 dt7Var2 = (dt7) ct7VarM2110o.f5083j;
                            if (dt7Var2 == null || dt7Var2.f6681i < dt7Var.f6681i) {
                            }
                        }
                        ct7VarM2110o.f5083j = dt7Var;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            Bundle bundle2 = j3aVar.f15664i;
            tt4.m10388n(this.f39601e, "onPostInitComplete can be called only once per call to getRemoteService");
            AbstractC0102a abstractC0102a3 = this.f39601e;
            int i5 = this.f39602f;
            abstractC0102a3.getClass();
            d2a d2aVar2 = new d2a(abstractC0102a3, i4, strongBinder2, bundle2);
            s0a s0aVar2 = abstractC0102a3.f4810e;
            s0aVar2.sendMessage(s0aVar2.obtainMessage(1, i5, -1, d2aVar2));
            this.f39601e = null;
        }
        parcel2.writeNoException();
        return true;
    }
}
