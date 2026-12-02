package p000;

import android.media.MediaMetadata;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class y45 implements Parcelable {
    public static final Parcelable.Creator<y45> CREATOR;

    /* JADX INFO: renamed from: k */
    public static final n00 f41292k;

    /* JADX INFO: renamed from: l */
    public static final String[] f41293l;

    /* JADX INFO: renamed from: i */
    public final Bundle f41294i;

    /* JADX INFO: renamed from: j */
    public MediaMetadata f41295j;

    static {
        n00 n00Var = new n00(0);
        f41292k = n00Var;
        n00Var.put("android.media.metadata.TITLE", 1);
        n00Var.put("android.media.metadata.ARTIST", 1);
        n00Var.put("android.media.metadata.DURATION", 0);
        n00Var.put("android.media.metadata.ALBUM", 1);
        n00Var.put("android.media.metadata.AUTHOR", 1);
        n00Var.put("android.media.metadata.WRITER", 1);
        n00Var.put("android.media.metadata.COMPOSER", 1);
        n00Var.put("android.media.metadata.COMPILATION", 1);
        n00Var.put("android.media.metadata.DATE", 1);
        n00Var.put("android.media.metadata.YEAR", 0);
        n00Var.put("android.media.metadata.GENRE", 1);
        n00Var.put("android.media.metadata.TRACK_NUMBER", 0);
        n00Var.put("android.media.metadata.NUM_TRACKS", 0);
        n00Var.put("android.media.metadata.DISC_NUMBER", 0);
        n00Var.put("android.media.metadata.ALBUM_ARTIST", 1);
        n00Var.put("android.media.metadata.ART", 2);
        n00Var.put("android.media.metadata.ART_URI", 1);
        n00Var.put("android.media.metadata.ALBUM_ART", 2);
        n00Var.put("android.media.metadata.ALBUM_ART_URI", 1);
        n00Var.put("android.media.metadata.USER_RATING", 3);
        n00Var.put("android.media.metadata.RATING", 3);
        n00Var.put("android.media.metadata.DISPLAY_TITLE", 1);
        n00Var.put("android.media.metadata.DISPLAY_SUBTITLE", 1);
        n00Var.put("android.media.metadata.DISPLAY_DESCRIPTION", 1);
        n00Var.put("android.media.metadata.DISPLAY_ICON", 2);
        n00Var.put("android.media.metadata.DISPLAY_ICON_URI", 1);
        n00Var.put("android.media.metadata.MEDIA_ID", 1);
        n00Var.put("android.media.metadata.BT_FOLDER_TYPE", 0);
        n00Var.put("android.media.metadata.MEDIA_URI", 1);
        n00Var.put("android.media.metadata.ADVERTISEMENT", 0);
        n00Var.put("android.media.metadata.DOWNLOAD_STATUS", 0);
        f41293l = new String[]{"android.media.metadata.TITLE", "android.media.metadata.ARTIST", "android.media.metadata.ALBUM", "android.media.metadata.ALBUM_ARTIST", "android.media.metadata.WRITER", "android.media.metadata.AUTHOR", "android.media.metadata.COMPOSER", "android.media.metadata.DISPLAY_SUBTITLE", "android.media.metadata.DISPLAY_DESCRIPTION"};
        CREATOR = new f0a((byte) 25);
    }

    public y45(Bundle bundle) {
        Bundle bundle2 = new Bundle(bundle);
        this.f41294i = bundle2;
        ClassLoader classLoader = d65.class.getClassLoader();
        classLoader.getClass();
        bundle2.setClassLoader(classLoader);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeBundle(this.f41294i);
    }

    public y45(Parcel parcel) {
        Bundle bundle = parcel.readBundle(d65.class.getClassLoader());
        bundle.getClass();
        this.f41294i = bundle;
    }
}
