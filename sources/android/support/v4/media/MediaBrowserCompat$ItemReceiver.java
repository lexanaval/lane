package android.support.v4.media;

import android.os.Bundle;
import android.os.Parcelable;
import p000.e65;
import p000.uq7;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
class MediaBrowserCompat$ItemReceiver extends uq7 {
    @Override // p000.uq7
    /* JADX INFO: renamed from: a */
    public final void mo432a(int i, Bundle bundle) {
        if (bundle != null) {
            bundle = e65.m2781N(bundle);
        }
        if (i != 0 || bundle == null || !bundle.containsKey("media_item")) {
            throw null;
        }
        Parcelable parcelable = bundle.getParcelable("media_item");
        if (parcelable != null && !(parcelable instanceof MediaBrowserCompat$MediaItem)) {
            throw null;
        }
        throw null;
    }
}
