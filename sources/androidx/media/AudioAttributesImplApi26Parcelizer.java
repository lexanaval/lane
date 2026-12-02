package androidx.media;

import android.media.AudioAttributes;
import p000.fj9;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public class AudioAttributesImplApi26Parcelizer {
    public static AudioAttributesImplApi26 read(fj9 fj9Var) {
        AudioAttributesImplApi26 audioAttributesImplApi26 = new AudioAttributesImplApi26();
        audioAttributesImplApi26.f1356a = (AudioAttributes) fj9Var.m3552g(audioAttributesImplApi26.f1356a, 1);
        audioAttributesImplApi26.f1357b = fj9Var.m3551f(audioAttributesImplApi26.f1357b, 2);
        return audioAttributesImplApi26;
    }

    public static void write(AudioAttributesImplApi26 audioAttributesImplApi26, fj9 fj9Var) {
        fj9Var.getClass();
        fj9Var.m3556k(audioAttributesImplApi26.f1356a, 1);
        fj9Var.m3555j(audioAttributesImplApi26.f1357b, 2);
    }
}
