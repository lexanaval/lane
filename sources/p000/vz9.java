package p000;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import com.google.android.gms.common.internal.AbstractC0102a;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class vz9 extends AbstractC0102a {

    /* JADX INFO: renamed from: z */
    public final uz9 f37862z;

    public vz9(Context context, Looper looper, dc1 dc1Var, uz9 uz9Var, fy9 fy9Var, fy9 fy9Var2) {
        super(context, looper, 68, dc1Var, fy9Var, fy9Var2);
        uz9Var = uz9Var == null ? uz9.f36330k : uz9Var;
        gm9 gm9Var = new gm9((byte) 2);
        gm9Var.f11497b = Boolean.FALSE;
        uz9 uz9Var2 = uz9.f36330k;
        uz9Var.getClass();
        gm9Var.f11497b = Boolean.valueOf(uz9Var.f36331i);
        gm9Var.f11498c = uz9Var.f36332j;
        gm9Var.f11498c = qz9.m9043a();
        this.f37862z = new uz9(gm9Var);
    }

    @Override // com.google.android.gms.common.internal.AbstractC0102a
    /* JADX INFO: renamed from: a */
    public final IInterface mo1375a(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.credentials.internal.ICredentialsService");
        return iInterfaceQueryLocalInterface instanceof xz9 ? (xz9) iInterfaceQueryLocalInterface : new xz9(iBinder, "com.google.android.gms.auth.api.credentials.internal.ICredentialsService", (byte) 1);
    }

    @Override // com.google.android.gms.common.internal.AbstractC0102a
    /* JADX INFO: renamed from: e */
    public final Bundle mo1944e() {
        uz9 uz9Var = this.f37862z;
        uz9Var.getClass();
        Bundle bundle = new Bundle();
        bundle.putString("consumer_package", null);
        bundle.putBoolean("force_save_dialog", uz9Var.f36331i);
        bundle.putString("log_session_id", uz9Var.f36332j);
        return bundle;
    }

    @Override // com.google.android.gms.common.internal.AbstractC0102a
    /* JADX INFO: renamed from: f */
    public final int mo1377f() {
        return 12800000;
    }

    @Override // com.google.android.gms.common.internal.AbstractC0102a
    /* JADX INFO: renamed from: i */
    public final String mo1378i() {
        return "com.google.android.gms.auth.api.credentials.internal.ICredentialsService";
    }

    @Override // com.google.android.gms.common.internal.AbstractC0102a
    /* JADX INFO: renamed from: j */
    public final String mo1379j() {
        return "com.google.android.gms.auth.api.credentials.service.START";
    }
}
