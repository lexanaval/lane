package androidx.media;

import p000.fj9;
import p000.hj9;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public class AudioAttributesCompatParcelizer {
    public static AudioAttributesCompat read(fj9 fj9Var) {
        AudioAttributesCompat audioAttributesCompat = new AudioAttributesCompat();
        hj9 hj9VarM3553h = audioAttributesCompat.f1355a;
        if (fj9Var.mo3550e(1)) {
            hj9VarM3553h = fj9Var.m3553h();
        }
        audioAttributesCompat.f1355a = (AudioAttributesImpl) hj9VarM3553h;
        return audioAttributesCompat;
    }

    public static void write(AudioAttributesCompat audioAttributesCompat, fj9 fj9Var) {
        fj9Var.getClass();
        AudioAttributesImpl audioAttributesImpl = audioAttributesCompat.f1355a;
        fj9Var.mo3554i(1);
        fj9Var.m3557l(audioAttributesImpl);
    }
}
