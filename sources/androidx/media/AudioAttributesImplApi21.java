package androidx.media;

import android.media.AudioAttributes;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public class AudioAttributesImplApi21 implements AudioAttributesImpl {

    /* JADX INFO: renamed from: a */
    public AudioAttributes f1356a;

    /* JADX INFO: renamed from: b */
    public int f1357b = -1;

    public final boolean equals(Object obj) {
        if (obj instanceof AudioAttributesImplApi21) {
            return this.f1356a.equals(((AudioAttributesImplApi21) obj).f1356a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f1356a.hashCode();
    }

    public final String toString() {
        return "AudioAttributesCompat: audioattributes=" + this.f1356a;
    }
}
