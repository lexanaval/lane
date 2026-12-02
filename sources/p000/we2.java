package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class we2 extends cb7 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ byte f38609b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ we2(w73 w73Var, byte b) {
        super(w73Var);
        this.f38609b = b;
    }

    @Override // p000.cb7
    /* JADX INFO: renamed from: a */
    public final fb7 mo1659a(Object obj) {
        switch (this.f38609b) {
            case 0:
                return new fb7(this, obj, obj == null, fv7.f10100e0, null, true);
            default:
                return new fb7(this, obj, obj == null, null, null, false);
        }
    }
}
