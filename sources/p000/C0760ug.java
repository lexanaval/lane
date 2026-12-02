package p000;

/* JADX INFO: renamed from: ug */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0760ug extends Throwable {

    /* JADX INFO: renamed from: i */
    public final String f35627i;

    public C0760ug(boolean z, boolean z2, i02 i02Var, Object obj) {
        this.f35627i = "AnchoredDraggableState was not initialized correctly. isLookingAhead=" + z + ",didLookahead=" + z2 + ",anchors=" + i02Var + ",targetValue=" + obj;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        return this.f35627i;
    }
}
