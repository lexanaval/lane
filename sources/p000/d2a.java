package p000;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.internal.AbstractC0102a;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class d2a extends g0a {

    /* JADX INFO: renamed from: g */
    public final IBinder f5409g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ AbstractC0102a f5410h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d2a(AbstractC0102a abstractC0102a, int i, IBinder iBinder, Bundle bundle) {
        super(abstractC0102a, i, bundle);
        this.f5410h = abstractC0102a;
        this.f5409g = iBinder;
    }

    @Override // p000.g0a
    /* JADX INFO: renamed from: a */
    public final boolean mo2196a() {
        IBinder iBinder = this.f5409g;
        try {
            tt4.m10387m(iBinder);
            String interfaceDescriptor = iBinder.getInterfaceDescriptor();
            AbstractC0102a abstractC0102a = this.f5410h;
            if (!abstractC0102a.mo1378i().equals(interfaceDescriptor)) {
                String strMo1378i = abstractC0102a.mo1378i();
                Log.w("GmsClient", ml1.m7225m(new StringBuilder(strMo1378i.length() + 34 + String.valueOf(interfaceDescriptor).length()), "service descriptor mismatch: ", strMo1378i, " vs. ", interfaceDescriptor));
                return false;
            }
            IInterface iInterfaceMo1375a = abstractC0102a.mo1375a(iBinder);
            if (iInterfaceMo1375a == null || !(abstractC0102a.m1951p(2, 4, iInterfaceMo1375a) || abstractC0102a.m1951p(3, 4, iInterfaceMo1375a))) {
                return false;
            }
            abstractC0102a.f4825t = null;
            rg2 rg2Var = abstractC0102a.f4819n;
            if (rg2Var == null) {
                return true;
            }
            ((gc3) rg2Var.f30433j).mo3843R();
            return true;
        } catch (RemoteException unused) {
            Log.w("GmsClient", "service probably died");
            return false;
        }
    }

    @Override // p000.g0a
    /* JADX INFO: renamed from: b */
    public final void mo2197b(ok1 ok1Var) {
        jl9 jl9Var = this.f5410h.f4820o;
        if (jl9Var != null) {
            ((hc3) jl9Var.f16407j).mo3854k(ok1Var);
        }
        System.currentTimeMillis();
    }
}
