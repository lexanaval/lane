package p000;

import android.os.Parcel;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.common.internal.AbstractC0102a;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class zz9 extends BasePendingResult {

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ byte f44156k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zz9(hy9 hy9Var, byte b) {
        super(hy9Var);
        this.f44156k = b;
        tt4.m10388n(hy9Var, "GoogleApiClient must not be null");
        tt4.m10388n(ob0.f25129a, "Api must not be null");
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ sq7 mo1938b(Status status) {
        byte b = this.f44156k;
        return status;
    }

    /* JADX INFO: renamed from: f */
    public final void m13202f(AbstractC0102a abstractC0102a) {
        switch (this.f44156k) {
            case 0:
                wz9 wz9Var = (wz9) abstractC0102a;
                c0a c0aVar = (c0a) wz9Var.m1946h();
                yz9 yz9Var = new yz9(this, (byte) 0);
                GoogleSignInOptions googleSignInOptions = wz9Var.f39485z;
                Parcel parcelM12347k = c0aVar.m12347k();
                int i = tz9.f34915a;
                parcelM12347k.writeStrongBinder(yz9Var);
                tz9.m10596c(parcelM12347k, googleSignInOptions);
                c0aVar.m12346P(parcelM12347k, 102);
                break;
            default:
                wz9 wz9Var2 = (wz9) abstractC0102a;
                c0a c0aVar2 = (c0a) wz9Var2.m1946h();
                yz9 yz9Var2 = new yz9(this, (byte) 1);
                GoogleSignInOptions googleSignInOptions2 = wz9Var2.f39485z;
                Parcel parcelM12347k2 = c0aVar2.m12347k();
                int i2 = tz9.f34915a;
                parcelM12347k2.writeStrongBinder(yz9Var2);
                tz9.m10596c(parcelM12347k2, googleSignInOptions2);
                c0aVar2.m12346P(parcelM12347k2, 103);
                break;
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m13203g(Status status) {
        tt4.m10382h("Failed result must not be success", !(status.f4791i <= 0));
        m1941e(mo1938b(status));
    }
}
