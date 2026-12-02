package p000;

import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class oz9 extends dc3 {

    /* JADX INFO: renamed from: m */
    public static final ep3 f26541m = new ep3("Auth.Api.Identity.SignIn.API", new l14((byte) 6), new C0958zt((byte) 0));

    /* JADX INFO: renamed from: l */
    public final String f26542l;

    public oz9(Context context, d0a d0aVar) {
        super(context, f26541m, d0aVar, cc3.f4063c);
        this.f26542l = qz9.m9043a();
    }

    /* JADX INFO: renamed from: c */
    public static x98 m8243c(Intent intent) throws C0442lw {
        Status status = Status.f4788o;
        if (intent == null) {
            throw new C0442lw(status);
        }
        Parcelable.Creator<Status> creator = Status.CREATOR;
        byte[] byteArrayExtra = intent.getByteArrayExtra("status");
        Status status2 = (Status) (byteArrayExtra == null ? null : tt4.m10392r(byteArrayExtra, creator));
        if (status2 == null) {
            throw new C0442lw(Status.f4790q);
        }
        if (status2.f4791i > 0) {
            throw new C0442lw(status2);
        }
        Parcelable.Creator<x98> creator2 = x98.CREATOR;
        byte[] byteArrayExtra2 = intent.getByteArrayExtra("sign_in_credential");
        x98 x98Var = (x98) (byteArrayExtra2 != null ? tt4.m10392r(byteArrayExtra2, creator2) : null);
        if (x98Var != null) {
            return x98Var;
        }
        throw new C0442lw(status);
    }
}
