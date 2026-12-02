package androidx.core.app;

import android.app.PendingIntent;
import android.os.Parcel;
import android.text.TextUtils;
import androidx.core.graphics.drawable.IconCompat;
import p000.fj9;
import p000.gj9;
import p000.hj9;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(fj9 fj9Var) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        hj9 hj9VarM3553h = remoteActionCompat.f1302a;
        boolean z = true;
        if (fj9Var.mo3550e(1)) {
            hj9VarM3553h = fj9Var.m3553h();
        }
        remoteActionCompat.f1302a = (IconCompat) hj9VarM3553h;
        CharSequence charSequence = remoteActionCompat.f1303b;
        if (fj9Var.mo3550e(2)) {
            charSequence = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((gj9) fj9Var).f11305e);
        }
        remoteActionCompat.f1303b = charSequence;
        CharSequence charSequence2 = remoteActionCompat.f1304c;
        if (fj9Var.mo3550e(3)) {
            charSequence2 = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((gj9) fj9Var).f11305e);
        }
        remoteActionCompat.f1304c = charSequence2;
        remoteActionCompat.f1305d = (PendingIntent) fj9Var.m3552g(remoteActionCompat.f1305d, 4);
        boolean z2 = remoteActionCompat.f1306e;
        if (fj9Var.mo3550e(5)) {
            z2 = ((gj9) fj9Var).f11305e.readInt() != 0;
        }
        remoteActionCompat.f1306e = z2;
        boolean z3 = remoteActionCompat.f1307f;
        if (!fj9Var.mo3550e(6)) {
            z = z3;
        } else if (((gj9) fj9Var).f11305e.readInt() == 0) {
            z = false;
        }
        remoteActionCompat.f1307f = z;
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, fj9 fj9Var) {
        fj9Var.getClass();
        IconCompat iconCompat = remoteActionCompat.f1302a;
        fj9Var.mo3554i(1);
        fj9Var.m3557l(iconCompat);
        CharSequence charSequence = remoteActionCompat.f1303b;
        fj9Var.mo3554i(2);
        Parcel parcel = ((gj9) fj9Var).f11305e;
        TextUtils.writeToParcel(charSequence, parcel, 0);
        CharSequence charSequence2 = remoteActionCompat.f1304c;
        fj9Var.mo3554i(3);
        TextUtils.writeToParcel(charSequence2, parcel, 0);
        fj9Var.m3556k(remoteActionCompat.f1305d, 4);
        boolean z = remoteActionCompat.f1306e;
        fj9Var.mo3554i(5);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = remoteActionCompat.f1307f;
        fj9Var.mo3554i(6);
        parcel.writeInt(z2 ? 1 : 0);
    }
}
