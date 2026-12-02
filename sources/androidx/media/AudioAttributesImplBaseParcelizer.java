package androidx.media;

import p000.fj9;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public class AudioAttributesImplBaseParcelizer {
    public static AudioAttributesImplBase read(fj9 fj9Var) {
        AudioAttributesImplBase audioAttributesImplBase = new AudioAttributesImplBase();
        audioAttributesImplBase.f1358a = 0;
        audioAttributesImplBase.f1359b = 0;
        audioAttributesImplBase.f1360c = 0;
        audioAttributesImplBase.f1361d = -1;
        audioAttributesImplBase.f1358a = fj9Var.m3551f(0, 1);
        audioAttributesImplBase.f1359b = fj9Var.m3551f(audioAttributesImplBase.f1359b, 2);
        audioAttributesImplBase.f1360c = fj9Var.m3551f(audioAttributesImplBase.f1360c, 3);
        audioAttributesImplBase.f1361d = fj9Var.m3551f(audioAttributesImplBase.f1361d, 4);
        return audioAttributesImplBase;
    }

    public static void write(AudioAttributesImplBase audioAttributesImplBase, fj9 fj9Var) {
        fj9Var.getClass();
        fj9Var.m3555j(audioAttributesImplBase.f1358a, 1);
        fj9Var.m3555j(audioAttributesImplBase.f1359b, 2);
        fj9Var.m3555j(audioAttributesImplBase.f1360c, 3);
        fj9Var.m3555j(audioAttributesImplBase.f1361d, 4);
    }
}
