package p000;

import android.os.Parcel;
import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class nz9 extends cy9 {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ vq8 f24613e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nz9(vq8 vq8Var) {
        super("com.google.android.gms.common.api.internal.IStatusCallback", (byte) 0);
        this.f24613e = vq8Var;
    }

    @Override // p000.cy9
    /* JADX INFO: renamed from: A0 */
    public final boolean mo2176A0(int i, Parcel parcel, Parcel parcel2) {
        if (i != 1) {
            return false;
        }
        Status status = (Status) ly9.m7026a(parcel, Status.CREATOR);
        ly9.m7027b(parcel);
        tt4.m10373H(status, null, this.f24613e);
        return true;
    }
}
