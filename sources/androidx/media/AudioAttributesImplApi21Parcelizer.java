package androidx.media;

import android.media.AudioAttributes;
import p000.fj9;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public class AudioAttributesImplApi21Parcelizer {
    public static AudioAttributesImplApi21 read(fj9 fj9Var) {
        AudioAttributesImplApi21 audioAttributesImplApi21 = new AudioAttributesImplApi21();
        audioAttributesImplApi21.f1356a = (AudioAttributes) fj9Var.m3552g(audioAttributesImplApi21.f1356a, 1);
        audioAttributesImplApi21.f1357b = fj9Var.m3551f(audioAttributesImplApi21.f1357b, 2);
        return audioAttributesImplApi21;
    }

    public static void write(AudioAttributesImplApi21 audioAttributesImplApi21, fj9 fj9Var) {
        fj9Var.getClass();
        fj9Var.m3556k(audioAttributesImplApi21.f1356a, 1);
        fj9Var.m3555j(audioAttributesImplApi21.f1357b, 2);
    }
}
