package p000;

import android.accounts.Account;
import android.app.PendingIntent;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.RatingCompat;
import android.support.v4.media.session.MediaSessionCompat$Token;
import android.support.v4.media.session.ParcelableVolumeInfo;
import android.support.v4.media.session.PlaybackStateCompat;
import androidx.versionedparcelable.ParcelImpl;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Scope;
import java.util.ArrayList;
import p000.b65;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class b65 implements Parcelable.Creator {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ byte f2175a;

    public /* synthetic */ b65(byte b) {
        this.f2175a = b;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iM8923z = 0;
        PendingIntent pendingIntent = null;
        ok1 ok1Var = null;
        ArrayList arrayListM8911n = null;
        Intent intent = null;
        ArrayList arrayListM8911n2 = null;
        Bundle bundleM8906i = null;
        iq3 iq3Var = null;
        Bundle bundleM8906i2 = null;
        PendingIntent pendingIntent2 = null;
        switch (this.f2175a) {
            case 0:
                final Parcelable parcelable = parcel.readParcelable(null);
                return new Parcelable(parcelable) { // from class: android.support.v4.media.session.MediaSessionCompat$Token
                    public static final Parcelable.Creator<MediaSessionCompat$Token> CREATOR = new b65((byte) 0);

                    /* JADX INFO: renamed from: i */
                    public final Object f1132i = new Object();

                    /* JADX INFO: renamed from: j */
                    public final Parcelable f1133j;

                    {
                        this.f1133j = parcelable;
                    }

                    @Override // android.os.Parcelable
                    public final int describeContents() {
                        return 0;
                    }

                    public final boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        if (!(obj instanceof MediaSessionCompat$Token)) {
                            return false;
                        }
                        Parcelable parcelable2 = ((MediaSessionCompat$Token) obj).f1133j;
                        Parcelable parcelable3 = this.f1133j;
                        if (parcelable3 == null) {
                            return parcelable2 == null;
                        }
                        if (parcelable2 == null) {
                            return false;
                        }
                        return parcelable3.equals(parcelable2);
                    }

                    public final int hashCode() {
                        Parcelable parcelable2 = this.f1133j;
                        if (parcelable2 == null) {
                            return 0;
                        }
                        return parcelable2.hashCode();
                    }

                    @Override // android.os.Parcelable
                    public final void writeToParcel(Parcel parcel2, int i) {
                        parcel2.writeParcelable(this.f1133j, i);
                    }
                };
            case 1:
                jk5 jk5Var = new jk5(parcel);
                jk5Var.f16368i = parcel.readInt();
                return jk5Var;
            case 2:
                return new ParcelImpl(parcel);
            case 3:
                return new gy5(parcel.readFloat());
            case 4:
                return new hy5(parcel.readInt());
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                return new iy5(parcel.readLong());
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                ParcelableVolumeInfo parcelableVolumeInfo = new ParcelableVolumeInfo();
                parcelableVolumeInfo.f1134i = parcel.readInt();
                parcelableVolumeInfo.f1136k = parcel.readInt();
                parcelableVolumeInfo.f1137l = parcel.readInt();
                parcelableVolumeInfo.f1138m = parcel.readInt();
                parcelableVolumeInfo.f1135j = parcel.readInt();
                return parcelableVolumeInfo;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                int iM8894J = qr4.m8894J(parcel);
                while (parcel.dataPosition() < iM8894J) {
                    int i = parcel.readInt();
                    if (((char) i) != 1) {
                        qr4.m8889E(parcel, i);
                    } else {
                        pendingIntent = (PendingIntent) qr4.m8908k(parcel, i, PendingIntent.CREATOR);
                    }
                }
                qr4.m8915r(parcel, iM8894J);
                return new w06(pendingIntent);
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                int iM8894J2 = qr4.m8894J(parcel);
                while (parcel.dataPosition() < iM8894J2) {
                    int i2 = parcel.readInt();
                    if (((char) i2) != 1) {
                        qr4.m8889E(parcel, i2);
                    } else {
                        pendingIntent2 = (PendingIntent) qr4.m8908k(parcel, i2, PendingIntent.CREATOR);
                    }
                }
                qr4.m8915r(parcel, iM8894J2);
                return new x06(pendingIntent2);
            case 9:
                return new ua6(parcel);
            case 10:
                return new PlaybackStateCompat(parcel);
            case 11:
                return new ta6(parcel);
            case 12:
                return new fe7(parcel.readInt(), parcel.readFloat());
            case 13:
                return new RatingCompat(parcel.readInt(), parcel.readFloat());
            case 14:
                int iM8894J3 = qr4.m8894J(parcel);
                while (parcel.dataPosition() < iM8894J3) {
                    qr4.m8889E(parcel, parcel.readInt());
                }
                qr4.m8915r(parcel, iM8894J3);
                return new al7();
            case 15:
                int iM8894J4 = qr4.m8894J(parcel);
                while (parcel.dataPosition() < iM8894J4) {
                    qr4.m8889E(parcel, parcel.readInt());
                }
                qr4.m8915r(parcel, iM8894J4);
                return new bl7();
            case 16:
                int iM8894J5 = qr4.m8894J(parcel);
                while (parcel.dataPosition() < iM8894J5) {
                    qr4.m8889E(parcel, parcel.readInt());
                }
                qr4.m8915r(parcel, iM8894J5);
                return new dl7();
            case 17:
                int iM8894J6 = qr4.m8894J(parcel);
                while (parcel.dataPosition() < iM8894J6) {
                    int i3 = parcel.readInt();
                    if (((char) i3) != 2) {
                        qr4.m8889E(parcel, i3);
                    } else {
                        bundleM8906i2 = qr4.m8906i(parcel, i3);
                    }
                }
                qr4.m8915r(parcel, iM8894J6);
                return new hm7(bundleM8906i2);
            case 18:
                uq7 uq7Var = new uq7();
                IBinder strongBinder = parcel.readStrongBinder();
                int i4 = tq7.f34545e;
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface(iq3.f15021c);
                    if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof iq3)) {
                        hq3 hq3Var = new hq3();
                        hq3Var.f13205d = strongBinder;
                        iq3Var = hq3Var;
                    } else {
                        iq3Var = (iq3) iInterfaceQueryLocalInterface;
                    }
                }
                uq7Var.f36029i = iq3Var;
                return uq7Var;
            case 19:
                int iM8894J7 = qr4.m8894J(parcel);
                while (parcel.dataPosition() < iM8894J7) {
                    qr4.m8889E(parcel, parcel.readInt());
                }
                qr4.m8915r(parcel, iM8894J7);
                return new ca8();
            case 20:
                return new ri8(parcel);
            case 21:
                int iM8894J8 = qr4.m8894J(parcel);
                int iM8923z2 = 0;
                while (parcel.dataPosition() < iM8894J8) {
                    int i5 = parcel.readInt();
                    char c = (char) i5;
                    if (c == 1) {
                        iM8923z = qr4.m8923z(parcel, i5);
                    } else if (c == 2) {
                        iM8923z2 = qr4.m8923z(parcel, i5);
                    } else if (c != 3) {
                        qr4.m8889E(parcel, i5);
                    } else {
                        bundleM8906i = qr4.m8906i(parcel, i5);
                    }
                }
                qr4.m8915r(parcel, iM8894J8);
                return new rc3(iM8923z, iM8923z2, bundleM8906i);
            case 22:
                int iM8894J9 = qr4.m8894J(parcel);
                while (parcel.dataPosition() < iM8894J9) {
                    int i6 = parcel.readInt();
                    char c2 = (char) i6;
                    if (c2 == 1) {
                        iM8923z = qr4.m8923z(parcel, i6);
                    } else if (c2 != 2) {
                        qr4.m8889E(parcel, i6);
                    } else {
                        arrayListM8911n2 = qr4.m8911n(parcel, i6, ma5.CREATOR);
                    }
                }
                qr4.m8915r(parcel, iM8894J9);
                return new er8(iM8923z, arrayListM8911n2);
            case 23:
                int iM8894J10 = qr4.m8894J(parcel);
                int iM8923z3 = 0;
                while (parcel.dataPosition() < iM8894J10) {
                    int i7 = parcel.readInt();
                    char c3 = (char) i7;
                    if (c3 == 1) {
                        iM8923z = qr4.m8923z(parcel, i7);
                    } else if (c3 == 2) {
                        iM8923z3 = qr4.m8923z(parcel, i7);
                    } else if (c3 != 3) {
                        qr4.m8889E(parcel, i7);
                    } else {
                        intent = (Intent) qr4.m8908k(parcel, i7, Intent.CREATOR);
                    }
                }
                qr4.m8915r(parcel, iM8894J10);
                return new yx9(iM8923z, iM8923z3, intent);
            case 24:
                int iM8894J11 = qr4.m8894J(parcel);
                long jM8885A = 0;
                String strM8909l = null;
                String strM8909l2 = null;
                String strM8909l3 = null;
                String strM8909l4 = null;
                Uri uri = null;
                String strM8909l5 = null;
                String strM8909l6 = null;
                ArrayList arrayListM8911n3 = null;
                String strM8909l7 = null;
                String strM8909l8 = null;
                while (parcel.dataPosition() < iM8894J11) {
                    int i8 = parcel.readInt();
                    switch ((char) i8) {
                        case 2:
                            strM8909l = qr4.m8909l(parcel, i8);
                            break;
                        case 3:
                            strM8909l2 = qr4.m8909l(parcel, i8);
                            break;
                        case 4:
                            strM8909l3 = qr4.m8909l(parcel, i8);
                            break;
                        case pv6.STRING_FIELD_NUMBER /* 5 */:
                            strM8909l4 = qr4.m8909l(parcel, i8);
                            break;
                        case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                            uri = (Uri) qr4.m8908k(parcel, i8, Uri.CREATOR);
                            break;
                        case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                            strM8909l5 = qr4.m8909l(parcel, i8);
                            break;
                        case pv6.BYTES_FIELD_NUMBER /* 8 */:
                            jM8885A = qr4.m8885A(parcel, i8);
                            break;
                        case '\t':
                            strM8909l6 = qr4.m8909l(parcel, i8);
                            break;
                        case '\n':
                            arrayListM8911n3 = qr4.m8911n(parcel, i8, Scope.CREATOR);
                            break;
                        case 11:
                            strM8909l7 = qr4.m8909l(parcel, i8);
                            break;
                        case '\f':
                            strM8909l8 = qr4.m8909l(parcel, i8);
                            break;
                        default:
                            qr4.m8889E(parcel, i8);
                            break;
                    }
                }
                qr4.m8915r(parcel, iM8894J11);
                return new GoogleSignInAccount(strM8909l, strM8909l2, strM8909l3, strM8909l4, uri, strM8909l5, jM8885A, strM8909l6, arrayListM8911n3, strM8909l7, strM8909l8);
            case 25:
                int iM8894J12 = qr4.m8894J(parcel);
                long jM8885A2 = 0;
                int iM8923z4 = 0;
                int iM8923z5 = 0;
                boolean zM8922y = false;
                String strM8909l9 = null;
                while (parcel.dataPosition() < iM8894J12) {
                    int i9 = parcel.readInt();
                    char c4 = (char) i9;
                    if (c4 == 1) {
                        iM8923z4 = qr4.m8923z(parcel, i9);
                    } else if (c4 == 2) {
                        strM8909l9 = qr4.m8909l(parcel, i9);
                    } else if (c4 == 3) {
                        jM8885A2 = qr4.m8885A(parcel, i9);
                    } else if (c4 == 4) {
                        iM8923z5 = qr4.m8923z(parcel, i9);
                    } else if (c4 != 5) {
                        qr4.m8889E(parcel, i9);
                    } else {
                        zM8922y = qr4.m8922y(parcel, i9);
                    }
                }
                qr4.m8915r(parcel, iM8894J12);
                return new ay9(iM8923z4, strM8909l9, jM8885A2, iM8923z5, zM8922y);
            case 26:
                int iM8894J13 = qr4.m8894J(parcel);
                int iM8923z6 = 0;
                boolean zM8922y2 = false;
                boolean zM8922y3 = false;
                boolean zM8922y4 = false;
                ArrayList arrayListM8911n4 = null;
                Account account = null;
                String strM8909l10 = null;
                String strM8909l11 = null;
                String strM8909l12 = null;
                while (parcel.dataPosition() < iM8894J13) {
                    int i10 = parcel.readInt();
                    switch ((char) i10) {
                        case 1:
                            iM8923z6 = qr4.m8923z(parcel, i10);
                            break;
                        case 2:
                            arrayListM8911n4 = qr4.m8911n(parcel, i10, Scope.CREATOR);
                            break;
                        case 3:
                            account = (Account) qr4.m8908k(parcel, i10, Account.CREATOR);
                            break;
                        case 4:
                            zM8922y2 = qr4.m8922y(parcel, i10);
                            break;
                        case pv6.STRING_FIELD_NUMBER /* 5 */:
                            zM8922y3 = qr4.m8922y(parcel, i10);
                            break;
                        case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                            zM8922y4 = qr4.m8922y(parcel, i10);
                            break;
                        case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                            strM8909l10 = qr4.m8909l(parcel, i10);
                            break;
                        case pv6.BYTES_FIELD_NUMBER /* 8 */:
                            strM8909l11 = qr4.m8909l(parcel, i10);
                            break;
                        case '\t':
                            arrayListM8911n = qr4.m8911n(parcel, i10, rc3.CREATOR);
                            break;
                        case '\n':
                            strM8909l12 = qr4.m8909l(parcel, i10);
                            break;
                        default:
                            qr4.m8889E(parcel, i10);
                            break;
                    }
                }
                qr4.m8915r(parcel, iM8894J13);
                return new GoogleSignInOptions(iM8923z6, arrayListM8911n4, account, zM8922y2, zM8922y3, zM8922y4, strM8909l10, strM8909l11, GoogleSignInOptions.m1930c(arrayListM8911n), strM8909l12);
            case 27:
                int iM8894J14 = qr4.m8894J(parcel);
                ArrayList<String> arrayList = null;
                String strM8909l13 = null;
                while (parcel.dataPosition() < iM8894J14) {
                    int i11 = parcel.readInt();
                    char c5 = (char) i11;
                    if (c5 == 1) {
                        int iM8886B = qr4.m8886B(parcel, i11);
                        int iDataPosition = parcel.dataPosition();
                        if (iM8886B == 0) {
                            arrayList = null;
                        } else {
                            ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
                            parcel.setDataPosition(iDataPosition + iM8886B);
                            arrayList = arrayListCreateStringArrayList;
                        }
                    } else if (c5 != 2) {
                        qr4.m8889E(parcel, i11);
                    } else {
                        strM8909l13 = qr4.m8909l(parcel, i11);
                    }
                }
                qr4.m8915r(parcel, iM8894J14);
                return new vy9(strM8909l13, arrayList);
            case 28:
                int iM8894J15 = qr4.m8894J(parcel);
                lz9 lz9Var = null;
                while (parcel.dataPosition() < iM8894J15) {
                    int i12 = parcel.readInt();
                    char c6 = (char) i12;
                    if (c6 == 1) {
                        iM8923z = qr4.m8923z(parcel, i12);
                    } else if (c6 == 2) {
                        ok1Var = (ok1) qr4.m8908k(parcel, i12, ok1.CREATOR);
                    } else if (c6 != 3) {
                        qr4.m8889E(parcel, i12);
                    } else {
                        lz9Var = (lz9) qr4.m8908k(parcel, i12, lz9.CREATOR);
                    }
                }
                qr4.m8915r(parcel, iM8894J15);
                return new ez9(iM8923z, ok1Var, lz9Var);
            default:
                int iM8894J16 = qr4.m8894J(parcel);
                long jM8885A3 = 0;
                long jM8885A4 = 0;
                int iM8923z7 = -1;
                int iM8923z8 = 0;
                int iM8923z9 = 0;
                int iM8923z10 = 0;
                int iM8923z11 = 0;
                String strM8909l14 = null;
                String strM8909l15 = null;
                while (parcel.dataPosition() < iM8894J16) {
                    int i13 = parcel.readInt();
                    switch ((char) i13) {
                        case 1:
                            iM8923z8 = qr4.m8923z(parcel, i13);
                            break;
                        case 2:
                            iM8923z9 = qr4.m8923z(parcel, i13);
                            break;
                        case 3:
                            iM8923z10 = qr4.m8923z(parcel, i13);
                            break;
                        case 4:
                            jM8885A3 = qr4.m8885A(parcel, i13);
                            break;
                        case pv6.STRING_FIELD_NUMBER /* 5 */:
                            jM8885A4 = qr4.m8885A(parcel, i13);
                            break;
                        case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                            strM8909l14 = qr4.m8909l(parcel, i13);
                            break;
                        case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                            strM8909l15 = qr4.m8909l(parcel, i13);
                            break;
                        case pv6.BYTES_FIELD_NUMBER /* 8 */:
                            iM8923z11 = qr4.m8923z(parcel, i13);
                            break;
                        case '\t':
                            iM8923z7 = qr4.m8923z(parcel, i13);
                            break;
                        default:
                            qr4.m8889E(parcel, i13);
                            break;
                    }
                }
                qr4.m8915r(parcel, iM8894J16);
                return new ma5(iM8923z8, iM8923z9, iM8923z10, jM8885A3, jM8885A4, strM8909l14, strM8909l15, iM8923z11, iM8923z7);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.f2175a) {
            case 0:
                return new MediaSessionCompat$Token[i];
            case 1:
                return new jk5[i];
            case 2:
                return new ParcelImpl[i];
            case 3:
                return new gy5[i];
            case 4:
                return new hy5[i];
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                return new iy5[i];
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                return new ParcelableVolumeInfo[i];
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                return new w06[i];
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                return new x06[i];
            case 9:
                return new ua6[i];
            case 10:
                return new PlaybackStateCompat[i];
            case 11:
                return new ta6[i];
            case 12:
                return new fe7[i];
            case 13:
                return new RatingCompat[i];
            case 14:
                return new al7[i];
            case 15:
                return new bl7[i];
            case 16:
                return new dl7[i];
            case 17:
                return new hm7[i];
            case 18:
                return new uq7[i];
            case 19:
                return new ca8[i];
            case 20:
                return new ri8[i];
            case 21:
                return new rc3[i];
            case 22:
                return new er8[i];
            case 23:
                return new yx9[i];
            case 24:
                return new GoogleSignInAccount[i];
            case 25:
                return new ay9[i];
            case 26:
                return new GoogleSignInOptions[i];
            case 27:
                return new vy9[i];
            case 28:
                return new ez9[i];
            default:
                return new ma5[i];
        }
    }
}
