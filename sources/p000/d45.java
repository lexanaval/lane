package p000;

import android.media.MediaDescription;
import android.net.Uri;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class d45 {
    /* JADX INFO: renamed from: a */
    public static Uri m2220a(MediaDescription mediaDescription) {
        return mediaDescription.getMediaUri();
    }

    /* JADX INFO: renamed from: b */
    public static void m2221b(MediaDescription.Builder builder, Uri uri) {
        builder.setMediaUri(uri);
    }
}
