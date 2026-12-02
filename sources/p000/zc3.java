package p000;

import java.text.BreakIterator;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class zc3 extends kg3 {

    /* JADX INFO: renamed from: M */
    public final BreakIterator f43145M;

    public zc3(CharSequence charSequence) {
        BreakIterator characterInstance = BreakIterator.getCharacterInstance();
        characterInstance.setText(charSequence.toString());
        this.f43145M = characterInstance;
    }

    @Override // p000.kg3
    /* JADX INFO: renamed from: H */
    public final int mo6304H(int i) {
        return this.f43145M.following(i);
    }

    @Override // p000.kg3
    /* JADX INFO: renamed from: J */
    public final int mo6305J(int i) {
        return this.f43145M.preceding(i);
    }
}
