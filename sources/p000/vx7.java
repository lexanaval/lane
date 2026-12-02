package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class vx7 extends C0567p9 implements y73 {

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ byte f37801p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vx7(int i, Object obj, Class cls, String str, String str2, int i2, byte b) {
        super(i, obj, cls, str, str2, i2);
        this.f37801p = b;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f37801p;
        dc9 dc9Var = dc9.f5870a;
        Object obj2 = this.f26959i;
        switch (b) {
            case 0:
                ((kf5) obj2).m6248b((xx7) obj);
                return dc9Var;
            case 1:
                Object objMo846c = ((b36) obj2).mo846c((nn1) obj);
                return objMo846c == ap1.f1423i ? objMo846c : dc9Var;
            default:
                ((ot8) obj2).m8142u1(((tr3) obj).f34570a);
                return dc9Var;
        }
    }
}
