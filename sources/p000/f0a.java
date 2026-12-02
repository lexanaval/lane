package p000;

import android.app.PendingIntent;
import android.content.Intent;
import android.content.IntentSender;
import android.graphics.Bitmap;
import android.media.MediaDescription;
import android.media.session.MediaSession;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.ResultReceiver;
import android.support.v4.media.MediaBrowserCompat$MediaItem;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.MediaSessionCompat$QueueItem;
import com.google.android.gms.identitycredentials.GetCredentialRequest;
import java.util.ArrayList;
import p000.f0a;
import p000.ml1;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class f0a implements Parcelable.Creator {

    /* JADX INFO: renamed from: b */
    public static final f0a f8675b = new f0a(0);

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ byte f8676a;

    public /* synthetic */ f0a(byte b) {
        this.f8676a = b;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(final Parcel parcel) {
        Bundle bundle;
        Bundle bundle2;
        boolean zM8922y = false;
        wf1 wf1Var = null;
        mediaUri = null;
        Bundle bundle3 = null;
        Uri mediaUri = null;
        Bundle bundleM8906i = null;
        ArrayList arrayListM8911n = null;
        Bundle bundleM8906i2 = null;
        Bundle bundleM8906i3 = null;
        String strM8909l = null;
        PendingIntent pendingIntent = null;
        switch (this.f8676a) {
            case 0:
                int iDataPosition = parcel.dataPosition();
                if (parcel.readInt() != -204102970) {
                    parcel.setDataPosition(iDataPosition - 4);
                    return C0627qw.f29420l;
                }
                int iM8894J = qr4.m8894J(parcel);
                while (parcel.dataPosition() < iM8894J) {
                    int i = parcel.readInt();
                    char c = (char) i;
                    if (c == 1) {
                        wf1Var = (wf1) qr4.m8908k(parcel, i, wf1.CREATOR);
                    } else if (c != 2) {
                        qr4.m8889E(parcel, i);
                    } else {
                        zM8922y = qr4.m8922y(parcel, i);
                    }
                }
                qr4.m8915r(parcel, iM8894J);
                return new C0627qw(wf1Var, zM8922y);
            case 1:
                parcel.getClass();
                return new C0752u8(parcel.readInt() != 0 ? (Intent) Intent.CREATOR.createFromParcel(parcel) : null, parcel.readInt());
            case 2:
                return new fi0(parcel);
            case 3:
                return new gi0(parcel);
            case 4:
                int iM8894J2 = qr4.m8894J(parcel);
                while (parcel.dataPosition() < iM8894J2) {
                    int i2 = parcel.readInt();
                    if (((char) i2) != 1) {
                        qr4.m8889E(parcel, i2);
                    } else {
                        zM8922y = qr4.m8922y(parcel, i2);
                    }
                }
                qr4.m8915r(parcel, iM8894J2);
                return new w91(zM8922y);
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                int iM8894J3 = qr4.m8894J(parcel);
                while (parcel.dataPosition() < iM8894J3) {
                    qr4.m8889E(parcel, parcel.readInt());
                }
                qr4.m8915r(parcel, iM8894J3);
                return new aa1();
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                int iM8894J4 = qr4.m8894J(parcel);
                while (parcel.dataPosition() < iM8894J4) {
                    int i3 = parcel.readInt();
                    if (((char) i3) != 1) {
                        qr4.m8889E(parcel, i3);
                    } else {
                        zM8922y = qr4.m8922y(parcel, i3);
                    }
                }
                qr4.m8915r(parcel, iM8894J4);
                return new ba1(zM8922y);
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                int iM8894J5 = qr4.m8894J(parcel);
                while (parcel.dataPosition() < iM8894J5) {
                    int i4 = parcel.readInt();
                    if (((char) i4) != 1) {
                        qr4.m8889E(parcel, i4);
                    } else {
                        zM8922y = qr4.m8922y(parcel, i4);
                    }
                }
                qr4.m8915r(parcel, iM8894J5);
                return new ca1(zM8922y);
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                int iM8894J6 = qr4.m8894J(parcel);
                np1 np1Var = null;
                while (parcel.dataPosition() < iM8894J6) {
                    int i5 = parcel.readInt();
                    char c2 = (char) i5;
                    if (c2 == 1) {
                        pendingIntent = (PendingIntent) qr4.m8908k(parcel, i5, PendingIntent.CREATOR);
                    } else if (c2 != 2) {
                        qr4.m8889E(parcel, i5);
                    } else {
                        np1Var = (np1) qr4.m8908k(parcel, i5, np1.CREATOR);
                    }
                }
                qr4.m8915r(parcel, iM8894J6);
                return new kp1(pendingIntent, np1Var);
            case 9:
                int iM8894J7 = qr4.m8894J(parcel);
                Bundle bundleM8906i4 = null;
                while (parcel.dataPosition() < iM8894J7) {
                    int i6 = parcel.readInt();
                    char c3 = (char) i6;
                    if (c3 == 1) {
                        strM8909l = qr4.m8909l(parcel, i6);
                    } else if (c3 != 2) {
                        qr4.m8889E(parcel, i6);
                    } else {
                        bundleM8906i4 = qr4.m8906i(parcel, i6);
                    }
                }
                qr4.m8915r(parcel, iM8894J7);
                return new np1(strM8909l, bundleM8906i4);
            case 10:
                int iM8894J8 = qr4.m8894J(parcel);
                String strM8909l2 = "";
                String strM8909l3 = strM8909l2;
                String strM8909l4 = strM8909l3;
                Bundle bundleM8906i5 = null;
                Bundle bundleM8906i6 = null;
                String strM8909l5 = null;
                while (parcel.dataPosition() < iM8894J8) {
                    int i7 = parcel.readInt();
                    switch ((char) i7) {
                        case 1:
                            strM8909l2 = qr4.m8909l(parcel, i7);
                            break;
                        case 2:
                            bundleM8906i5 = qr4.m8906i(parcel, i7);
                            break;
                        case 3:
                            bundleM8906i6 = qr4.m8906i(parcel, i7);
                            break;
                        case 4:
                            strM8909l5 = qr4.m8909l(parcel, i7);
                            break;
                        case pv6.STRING_FIELD_NUMBER /* 5 */:
                            strM8909l3 = qr4.m8909l(parcel, i7);
                            break;
                        case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                            strM8909l4 = qr4.m8909l(parcel, i7);
                            break;
                        default:
                            qr4.m8889E(parcel, i7);
                            break;
                    }
                }
                qr4.m8915r(parcel, iM8894J8);
                return new mr1(strM8909l2, bundleM8906i5, bundleM8906i6, strM8909l5, strM8909l3, strM8909l4);
            case 11:
                int iM8894J9 = qr4.m8894J(parcel);
                while (parcel.dataPosition() < iM8894J9) {
                    int i8 = parcel.readInt();
                    if (((char) i8) != 1) {
                        qr4.m8889E(parcel, i8);
                    } else {
                        bundleM8906i3 = qr4.m8906i(parcel, i8);
                    }
                }
                qr4.m8915r(parcel, iM8894J9);
                return new bs1(bundleM8906i3);
            case 12:
                return new d12(parcel.readInt());
            case 13:
                return new de2(parcel);
            case 14:
                return new ce2(parcel);
            case 15:
                int iM8894J10 = qr4.m8894J(parcel);
                while (parcel.dataPosition() < iM8894J10) {
                    int i9 = parcel.readInt();
                    if (((char) i9) != 1) {
                        qr4.m8889E(parcel, i9);
                    } else {
                        bundleM8906i2 = qr4.m8906i(parcel, i9);
                    }
                }
                qr4.m8915r(parcel, iM8894J10);
                return new ms2(bundleM8906i2);
            case 16:
                s23 s23Var = new s23();
                s23Var.f31455i = parcel.readString();
                s23Var.f31456j = parcel.readInt();
                return s23Var;
            case 17:
                x23 x23Var = new x23();
                x23Var.f39611m = null;
                x23Var.f39612n = new ArrayList();
                x23Var.f39613o = new ArrayList();
                x23Var.f39607i = parcel.createStringArrayList();
                x23Var.f39608j = parcel.createStringArrayList();
                x23Var.f39609k = (fi0[]) parcel.createTypedArray(fi0.CREATOR);
                x23Var.f39610l = parcel.readInt();
                x23Var.f39611m = parcel.readString();
                x23Var.f39612n = parcel.createStringArrayList();
                x23Var.f39613o = parcel.createTypedArrayList(gi0.CREATOR);
                x23Var.f39614p = parcel.createTypedArrayList(s23.CREATOR);
                return x23Var;
            case 18:
                return new c33(parcel);
            case 19:
                int iM8894J11 = qr4.m8894J(parcel);
                Bundle bundleM8906i7 = null;
                String strM8909l6 = null;
                ResultReceiver resultReceiver = null;
                while (parcel.dataPosition() < iM8894J11) {
                    int i10 = parcel.readInt();
                    char c4 = (char) i10;
                    if (c4 == 1) {
                        arrayListM8911n = qr4.m8911n(parcel, i10, mr1.CREATOR);
                    } else if (c4 == 2) {
                        bundleM8906i7 = qr4.m8906i(parcel, i10);
                    } else if (c4 == 3) {
                        strM8909l6 = qr4.m8909l(parcel, i10);
                    } else if (c4 != 4) {
                        qr4.m8889E(parcel, i10);
                    } else {
                        resultReceiver = (ResultReceiver) qr4.m8908k(parcel, i10, ResultReceiver.CREATOR);
                    }
                }
                qr4.m8915r(parcel, iM8894J11);
                return new GetCredentialRequest(arrayListM8911n, bundleM8906i7, strM8909l6, resultReceiver);
            case 20:
                int iM8894J12 = qr4.m8894J(parcel);
                while (parcel.dataPosition() < iM8894J12) {
                    int i11 = parcel.readInt();
                    if (((char) i11) != 1) {
                        qr4.m8889E(parcel, i11);
                    } else {
                        bundleM8906i = qr4.m8906i(parcel, i11);
                    }
                }
                qr4.m8915r(parcel, iM8894J12);
                return new jt3(bundleM8906i);
            case 21:
                parcel.getClass();
                Parcelable parcelable = parcel.readParcelable(IntentSender.class.getClassLoader());
                parcelable.getClass();
                return new z04((IntentSender) parcelable, (Intent) parcel.readParcelable(Intent.class.getClassLoader()), parcel.readInt(), parcel.readInt());
            case 22:
                return new MediaBrowserCompat$MediaItem(parcel);
            case 23:
                MediaDescription mediaDescription = (MediaDescription) MediaDescription.CREATOR.createFromParcel(parcel);
                String mediaId = mediaDescription.getMediaId();
                CharSequence title = mediaDescription.getTitle();
                CharSequence subtitle = mediaDescription.getSubtitle();
                CharSequence description = mediaDescription.getDescription();
                Bitmap iconBitmap = mediaDescription.getIconBitmap();
                Uri iconUri = mediaDescription.getIconUri();
                Bundle bundleM3526a = fh9.m3526a(mediaDescription.getExtras());
                if (bundleM3526a != null) {
                    try {
                        Bundle bundle4 = new Bundle(bundleM3526a);
                        Uri uri = (Uri) bundle4.getParcelable("android.support.v4.media.description.MEDIA_URI");
                        if (uri == null) {
                            bundle3 = bundle4;
                        } else if (!bundle4.containsKey("android.support.v4.media.description.NULL_BUNDLE_FLAG") || bundle4.size() != 2) {
                            bundle4.remove("android.support.v4.media.description.MEDIA_URI");
                            bundle4.remove("android.support.v4.media.description.NULL_BUNDLE_FLAG");
                            bundle3 = bundle4;
                        }
                        bundle = bundle3;
                        mediaUri = uri;
                    } catch (RuntimeException e) {
                        C0863x8.m11954b0("MediaDescriptionCompat", "Failed to parse extras", e);
                        bundle = null;
                    }
                } else {
                    bundle = bundleM3526a;
                }
                if (mediaUri == null) {
                    mediaUri = mediaDescription.getMediaUri();
                }
                e45 e45Var = new e45(mediaId, title, subtitle, description, iconBitmap, iconUri, bundle, mediaUri);
                e45Var.f7113r = mediaDescription;
                return e45Var;
            case 24:
                Object objCreateFromParcel = MediaDescription.CREATOR.createFromParcel(parcel);
                if (objCreateFromParcel == null) {
                    return null;
                }
                MediaDescription mediaDescription2 = (MediaDescription) objCreateFromParcel;
                String strM1559g = c45.m1559g(mediaDescription2);
                CharSequence charSequenceM1561i = c45.m1561i(mediaDescription2);
                CharSequence charSequenceM1560h = c45.m1560h(mediaDescription2);
                CharSequence charSequenceM1555c = c45.m1555c(mediaDescription2);
                Bitmap bitmapM1557e = c45.m1557e(mediaDescription2);
                Uri uriM1558f = c45.m1558f(mediaDescription2);
                Bundle bundleM1556d = c45.m1556d(mediaDescription2);
                if (bundleM1556d != null) {
                    bundleM1556d = e65.m2781N(bundleM1556d);
                }
                Uri uriM2220a = bundleM1556d != null ? (Uri) bundleM1556d.getParcelable("android.support.v4.media.description.MEDIA_URI") : null;
                if (uriM2220a == null) {
                    bundle2 = bundleM1556d;
                } else if (bundleM1556d.containsKey("android.support.v4.media.description.NULL_BUNDLE_FLAG") && bundleM1556d.size() == 2) {
                    bundle2 = null;
                } else {
                    bundleM1556d.remove("android.support.v4.media.description.MEDIA_URI");
                    bundleM1556d.remove("android.support.v4.media.description.NULL_BUNDLE_FLAG");
                    bundle2 = bundleM1556d;
                }
                if (uriM2220a == null) {
                    uriM2220a = d45.m2220a(mediaDescription2);
                }
                MediaDescriptionCompat mediaDescriptionCompat = new MediaDescriptionCompat(strM1559g, charSequenceM1561i, charSequenceM1560h, charSequenceM1555c, bitmapM1557e, uriM1558f, bundle2, uriM2220a);
                mediaDescriptionCompat.f1125q = mediaDescription2;
                return mediaDescriptionCompat;
            case 25:
                return new y45(parcel);
            case 26:
                return new MediaMetadataCompat(parcel);
            case 27:
                return new a65(parcel);
            case 28:
                return new Parcelable(parcel) { // from class: android.support.v4.media.session.MediaSessionCompat$QueueItem
                    public static final Parcelable.Creator<MediaSessionCompat$QueueItem> CREATOR = new f0a(28);

                    /* JADX INFO: renamed from: i */
                    public final MediaDescriptionCompat f1129i;

                    /* JADX INFO: renamed from: j */
                    public final long f1130j;

                    {
                        this.f1129i = MediaDescriptionCompat.CREATOR.createFromParcel(parcel);
                        this.f1130j = parcel.readLong();
                    }

                    @Override // android.os.Parcelable
                    public final int describeContents() {
                        return 0;
                    }

                    public final String toString() {
                        StringBuilder sb = new StringBuilder("MediaSession.QueueItem {Description=");
                        sb.append(this.f1129i);
                        sb.append(", Id=");
                        return ml1.m7223k(this.f1130j, " }", sb);
                    }

                    @Override // android.os.Parcelable
                    public final void writeToParcel(Parcel parcel2, int i12) {
                        this.f1129i.writeToParcel(parcel2, i12);
                        parcel2.writeLong(this.f1130j);
                    }
                };
            default:
                MediaSession.Token token = (MediaSession.Token) parcel.readParcelable(null);
                token.getClass();
                return new c65(token, null);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.f8676a) {
            case 0:
                return new C0627qw[i];
            case 1:
                return new C0752u8[i];
            case 2:
                return new fi0[i];
            case 3:
                return new gi0[i];
            case 4:
                return new w91[i];
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                return new aa1[i];
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                return new ba1[i];
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                return new ca1[i];
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                return new kp1[i];
            case 9:
                return new np1[i];
            case 10:
                return new mr1[i];
            case 11:
                return new bs1[i];
            case 12:
                return new d12[i];
            case 13:
                return new de2[i];
            case 14:
                return new ce2[i];
            case 15:
                return new ms2[i];
            case 16:
                return new s23[i];
            case 17:
                return new x23[i];
            case 18:
                return new c33[i];
            case 19:
                return new GetCredentialRequest[i];
            case 20:
                return new jt3[i];
            case 21:
                return new z04[i];
            case 22:
                return new MediaBrowserCompat$MediaItem[i];
            case 23:
                return new e45[i];
            case 24:
                return new MediaDescriptionCompat[i];
            case 25:
                return new y45[i];
            case 26:
                return new MediaMetadataCompat[i];
            case 27:
                return new a65[i];
            case 28:
                return new MediaSessionCompat$QueueItem[i];
            default:
                return new c65[i];
        }
    }
}
