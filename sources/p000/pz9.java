package p000;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import com.google.android.gms.common.internal.AbstractC0102a;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class pz9 extends AbstractC0102a {

    /* JADX INFO: renamed from: z */
    public final Bundle f28172z;

    public pz9(Context context, Looper looper, dc1 dc1Var, fy9 fy9Var, fy9 fy9Var2) {
        super(context, looper, 212, dc1Var, fy9Var, fy9Var2);
        this.f28172z = new Bundle();
    }

    @Override // com.google.android.gms.common.internal.AbstractC0102a
    /* JADX INFO: renamed from: a */
    public final IInterface mo1375a(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.identity.internal.ISignInService");
        return iInterfaceQueryLocalInterface instanceof e0a ? (e0a) iInterfaceQueryLocalInterface : new e0a(iBinder, "com.google.android.gms.auth.api.identity.internal.ISignInService", (byte) 1);
    }

    @Override // com.google.android.gms.common.internal.AbstractC0102a
    /* JADX INFO: renamed from: d */
    public final kt2[] mo1376d() {
        return fy5.f10230o;
    }

    @Override // com.google.android.gms.common.internal.AbstractC0102a
    /* JADX INFO: renamed from: e */
    public final Bundle mo1944e() {
        return this.f28172z;
    }

    @Override // com.google.android.gms.common.internal.AbstractC0102a
    /* JADX INFO: renamed from: f */
    public final int mo1377f() {
        return 17895000;
    }

    @Override // com.google.android.gms.common.internal.AbstractC0102a
    /* JADX INFO: renamed from: i */
    public final String mo1378i() {
        return "com.google.android.gms.auth.api.identity.internal.ISignInService";
    }

    @Override // com.google.android.gms.common.internal.AbstractC0102a
    /* JADX INFO: renamed from: j */
    public final String mo1379j() {
        return "com.google.android.gms.auth.api.identity.service.signin.START";
    }

    @Override // com.google.android.gms.common.internal.AbstractC0102a
    /* JADX INFO: renamed from: k */
    public final boolean mo1380k() {
        return true;
    }

    @Override // com.google.android.gms.common.internal.AbstractC0102a
    /* JADX INFO: renamed from: o */
    public final boolean mo1950o() {
        return true;
    }
}
