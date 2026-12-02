package p000;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import com.google.android.gms.common.internal.AbstractC0102a;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class w98 extends AbstractC0102a {

    /* JADX INFO: renamed from: A */
    public final dc1 f38406A;

    /* JADX INFO: renamed from: B */
    public final Bundle f38407B;

    /* JADX INFO: renamed from: C */
    public final Integer f38408C;

    /* JADX INFO: renamed from: z */
    public final boolean f38409z;

    public w98(Context context, Looper looper, dc1 dc1Var, Bundle bundle, gc3 gc3Var, hc3 hc3Var) {
        super(context, looper, 44, dc1Var, gc3Var, hc3Var);
        this.f38409z = true;
        this.f38406A = dc1Var;
        this.f38407B = bundle;
        this.f38408C = (Integer) dc1Var.f5827m;
    }

    @Override // com.google.android.gms.common.internal.AbstractC0102a
    /* JADX INFO: renamed from: a */
    public final IInterface mo1375a(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.signin.internal.ISignInService");
        return iInterfaceQueryLocalInterface instanceof sy9 ? (sy9) iInterfaceQueryLocalInterface : new sy9(iBinder, "com.google.android.gms.signin.internal.ISignInService", (byte) 0);
    }

    @Override // com.google.android.gms.common.internal.AbstractC0102a
    /* JADX INFO: renamed from: e */
    public final Bundle mo1944e() {
        dc1 dc1Var = this.f38406A;
        boolean zEquals = this.f4808c.getPackageName().equals((String) dc1Var.f5825k);
        Bundle bundle = this.f38407B;
        if (!zEquals) {
            bundle.putString("com.google.android.gms.signin.internal.realClientPackageName", (String) dc1Var.f5825k);
        }
        return bundle;
    }

    @Override // com.google.android.gms.common.internal.AbstractC0102a
    /* JADX INFO: renamed from: f */
    public final int mo1377f() {
        return 12451000;
    }

    @Override // com.google.android.gms.common.internal.AbstractC0102a
    /* JADX INFO: renamed from: i */
    public final String mo1378i() {
        return "com.google.android.gms.signin.internal.ISignInService";
    }

    @Override // com.google.android.gms.common.internal.AbstractC0102a
    /* JADX INFO: renamed from: j */
    public final String mo1379j() {
        return "com.google.android.gms.signin.service.START";
    }

    @Override // com.google.android.gms.common.internal.AbstractC0102a
    /* JADX INFO: renamed from: n */
    public final boolean mo1949n() {
        return this.f38409z;
    }
}
