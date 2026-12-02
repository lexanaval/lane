package p000;

import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class yz9 extends cy9 implements IInterface {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ byte f42550e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ zz9 f42551f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yz9(zz9 zz9Var, byte b) {
        super("com.google.android.gms.auth.api.signin.internal.ISignInCallbacks", (byte) 1);
        this.f42550e = b;
        this.f42551f = zz9Var;
    }

    @Override // p000.cy9
    /* JADX INFO: renamed from: B0 */
    public final boolean mo2177B0(int i, Parcel parcel, Parcel parcel2) {
        zz9 zz9Var = this.f42551f;
        byte b = this.f42550e;
        switch (i) {
            case 101:
                tz9.m10595b(parcel);
                fr2.m3607c();
                return false;
            case 102:
                Status status = (Status) tz9.m10594a(parcel, Status.CREATOR);
                tz9.m10595b(parcel);
                switch (b) {
                    case 0:
                        zz9Var.m1941e(status);
                        break;
                    default:
                        throw new UnsupportedOperationException();
                }
                break;
            case 103:
                Status status2 = (Status) tz9.m10594a(parcel, Status.CREATOR);
                tz9.m10595b(parcel);
                switch (b) {
                    case 1:
                        zz9Var.m1941e(status2);
                        break;
                    default:
                        throw new UnsupportedOperationException();
                }
                break;
            default:
                return false;
        }
        parcel2.writeNoException();
        return true;
    }
}
