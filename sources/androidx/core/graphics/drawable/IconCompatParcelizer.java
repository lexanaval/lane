package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.os.Parcel;
import android.os.Parcelable;
import java.nio.charset.Charset;
import org.chromium.support_lib_boundary.ProcessGlobalConfigConstants;
import p000.fj9;
import p000.fr2;
import p000.gj9;
import p000.pv6;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public class IconCompatParcelizer {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static IconCompat read(fj9 fj9Var) {
        IconCompat iconCompat = new IconCompat();
        iconCompat.f1309a = -1;
        iconCompat.f1311c = null;
        iconCompat.f1312d = null;
        iconCompat.f1313e = 0;
        iconCompat.f1314f = 0;
        iconCompat.f1315g = null;
        iconCompat.f1316h = IconCompat.f1308k;
        iconCompat.f1317i = null;
        iconCompat.f1309a = fj9Var.m3551f(-1, 1);
        byte[] bArr = iconCompat.f1311c;
        if (fj9Var.mo3550e(2)) {
            Parcel parcel = ((gj9) fj9Var).f11305e;
            int i = parcel.readInt();
            if (i < 0) {
                bArr = null;
            } else {
                byte[] bArr2 = new byte[i];
                parcel.readByteArray(bArr2);
                bArr = bArr2;
            }
        }
        iconCompat.f1311c = bArr;
        iconCompat.f1312d = fj9Var.m3552g(iconCompat.f1312d, 3);
        iconCompat.f1313e = fj9Var.m3551f(iconCompat.f1313e, 4);
        iconCompat.f1314f = fj9Var.m3551f(iconCompat.f1314f, 5);
        iconCompat.f1315g = (ColorStateList) fj9Var.m3552g(iconCompat.f1315g, 6);
        String string = iconCompat.f1317i;
        if (fj9Var.mo3550e(7)) {
            string = ((gj9) fj9Var).f11305e.readString();
        }
        iconCompat.f1317i = string;
        String string2 = iconCompat.f1318j;
        if (fj9Var.mo3550e(8)) {
            string2 = ((gj9) fj9Var).f11305e.readString();
        }
        iconCompat.f1318j = string2;
        iconCompat.f1316h = PorterDuff.Mode.valueOf(iconCompat.f1317i);
        switch (iconCompat.f1309a) {
            case ProcessGlobalConfigConstants.UI_THREAD_STARTUP_MODE_DEFAULT /* -1 */:
                Parcelable parcelable = iconCompat.f1312d;
                if (parcelable != null) {
                    iconCompat.f1310b = parcelable;
                    return iconCompat;
                }
                fr2.m3618q("Invalid icon");
                return null;
            case 0:
            default:
                return iconCompat;
            case 1:
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                Parcelable parcelable2 = iconCompat.f1312d;
                if (parcelable2 != null) {
                    iconCompat.f1310b = parcelable2;
                    return iconCompat;
                }
                byte[] bArr3 = iconCompat.f1311c;
                iconCompat.f1310b = bArr3;
                iconCompat.f1309a = 3;
                iconCompat.f1313e = 0;
                iconCompat.f1314f = bArr3.length;
                return iconCompat;
            case 2:
            case 4:
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                String str = new String(iconCompat.f1311c, Charset.forName("UTF-16"));
                iconCompat.f1310b = str;
                if (iconCompat.f1309a == 2 && iconCompat.f1318j == null) {
                    iconCompat.f1318j = str.split(":", -1)[0];
                }
                return iconCompat;
            case 3:
                iconCompat.f1310b = iconCompat.f1311c;
                return iconCompat;
        }
    }

    public static void write(IconCompat iconCompat, fj9 fj9Var) {
        fj9Var.getClass();
        iconCompat.f1317i = iconCompat.f1316h.name();
        switch (iconCompat.f1309a) {
            case ProcessGlobalConfigConstants.UI_THREAD_STARTUP_MODE_DEFAULT /* -1 */:
                iconCompat.f1312d = (Parcelable) iconCompat.f1310b;
                break;
            case 1:
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                iconCompat.f1312d = (Parcelable) iconCompat.f1310b;
                break;
            case 2:
                iconCompat.f1311c = ((String) iconCompat.f1310b).getBytes(Charset.forName("UTF-16"));
                break;
            case 3:
                iconCompat.f1311c = (byte[]) iconCompat.f1310b;
                break;
            case 4:
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                iconCompat.f1311c = iconCompat.f1310b.toString().getBytes(Charset.forName("UTF-16"));
                break;
        }
        int i = iconCompat.f1309a;
        if (-1 != i) {
            fj9Var.m3555j(i, 1);
        }
        byte[] bArr = iconCompat.f1311c;
        if (bArr != null) {
            fj9Var.mo3554i(2);
            Parcel parcel = ((gj9) fj9Var).f11305e;
            parcel.writeInt(bArr.length);
            parcel.writeByteArray(bArr);
        }
        Parcelable parcelable = iconCompat.f1312d;
        if (parcelable != null) {
            fj9Var.m3556k(parcelable, 3);
        }
        int i2 = iconCompat.f1313e;
        if (i2 != 0) {
            fj9Var.m3555j(i2, 4);
        }
        int i3 = iconCompat.f1314f;
        if (i3 != 0) {
            fj9Var.m3555j(i3, 5);
        }
        ColorStateList colorStateList = iconCompat.f1315g;
        if (colorStateList != null) {
            fj9Var.m3556k(colorStateList, 6);
        }
        String str = iconCompat.f1317i;
        if (str != null) {
            fj9Var.mo3554i(7);
            ((gj9) fj9Var).f11305e.writeString(str);
        }
        String str2 = iconCompat.f1318j;
        if (str2 != null) {
            fj9Var.mo3554i(8);
            ((gj9) fj9Var).f11305e.writeString(str2);
        }
    }
}
