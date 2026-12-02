package androidx.media;

import android.util.SparseIntArray;
import p000.hj9;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public class AudioAttributesCompat implements hj9 {

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ int f1354b = 0;

    /* JADX INFO: renamed from: a */
    public AudioAttributesImpl f1355a;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sparseIntArray.put(5, 1);
        sparseIntArray.put(6, 2);
        sparseIntArray.put(7, 2);
        sparseIntArray.put(8, 1);
        sparseIntArray.put(9, 1);
        sparseIntArray.put(10, 1);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof AudioAttributesCompat)) {
            return false;
        }
        AudioAttributesImpl audioAttributesImpl = this.f1355a;
        AudioAttributesImpl audioAttributesImpl2 = ((AudioAttributesCompat) obj).f1355a;
        if (audioAttributesImpl == null) {
            return audioAttributesImpl2 == null;
        }
        return audioAttributesImpl.equals(audioAttributesImpl2);
    }

    public final int hashCode() {
        return this.f1355a.hashCode();
    }

    public final String toString() {
        return this.f1355a.toString();
    }
}
