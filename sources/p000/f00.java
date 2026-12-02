package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class f00 extends hp4 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ byte f8638b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f00(g48 g48Var, byte b) {
        super(g48Var);
        this.f8638b = b;
    }

    @Override // p000.g48
    /* JADX INFO: renamed from: a */
    public final String mo3220a() {
        switch (this.f8638b) {
            case 0:
                return "kotlin.Array";
            case 1:
                return "kotlin.collections.ArrayList";
            case 2:
                return "kotlin.collections.HashSet";
            default:
                return "kotlin.collections.LinkedHashSet";
        }
    }
}
